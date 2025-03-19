/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;

/**
 *
 * @author isaacjones
 */
public class ImageFlip implements ImageOperation {

	/**
	 * flipDirection 1 = vertical, 0 = horizontal
	 */
	private int flipDirection;

	public ImageFlip(int flipDirection) {
		this.flipDirection = flipDirection;
	}

	@Override
	public BufferedImage apply(BufferedImage input) {

		BufferedImage result;
		
		if (flipDirection == 1) {
			result = input;
			for (int x = 0; x < input.getWidth(); x++) {
				for (int y = 0; y < input.getHeight(); y++) {
					int pixel = input.getRGB(x, y);
					result.setRGB(x, input.getHeight() - 1 - y, pixel);
				}
			}
			
		} else {
			result = input;
			for (int x = 0; x < input.getWidth(); x++) {
				for (int y = 0; y < input.getHeight(); y++) {
					int pixel = input.getRGB(x, y);
					result.setRGB(input.getWidth() - 1 - x, y, pixel);
				}
			}
		}

		return result;

	}

}
