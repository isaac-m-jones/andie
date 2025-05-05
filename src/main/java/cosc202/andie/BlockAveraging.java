/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
*/
package cosc202.andie;


import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;

import util.LanguageUtil;


/**
*
* @author chawi053
*/
public class BlockAveraging implements ImageOperation, java.io.Serializable{
  
   public static final ResourceBundle bundle = LanguageUtil.getBundle();
  
   public int width;
   public int height;
  
   /**
    *
    * @param width
    * @param height
    */
   public BlockAveraging(int width, int height){
       this.width = width;
       this.height = height;
   }


   @Override
   public BufferedImage apply(BufferedImage input) {
      
       int inputWidth = input.getWidth();
       int inputHeight = input.getHeight();
      
       // Create a new BufferedImage to hold the output
       BufferedImage output = new BufferedImage(inputWidth, inputHeight, input.getType());
      
       // Loop through the image in blocks
       for (int y = 0; y < inputHeight; y += height) {
           for (int x = 0; x < inputWidth; x += width) {
               // Calculate the average color for the current block
               int blockEndX = Math.min(x + width, inputWidth);
               int blockEndY = Math.min(y + height, inputHeight);
               int sumRed = 0, sumGreen = 0, sumBlue = 0;
               int pixelCount = 0;


               for (int by = y; by < blockEndY; by++) {
                   for (int bx = x; bx < blockEndX; bx++) {
                       int rgb = input.getRGB(bx, by);
                       Color color = new Color(rgb);
                       sumRed += color.getRed();
                       sumGreen += color.getGreen();
                       sumBlue += color.getBlue();
                       pixelCount++;
                   }
               }


               // Calculate the average color
               int avgRed = sumRed / pixelCount;
               int avgGreen = sumGreen / pixelCount;
               int avgBlue = sumBlue / pixelCount;


               // Set the average color to the output image for the current block
               Color avgColor = new Color(avgRed, avgGreen, avgBlue);
               for (int by = y; by < blockEndY; by++) {
                   for (int bx = x; bx < blockEndX; bx++) {
                       output.setRGB(bx, by, avgColor.getRGB());
                   }
               }
           }
       }
      
       return output;
   }
}



