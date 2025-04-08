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
import java.util.Arrays;
import java.lang.Math;
public class Convolution implements ImageOperation, java.io.Serializable{
    int height,width;
    Kernel kern;
    boolean midPoint = false;
    boolean clipping = false;
    
    
    public Convolution(Kernel kern){
        this.kern= kern;
    }
    
      public Convolution(Kernel kern, boolean midPoint, boolean clipping){
        this.kern= kern;
        this.midPoint = midPoint;
        this.clipping = clipping;
        
    }
    
    @Override
    public BufferedImage apply(BufferedImage input) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		int kernHeight= kern.getHeight();
                float[] data = kern.getKernelData(null);
                int kernWidth= kern.getWidth();
                int radius = kernWidth/2;
                
               
                

        for (int y = 0; y < output.getHeight(); ++y) {
            
            for (int x = 0; x < output.getWidth(); ++x) {
                        float aTemp =0;
                        float rTemp= 0;
                        float gTemp= 0;
                        float bTemp= 0;
                        int count =0;
                         
                for(int i =-radius;i<=radius;i++){
                    for(int j =-radius;j<=radius;j++){
                        try{
                        int argb = input.getRGB(x + j, y + i);

			int a = (argb & 0xFF000000) >>> 24;
                        int r = (argb & 0x00FF0000) >> 16;
                        int g = (argb & 0x0000FF00) >> 8;
			int b = (argb & 0x000000FF);      
                       
                        
                        
                        aTemp+= a*data[count];
                        rTemp+= r*data[count];
                        gTemp+= g*data[count];
                        bTemp+= b*data[count];

                        count++;
                        if(clipping&&count==data.length){
                          aTemp= Math.max(0,aTemp);
                          aTemp= Math.min(255,aTemp);
                          rTemp= Math.max(0,rTemp);
                          rTemp= Math.min(255,rTemp);
                          gTemp= Math.max(0,gTemp);
                          gTemp= Math.min(255,gTemp);
                          bTemp= Math.max(0,bTemp);
                          bTemp= Math.min(255,bTemp);
                        }
                        if(midPoint&&count==data.length){
                          rTemp += 128;
                          gTemp +=128;
                          bTemp +=128;
                          
                            
                          aTemp= Math.max(0,aTemp);
                          aTemp= Math.min(255,aTemp);
                          rTemp= Math.max(0,rTemp);
                          rTemp= Math.min(255,rTemp);
                          gTemp= Math.max(0,gTemp);
                          gTemp= Math.min(255,gTemp);
                          bTemp= Math.max(0,bTemp);
                          bTemp= Math.min(255,bTemp);
                        }
                       
                        argb = ((int)aTemp << 24) | ((int)rTemp << 16) | ((int)gTemp << 8) | (int)bTemp;
				output.setRGB(x, y, argb);
                      
                                
                        }catch(IndexOutOfBoundsException ie){
                         int tempX =0;
                         int tempY =0;

                        if ((x+j) < 0) tempX = 0;
                        if ((x+j) >= output.getWidth()) tempX = output.getWidth() - 1;
                        if ((y+i) < 0) tempY = 0;
                        if ((y+i) >= output.getHeight()) tempY = output.getHeight() - 1;

                        int argb = input.getRGB(tempX, tempY);
   

			int a = (argb & 0xFF000000) >>> 24;
                        int r = (argb & 0x00FF0000) >> 16;
                        int g  = (argb & 0x0000FF00) >> 8;
			int b = (argb & 0x000000FF);                    
                        
                        aTemp+= a*data[count];
                        rTemp+= r*data[count];
                        gTemp+= g*data[count];
                        bTemp+= b*data[count];
                        count++;
                        
                        if(clipping&&count==data.length){
                          aTemp= Math.max(0,aTemp);
                          aTemp= Math.min(255,aTemp);
                          rTemp= Math.max(0,rTemp);
                          rTemp= Math.min(255,rTemp);
                          gTemp= Math.max(0,gTemp);
                          gTemp= Math.min(255,gTemp);
                          bTemp= Math.max(0,bTemp);
                          bTemp= Math.min(255,bTemp);
                        }
                       
                        argb = ((int)aTemp << 24) | ((int)rTemp << 16) | ((int)gTemp << 8) | (int)bTemp;
				output.setRGB(x, y, argb);
                        
                        }
                            
                        }   
                }
               
                
            }
        }
             //System.out.println("FINAL "+output.getRGB(0,0));
        return output;
    }
    
}
