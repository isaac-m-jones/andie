package cosc202.andie;

import java.util.ArrayList;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import util.LanguageUtil;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author bucjo818
 */
public class LanguageActions {
     Properties properties = new Properties();
    private static final ResourceBundle bundle = LanguageUtil.getBundle();

	/**
	 * A list of actions for the Edit menu.
	 */
	protected ArrayList<Action> actions;
    
   public  LanguageActions(){
        actions = new ArrayList<>();
       actions.add(new ChangeLangActionEn(bundle.getString("ENGLISH"),null,bundle.getString("CHANGE LANGUAGE TO ENGLISH"),null));
       actions.add(new ChangeLangActionDe(bundle.getString("GERMAN"),null,bundle.getString("CHANGE LANGUAGE TO GERMAN"),null));
   
   }
    public class ChangeLangActionEn extends ImageAction {

        public ChangeLangActionEn(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        

        @Override
        public void actionPerformed(ActionEvent ae) {
            Locale locale = Locale.forLanguageTag("en");
            Locale.setDefault(locale);
           
            try {
                FileInputStream in = new FileInputStream("language.properties");
                properties.load(in);
                properties.setProperty("language","en");
                properties.setProperty("region","nz");
                
                 FileOutputStream out = new FileOutputStream("language.properties");
                 properties.store(out,"Updated");
                
               int error = JOptionPane.showOptionDialog(null,bundle.getString("RESTART TO CHANGE LANGUAGE"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
                //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            } catch (FileNotFoundException ex) {
               System.out.println("Could not find language properties file");
            } catch (IOException ex) {
                Logger.getLogger(LanguageActions.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

       
        
        
        
    }
    
    public class ChangeLangActionDe extends ImageAction {

        public ChangeLangActionDe(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        

        @Override
        public void actionPerformed(ActionEvent ae) {
            Locale locale = Locale.forLanguageTag("");
            Locale.setDefault(locale);
            try {
                FileInputStream in = new FileInputStream("language.properties");
                properties.load(in);
                properties.setProperty("language","de");
                properties.setProperty("region","de");
                
                 FileOutputStream out = new FileOutputStream("language.properties");
                 properties.store(out,"Updated");
                 int error = JOptionPane.showOptionDialog(null,bundle.getString("RESTART TO CHANGE LANGUAGE"), null, JOptionPane.CLOSED_OPTION, JOptionPane.WARNING_MESSAGE, null, null, null);
                
                //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            } catch (FileNotFoundException ex) {
               System.out.println("Could not find language properties file");
            } catch (IOException ex) {
                Logger.getLogger(LanguageActions.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
    }
       
    public JMenu createMenu() {
		JMenu editMenu = new JMenu(bundle.getString("LANGUAGE"));

		for (Action action : actions) {
			editMenu.add(new JMenuItem(action));
		}

		return editMenu;
	}

    
}
