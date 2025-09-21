package androidx.constraintlayout.core.motion.utils;

// $VF: synthetic class
public final class TypedValues$Custom$-CC {
   static {
      String var0 = TypedValues.Custom.NAME;
   }

   public static int getId(String var0) {
      byte var1;
      label47: {
         var0.hashCode();
         switch (var0.hashCode()) {
            case -1095013018:
               if (var0.equals("dimension")) {
                  var1 = 0;
                  break label47;
               }
               break;
            case -891985903:
               if (var0.equals("string")) {
                  var1 = 1;
                  break label47;
               }
               break;
            case -710953590:
               if (var0.equals("refrence")) {
                  var1 = 2;
                  break label47;
               }
               break;
            case 64711720:
               if (var0.equals("boolean")) {
                  var1 = 3;
                  break label47;
               }
               break;
            case 94842723:
               if (var0.equals("color")) {
                  var1 = 4;
                  break label47;
               }
               break;
            case 97526364:
               if (var0.equals("float")) {
                  var1 = 5;
                  break label47;
               }
               break;
            case 1958052158:
               if (var0.equals("integer")) {
                  var1 = 6;
                  break label47;
               }
         }

         var1 = -1;
      }

      switch (var1) {
         case 0:
            return 905;
         case 1:
            return 903;
         case 2:
            return 906;
         case 3:
            return 904;
         case 4:
            return 902;
         case 5:
            return 901;
         case 6:
            return 900;
         default:
            return -1;
      }
   }
}
