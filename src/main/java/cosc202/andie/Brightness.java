package cosc202.andie;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;
import util.LanguageUtil;

public class Brightness implements ImageOperation, java.io.Serializable {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();
    private final int brightNum;

    public Brightness(int brightNum) {
        this.brightNum = brightNum;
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

        int[] rgb;

        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);

                //input values for curr colour
                //make new colour
//                Color inputBright = new Color(input.getRGB(x, y), true);
//                Color newBright;
//
                int a = (input.getRGB(x, y) & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);

                rgb = input.getRaster().getPixel(x, y, new int[3]);
                int newRed = fix(r + brightNum);
                int newGreen = fix(g + brightNum);
                int newBlue = fix(b + brightNum);
                int[] newRGB = new int[]{newRed, newGreen, newBlue};
                input.getRaster().setPixel(x, y, newRGB);

            }
        }

        return input;
    }

}
