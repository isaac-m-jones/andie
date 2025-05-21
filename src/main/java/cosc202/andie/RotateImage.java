/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;

import util.LanguageUtil;

/**
 * <p>
 * ImageOperation to apply left or right 90 degree rotations or 180 degree
 * rotations.
 * </p>
 *
 * @author isaacjones
 */
public class RotateImage implements ImageOperation {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	/**
	 * direction 1 for right, 0 for left
	 */
	private int direction;

	public RotateImage(int direction) {
		this.direction = direction;
	}

	public RotateImage() {
		direction = 1;
	}

	/**
	 *
	 * @param input
	 * @return
	 */
	@Override
	public BufferedImage apply(BufferedImage input) {

		if (input == null) {
			JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
			return null;
		}

		BufferedImage result = new BufferedImage(input.getHeight(), input.getWidth(), input.getType());

		for (int x = 0; x < input.getWidth(); x++) {
			for (int y = 0; y < input.getHeight(); y++) {
				int pixel = input.getRGB(x, y);
				if (direction == 1) {
					result.setRGB(result.getWidth() - 1 - y, x, pixel);
				} else {
					result.setRGB(y, result.getHeight() - 1 - x, pixel);
				}
			}
		}

		return result;
	}

    @Override
    public String getName() {
        return bundle.getString("ROTATE IMAGE");
    }

    @Override
    public ImageOperation clone() {
        return new RotateImage(this.direction);
    }
}
