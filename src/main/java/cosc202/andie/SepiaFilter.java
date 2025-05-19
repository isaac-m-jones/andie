/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;

/**
 *
 * @author bucha
 */




public class SepiaFilter implements ImageOperation, java.io.Serializable  {

    @Override
    /*
    Appleis a sepia filter to an image giving it a vintage feel 
    @param input the image which the filter is being applied to 
    @return the resulting image with the sepia filter applied 
    */
    public BufferedImage apply(BufferedImage input) {
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        for (int x = 0; x < input.getWidth(); ++x) {
            for(int y=0;y<input.getHeight();y++){
                int argb = input.getRGB(x, y);
                int a = (argb & 0xFF000000) >>> 24;
		int r = (argb & 0x00FF0000) >> 16;
		int g = (argb & 0x0000FF00) >> 8;
		int b = (argb & 0x000000FF);
                
                
                int newR = (int) (r*0.393 + g*0.769+ b*0.189);
                int newG = (int) (r*0.349 + g*0.686+ b*0.168);
                int newB = (int) (r*0.272 + g*0.534+ b*0.131);
                int argbF = 0;
                
                newR= Math.max(0,newR);
                newR= Math.min(255,newR);
                newG= Math.max(0,newG);
                newG= Math.min(255,newG);
                newB= Math.max(0,newB);
                newB= Math.min(255,newB);
                argbF = ((int)a << 24) | ((int)newR << 16) | ((int)newG << 8) | (int)newB;      
                output.setRGB(x, y, argbF);
            }
        }
				
        
//throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    return output;
    }
    
    
    
    
    
    
}
