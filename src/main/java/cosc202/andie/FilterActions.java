package cosc202.andie;

import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import util.LanguageUtil;

/**
 * <p>
 * Actions provided by the Filter menu.
 * </p>
 *
 * <p>
 * The Filter menu contains actions that update each pixel in an image based on
 * some small local neighbourhood. This includes a mean filter (a simple blur)
 * in the sample code, but more operations will need to be added.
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
public class FilterActions {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();

    /**
     * A list of actions for the Filter menu.
     */
    protected ArrayList<Action> actions;

    /**
     * <p>
     * Create a set of Filter menu actions.
     * </p>
     */
    public FilterActions() {
        actions = new ArrayList<>();
        actions.add(new MeanFilterAction(bundle.getString("MEAN FILTER"), null, bundle.getString("APPLY A MEAN FILTER"), KeyEvent.VK_M));
        actions.add(new SharpenFilterAction(bundle.getString("SHARPEN FILTER"), null, bundle.getString("APPLY A SHARPEN FILTER"), KeyEvent.VK_M));
        actions.add(new MedianFilterAction(bundle.getString("MEDIAN FILTER"), null, bundle.getString("APPLY A MEDIAN FILTER"), KeyEvent.VK_M));
        actions.add(new GaussianBlurAction(bundle.getString("GAUASSIAN BLUR"), null, bundle.getString("APPLY A GAUASSIAN BLUR"), KeyEvent.VK_M));
        actions.add(new RandomScatteringAction(bundle.getString("RANDOM SCATTERING"), null, bundle.getString("APPLY RANDOM SCATTERING"), null));
        actions.add(new BlockAveragingAction(bundle.getString("BLOCK AVERAGING"), null, bundle.getString("APPLY BLOCK AVERAGING"), KeyEvent.VK_M));
        actions.add(new EmbossFilterAction(bundle.getString("EMBOSS FILTER"), null, bundle.getString("APPLY A EMBOSS FILTER"), KeyEvent.VK_M));
        actions.add(new EdgeDetectionFilterAction(bundle.getString("EDGE DETECTION FILTER"), null, bundle.getString("APPLY A EDGE DETECTION FILTER"), KeyEvent.VK_M));
        actions.add(new SepiaFilterAction(bundle.getString("SEPIA FILTER"), null, bundle.getString("APPLY A SEPIA FILTER"), KeyEvent.VK_M));
    }

    /**
     * <p>
     * Create a menu containing the list of Filter actions.
     * </p>
     *
     * @return The filter menu UI element.
     */
    public JMenu createMenu() {
        JMenu fileMenu = new JMenu(bundle.getString("FILTER"));

        for (Action action : actions) {
            fileMenu.add(new JMenuItem(action));
        }

        return fileMenu;
    }

    /**
     * <p>
     * Action to blur an image with a mean filter.
     * </p>
     *
     * @see MeanFilter
     */
    public class MeanFilterAction extends ImageAction {

        /**
         * <p>
         * Create a new mean-filter action.
         * </p>
         *
         * @param name The name of the action (ignored if null).
         * @param icon An icon to use to represent the action (ignored if null).
         * @param desc A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if
         * null).
         */
        MeanFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Callback for when the convert-to-grey action is triggered.
         * </p>
         *
         * <p>
         * This method is called whenever the MeanFilterAction is triggered. It
         * prompts the user for a filter radius, then applies an appropriately
         * sized {@link MeanFilter}.
         * </p>
         *
         * @param e The event triggering this callback.
         */
        @Override
        public void actionPerformed(ActionEvent e) {

            // Determine the radius - ask the user.
            int radius = 1;

            // Pop-up dialog box to ask for the radius value.
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 10, 1);
            JSpinner radiusSpinner = new JSpinner(radiusModel);
            int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("ENTER FILTER RADIUS"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                radius = radiusModel.getNumber().intValue();
            }

            // Create and apply the filter
            try {
                target.getImage().apply(new MeanFilter(radius));
                target.repaint();
                target.getParent().revalidate();
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }
        }

    }

    public class SharpenFilterAction extends ImageAction {

        public SharpenFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         *
         * @param e
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            try {
                target.getImage().apply(new SharpenFilter());
                target.repaint();
                target.getParent().revalidate();
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }
        }

    }
    
    public class MedianFilterAction extends ImageAction {

        public MedianFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         *
         * @param e
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            int radius = 1;

            // Pop-up dialog box to ask for the radius value.
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 5, 1);
            JSpinner radiusSpinner = new JSpinner(radiusModel);
            int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("ENTER FILTER RADIUS"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                radius = radiusModel.getNumber().intValue();
            }
            try {
                target.getImage().apply(new MedianFilter(radius));
                target.repaint();
                target.getParent().revalidate();

            } catch (java.lang.NullPointerException np) {

                JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }

        
    

    ////throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
        
        
    }
    
    public class GaussianBlurAction extends ImageAction {

        public GaussianBlurAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         *
         * @param e
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            int radius = 1;

            // Pop-up dialog box to ask for the radius value.
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 5, 1);
            JSpinner radiusSpinner = new JSpinner(radiusModel);
            int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("ENTER FILTER RADIUS"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                radius = radiusModel.getNumber().intValue();
            }
            try {
                target.getImage().apply(new GaussianBlur(radius));
                target.repaint();
                target.getParent().revalidate();
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

        }

    }

    public class RandomScatteringAction extends ImageAction {

        public RandomScatteringAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int radius = 1;

            // Pop-up dialog box to ask for the radius value.
            SpinnerNumberModel radiusModel = new SpinnerNumberModel(1, 1, 5, 1);
            JSpinner radiusSpinner = new JSpinner(radiusModel);

            int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("ENTER FILTER RADIUS"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;

            } else if (option == JOptionPane.OK_OPTION) {

                radius = radiusModel.getNumber().intValue();
            }
            try {
                target.getImage().apply(new RandomScattering(radius));
                target.repaint();
                target.getParent().revalidate();

            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }
        }
    }

    public class BlockAveragingAction extends ImageAction {

        public BlockAveragingAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         *
         * @param e
         */
        @Override
        public void actionPerformed(ActionEvent e) {
            int width = 1;
            int height = 1;

            // Create spinners for block width and height
            SpinnerNumberModel widthModel = new SpinnerNumberModel(1, 1, 100, 1); // Min 1, Max 100
            JSpinner widthSpinner = new JSpinner(widthModel);
            SpinnerNumberModel heightModel = new SpinnerNumberModel(1, 1, 100, 1); // Min 1, Max 100
            JSpinner heightSpinner = new JSpinner(heightModel);

            // Create a panel to hold the spinners
            JPanel panel = new JPanel();
            panel.add(new JLabel("Block Width:"));
            panel.add(widthSpinner);
            panel.add(new JLabel("Block Height:"));
            panel.add(heightSpinner);

            int option = JOptionPane.showConfirmDialog(null, panel, "Enter Block Size", JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

            // Check the return value from the dialog box.
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                width = widthModel.getNumber().intValue();
                height = heightModel.getNumber().intValue();
            }
            try {
                target.getImage().apply(new BlockAveraging(width, height));
                target.repaint();
                target.getParent().revalidate();
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

        }
    }

    public class EmbossFilterAction extends ImageAction {

        public EmbossFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            int input = 0;
            String enter = bundle.getString("ENTER EMBOSS VERSION");
//            SpinnerNumberModel inputModel = new SpinnerNumberModel(1, 1, 8, 1);
//            JSpinner inputSpinner = new JSpinner(inputModel);
            String[] optionsStrings = {bundle.getString("VERSION 1"), bundle.getString("VERSION 2"), bundle.getString("VERSION 3"), bundle.getString("VERSION 4"), bundle.getString("VERSION 5"), bundle.getString("VERSION 6"), bundle.getString("VERSION 7"), bundle.getString("VERSION 8")};
            JComboBox<String> options = new JComboBox<String>(optionsStrings);
            int option = JOptionPane.showOptionDialog(null, options,enter, JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);
            if (option == JOptionPane.CANCEL_OPTION) {
                return;
            } else if (option == JOptionPane.OK_OPTION) {
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 1")) {
                    input = 1;
                }
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 2")) {
                    input = 2;
                }
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 3")) {
                    input = 3;
                }
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 4")) {
                    input = 4;
                }
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 5")) {
                    input = 5;
                }
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 6")) {
                    input = 6;
                }
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 7")) {
                    input = 7;
                }
                if ((String) options.getSelectedItem() == bundle.getString("VERSION 8")) {
                    input = 8;
                }

            }

            try {
                if (input != 0) {
                    target.getImage().apply(new EmbossFilter(input));
                    target.repaint();
                    target.getParent().revalidate();
                }
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }

        }

    }

    public class EdgeDetectionFilterAction extends ImageAction {

        public EdgeDetectionFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            int input = 0;
            //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            try {
                String[] options = {bundle.getString("HORIZONTAL"), bundle.getString("VERTICAL"), bundle.getString("COMBINED")};
                int option = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE SELECT AN EDGE DETECTION FILTER"), bundle.getString("PLEASE SELECT AN EDGE DETECTION FILTER"), JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

                if (option == 2) {
                    System.out.println("Combined");
                    input = 3;

                } else if (option == 0) {
                    System.out.println("Horitzontal ");
                    input = 1;
                } else if (option == 1) {
                    System.out.println("Vertical");
                    input = 2;
                }
                if (input != 0) {
                    System.out.println(input);
                    target.getImage().apply(new EdgeDetectionFilters(input));
                    target.repaint();
                    target.getParent().revalidate();
                }
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }

        }

    }

    public class SepiaFilterAction extends ImageAction {

        public SepiaFilterAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                target.getImage().apply(new SepiaFilter());
                target.repaint();
                target.getParent().revalidate();
            } catch (java.lang.NullPointerException np) {
                int error = JOptionPane.showOptionDialog(null, bundle.getString("PLEASE OPEN AN IMAGE BEFORE USING A FILTER"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
            }
//throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

    }

}
