
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

/*


/**
 *
 * @author bucha
 */
import java.awt.image.*;
import java.util.*;
import util.LanguageUtil;
public class SharpenFilter implements ImageOperation, java.io.Serializable {

    private static final ResourceBundle bundle = LanguageUtil.getBundle();
    SharpenFilter(){
    }

    @Override
    /*
    Sharpen filter applies a sharp look to an image 
    
    The sharpen filter is implemented through a convolution 
    @param input the image passed through 
    @return the image with a sharpen filter applied 
    */
    
    public BufferedImage apply(BufferedImage input) {
        int size = 3;
        float[] array ={0,-1/2.0f,0,
                      -1/2.0f,3,-1/2.0f,
                       0,-1/2.0f,0 };
        //Arrays.fill(array, 1.0f / size);

        Kernel kernel = new Kernel(size,size, array);
        ConvolveOp convOp = new ConvolveOp(kernel);
        BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
        convOp.filter(input, output);

        return output;
    }

        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


