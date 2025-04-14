package cosc202.andie;

import java.awt.*;
import static java.awt.Color.BLUE;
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

	public Rectangle selection = null;
	private int startX = -1;
	private int startY = -1;
	private MouseAdapter mouse;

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
		startAdapter();
	}

	public void setSelection(Rectangle selection) {
		if (selection == null) {
			this.selection = new Rectangle(0, 0, image.getCurrentImage().getWidth(), image.getCurrentImage().getHeight());
		} else {
			this.selection = selection;
		}
		repaint();
	}

//	public void resetSelection(){ 
//		
//		repaint();
//	}
	public Rectangle getSelection() {

		if (selection == null) {
			Rectangle all = new Rectangle(0, 0, image.getCurrentImage().getWidth(), image.getCurrentImage().getHeight());
			return all;
		}

		Rectangle r = new Rectangle((int) (selection.getX() / scale), (int) (selection.getY() / scale), (int) (selection.getWidth() / scale), (int) (selection.getHeight() / scale));

		return r;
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

			if (selection != null) {
				Graphics2D visual = (Graphics2D) g.create();
				visual.setColor(BLUE);
				visual.draw(selection);

				visual.dispose();

			}

			g2.dispose();

		}
	}

	//override methods for MouseAdapter here 
	//not sure if its the right place?


	public void startAdapter() {

		mouse = new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.out.println("click");
				setSelection(null);
			}

			@Override
			public void mousePressed(MouseEvent e) {
				System.out.println("press");
				startX = e.getX();
				startY = e.getY();
				selection = new Rectangle(startX, startY, 0, 0);

				repaint();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				System.out.println("release");

				if (selection == null) {
					System.out.println("selection null");
					return;
				}

				selection.setBounds(Math.min(startX, e.getX()), Math.min(startY, e.getY()), Math.abs(e.getX() - startX), Math.abs(e.getY() - startY)); //selection can be set from bottom-right to top-left

				System.out.println(selection);

				repaint();
				getParent().revalidate();

				startX = -1;
				startY = -1;

			}

			@Override
			public void mouseDragged(MouseEvent e) {
				System.out.println("drag");

				selection.setBounds(Math.min(startX, e.getX()), Math.min(startY, e.getY()), Math.abs(e.getX() - startX), Math.abs(e.getY() - startY));
				repaint();

			}
		};

		addMouseListener(mouse);
		addMouseMotionListener(mouse);

	}
}
