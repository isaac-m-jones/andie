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
 * <p>
 * Actions provided by the Draw menu.
 * </p>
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
		actions.add(new SetColor(bundle.getString("COLOUR"), null, bundle.getString("SELECT COLOUR"), null));
		actions.add(new SetFill(bundle.getString("FILL"), null, bundle.getString("FILL OPTIONS"), null));
		actions.add(new DrawOff(bundle.getString("EXIT DRAWING"), null, bundle.getString("EXIT DRAWING MODE"), null));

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

			JDialog colorSelection = JColorChooser.createDialog(null, bundle.getString("SELECT COLOUR"), true, chooser, null, null);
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

			String[] options = {bundle.getString("OUTLINE"), bundle.getString("FILL")};

			int fill = JOptionPane.showOptionDialog(null, bundle.getString("FILL OR OUTLINE"), bundle.getString("SELECT FILL OPTION"), JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, null);

			target.setFill(fill); // 0 for no fill, 1 for fill
		}
	}
}
