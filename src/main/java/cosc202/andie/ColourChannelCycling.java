package cosc202.andie;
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
 * This operation reorders the red, green, and blue channels, allowing for six possible transformations:
 * RGB -> GBR, RGB -> BRG, RGB -> RBG, RGB -> BGR, RGB -> GRB, RGB -> RGB (original).
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA 4.0</a>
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
     * @param mode The mode of channel cycling (0-5 for different transformations)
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
     * This method swaps the red, green, and blue values according to the specified mode.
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

        int width = input.getWidth();
        int height = input.getHeight();
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                int argb = input.getRGB(x, y);
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);
                
                int newR = r;
                int newG = g;
                int newB = b;
                
                if (cycleMode == 0) {
                        newR = g;
                        newG = b;
                        newB = r;
                        
                }else if(cycleMode ==  1){ // RGB -> BRG
                        newR = b;
                        newG = r;
                        newB = g;
                        
                }else if(cycleMode==2){ // RGB -> RBG
                        newR = r;
                        newG = b;
                        newB = g;
                        
                }else if(cycleMode==3){// RGB -> BGR
                        newR = b;
                        newG = g;
                        newB = r;
                  
                 }else if(cycleMode==4){ // RGB -> GRB
                        newR = g;
                        newG = r;
                        newB = b;

                 }else{} // RGB -> RGB (no change)
                 
                
                
                int newArgb = (a << 24) | (newR << 16) | (newG << 8) | newB;
                input.setRGB(x, y, newArgb);
            }
        }
        
        return input;
    }
}