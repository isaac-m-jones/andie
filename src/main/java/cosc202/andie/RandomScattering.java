/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.util.Random;
import java.util.ResourceBundle;

import util.LanguageUtil;

/**
 * <p>
 * ImageOperation to apply a random scattering filter.
 * </p>
 *
 * @author jonis575
 */
public class RandomScattering implements ImageOperation, java.io.Serializable {

	public static final ResourceBundle bundle = LanguageUtil.getBundle();
	private int radius;

	public RandomScattering(int radius) {
		this.radius = radius;
	}

	@Override
	/*
    Random scattering switches pixels to a random one within a specified radius. 
    
    @param input the image passed through
    @return the image with random scattering applied 
    
	 */
	public BufferedImage apply(BufferedImage input) {

		BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);

		Random r = new Random();

		for (int x = 0; x < input.getWidth(); x++) {
			for (int y = 0; y < input.getHeight(); y++) {

				int randX = r.nextInt(2 * radius + 1) - radius; // sqrt of range of possible pixels
				int randY = r.nextInt(2 * radius + 1) - radius;

//				int newX = Math.clamp(randX + x, 0, input.getWidth() - 1);
//				int newY = Math.clamp(randY + y, 0, input.getHeight() - 1);
				int newX = Math.max(0, Math.min(input.getWidth() - 1, randX + x));
				int newY = Math.max(0, Math.min(input.getHeight() - 1, randY + y));

				int pixel = input.getRGB(newX, newY);

				output.setRGB(x, y, pixel);
			}
		}

		return output;
	}

    @Override
    public String getName() {
        return bundle.getString("RANDOM SCATTERING");
    }

    @Override
    public ImageOperation clone() {
        return new RandomScattering(this.radius);
    }
}
