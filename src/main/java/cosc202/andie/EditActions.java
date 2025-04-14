package cosc202.andie;

import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import util.LanguageUtil;

/**
 * <p>
 * Actions provided by the Edit menu.
 * </p>
 *
 * <p>
 * The Edit menu is very common across a wide range of applications. There are a
 * lot of operations that a user might expect to see here. In the sample code
 * there are Undo and Redo actions, but more may need to be added.
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Steven Mills
 * @version 1.0
 */
public class EditActions {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	/**
	 * A list of actions for the Edit menu.
	 */
	protected ArrayList<Action> actions;

	/**
	 * <p>
	 * Create a set of Edit menu actions.
	 * </p>
	 */
	public EditActions() {
		actions = new ArrayList<>();
		actions.add(new UndoAction(bundle.getString("UNDO"), null, bundle.getString("UNDO"), KeyEvent.VK_Z));
		actions.add(new RedoAction(bundle.getString("REDO"), null, bundle.getString("REDO"), KeyEvent.VK_Y));
		actions.add(new Resize(bundle.getString("RESIZE"), null, bundle.getString("RESIZE IMAGE"), null));
		actions.add(new RotateRight(bundle.getString("ROTATE RIGHT"), null, bundle.getString("ROTATE 90 DEGREES RIGHT"), null));
		actions.add(new RotateLeft(bundle.getString("ROTATE LEFT"), null, bundle.getString("ROTATE 90 DEGREES LEFT"), null));
		actions.add(new RotateFull(bundle.getString("ROTATE 180 DEGREES"), null, bundle.getString("ROTATE 180 DEGREES"), null));
		actions.add(new FlipVertical(bundle.getString("FLIP VERTICALLY"), null, bundle.getString("FLIP VERTICALLY"), null));
		actions.add(new FlipHorizontal(bundle.getString("FLIP HORIZONTALLY"), null, bundle.getString("FLIP HORIZONTALLY"), null));
		actions.add(new CropAction(bundle.getString("CROP"), null, bundle.getString("SELECT A REGION TO CROP"), null));

	}

	/**
	 * <p>
	 * Create a menu containing the list of Edit actions.
	 * </p>
	 *
	 * @return The edit menu UI element.
	 */
	public JMenu createMenu() {
		JMenu editMenu = new JMenu(bundle.getString("EDIT"));

		for (Action action : actions) {
			editMenu.add(new JMenuItem(action));
		}

		return editMenu;
	}

	/**
	 * <p>
	 * Action to undo an {@link ImageOperation}.
	 * </p>
	 *
	 * @see EditableImage#undo()
	 */
	public class UndoAction extends ImageAction {

		/**
		 * <p>
		 * Create a new undo action.
		 * </p>
		 *
		 * @param name The name of the action (ignored if null).
		 * @param icon An icon to use to represent the action (ignored if null).
		 * @param desc A brief description of the action (ignored if null).
		 * @param mnemonic A mnemonic key to use as a shortcut (ignored if
		 * null).
		 */
		UndoAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 * <p>
		 * Callback for when the undo action is triggered.
		 * </p>
		 *
		 * <p>
		 * This method is called whenever the UndoAction is triggered. It undoes
		 * the most recently applied operation.
		 * </p>
		 *
		 * @param e The event triggering this callback.
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				target.getImage().undo();
				target.repaint();
				target.getParent().revalidate();

			} catch (EmptyStackException ex) {
			}
		}
	}

	/**
	 * <p>
	 * Action to redo an {@link ImageOperation}.
	 * </p>
	 *
	 * @see EditableImage#redo()
	 */
	public class RedoAction extends ImageAction {

		/**
		 * <p>
		 * Create a new redo action.
		 * </p>
		 *
		 * @param name The name of the action (ignored if null).
		 * @param icon An icon to use to represent the action (ignored if null).
		 * @param desc A brief description of the action (ignored if null).
		 * @param mnemonic A mnemonic key to use as a shortcut (ignored if
		 * null).
		 */
		RedoAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 * <p>
		 * Callback for when the redo action is triggered.
		 * </p>
		 *
		 * <p>
		 * This method is called whenever the RedoAction is triggered. It redoes
		 * the most recently undone operation.
		 * </p>
		 *
		 * @param e The event triggering this callback.
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			try {
				target.getImage().redo();
				target.repaint();
				target.getParent().revalidate();
			} catch (EmptyStackException ex) {
			}
		}
	}

	public class FlipVertical extends ImageAction {

		public FlipVertical(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new ImageFlip(1));
			target.repaint();
			target.getParent().revalidate();
		}

	}

	public class FlipHorizontal extends ImageAction {

		public FlipHorizontal(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new ImageFlip(0));
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class Resize extends ImageAction {

		Resize(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {

			int scale = 100;

			// Determine the radius - ask the user.
			// Pop-up dialog box to ask for the radius value.
			SpinnerNumberModel scaleModel = new SpinnerNumberModel(100, 10, 1000, 5);
			JSpinner radiusSpinner = new JSpinner(scaleModel);
			int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("ENTER RESIZE SCALE (%)"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

			// Check the return value from the dialog box.
			if (option == JOptionPane.CANCEL_OPTION) {
				return;
			} else if (option == JOptionPane.OK_OPTION) {
				scale = scaleModel.getNumber().intValue();
			}

			target.getImage().apply(new ImageResize(scale));
			target.repaint();
			target.getParent().revalidate();

//            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
		}

	}

	public class RotateRight extends ImageAction {

		public RotateRight(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new RotateImage(1));
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class RotateLeft extends ImageAction {

		public RotateLeft(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new RotateImage(0));
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class RotateFull extends ImageAction {

		public RotateFull(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new RotateImage(0));
			target.getImage().apply(new RotateImage(0));
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class CropAction extends ImageAction {

		public CropAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			int option = JOptionPane.showOptionDialog(null, bundle.getString("CONFIRM CROP?"), null, JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

//						 Check the return value from the dialog box.
			if (option == JOptionPane.CANCEL_OPTION) {
				return;
			} else if (option == JOptionPane.OK_OPTION) {
				target.getImage().apply(new Crop());
				
				target.repaint();
				target.revalidate();
				
			}
			
			target.setSelection(null);

		}
	}

	public class DrawAction extends ImageAction {

		public DrawAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
		}

	}
}
