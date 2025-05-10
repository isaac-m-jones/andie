package cosc202.andie;

import static cosc202.andie.ImageAction.target;
import java.awt.Toolkit;
import java.util.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.imageio.*;
import util.LanguageUtil;

/**
 * <p>
 * Actions provided by the File menu.
 * </p>
 *
 * <p>
 * The File menu is very common across applications, and there are several items
 * that the user will expect to find here. Opening and saving files is an
 * obvious one, but also exiting the program.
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

/*my nuts are itchy
 */
public class FileActions {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();
    private static JMenuItem jm;

    /**
     * A list of actions for the File menu.
     */
    protected ArrayList<Action> actions;
    protected ArrayList<Action> actions2;
    protected ArrayList<KeyStroke> shortActions;

    /**
     * <p>
     * Create a set of File menu actions.
     * </p>
     */
    public FileActions() {
        actions = new ArrayList<>();
        actions2 = new ArrayList<>();
        shortActions = new ArrayList<>();
        
        actions2.add(new FileOpenAction(bundle.getString("OPEN"), null, bundle.getString("OPEN A FILE"), KeyEvent.VK_O)); //2
        actions2.add(new FileSaveAction(bundle.getString("SAVE"), null, bundle.getString("SAVE THE FILE"), KeyEvent.VK_S)); //2
        actions.add(new FileSaveAsAction(bundle.getString("SAVE AS"), null, bundle.getString("SAVE A COPY"), KeyEvent.VK_A));
        actions2.add(new FileExportAction(bundle.getString("EXPORT"), null, bundle.getString("EXPORT IMAGE,"), KeyEvent.VK_E)); //2
        actions.add(new FileExitAction(bundle.getString("EXIT"), null, bundle.getString("EXIT THE PROGRAM"), 0));
        
        KeyStroke ctrlO = KeyStroke.getKeyStroke(KeyEvent.VK_O, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx());
        KeyStroke ctrlS = KeyStroke.getKeyStroke(KeyEvent.VK_S, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx());
        KeyStroke ctrlE = KeyStroke.getKeyStroke(KeyEvent.VK_E, Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx());
        
        shortActions.add(ctrlO);
        shortActions.add(ctrlS);
        shortActions.add(ctrlE);
    }

    /**
     * <p>
     * Create a menu containing the list of File actions.
     * </p>
     *
     * @return The File menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(bundle.getString("FILE"));
        int i = 0;
        
        for(Action action2 : actions2){
            jm = new JMenuItem(action2);
            jm.setAccelerator(shortActions.get(i));
            i++;
            fileMenu.add(jm);
        }
        for (Action action : actions) {
            fileMenu.add(new JMenuItem(action));
        }

        return fileMenu;
    }

    /**
     * <p>
     * Action to open an image from file.
     * </p>
     *
     * @see EditableImage#open(String)
     */
    public class FileOpenAction extends ImageAction {

        static int count = 0;

        /**
         * <p>
         * Create a new file-open action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileOpenAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-open action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileOpenAction is triggered. It
         * prompts the user to select a file and opens it as an image.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(target);
            if (target != null && count != 0) {
                String[] options = {bundle.getString("SAVE AND OPEN"), bundle.getString("OPEN ANYWAYS"), bundle.getString("CANCEL")};
                int option = JOptionPane.showOptionDialog(null, bundle.getString("WARNING YOU ARE ABOUT TO OPEN ANOTHER IMAGE"), bundle.getString("WARNING"), JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
                if (option == 0) {
                    try {
                        target.getImage().save();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, bundle.getString("NO IMAGE TO SAVE."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
                    }

                } else if (option == 1) {

                } else if (option == 2) {
                    return;

                }
            }
            count++;
            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String imageFilepath = fileChooser.getSelectedFile().getCanonicalPath();
                    target.getImage().open(imageFilepath);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, bundle.getString("FILE TYPE UNSUPPORTED."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
                }
            }

            target.repaint();
            target.getParent().revalidate();
        }

    }

    /**
     * <p>
     * Action to save an image to its current file location.
     * </p>
     *
     * @see EditableImage#save()
     */
    public class FileSaveAction extends ImageAction {

        /**
         * <p>
         * Create a new file-save action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileSaveAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-save action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileSaveAction is triggered. It
         * saves the image to its original filepath.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                target.getImage().save();
                target.getImage().change(false);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, bundle.getString("NO IMAGE TO SAVE."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    /**
     * <p>
     * Action to save an image to a new file location.
     * </p>
     *
     * @see EditableImage#saveAs(String)
     */
    public class FileSaveAsAction extends ImageAction {

        /**
         * <p>
         * Create a new file-save-as action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileSaveAsAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-save-as action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileSaveAsAction is triggered. It
         * prompts the user to select a file and saves the image to it.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showSaveDialog(target);

            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String imageFilepath = fileChooser.getSelectedFile().getCanonicalPath();
                    target.getImage().saveAs(imageFilepath);
                    target.getImage().change(false);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, bundle.getString("NO IMAGE TO SAVE."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
                }
            }
        }

    }

    public class FileExportAction extends ImageAction {

        FileExportAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {

            JFileChooser fileChooser = new JFileChooser();

            int result = fileChooser.showSaveDialog(target);

            if (result == JFileChooser.APPROVE_OPTION) {
                try {
                    String imageFilepath = fileChooser.getSelectedFile().getCanonicalPath();
                    File file = new File(imageFilepath);
                    String withExtension = fileChooser.getSelectedFile().getAbsolutePath() + ".png";
                    File extFile = new File(withExtension);

                    BufferedImage image = target.getImage().getCurrentImage();

                    ImageIO.write(image, "png", extFile);
                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(null, bundle.getString("NO IMAGE TO EXPORT."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);

                }
            }
        }
    }

    /**
     * <p>
     * Action to quit the ANDIE application.
     * </p>
     */
    public class FileExitAction extends AbstractAction {

        /**
         * <p>
         * Create a new file-exit action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        FileExitAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon);
            putValue(SHORT_DESCRIPTION, desc);
            putValue(MNEMONIC_KEY, mnemonic);
        }

        /**
         * <p>
         * Callback for when the file-exit action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the FileExitAction is triggered. It
         * quits the program.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            if (target.getImage().hasChanges()) {
                int option = JOptionPane.showConfirmDialog(null, bundle.getString("SAVE BEFORE EXITING?"), bundle.getString("WARNING"), JOptionPane.YES_NO_CANCEL_OPTION);

//				Check the return value from the dialog box.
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

            } else {
                System.exit(0);
            }
        }
    }
}
