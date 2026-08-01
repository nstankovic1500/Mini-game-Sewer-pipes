package lab;

public class InvalidSelectionException extends Exception {
	public InvalidSelectionException() {
		super("Tile cannot be selected.");
	}
}
