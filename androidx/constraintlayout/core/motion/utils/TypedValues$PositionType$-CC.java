package androidx.constraintlayout.core.motion.utils;

// $VF: synthetic class
public final class TypedValues$PositionType$-CC {
   static {
      String var0 = TypedValues.PositionType.NAME;
   }

   public static int getId(String var0) {
      byte var1;
      label47: {
         var0.hashCode();
         switch (var0.hashCode()) {
            case -1812823328:
               if (var0.equals("transitionEasing")) {
                  var1 = 0;
                  break label47;
               }
               break;
            case -1127236479:
               if (var0.equals("percentWidth")) {
                  var1 = 1;
                  break label47;
               }
               break;
            case -1017587252:
               if (var0.equals("percentHeight")) {
                  var1 = 2;
                  break label47;
               }
               break;
            case -827014263:
               if (var0.equals("drawPath")) {
                  var1 = 3;
                  break label47;
               }
               break;
            case -200259324:
               if (var0.equals("sizePercent")) {
                  var1 = 4;
                  break label47;
               }
               break;
            case 428090547:
               if (var0.equals("percentX")) {
                  var1 = 5;
                  break label47;
               }
               break;
            case 428090548:
               if (var0.equals("percentY")) {
                  var1 = 6;
                  break label47;
               }
         }

         var1 = -1;
      }

      switch (var1) {
         case 0:
            return 501;
         case 1:
            return 503;
         case 2:
            return 504;
         case 3:
            return 502;
         case 4:
            return 505;
         case 5:
            return 506;
         case 6:
            return 507;
         default:
            return -1;
      }
   }

   public static int getType(int var0) {
      if (var0 == 100) {
         return 2;
      } else if (var0 == 101) {
         return 8;
      } else {
         switch (var0) {
            case 501:
            case 502:
               return 8;
            case 503:
            case 504:
            case 505:
            case 506:
            case 507:
               return 4;
            case 508:
               break;
            default:
               return -1;
         }
      }
   }
}
