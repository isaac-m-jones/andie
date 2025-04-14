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

		System.out.println("apply method");

		if (input == null) {
			JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
			return null;
		}
		
		//if nothing selected, warning message 'please select a region to crop first'
		
		
		int x = Math.max((int) selection.getX(), 0);
		int y = Math.max((int) selection.getY(), 0);
		int width = Math.min((int) selection.getWidth(), input.getWidth() - x);
		int height = Math.min((int) selection.getHeight(), input.getHeight() - y);

		BufferedImage output = new BufferedImage(width, height, input.getType());

		output = input.getSubimage(x, y, width, height);

		getTarget().setSelection(null);

		return output;
	}
}
