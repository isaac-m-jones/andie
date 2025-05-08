package cosc202.andie;

import static cosc202.andie.ImageAction.target;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.swing.Action;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSlider;

import util.LanguageUtil;

/**
 * <p>
 * Actions provided by the Colour menu.
 * </p>
 *
 * <p>
 * The Colour menu contains actions that affect the colour of each pixel
 * directly without reference to the rest of the image. This includes conversion
 * to greyscale in the sample code, but more operations will need to be added.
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
public class ColourActions {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();
//will
    /**
     * A list of actions for the Colour menu.
     */
    protected ArrayList<Action> actions;

    /**
     * <p>
     * Create a set of Colour menu actions.
     * </p>
     */
    public ColourActions() {
        actions = new ArrayList<>();
        actions.add(new ConvertToGreyAction(bundle.getString("GREYSCALE"), null, bundle.getString("CONVERT TO GREYSCALE"), KeyEvent.VK_G));
        actions.add(new ImageInversionAction(bundle.getString("INVERT IMAGE"), null, bundle.getString("INVERT IMAGE"), KeyEvent.VK_I));
        actions.add(new BrightnessAction(bundle.getString("BRIGHTNESS"), null, bundle.getString("CHANGE BRIGHTNESS"), KeyEvent.VK_U));
//        actions.add(new BrightnessAction("Brightness DOWN", null, "Decrease the Image Brightness", KeyEvent.VK_D, -25));

        actions.add(new ColourChannelCyclingAction(bundle.getString("CYCLE: GBR"), null, bundle.getString("CYCLE RGB TO GBR"), KeyEvent.VK_1, 0));
        actions.add(new ColourChannelCyclingAction(bundle.getString("CYCLE: BRG"), null, bundle.getString("CYCLE RGB TO BRG"), KeyEvent.VK_1, 1));
        actions.add(new ColourChannelCyclingAction(bundle.getString("CYCLE: RBG"), null, bundle.getString("CYCLE RGB TO RBG"), KeyEvent.VK_1, 2));
        actions.add(new ColourChannelCyclingAction(bundle.getString("CYCLE: BGR"), null, bundle.getString("CYCLE RGB TO BGR"), KeyEvent.VK_1, 3));
        actions.add(new ColourChannelCyclingAction(bundle.getString("CYCLE: GRB"), null, bundle.getString("CYCLE RGB TO GRB"), KeyEvent.VK_1, 4));

    }

    /**
     * <p>
     * Create a menu containing the list of Colour actions.
     * </p>
     *
     * @return The colour menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(bundle.getString("COLOUR"));

        for (Action action : actions) {
            fileMenu.add(new JMenuItem(action));
        }

        return fileMenu;
    }

    /**
     * <p>
     * Action to convert an image to greyscale.
     * </p>
     *
     * @see ConvertToGrey
     */
    public class ConvertToGreyAction extends ImageAction {

        /**
         * <p>
         * Create a new convert-to-grey action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        ConvertToGreyAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the convert-to-grey action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the ConvertToGreyAction is triggered.
         * It changes the image to greyscale.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            target.getImage().apply(new ConvertToGrey());
			target.getImage().change(true);
            target.repaint();
            target.getParent().revalidate();
        }

    }

    public class ImageInversionAction extends ImageAction {

        /**
         * <p>
         * Create a new image inversion action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        ImageInversionAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the image inversion action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the ImageInversionAction is triggered.
         * It changes the inverts the images colours.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            target.getImage().apply(new ImageInversion());
			target.getImage().change(true);
            target.repaint();
            target.getParent().revalidate();
        }

    }

    /**
     * <p>
     * Action to cycle throught the colours.
     * </p>
     *
     * @see ConvertToGrey
     */
    public class ColourChannelCyclingAction extends ImageAction {

        private int cycleMode;

        /**
         * <p>
         * Create a new colour channel cycling action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        ColourChannelCyclingAction(String name, ImageIcon icon, String desc, Integer mnemonic, int cycleMode) {
            super(name, icon, desc, mnemonic);
            this.cycleMode = cycleMode;

        }

        /**
         * <p>
         * Callback for when the colour channel cycling action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the ColourChannelCycling is triggered.
         * It ccycles through the different colours.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            target.getImage().apply(new ColourChannelCycling(cycleMode));
			target.getImage().change(true);
            target.repaint();
            target.getParent().revalidate();
        }

    }

    public class BrightnessAction extends ImageAction {

        BrightnessAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int bright = 0;
            int con = 0;
            
            JSlider jsB = new JSlider(-100, 100, 0);
            JSlider jsC = new JSlider(-100, 100, 0);
            JLabel jlB = new JLabel(bundle.getString("BRIGHTNESS"));
            JLabel jlC = new JLabel(bundle.getString("CONTRAST"));
            Box bB = new Box(BoxLayout.PAGE_AXIS);
            String[] saB = {bundle.getString("APPLY"), bundle.getString("CANCEL")};
            
            bB.add(jlB);
            bB.add(jsB);
            bB.add(jlC);
            bB.add(jsC);

            int option = JOptionPane.showOptionDialog(null, bB, bundle.getString("BRIGHTNESS AND CONTRAST"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, saB, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                bright = jsB.getValue();
                con = jsC.getValue();
            }

            // Create and apply the filter
            try {
                target.getImage().apply(new Brightness(bright, con));
				target.getImage().change(true);
                target.repaint();
                target.getParent().revalidate();
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }

        }
    }
    

}
