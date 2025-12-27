package com.tpln.core.storage

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import com.getkeepsafe.relinker.ReLinker
import com.tencent.mmkv.MMKV
import com.tpln.core.base.constants.ConstantsKt
import com.tpln.core.exts.UtilExtsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.L
import java.io.File
import java.util.Objects
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

object TPS private constructor() {
   @JvmStatic
   public TPS INSTANCE;

   private const val SPACE: String = "tpln_mmkv_common_space"
   private final var isInit: Boolean
   private final val selfDir: String

   @JvmStatic
   fun {
      var var1: StringBuilder;
      var var4: java.lang.String;
      label14: {
         INSTANCE = new TPS();
         var1 = new StringBuilder();
         var var0: Application = AppManagerKt.getApplication();
         if (var0 != null) {
            var var2: Context = var0.getApplicationContext();
            if (var2 != null) {
               var var3: File = var2.getObbDir();
               if (var3 != null) {
                  var4 = var3.getAbsolutePath();
                  break label14;
               }
            }
         }

         var4 = null;
      }

      var1.append(var4);
      var1.append("/mmkv");
      selfDir = var1.toString();
   }


   private fun getCommonMMKV(): MMKV {
      try {
         var var3: StringBuilder = new StringBuilder();
         var var1: java.lang.String = selfDir;
         var3.append(selfDir);
         var3.append("/tpln_mmkv_common_space");
         var var2: File = new File(var3.toString());
         var var4: StringBuilder = new StringBuilder();
         var4.append(var1);
         var4.append("/tpln_mmkv_common_space.crc");
         var var9: File = new File(var4.toString());
         if (var2.exists()) {
            var2.delete();
         }

         if (var9.exists()) {
            var9.delete();
         }

         var var5: StringBuilder = new StringBuilder();
         var5.append(ConstantsKt.getEnvMMKVPath());
         var5.append("/tpln_mmkv_common_space");
         var var10: File = new File(var5.toString());
         var var6: StringBuilder = new StringBuilder();
         var6.append(ConstantsKt.getEnvMMKVPath());
         var6.append("/tpln_mmkv_common_space.crc");
         var var11: File = new File(var6.toString());
         var var12: File = new File(var1);
         if (!var12.exists()) {
            var12.mkdirs();
         }

         FileUtilKt.copyFileUsingFileStreams(var10, var2);
         FileUtilKt.copyFileUsingFileStreams(var11, var9);
      } catch (Exception var7) {
         var7.printStackTrace();
      }

      var var8: MMKV = MMKV.mmkvWithID("tpln_mmkv_common_space", 2);
      Intrinsics.f(var8, "mmkvWithID(SPACE, MMKV.MULTI_PROCESS_MODE)");
      return var8;
   }

   private fun getMMKV(mmapId: String?, mode: Int): MMKV? {
      return UtilExtsKt.todo(var1, <unrepresentable>.INSTANCE, new Function0<MMKV>(var1, var2) {
         final java.lang.String $mmapId;
         final int $mode;

         {
            super(0);
            this.$mmapId = var1;
            this.$mode = var2;
         }

         @Nullable
         public final MMKV invoke() {
            return MMKV.mmkvWithID(this.$mmapId, this.$mode);
         }
      });
   }

   private fun getSharedPreferences(context: Context, spType: SPType): SharedPreferences? {
      return var1.getSharedPreferences(var2.getKey(), var2.getMode());
   }

   private fun <T> getValue(mmapId: String?, key: String?, defValue: T, mode: Int): T {
      if (isInit) {
         var var13: MMKV = this.getMMKV(var1, var4);
         var var12: ObjectRef = new ObjectRef();
         var var5: Boolean = var3 is Integer;
         var var14: Int = null;
         if (var5) {
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Int");
               var14 = var13.decodeInt(var2, var3 as Integer);
            }

            var12.element = var14;
         } else if (var3 is java.lang.Long) {
            var var15: java.lang.Long = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Long");
               var15 = var13.decodeLong(var2, var3 as java.lang.Long);
            }

            var12.element = var15;
         } else if (var3 is java.lang.Float) {
            var var16: java.lang.Float = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Float");
               var16 = var13.decodeFloat(var2, var3 as java.lang.Float);
            }

