/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.*;
import java.util.*;
import util.LanguageUtil;

/**
 *
 * @author jonis575
 */
public class RandomScattering implements ImageOperation, java.io.Serializable {
	
	public static final ResourceBundle bundle = LanguageUtil.getBundle();
	private int radius;
	
	public RandomScattering(int radius){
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
		
		return input;
	}
	
}
