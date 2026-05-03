/*
 * CSCI 310 - Data Structures
 * HW 13 - Graph Class, Part 4
 * Alexander Brown
*/

// Single exception used for the entire String Graph project.
public class GraphException extends RuntimeException {
	public GraphException() {
		// Default constructor
		super();
	}

	public GraphException(String s) {
		// Constructs a graphException with the specified detail message.
		super(s);
	}
}
