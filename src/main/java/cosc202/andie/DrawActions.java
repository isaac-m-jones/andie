/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.Color;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.colorchooser.AbstractColorChooserPanel;
import util.LanguageUtil;

/**
 *
 * @author isaacjones
 */
public class DrawActions {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	protected ArrayList<Action> actions;

	public DrawActions() {
		actions = new ArrayList<>();
		actions.add(new DrawRectangle(bundle.getString("RECTANGLE"), null, bundle.getString("DRAW RECTANGLE"), null));
		actions.add(new DrawEllipse(bundle.getString("ELLIPSE"), null, bundle.getString("DRAW ELLIPSE"), null));
		actions.add(new DrawLine(bundle.getString("LINE"), null, bundle.getString("DRAW LINE"), null));
		actions.add(new SetColor("colour", null, "off", null));
		actions.add(new SetFill("fill options", null, "off", null));
		actions.add(new DrawOff("off", null, "off", null));

	}

	public JMenu createMenu() {
		JMenu editMenu = new JMenu(bundle.getString("DRAW"));

		for (Action action : actions) {
			editMenu.add(new JMenuItem(action));
		}

		return editMenu;
	}

	public class DrawRectangle extends ImageAction {

		DrawRectangle(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			target.setDrawMode(1);
		}
	}

	public class DrawEllipse extends ImageAction {

		DrawEllipse(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			target.setDrawMode(2);
		}
	}

	public class DrawLine extends ImageAction {

		DrawLine(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			target.setDrawMode(3);
		}
	}

//	public class DrawOn extends ImageAction{
//		
//		DrawOn(String name, ImageIcon icon, String desc, Integer mnemonic){
//			super(name, icon, desc, mnemonic);
//		}
//		
//		@Override
//		public void actionPerformed(ActionEvent e){
//			target.setDrawMode(4);
//		}
//	}
	public class DrawOff extends ImageAction {

		DrawOff(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {
			target.setDrawMode(0);
		}
	}

	public class SetColor extends ImageAction {

		SetColor(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			//colour selection option here
			JColorChooser chooser = new JColorChooser();
			chooser.setChooserPanels(new AbstractColorChooserPanel[]{chooser.getChooserPanels()[1]});

			AbstractColorChooserPanel[] absPanels = chooser.getChooserPanels();

			JDialog colorSelection = JColorChooser.createDialog(null, "select a color", true, chooser, null, null);
			colorSelection.setVisible(true);
			Color selectedColor = chooser.getColor();

			if (selectedColor != null) {
				target.setColor(selectedColor);

			}
		}
	}

	public class SetFill extends ImageAction {

		SetFill(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		@Override
		public void actionPerformed(ActionEvent e) {

			String[] options = {"Outline (No Fill)", "Fill"};

			int fill = JOptionPane.showOptionDialog(null, "Fill or Outline Only (No Fill)", "Select Fill Option:", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, null);

			target.setFill(fill); // 0 for no fill, 1 for fill
		}
	}
}
