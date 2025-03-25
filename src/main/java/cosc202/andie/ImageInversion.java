package cosc202.andie;

import java.awt.image.BufferedImage;
import java.util.ResourceBundle;
import javax.swing.JOptionPane;
import util.LanguageUtil;

/**
 * <p>
 * ImageOperation to convert an image from colour to greyscale.
 * </p>
 *
 * <p>
 * The images produced by this operation are still technically colour images, in
 * that they have red, green, and blue values, but each pixel has equal values
 * for red, green, and blue giving a shade of grey.
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Steven Mills
 * @version 1.0
 */
public class ImageInversion implements ImageOperation, java.io.Serializable {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();

    /**
     * <p>
     * Create a new CovertToGrey operation.
     * </p>
     */
    ImageInversion() {

    }

    /**
     * <p>
     * Apply greyscale conversion to an image.
     * </p>
     *
     * <p>
     * The conversion from red, green, and blue values to greyscale uses a
     * weighted average that reflects the human visual system's sensitivity to
     * different wavelengths -- we are most sensitive to green light and least
     * to blue.
     * </p>
     *
     * @param input The image to be converted to greyscale
     * @return The resulting greyscale image.
     */
    @Override
    public BufferedImage apply(BufferedImage input) {
		
		if (input == null) {
			JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
			return null;
		}

        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);
                /* >> sets shifted-in bits to match the sign (high order) bit
                * >>> sets shifted-in bits to zero always
                 */
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);

                int newR =(255-r);
                int newG =(255-g);
                int newB =(255-b);


                argb = (a << 24) | (newR << 16) | (newG << 8) | newB;
                input.setRGB(x, y, argb);
            }
        }

        return input;
    }

}
