package androidx.constraintlayout.core.motion.utils;

// $VF: synthetic class
public final class TypedValues$TransitionType$-CC {
   static {
      String var0 = TypedValues.TransitionType.NAME;
   }

   public static int getId(String var0) {
      byte var1;
      label52: {
         var0.hashCode();
         switch (var0.hashCode()) {
            case -1996906958:
               if (var0.equals("transitionFlags")) {
                  var1 = 0;
                  break label52;
               }
               break;
            case -1992012396:
               if (var0.equals("duration")) {
                  var1 = 1;
                  break label52;
               }
               break;
            case -1357874275:
               if (var0.equals("motionInterpolator")) {
                  var1 = 2;
                  break label52;
               }
               break;
            case -1298065308:
               if (var0.equals("autoTransition")) {
                  var1 = 3;
                  break label52;
               }
               break;
            case 3707:
               if (var0.equals("to")) {
                  var1 = 4;
                  break label52;
               }
               break;
            case 3151786:
               if (var0.equals("from")) {
                  var1 = 5;
                  break label52;
               }
               break;
            case 1310733335:
               if (var0.equals("pathMotionArc")) {
                  var1 = 6;
                  break label52;
               }
               break;
            case 1839260940:
               if (var0.equals("staggered")) {
                  var1 = 7;
                  break label52;
               }
         }

         var1 = -1;
      }

      switch (var1) {
         case 0:
            return 707;
         case 1:
            return 700;
         case 2:
            return 705;
         case 3:
            return 704;
         case 4:
            return 702;
         case 5:
            return 701;
         case 6:
            return 509;
         case 7:
            return 706;
         default:
            return -1;
      }
   }

   public static int getType(int var0) {
      if (var0 != 509) {
         switch (var0) {
            case 700:
               break;
            default:
               switch (var0) {
                  case 705:
                  case 707:
                     break;
                  case 706:
                     return 4;
                  default:
                     return -1;
               }
            case 701:
            case 702:
               return 8;
         }
      }

      return 2;
   }
}
