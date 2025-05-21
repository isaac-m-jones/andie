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
 * ImageOperation to apply horizontal and vertical flipping.
 * </p>
 *
 * @author isaacjones
 */
public class ImageFlip implements ImageOperation {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	/**
	 * flipDirection 1 = vertical, 0 = horizontal
	 */
	private int flipDirection;

	public ImageFlip(int flipDirection) {
		this.flipDirection = flipDirection;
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

		BufferedImage result = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());

		for (int x = 0; x < input.getWidth(); x++) {
			for (int y = 0; y < input.getHeight(); y++) {
				int pixel = input.getRGB(x, y);
				if (flipDirection == 1) {
					result.setRGB(x, input.getHeight() - 1 - y, pixel);
				} else {
					result.setRGB(input.getWidth() - 1 - x, y, pixel);
				}
			}

		}

		return result;

	}
    @Override
    public ImageOperation clone() {
        return new ImageFlip(this.flipDirection); // Adjust as necessary
    }

    @Override
    public String getName() {
        return bundle.getString("IMAGE FLIP");
    }
}
