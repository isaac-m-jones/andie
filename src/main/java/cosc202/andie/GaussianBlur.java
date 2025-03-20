
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;
/**
 *
 * @author bucjo818
 */
import java.lang.Math;
import java.awt.image.*;
import java.util.*;
public class GaussianBlur implements ImageOperation, java.io.Serializable  {
private int radius;
    public GaussianBlur(int radius){
        this.radius = radius;
    }
    
    @Override
    public BufferedImage apply(BufferedImage input) {
       int size = (2 * radius + 1) * (2 * radius + 1); 
       double sd = radius/3;
       float[] array = new float[size];
       int count =0;
        for(int i =-radius;i<=radius;i++){
           for(int j =-radius;j<=radius;j++){
              double num = 1/Math.PI*Math.pow(sd/3,2)*Math.exp(-((Math.pow(i,2)+Math.pow(j,2))/2*Math.pow(sd/3,2)));
              System.out.println(num);
               array[count] =(float) num;
           
           }
       }
        //float[] array = {0,0.011F,0,0.011F,0.957F,0.011F,0,0.011F,0};
                        
       

        Kernel kernel = new Kernel((2 * radius + 1),(2 * radius + 1), array);
        ConvolveOp convOp = new ConvolveOp(kernel);
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        convOp.filter(input, output);

        return output;
    }
//throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//double func =   

}
    

