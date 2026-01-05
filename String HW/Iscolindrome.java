class Iscolindrome {
   Iscolindrome() {
   }

   public static void main(String[] var0) {
      String var1 = "abcdcba";
      boolean var2 = Iscolindrome(var1);
      System.out.println(var2);
   }

   public static boolean Iscolindrome(String var0) {
      for(int var1 = 0; var1 < var0.length() - 3; ++var1) {
         if (var0.charAt(var1) == var0.charAt(var1 + 2)) {
            return true;
         }
      }

      return false;
   }
}
