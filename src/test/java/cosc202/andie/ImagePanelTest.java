/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package cosc202.andie;

import java.awt.Rectangle;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author jonis575
 */
public class ImagePanelTest {
	
	private ImagePanel testPanel;
	
	public ImagePanelTest() {
	}
	
	@BeforeEach
	public void setUp() {
		testPanel = new ImagePanel();
	}
	
	@AfterEach
	public void tearDown() {
	}
	
	@Test
	public void testGetZoomAfterSetZoom() {
		testPanel.setZoom(120.0);
		assertEquals(testPanel.getZoom(), 120.0);
	}
	
	@Test
	public void testSelection() {
		Rectangle testRectangle = new Rectangle(10, 20, 25, 45);
		testPanel.setSelection(testRectangle);
		assertEquals(testPanel.getSelection(), testRectangle);
	}
	
	@Test
	public void testCropMode() {
		testPanel.setDrawMode(2);
		assertEquals(testPanel.getDrawMode(), 2);
	}
	
	@Test 
	public void testImageNotNull() {
		assertNotNull(testPanel.getImage());
}
	
	
}
