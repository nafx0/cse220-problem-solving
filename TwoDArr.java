public class TwoDArr {

    public static boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int[][] sumMatrices(int[][] matrix1, int[][] matrix2) {
        // TODO: Implement logic to add two matrices of the same shape
        int[][] sumMatrix = new int[matrix1.length][matrix1[0].length];
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[0].length; j++) {
                sumMatrix[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return sumMatrix; // temporary return
    }

    // Question 3
    public static int sumMainDiagonal(int[][] matrix) {
        // TODO: Calculate sum of main diagonal elements
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
        }
        return sum;
    }

    // Question 4
    public static int[][] multiplyMatrices(int[][] matrix1, int[][] matrix2) {
        // TODO: Implement matrix multiplication logic
        int[][] prodMat = new int[matrix1.length][matrix2[0].length];
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix2[0].length; j++) {
                for (int k = 0; k < matrix2.length; k++) {
                    prodMat[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        return prodMat;
    }

    // Question 5
    public static void setZeroes(int[][] matrix) {
        // TODO: Modify matrix in-place so rows and columns become zero if element is
        int zR = -1;
        int zC = -1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == 0) {
                    zR = i;
                    zC = j;
                }
            }
        }

        if (zR > -1) {
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[0].length; j++) {
                    matrix[zR][j] = 0;
                    matrix[i][zC] = 0;
                }
            }
        }
        // zero
    }

    // Question 6
    public static int[] boundaryTraversal(int[][] matrix) {
        // TODO: Return boundary elements in clockwise order

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] result = new int[2 * (rows + cols) - 4];
        int sR = 0, sC = 0, eR = matrix.length - 1, eC = matrix[0].length - 1;
        int index = 0;

        // top boundary
        for (int c = sC; c <= eC; c++) {
            result[index++] = matrix[sR][c];
        }
        sR++;

        // right boundary
        if (eR != sR) {
            for (int r = sR; r <= eR; r++) {
                result[index++] = matrix[r][eC];
            }
            eC--;
        }

        // bottom boundary
        if (eC != sC) {
            for (int c = eC; c >= sC; c--) {
                result[index++] = matrix[eR][c];
            }
            eR--;
        }

        // left boundary
        for (int r = eR; r >= sR; r--) {
            result[index++] = matrix[r][sC];
        }
        sC++;

        return result;
    }

    // Question 7
    public static void transposeInPlace(int[][] matrix) {
        // TODO: Transpose square matrix in-place
        int rows = matrix.length;
        int cols = matrix[0].length;
        for (int i = 0; i < rows; i++) {
            for (int j = i + 1; j < cols; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    // Question 8
    public static void rotate90Clockwise(int[][] matrix) {
        // TODO: Rotate square matrix 90 degrees clockwise in-place
        int n = matrix.length;
        transposeInPlace(matrix);
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }
    }

    // Question 9
    public static int[] spiralTraversal(int[][] matrix) {
        // TODO: Return boundary elements in clockwise order
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] result = new int[rows * cols];
        int sR = 0, sC = 0, eR = matrix.length - 1, eC = matrix[0].length - 1;
        int index = 0;
        while (sR <= eR && sC <= eC) {

            // top boundary
            for (int c = sC; c <= eC; c++) {
                result[index++] = matrix[sR][c];
            }
            sR++;

            // right boundary
            if (eR != sR) {
                for (int r = sR; r <= eR; r++) {
                    result[index++] = matrix[r][eC];
                }
                eC--;
            }

            // bottom boundary
            if (eC != sC) {
                for (int c = eC; c >= sC; c--) {
                    result[index++] = matrix[eR][c];
                }
                eR--;
            }

            // left boundary
            for (int r = eR; r >= sR; r--) {
                result[index++] = matrix[r][sC];
            }
            sC++;
        }
        return result;
    }

    // Utility method
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    public static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static boolean areMatricesEqual(int[][] a, int[][] b) {
        if (a.length != b.length || a[0].length != b[0].length)
            return false;

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] != b[i][j])
                    return false;
            }
        }
        return true;
    }

    public static boolean areArraysEqual(int[] a, int[] b) {
        if (a.length != b.length)
            return false;

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i])
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        // =========================
        // Q1: Matrix Search Test
        // =========================
        int[][] searchMatrixInput = {
                { 1, 4, 7, 11, 15 },
                { 2, 5, 8, 12, 19 },
                { 3, 6, 9, 16, 22 },
                { 10, 13, 14, 17, 24 },
                { 18, 21, 23, 26, 30 }
        };

        int searchTarget = 5;
        boolean searchExpected = true;
        boolean searchActual = searchMatrix(searchMatrixInput, searchTarget);

        System.out.println("Q1 Expected: " + searchExpected);
        System.out.println("Q1 Actual: " + searchActual);
        System.out.println(searchExpected == searchActual ? "Q1 TEST PASSED\n" : "Q1 TEST FAILED\n");

        // =========================
        // Q2: Matrix Sum Test
        // =========================
        int[][] sumMatrix1 = {
                { 2, 2, 1 },
                { 1, 5, 0 },
                { 0, 0, 1 }
        };

        int[][] sumMatrix2 = {
                { 5, 7, 1 },
                { 0, 3, 0 },
                { 1, 0, 8 }
        };

        int[][] sumExpected = {
                { 7, 9, 2 },
                { 1, 8, 0 },
                { 1, 0, 9 }
        };

        int[][] sumActual = sumMatrices(sumMatrix1, sumMatrix2);

        System.out.println("Q2 Expected:");
        printMatrix(sumExpected);

        System.out.println("Q2 Actual:");
        printMatrix(sumActual);

        System.out.println(areMatricesEqual(sumExpected, sumActual) ? "Q2 TEST PASSED\n" : "Q2 TEST FAILED\n");

        // =========================
        // Q3: Main Diagonal Sum
        // =========================
        int[][] diagonalMatrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int diagonalExpected = 15;
        int diagonalActual = sumMainDiagonal(diagonalMatrix);

        System.out.println("Q3 Expected: " + diagonalExpected);
        System.out.println("Q3 Actual: " + diagonalActual);
        System.out.println(diagonalExpected == diagonalActual ? "Q3 TEST PASSED\n" : "Q3 TEST FAILED\n");

        // =========================
        // Q4: Matrix Multiplication
        // =========================
        int[][] multiplyMatrix1 = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };

        int[][] multiplyMatrix2 = {
                { 10, 11 },
                { 20, 21 },
                { 30, 31 }
        };

        int[][] multiplyExpected = {
                { 140, 146 },
                { 320, 335 }
        };

        int[][] multiplyActual = multiplyMatrices(multiplyMatrix1, multiplyMatrix2);

        System.out.println("Q4 Expected:");
        printMatrix(multiplyExpected);

        System.out.println("Q4 Actual:");
        printMatrix(multiplyActual);

        System.out
                .println(areMatricesEqual(multiplyExpected, multiplyActual) ? "Q4 TEST PASSED\n" : "Q4 TEST FAILED\n");

        // =========================
        // Q5: Set Zeroes
        // =========================
        int[][] zeroMatrix = {
                { 1, 1, 1 },
                { 1, 0, 1 },
                { 1, 1, 1 }
        };

        int[][] zeroExpected = {
                { 1, 0, 1 },
                { 0, 0, 0 },
                { 1, 0, 1 }
        };

        setZeroes(zeroMatrix);

        System.out.println("Q5 Expected:");
        printMatrix(zeroExpected);

        System.out.println("Q5 Actual:");
        printMatrix(zeroMatrix);

        System.out.println(areMatricesEqual(zeroExpected, zeroMatrix) ? "Q5 TEST PASSED\n" : "Q5 TEST FAILED\n");

        // =========================
        // Q6: Boundary Traversal
        // =========================
        int[][] boundaryMatrix = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        int[] boundaryExpected = { 1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5 };
        int[] boundaryActual = boundaryTraversal(boundaryMatrix);

        System.out.println("Q6 Expected:");
        printArray(boundaryExpected);

        System.out.println("Q6 Actual:");
        printArray(boundaryActual);

        System.out.println(areArraysEqual(boundaryExpected, boundaryActual) ? "Q6 TEST PASSED\n" : "Q6 TEST FAILED\n");

        // =========================
        // Q7: Transpose In-Place
        // =========================
        int[][] transposeMatrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int[][] transposeExpected = {
                { 1, 4, 7 },
                { 2, 5, 8 },
                { 3, 6, 9 }
        };

        transposeInPlace(transposeMatrix);

        System.out.println("Q7 Expected:");
        printMatrix(transposeExpected);

        System.out.println("Q7 Actual:");
        printMatrix(transposeMatrix);

        System.out.println(
                areMatricesEqual(transposeExpected, transposeMatrix) ? "Q7 TEST PASSED\n" : "Q7 TEST FAILED\n");

        // =========================
        // Q8: Rotate 90 Clockwise
        // =========================
        int[][] rotateMatrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int[][] rotateExpected = {
                { 7, 4, 1 },
                { 8, 5, 2 },
                { 9, 6, 3 }
        };

        rotate90Clockwise(rotateMatrix);

        System.out.println("Q8 Expected:");
        printMatrix(rotateExpected);

        System.out.println("Q8 Actual:");
        printMatrix(rotateMatrix);

        System.out.println(areMatricesEqual(rotateExpected, rotateMatrix) ? "Q8 TEST PASSED\n" : "Q8 TEST FAILED\n");

        // =========================
        // Q9: Spiral Traversal
        // =========================
        int[][] spiralMatrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int[] spiralExpected = { 1, 2, 3, 6, 9, 8, 7, 4, 5 };
        int[] spiralActual = spiralTraversal(spiralMatrix);

        System.out.println("Q9 Expected:");
        printArray(spiralExpected);

        System.out.println("Q9 Actual:");
        printArray(spiralActual);

        System.out.println(areArraysEqual(spiralExpected, spiralActual) ? "Q9 TEST PASSED\n" : "Q9 TEST FAILED\n");
    }
}