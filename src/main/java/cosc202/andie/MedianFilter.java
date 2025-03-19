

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
         
         
        for (int y = 0; y < input.getHeight()-3; ++y) {
            for (int x = 0; x < input.getWidth()-3; ++x) {
                int[] a = new int[9];
                int[] r = new int[9];
                int[] g = new int[9];
                int[] b = new int[9];
               
                int count =0;
                for(int i=0;i<=2;i++){
                    for(int j=0;j<=2;j++){
                int argb = input.getRGB(x, y);
                 a[count] = (argb & 0xFF000000) >>> 24;
                 r[count] = (argb & 0x00FF0000) >> 16;
                 g[count] = (argb & 0x0000FF00) >> 8;
                 b[count] = (argb & 0x000000FF);
                 count++;
                    }
                }
                Arrays.sort(a);
                Arrays.sort(r);
                Arrays.sort(g);
                Arrays.sort(b);
                int argb = (a[5] << 24) | (r[5] << 16) | (g[5] << 8) | b[5];
                output.setRGB(x, y, argb);
                
               
                
               
                
               
                
            }
        }

        return output;
    }
        // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
 
    


