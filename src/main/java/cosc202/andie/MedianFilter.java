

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
import util.LanguageUtil;
public class MedianFilter implements ImageOperation, java.io.Serializable {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();
    private int radius;
    public MedianFilter(int radius){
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
         int kernSize = 2*radius +1;
         
        for (int y = radius; y < input.getHeight()-radius; ++y) {
            for (int x = radius; x < input.getWidth()-radius; ++x) {
                int[] a = new int[kernSize*kernSize];
                int[] r = new int[kernSize*kernSize];
                int[] g = new int[kernSize*kernSize];
                int[] b = new int[kernSize*kernSize];
               //System.out.println(kernSize/2);
                int count =0;
                for(int i=-kernSize/2;i<=kernSize/2;i++){
                    for(int j=-kernSize/2;j<=kernSize/2;j++){
                int argb = input.getRGB(x+j, y+i);
               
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
                int medianNum =a.length/2;
                int argb = (a[medianNum] << 24) | (r[medianNum] << 16) | (g[medianNum] << 8) | b[medianNum];
                output.setRGB(x, y, argb);
                
               
                
               
                
               
                
            }
        }
        return output;
    }
        // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
 
    


