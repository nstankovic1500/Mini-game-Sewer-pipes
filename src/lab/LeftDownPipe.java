package lab;

import java.awt.Color;
import java.awt.Graphics;

public class LeftDownPipe extends Pipe {
	private final int[] arrowXPoints = new int[3];
	private final int[] arrowYPoints = new int[3];

	public LeftDownPipe() {
		super(Direction.LEFT, Direction.DOWN);
		arrowYPoints[0] = 57;
		arrowYPoints[1] = 67;
		arrowYPoints[2] = 57;

		arrowXPoints[0] = 41;
		arrowXPoints[1] = 37;
		arrowXPoints[2] = 33;
	}

	@Override
	public void paint(Graphics graphics) {
		super.paint(graphics);
		graphics.setColor(pipeInteriorColor);
		graphics.fillRect(0, 19, 57, 38);
		graphics.fillRect(19, 19, 38, 57);
		graphics.setColor(Color.BLACK);
		graphics.drawLine(0, 19, 57, 19);
		graphics.drawLine(57, 19, 57, 75);
		graphics.drawLine(0, 57, 18, 57);
		graphics.drawLine(19, 38, 38, 38);
		graphics.drawLine(38, 38, 38, 57);
		graphics.drawLine(18, 57, 18, 75);
		graphics.drawLine(19, 37, 37, 37);
		graphics.fillPolygon(arrowXPoints, arrowYPoints, 3);
		paintWater(graphics);
	}
}
