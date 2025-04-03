/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;

/**
 *
 * @author jonis575
 */
public class Crop implements ImageOperation, java.io.Serializable{
	
	public Crop(){
		
	}

	@Override
	public BufferedImage apply(BufferedImage input) {
		
		return input;
	}
	
	
}
