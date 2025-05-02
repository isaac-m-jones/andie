package cosc202.andie;

import java.awt.*;
import static java.awt.Color.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ResourceBundle;
import javax.swing.*;
import javax.swing.colorchooser.AbstractColorChooserPanel;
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
	private int startX = -1;
	private int startY = -1;
	private MouseAdapter mouse;
	private boolean cropMode;
	private int drawMode;
	private Color selectedColor;
	private boolean fill;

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
	}

	public void setSelection(Rectangle selection) {

		if (selection == null) {
			startX = -1;
			startY = -1;
			this.selection = null;
		} else {
			this.selection = selection.getBounds();
		}
		//this.selection = selection;
		repaint();

	}

	public Rectangle getSelection() {

		if (selection == null) {
			return null;
		}

		Rectangle r = new Rectangle((int) (selection.getX() / scale), (int) (selection.getY() / scale), (int) (selection.getWidth() / scale), (int) (selection.getHeight() / scale));

		return r;
	}

	public void setCropMode(boolean b) {
		this.cropMode = b;
		if (cropMode) {
			startCropAdapter();
		} else {
			removeMouseListener(mouse);
			removeMouseMotionListener(mouse);
		}
	}

	public void setDrawMode(int i) {
		this.drawMode = i;
		if (drawMode != 0) {
			
			//colour selection option here
			JColorChooser chooser = new JColorChooser();
			chooser.setChooserPanels(new AbstractColorChooserPanel[] {chooser.getChooserPanels() [1] });
			
			AbstractColorChooserPanel[] absPanels = chooser.getChooserPanels();

		JDialog colorSelection = JColorChooser.createDialog(null, "select a color", true, chooser, null, null);
		colorSelection.setVisible(true);
			Color selectedColor = chooser.getColor();
			
			
			if(selectedColor != null){
				this.selectedColor = selectedColor;
			} 

			startDrawAdapter();
		} else {
			removeMouseListener(mouse);
			removeMouseMotionListener(mouse);
		}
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

				switch (drawMode) {
					case 1 -> {
						draw.setColor(selectedColor);
						draw.draw(selection);
					}
					case 2 -> {
						draw.setColor(selectedColor);
						draw.drawOval((int) selection.getX(), (int) selection.getY(), (int) selection.getWidth(), (int) selection.getHeight());
					}
					case 3 -> {
						draw.setColor(selectedColor);
						draw.drawLine((int) selection.getX(), (int) selection.getY(), (int) selection.getX() + (int) selection.getWidth(), (int) selection.getY() + (int) selection.getHeight());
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
				startX = e.getX();
				startY = e.getY();
				selection = new Rectangle(startX, startY, 0, 0);

				repaint();
			}

			@Override
			public void mouseReleased(MouseEvent e) {

				if (selection == null || image.getCurrentImage() == null) {
					System.out.println("selection null or no image");
					setSelection(null);
					return;
				}

				//clamp x and y to 0 here
				int x;
				int y;
				int width;
				int height;

				if (e.getX() >= startX) {
					x = Math.max(0, startX);
					width = Math.min(e.getX(), (int) (image.getCurrentImage().getWidth() * scale)) - x;
				} else {
					x = Math.max(0, e.getX());
					width = Math.min(startX, (int) (image.getCurrentImage().getWidth() * scale)) - x;
				}

				if (e.getY() >= startY) {
					y = Math.max(0, startY);
					height = Math.min(e.getY(), (int) (image.getCurrentImage().getHeight() * scale)) - y;
				} else {
					y = Math.max(0, e.getY());
					height = Math.min(startY, (int) (image.getCurrentImage().getHeight() * scale)) - y;
				}

				width = Math.max(0, width);
				height = Math.max(0, height);

				selection.setBounds(x, y, width, height); //selection can be set from bottom-right to top-left

				System.out.println(selection);
				//repaint();
				startX = -1;
				startY = -1;

				int option = JOptionPane.showOptionDialog(null, bundle.getString("CONFIRM CROP?"), null, JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, null, null);

//						 Check the return value from the dialog box.
				if (option == JOptionPane.OK_OPTION) {
					image.apply(new Crop());
				}
				setCropMode(false);
				setSelection(null);

				repaint();
				revalidate();

//					removeMouseListener(mouse);
//					removeMouseMotionListener(mouse);
			}

			@Override
			public void mouseDragged(MouseEvent e) {

				selection.setBounds(
						Math.min(startX, e.getX()),
						Math.min(startY, e.getY()),
						Math.abs(e.getX() - startX),
						Math.abs(e.getY() - startY));

				repaint();
			}
		};

		addMouseListener(mouse);
		addMouseMotionListener(mouse);

	}

	private void startDrawAdapter() {

		mouse = new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				setSelection(null);
				repaint();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				startX = e.getX();
				startY = e.getY();
				selection = new Rectangle(startX, startY, 0, 0);

				repaint();
			}

			@Override
			public void mouseReleased(MouseEvent e) {

				if (selection == null || image.getCurrentImage() == null) {
					System.out.println("selection null or no image");
					setSelection(null);
					return;
				}

				//clamp x and y to 0 here
//				int x;
//				int y;
//				int width;
//				int height;
//
//				if (e.getX() >= startX) {
//					x = Math.max(0, startX);
//					width = Math.min(e.getX(), (int) (image.getCurrentImage().getWidth() * scale)) - x;
//				} else {
//					x = Math.max(0, e.getX());
//					width = Math.min(startX, (int) (image.getCurrentImage().getWidth() * scale)) - x;
//				}
//
//				if (e.getY() >= startY) {
//					y = Math.max(0, startY);
//					height = Math.min(e.getY(), (int) (image.getCurrentImage().getHeight() * scale)) - y;
//				} else {
//					y = Math.max(0, e.getY());
//					height = Math.min(startY, (int) (image.getCurrentImage().getHeight() * scale)) - y;
//				}
//
//				width = Math.max(0, width);
//				height = Math.max(0, height);
//
//				selection.setBounds(x, y, width, height); //selection can be set from bottom-right to top-left
				

					selection.setBounds(
						Math.min(startX, e.getX()),
						Math.min(startY, e.getY()),
						Math.abs(e.getX() - startX),
						Math.abs(e.getY() - startY));
				
				
				System.out.println(selection);
				startX = -1;
				startY = -1;

				image.apply(new Draw(drawMode, selectedColor));

				setDrawMode(0);
				setSelection(null);

				repaint();
				revalidate();

			}

			@Override
			public void mouseDragged(MouseEvent e) {

				selection.setBounds(
						Math.min(startX, e.getX()),
						Math.min(startY, e.getY()),
						Math.abs(e.getX() - startX),
						Math.abs(e.getY() - startY));

				repaint();
			}
		};

		addMouseListener(mouse);
		addMouseMotionListener(mouse);

	}
}
