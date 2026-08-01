package lab;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Stroke;

public class Pipe extends Tile {
	private static final int TILE_SIZE = 75;
	private static final int CENTER = TILE_SIZE / 2;
	private static final int WATER_WIDTH = 12;

	protected final Color pipeInteriorColor = new Color(204, 204, 204);
	private final Direction inputDirection;
	private final Direction outputDirection;
	private volatile int waterProgress = -1;

	protected Pipe(Direction inputDirection, Direction outputDirection) {
		this.inputDirection = inputDirection;
		this.outputDirection = outputDirection;
		backgroundColor = new Color(170, 170, 170);
		setBackground(backgroundColor);
	}

	@Override
	public boolean canBeSelected() {
		return true;
	}

	@Override
	public void paint(Graphics graphics) {
		super.paint(graphics);
	}

	public Direction outputDirection() {
		return outputDirection;
	}

	public boolean canReceiveWaterFrom(Direction direction) {
		return inputDirection == direction;
	}

	public void setWaterProgress(int waterProgress) {
		this.waterProgress = waterProgress;
	}

	public void clearWater() {
		waterProgress = -1;
	}

	protected void paintWater(Graphics graphics) {
		if (waterProgress < 0) {
			return;
		}

		Graphics2D graphics2D = (Graphics2D) graphics;
		Stroke previousStroke = graphics2D.getStroke();
		graphics2D.setColor(new Color(0, 119, 190));
		graphics2D.setStroke(new BasicStroke(WATER_WIDTH, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

		Point start = pointFor(inputDirection);
		Point center = new Point(CENTER, CENTER);
		Point end = pointFor(outputDirection);
		double totalDistance = start.distance(center) + center.distance(end);
		double remainingDistance = totalDistance * Math.min(waterProgress, 100) / 100.0;

		remainingDistance = drawSegment(graphics2D, start, center, remainingDistance);
		drawSegment(graphics2D, center, end, remainingDistance);
		graphics2D.setStroke(previousStroke);
	}

	private double drawSegment(Graphics2D graphics2D, Point start, Point end, double remainingDistance) {
		if (remainingDistance <= 0) {
			return 0;
		}

		double segmentDistance = start.distance(end);
		if (remainingDistance >= segmentDistance) {
			graphics2D.drawLine(start.x, start.y, end.x, end.y);
			return remainingDistance - segmentDistance;
		}

		double ratio = remainingDistance / segmentDistance;
		int partialX = (int) Math.round(start.x + (end.x - start.x) * ratio);
		int partialY = (int) Math.round(start.y + (end.y - start.y) * ratio);
		graphics2D.drawLine(start.x, start.y, partialX, partialY);
		return 0;
	}

	private Point pointFor(Direction direction) {
		switch (direction) {
		case UP:
			return new Point(CENTER, 0);
		case DOWN:
			return new Point(CENTER, TILE_SIZE);
		case LEFT:
			return new Point(0, CENTER);
		case RIGHT:
			return new Point(TILE_SIZE, CENTER);
		default:
			throw new IllegalStateException("Unknown direction: " + direction);
		}
	}
}
