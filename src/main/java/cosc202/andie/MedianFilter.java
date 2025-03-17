/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;
/**
 *
 * @author bucjo818
 */
import java.awt.image.*;
import java.util.*;
public class MedianFilter implements ImageOperation, java.io.Serializable {

    @Override
    public BufferedImage apply(BufferedImage input) {
        BufferedImage output = input;
         int totalR = 0,totalG = 0,totalB =0;
         int medR,medG,medB;
        for (int y = 0; y < input.getHeight(); ++y) {
            for (int x = 0; x < input.getWidth(); ++x) {
                int argb = input.getRGB(x, y);
                /* >> sets shifted-in bits to match the sign (high order) bit
                * >>> sets shifted-in bits to zero always
                 */
                int a = (argb & 0xFF000000) >>> 24;
                int r = (argb & 0x00FF0000) >> 16;
                int g = (argb & 0x0000FF00) >> 8;
                int b = (argb & 0x000000FF);
                
               
                
                totalR +=r;
                totalG +=g;
                totalB =+b;
                
                medR = totalR/9;
                medG = totalG/9;
                medB = totalB/9;
                
                
                argb = (a << 24) | (medR << 16) | (medG << 8) | medB;
                output.setRGB(x, y, argb);
            }
        }

        return output;
    }
        // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
 
    

