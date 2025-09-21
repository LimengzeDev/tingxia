package androidx.constraintlayout.core.motion.utils;

// $VF: synthetic class
public final class TypedValues$TriggerType$-CC {
   static {
      String var0 = TypedValues.TriggerType.NAME;
   }

   public static int getId(String var0) {
      byte var1;
      label72: {
         var0.hashCode();
         switch (var0.hashCode()) {
            case -1594793529:
               if (var0.equals("positiveCross")) {
                  var1 = 0;
                  break label72;
               }
               break;
            case -966421266:
               if (var0.equals("viewTransitionOnPositiveCross")) {
                  var1 = 1;
                  break label72;
               }
               break;
            case -786670827:
               if (var0.equals("triggerCollisionId")) {
                  var1 = 2;
                  break label72;
               }
               break;
            case -648752941:
               if (var0.equals("triggerID")) {
                  var1 = 3;
                  break label72;
               }
               break;
            case -638126837:
               if (var0.equals("negativeCross")) {
                  var1 = 4;
                  break label72;
               }
               break;
            case -76025313:
               if (var0.equals("triggerCollisionView")) {
                  var1 = 5;
                  break label72;
               }
               break;
            case -9754574:
               if (var0.equals("viewTransitionOnNegativeCross")) {
                  var1 = 6;
                  break label72;
               }
               break;
            case 64397344:
               if (var0.equals("CROSS")) {
                  var1 = 7;
                  break label72;
               }
               break;
            case 364489912:
               if (var0.equals("triggerSlack")) {
                  var1 = 8;
                  break label72;
               }
               break;
            case 1301930599:
               if (var0.equals("viewTransitionOnCross")) {
                  var1 = 9;
                  break label72;
               }
               break;
            case 1401391082:
               if (var0.equals("postLayout")) {
                  var1 = 10;
                  break label72;
               }
               break;
            case 1535404999:
               if (var0.equals("triggerReceiver")) {
                  var1 = 11;
                  break label72;
               }
         }

         var1 = -1;
      }

      switch (var1) {
         case 0:
            return 309;
         case 1:
            return 302;
         case 2:
            return 307;
         case 3:
            return 308;
         case 4:
            return 310;
         case 5:
            return 306;
         case 6:
            return 303;
         case 7:
            return 312;
         case 8:
            return 305;
         case 9:
            return 301;
         case 10:
            return 304;
         case 11:
            return 311;
         default:
            return -1;
      }
   }
}
