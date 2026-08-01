package lab;

import java.awt.Color;
import java.awt.Graphics;

public class LeftRightPipe extends Pipe {
	private final int[] arrowXPoints = new int[3];
	private final int[] arrowYPoints = new int[3];

	public LeftRightPipe() {
		super(Direction.LEFT, Direction.RIGHT);
		arrowXPoints[0] = 57;
		arrowXPoints[1] = 57;
		arrowXPoints[2] = 67;

		arrowYPoints[0] = 33;
		arrowYPoints[1] = 41;
		arrowYPoints[2] = 37;
	}

	@Override
	public void paint(Graphics graphics) {
		super.paint(graphics);
		graphics.setColor(pipeInteriorColor);
		graphics.fillRect(0, 19, 75, 38);
		graphics.setColor(Color.BLACK);
		graphics.drawLine(0, 19, 75, 19);
		graphics.drawLine(0, 57, 75, 57);
		graphics.drawLine(19, 37, 56, 37);
		graphics.fillPolygon(arrowXPoints, arrowYPoints, 3);
		paintWater(graphics);
	}
}
