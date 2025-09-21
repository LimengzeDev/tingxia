package androidx.constraintlayout.core.motion.utils;

// $VF: synthetic class
public final class TypedValues$AttributesType$-CC {
   static {
      String var0 = TypedValues.AttributesType.NAME;
   }

   public static int getId(String var0) {
      byte var1;
      label112: {
         var0.hashCode();
         switch (var0.hashCode()) {
            case -1310311125:
               if (var0.equals("easing")) {
                  var1 = 0;
                  break label112;
               }
               break;
            case -1249320806:
               if (var0.equals("rotationX")) {
                  var1 = 1;
                  break label112;
               }
               break;
            case -1249320805:
               if (var0.equals("rotationY")) {
                  var1 = 2;
                  break label112;
               }
               break;
            case -1249320804:
               if (var0.equals("rotationZ")) {
                  var1 = 3;
                  break label112;
               }
               break;
            case -1225497657:
               if (var0.equals("translationX")) {
                  var1 = 4;
                  break label112;
               }
               break;
            case -1225497656:
               if (var0.equals("translationY")) {
                  var1 = 5;
                  break label112;
               }
               break;
            case -1225497655:
               if (var0.equals("translationZ")) {
                  var1 = 6;
                  break label112;
               }
               break;
            case -1001078227:
               if (var0.equals("progress")) {
                  var1 = 7;
                  break label112;
               }
               break;
            case -987906986:
               if (var0.equals("pivotX")) {
                  var1 = 8;
                  break label112;
               }
               break;
            case -987906985:
               if (var0.equals("pivotY")) {
                  var1 = 9;
                  break label112;
               }
               break;
            case -908189618:
               if (var0.equals("scaleX")) {
                  var1 = 10;
                  break label112;
               }
               break;
            case -908189617:
               if (var0.equals("scaleY")) {
                  var1 = 11;
                  break label112;
               }
               break;
            case -880905839:
               if (var0.equals("target")) {
                  var1 = 12;
                  break label112;
               }
               break;
            case -4379043:
               if (var0.equals("elevation")) {
                  var1 = 13;
                  break label112;
               }
               break;
            case 92909918:
               if (var0.equals("alpha")) {
                  var1 = 14;
                  break label112;
               }
               break;
            case 97692013:
               if (var0.equals("frame")) {
                  var1 = 15;
                  break label112;
               }
               break;
            case 579057826:
               if (var0.equals("curveFit")) {
                  var1 = 16;
                  break label112;
               }
               break;
            case 803192288:
               if (var0.equals("pathRotate")) {
                  var1 = 17;
                  break label112;
               }
               break;
            case 1167159411:
               if (var0.equals("pivotTarget")) {
                  var1 = 18;
                  break label112;
               }
               break;
            case 1941332754:
               if (var0.equals("visibility")) {
                  var1 = 19;
                  break label112;
               }
         }

         var1 = -1;
      }

      switch (var1) {
         case 0:
            return 317;
         case 1:
            return 308;
         case 2:
            return 309;
         case 3:
            return 310;
         case 4:
            return 304;
         case 5:
            return 305;
         case 6:
            return 306;
         case 7:
            return 315;
         case 8:
            return 313;
         case 9:
            return 314;
         case 10:
            return 311;
         case 11:
            return 312;
         case 12:
            return 101;
         case 13:
            return 307;
         case 14:
            return 303;
         case 15:
            return 100;
         case 16:
            return 301;
         case 17:
            return 316;
         case 18:
            return 318;
         case 19:
            return 302;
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
            case 301:
            case 302:
               break;
            case 303:
            case 304:
            case 305:
            case 306:
            case 307:
            case 308:
            case 309:
            case 310:
            case 311:
            case 312:
            case 313:
            case 314:
            case 315:
            case 316:
               return 4;
            case 317:
            case 318:
               return 8;
            default:
               return -1;
         }
      }
   }
}
