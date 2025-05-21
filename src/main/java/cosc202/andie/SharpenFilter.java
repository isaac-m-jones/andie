
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

/**
 * <p>
 * ImageOperation to apply a sharpen filter.
 * </p>
 */
import java.awt.image.BufferedImage;
import java.awt.image.Kernel;
import java.util.ResourceBundle;

import util.LanguageUtil;

public class SharpenFilter implements ImageOperation, java.io.Serializable {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	SharpenFilter() {
	}

	@Override
	/*
    Sharpen filter applies a sharp look to an image 
    
    The sharpen filter is implemented through a convolution 
    @param input the image passed through 
    @return the image with a sharpen filter applied 
	 */

	public BufferedImage apply(BufferedImage input) {
		int size = 3;
		float[] array = {0, -1 / 2.0f, 0,
			-1 / 2.0f, 3, -1 / 2.0f,
			0, -1 / 2.0f, 0};
		//Arrays.fill(array, 1.0f / size);

		Kernel kernel = new Kernel(size, size, array);
//                int argb =input.getRGB(10,10);
//                int r = (argb & 0x00FF0000) >> 16;
//		int g = (argb & 0x0000FF00) >> 8;
//		int b = (argb & 0x000000FF);
//                System.out.println("R: " + r +" G: "+ g +" B: "+ b);
		//ConvolveOp convOp = new ConvolveOp(kernel);
		Convolution conv = new Convolution(kernel, false, true);
		BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);

		//convOp.filter(input, output);
		output = conv.apply(output);
//                 argb =output.getRGB(10,10);
//                 r = (argb & 0x00FF0000) >> 16;
//		 g = (argb & 0x0000FF00) >> 8;
//		 b = (argb & 0x000000FF);
//                 System.out.println("R: " + r +" G: "+ g +" B: "+ b);
		return output;
	}

    @Override
    public String getName() {
        return bundle.getString("SHARPEN FILTER");
    }

    @Override
    public ImageOperation clone() {
        return new SharpenFilter();
    }
}
