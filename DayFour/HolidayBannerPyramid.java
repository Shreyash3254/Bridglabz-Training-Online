public class HolidayBannerPyramid {
    public static void main(String[] args) {
        int rows = 4;

        for (int r = 1; r <= rows; r++) {
            // 1. Print (4 - r) leading spaces
            for (int s = 1; s <= rows - r; s++) {
                System.out.print(" ");
            }

            // 2. Print (2 * r - 1) consecutive stars
            for (int star = 1; star <= 2 * r - 1; star++) {
                System.out.print("*");
            }

            // Move to the next row
            System.out.println();
        }
    }
}
