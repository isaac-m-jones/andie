package cosc202.andie;

import java.awt.*;
import static java.awt.Color.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ResourceBundle;
import javax.swing.*;
import util.LanguageUtil;

/**
 * <p>
 * UI display element for {@link EditableImage}s.
 * </p>
 *
 * <p>
 * This class extends {@link JPanel} to allow for rendering of an image, as well
 * as zooming in and out.
 * </p>
 *
 * <p>
 * <a href="https://creativecommons.org/licenses/by-nc-sa/4.0/">CC BY-NC-SA
 * 4.0</a>
 * </p>
 *
 * @author Steven Mills
 * @version 1.0
 */
public class ImagePanel extends JPanel {

	private static final ResourceBundle bundle = LanguageUtil.getBundle();

	/**
	 * The image to display in the ImagePanel.
	 */
	private EditableImage image;

	private Rectangle selection = null;
	private Point startP = null; // for line drawing
	private Point endP = null;
	private MouseAdapter mouse;
	private boolean cropMode;
	private int drawMode;
	private Color selectedColor;
	private int fill;

	/**
	 * <p>
	 * The zoom-level of the current view. A scale of 1.0 represents actual
	 * size; 0.5 is zoomed out to half size; 1.5 is zoomed in to one-and-a-half
	 * size; and so forth.
	 * </p>
	 *
	 * <p>
	 * Note that the scale is internally represented as a multiplier, but
	 * externally as a percentage.
	 * </p>
	 */
	private double scale;

	/**
	 * <p>
	 * Create a new ImagePanel.
	 * </p>
	 *
	 * <p>
	 * Newly created ImagePanels have a default zoom level of 100%
	 * </p>
	 */
	public ImagePanel() {
		image = new EditableImage();
		scale = 1.0;
		cropMode = false;
		drawMode = 0;
		selectedColor = BLACK;
		selectedColor = BLACK;
		fill = 0;
	}

	/**
	 * returns a scaled rectangle that has been selected
	 *
	 * @return selection
	 */
	public Rectangle getSelection() {

		if (selection == null) {
			return null;
		}

		Rectangle r = new Rectangle((int) (selection.getX() / scale), (int) (selection.getY() / scale), (int) (selection.getWidth() / scale), (int) (selection.getHeight() / scale));

		return r;
	}

	/**
	 * returns the drawing mode: off, rectangle, ellipse, line
	 *
	 * @return drawMode
	 */
	public int getDrawMode() {
		return drawMode;
	}

	/**
	 * returns the first pressed Point
	 *
	 * @return start point
	 */
	public Point getStartPoint() {
		if (startP == null) {
			return null;
		}
		return startP;
	}

	/**
	 * returns the last mouse point (released)
	 *
	 * @return end point
	 */
	public Point getEndPoint() {
		if (endP == null) {
			return null;
		}
		return endP;
	}

	/**
	 * edits the selection
	 *
	 * @param selection
	 */
	public void setSelection(Rectangle selection) {

		if (selection == null) {
			this.selection = null;
		} else {
			this.selection = selection.getBounds();
		}
		repaint();

	}

	/**
	 * turns cropMode on or off - starts the crop selection option or turns off
	 * mouse listeners.
	 *
	 * @param b
	 */
	public void setCropMode(boolean b) {
		this.cropMode = b;
		if (cropMode) {
			startCropAdapter();
		} else {
			removeMouseListener(mouse);
			removeMouseMotionListener(mouse);
		}
	}

	/**
	 * adjusts which type of drawing function: off, rectangle, ellipse, line
	 *
	 * @param i
	 */
	public void setDrawMode(int i) {
		this.drawMode = i;

		if (drawMode == 0) {
			removeMouseListener(mouse);
			removeMouseMotionListener(mouse);
			return;
		} else if (cropMode) {
			cropMode = false;
			removeMouseListener(mouse);
			removeMouseMotionListener(mouse);
			setDrawMode(i);
			return;
		}
		startDrawAdapter();
	}

	/**
	 * edits fill or no fill
	 *
	 * @param fill
	 */
	public void setFill(int fill) {
		this.fill = fill;
	}

	/**
	 * sets the chosen Color from the JColorChooser
	 *
	 * @param color
	 */
	public void setColor(Color color) {
		this.selectedColor = color;
	}

	/**
	 * <p>
	 * Get the currently displayed image
	 * </p>
	 *
	 * @return the image currently displayed.
	 */
	@SuppressWarnings("NonPublicExported")
	public EditableImage getImage() {
		return image;
	}

	/**
	 * <p>
	 * Get the current zoom level as a percentage.
	 * </p>
	 *
	 * <p>
	 * The percentage zoom is used for the external interface, where 100% is the
	 * original size, 50% is half-size, etc.
	 * </p>
	 *
	 * @return The current zoom level as a percentage.
	 */
	public double getZoom() {
		return 100 * scale;
	}

	/**
	 * <p>
	 * Set the current zoom level as a percentage.
	 * </p>
	 *
	 * <p>
	 * The percentage zoom is used for the external interface, where 100% is the
	 * original size, 50% is half-size, etc. The zoom level is restricted to the
	 * range [50, 200].
	 * </p>
	 *
	 * @param zoomPercent The new zoom level as a percentage.
	 */
	public void setZoom(double zoomPercent) {
		if (zoomPercent < 50) {
			zoomPercent = 50;
		}
		if (zoomPercent > 200) {
			zoomPercent = 200;
		}
		scale = zoomPercent / 100;
	}

