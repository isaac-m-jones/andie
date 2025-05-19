package cosc202.andie;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;
import util.LanguageUtil;

/**
 * <p>
 * ImageOperation for brightness and contrast adjustment.
 * </p>
 * @author chawi03
 */

public class Brightness implements ImageOperation, java.io.Serializable {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();
    private final double brightNum;
    private final double conNum;

    public Brightness(double brightNum, double conNum) {
        this.brightNum = brightNum;
        this.conNum = conNum;
    }

    public static int fix(int val) {
        if (val < 0) {
            val = 0;
        } else if (val > 255) {
            val = 255;
        }
        return val;
    }

    @Override
    public BufferedImage apply(BufferedImage input) {

        if (input == null) {
            JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
            return null;
        }


        int[] newRGB = new int[3];
        
        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);

                //input values for curr colour
                //make new colour
//                Color inputBright = new Color(input.getRGB(x, y), true);
//                Color newBright;
                int[] rgb = new int[3];
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);
                
                rgb[0] = r;
                rgb[1] = g;
                rgb[2] = b;
                
                //temp value for each
                int brightTemp;

                
                for(int i = 0; i < 3; i++){
                    brightTemp =  (int)Math.round((((1 + (conNum/100)))*(rgb[i] - 127.5)) + (127.5*(1 + (brightNum/100))));
                    newRGB[i] = fix(brightTemp);
                }
                argb = (a << 24) | (newRGB[0]<< 16) | (newRGB[1]<< 8) | newRGB[2] ;
                input.setRGB(x, y, argb);
            }
        }

        return input;
    }

}
