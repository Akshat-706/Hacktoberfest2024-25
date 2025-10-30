
public class SpiralMatrix {
   public SpiralMatrix() {
   }

   public static void printSpiral(int[][] var0) {
      int var1 = 0;
      int var2 = var0.length - 1;
      int var3 = 0;

      for(int var4 = var0[0].length - 1; var1 <= var2 && var3 <= var4; --var4) {
         int var5;
         for(var5 = var3; var5 <= var4; ++var5) {
            System.out.print(var0[var1][var5] + " ");
         }

         for(var5 = var1 + 1; var5 <= var2; ++var5) {
            System.out.print(var0[var5][var4] + " ");
         }

         for(var5 = var4 - 1; var5 >= var3; --var5) {
            System.out.print(var0[var2][var5] + " ");
         }

         for(var5 = var2 - 1; var5 >= var1 + 1; --var5) {
            System.out.print(var0[var5][var3] + " ");
         }

         ++var1;
         --var2;
         ++var3;
      }

      System.out.println();
   }

   public static void main(String[] var0) {
      int[][] var1 = new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
      printSpiral(var1);
   }
}
