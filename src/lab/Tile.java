package lab;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public abstract class Tile extends Canvas {
	private static final int TILE_SIZE = 75;

	protected Color backgroundColor = new Color(170, 170, 170);
	private boolean selected = false;

	public Tile() {
		setBackground(backgroundColor);
		setPreferredSize(new Dimension(TILE_SIZE, TILE_SIZE));
		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent event) {
				try {
					PipeGrid.requestSelection(Tile.this);
				} catch (InvalidSelectionException exception) {
					// Non-selectable tiles ignore click selection.
				}
			}
		});
	}

	public abstract boolean canBeSelected();

	public void select() throws InvalidSelectionException {
		if (!canBeSelected()) {
			throw new InvalidSelectionException();
		}

		selected = true;
		repaint();
	}

	boolean isSelected() {
		return selected;
	}

	void setSelected(boolean selected) {
		this.selected = selected;
	}

	@Override
	public void paint(Graphics graphics) {
		if (selected) {
			graphics.setColor(Color.RED);
			graphics.fillRect(0, 0, getWidth(), getHeight());
			graphics.setColor(backgroundColor);
			graphics.fillRect(2, 2, getWidth() - 5, getHeight() - 5);
		}
	}
}
