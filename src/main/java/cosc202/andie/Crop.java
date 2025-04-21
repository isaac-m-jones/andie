/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.ImageAction.getTarget;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;
import javax.swing.JOptionPane;
import util.LanguageUtil;

/**
 *
 * @author jonis575
 */
public class Crop implements ImageOperation, java.io.Serializable {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();
	private Rectangle selection;

	public Crop() {

		this.selection = getTarget().getSelection();

	}

	@Override
	public BufferedImage apply(BufferedImage input) {

		try {

			if (input == null) {
				JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
				return null;
			}

			//if nothing selected, warning message 'please select a region to crop first'
			if (selection == null) {
				JOptionPane.showMessageDialog(null, bundle.getString("PLEASE MAKE A SELECTION FIRST"), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
				return input;
			}

			int x = (int) selection.getX();
			int y = (int) selection.getY();
			int width = (int) selection.getWidth();
			int height = (int) selection.getHeight();

			BufferedImage output = new BufferedImage(width, height, input.getType());
			BufferedImage sub = input.getSubimage(x, y, width, height);

			output.getGraphics().drawImage(sub, 0, 0, null);

			getTarget().setSelection(null);

			return output;
		} catch (IllegalArgumentException e) {
			System.out.println("invalid selection");
			getTarget().setSelection(null);
		}
		return input;
	}
}
