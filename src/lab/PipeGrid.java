package lab;

import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.Panel;

public class PipeGrid extends Panel {
	private static final int TILE_SIZE = 75;
	private static final int FLOW_STEP = 5;
	private static final int FLOW_DELAY_MS = 40;

	private final int rows;
	private final int columns;
	private final Tile[][] tiles;
	private static Tile selectedTile;
	private volatile boolean waterFlowRunning;

	public PipeGrid(int rows, int columns) {
		this.rows = rows;
		this.columns = columns;
		tiles = new Tile[rows][columns];
		setLayout(new GridLayout(rows, columns, 1, 1));
		setPreferredSize(new Dimension(columns * TILE_SIZE, rows * TILE_SIZE));

		for (int row = 0; row < rows; row++) {
			for (int column = 0; column < columns; column++) {
				tiles[row][column] = new Wall();
				add(tiles[row][column]);
			}
		}
	}

	public static synchronized void requestSelection(Tile tile) throws InvalidSelectionException {
		PipeGrid grid = (PipeGrid) tile.getParent();
		grid.select(tile);
	}

	public synchronized void replaceSelectedTile(int pipeIndex) {
		if (selectedTile == null) {
			return;
		}

		Pipe pipe = createPipe(pipeIndex);
		if (pipe == null) {
			return;
		}

		int componentIndex = 0;
		for (int row = 0; row < rows; row++) {
			for (int column = 0; column < columns; column++) {
				if (tiles[row][column].isSelected()) {
					tiles[row][column].setSelected(false);
					remove(tiles[row][column]);
					tiles[row][column] = pipe;
					add(tiles[row][column], componentIndex);
					selectedTile = null;
					revalidate();
					repaint();
					return;
				}
				componentIndex++;
			}
		}
	}

	public synchronized void startWaterFlow() {
		if (waterFlowRunning) {
			return;
		}

		Pipe startPipe = selectedTile instanceof Pipe ? (Pipe) selectedTile : firstPipe();
		if (startPipe == null) {
			return;
		}

		clearWater();
		waterFlowRunning = true;

		Thread flowThread = new Thread(() -> runWaterFlow(startPipe), "water-flow");
		flowThread.setDaemon(true);
		flowThread.start();
	}

	private synchronized void select(Tile tile) throws InvalidSelectionException {
		if (selectedTile != null) {
			selectedTile.setSelected(false);
			selectedTile.repaint();
		}

		if (!tile.canBeSelected()) {
			throw new InvalidSelectionException();
		}

		selectedTile = tile;
		tile.setSelected(true);
		tile.repaint();
	}

	private Pipe createPipe(int pipeIndex) {
		switch (pipeIndex) {
		case 0:
			return new LeftRightPipe();
		case 1:
			return new UpDownPipe();
		case 2:
			return new DownUpPipe();
		case 3:
			return new LeftDownPipe();
		case 4:
			return new LeftUpPipe();
		case 5:
			return new UpRightPipe();
		case 6:
			return new DownRightPipe();
		default:
			return null;
		}
	}

	private void runWaterFlow(Pipe startPipe) {
		try {
			Pipe currentPipe = startPipe;
			int visitedTiles = 0;
			while (currentPipe != null && visitedTiles < rows * columns) {
				animateWaterThrough(currentPipe);
				currentPipe = nextPipeAfter(currentPipe);
				visitedTiles++;
			}
		} finally {
			waterFlowRunning = false;
			EventQueue.invokeLater(this::repaint);
		}
	}

	private void animateWaterThrough(Pipe pipe) {
		for (int progress = 0; progress <= 100; progress += FLOW_STEP) {
			pipe.setWaterProgress(progress);
			EventQueue.invokeLater(this::repaint);

			try {
				Thread.sleep(FLOW_DELAY_MS);
			} catch (InterruptedException exception) {
				Thread.currentThread().interrupt();
				return;
			}
		}
	}

	private synchronized Pipe nextPipeAfter(Pipe pipe) {
		for (int row = 0; row < rows; row++) {
			for (int column = 0; column < columns; column++) {
				if (tiles[row][column] == pipe) {
					Direction outputDirection = pipe.outputDirection();
					int nextRow = row + outputDirection.rowOffset();
					int nextColumn = column + outputDirection.columnOffset();
					return connectedPipeAt(nextRow, nextColumn, outputDirection.opposite());
				}
			}
		}

		return null;
	}

	private Pipe connectedPipeAt(int row, int column, Direction entryDirection) {
		if (row < 0 || row >= rows || column < 0 || column >= columns) {
			return null;
		}

		Tile tile = tiles[row][column];
		if (!(tile instanceof Pipe)) {
			return null;
		}

		Pipe pipe = (Pipe) tile;
		return pipe.canReceiveWaterFrom(entryDirection) ? pipe : null;
	}

	private Pipe firstPipe() {
		for (int row = 0; row < rows; row++) {
			for (int column = 0; column < columns; column++) {
				if (tiles[row][column] instanceof Pipe) {
					return (Pipe) tiles[row][column];
				}
			}
		}

		return null;
	}

	private void clearWater() {
		for (int row = 0; row < rows; row++) {
			for (int column = 0; column < columns; column++) {
				if (tiles[row][column] instanceof Pipe) {
					((Pipe) tiles[row][column]).clearWater();
				}
			}
		}
	}
}
