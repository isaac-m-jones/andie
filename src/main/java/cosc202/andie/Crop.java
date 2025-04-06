/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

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

	public Crop(Rectangle selection) {
		this.selection = selection;
	}

	@Override
	public BufferedImage apply(BufferedImage input) {

		if (input == null) {
			JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
			return null;
		}

		BufferedImage output = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());
		
		System.out.println("crop class APPLY");

		return output;
	}

}
