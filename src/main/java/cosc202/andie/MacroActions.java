package cosc202.andie;

import java.util.*;
import java.awt.event.*;
import java.io.*;

import javax.swing.*;

import util.LanguageUtil;

public class MacroActions {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();
	private JFrame parentFrame;
	public static Stack<ImageOperation> originalOperations;
	public static boolean isRunning;

	protected static ArrayList<Action> actions;
	protected boolean testing = false;

	/**
	 * <p>
	 * Create a set of Macro menu actions.
	 * </p>
	 */
	public MacroActions(JFrame parentFrame) {
		this.parentFrame = parentFrame; // Initialize the parent frame

		// initializing actions and action list
		actions = new ArrayList<Action>();
		actions.add(new MacroLoadAction(bundle.getString("Load Macro"), null,
				bundle.getString("Load Saved Macro"), null));
		actions.add(new MacroStartRecording(bundle.getString("Start Macro"), null,
				bundle.getString("Start New Macro Recording"), null));
		actions.add(new MacroStopRecording(bundle.getString("Stop Macro"), null,
				bundle.getString("Macro Recording Stopped And Saved"), null));

	}

	/**
	 * <p>
	 * Create a menu containing the list of Macro actions.
	 * </p>
	 *
	 * @return The Macro menu UI element.
	 */
	public JMenu createMenu() {
		JMenu macroMenu = new JMenu(bundle.getString("Macro Menu"));
		for (Action action : actions) {
			macroMenu.add(new JMenuItem(action));
		}
		return macroMenu;
	}

	public static Stack<ImageOperation> deepCopy(Stack<ImageOperation> operations) {
		Stack<ImageOperation> copy = new Stack<>();
		if (operations == null) {
			operations = new Stack<>();
		}

		for (ImageOperation operation : operations) {
			// Clone each ImageOperation and push it onto the copy stack
			copy.push(operation.clone());
		}

		// Reverse order of copy stack to match original
		Collections.reverse(copy);
		return copy;
	}

	/**
	 * <p>
	 * Action to load an existing macro from file and apply to image.
	 * </p>
	 *
	 * @see EditableImage#open(String)
	 */
	public class MacroLoadAction extends ImageAction {

