package cosc202.andie;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JMenu;
import javax.swing.JMenuItem;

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
        actions.add(new BrightnessAction("Brightness UP", null, "Increase the Image Brightness", KeyEvent.VK_U, 25));
        actions.add(new BrightnessAction("Brightness DOWN", null, "Decrease the Image Brightness", KeyEvent.VK_D, -25));

        actions.add(new ColourChannelCyclingAction("Cycle: GBR", null, "Cycle RGB to GBR", KeyEvent.VK_1, 0));
        actions.add(new ColourChannelCyclingAction("Cycle: BRG", null, "Cycle RGB to BRG", KeyEvent.VK_1, 1));
        actions.add(new ColourChannelCyclingAction("Cycle: RBG", null, "Cycle RGB to RBG", KeyEvent.VK_1, 2));
        actions.add(new ColourChannelCyclingAction("Cycle: BGR", null, "Cycle RGB to BGR", KeyEvent.VK_1, 3));
        actions.add(new ColourChannelCyclingAction("Cycle: GRB", null, "Cycle RGB to GRB", KeyEvent.VK_1, 4));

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
            target.repaint();
            target.getParent().revalidate();
        }

    }

    public class BrightnessAction extends ImageAction {

        private final int brightNum;

        BrightnessAction(String name, ImageIcon icon, String desc, Integer mnemonic, int brightNum) {
            super(name, icon, desc, mnemonic);
            this.brightNum = brightNum;
        }
        
        @Override
        public void actionPerformed(ActionEvent e) {
            target.getImage().apply(new Brightness(brightNum));
            target.repaint();
            target.getParent().revalidate();
        }
    }

}
