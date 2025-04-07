
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

/**
 *
 * @author bucjo818
 */
import java.lang.Math;
import java.awt.image.*;
import java.util.*;
import util.LanguageUtil;

public class GaussianBlur implements ImageOperation, java.io.Serializable {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();
	private int radius;

	public GaussianBlur(int radius) {
		this.radius = radius;
	}

	@Override
	/*
    Apply applys a gaussian blur to the image 
    
     the gaussian blur is implemented through a convolution where the radius determines the strength of the blur 
    
    @param Input the image being passed through 
    @return The image with the gaussian blur applied 
	 */

	public BufferedImage apply(BufferedImage input) {
		int size = (2 * radius + 1) * (2 * radius + 1);
		double sum = 0;
		float sd = (float) (radius / 3.0);
		float[] array = new float[size];
		int count = 0;

		for (int y = -radius; y <= radius; y++) {
			for (int x = -radius; x <= radius; x++) {

				double num = (1.0 / (2 * Math.PI * Math.pow(sd, 2))) * Math.exp(-((Math.pow(Math.abs(x), 2) + Math.pow(Math.abs(y), 2)) / (2 * Math.pow(sd, 2))));

				array[count] = (float) num;
				sum += num;
				count++;
			}
		}
		for (int i = 0; i < array.length; i++) {
			array[i] /= sum;

		}
                System.out.println(Arrays.toString(array));
		Kernel kernel = new Kernel((2 * radius + 1), (2 * radius + 1), array);
                Convolution conv = new Convolution(kernel);
		//ConvolveOp convOp = new ConvolveOp(kernel);
//                int argb =input.getRGB(10,10);
//                int r = (argb & 0x00FF0000) >> 16;
//		int g = (argb & 0x0000FF00) >> 8;
//		int b = (argb & 0x000000FF);
//                System.out.println("R: " + r +" G: "+ g +" B: "+ b);
		
                BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		//convOp.filter(input, output);
                output = conv.apply(output);
//                argb =output.getRGB(10,10);
//                 r = (argb & 0x00FF0000) >> 16;
//		 g = (argb & 0x0000FF00) >> 8;
//		 b = (argb & 0x000000FF);
//                System.out.println("R: " + r +" G: "+ g +" B: "+ b);
//                
//                System.out.println("DONE");
		return output;
	}
//throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//double func =   

}