		/**
		 * <p>
		 * Create a new file-open action. Extends ImageAction.
		 * </p>
		 *
		 * @param name The name of the action (ignored if null).
		 * @param icon An icon to use to represent the action (ignored if null).
		 * @param desc A brief description of the action (ignored if null).
		 * @param mnemonic A mnemonic key to use as a shortcut (ignored if
		 * null).
		 */
		MacroLoadAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		public void actionPerformed(ActionEvent e) {

			//CHECK FOR NO IMAGE
			if (!target.getImage().hasImage()) {
				JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
				return;
			}

			// Check if in crop or draw mode
			if (target.getCropMode() || target.getDrawMode() != 0) {
				JOptionPane.showMessageDialog(parentFrame, bundle.getString("EXIT CROP DRAW MODE"),
						bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
				return;
			}

			if (isRunning) {
				int option = JOptionPane.showConfirmDialog(parentFrame, bundle.getString("Save macro first"),
						bundle.getString("Save macro"), JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
				if (option == JOptionPane.CANCEL_OPTION || option == JOptionPane.CLOSED_OPTION) {
					return;
				}
				if (option == JOptionPane.YES_OPTION) {
					isRunning = false;

					Stack<ImageOperation> newOperations = MacroActions.deepCopy(target.getImage().getCurrentOperations());
					saveMacro(newOperations);
				}
			}

			JFileChooser fileChooser = new JFileChooser();
			int result = fileChooser.showOpenDialog(target);

			if (result == JFileChooser.APPROVE_OPTION) {
				try {
					String macroFilePath = fileChooser.getSelectedFile().getCanonicalPath();
					FileInputStream fileIn = new FileInputStream(macroFilePath);
					ObjectInputStream objIn = new ObjectInputStream(fileIn);

					@SuppressWarnings("unchecked")
					// Operations file is taken from a saved file (if any), and saved to a stack that holds ImageOperations
					Stack<ImageOperation> opsFromFile = (Stack<ImageOperation>) objIn.readObject();
					StringBuilder builder = new StringBuilder();
					builder.append(bundle.getString("Apply Macro?")).append("\n\n");
					for (ImageOperation operation : opsFromFile) {
						builder.append(operation.getName()).append("\n");
					}
					int option = JOptionPane.showConfirmDialog(parentFrame, builder.toString(),
							bundle.getString("Apply Macro?"), JOptionPane.OK_CANCEL_OPTION);

					if (option == JOptionPane.OK_OPTION) {
						for (ImageOperation operation : opsFromFile) {
							target.getImage().apply(operation);
						}
					}

					objIn.close();
					fileIn.close();

				} catch (ClassCastException ex) {
					JOptionPane.showMessageDialog(parentFrame, bundle.getString("Invalid macro file"), bundle.getString("ERROR"), JOptionPane.ERROR_MESSAGE);
				} catch (IOException ex) {
					JOptionPane.showMessageDialog(parentFrame, bundle.getString("Could not read macro"), bundle.getString("ERROR"), JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(parentFrame, bundle.getString("Could not load macro"), bundle.getString("ERROR"), JOptionPane.ERROR_MESSAGE);
				}
			}
			target.repaint();

			target.getParent()
					.revalidate();
		}
	}

	/**
	 * <p>
	 * Action to start recording the users actions
	 * </p>
	 *
	 * @see EditableImage#open(String)
	 */
	public class MacroStartRecording extends ImageAction {

		/**
		 * <p>
		 * Create a new MacroStartRecording action.
		 * </p>
		 *
		 * @param name The name of the action (ignored if null).
		 * @param icon An icon to use to represent the action (ignored if null).
		 * @param desc A brief description of the action (ignored if null).
		 * @param mnemonic A mnemonic key to use as a shortcut (ignored if
		 * null).
		 */
		MacroStartRecording(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			if (!target.getImage().hasImage()) {
				JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
				return;
			}

			if (isRunning) {
				JOptionPane.showMessageDialog(parentFrame, bundle.getString("Macro Already Recording"), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
			} else {
				isRunning = true;

				MacroActions.originalOperations = MacroActions.deepCopy(target.getImage().getCurrentOperations());
				if (testing) {
					System.out.println("The grabbed operations:" + originalOperations);
				}
				// pop up say  recording
				JFrame frame = new JFrame();
				JOptionPane.showMessageDialog(frame, bundle.getString("Recording Macro"));
			}
		}
	}

	/**
	 * <p>
	 * Action to stop the macro recording and save it.
	 * </p>
	 *
	 * @see EditableImage#save()
	 */
	public class MacroStopRecording extends ImageAction {

		/**
		 * <p>
		 * Create a new MacroStopRecording action.
		 * </p>
		 *
		 * @param name The name of the action (ignored if null).
		 * @param icon An icon to use to represent the action (ignored if null).
		 * @param desc A brief description of the action (ignored if null).
		 * @param mnemonic A mnemonic key to use as a shortcut (ignored if
		 * null).
		 */
		MacroStopRecording(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		public void actionPerformed(ActionEvent e) {
			//System.out.println(">>> Stop Macro action fired");

			if (!isRunning) {
				JOptionPane.showMessageDialog(parentFrame, bundle.getString("No macro recording"),
						bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
				return;
			}

			isRunning = false;

			Stack<ImageOperation> newOperations = MacroActions.deepCopy(target.getImage().getCurrentOperations());
			if (testing) {
				System.out.println("Original Operations: " + MacroActions.originalOperations.toString());
			}

			if (newOperations.size() == MacroActions.originalOperations.size()) {
				if (testing) {
					System.out.println("Lists are same size");
				}
			} else {
				if (testing) {
					System.out.println("New Operations (before loop): " + newOperations.toString());
				}
				for (int i = 0; i < MacroActions.originalOperations.size(); i++) {
					newOperations.pop();
				}
			}
			if (testing) {
				System.out.println("New Operations (after loop): " + newOperations.toString());
			}

			// Pannel asking to save macro
			int option = JOptionPane.showConfirmDialog(parentFrame, buildActionListMessage(newOperations),
					bundle.getString("Save macro"), JOptionPane.YES_NO_OPTION);
			if (option == JOptionPane.YES_OPTION) {
				saveMacro(newOperations);
			}

		}
	}

	/**
	 * Saves macro to a file
	 */
	public void saveMacro(Stack<ImageOperation> macro) {

		JFileChooser fileChooser = new JFileChooser();

		// saves macre
		fileChooser.setDialogTitle("Save Macro");
		int userSelection = fileChooser.showSaveDialog(null);

		if (userSelection == JFileChooser.APPROVE_OPTION) {
			try {
				String macroFilepath = fileChooser.getSelectedFile().getCanonicalPath() + ".macro"; // adding macro
				// extension

				FileOutputStream fileOut = new FileOutputStream(macroFilepath);
				ObjectOutputStream objOut = new ObjectOutputStream(fileOut);
				objOut.writeObject(macro);
				objOut.close();
				fileOut.close();

				// Saved
				JOptionPane.showMessageDialog(parentFrame, bundle.getString("Macro saved"));

			} catch (Exception ex) {
				//JOptionPane.showMessageDialog(parentFrame, bundle.getString("Could not save macro"));
			}
		} else {
			//cancelled dialog
		}
	}

// shows the action list of aoperations
	public String buildActionListMessage(Stack<ImageOperation> recordedActions) {
		if (recordedActions.isEmpty()) {
			return "No actions recorded.";
		} else {
			StringBuilder message = new StringBuilder("Recorded actions:\n");
			Collections.reverse(recordedActions);
			int count = 1;
			for (ImageOperation operation : recordedActions) {
				message.append(count + ". ").append(operation.getName()).append("\n");
				count++;
			}
			return message.toString();
		}
	}
}
