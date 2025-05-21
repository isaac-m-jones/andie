/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cosc202.andie;

import static cosc202.andie.ImageAction.getTarget;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ResourceBundle;
import util.LanguageUtil;

/**
 * <p>
 * Drawing feature using mouse selection.
 * </p>
 *
 * @author isaacjones
 */
public class Draw implements ImageOperation, java.io.Serializable {

	public static final ResourceBundle bundle = LanguageUtil.getBundle();
	private Rectangle selection; // for rectangles, ellipses
	private int mode;
	private Color selectedColor;
	private int fill;
	private Point startP, endP; // for lines
	private double scale;

	public Draw(int mode, Color selectedColor, int fill, Rectangle selection, Point startP, Point endP, double scale) {
		this.selection = (selection != null) ? new Rectangle(selection): null;
		this.mode = mode;

		this.startP = (startP != null) ? new Point(startP) : null;
		this.endP = (endP != null) ? new Point(endP): null;

		this.selectedColor = selectedColor;
		this.fill = fill;

		this.scale = scale;
	}

	@Override
	public BufferedImage apply(BufferedImage input) {

		BufferedImage output = new BufferedImage(input.getColorModel(), input.copyData(null), input.isAlphaPremultiplied(), null);
		Graphics2D draw = output.createGraphics();

		draw.setColor(selectedColor);

		int x = (int) selection.getX(); // for oval parameters
		int y = (int) selection.getY();
		int width = (int) selection.getWidth();
		int height = (int) selection.getHeight();

		int switchKey = mode * 10 + fill;

		switch (switchKey) {

			case 10 -> { //mode 1 fill 0
				draw.draw(selection);
			}
			case 11 -> { //mode 1 fill 1
				draw.fill(selection);
			}
			case 20 -> { //mode 2 fill 0
				draw.drawOval(x, y, width, height);
			}
			case 21 -> { //mode 2 fill 1
				draw.fillOval(x, y, width, height);
			}
			case 30, 31 -> { //mode 3 fill 0

				draw.drawLine((int) (startP.x / scale), (int) (startP.y / scale), (int) (endP.x / scale), (int) (endP.y / scale));
			}
		}

		draw.dispose();

		return output;
	}

	@Override
	public ImageOperation clone() {
		return new Draw(this.mode, this.selectedColor, this.fill, this.selection, this.startP, this.endP, this.scale); 
	}

	@Override
	public String getName() {
		return switch (mode) {
			case 1 -> bundle.getString("DRAW RECTANGLE");
			case 2 -> bundle.getString("DRAW ELLIPSE");
			case 3 -> bundle.getString("DRAW LINE");
			default -> "";
		};

	}

}
