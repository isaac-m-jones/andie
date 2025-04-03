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
    Kernel kern;
    //float[] data =kern.getKernelData();
    public Convolution(Kernel kern){
        this.kern =kern;
    }
    @Override
    public BufferedImage apply(BufferedImage input) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		int kernHeight= kern.getHeight();
                int kernWidth= kern.getWidth();
        for (int y = 0; y < input.getHeight(); ++y) {
            
            for (int x = 0; x < input.getWidth(); ++x) {
                
                for(int i =-kernHeight;i<kernHeight;i++){
                    for(int j =-kernWidth;j<kernWidth;j++){
                        int argb = input.getRGB(x + j, y + i);

			int a = (argb & 0xFF000000) >>> 24;
                        int r = (argb & 0x00FF0000) >> 16;
                        int g  = (argb & 0x0000FF00) >> 8;
			int b = (argb & 0x000000FF);                    
                        
                        //int a = a*data[]
                        
                        
                        
                    }
                }
                
            }
        }
        return output;
    }
    
}
