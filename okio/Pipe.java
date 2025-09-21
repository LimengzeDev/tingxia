package okio

import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.InlineMarker

class Pipe(maxBufferSize: Long) {
   internal final val buffer: Buffer
   internal final var canceled: Boolean
   internal final var foldedSink: Sink?
   internal final val maxBufferSize: Long
   public final val sink: Sink
      public final get() {
         return this.sink;
      }

   internal final var sinkClosed: Boolean
   public final val source: Source
      public final get() {
         return this.source;
      }

   internal final var sourceClosed: Boolean

   init {
      this.maxBufferSize = var1;
      this.buffer = new Buffer();
      var var3: Boolean;
      if (var1 >= 1L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         this.sink = new Sink(this) {
            final Pipe this$0;
            private final Timeout timeout;

            {
               this.this$0 = var1;
               this.timeout = new Timeout();
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void close() {
               label118: {
                  var var6: Sink = null as Sink;
                  var var8: Buffer = this.this$0.getBuffer$okio();
                  synchronized (var8){} // $VF: monitorenter 

                  var var10000: java.lang.Throwable;
                  label119: {
                     var var5: Boolean;
                     try {
                        var5 = this.this$0.getSinkClosed$okio();
                     } catch (java.lang.Throwable var18) {
                        var10000 = var18;
                        break label119;
                     }

                     if (var5) {
                        // $VF: monitorexit
                        return;
                     }

                     var var7: Sink;
                     try {
                        var7 = this.this$0.getFoldedSink$okio();
                     } catch (java.lang.Throwable var17) {
                        var10000 = var17;
                        break label119;
                     }

                     label746: {
                        if (var7 != null) {
                           var6 = var7;
                        } else {
                           try {
                              if (this.this$0.getSourceClosed$okio() && this.this$0.getBuffer$okio().size() > 0L) {
                                 break label746;
                              }
                           } catch (java.lang.Throwable var16) {
                              var10000 = var16;
                              break label119;
                           }

                           try {
                              this.this$0.setSinkClosed$okio(true);
                              var7 = this.this$0.getBuffer$okio();
                           } catch (java.lang.Throwable var15) {
                              var10000 = var15;
                              break label119;
                           }

                           if (var7 == null) {
                              try {
                                 throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                              } catch (java.lang.Throwable var13) {
                                 var10000 = var13;
                                 break label119;
                              }
                           }

                           try {
                              var7.notifyAll();
                           } catch (java.lang.Throwable var14) {
                              var10000 = var14;
                              break label119;
                           }
                        }

                        try {
                           ;
                        } catch (java.lang.Throwable var12) {
                           var10000 = var12;
                           break label119;
                        }

                        // $VF: monitorexit
                        if (var6 != null) {
                           var var125: Pipe = this.this$0;
                           var var124: Timeout = var6.timeout();
                           var var126: Timeout = var125.sink().timeout();
                           var var1: Long = var124.timeoutNanos();
                           var124.timeout(Timeout.Companion.minTimeout(var126.timeoutNanos(), var124.timeoutNanos()), TimeUnit.NANOSECONDS);
                           if (var124.hasDeadline()) {
                              var var3: Long = var124.deadlineNanoTime();
                              if (var126.hasDeadline()) {
                                 var124.deadlineNanoTime(Math.min(var124.deadlineNanoTime(), var126.deadlineNanoTime()));
                              }

                              try {
                                 var6.close();
                              } catch (java.lang.Throwable var10) {
                                 var124.timeout(var1, TimeUnit.NANOSECONDS);
                                 if (var126.hasDeadline()) {
                                    var124.deadlineNanoTime(var3);
                                 }
                              }

                              var124.timeout(var1, TimeUnit.NANOSECONDS);
                              if (var126.hasDeadline()) {
                                 var124.deadlineNanoTime(var3);
                              }
                           } else {
                              if (var126.hasDeadline()) {
                                 var124.deadlineNanoTime(var126.deadlineNanoTime());
                              }

                              try {
                                 var6.close();
                              } catch (java.lang.Throwable var9) {
                                 var124.timeout(var1, TimeUnit.NANOSECONDS);
                                 if (var126.hasDeadline()) {
                                    var124.clearDeadline();
                                 }
                              }

                              var124.timeout(var1, TimeUnit.NANOSECONDS);
                              if (var126.hasDeadline()) {
                                 var124.clearDeadline();
                              }
                           }
                        }
                     }

                     label82:
                     try {
                        throw (new IOException("source is closed")) as java.lang.Throwable;
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label82;
                     }
                  }

                  // $VF: monitorexit
                  throw var10000;
               }
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void flush() {
               label112: {
                  var var6: Sink = null as Sink;
                  var var7: Buffer = this.this$0.getBuffer$okio();
                  synchronized (var7){} // $VF: monitorenter 

                  var var10000: java.lang.Throwable;
                  label113: {
                     var var80: Sink;
                     label108: {
                        label107: {
                           try {
                              if (this.this$0.getSinkClosed$okio() xor true) {
                                 if (this.this$0.getCanceled$okio()) {
                                    break label107;
                                 }

                                 var80 = this.this$0.getFoldedSink$okio();
                                 break label108;
                              }
                           } catch (java.lang.Throwable var15) {
                              var10000 = var15;
                              break label113;
                           }

                           try {
                              throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
                           } catch (java.lang.Throwable var14) {
                              var10000 = var14;
                              break label113;
                           }
                        }

                        try {
                           throw (new IOException("canceled")) as java.lang.Throwable;
                        } catch (java.lang.Throwable var13) {
                           var10000 = var13;
                           break label113;
                        }
                     }

                     label634: {
                        label89:
                        if (var80 == null) {
                           var80 = var6;

                           try {
                              if (!this.this$0.getSourceClosed$okio()) {
                                 break label89;
                              }

                              if (this.this$0.getBuffer$okio().size() > 0L) {
                                 break label634;
                              }
                           } catch (java.lang.Throwable var12) {
                              var10000 = var12;
                              break label113;
                           }

                           var80 = var6;
                        }

                        try {
                           ;
                        } catch (java.lang.Throwable var11) {
                           var10000 = var11;
                           break label113;
                        }

                        // $VF: monitorexit
                        if (var80 != null) {
                           var var86: Pipe = this.this$0;
                           var var85: Timeout = var80.timeout();
                           var var87: Timeout = var86.sink().timeout();
                           var var3: Long = var85.timeoutNanos();
                           var85.timeout(Timeout.Companion.minTimeout(var87.timeoutNanos(), var85.timeoutNanos()), TimeUnit.NANOSECONDS);
                           if (var85.hasDeadline()) {
                              var var1: Long = var85.deadlineNanoTime();
                              if (var87.hasDeadline()) {
                                 var85.deadlineNanoTime(Math.min(var85.deadlineNanoTime(), var87.deadlineNanoTime()));
                              }

                              try {
                                 var80.flush();
                              } catch (java.lang.Throwable var9) {
                                 var85.timeout(var3, TimeUnit.NANOSECONDS);
                                 if (var87.hasDeadline()) {
                                    var85.deadlineNanoTime(var1);
                                 }
                              }

                              var85.timeout(var3, TimeUnit.NANOSECONDS);
                              if (var87.hasDeadline()) {
                                 var85.deadlineNanoTime(var1);
                              }
                           } else {
                              if (var87.hasDeadline()) {
                                 var85.deadlineNanoTime(var87.deadlineNanoTime());
                              }

                              try {
                                 var80.flush();
                              } catch (java.lang.Throwable var8) {
                                 var85.timeout(var3, TimeUnit.NANOSECONDS);
                                 if (var87.hasDeadline()) {
                                    var85.clearDeadline();
                                 }
                              }

                              var85.timeout(var3, TimeUnit.NANOSECONDS);
                              if (var87.hasDeadline()) {
                                 var85.clearDeadline();
                              }
                           }
                        }
                     }

                     label76:
                     try {
                        throw (new IOException("source is closed")) as java.lang.Throwable;
                     } catch (java.lang.Throwable var10) {
                        var10000 = var10;
                        break label76;
                     }
                  }

                  // $VF: monitorexit
                  throw var10000;
               }
            }

            @Override
            public Timeout timeout() {
               return this.timeout;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void write(Buffer var1, long var2) {
               label151: {
                  var var9: Sink = null as Sink;
                  var var10: Buffer = this.this$0.getBuffer$okio();
                  synchronized (var10){} // $VF: monitorenter 

                  var var10000: java.lang.Throwable;
                  label148: {
                     label147: {
                        label146: {
                           try {
                              if (!(this.this$0.getSinkClosed$okio() xor true)) {
                                 break label146;
                              }

                              if (this.this$0.getCanceled$okio()) {
                                 break label147;
                              }
                           } catch (java.lang.Throwable var25) {
                              var10000 = var25;
                              break label148;
                           }

                           while (true) {
                              var var8: Buffer = var9;
                              if (var2 > 0L) {
                                 try {
                                    var8 = this.this$0.getFoldedSink$okio();
                                 } catch (java.lang.Throwable var22) {
                                    var10000 = var22;
                                    break label148;
                                 }

                                 if (var8 == null) {
                                    label153: {
                                       var var257: Long;
                                       try {
                                          if (this.this$0.getSourceClosed$okio()) {
                                             break label153;
                                          }

                                          var257 = this.this$0.getMaxBufferSize$okio() - this.this$0.getBuffer$okio().size();
                                       } catch (java.lang.Throwable var24) {
                                          var10000 = var24;
                                          break label148;
                                       }

                                       if (var257 == 0L) {
                                          try {
                                             this.timeout.waitUntilNotified(this.this$0.getBuffer$okio());
                                             if (!this.this$0.getCanceled$okio()) {
                                                continue;
                                             }
                                          } catch (java.lang.Throwable var23) {
                                             var10000 = var23;
                                             break label148;
                                          }

                                          try {
                                             throw (new IOException("canceled")) as java.lang.Throwable;
                                          } catch (java.lang.Throwable var13) {
                                             var10000 = var13;
                                             break label148;
                                          }
                                       }

                                       try {
                                          var257 = Math.min(var257, var2);
                                          this.this$0.getBuffer$okio().write(var1, var257);
                                       } catch (java.lang.Throwable var21) {
                                          var10000 = var21;
                                          break label148;
                                       }

                                       var2 -= var257;

                                       try {
                                          var8 = this.this$0.getBuffer$okio();
                                       } catch (java.lang.Throwable var20) {
                                          var10000 = var20;
                                          break label148;
                                       }

                                       if (var8 == null) {
                                          try {
                                             throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                          } catch (java.lang.Throwable var14) {
                                             var10000 = var14;
                                             break label148;
                                          }
                                       }

                                       try {
                                          var8.notifyAll();
                                          continue;
                                       } catch (java.lang.Throwable var19) {
                                          var10000 = var19;
                                          break label148;
                                       }
                                    }

                                    try {
                                       throw (new IOException("source is closed")) as java.lang.Throwable;
                                    } catch (java.lang.Throwable var15) {
                                       var10000 = var15;
                                       break label148;
                                    }
                                 }
                              }

                              try {
                                 ;
                              } catch (java.lang.Throwable var16) {
                                 var10000 = var16;
                                 break label148;
                              }

                              // $VF: monitorexit
                              if (var8 != null) {
                                 var var262: Pipe = this.this$0;
                                 var var261: Timeout = var8.timeout();
                                 var var263: Timeout = var262.sink().timeout();
                                 var var6: Long = var261.timeoutNanos();
                                 var261.timeout(Timeout.Companion.minTimeout(var263.timeoutNanos(), var261.timeoutNanos()), TimeUnit.NANOSECONDS);
                                 if (var261.hasDeadline()) {
                                    var var4: Long = var261.deadlineNanoTime();
                                    if (var263.hasDeadline()) {
                                       var261.deadlineNanoTime(Math.min(var261.deadlineNanoTime(), var263.deadlineNanoTime()));
                                    }

                                    try {
                                       var8.write(var1, var2);
                                    } catch (java.lang.Throwable var12) {
                                       var261.timeout(var6, TimeUnit.NANOSECONDS);
                                       if (var263.hasDeadline()) {
                                          var261.deadlineNanoTime(var4);
                                       }
                                    }

                                    var261.timeout(var6, TimeUnit.NANOSECONDS);
                                    if (var263.hasDeadline()) {
                                       var261.deadlineNanoTime(var4);
                                    }
                                 } else {
                                    if (var263.hasDeadline()) {
                                       var261.deadlineNanoTime(var263.deadlineNanoTime());
                                    }

                                    try {
                                       var8.write(var1, var2);
                                    } catch (java.lang.Throwable var11) {
                                       var261.timeout(var6, TimeUnit.NANOSECONDS);
                                       if (var263.hasDeadline()) {
                                          var261.clearDeadline();
                                       }
                                    }

                                    var261.timeout(var6, TimeUnit.NANOSECONDS);
                                    if (var263.hasDeadline()) {
                                       var261.clearDeadline();
                                    }
                                 }
                              }
                           }
                        }

                        try {
                           throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
                        } catch (java.lang.Throwable var18) {
                           var10000 = var18;
                           break label148;
                        }
                     }

                     label109:
                     try {
                        throw (new IOException("canceled")) as java.lang.Throwable;
                     } catch (java.lang.Throwable var17) {
                        var10000 = var17;
                        break label109;
                     }
                  }

                  // $VF: monitorexit
                  throw var10000;
               }
            }
         };
         this.source = new Source(this) {
            final Pipe this$0;
            private final Timeout timeout;

            {
               this.this$0 = var1;
               this.timeout = new Timeout();
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void close() {
               var var1: Buffer = this.this$0.getBuffer$okio();
               synchronized (var1){} // $VF: monitorenter 

               var var10000: java.lang.Throwable;
               label27: {
                  var var2: Buffer;
                  try {
                     this.this$0.setSourceClosed$okio(true);
                     var2 = this.this$0.getBuffer$okio();
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label27;
                  }

                  label24:
                  if (var2 != null) {
                     try {
                        var2.notifyAll();
                     } catch (java.lang.Throwable var3) {
                        var10000 = var3;
                        break label24;
                     }

                     // $VF: monitorexit
                     return;
                  } else {
                     label23:
                     try {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                     } catch (java.lang.Throwable var4) {
                        var10000 = var4;
                        break label23;
                     }
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public long read(Buffer var1, long var2) {
               var var5: Buffer = this.this$0.getBuffer$okio();
               synchronized (var5){} // $VF: monitorenter 

               var var10000: java.lang.Throwable;
               label82: {
                  label81: {
                     label86: {
                        try {
                           if (!(this.this$0.getSourceClosed$okio() xor true)) {
                              break label86;
                           }

                           if (this.this$0.getCanceled$okio()) {
                              break label81;
                           }
                        } catch (java.lang.Throwable var14) {
                           var10000 = var14;
                           break label82;
                        }

                        while (true) {
                           var var4: Boolean;
                           try {
                              if (this.this$0.getBuffer$okio().size() != 0L) {
                                 break;
                              }

                              var4 = this.this$0.getSinkClosed$okio();
                           } catch (java.lang.Throwable var13) {
                              var10000 = var13;
                              break label82;
                           }

                           if (var4) {
                              // $VF: monitorexit
                              return -1L;
                           }

                           try {
                              this.timeout.waitUntilNotified(this.this$0.getBuffer$okio());
                              if (!this.this$0.getCanceled$okio()) {
                                 continue;
                              }
                           } catch (java.lang.Throwable var12) {
                              var10000 = var12;
                              break label82;
                           }

                           try {
                              throw (new IOException("canceled")) as java.lang.Throwable;
                           } catch (java.lang.Throwable var6) {
                              var10000 = var6;
                              break label82;
                           }
                        }

                        try {
                           var2 = this.this$0.getBuffer$okio().read(var1, var2);
                           var1 = this.this$0.getBuffer$okio();
                        } catch (java.lang.Throwable var9) {
                           var10000 = var9;
                           break label82;
                        }

                        if (var1 != null) {
                           try {
                              var1.notifyAll();
                           } catch (java.lang.Throwable var7) {
                              var10000 = var7;
                              break label82;
                           }

                           // $VF: monitorexit
                           return var2;
                        } else {
                           try {
                              throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                           } catch (java.lang.Throwable var8) {
                              var10000 = var8;
                              break label82;
                           }
                        }
                     }

                     try {
                        throw (new IllegalStateException("closed".toString())) as java.lang.Throwable;
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label82;
                     }
                  }

                  label55:
                  try {
                     throw (new IOException("canceled")) as java.lang.Throwable;
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label55;
                  }
               }

               // $VF: monitorexit
               throw var10000;
            }

            @Override
            public Timeout timeout() {
               return this.timeout;
            }
         };
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("maxBufferSize < 1: ");
         var4.append(var1);
         throw (new IllegalArgumentException(var4.toString().toString())) as java.lang.Throwable;
      }
   }

   private inline fun Sink.forward(block: (Sink) -> Unit) {
      label48: {
         var var7: Timeout = var1.timeout();
         var var8: Timeout = this.sink().timeout();
         var var3: Long = var7.timeoutNanos();
         var7.timeout(Timeout.Companion.minTimeout(var8.timeoutNanos(), var7.timeoutNanos()), TimeUnit.NANOSECONDS);
         if (var7.hasDeadline()) {
            var var5: Long = var7.deadlineNanoTime();
            if (var8.hasDeadline()) {
               var7.deadlineNanoTime(Math.min(var7.deadlineNanoTime(), var8.deadlineNanoTime()));
            }

            try {
               var2.invoke(var1);
            } catch (java.lang.Throwable var10) {
               InlineMarker.finallyStart(1);
               var7.timeout(var3, TimeUnit.NANOSECONDS);
               if (var8.hasDeadline()) {
                  var7.deadlineNanoTime(var5);
               }

               InlineMarker.finallyEnd(1);
            }

            InlineMarker.finallyStart(1);
            var7.timeout(var3, TimeUnit.NANOSECONDS);
            if (var8.hasDeadline()) {
               var7.deadlineNanoTime(var5);
            }

            InlineMarker.finallyEnd(1);
         } else {
            if (var8.hasDeadline()) {
               var7.deadlineNanoTime(var8.deadlineNanoTime());
            }

            try {
               var2.invoke(var1);
            } catch (java.lang.Throwable var9) {
               InlineMarker.finallyStart(1);
               var7.timeout(var3, TimeUnit.NANOSECONDS);
               if (var8.hasDeadline()) {
                  var7.clearDeadline();
               }

               InlineMarker.finallyEnd(1);
            }

            InlineMarker.finallyStart(1);
            var7.timeout(var3, TimeUnit.NANOSECONDS);
            if (var8.hasDeadline()) {
               var7.clearDeadline();
            }

            InlineMarker.finallyEnd(1);
         }
      }
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sink", imports = []))
   public fun sink(): Sink {
      return this.sink;
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "source", imports = []))
   public fun source(): Source {
      return this.source;
   }

   public fun cancel() {
      var var1: Buffer = this.buffer;
      synchronized (this.buffer){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label27: {
         var var2: Buffer;
         try {
            this.canceled = true;
            this.buffer.clear();
            var2 = this.buffer;
         } catch (java.lang.Throwable var5) {
            var10000 = var5;
            break label27;
         }

         label24:
         if (var2 != null) {
            try {
               var2.notifyAll();
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label24;
            }

            // $VF: monitorexit
            return;
         } else {
            label23:
            try {
               throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
            } catch (java.lang.Throwable var4) {
               var10000 = var4;
               break label23;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun fold(sink: Sink) {
      while (true) {
         var var4: Buffer = this.buffer;
         synchronized (this.buffer){} // $VF: monitorenter 

         label122: {
            var var10000: java.lang.Throwable;
            label128: {
               var var2: Boolean;
               label120: {
                  label119: {
                     try {
                        if (this.foldedSink == null) {
                           break label119;
                        }
                     } catch (java.lang.Throwable var19) {
                        var10000 = var19;
                        break label128;
                     }

                     var2 = false;
                     break label120;
                  }

                  var2 = true;
               }

               if (!var2) {
                  label99:
                  try {
                     throw (new IllegalStateException("sink already folded".toString())) as java.lang.Throwable;
                  } catch (java.lang.Throwable var17) {
                     var10000 = var17;
                     break label99;
                  }
               } else {
                  label1067: {
                     label112: {
                        try {
                           if (!this.canceled) {
                              if (!this.buffer.exhausted()) {
                                 break label112;
                              }

                              this.sourceClosed = true;
                              this.foldedSink = var1;
                              break label122;
                           }
                        } catch (java.lang.Throwable var18) {
                           var10000 = var18;
                           break label1067;
                        }

                        try {
                           this.foldedSink = var1;
                           throw (new IOException("canceled")) as java.lang.Throwable;
                        } catch (java.lang.Throwable var16) {
                           var10000 = var16;
                           break label1067;
                        }
                     }

                     var var3: Boolean;
                     var var5: Buffer;
                     var var199: Buffer;
                     try {
                        var3 = this.sinkClosed;
                        var5 = new Buffer();
                        var5.write(this.buffer, this.buffer.size());
                        var199 = this.buffer;
                     } catch (java.lang.Throwable var15) {
                        var10000 = var15;
                        break label1067;
                     }

                     label92:
                     if (var199 != null) {
                        try {
                           var199.notifyAll();
                        } catch (java.lang.Throwable var13) {
                           var10000 = var13;
                           break label92;
                        }

                        // $VF: monitorexit

                        label83: {
                           try {
                              var1.write(var5, var5.size());
                           } catch (java.lang.Throwable var12) {
                              var10000 = var12;
                              break label83;
                           }

                           if (var3) {
                              label77:
                              try {
                                 var1.close();
                              } catch (java.lang.Throwable var10) {
                                 var10000 = var10;
                                 break label77;
                              }
                           } else {
                              label79:
                              try {
                                 var1.flush();
                              } catch (java.lang.Throwable var11) {
                                 var10000 = var11;
                                 break label79;
                              }
                           }
                           continue;
                        }

                        var var190: Buffer = this.buffer;
                        synchronized (this.buffer){} // $VF: monitorenter 

                        label71: {
                           try {
                              this.sourceClosed = true;
                              var5 = this.buffer;
                           } catch (java.lang.Throwable var9) {
                              var10000 = var9;
                              break label71;
                           }

                           if (var5 == null) {
                              label64:
                              try {
                                 throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                              } catch (java.lang.Throwable var7) {
                                 var10000 = var7;
                                 break label64;
                              }
                           } else {
                              label67: {
                                 try {
                                    var5.notifyAll();
                                 } catch (java.lang.Throwable var8) {
                                    var10000 = var8;
                                    break label67;
                                 }

                                 // $VF: monitorexit
                                 throw var10000;
                              }
                           }
                        }

                        // $VF: monitorexit
                        throw var10000;
                     } else {
                        label91:
                        try {
                           throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                        } catch (java.lang.Throwable var14) {
                           var10000 = var14;
                           break label91;
                        }
                     }
                  }
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         return;
      }
   }
}
