/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.Serializable;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;

import util.LanguageUtil;

/**
 * <p>
 * ImageOperation for image resizing.
 * </p>
 *
 * @author isaacjones
 */
public class ImageResize implements ImageOperation, Serializable {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	private int scale;

	public ImageResize(int scale) {
		this.scale = scale;
	}

	public ImageResize() {
		scale = 100;
	}

	/**
	 *
	 * @param input
	 * @return
	 */
	@Override
	public BufferedImage apply(BufferedImage input) {

		if (input == null) {
			JOptionPane.showMessageDialog(null, bundle.getString("PLEASE OPEN AN IMAGE FIRST."), bundle.getString("WARNING"), JOptionPane.WARNING_MESSAGE);
			return null;
		}

		int newWidth = input.getWidth() * scale / 100;
		int newHeight = input.getHeight() * scale / 100;

		Image scaledImage;

		if (scale < 100) {
			scaledImage = input.getScaledInstance(newWidth, newHeight, Image.SCALE_AREA_AVERAGING);
		} else {
			scaledImage = input.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
		}

		BufferedImage result = new BufferedImage(scaledImage.getWidth(null), scaledImage.getHeight(null), BufferedImage.TYPE_INT_ARGB);

		Graphics2D g = result.createGraphics();
		g.drawImage(scaledImage, 0, 0, null);

		return result;
	}

    @Override
    public String getName() {
        return bundle.getString("RESIZE IMAGE");
    }

    @Override
    public ImageOperation clone() {
        return new ImageResize();
    }
}
