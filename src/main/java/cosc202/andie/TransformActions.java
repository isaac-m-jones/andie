/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.event.ActionEvent;
import java.util.*;
import javax.swing.*;
import util.LanguageUtil;

/**
 * <p>
 * Actions provided by the Transform menu.
 * </p>
 *
 * @author isaacjones
 */
public class TransformActions {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	/**
	 * A list of actions for the Transform menu.
	 */
	protected ArrayList<Action> actions;

	/**
	 * <p>
	 * Create a set of Transform menu actions.
	 * </p>
	 */
	public TransformActions() {
		actions = new ArrayList<>();
		actions.add(new Resize(bundle.getString("RESIZE"), null, bundle.getString("RESIZE IMAGE"), null));
		actions.add(new RotateRight(bundle.getString("ROTATE RIGHT"), null, bundle.getString("ROTATE 90 DEGREES RIGHT"), null));
		actions.add(new RotateLeft(bundle.getString("ROTATE LEFT"), null, bundle.getString("ROTATE 90 DEGREES LEFT"), null));
		actions.add(new RotateFull(bundle.getString("ROTATE 180 DEGREES"), null, bundle.getString("ROTATE 180 DEGREES"), null));
		actions.add(new FlipVertical(bundle.getString("FLIP VERTICALLY"), null, bundle.getString("FLIP VERTICALLY"), null));
		actions.add(new FlipHorizontal(bundle.getString("FLIP HORIZONTALLY"), null, bundle.getString("FLIP HORIZONTALLY"), null));
		actions.add(new CropAction(bundle.getString("CROP"), null, bundle.getString("SELECT A REGION TO CROP"), null));
	}

	/**
	 * <p>
	 * Create a menu containing the list of Transform actions.
	 * </p>
	 *
	 * @return The transform menu UI element.
	 */
	public JMenu createMenu() {
		JMenu editMenu = new JMenu(bundle.getString("TRANSFORM"));

		for (Action action : actions) {
			editMenu.add(new JMenuItem(action));
		}

		return editMenu;
	}

	public class FlipVertical extends ImageAction {

		public FlipVertical(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new ImageFlip(1));
			target.getImage().change(true);
			target.repaint();
			target.getParent().revalidate();
		}

	}

	public class FlipHorizontal extends ImageAction {

		public FlipHorizontal(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new ImageFlip(0));
			target.getImage().change(true);
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class Resize extends ImageAction {

		Resize(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {

			int scale = 100;

			// Determine the radius - ask the user.
			// Pop-up dialog box to ask for the radius value.
			SpinnerNumberModel scaleModel = new SpinnerNumberModel(100, 10, 1000, 5);
			JSpinner radiusSpinner = new JSpinner(scaleModel);
			int option = JOptionPane.showOptionDialog(null, radiusSpinner, bundle.getString("ENTER RESIZE SCALE (%)"), JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

			// Check the return value from the dialog box.
			if (option == JOptionPane.CANCEL_OPTION) {
				return;
			} else if (option == JOptionPane.OK_OPTION) {
				scale = scaleModel.getNumber().intValue();
			}

			target.getImage().apply(new ImageResize(scale));
			target.getImage().change(true);
			target.repaint();
			target.getParent().revalidate();

		}

	}

	public class RotateRight extends ImageAction {

		public RotateRight(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new RotateImage(1));
			target.getImage().change(true);
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class RotateLeft extends ImageAction {

		public RotateLeft(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new RotateImage(0));
			target.getImage().change(true);
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class RotateFull extends ImageAction {

		public RotateFull(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			target.getImage().apply(new RotateImage(0));
			target.getImage().apply(new RotateImage(0));
			target.getImage().change(true);
			target.repaint();
			target.getParent().revalidate();
		}
	}

	public class CropAction extends ImageAction {

		public CropAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
			super(name, icon, desc, mnemonic);
		}

		/**
		 *
		 * @param e
		 */
		@Override
		public void actionPerformed(ActionEvent e) {

			target.setCropMode(true);
		}
	}
}
