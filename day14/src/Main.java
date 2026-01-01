void main() {

    int[][] array = {
            {23, 45, 78, 12},
            {56, 90, 34, 67},
            {89, 21, 43, 76}
    };
    int[] rowMax = maxOfEachRow(array);
    IO.println("Max of each row: " + Arrays.toString(rowMax));

    int[] colMax = maxOfEachColumn(array);
    IO.println("Max of each column: " + Arrays.toString(colMax));


    int[][] transposed = transpose(array);
    IO.println("Transposed array:");
    print2DArray(transposed);
}


public static int[] maxOfEachRow(int[][] arr) {
    int[] result = new int[arr.length];

    for (int i = 0; i < arr.length; i++) {
        int max = arr[i][0];
        for (int j = 1; j < arr[i].length; j++) {
            if (arr[i][j] > max) {
                max = arr[i][j];
            }
        }
        result[i] = max;
    }
    return result;
}

public static int[] maxOfEachColumn(int[][] arr) {
    int rows = arr.length;
    int cols = arr[0].length;
    int[] result = new int[cols];

    for (int j = 0; j < cols; j++) {
        int max = arr[0][j];
        for (int i = 1; i < rows; i++) {
            if (arr[i][j] > max) {
                max = arr[i][j];
            }
        }
        result[j] = max;
    }
    return result;
}

public static int[][] transpose(int[][] arr) {
    int rows = arr.length;
    int cols = arr[0].length;

    int[][] transposed = new int[cols][rows];

    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            transposed[j][i] = arr[i][j];
        }
    }
    return transposed;
}


public static void print2DArray(int[][] arr) {
    for (int[] row : arr) {
        IO.println(Arrays.toString(row));
    }
}
