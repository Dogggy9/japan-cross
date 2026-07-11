package component;

public class DataDigital {

    private int[][] dataRow;
    private int[][] dataCol;

    public int[][] getDataRow() {
        return dataRow;
    }

    public int[][] getDataCol() {
        return dataCol;
    }

    public void dataTable() {
        dataRow = new int[][]{{1,3},
                              {2},
                              {3,1},
                            {1}};
        dataCol = new int[][]{{3}, {2}, {1,1}, {1}, {1,2}};
    }
}
