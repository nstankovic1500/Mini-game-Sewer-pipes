package lab;

import java.awt.Color;
import java.awt.Graphics;

public class LeftUpPipe extends Pipe {
	private final int[] arrowXPoints = new int[3];
	private final int[] arrowYPoints = new int[3];

	public LeftUpPipe() {
		super(Direction.LEFT, Direction.UP);
		arrowYPoints[0] = 19;
		arrowYPoints[1] = 9;
		arrowYPoints[2] = 19;

		arrowXPoints[0] = 41;
		arrowXPoints[1] = 37;
		arrowXPoints[2] = 33;
	}

	@Override
	public void paint(Graphics graphics) {
		super.paint(graphics);
		graphics.setColor(pipeInteriorColor);
		graphics.fillRect(0, 19, 57, 38);
		graphics.fillRect(19, 0, 38, 57);
		graphics.setColor(Color.BLACK);
		graphics.drawLine(0, 19, 19, 19);
		graphics.drawLine(19, 19, 19, 0);

		graphics.drawLine(0, 57, 57, 57);
		graphics.drawLine(57, 57, 57, 0);

		graphics.drawLine(19, 38, 38, 38);
		graphics.drawLine(38, 38, 38, 19);
		graphics.fillPolygon(arrowXPoints, arrowYPoints, 3);
		paintWater(graphics);
	}
}
