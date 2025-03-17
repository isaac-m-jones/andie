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
        float[] array = {0,0.011F,0,
                         0.11F,0.957F,0.011F,
                         0,0.011F,0};
                        
        

        Kernel kernel = new Kernel(3,3, array);
        ConvolveOp convOp = new ConvolveOp(kernel);
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        convOp.filter(input, output);

        return output;
    }
//throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//double func = 1/Math.PI*Math.pow(radius/3,2)*Math.exp(-((Math.pow(0,2)+Math.pow(0,2))/2*Math.pow(radius/3,2)));  

}
    

