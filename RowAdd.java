class RowAdd {
    public static void main(String[] args) {
        int a[][] = {
                {1, 2, 3},
                {2, 3, 4},
                {1, 3, 4}
        };
        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            for (int j = 0; j < a[i].length; j++) {
                sum = sum + a[i][j];
            }
            System.out.println("Row " +(i+1) +" sum = " +sum);
        }
    }
}
