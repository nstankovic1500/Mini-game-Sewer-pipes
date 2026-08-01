package lab;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Checkbox;
import java.awt.CheckboxGroup;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Panel;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Application extends Frame {
	private final PipeGrid pipeGrid;
	private final Button addButton = new Button("Add");
	private final Button runWaterButton = new Button("Run Water");
	private final CheckboxGroup pipeOptions = new CheckboxGroup();
	private final Checkbox leftRightPipe = new Checkbox("Left-Right", false, pipeOptions);
	private final Checkbox upDownPipe = new Checkbox("Up-Down", false, pipeOptions);
	private final Checkbox downUpPipe = new Checkbox("Down-Up", false, pipeOptions);
	private final Checkbox leftDownPipe = new Checkbox("Left-Down", false, pipeOptions);
	private final Checkbox leftUpPipe = new Checkbox("Left-Up", false, pipeOptions);
	private final Checkbox upRightPipe = new Checkbox("Up-Right", false, pipeOptions);
	private final Checkbox downRightPipe = new Checkbox("Down-Right", false, pipeOptions);
	private final Panel controls = new Panel(new GridLayout(0, 1, 0, 0));

	public Application() {
		pipeGrid = new PipeGrid(5, 5);
		setTitle("Pipes");
		setLocation(500, 150);
		addListeners();
		populateWindow();
		pack();
		setResizable(false);
		setVisible(true);
	}

	private void populateWindow() {
		controls.add(leftRightPipe);
		controls.add(upDownPipe);
		controls.add(downUpPipe);
		controls.add(leftDownPipe);
		controls.add(leftUpPipe);
		controls.add(upRightPipe);
		controls.add(downRightPipe);
		controls.add(addButton);
		controls.add(runWaterButton);
		add(pipeGrid);
		add(controls, BorderLayout.EAST, 0);
	}

	private void addListeners() {
		addButton.addActionListener(actionEvent -> pipeGrid.replaceSelectedTile(selectedPipeIndex()));
		runWaterButton.addActionListener(actionEvent -> pipeGrid.startWaterFlow());
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent event) {
				dispose();
			}
		});
	}

	private int selectedPipeIndex() {
		if (leftRightPipe.getState()) return 0;
		if (upDownPipe.getState()) return 1;
		if (downUpPipe.getState()) return 2;
		if (leftDownPipe.getState()) return 3;
		if (leftUpPipe.getState()) return 4;
		if (upRightPipe.getState()) return 5;
		if (downRightPipe.getState()) return 6;
		return -1;
	}

	public static void main(String[] args) {
		new Application();
	}
}
