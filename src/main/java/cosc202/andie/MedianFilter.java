/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

/**
 * <p>
 * ImageOperation to apply a median filter.
 * </p>
 * @author bucjo818
 */
import java.awt.image.*;
import java.util.*;
import util.LanguageUtil;

public class MedianFilter implements ImageOperation, java.io.Serializable {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();
	private int radius;

	public MedianFilter(int radius) {
		this.radius = radius;
	}

	@Override
	/*
    Median filter applies a blur like effect to the image 
    the radius passed through determines how strong the blur is 
    
    @param input the image passed through
    @return the image with the median filter applied 
    
	 */
	public BufferedImage apply(BufferedImage input) {
		BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		int kernSize = 2 * radius + 1;

		for (int y = 0; y < input.getHeight() ; ++y) {
			for (int x = 0; x < input.getWidth(); ++x) {
                           
				int[] a = new int[kernSize * kernSize];
				int[] r = new int[kernSize * kernSize];
				int[] g = new int[kernSize * kernSize];
				int[] b = new int[kernSize * kernSize];
				//System.out.println(kernSize/2);
				int count = 0;
				for (int i = -kernSize / 2; i <= kernSize / 2; i++) {
					for (int j = -kernSize / 2; j <= kernSize / 2; j++) {
						try{
                                                int argb = input.getRGB(x + j, y + i);

						a[count] = (argb & 0xFF000000) >>> 24;
						r[count] = (argb & 0x00FF0000) >> 16;
						g[count] = (argb & 0x0000FF00) >> 8;
						b[count] = (argb & 0x000000FF);
						count++;
                                                }catch(IndexOutOfBoundsException ie){
                                                   int tempX =0;
                                                   int tempY =0;
                                                   if ((x+j) < 0) tempX = 0;
                                                   if ((x+j) >= output.getWidth()) tempX = output.getWidth() - 1;
                                                   if ((y+i) < 0) tempY = 0;
                                                   if ((y+i) >= output.getHeight()) tempY = output.getHeight() - 1;
                                                          int argb = input.getRGB(tempX, tempY);

						a[count] = (argb & 0xFF000000) >>> 24;
						r[count] = (argb & 0x00FF0000) >> 16;
						g[count] = (argb & 0x0000FF00) >> 8;
						b[count] = (argb & 0x000000FF);
						count++;    
                                                    
                                                }
					}
				}
				Arrays.sort(a);
				Arrays.sort(r);
				Arrays.sort(g);
				Arrays.sort(b);
				int medianNum = a.length / 2;
				int argb = (a[medianNum] << 24) | (r[medianNum] << 16) | (g[medianNum] << 8) | b[medianNum];
				output.setRGB(x, y, argb);
                     
			}
		}
		return output;
	}
	// throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
}
