/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.ImageAction.getTarget;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;
import util.LanguageUtil;

/**
 *
 * @author isaacjones
 */
public class Draw implements ImageOperation, java.io.Serializable{
	
	public static final ResourceBundle bundle = LanguageUtil.getBundle();
	private Rectangle selection;
	private int mode;
	
	public Draw(int mode){
		this.selection = getTarget().getSelection();
		this.mode = mode;
	}
	
	@Override
	public BufferedImage apply(BufferedImage input){
		
		switch(mode){
			case 1:
				System.out.println("rectangle");
				break;
			case 2:
				System.out.println("ellipse");
				break;
			case 3:
				System.out.println("line");
				break;
		}
		
		
		return input;
	}
}
