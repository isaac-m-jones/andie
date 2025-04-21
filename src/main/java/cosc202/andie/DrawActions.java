/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.util.*;
import java.awt.event.*;
import javax.swing.*;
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
		actions.add(new DrawEllipse(bundle.getString("RECTANGLE"), null, bundle.getString("DRAW RECTANGLE"), null));
		actions.add(new DrawLine(bundle.getString("RECTANGLE"), null, bundle.getString("DRAW RECTANGLE"), null));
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
}
