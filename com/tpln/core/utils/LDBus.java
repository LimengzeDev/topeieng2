package com.tpln.core.utils

import android.app.Application
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.Message
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Lifecycle.Event
import com.qihoo360.replugin.RePlugin
import java.lang.reflect.Constructor
import java.lang.reflect.Method
import java.util.ArrayList
import java.util.HashMap
import java.util.Objects
import java.util.Map.Entry
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

object LDBus private constructor() {
   @JvmStatic
   public LDBus INSTANCE = new LDBus();

   private const val async: Int = 2
   private final val events: HashMap<kotlin.String, EventMutableLiveData<Any?>> = new HashMap()
   private final val handler: Handler = new Handler(Looper.getMainLooper()) {
      {
         super(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public void handleMessage(@NotNull Message var1) {
         Intrinsics.g(var1, "msg");
         super.handleMessage(var1);

         var var10000: Exception;
         label59: {
            var var2: Int;
            try {
               var2 = var1.what;
            } catch (Exception var10) {
               var10000 = var10;
               break label59;
            }

            label56:
            if (var2 != 1) {
               if (var2 != 2) {
                  return;
               }

               var var3: LDBus;
               try {
                  var3 = LDBus.INSTANCE;
                  var11 = var1.obj;
               } catch (Exception var9) {
                  var10000 = var9;
                  break label56;
               }

               if (var11 != null) {
                  try {
                     var3.send(var11 as LDBusEvent<?>);
                     return;
                  } catch (Exception var6) {
                     var10000 = var6;
                  }
               } else {
                  try {
                     throw new NullPointerException("null cannot be cast to non-null type com.tpln.core.utils.LDBusEvent<*>");
                  } catch (Exception var4) {
                     var10000 = var4;
                  }
               }
            } else {
               label51: {
                  try {
                     var13 = var1.obj;
                  } catch (Exception var8) {
                     var10000 = var8;
                     break label51;
                  }

                  if (var13 != null) {
                     try {
                        (var13 as LDBusEventMessage).getObserver().setValue((var13 as LDBusEventMessage).getData());
                        return;
                     } catch (Exception var7) {
                        var10000 = var7;
                     }
                  } else {
                     try {
                        throw new NullPointerException("null cannot be cast to non-null type com.tpln.core.utils.LDBusEventMessage<*>");
                     } catch (Exception var5) {
                        var10000 = var5;
                     }
                  }
               }
            }
         }

         var10000.getStackTrace();
      }
   }
   private final val map: HashMap<kotlin.String, (Any) -> Any> = new HashMap()
   private final val multiKey: HashMap<kotlin.String, MutableList<com.tpln.core.utils.LDBus.MultiKeyEntity>> = new HashMap()
   public const val separator: kotlin.String = "#"
   private const val sync: Int = 1


   private fun addLifecycleObserver(lifecycleOwner: LifecycleOwner?, key: kotlin.String) {
      if (var1 != null) {
         var var3: Lifecycle = var1.getLifecycle();
         if (var3 != null) {
            var3.addObserver(new LifecycleEventObserver(var2) {
               final String $key;

               {
                  this.$key = var1;
               }

               public void onStateChanged(@NotNull LifecycleOwner var1, @NotNull Event var2) {
                  Intrinsics.g(var1, "source");
                  Intrinsics.g(var2, "event");
                  if (var2 === Event.ON_DESTROY) {
                     LDBus.access$removeForLifecycleOwner(LDBus.INSTANCE, this.$key, var1);
                  }
               }
            });
         }
      }
   }

   private fun getHostClassLoader(): ClassLoader? {
      var var1: ClassLoader;
      if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
         var1 = RePlugin.getHostClassLoader();
      } else {
         var var2: Application = AppManagerKt.getApplication();
         if (var2 != null) {
            var var3: Context = var2.getApplicationContext();
            if (var3 != null) {
               return var3.getClassLoader();
            }
         }

         var1 = null;
      }

      return var1;
   }

   private fun <T> observer(key: kotlin.String, type: Class<T>?): MutableLiveData<T> {
      var var4: HashMap = events;
      if (!events.containsKey(var1)) {
         var4.put(var1, new EventMutableLiveData());
      }

      var var3: Any = var4.get(var1);
      Objects.requireNonNull(var3, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.tpln.core.utils.LDBus.observer>");
      return var3 as MutableLiveData<T>;
   }

   private fun removeForLifecycleOwner(key: kotlin.String, source: LifecycleOwner) {
      var var3: java.util.List = multiKey.get(var1);
      if (var3 != null) {
         var var4: java.util.Iterator = var3.iterator();
         if (var4 != null) {
            while (var4.hasNext()) {
               if (Intrinsics.b((var4.next() as LDBus.MultiKeyEntity).getLifecycleOwner(), var2)) {
                  var4.remove();
               }
            }
         }
      }
   }

   public fun multiObservers(lifecycleOwner: LifecycleOwner?, key: kotlin.String, block: (Any) -> Unit) {
      Intrinsics.g(var2, "key");
      Intrinsics.g(var3, "block");
      var var4: HashMap = multiKey;
      if (!multiKey.containsKey(var2)) {
         var4.put(var2, new ArrayList());
         this.addLifecycleObserver(var1, var2);
         var var7: java.util.List = var4.get(var2) as java.util.List;
         if (var7 != null) {
            var7.add(new LDBus.MultiKeyEntity(var1, var3));
         }
      } else {
         var var6: java.util.List = var4.get(var2) as java.util.List;
         var var9: LDBus.MultiKeyEntity = null;
         var var5: Any = null;
         if (var6 != null) {
            var var11: java.util.Iterator = var6.iterator();

            do {
               var10 = var5;
               if (!var11.hasNext()) {
                  break;
               }

               var10 = var11.next();
            } while (!Intrinsics.b(((LDBus.MultiKeyEntity)var10).getLifecycleOwner(), var1));

            var9 = var10 as LDBus.MultiKeyEntity;
         }

         if (var9 == null) {
            this.addLifecycleObserver(var1, var2);
            var var8: java.util.List = multiKey.get(var2);
            if (var8 != null) {
               var8.add(new LDBus.MultiKeyEntity(var1, var3));
            }
         }
      }
   }

   public fun <T> observer(event: LDBusEvent<T>): MutableLiveData<T> {
      Intrinsics.g(var1, "event");
      var var2: HashMap = events;
      if (!events.containsKey(var1.getKey())) {
         var2.put(var1.getKey(), new EventMutableLiveData());
      }

      var var3: Any = var2.get(var1.getKey());
      Objects.requireNonNull(var3, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of com.tpln.core.utils.LDBus.observer>");
      return var3 as MutableLiveData<T>;
   }

   public fun observer(key: kotlin.String, block: (Any) -> Unit) {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "block");
      var var3: HashMap = map;
      if (map.containsKey(var1)) {
         var3.remove(var1);
      }

      var3.put(var1, var2);
   }

   public fun post(event: LDBusEvent<*>): Unit? {
      Intrinsics.g(var1, "event");
      var var2: MutableLiveData = this.observer(var1.getKey(), Object.class);
      var var3: Unit;
      if (var1.getData() != null) {
         var2.postValue(var1.getData());
         var3 = Unit.a;
      } else {
         var3 = null;
      }

      return var3;
   }

   public fun postDelay(event: LDBusEvent<*>, delayTime: Long) {
      Intrinsics.g(var1, "event");
      var var5: Handler = handler;
      var var4: Message = Message.obtain();
      var4.what = 2;
      var4.obj = var1;
      var5.sendMessageDelayed(var4, var2);
   }

   public fun remove(key: kotlin.String) {
      Intrinsics.g(var1, "key");
      map.remove(var1);
      multiKey.remove(var1);
   }

   public fun send(event: LDBusEvent<*>): Any? {
      Intrinsics.g(var1, "event");
      var var4: MutableLiveData = this.observer(var1.getKey(), Object.class);
      var var5: Any;
      if (var1.getData() != null) {
         if (LDBusKt.isMainThread()) {
            var4.setValue(var1.getData());
            var5 = Unit.a;
         } else {
            var var2: Handler = handler;
            var var3: Message = Message.obtain();
            var3.what = 1;
            var3.obj = new LDBusEventMessage(var4, var1.getData());
            var5 = var2.sendMessage(var3);
         }
      } else {
         var5 = null;
      }

      return var5;
   }

   public fun sendSpecial(key: kotlin.String, data: Any) {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "data");
      if (StringsKt.P(var1, "#", false, 2, null)) {
         var1 = var1.substring(0, StringsKt.c0(var1, "#", 0, false, 6, null) + 1);
         Intrinsics.f(var1, "this as java.lang.String…ing(startIndex, endIndex)");

         for (Entry var3 : map.entrySet()) {
            if (StringsKt.K(var3.getKey() as String, var1, false, 2, null)) {
               (var3.getValue() as Function1).invoke(var2);
            }
         }

         for (Entry var10 : multiKey.entrySet()) {
            if (StringsKt.K(var10.getKey() as String, var1, false, 2, null)) {
               var var11: java.util.Iterator = (var10.getValue() as java.lang.Iterable).iterator();

               while (var11.hasNext()) {
                  (var11.next() as LDBus.MultiKeyEntity).getFunc().invoke(var2);
               }
            }
         }
      } else {
         var var9: Function1 = map.get(var1);
         if (var9 != null) {
            var9.invoke(var2);
         }

         var var6: java.util.List = multiKey.get(var1);
         if (var6 != null) {
            var var7: java.util.Iterator = var6.iterator();

            while (var7.hasNext()) {
               (var7.next() as LDBus.MultiKeyEntity).getFunc().invoke(var2);
            }
         }
      }
   }

   public fun sendSpecialPlugin(packageName: kotlin.String?, key: kotlin.String, data: kotlin.String): Boolean {
      var var4: ClassLoader;
      var var6: Class<String>;
      label98: {
         var var10000: Exception;
         label104: {
            var6 = String::class.java;
            Intrinsics.g(var2, "key");
            Intrinsics.g(var3, "data");
            if (var1 != null) {
               label94: {
                  try {
                     if (RePlugin.isPluginInstalled(var1) && RePlugin.isPluginUsed(var1)) {
                        var15 = RePlugin.fetchClassLoader(var1);
                        break label94;
                     }
                  } catch (Exception var14) {
                     var10000 = var14;
                     break label104;
                  }

                  var15 = null;
               }

               var4 = var15;
               if (var15 != null) {
                  break label98;
               }
            }

            try {
               var4 = this.getHostClassLoader();
               break label98;
            } catch (Exception var13) {
               var10000 = var13;
            }
         }

         var10000.printStackTrace();
         var4 = this.getHostClassLoader();
      }

      var var22: Exception;
      label102: {
         var var17: Class;
         if (var4 != null) {
            try {
               var17 = var4.loadClass("com.tpln.core.bean.PluginMsgEntity");
            } catch (Exception var12) {
               var22 = var12;
               break label102;
            }
         } else {
            var17 = null;
         }

         var var21: Constructor;
         if (var17 != null) {
            try {
               var21 = var17.getConstructor(var6, var6);
            } catch (Exception var11) {
               var22 = var11;
               break label102;
            }
         } else {
            var21 = null;
         }

         var var19: Any;
         if (var21 != null) {
            try {
               var19 = var21.newInstance(var2, var3);
            } catch (Exception var10) {
               var22 = var10;
               break label102;
            }
         } else {
            var19 = null;
         }

         var var20: Method = null;
         if (var17 != null) {
            try {
               var20 = var17.getDeclaredMethod("sendHostEvent");
            } catch (Exception var9) {
               var22 = var9;
               break label102;
            }
         }

         if (var20 != null) {
            try {
               var20.setAccessible(true);
            } catch (Exception var8) {
               var22 = var8;
               break label102;
            }
         }

         if (var20 == null) {
            return true;
         }

         try {
            var20.invoke(var19);
            return true;
         } catch (Exception var7) {
            var22 = var7;
         }
      }

      var22.printStackTrace();
      return false;
   }

   internal class MultiKeyEntity(lifecycleOwner: LifecycleOwner?, func: (Any) -> Any) {
      public final val func: (Any) -> Any
      public final val lifecycleOwner: LifecycleOwner?

      init {
         Intrinsics.g(var2, "func");
         super();
         this.lifecycleOwner = var1;
         this.func = var2;
      }
   }
}
