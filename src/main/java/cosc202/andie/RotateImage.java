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
public class RotateImage implements ImageOperation {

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

//		BufferedImage result = new BufferedImage(input.getWidth(), input.getHeight(), BufferedImage.TYPE_INT_ARGB);
//
//		for (int x = 0; x < input.getWidth(); x++) {
//			for (int y = 0; y < input.getHeight(); y++) {
//				int pixel = input.getRGB(input.getWidth() - 1 - x, input.getHeight() - 1 - y);
//				result.setRGB(x, y, pixel);
//			}
//		}
		BufferedImage result = new BufferedImage(input.getHeight(), input.getWidth(), BufferedImage.TYPE_INT_ARGB);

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
}
