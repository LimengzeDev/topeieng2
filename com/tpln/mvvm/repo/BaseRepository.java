package com.tpln.mvvm.repo

import android.text.TextUtils
import com.tpln.core.utils.ResourceUtils
import com.tpln.mvvm.R
import com.tpln.network.entity.Result
import com.tpln.network.retrofit.RetrofitToolFactory
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.HashMap
import java.util.concurrent.CancellationException
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable
import retrofit2.HttpException

open class BaseRepository<T>(clz: Class<Any>) {
   public final val api: Any
      public final get() {
         return (T)this.api$delegate.getValue();
      }

   private final val clz: Class<Any>
   private final var mReplaceUrlKey: String

   init {
      Intrinsics.g(var1, "clz");
      super();
      this.clz = var1;
      this.mReplaceUrlKey = "";
      this.api$delegate = LazyKt.b(
         new Function0<T>(this) {
            final BaseRepository<T> this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final T invoke() {
               return RetrofitToolFactory.Companion
                  .getInstance(BaseRepository.access$headers(this.this$0))
                  .getService(BaseRepository.access$getClz$p(this.this$0));
            }
         }
      );
   }

   private fun headers(): HashMap<String, String> {
      var var2: HashMap = this.provideHeaders();
      var var1: HashMap = var2;
      if (var2 == null) {
         var1 = new HashMap();
      }

      if (!TextUtils.isEmpty(this.mReplaceUrlKey)) {
         var1.put("Network_Replace_Key", this.mReplaceUrlKey);
      }

      return var1;
   }

   public open fun provideHeaders(): HashMap<String, String>? {
      return null;
   }

   public suspend fun <T : Any> safeApiCall(call: (Continuation<Result<T>>) -> Any?): Result<T> {
      label90: {
         if (var2 is <unrepresentable>) {
            var var5: <unrepresentable> = var2 as <unrepresentable>;
            if (((var2 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               var5.label = (var2 as <unrepresentable>).label + Integer.MIN_VALUE;
               var18 = var5;
               break label90;
            }
         }

         var18 = new ContinuationImpl(this, var2) {
            int label;
            Object result;
            final BaseRepository<T> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.safeApiCall(null, this);
            }
         };
      }

      var var24: CancellationException;
      label105: {
         label82: {
            var var23: Any = ((<unrepresentable>)var18).result;
            var var6: Any = IntrinsicsKt.d();
            var var13: Any;
            if (((<unrepresentable>)var18).label != 0) {
               if (((<unrepresentable>)var18).label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               try {
                  ResultKt.b(var23);
               } catch (CancellationException var11) {
                  var24 = var11;
                  break label105;
               } catch (Exception var12) {
                  var10000 = var12;
                  break label82;
               }

               var13 = var23;
            } else {
               ResultKt.b(var23);

               try {
                  ((<unrepresentable>)var18).label = 1;
                  var19 = var1.invoke(var18);
               } catch (CancellationException var9) {
                  var24 = var9;
                  break label105;
               } catch (Exception var10) {
                  var10000 = var10;
                  break label82;
               }

               var13 = var19;
               if (var19 === var6) {
                  return var6;
               }
            }

            try {
               return var13 as Result;
            } catch (CancellationException var7) {
               var24 = var7;
               break label105;
            } catch (Exception var8) {
               var10000 = var8;
            }
         }

         var10000.printStackTrace();
         var var4: Boolean = var10000 is UnknownHostException;
         if (var10000 !is UnknownHostException && var10000 !is HttpException && var10000 !is SocketTimeoutException) {
            return new Result.Error(null, var10000.getMessage(), null, -1000L, 5, null);
         }

         var var14: java.lang.String;
         if (var4) {
            var14 = ResourceUtils.getString(R.string.net_error_1);
         } else if (var10000 is HttpException) {
            var var22: Int = (var10000 as HttpException).code();
            if (var22 != 404) {
               if (var22 != 500) {
                  var var15: StringBuilder = new StringBuilder();
                  var15.append(ResourceUtils.getString(R.string.net_error_4));
                  var15.append(var10000.getMessage());
                  var14 = var15.toString();
               } else {
                  var14 = ResourceUtils.getString(R.string.net_error_3);
               }
            } else {
               var14 = ResourceUtils.getString(R.string.net_error_2);
            }
         } else if (var10000 is SocketTimeoutException) {
            var14 = ResourceUtils.getString(R.string.net_error_5);
         } else {
            var14 = ResourceUtils.getString(R.string.net_error_6);
         }

         return new Result.Error(var10000, var14, null, -1001L, 4, null);
      }

      var24.printStackTrace();
      return Result.Cancel.INSTANCE;
   }

   public suspend fun <T : Any> safeApiCallSpecial(call: (Continuation<T>) -> Any?): T? {
      label45: {
         if (var2 is <unrepresentable>) {
            var var4: <unrepresentable> = var2 as <unrepresentable>;
            if (((var2 as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               var4.label = (var2 as <unrepresentable>).label + Integer.MIN_VALUE;
               var10 = var4;
               break label45;
            }
         }

         var10 = new ContinuationImpl(this, var2) {
            int label;
            Object result;
            final BaseRepository<T> this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.safeApiCallSpecial(null, this);
            }
         };
      }

      var var10000: Exception;
      var var13: Any = ((<unrepresentable>)var10).result;
      var var5: Any = IntrinsicsKt.d();
      label38:
      if (((<unrepresentable>)var10).label != 0) {
         if (((<unrepresentable>)var10).label != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            ResultKt.b(var13);
         } catch (Exception var6) {
            var10000 = var6;
            break label38;
         }

         return var13;
      } else {
         label58: {
            ResultKt.b(var13);

            try {
               ((<unrepresentable>)var10).label = 1;
               var11 = var1.invoke(var10);
            } catch (Exception var7) {
               var10000 = var7;
               break label58;
            }

            if (var11 === var5) {
               return var5;
            }

            return var11;
         }
      }

      var10000.printStackTrace();
      return null;
   }
}
