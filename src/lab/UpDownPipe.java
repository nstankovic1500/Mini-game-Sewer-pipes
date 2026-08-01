package lab;

import java.awt.Color;
import java.awt.Graphics;

public class UpDownPipe extends Pipe {
	private final int[] arrowXPoints = new int[3];
	private final int[] arrowYPoints = new int[3];

	public UpDownPipe() {
		super(Direction.UP, Direction.DOWN);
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
		graphics.fillRect(19, 0, 38, 75);
		graphics.setColor(Color.BLACK);
		graphics.drawLine(19, 0, 19, 75);
		graphics.drawLine(57, 0, 57, 75);
		graphics.drawLine(37, 19, 37, 56);
		graphics.fillPolygon(arrowXPoints, arrowYPoints, 3);
		paintWater(graphics);
	}
}
