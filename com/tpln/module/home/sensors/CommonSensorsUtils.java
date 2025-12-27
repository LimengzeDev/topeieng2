package com.tpln.module.home.sensors

import android.text.TextUtils
import com.google.gson.reflect.TypeToken
import com.tpln.core.bean.PluginMsgEntity
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.sensors.SensorUtilsKt
import java.lang.reflect.Type
import java.util.LinkedHashMap
import java.util.Map.Entry
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class CommonSensorsUtils {
   private final val sensorsViewModel: SensorsViewModel by LazyKt.b(<unrepresentable>.INSTANCE)
      private final get() {
         return this.sensorsViewModel$delegate.getValue() as SensorsViewModel;
      }



   private fun convertSensor(sensorJson: String): SensorsBean? {
      var var10000: Exception;
      label137: {
         var var4: Type;
         var var7: JsonUtil;
         var var35: java.util.Map;
         try {
            var4 = (new TypeToken<java.util.Map<java.lang.String, ? extends Object>>() {
            }).getType();
            var7 = JsonUtil.INSTANCE;
            Intrinsics.f(var4, "type");
            var35 = var7.fromJsonMap(var1, var4) as java.util.Map;
         } catch (Exception var27) {
            var10000 = var27;
            break label137;
         }

         var var28: Any = var35;
         if (var35 == null) {
            try {
               var28 = new LinkedHashMap();
            } catch (Exception var26) {
               var10000 = var26;
               break label137;
            }
         }

         try {
            var35 = (java.util.Map)var28.get("businessName");
         } catch (Exception var25) {
            var10000 = var25;
            break label137;
         }

         label123:
         if (var35 != null) {
            var var6: java.lang.String;
            try {
               var6 = var35 as java.lang.String;
               var35 = (java.util.Map)var28.get("trackCode");
            } catch (Exception var23) {
               var10000 = var23;
               break label123;
            }

            label117:
            if (var35 != null) {
               var var8: java.lang.String;
               var var9: java.lang.String;
               try {
                  var8 = var35 as java.lang.String;
                  var38 = var28.get("privateReqBody") as java.lang.String;
                  var9 = var28.get("privateMap") as java.lang.String;
                  var28 = var28.get("isUnmergeResponse");
               } catch (Exception var21) {
                  var10000 = var21;
                  break label117;
               }

               label111:
               if (var28 != null) {
                  var var2: Boolean;
                  try {
                     var2 = var28 as java.lang.Boolean;
                  } catch (Exception var19) {
                     var10000 = var19;
                     break label111;
                  }

                  if (!var2 && var38 != null) {
                     try {
                        var35 = var7.fromJsonMap(var38, var4) as java.util.Map;
                     } catch (Exception var18) {
                        var10000 = var18;
                        break label111;
                     }

                     var28 = var35;
                     if (var35 == null) {
                        try {
                           var28 = new LinkedHashMap();
                        } catch (Exception var17) {
                           var10000 = var17;
                           break label111;
                        }
                     }
                  } else {
                     try {
                        var28 = new LinkedHashMap();
                     } catch (Exception var16) {
                        var10000 = var16;
                        break label111;
                     }
                  }

                  if (var9 != null) {
                     try {
                        var41 = var7.fromJsonMap(var9, var4) as java.util.Map;
                     } catch (Exception var15) {
                        var10000 = var15;
                        break label111;
                     }

                     var35 = var41;
                     if (var41 == null) {
                        try {
                           var35 = new LinkedHashMap();
                        } catch (Exception var14) {
                           var10000 = var14;
                           break label111;
                        }
                     }
                  } else {
                     try {
                        var35 = new LinkedHashMap();
                     } catch (Exception var13) {
                        var10000 = var13;
                        break label111;
                     }
                  }

                  var var42: SensorsBean = null;

                  label139: {
                     try {
                        if (TextUtils.isEmpty(var6)) {
                           break label139;
                        }
                     } catch (Exception var12) {
                        var10000 = var12;
                        break label111;
                     }

                     var42 = null;

                     try {
                        if (!TextUtils.isEmpty(var8)) {
                           var42 = new SensorsBean(var6, var8, (java.util.Map<java.lang.String, ? extends Object>)var28, var35, var2);
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        break label111;
                     }
                  }

                  try {
                     return var42;
                  } catch (Exception var10) {
                     var10000 = var10;
                  }
               } else {
                  try {
                     throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                  } catch (Exception var20) {
                     var10000 = var20;
                  }
               }
            } else {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
               } catch (Exception var22) {
                  var10000 = var22;
               }
            }
         } else {
            try {
               throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            } catch (Exception var24) {
               var10000 = var24;
            }
         }
      }

      var10000.printStackTrace();
      return null;
   }

   private fun handleSensorsData(sensorsBean: SensorsBean) {
      if (Intrinsics.b(var1.isUnmergeResponse(), java.lang.Boolean.TRUE)) {
         SensorUtilsKt.bindTrack$default(var1.getTrackCode(), var1.getPrivateMap(), null, null, null, 28, null);
      } else if (Intrinsics.b(var1.getBusinessName(), "av")) {
         this.getSensorsViewModel()
            .getStudentBurialPoint(var1.getPrivateReqBody(), new Function1<java.util.Map<java.lang.String, ? extends Object>, Unit>(this, var1) {
               final SensorsBean $sensorsBean;
               final CommonSensorsUtils this$0;

               {
                  super(1);
                  this.this$0 = var1;
                  this.$sensorsBean = var2;
               }

               public final void invoke(@Nullable java.util.Map<java.lang.String, ? extends Object> var1) {
                  var var2: Unit = null;
                  if (var1 != null) {
                     var var3: SensorsBean = this.$sensorsBean;
                     var var4: LinkedHashMap = new LinkedHashMap(MapsKt.e(var1.size()));

                     for (Entry var7 : var1.entrySet()) {
                        var var5: Any;
                        label30: {
                           var5 = var7.getKey();
                           var var8: Any = var7.getValue();
                           if (var8 != null) {
                              var var13: java.lang.String = var8.toString();
                              var9 = var13;
                              if (var13 != null) {
                                 break label30;
                              }
                           }

                           var9 = "";
                        }

                        var4.put(var5, var9);
                     }

                     label24: {
                        var1 = var3.getPrivateMap();
                        if (var1 != null) {
                           var1 = MapsKt.w(var1);
                           if (var1 != null) {
                              var1.putAll(var4);
                              break label24;
                           }
                        }

                        var1 = null;
                     }

                     var var14: StringBuilder = new StringBuilder();
                     var14.append("SensorsUtils uploadSensorsData is ");
                     var14.append(var1);
                     L.e(var14.toString());
                     SensorUtilsKt.bindTrack$default(var3.getTrackCode(), var1, null, null, null, 28, null);
                     var2 = Unit.a;
                  }

                  if (var2 == null) {
                     var var15: SensorsBean = this.$sensorsBean;
                     var var12: StringBuilder = new StringBuilder();
                     var12.append("SensorsUtils uploadSensorsData is ");
                     var12.append(var15.getPrivateMap());
                     L.e(var12.toString());
                     SensorUtilsKt.bindTrack$default(var15.getTrackCode(), var15.getPrivateMap(), null, null, null, 28, null);
                  }
               }
            });
      }
   }

   private fun registerSensorsObserver() {
      LDBus.INSTANCE.observer("ldbus_key_business_tracking", new Function1<Object, Unit>(this) {
         final CommonSensorsUtils this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            var var2: StringBuilder = new StringBuilder();
            var2.append("CommonSensorsUtils observer msg is ");
            var2.append(JsonUtil.INSTANCE.toJson(var1));
            L.e(var2.toString());
            if (var1 is SensorsBean) {
               CommonSensorsUtils.access$handleSensorsData(this.this$0, var1);
            } else if (var1 is java.lang.String) {
               var1 = CommonSensorsUtils.access$convertSensor(this.this$0, var1 as java.lang.String);
               if (var1 != null) {
                  CommonSensorsUtils.access$handleSensorsData(this.this$0, var1);
               }
            } else if (var1 is PluginMsgEntity) {
               var1 = CommonSensorsUtils.access$convertSensor(this.this$0, (var1 as PluginMsgEntity).getParams());
               if (var1 != null) {
                  CommonSensorsUtils.access$handleSensorsData(this.this$0, var1);
               }
            }
         }
      });
   }

   public fun releaseSensors() {
      LDBus.INSTANCE.remove("ldbus_key_business_tracking");
      CustomViewModelStoreOwner.INSTANCE.clear();
   }
}
