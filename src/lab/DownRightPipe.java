package lab;

import java.awt.Color;
import java.awt.Graphics;

public class DownRightPipe extends Pipe {
	private final int[] arrowXPoints = new int[3];
	private final int[] arrowYPoints = new int[3];

	public DownRightPipe() {
		super(Direction.DOWN, Direction.RIGHT);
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
		graphics.fillRect(19, 0, 38, 57);
		graphics.fillRect(19, 19, 57, 38);

		graphics.setColor(Color.BLACK);
		graphics.drawLine(57, 19, 75, 19);
		graphics.drawLine(57, 19, 57, 0);

		graphics.drawLine(19, 0, 19, 57);
		graphics.drawLine(19, 57, 75, 57);

		graphics.drawLine(38, 19, 38, 38);
		graphics.drawLine(38, 38, 57, 38);
		graphics.fillPolygon(arrowXPoints, arrowYPoints, 3);
		paintWater(graphics);
	}
}
