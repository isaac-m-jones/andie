package cosc202.andie;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;

import util.LanguageUtil;

/**
 * <p>
 * ImageOperation to cycle the colour channels of an image.
 * </p>
 *
 * <p>
 * This operation reorders the red, green, and blue channels, allowing for six
 * possible transformations: RGB -> GBR, RGB -> BRG, RGB -> RBG, RGB -> BGR, RGB
 * -> GRB, RGB -> RGB (original).
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Steven Mills
 * @version 1.2
 */
public class ColourChannelCycling implements ImageOperation, java.io.Serializable {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	private final int cycleMode; // 0: RGB->GBR, 1: RGB->BRG, 2: RGB->RBG, 3: RGB->BGR, 4: RGB->GRB, 5: RGB (unchanged)

	/**
	 * <p>
	 * Create a new ColourChannelCycling operation with a specified mode.
	 * </p>
	 *
	 * @param mode The mode of channel cycling (0-5 for different
	 * transformations)
	 */
	public ColourChannelCycling(int mode) {
		this.cycleMode = mode; // Ensure mode is within valid range
	}

	/**
	 * <p>
	 * Apply the colour channel cycling operation to an image.
	 * </p>
	 *
	 * <p>
	 * This method swaps the red, green, and blue values according to the
	 * specified mode.
	 * </p>
	 *
	 * @param input The image to be processed.
	 * @return The resulting image with cycled colour channels.
	 */
	@Override
	public BufferedImage apply(BufferedImage input) {

		if (input == null) {
			JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
			return null;
		}

		BufferedImage output = new BufferedImage(input.getWidth(), input.getHeight(), input.getType());

		for (int x = 0; x < input.getWidth(); x++) {
			for (int y = 0; y < input.getHeight(); y++) {

				int argb = input.getRGB(x, y);

				Color inputColor = new Color(input.getRGB(x, y), true);
				Color newColor;

				int a = (input.getRGB(x, y) & 0xFF000000) >>> 24;
				int r = inputColor.getRed();
				int g = inputColor.getGreen();
				int b = inputColor.getBlue();

				switch (cycleMode) {
					case 0: // RGB -> GBR
						newColor = new Color(b, r, g, a);
						break;
					case 1: // RGB -> BRG
						newColor = new Color(g, b, r, a);
						break;
					case 2: // RGB -> RBG
						newColor = new Color(r, b, g, a);
						break;
					case 3: // RGB -> BGR
						newColor = new Color(b, g, r, a);
						break;
					case 4: // RGB -> GRB
						newColor = new Color(g, r, b, a);
						break;
					default: // RGB -> RGB
						newColor = new Color(r, g, b, a);
						break;
				}

				output.setRGB(x, y, newColor.getRGB());

			}
		}

		return output;
	}

	    @Override
    public ImageOperation clone() {
        return new ColourChannelCycling(this.cycleMode); // Adjust as necessary
    }

    @Override
    public String getName() {
        return bundle.getString("COLOUR CHANNEL CYCLING");
    }
}
