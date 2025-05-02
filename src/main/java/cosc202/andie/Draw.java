/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.ImageAction.getTarget;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;
import util.LanguageUtil;

/**
 *
 * @author isaacjones
 */
public class Draw implements ImageOperation, java.io.Serializable {

	public static final ResourceBundle bundle = LanguageUtil.getBundle();
	private Rectangle selection;
	private int mode;
	private int x, y, width, height;
	private Color selectedColor;
	private int fill;

	public Draw(int mode, Color selectedColor, int fill) {
		this.selection = getTarget().getSelection();
		this.mode = mode;
		this.x = (int) selection.getX();
		this.y = (int) selection.getY();
		this.width = (int) selection.getWidth();
		this.height = (int) selection.getHeight();
		this.selectedColor = selectedColor;
		this.fill = fill;
	}

	@Override
	public BufferedImage apply(BufferedImage input) {

		BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		Graphics2D draw = output.createGraphics();

		draw.setColor(selectedColor);
		
		int switchKey = mode * 10 + fill;

		switch (switchKey) {
			
			case 10 -> { //mode 1 fill 0
				System.out.println("rectangle");
				draw.draw(selection);
			}
			case 11 -> { //mode 1 fill 1
				System.out.println("rectangle fill");
				draw.fill(selection);
			}
			case 20 -> { //mode 2 fill 0
				System.out.println("ellipse");
				draw.drawOval(x, y, width, height);
			}
			case 21 -> { //mode 2 fill 1
				System.out.println("ell fill");
				draw.fillOval(x, y, width, height);
			}
			case 30, 31-> { //mode 3 fill 0
				System.out.println("line");
				draw.drawLine(x, y, x + width, y + height);
			}
		}

		return output;
	}
}
