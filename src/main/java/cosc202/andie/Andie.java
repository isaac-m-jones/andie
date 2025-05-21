package cosc202.andie;

import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.chrono.ThaiBuddhistChronology;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.imageio.ImageIO;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;

import static cosc202.andie.ImageAction.target;
import util.LanguageUtil;

/**
 * <p>
 * Main class for A Non-Destructive Image Editor (ANDIE).
 * </p>
 *
 * <p>
 * This class is the entry point for the program. It creates a Graphical User
 * Interface (GUI) that provides access to various image editing and processing
 * operations.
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
public class Andie {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	/**
	 * <p>
	 * Launches the main GUI for the ANDIE program.
	 * </p>
	 *
	 * <p>
	 * This method sets up an interface consisting of an active image (an
	 * {@code ImagePanel}) and various menus which can be used to trigger
	 * operations to load, save, edit, etc. These operations are implemented
	 * {@link ImageOperation}s and triggered via {@code ImageAction}s grouped by
	 * their general purpose into menus.
	 * </p>
	 *
	 * @see ImagePanel
	 * @see ImageAction
	 * @see ImageOperation
	 * @see FileActions
	 * @see EditActions
	 * @see ViewActions
	 * @see FilterActions
	 * @see ColourActions
	 *
	 * @throws Exception if something goes wrong.
	 */
	private static void createAndShowGUI() throws Exception {
		// Set up the main GUI frame
		JFrame frame = new JFrame(bundle.getString("ANDIE"));

		Image image = ImageIO.read(Andie.class.getClassLoader().getResource("icon.png"));
		frame.setIconImage(image);
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

		WindowAdapter exitListener = new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				if (target.getImage().hasChanges()) {
					int option = JOptionPane.showConfirmDialog(null, bundle.getString("SAVE BEFORE EXITING?"), bundle.getString("WARNING"), JOptionPane.YES_NO_CANCEL_OPTION);

					if (option == JOptionPane.YES_OPTION) {
						try {
							target.getImage().save();
						} catch (Exception ex) {
							Logger.getLogger(FileActions.class.getName()).log(Level.SEVERE, null, ex);
						}
					}
					if (option == JOptionPane.CANCEL_OPTION) {
						return;
					} else {
						System.exit(0);
					}
				}
				System.exit(0);
			}
		};

		frame.addWindowListener(exitListener);

		// The main content area is an ImagePanel
		ImagePanel imagePanel = new ImagePanel();
		ImageAction.setTarget(imagePanel);
		JScrollPane scrollPane = new JScrollPane(imagePanel);

		frame.add(scrollPane, BorderLayout.CENTER);

		// Add in menus for various types of action the user may perform.
		JMenuBar menuBar = new JMenuBar();

		// File menus are pretty standard, so things that usually go in File menus go here.
		FileActions fileActions = new FileActions();
		menuBar.add(fileActions.createMenu());

		// Likewise Edit menus are very common, so should be clear what might go here.
		EditActions editActions = new EditActions();
		menuBar.add(editActions.createMenu());

		// View actions control how the image is displayed, but do not alter its actual content
		ViewActions viewActions = new ViewActions();
		menuBar.add(viewActions.createMenu());

		// Transform actions can rezie, rotate, flip, crop the image
		TransformActions transformActions = new TransformActions();
		menuBar.add(transformActions.createMenu());

		// Filters apply a per-pixel operation to the image, generally based on a local window
		FilterActions filterActions = new FilterActions();
		menuBar.add(filterActions.createMenu());

		// Actions that affect the representation of colour in the image
		ColourActions colourActions = new ColourActions();
		menuBar.add(colourActions.createMenu());

		// Drawing actions for different shapes (rectangles, ovals, lines)
		DrawActions drawActions = new DrawActions();
		menuBar.add(drawActions.createMenu());
		
		// Macro actions apply different actions and save them
		MacroActions macroActions = new MacroActions(frame);
		menuBar.add(macroActions.createMenu());

		// Option to change language 
		LanguageActions languageActions = new LanguageActions();
		menuBar.add(languageActions.createMenu());

		frame.setJMenuBar(menuBar);
		
		
		//  ** Add the toolbar **
		JToolBar toolBar = new JToolBar();

		toolBar.add(createButtonWithIcon(fileActions.actions2.get(0), "src/icons/open.png", bundle.getString("OPEN A FILE")));
		toolBar.add(createButtonWithIcon(fileActions.actions2.get(1), "src/icons/save.png", bundle.getString("SAVE")));
		toolBar.add(createButtonWithIcon(editActions.actions.get(0), "src/icons/undo.png", bundle.getString("UNDO")));
		toolBar.add(createButtonWithIcon(editActions.actions.get(1), "src/icons/redo.png", bundle.getString("REDO")));
		toolBar.add(createButtonWithIcon(viewActions.actions.get(0), "src/icons/zoom-in.png", bundle.getString("ZOOM IN")));
		toolBar.add(createButtonWithIcon(viewActions.actions.get(1), "src/icons/zoom-out.png", bundle.getString("ZOOM OUT")));
		toolBar.add(createButtonWithIcon(MacroActions.actions.get(0), "src/icons/upload.png", bundle.getString("LOAD")));
		toolBar.add(createButtonWithIcon(MacroActions.actions.get(1), "src/icons/rec.png", bundle.getString("REC")));
		toolBar.add(createButtonWithIcon(MacroActions.actions.get(2), "src/icons/stop.png", bundle.getString("STOP")));

		// Add the toolbar to the frame at the top
		frame.add(toolBar, BorderLayout.NORTH);

		frame.pack();

		frame.setVisible(true);
	}

	private static ImageIcon resizeIcon(String iconPath, int width, int height) {
		ImageIcon icon = new ImageIcon(iconPath);
		Image image = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
		return new ImageIcon(image);
	}

	private static JButton createButtonWithIcon(Action action, String iconPath, String tooltip) {
		JButton button = new JButton(action); // Create button with action
		button.setIcon(resizeIcon(iconPath, 24, 24)); // Resize the icon to 24x24 pixels
		button.setToolTipText(tooltip); // Set the tooltip
		button.setText("");
		return button;
	}

	/**
	 * <p>
	 * Main entry point to the ANDIE program.
	 * </p>
	 *
	 * <p>
	 * Creates and launches the main GUI in a separate thread. As a result, this
	 * is essentially a wrapper around {@code createAndShowGUI()}.
	 * </p>
	 *
	 * @param args Command line arguments, not currently used
	 * @throws Exception If something goes awry
	 * @see #createAndShowGUI()
	 */
	public static void main(String[] args) throws Exception {
		javax.swing.SwingUtilities.invokeLater(() -> {
			try {
				createAndShowGUI();
			} catch (Exception ex) {
				ex.printStackTrace();
				System.exit(1);
			}
		});
	}
}