            var12.element = var16;
         } else if (var3 is java.lang.Double) {
            var var17: java.lang.Double = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Double");
               var17 = var13.decodeDouble(var2, var3 as java.lang.Double);
            }

            var12.element = var17;
         } else if (var3 is java.lang.Boolean) {
            var var18: java.lang.Boolean = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
               var18 = var13.decodeBool(var2, var3 as java.lang.Boolean);
            }

            var12.element = var18;
         } else if (var3 is java.lang.String) {
            var1 = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.String");
               var1 = var13.decodeString(var2, var3 as java.lang.String);
            }

            var12.element = var1;
         } else if (var3 is byte[]) {
            var var20: ByteArray = null;
            if (var13 != null) {
               var20 = var13.decodeBytes(var2);
            }

            var12.element = var20;
         }

         UtilExtsKt.nullTo(var12.element, new Function0<Object>(var12, var3) {
            final T $defValue;
            final ObjectRef<Object> $result;

            {
               super(0);
               this.$result = var1;
               this.$defValue = (T)var2;
            }

            @Nullable
            public final Object invoke() {
               var var1: Any = this.$defValue;
               this.$result.element = this.$defValue;
               return var1;
            }
         });
         return (T)var12.element;
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   private fun <T> getValue(mmapId: String?, key: String?, defValue: T, mode: Int, relativePath: String): T {
      if (isInit) {
         var var13: MMKV = MMKV.mmkvWithID(var1, var4, null, var5);
         var var21: ObjectRef = new ObjectRef();
         if (var3 is Integer) {
            var var14: Int = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Int");
               var14 = var13.decodeInt(var2, var3 as Integer);
            }

            var21.element = var14;
         } else if (var3 is java.lang.Long) {
            var var15: java.lang.Long = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Long");
               var15 = var13.decodeLong(var2, var3 as java.lang.Long);
            }

            var21.element = var15;
         } else if (var3 is java.lang.Float) {
            var var16: java.lang.Float = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Float");
               var16 = var13.decodeFloat(var2, var3 as java.lang.Float);
            }

            var21.element = var16;
         } else if (var3 is java.lang.Double) {
            var var17: java.lang.Double = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Double");
               var17 = var13.decodeDouble(var2, var3 as java.lang.Double);
            }

            var21.element = var17;
         } else if (var3 is java.lang.Boolean) {
            var var18: java.lang.Boolean = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
               var18 = var13.decodeBool(var2, var3 as java.lang.Boolean);
            }

            var21.element = var18;
         } else if (var3 is java.lang.String) {
            var1 = null;
            if (var13 != null) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.String");
               var1 = var13.decodeString(var2, var3 as java.lang.String);
            }

            var21.element = var1;
         } else if (var3 is byte[]) {
            var var20: ByteArray = null;
            if (var13 != null) {
               var20 = var13.decodeBytes(var2);
            }

            var21.element = var20;
         }

         UtilExtsKt.nullTo(var21.element, new Function0<Object>(var21, var3) {
            final T $defValue;
            final ObjectRef<Object> $result;

            {
               super(0);
               this.$result = var1;
               this.$defValue = (T)var2;
            }

            @Nullable
            public final Object invoke() {
               var var1: Any = this.$defValue;
               this.$result.element = this.$defValue;
               return var1;
            }
         });
         return (T)var21.element;
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   @JvmStatic
   fun `initMMKV$lambda-0`(var0: java.lang.String) {
      var var1: Application = AppManagerKt.getApplication();
      var var2: Context;
      if (var1 != null) {
         var2 = var1.getApplicationContext();
      } else {
         var2 = null;
      }

      ReLinker.loadLibrary(var2, var0);
   }

   private fun putCommonValue(key: String, value: Any?) {
      MMKV.initialize(ConstantsKt.getEnvMMKVPath());
      var var3: MMKV = MMKV.mmkvWithID("tpln_mmkv_common_space", 2);
      if (var2 is java.lang.String) {
         var3.encode(var1, var2 as java.lang.String);
      } else if (var2 is Integer) {
         var3.encode(var1, (var2 as java.lang.Number).intValue());
      } else if (var2 is java.lang.Float) {
         var3.encode(var1, (var2 as java.lang.Number).floatValue());
      } else if (var2 is java.lang.Double) {
         var3.encode(var1, (var2 as java.lang.Number).doubleValue());
      } else if (var2 is java.lang.Long) {
         var3.encode(var1, (var2 as java.lang.Number).longValue());
      } else if (var2 is java.lang.Boolean) {
         var3.encode(var1, var2 as java.lang.Boolean);
      } else if (var2 is byte[]) {
         var3.encode(var1, var2 as byte[]);
      } else {
         var3.encode(var1, "");
      }

      MMKV.initialize(selfDir);
   }

   private fun setValue(mmapId: String?, key: String, value: Any, mode: Int) {
      if (isInit) {
         var var6: MMKV = this.getMMKV(var1, var4);
         var var5: Boolean = var3 is Integer;
         var var7: java.lang.Boolean = null;
         if (var5) {
            if (var6 != null) {
               var7 = var6.encode(var2, (var3 as java.lang.Number).intValue());
            }
         } else if (var3 is java.lang.Long) {
            if (var6 != null) {
               var7 = var6.encode(var2, (var3 as java.lang.Number).longValue());
            }
         } else if (var3 is java.lang.Float) {
            if (var6 != null) {
               var7 = var6.encode(var2, (var3 as java.lang.Number).floatValue());
            }
         } else if (var3 is java.lang.Double) {
            if (var6 != null) {
               var7 = var6.encode(var2, (var3 as java.lang.Number).doubleValue());
            }
         } else if (var3 is java.lang.Boolean) {
            if (var6 != null) {
               var7 = var6.encode(var2, var3 as java.lang.Boolean);
            }
         } else if (var3 is java.lang.String) {
            if (var6 != null) {
               var7 = var6.encode(var2, var3 as java.lang.String);
            }
         } else if (var3 is byte[]) {
            if (var6 != null) {
               var7 = var6.encode(var2, var3 as byte[]);
            }
         } else {
            var7 = java.lang.Boolean.FALSE;
         }

         var var8: StringBuilder = new StringBuilder();
         var8.append("tps-set-");
         var8.append(var7);
         L.d(var8.toString());
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   private fun setValue(mmapId: String?, key: String, value: Any, mode: Int, relativePath: String) {
      if (isInit) {
         var var9: MMKV = MMKV.mmkvWithID(var1, var4, null, var5);
         var var7: java.lang.Boolean;
         if (var3 is Integer) {
            var7 = null;
            if (var9 != null) {
               var7 = var9.encode(var2, (var3 as java.lang.Number).intValue());
            }
         } else if (var3 is java.lang.Long) {
            var7 = null;
            if (var9 != null) {
               var7 = var9.encode(var2, (var3 as java.lang.Number).longValue());
            }
         } else if (var3 is java.lang.Float) {
            var7 = null;
            if (var9 != null) {
               var7 = var9.encode(var2, (var3 as java.lang.Number).floatValue());
            }
         } else if (var3 is java.lang.Double) {
            var7 = null;
            if (var9 != null) {
               var7 = var9.encode(var2, (var3 as java.lang.Number).doubleValue());
            }
         } else if (var3 is java.lang.Boolean) {
            var7 = null;
            if (var9 != null) {
               var7 = var9.encode(var2, var3 as java.lang.Boolean);
            }
         } else if (var3 is java.lang.String) {
            var7 = null;
            if (var9 != null) {
               var7 = var9.encode(var2, var3 as java.lang.String);
            }
         } else if (var3 is byte[]) {
            var7 = null;
            if (var9 != null) {
               var7 = var9.encode(var2, var3 as byte[]);
            }
         } else {
            var7 = java.lang.Boolean.FALSE;
         }

         var var8: StringBuilder = new StringBuilder();
         var8.append("tps-set-");
         var8.append(var7);
         L.d(var8.toString());
      } else {
         throw new IllegalArgumentException("please init mmkv -> TPS initMMKV()");
      }
   }

   public fun clearKey(spType: SPType?) {
      var var2: MMKV = UtilExtsKt.todo(var1, <unrepresentable>.INSTANCE, new Function0<MMKV>(var1) {
         final SPType $spType;

         {
            super(0);
            this.$spType = var1;
         }

         @Nullable
         public final MMKV invoke() {
            var var5: java.lang.String;
            if (this.$spType != null) {
               var5 = this.$spType.getKey();
            } else {
               var5 = null;
            }

            var var1: Int;
            if (this.$spType != null) {
               var1 = this.$spType.getMode();
            } else {
               var1 = 0;
            }

            return TPS.access$getMMKV(TPS.INSTANCE, var5, var1);
         }
      });
      if (var2 != null) {
         var2.clearAll();
      }
   }

   public fun <T> get(spType: SPType, key: String?, defValue: T): T {
      Intrinsics.g(var1, "spType");
      return (T)this.getValue(var1.getKey(), var2, var3, var1.getMode());
   }

   public fun <T> get(spType: SPType, key: String?, relativePath: String, defValue: T): T {
      Intrinsics.g(var1, "spType");
      Intrinsics.g(var3, "relativePath");
      return (T)this.getValue(var1.getKey(), var2, var4, var1.getMode(), var3);
   }

   public fun <T> get(key: String?, defValue: T): T {
      return (T)getValue$default(this, null, var1, var2, 0, 9, null);
   }

   public fun getCommonBoolean(key: String): Boolean {
      Intrinsics.g(var1, "key");
      var var2: Boolean = this.getCommonMMKV().decodeBool(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public fun getCommonByteArray(key: String): ByteArray? {
      Intrinsics.g(var1, "key");
      var var2: ByteArray = this.getCommonMMKV().decodeBytes(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public fun getCommonDouble(key: String): Double {
      Intrinsics.g(var1, "key");
      var var2: Double = this.getCommonMMKV().decodeDouble(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public fun getCommonFloat(key: String): Float {
      Intrinsics.g(var1, "key");
      var var2: Float = this.getCommonMMKV().decodeFloat(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public fun getCommonInt(key: String): Int {
      Intrinsics.g(var1, "key");
      var var2: Int = this.getCommonMMKV().decodeInt(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public fun getCommonLong(key: String): Long {
      Intrinsics.g(var1, "key");
      var var2: Long = this.getCommonMMKV().decodeLong(var1);
      MMKV.initialize(selfDir);
      return var2;
   }

   public fun getCommonString(key: String): String? {
      Intrinsics.g(var1, "key");
      var1 = this.getCommonMMKV().decodeString(var1);
      MMKV.initialize(selfDir);
      return var1;
   }

   public fun initMMKV() {
      MMKV.initialize(selfDir, a.a);
      isInit = true;
   }

   public fun migrationDataAsync(context: Context): Deferred<Unit> {
      Intrinsics.g(var1, "context");
      return BuildersKt.b(GlobalScope.a, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, null) {
         final Context $context;
         int label;

         {
            super(2, var2);
            this.$context = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$context, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            IntrinsicsKt.d();
            if (this.label != 0) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
               ResultKt.b(var1);
               var1 = SPType.values();
               var var3: Int = var1.length;

               for (int var2 = 0; var2 < var3; var2++) {
                  var var6: SPType = var1[var2];

                  var var10000: Exception;
                  label68: {
                     var var4: SharedPreferences;
                     var var7: TPS;
                     try {
                        var7 = TPS.INSTANCE;
                        var4 = TPS.access$getSharedPreferences(TPS.INSTANCE, this.$context, var6);
                     } catch (Exception var12) {
                        var10000 = var12;
                        break label68;
                     }

                     if (var4 == null) {
                        continue;
                     }

                     var var5: java.util.Map;
                     try {
                        var5 = var4.getAll();
                     } catch (Exception var11) {
                        var10000 = var11;
                        break label68;
                     }

                     if (var5 == null) {
                        continue;
                     }

                     try {
                        Intrinsics.f(var5, "all");
                        if (!(var5.isEmpty() xor true)) {
                           continue;
                        }

                        var15 = TPS.getMMKV$default(var7, var6.getKey(), 0, 2, null);
                     } catch (Exception var10) {
                        var10000 = var10;
                        break label68;
                     }

                     if (var15 != null) {
                        try {
                           Boxing.b(var15.importFromSharedPreferences(var4));
                        } catch (Exception var9) {
                           var10000 = var9;
                           break label68;
                        }
                     }

                     try {
                        var4.edit().clear().apply();
                        continue;
                     } catch (Exception var8) {
                        var10000 = var8;
                     }
                  }

                  var10000.printStackTrace();
               }

               return Unit.a;
            }
         }
      }, 3, null);
   }

   public fun putBoolean(key: String, value: Boolean) {
      Intrinsics.g(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public fun putByteArray(key: String, value: ByteArray) {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "value");
      this.putCommonValue(var1, var2);
   }

   public fun putDouble(key: String, value: Double) {
      Intrinsics.g(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public fun putFloat(key: String, value: Float) {
      Intrinsics.g(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public fun putInt(key: String, value: Int) {
      Intrinsics.g(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public fun putLong(key: String, value: Long) {
      Intrinsics.g(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public fun putString(key: String, value: String?) {
      Intrinsics.g(var1, "key");
      this.putCommonValue(var1, var2);
   }

   public fun remove(spType: SPType, key: String) {
      Intrinsics.g(var1, "spType");
      Intrinsics.g(var2, "key");
      var var3: MMKV = this.getMMKV(var1.getKey(), var1.getMode());
      if (var3 != null) {
         var3.removeValueForKey(var2);
      }
   }

   public fun remove(key: String) {
      Intrinsics.g(var1, "key");
      var var2: MMKV = getMMKV$default(this, null, 0, 3, null);
      if (var2 != null) {
         var2.removeValueForKey(var1);
      }
   }

   public fun set(spType: SPType, key: String, value: Any) {
      Intrinsics.g(var1, "spType");
      Intrinsics.g(var2, "key");
      Intrinsics.g(var3, "value");
      if (!isInit) {
         this.initMMKV();
      }

      this.setValue(var1.getKey(), var2, var3, var1.getMode());
   }

   public fun set(spType: SPType, key: String, value: Any, relativePath: String) {
      Intrinsics.g(var1, "spType");
      Intrinsics.g(var2, "key");
      Intrinsics.g(var3, "value");
      Intrinsics.g(var4, "relativePath");
      if (!isInit) {
         this.initMMKV();
      }

      this.setValue(var1.getKey(), var2, var3, var1.getMode(), var4);
   }

   public fun set(key: String, value: Any) {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "value");
      if (!isInit) {
         this.initMMKV();
      }

      setValue$default(this, null, var1, var2, 0, 9, null);
   }
}
