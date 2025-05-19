/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.lang.Math;
import java.awt.image.*;
import java.util.*;
import util.LanguageUtil;

/**
 *
 * @author bucha
 */
public class EdgeDetectionFilters implements ImageOperation, java.io.Serializable  {
    int inputNum;
    /*
    Constructor for edgeDetectionFilter input determines if filter will be Horizontal, Vertical, or combined
    */
    EdgeDetectionFilters(int inputNum){
        this.inputNum = inputNum;
    }
    @Override
    /*
    applies the edgeDetection filter to the image 
    @param input the image being passed through
    @return the resulting image with the edge detection filter applied
    */
    public BufferedImage apply(BufferedImage input) {
        
//throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        int size = 3;
	float[] arrayH = {-1/2.0f, 0, 1/2.0f,
                          -1 ,   0 ,       1,
                          -1/2.0f,   0,  1/2.0f};
        

        
        
        float[] arrayV = {-1/2.0f, -1, -1/2.0f,
                           0 ,0 , 0,
                          1/2.0f, 1, 1/2.0f};

        //create kernels
        Kernel kernelH = new Kernel(size,size,arrayH);
        Kernel kernelV = new Kernel(size,size,arrayV);
       
        //create Convolutions
        Convolution convH = new Convolution(kernelH,true,false);
        Convolution convV = new Convolution(kernelV,true,false);
        Convolution convHC = new Convolution(kernelH,false,true);
        Convolution convVC = new Convolution(kernelV,false,true);

        
        //create images
        BufferedImage outputH = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        BufferedImage outputV = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        BufferedImage outputHC = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        BufferedImage outputVC = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        BufferedImage output= new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        
        // apply convoltuion to images
        outputH = convH.apply(outputH);
        outputV = convV.apply(outputV);
        outputHC = convHC.apply(outputHC);
        outputVC = convVC.apply(outputVC);


        
        if (inputNum ==1){
            return outputH;
        }else if(inputNum ==2){
            return outputV;
        }else{
        
        for( int y=0;y<output.getHeight();y++){
            for(int x =0;x<output.getWidth();x++){
                        int argbH = outputHC.getRGB(x, y);

			int aH = (argbH & 0xFF000000) >>> 24;
                        int rH = (argbH & 0x00FF0000) >> 16;
                        int gH = (argbH & 0x0000FF00) >> 8;
			int bH = (argbH & 0x000000FF);
                        
                        int argbV = outputVC.getRGB(x, y);

			int aV = (argbV & 0xFF000000) >>> 24;
                        int rV = (argbV & 0x00FF0000) >> 16;
                        int gV = (argbV & 0x0000FF00) >> 8;
			int bV = (argbV & 0x000000FF);    
           
                        int finalA =aH;

                        int finalR =(int)Math.min(255,Math.sqrt((Math.pow(rH,2)+Math.pow(rV,2))));   
                        int finalG =(int)Math.min(255,Math.sqrt((Math.pow(gH,2)+Math.pow(gV,2))));
                        int finalB =(int)Math.min(255,Math.sqrt((Math.pow(bH,2)+Math.pow(bV,2))));
                        int argbF = 0;
                        
//                          finalA= Math.max(0,finalA);
//                          finalA= Math.min(255,finalA);
//                          finalR= Math.max(0,finalR);
//                          finalR= Math.min(255,finalR);
//                          finalG= Math.max(0,finalG);
//                          finalG= Math.min(255,finalG);
//                          finalB= Math.max(0,finalB);
//                          finalB= Math.min(255,finalB);
                        argbF = ((int)finalA << 24) | ((int)finalR << 16) | ((int)finalG << 8) | (int)finalB;      
				output.setRGB(x, y, argbF); 
            }
    }
        
        return output;
    }
    }
}