	/**
	 * <p>
	 * Gets the preferred size of this component for UI layout.
	 * </p>
	 *
	 * <p>
	 * The preferred size is the size of the image (scaled by zoom level), or a
	 * default size if no image is present.
	 * </p>
	 *
	 * @return The preferred size of this component.
	 */
	@Override
	public Dimension getPreferredSize() {
		if (image.hasImage()) {
			return new Dimension((int) Math.round(image.getCurrentImage().getWidth() * scale),
					(int) Math.round(image.getCurrentImage().getHeight() * scale));
		} else {
			return new Dimension(450, 450);
		}
	}

	/**
	 * <p>
	 * (Re)draw the component in the GUI.
	 * </p>
	 *
	 * @param g The Graphics component to draw the image on.
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		if (image.hasImage()) {
			Graphics2D g2 = (Graphics2D) g.create();
			g2.scale(scale, scale);
			g2.drawImage(image.getCurrentImage(), null, 0, 0);

			if (cropMode && selection != null) {
				Graphics2D visual = (Graphics2D) g.create();
				Color c = new Color(0, 0, 255, 30);
				visual.setColor(BLUE);
				visual.draw(selection);
				visual.setColor(c);
				visual.fill(selection);

				visual.dispose();
			}

			if (drawMode != 0 && selection != null) {

				Graphics2D draw = (Graphics2D) g.create();
				draw.setColor(selectedColor);

				int switchKey = drawMode * 10 + fill;

				switch (switchKey) {

					case 10 -> { //mode 1 fill 0 outline rectangle
						draw.draw(selection);
					}
					case 11 -> { //mode 1 fill 1 fill rectangle
						draw.fill(selection);
					}
					case 20 -> { //mode 2 fill 0 outline ellipse
						draw.drawOval((int) selection.getX(), (int) selection.getY(), (int) selection.getWidth(), (int) selection.getHeight());
					}
					case 21 -> { //mode 2 fill 1 fill ellipse
						draw.fillOval((int) selection.getX(), (int) selection.getY(), (int) selection.getWidth(), (int) selection.getHeight());
					}
					case 30, 31 -> { //mode 3 fill 0,1 draw line

						draw.drawLine(startP.x, startP.y, endP.x, endP.y);
					}
				}

				draw.dispose();

			}

			g2.dispose();
		}
	}

	//override methods for MouseAdapter here 
	private void startCropAdapter() {

		mouse = new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				setSelection(null);
				repaint();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				startP = e.getPoint();
				endP = e.getPoint();
				selection = new Rectangle(startP.x, startP.y, 0, 0);

				repaint();
			}

			@Override
			public void mouseReleased(MouseEvent e) {

				if (selection == null || image.getCurrentImage() == null) {
					setSelection(null);
					return;
				}

				//clamp x and y to 0 here
				int x;
				int y;
				int width;
				int height;

				if (e.getX() >= startP.x) {
					x = Math.max(0, startP.x);
					width = Math.min(e.getX(), (int) (image.getCurrentImage().getWidth() * scale)) - x;
				} else {
					x = Math.max(0, e.getX());
					width = Math.min(startP.x, (int) (image.getCurrentImage().getWidth() * scale)) - x;
				}

				if (e.getY() >= startP.y) {
					y = Math.max(0, startP.y);
					height = Math.min(e.getY(), (int) (image.getCurrentImage().getHeight() * scale)) - y;
				} else {
					y = Math.max(0, e.getY());
					height = Math.min(startP.y, (int) (image.getCurrentImage().getHeight() * scale)) - y;
				}

				width = Math.max(0, width);
				height = Math.max(0, height);

				selection.setBounds(x, y, width, height); //selection can be set from bottom-right to top-left (or any direction)

				int option = JOptionPane.showOptionDialog(null, bundle.getString("CONFIRM CROP?"), null, JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

//				Check the return value from the dialog box.
				if (option == JOptionPane.OK_OPTION) {
					image.apply(new Crop());
				}
				setCropMode(false);
				setSelection(null);

				repaint();
				revalidate();

			}

			@Override
			public void mouseDragged(MouseEvent e) {

				selection.setBounds(
						Math.min(startP.x, e.getX()),
						Math.min(startP.y, e.getY()),
						Math.abs(e.getX() - startP.x),
						Math.abs(e.getY() - startP.y));

				repaint();
			}
		};

		addMouseListener(mouse);
		addMouseMotionListener(mouse);

	}

	/**
	 * creates a MouseAdapter for drawing features. keeps track of Rectangle
	 * selection (for rectangles and ellipses) and start and end points for
	 * lines.
	 */
	private void startDrawAdapter() {

		mouse = new MouseAdapter() {

			@Override
			public void mousePressed(MouseEvent e) {
				startP = e.getPoint();
				endP = e.getPoint();

				selection = new Rectangle(startP.x, startP.y, 0, 0);

				repaint();
			}

			@Override
			public void mouseReleased(MouseEvent e) {

				if (selection == null || image.getCurrentImage() == null) {
					setSelection(null);
					return;
				}

				updateSelection(e);
				image.apply(new Draw(drawMode, selectedColor, fill));

				setSelection(null);

				startP = null;
				endP = null;

				repaint();
				revalidate();
			}

			@Override
			public void mouseDragged(MouseEvent e) {

				updateSelection(e);
				repaint();
			}

			public void updateSelection(MouseEvent e) {

				selection.setBounds(
						Math.min(startP.x, e.getX()),
						Math.min(startP.y, e.getY()),
						Math.abs(e.getX() - startP.x),
						Math.abs(e.getY() - startP.y)
				);

				endP = e.getPoint();

			}
		};

		addMouseListener(mouse);
		addMouseMotionListener(mouse);

	}
}
