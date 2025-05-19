/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.awt.image.*;
import java.util.*;
import util.LanguageUtil;

/**
 *
 * @author bucha
 */

public class EmbossFilter implements ImageOperation, java.io.Serializable {
private int inputNum;
    /*
    Constructor for emboss filter where the users passes through an input to determine what emboss version will be applied to the image
    */
     EmbossFilter(int input ){
         this.inputNum = input;
     }
    
    
    @Override
    /*
    Emboss filter is applied to the image the version is determined by the input 
    @param input the image which the emboss filter will be applied to 
    @return the image with the emboss filter applied to it
    */
    public BufferedImage apply(BufferedImage input) {
       // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
       int size = 3;
       float[] array1 = {0,0,0
                        ,1,0,-1,
                         0,0,0};
       
       float[] array2 = {1,0,0
                        ,0,0,0,
                        0,0,-1};
       float[] array3 = {0,1,0
                        ,0,0,0,
                        0,-1,0};
       float[] array4 = {0,0,1
                        ,0,0,0,
                        -1,0,0};
       float[] array5 = {0,0,0
                        ,-1,0,1,
                         0,0,0};
       float[] array6 = {-1,0,0
                        ,0,0,0,
                         0,0,1};
       float[] array7 = {0,-1,0
                        ,0,0,0,
                         0,1,0};
       float[] array8 = {0,0,-1
                        ,0,0,0,
                         1,0,0};
    Kernel kernel = new Kernel(size,size,array1);
       if(inputNum==1){
     kernel = new Kernel(size,size,array1);
    }
    if(inputNum ==2){
        kernel = new Kernel(size,size,array2); 
    }
    if(inputNum ==3){
        kernel = new Kernel(size,size,array3); 
       
    }
    if(inputNum ==4){
        kernel = new Kernel(size,size,array4); 
    }
    if(inputNum ==5){
        kernel = new Kernel(size,size,array5); 
        
    }
    if(inputNum ==6){
        kernel = new Kernel(size,size,array6); 
    }
    if(inputNum ==7){
        kernel = new Kernel(size,size,array7); 
    }
    if(inputNum ==8){
        kernel = new Kernel(size,size,array8); 
    }
    Convolution conv = new Convolution(kernel,true,false);
    
    BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
    output =conv.apply(output);
    
    return output;
    }
    
}
