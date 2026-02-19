package Loop;
class Pattern {
  public static void main(String[] args) {

    int rows = 5;
    int cols = 12;
    int mid = cols / 2;

    for (int r = 0; r < rows; r++) {
      for (int c = 1; c < cols; c++) {

        if (c >= mid - r && c <= mid + r) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }
}
