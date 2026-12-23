package djaguite.collections.graph;

import djaguite.collections.common.Iterator;

public class Graph<T> implements GraphADT<T> {
    protected int DEFAULT_CAPACITY = 10; // initial capacity of the graph
    protected int numVertices; // number of vertices in the graph
    protected boolean[][] adjMatrix; // adjacency matrix to represent edges
    protected T[] vertices; // array to store the vertices

    @SuppressWarnings("unchecked")
    public Graph() {
        this.numVertices = 0;
        this.adjMatrix = new boolean[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
        this.vertices = (T[]) new Object[DEFAULT_CAPACITY];
    }


    @Override
    public void addVertice(T vertex) {
        if(size() == vertices.length){
            expandCapacity();
        }
        vertices[numVertices] = vertex;
        for(int i = 0; i <= numVertices; i++){
            adjMatrix[numVertices][i] = false;
            adjMatrix[i][numVertices] = false;
        }
        numVertices++;
    }
    private void expandCapacity(){
        int newCapacity = vertices.length * 2;
        @SuppressWarnings("unchecked")
        T[] newVertices = (T[]) new Object[newCapacity];
        boolean[][] newAdjMatrix = new boolean[newCapacity][newCapacity];   
        for(int i = 0; i < numVertices; i++){
            newVertices[i] = vertices[i];
            for(int j = 0; j < numVertices; j++){
                newAdjMatrix[i][j] = adjMatrix[i][j];
            }
        }
        vertices = newVertices;
        adjMatrix = newAdjMatrix;
    }

    @Override
    public void removeVertex(T vertex) {
       int index = getIndex(vertex);
        if(index != -1){
              for(int i = index; i < numVertices - 1; i++){
                    vertices[i] = vertices[i + 1];
                    for(int j = 0; j < numVertices; j++){
                        adjMatrix[i][j] = adjMatrix[i + 1][j];
                    }
                }
                for(int j = index; j < numVertices - 1; j++){
                        for(int i = 0; i < numVertices; i++){
                            adjMatrix[i][j] = adjMatrix[i][j + 1];
                        }
                }
                numVertices--;
                vertices[numVertices] = null; // Optional: clear the last vertex

          } else {
                throw new IllegalArgumentException("Vertex not found in the graph.");
          }
    }

    @Override
    public void addEdge(T vertex1, T vertex2) {
        addEdge(getIndex(vertex1), getIndex(vertex2));
    }
    public void addEdge(int index1, int index2) {
       if(indexValid(index1) && indexValid(index2)){
            adjMatrix[index1][index2] = true;
            adjMatrix[index2][index1] = true; // For undirected graph
        }
    }
    private boolean indexValid(int index){
        return index >= 0 && index < numVertices;
    }
    private int getIndex(T vertex){
        for(int i = 0; i < numVertices; i++){
            if(vertices[i].equals(vertex)){
                return i;
            }
        }
        return -1; // vertex not found
    }

    @Override
    public void removeEdge(T vertex1, T vertex2) {
        int index1 = getIndex(vertex1);
        int index2 = getIndex(vertex2);
        if(indexValid(index1) && indexValid(index2)){
            adjMatrix[index1][index2] = false;
            adjMatrix[index2][index1] = false; // For undirected graph
        }
    }

    @Override
    public Iterator<T> iteratorBFS(T startVertex) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'iteratorBFS'");
    }

    @Override
    public Iterator<T> iteratorDFS(T startVertex) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'iteratorDFS'");
    }

    @Override
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {
         // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'iteratorShortestPath'");
    }

    @Override
    public boolean isEmpty() {
        return numVertices == 0;
    }

    @Override
    public boolean isConnected() {
        for(int i = 0; i < numVertices; i++){
            boolean hasEdge = false;
            for(int j = 0; j < numVertices; j++){
                if(adjMatrix[i][j]){
                    hasEdge = true;
                    break;
                }
            }
            if(!hasEdge){
                return false;
            }
        }
        return true;
    }

    @Override
    public int size() {
       return numVertices;
    }
    
}
