package Loops;

class Pattern{
    public static void main(String[] args) {

        int rows = 3;
        int cols = 14;

        for (int r = 0; r < rows; r++) {
            for (int c = 1; c < cols; c++) {

                if ((r == 0 && c % 4 == 3) ||
                        (r == 1 && c % 2 == 0) ||
                        (r == 2 && c % 4 == 1)) {

                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}
