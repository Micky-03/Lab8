package datastruct;

public class GraphMat implements Graph {
    private int[][] matrix;
    private int numEdge;

    public GraphMat() {

    }

    public GraphMat(int n) {
        init(n);
    }

    @Override
    public void init(int n) {
        matrix = new int[n][n];
        numEdge = 0;
    }

    @Override
    public int getNumEdge() {
        return numEdge;
    }

    @Override
    public void setEdge(int i, int j, int w) {
        assert w != 0 : "cannot set weight to 0";
        if (matrix[i][j] == 0)
            numEdge++;
        matrix[i][j] = w;
    }

    @Override
    public boolean isEdge(int i, int j) {
        return matrix[i][j] != 0;
    }

    @Override
    public int getWeight(int i, int j) {
        return matrix[i][j];
    }

    public String toString() {
        StringBuffer out = new StringBuffer();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                out.append(getWeight(i, j) + " ");
            }
            out.append("\n");
        }

        return out.toString();
    }
}
