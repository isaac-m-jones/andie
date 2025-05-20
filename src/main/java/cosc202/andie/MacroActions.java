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

    
    protected ArrayList<Action> macroMenuActions;
    protected boolean testing = false;

    /**
     * <p>
     * Create a set of Macro menu actions.
     * </p>
     */
    public MacroActions(JFrame parentFrame) {
        this.parentFrame = parentFrame; // Initialize the parent frame

        
        // initializing actions and action list
        macroMenuActions = new ArrayList<Action>();
        MacroLoadAction MacroLoad = new MacroLoadAction(bundle.getString("Load Macro"), null,
                bundle.getString("Load Saved Macro"), null);
        MacroStartRecording MacroStart = new MacroStartRecording(bundle.getString("Start Macro"), null,
                bundle.getString("Start New Macro Rcording"), null);
        MacroStopRecording MacroStop = new MacroStopRecording(bundle.getString("Stop Macro"), null,
                bundle.getString("Macro Recording Stopped And Saved"), null);


     

        // adding actions to list
        macroMenuActions.add(MacroLoad);
        macroMenuActions.add(MacroStart);
        macroMenuActions.add(MacroStop);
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
        for (Action action : macroMenuActions) {
            macroMenu.add(new JMenuItem(action));
        }
        return macroMenu;
    }

    /**
     * Getter method for the macro menu actions
     * 
     * @return
     */
    public ArrayList<Action> getActions() {
        return this.macroMenuActions;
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
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        MacroLoadAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        public void actionPerformed(ActionEvent e) {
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
                    builder.append(bundle.getString("Apply Macro?") + "\n\n");
                    for (ImageOperation operation : opsFromFile) {
                        builder.append(operation.getName() + "\n");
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

                } catch (Exception ex) {
                    
                    System.err.println("Could not open macro: " + ex);
                    JFrame frame = new JFrame();
                    JOptionPane.showMessageDialog(frame, bundle.getString("Couldnt Load Macro"));
                }
            }
            target.repaint();
            target.getParent().revalidate();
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
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        MacroStartRecording(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        public void actionPerformed(ActionEvent e) {
            if (isRunning) {
                JFrame frame = new JFrame();
                JOptionPane.showMessageDialog(frame, bundle.getString("Macro Already Recording"));
            } else { 
                isRunning = true;

                
                MacroActions.originalOperations = MacroActions.deepCopy(target.getImage().getCurrentOperations());
                if (testing)
                    System.out.println("The grabbed operations:" + originalOperations);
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
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        MacroStopRecording(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        public void actionPerformed(ActionEvent e) {
            //System.out.println(">>> Stop Macro action fired");

                isRunning = false;

                
                Stack<ImageOperation> newOperations = MacroActions.deepCopy(target.getImage().getCurrentOperations());
                if (testing)
                    System.out.println("Original Operations: " + MacroActions.originalOperations.toString());

                if (newOperations.size() == MacroActions.originalOperations.size()) {
                    if (testing)
                        System.out.println("Lists are same size");
                } else {
                    if (testing)
                        System.out.println("New Operations (before loop): " + newOperations.toString());
                    for (int i = 0; i < MacroActions.originalOperations.size(); i++) {
                        newOperations.pop();
                    }
                }
                if (testing)
                    System.out.println("New Operations (after loop): " + newOperations.toString());

                // Pannel asking to save macro
                int option = JOptionPane.showConfirmDialog(parentFrame, buildActionListMessage(newOperations),
                        "Save Macro", JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    saveMacro(newOperations);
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
                    JFrame frame = new JFrame();
                    JOptionPane.showMessageDialog(frame, bundle.getString("Macro Saved"));

                } catch (Exception ex) {
                    System.err.println("Could not save the macro actions:\n" + macro.toString());
                    ex.printStackTrace();
                }
            } else {
                //cancelled dialog
                if (testing)
                    System.out.println("Save operation cancelled.");
            }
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