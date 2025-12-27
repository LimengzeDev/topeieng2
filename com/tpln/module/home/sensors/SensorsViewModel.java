package com.tpln.module.home.sensors

import com.tpln.mvvm.viewmodel.BaseViewModel
import java.util.ArrayList
import java.util.Arrays
import java.util.Map.Entry
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.CoroutineScope
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class SensorsViewModel(sensorsRepository: SensorsRepository) : BaseViewModel {
   private final val sensorsRepository: SensorsRepository

   fun SensorsViewModel() {
      this(null, 1, null);
   }

   init {
      Intrinsics.g(var1, "sensorsRepository");
      super();
      this.sensorsRepository = var1;
   }

   public fun getStudentBurialPoint(paramsMap: Map<String, Any?>?, back: (Map<String, Any?>?) -> Unit) {
      label20: {
         Intrinsics.g(var2, "back");
         if (var1 != null) {
            var var3: ArrayList = new ArrayList(var1.size());

            for (Entry var4 : var1.entrySet()) {
               var3.add(new Pair(var4.getKey(), java.lang.String.valueOf(var4.getValue())));
            }

            var var6: Array<Any> = var3.toArray(new Pair[0]);
            Intrinsics.e(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            var var8: Array<Pair> = var6 as Pair[];
            var7 = var6 as Pair[];
            if (var8 != null) {
               break label20;
            }
         }

         var7 = new Pair[0];
      }

      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         Arrays.copyOf(var7, var7.length),
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var2, null) {
            final Function1<java.util.Map<java.lang.String, ? extends Object>, Unit> $back;
            Object L$0;
            int label;
            final SensorsViewModel this$0;

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               return null;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               return null;
            }
         },
         5,
         null
      );
   }
}
