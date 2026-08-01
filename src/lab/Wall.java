package lab;

import java.awt.Color;

public class Wall extends Tile {
	public Wall() {
		backgroundColor = new Color(170, 170, 170);
		setBackground(backgroundColor);
	}

	@Override
	public boolean canBeSelected() {
		return true;
	}
}
