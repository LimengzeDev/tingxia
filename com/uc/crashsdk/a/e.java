package com.uc.crashsdk.a;

public class e implements Runnable {
   static final boolean a = true;
   private final int b;
   private final Object[] c;

   public e(int var1) {
      this.b = var1;
      this.c = null;
   }

   public e(int var1, Object[] var2) {
      this.b = var1;
      this.c = var2;
   }

   public final boolean a() {
      int var1 = this.b;
      if (var1 != 451 && var1 != 452) {
         switch (var1) {
            case 351:
            case 352:
            case 353:
            case 354:
               return h.b(var1, this.c);
            default:
               switch (var1) {
                  case 751:
                  case 752:
                  case 753:
                  case 754:
                  case 755:
                  case 756:
                     return com.uc.crashsdk.f.a(var1, this.c);
                  default:
                     StringBuilder var2 = new StringBuilder("Unknown sync runnable: ");
                     var2.append(this.toString());
                     com.uc.crashsdk.a.a.d("crashsdk", var2.toString());
                     if (a) {
                        return false;
                     } else {
                        throw new AssertionError();
                     }
               }
         }
      } else {
         return com.uc.crashsdk.e.b(var1, this.c);
      }
   }

   @Override
   public void run() {
      int var1 = this.b;
      if (var1 != 10) {
         if (var1 != 500) {
            if (var1 != 700) {
               if (var1 != 800) {
                  if (var1 != 201 && var1 != 202) {
                     switch (var1) {
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                           com.uc.crashsdk.b.a(var1);
                           return;
                        default:
                           switch (var1) {
                              case 301:
                              case 302:
                              case 303:
                                 h.a(var1, this.c);
                                 return;
                              default:
                                 switch (var1) {
                                    default:
                                       switch (var1) {
                                          case 405:
                                          case 406:
                                          case 407:
                                          case 408:
                                          case 409:
                                          case 410:
                                          case 411:
                                          case 412:
                                          case 413:
                                          case 414:
                                          case 415:
                                          case 416:
                                             break;
                                          default:
                                             StringBuilder var2 = new StringBuilder("Unknown async runnable: ");
                                             var2.append(this.toString());
                                             com.uc.crashsdk.a.a.d("crashsdk", var2.toString());
                                             if (a) {
                                                return;
                                             }

                                             throw new AssertionError();
                                       }
                                    case 401:
                                    case 402:
                                    case 403:
                                       com.uc.crashsdk.e.a(var1, this.c);
                                 }
                           }
                     }
                  } else {
                     com.uc.crashsdk.a.a(var1);
                  }
               } else {
                  g.a(var1);
               }
            } else {
               com.uc.crashsdk.f.b(var1);
            }
         } else {
            d.a(var1);
         }
      } else {
         f.a(var1, this.c);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(super.toString());
      var1.append("@action_");
      var1.append(this.b);
      return var1.toString();
   }
}
