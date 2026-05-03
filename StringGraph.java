/*
 * CSCI 310 - Data Structures
 * HW 07 - Graph Class, Part 3
 * Alexander Brown
*/

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class StringGraph extends Object implements Graph {
	protected String[] labels = null; // 1D array that stores the vertex labels.
	protected boolean[][] edgeMatrix = null; // 2D array that stores adjacencies between pairs of vertices.
	protected int numVertices = 0; // Number of vertices in this graph (the "order" of this graph).
	protected int numEdges = 0; // Number of edges in this graph (the "size" of this graph).
	protected int capacity = 0; // Number of vertices that can be stored in this graph before the size of the labels and adjacency arrays needs to be increased.

	public StringGraph() {
		// Default constructor sets initial capacity to the value indicated by the constant value Graph.Default_Capacity. Note: This constructor calls the parameterized constructor that takes an initial capacity.
		this(Graph.DEFAULT_CAPACITY);
	}

	public StringGraph(int initCapacity) throws GraphException {
		// Parameterized constructor sets initial capacity to given capacity.
		// throws GraphException - if initialCapacity is < 1
		if (initCapacity < 1) {
			throw new GraphException("Initial capacity must be positive.");
		}

		capacity = initCapacity;
		labels = new String[capacity];
		edgeMatrix = new boolean[capacity][capacity];

		for (int i = 0; i < capacity; i++) {
			labels[i] = null;
			for (int j = 0; j < capacity; j++) {
				edgeMatrix[i][j] = false;
			}
		}

		numVertices = 0;
		numEdges = 0;
	}

	public StringGraph(String[] initVertices) {
		// Parameterized constructor gives initial set of vertex labels. Constructs a graph with capacity equal to the number of labels, adds a vertex for each given label, and adds no edges.
		this(initVertices.length);
		addVertices(initVertices);
	}

	public StringGraph(String[] initVertices, String[][] initEdges) {
		// Parameterized constructor gives initial set of vertex labels and edges. Constructs a graph with capacity equal to the number of labels, adds a vertex for each given label, and adds the edges specified.
		this(initVertices.length);
		addVertices(initVertices);
		addEdges(initEdges);
	}

	@Override public int numberOfVertices() {
		// Returns the number of vertices in this graph (the "order" of this graph).
		return numVertices;
	}

	@Override public int numberOfEdges() {
		// Returns the number of edges in this graph (the "size" of this graph).
		return numEdges;
	}

	@Override public int capacity() {
		// Returns the number of vertices that can be added to this graph before the array of vertices needs to be increased.
		return this.capacity;
	}

	@Override public void resize(int newCapacity) {
		// Returns the number of vertices that can be added to this graph before the array of vertices needs to be increased.
		if (newCapacity > capacity) {
			increaseCapacity(newCapacity);
		} else if (newCapacity < capacity) {
			decreaseCapacity(newCapacity);
		}
	}

	private void increaseCapacity(int biggerCapacity) {
		// Increases the the size of labels array and adjacency matrix and sets the capacity variable to biggerCapacity.
		
		// Making arrays bigger
		// Array of labels
		String[] tempLabels = new String[biggerCapacity];
		System.arraycopy(labels, 0, tempLabels, 0, capacity);
		labels = tempLabels;

		// Adjacency matrix
		boolean[][] tempMatrix = new boolean[biggerCapacity][biggerCapacity];
		for (int i = 0; i < biggerCapacity; i++) {
			for (int j = 0; j < biggerCapacity; j++) {
				if (i < capacity && j < capacity) {
					tempMatrix[i][j] = edgeMatrix[i][j];
				} else {
					tempMatrix[i][j] = false;
				}
			}
		}

		edgeMatrix = tempMatrix;
		capacity = biggerCapacity;
	}

	private void decreaseCapacity(int smallerCapacity) {
		if (smallerCapacity < numVertices) {
			throw new GraphException("New capacity is less than number of vertices.");
		}

		String[] tempLabels = new String[smallerCapacity];
		System.arraycopy(labels, 0, tempLabels, 0, smallerCapacity);
		labels = tempLabels;
	
		// Adjacency matrix
		boolean[][] tempMatrix = new boolean[smallerCapacity][smallerCapacity];

		for (int i = 0; i < smallerCapacity; i++) {
			for (int j = 0; j < smallerCapacity; j++) {
				tempMatrix[i][j] = edgeMatrix[i][j];
			}
		}

		edgeMatrix = tempMatrix;
		capacity = smallerCapacity;
	}

	private int getIndex(String vertex) {
		// Returns the index at which a vertex label is stored. Returns -1 if not found.
		for (int i = 0; i < numVertices; i++) {
			if (vertex.equals(labels[i])) {
				return i;
			}
		}
		return -1;
	}

	@Override public boolean vertexExists(String vertex) {
		// Determines if a vertex with the given label exists.
		return getIndex(vertex) != -1;
	}

	@Override public void addVertex(String newVertex) {
		// Adds a new vertex to this graph.
		if (vertexExists(newVertex)) {
			throw new GraphException("Vertex already exists");
		}
	
		// if array of vertices is full, we need to expand it and
		// also expand edgeMatrix
		if (this.numberOfVertices() == this.capacity()) {
			resize(2 * capacity);
		}
		
		labels[numVertices] = newVertex;
		numVertices++;
	}

	@Override public final void addVertices(String[] newVertices) {
		// Adds one or more vertices to this graph.
		for (String vertex : newVertices) {
			addVertex(vertex);
		}
	}

	@Override public boolean edgeExists(String vertex1, String vertex2) {
		// Determines if an edge with the given end vertices exists.
		int i = getIndex(vertex1);
		if (i == -1) {
			throw new GraphException("Vertex does not exist");
		}

		int j = getIndex(vertex2);
		if (j == -1) {
			throw new GraphException("Vertex does not exist");
		}
		
		return this.edgeMatrix[i][j];
	}

	@Override public void addEdge(String vertex1, String vertex2) {
		// Adds a new edge.
		int i = getIndex(vertex1);
		if (i == -1) {
			throw new GraphException("Vertex does not exist");
		}

		int j = getIndex(vertex2);
		if (j == -1) {
			throw new GraphException("Vertex does not exist");
		}

		if (edgeMatrix[i][j] == true) {
			throw new GraphException("Edge already exists");
		}

		edgeMatrix[i][j] = true;
		edgeMatrix[j][i] = true;
		numEdges++;
	}

	@Override public final void addEdges(String[][] newEdges) {
		// Adds multiple edges. Each row i in the edges parameter represents the pair of vertices edges[i][0] and edges[i][1] for a new edge.
		for (String[] vertexPair : newEdges) {
			addEdge(vertexPair[0], vertexPair[1]);
		}
	}

	@Override public String[] getVertices() {
		// Creates and returns a new array of Strings containing the vertices of this graph. The length of the returned array equals the number of vertices. The order of the vertices is unspecified.
		String[] temp = new String[numVertices];

		// copy labels into temp
		System.arraycopy(labels, 0, temp, 0, temp.length);
		return temp;
	}

	@Override public String[][] getEdges() {
		// Creates and returns a new 2D array of strings containing the edges of this graph. The size of the returned array is m x 2. In other words, there is one row for each edge. The order of the edges is unspecified and the order of the vertices in each edge is also unspecified. For example, a graph with the three edges {"A", "B"}, {"C", "A"}, and {"F", "D"} may return: { {"A", "B"}, {"C", "A"}, {"F", "D"} }
		String[][] temp = new String[numEdges][2];
		int edgeCount = 0;
		
		for (int i = 0; i < numVertices; i++) {
			for (int j = 0; j < i; j++) {
				if (edgeMatrix[i][j]) {
					temp[edgeCount][0] = labels[i];
					temp[edgeCount][1] = labels[j];
					edgeCount++;
				}
			}
		}
		return temp;
	}

	public String getGraphString() {
		// Return a string showing the vertices and edges of this graph. The vertices are in sorted order. The two vertices of each edge are in sorted order and the list of all edges are shown in sorted order.
		String[] vertices = this.getVertices();
		Arrays.sort(vertices);

		String[][] edges = this.getEdges();
		for (String[] edge : edges) {
			Arrays.sort(edge);
		}

		// comparator with lambda expression
		java.util.Comparator<String[]> comp = (String[] a, String[] b) -> {
			if (!a[0].equals(b[0])) {
				return a[0].compareTo(b[0]);
			} else {
				return a[1].compareTo(b[1]);
			}
		};

		Arrays.sort(edges, comp);

		String s = "Vertices: " + Arrays.toString(vertices);
		s += "\nEdges:";
		for (String[] edge : edges) {
			s += "\n" + Arrays.toString(edge);
		}

		return s;
	}

	public String getMatrixString() {
		// Returns a string containing the adjacency matrix for this graph. The entire adjacency matrix is not necessarily included. Only rows and columns corresponding to vertices are provided. True values are shown as "T" and false values are shown as "-". The rows and columns are labeled with both the index as well as the vertex label.
		String s = "";
		boolean n;

		// column headings (labels)
		s += "    ";
		for (int i = 0; i < numVertices; i++) {
			s += String.format("$3s", labels[i]);
		}
		s += "\n";

		// column headings (rows)
		s += "    ";
		for (int i = 0; i < numVertices; i++) {
			s += String.format("$3d", i);
		}
		s += "\n\n";

		// individual rows, with row heading before each
		for (int r = 0; r < numVertices; r++) {
			s += String.format("%s", labels[r]);
			s += String.format(" %-2s", r);
			for (int c = 0; c < numVertices; c++) {
				n = edgeMatrix[r][c];
				if (n == false) {
					s = s + String.format("%3s", "-");
				} else {
					s = s + String.format("%3s", "T");
				}
			}
			s += "\n";
		}

		return s;
	}

	@Override public String toString() {
		// Returns a string representation of this Graph.
		String s = "";
		s += getMatrixString();
		s += "\n";
		s += getGraphString(); 

		return s;
	}

	@Override public void deleteVertex(String vertex) {
		// Deletes a vertex and all of its incident edges.

		int deleteIndex = getIndex(vertex);
		if (deleteIndex == -1) {
			throw new GraphException("Vertex does not exist");
		}
		
		int lastIndex = numVertices - 1;

		labels[deleteIndex] = labels[lastIndex];

		labels[lastIndex] = null;

		for (int i = 0; i <= lastIndex; i++) {
			if (edgeMatrix[deleteIndex][i]) {
				numEdges--;
			}

			if (i != deleteIndex && i != lastIndex) {
				edgeMatrix[i][deleteIndex] = edgeMatrix[i][lastIndex];
				edgeMatrix[deleteIndex][i] = edgeMatrix[lastIndex][i];
			}
		}

		for (int k = 0; k < numVertices; k++) {
			edgeMatrix[numVertices - 1][k] = false;
			edgeMatrix[k][numVertices - 1] = false;
		}
		numVertices--;
	}

	@Override public void deleteEdge(String vertex1, String vertex2) {
		// Deletes an edge.
		int i = getIndex(vertex1);
		if (i == -1) {
			throw new GraphException("Vertex does not exist");
		}
		
		int j = getIndex(vertex2);
		if (j == -1) {
			throw new GraphException("Vertex does not exist");
		}

		if (edgeMatrix[i][j] = false) {
			throw new GraphException("Edge does not exist");
		}
		
		edgeMatrix[i][j] = false;
		edgeMatrix[j][i] = false;
		numEdges--;
	}

	@Override public int degree(String vertex) {
		// Returns the degree of a vertex.
		int i = getIndex(vertex);
		if (i == -1) {
			throw new GraphException("Vertex does not exist");
		}

		return degree(i);
	}

	private int degree(int index) {
		// Returns the degree of the vertex whose label is stored at the given index in the labels array.
		if (index < 0 || index >= numVertices) {
			throw new GraphException("Index out of bounds");
		}

		int numNeighbors = 0;

		for (int i = 0; i < numVertices; i++) {
			if (edgeMatrix[index][i]) {
				numNeighbors++;
			}
		}
		return numNeighbors;
	}

	@Override public int maxDegree() {
		// Returns the maximum degree of the graph.
		return (int) (degreeStats()[0]);
	}

	@Override public int minDegree() {
		// Returns the minimum degree of the graph.
		return (int) (degreeStats()[1]);
	}

	@Override public double averageDegree() {
		// Returns the average degree of the graph.
		return degreeStats()[2];
	}

	private double[] degreeStats() {
		// Return maximum degree, minimum degree, and average degree of this graph.
		int[] degSeq = degreeSequence();

		int sum = 0;
		for (int deg : degSeq) {
			sum += deg;
		}
		double avgDegree = (double) sum / numVertices;

		double maxDegree = degSeq[0];
		double minDegree = degSeq[numVertices - 1];

		double[] results = new double[3];
		results[0] = maxDegree;
		results[1] = minDegree;
		results[2] = avgDegree;

		return results;
	}

	@Override public int[] degreeSequence() {
		// Return the degree sequence for this graph. The degree sequence is a sequence consisting of the degree of each vertex, sorted from largest to smallest.
		int[] degrees = new int[numVertices];
		for (int v = 0; v < numVertices; v++) {
			degrees[v] = 0;
			for (int i = 0; i < numVertices; i++) {
				degrees[v] += edgeMatrix[v][i] ? 1 : 0;
			}
		}
		Arrays.sort(degrees);

		int left = 0;
		int right = degrees.length - 1;
		int temp;
		while (left < right) {
			temp = degrees[left];
			degrees[left] = degrees[right];
			degrees[right] = temp;
			left++;
			right--;
		}
		return degrees;
	}

	@Override public String[] getNeighbors(String vertex) {
		int source = getIndex(vertex);
		if (source == -1) {
			throw new GraphException("Vertex does not exist");
		}
	
		int[] neighborIndices = getNeighborIndices(source);
		String[] neighbors = new String[neighborIndices.length];
		int neighborIndex;

		for (int i = 0; i < neighborIndices.length; i++) {
			neighborIndex = neighborIndices[i];
			neighbors[i] = labels[neighborIndex];
		}

		return neighbors;
	}

	private int[] getNeighborIndices(int index) {
		if (index < 0 || index >= numVertices) {
			throw new GraphException("Index out of bounds");
		}

		int numNeighbors = degree(index);
		int[] neighborsIncices = new int[numNeighbors];
		int neighborFound = 0;

		for (int i = 0; i < numVertices; i++) {
			if (edgeMatrix[index][i]) {
				neighborsIncices[neighborFound] = i;
				neighborFound++;
			}
		}
		return neighborsIncices;
	}

	@Override public String[] bfsOrder(String vertex) {
		if (!vertexExists(vertex)) {
			throw new GraphException("Vertex does not exist");
		}

		String[] BFS_Order = new String[numVertices];
		int count = 0;
		boolean[] visited = new boolean[numVertices];
		for (int i = 0; i < numVertices; i++) {
			visited[i] = false;
		}
		Queue<String> q = new LinkedList<>();
		q.add(vertex);
		visited[this.getIndex(vertex)] = true;
		BFS_Order[count++] = vertex;

		String w;
		String[] neighbors;
		while (!q.isEmpty()) {
			w = q.remove();
			neighbors = this.getNeighbors(w);
			Arrays.sort(neighbors);
			for (String u : neighbors) {
				if (!visited[this.getIndex(u)]) {
					q.add(u);
					visited[this.getIndex(u)] = true;
					BFS_Order[count++] = u;
				}
			}
		}

		if (count < numVertices) {
			String[] smaller = new String[count];
			System.arraycopy(BFS_Order, 0, smaller, 0, count);
			BFS_Order = smaller;
		}
		return BFS_Order;
	}

	@Override public Graph bfsTree(String vertex) {
		if (!vertexExists(vertex)) {
			throw new GraphException("Vertex does not exist");
		}

		StringGraph bfsTree = new StringGraph();
		boolean[] visited = new boolean[numVertices];
		for (int i = 0; i < numVertices; i++) {
			visited[i] = false;
		}

		Queue<String> q = new LinkedList();
		bfsTree.addVertex(vertex);
		q.add(vertex);
		visited[this.getIndex(vertex)] = true;

		String w;
		String[] neighbors;
		while (!q.isEmpty()) {
			w = q.remove();
			neighbors = this.getNeighbors(w);
			Arrays.sort(neighbors);
			for (String u : neighbors) {
				if (!visited[this.getIndex(u)]) {
					bfsTree.addVertex(u);
					bfsTree.addEdge(w, u);
					q.add(u);
					visited[this.getIndex(u)] = true;
				}
			}
		}
		return bfsTree;
	}

	@Override public String[] dfsOrder(String vertex) {
		if (!vertexExists(vertex)) {
			throw new GraphException();
		}

		String[] order = new String[numVertices];
		int count = 0;

		boolean[] visited = new boolean[numVertices];
		for (int i = 0; i < numVertices; i++) {
			visited[i] = false;
		}

		List<String> S = new LinkedList();
		S.add(0, vertex);
		visited[this.getIndex(vertex)] = true;
		order[count++] = vertex;

		String tos;
		String u = null;
		String[] neighbors;
		boolean foundUnvistedNeighbor;

		while (!S.isEmpty()) {
			tos = S.get(0);
			foundUnvistedNeighbor = false;
			neighbors = this.getNeighbors(tos);
			Arrays.sort(neighbors);
			int i = 0;
			while (i < neighbors.length && !foundUnvistedNeighbor) {
				u = neighbors[i];
				if (!visited[this.getIndex(u)] == false) {
					foundUnvistedNeighbor = true;
					S.add(0, u);
					visited[this.getIndex(u)] = true;
					order[count++] = u;
				}
				i++;
			}
			if (!foundUnvistedNeighbor) {
				S.remove(0);
			}
		}

		if (count < numVertices) {
			String[] smaller = new String[count];
			System.arraycopy(order, 0, smaller, 0, count);
			order = smaller;
		}
		return order;
	}

	@Override public Graph dfsTree(String vertex) {
		if (!vertexExists(vertex)) {
			throw new GraphException();
		}

		StringGraph dfsTree = new StringGraph();
		boolean[] visited = new boolean[numVertices];
		for (int i = 0; i < numVertices; i++) {
			visited[i] = false;
		}

		List<String> S = new LinkedList();
		S.add(0, vertex);
		dfsTree.addVertex(vertex);
		visited[this.getIndex(vertex)] = true;

		String tos;
		String u = null;
		String[] neighbors;
		boolean foundUnvistedNeighbor;

		while (!S.isEmpty()) {
			tos = S.get(0);
			foundUnvistedNeighbor = false;
			neighbors = this.getNeighbors(tos);
			Arrays.sort(neighbors);
			int i = 0;
			while (i < neighbors.length && !foundUnvistedNeighbor) {
				u = neighbors[i];
				if (visited[getIndex(u)] == false) {
					foundUnvistedNeighbor = true;
					S.add(0, u);
					dfsTree.addVertex(u);
					dfsTree.addEdge(tos, u);
					visited[getIndex(u)] = true;
				}
				i++;
			}
			if (!foundUnvistedNeighbor) {
				S.remove(0);
			}
		}
		return dfsTree;
	}

	@Override public boolean isConnected() {
		return bfsOrder(labels[0]).length == numVertices;
	}

	@Override
	public String[] bfsSSSP(String v) throws GraphException {
	    if (!vertexExists(v)) {
	        throw new GraphException("Vertex does not exist");
	    }

	    String[] predecessors = new String[numVertices];
	    Arrays.fill(predecessors, null); // Initialize predecessors to null

	    Queue<String> queue = new LinkedList<>();
	    queue.add(v);

	    boolean[] visited = new boolean[numVertices];
	    visited[getIndex(v)] = true; // Mark the source as visited

	    while (!queue.isEmpty()) {
	        String current = queue.remove();

	        for (String neighbor : getNeighbors(current)) {
	            int neighborIndex = getIndex(neighbor);
	            if (!visited[neighborIndex]) {
	                visited[neighborIndex] = true; // Mark as visited
	                predecessors[neighborIndex] = current; // Set predecessor
	                queue.add(neighbor);
	            }
	        }
	    }

	    return predecessors;
	}

	@Override
	public String[] shortestPath(String s, String t) throws GraphException {
		if (!vertexExists(s) || !vertexExists(t)) {
			throw new GraphException("One or both vertices do not exist");
		}
	
		Queue<String> queue = new LinkedList<>();
		queue.add(s);
	
		boolean[] visited = new boolean[numVertices];
		Arrays.fill(visited, false);
		visited[getIndex(s)] = true;
	
		String[] predecessors = new String[numVertices];
		Arrays.fill(predecessors, null);
	
		while (!queue.isEmpty()) {
			String current = queue.remove();
			if (current.equals(t)) {
				break;
			}
	
			for (String neighbor : getNeighbors(current)) {
				int neighborIndex = getIndex(neighbor);
				if (!visited[neighborIndex]) {
					visited[neighborIndex] = true;
					predecessors[neighborIndex] = current;
					queue.add(neighbor);
				}
			}
		}
	
		if (predecessors[getIndex(t)] == null) {
			return new String[0]; // No path exists
		}
	
		LinkedList<String> path = new LinkedList<>();
		for (String at = t; at != null; at = predecessors[getIndex(at)]) {
			path.addFirst(at);
		}
	
		return path.toArray(new String[0]);
	}
}
