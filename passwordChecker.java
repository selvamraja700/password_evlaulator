// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class passwordChecker {
   public passwordChecker() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter your password: ");
      String var2 = var1.nextLine();
      if (isStrong(var2)) {
         System.out.println("Your password is Strong");
      } else if (isModerate(var2)) {
         System.out.println("Your password is Moderate");
      } else {
         System.out.println("Your password is Weak");
      }

      var1.close();
   }

   public static boolean isStrong(String var0) {
      if (var0.length() < 8) {
         return false;
      } else {
         boolean var1 = false;
         boolean var2 = false;
         boolean var3 = false;
         char[] var4 = var0.toCharArray();
         int var5 = var4.length;

         for(int var6 = 0; var6 < var5; ++var6) {
            char var7 = var4[var6];
            if (Character.isLetter(var7)) {
               var1 = true;
            } else if (Character.isDigit(var7)) {
               var2 = true;
            } else {
               var3 = true;
            }
         }

         return var1 && var2 && var3;
      }
   }

   public static boolean isModerate(String var0) {
      if (var0.length() < 6) {
         return false;
      } else {
         boolean var1 = false;
         boolean var2 = false;
         char[] var3 = var0.toCharArray();
         int var4 = var3.length;

         for(int var5 = 0; var5 < var4; ++var5) {
            char var6 = var3[var5];
            if (Character.isLetter(var6)) {
               var1 = true;
            } else if (Character.isDigit(var6)) {
               var2 = true;
            }
         }

         return var1 && var2;
      }
   }
}
