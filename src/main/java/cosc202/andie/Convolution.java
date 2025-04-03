/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

/**
 *
 * @author bucha
 */
import java.awt.image.*;
import java.util.*;
import util.LanguageUtil;
public class Convolution implements ImageOperation, java.io.Serializable{
    int height,width;
    float[] data;
    public Convolution(int height, int width,float[] data){
        this.height =height;
        this.width = width;
        this.data = data;
    }
    
    @Override
    public BufferedImage apply(BufferedImage input) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		int kernHeight= height;
                int kernWidth= width;
                int count =0;
        for (int y = 0; y < input.getHeight(); ++y) {
            
            for (int x = 0; x < input.getWidth(); ++x) {
                
                for(int i =-kernHeight;i<kernHeight;i++){
                    for(int j =-kernWidth;j<kernWidth;j++){
                        
                        int argb = input.getRGB(x + j, y + i);

			float a = (argb & 0xFF000000) >>> 24;
                        float r = (argb & 0x00FF0000) >> 16;
                        float g  = (argb & 0x0000FF00) >> 8;
			float b = (argb & 0x000000FF);                    
                        
                        a =a*data[count];
                        r =r*data[count];
                        g =g*data[count];
                        b= b*data[count];
                        count++;
                        
                        
                      argb = ((int)a << 24) | ((int)r << 16) | ((int)g << 8) | (int)b;
				output.setRGB(x, y, argb);
                    }
                }
                
            }
        }
        return output;
    }
    
}
