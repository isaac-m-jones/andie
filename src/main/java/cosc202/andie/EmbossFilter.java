/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.image.BufferedImage;
import java.awt.image.*;
import java.util.ResourceBundle;
import util.LanguageUtil;

/**
 *
 * @author bucha
 */
public class EmbossFilter implements ImageOperation, java.io.Serializable {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	private int inputNum;

	/*
    Constructor for emboss filter where the users passes through an input to determine what emboss version will be applied to the image
	 */
	EmbossFilter(int input) {
		this.inputNum = input;
	}

	@Override
	/*
    Emboss filter is applied to the image the version is determined by the input 
    @param input the image which the emboss filter will be applied to 
    @return the image with the emboss filter applied to it
	 */
	public BufferedImage apply(BufferedImage input) {

		int size = 3;
		float[] array1 = {0, 0, 0,
			1, 0, -1,
			0, 0, 0};

		float[] array2 = {1, 0, 0,
			0, 0, 0,
			0, 0, -1};
		float[] array3 = {0, 1, 0,
			0, 0, 0,
			0, -1, 0};
		float[] array4 = {0, 0, 1,
			0, 0, 0,
			-1, 0, 0};
		float[] array5 = {0, 0, 0,
			-1, 0, 1,
			0, 0, 0};
		float[] array6 = {-1, 0, 0,
			0, 0, 0,
			0, 0, 1};
		float[] array7 = {0, -1, 0,
			0, 0, 0,
			0, 1, 0};
		float[] array8 = {0, 0, -1,
			0, 0, 0,
			1, 0, 0};

		Kernel kernel;

		kernel = switch (inputNum) {
			case 1 ->
				new Kernel(size, size, array1);
			case 2 ->
				new Kernel(size, size, array2);
			case 3 ->
				new Kernel(size, size, array3);
			case 4 ->
				new Kernel(size, size, array4);
			case 5 ->
				new Kernel(size, size, array5);
			case 6 ->
				new Kernel(size, size, array6);
			case 7 ->
				new Kernel(size, size, array7);
			case 8 ->
				new Kernel(size, size, array8);
			default ->
				new Kernel(size, size, array1);
		};

		Convolution conv = new Convolution(kernel, true, false);

		BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		output = conv.apply(output);

		return output;
	}

	@Override
	public ImageOperation clone() {
		return new EmbossFilter(this.inputNum); // Adjust as necessary
	}

	@Override
	public String getName() {
		return bundle.getString("EMBOSS FILTER");
	}
}
