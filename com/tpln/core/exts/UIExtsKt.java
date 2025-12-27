package com.tpln.core.exts

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Application
import android.content.Context
import androidx.fragment.app.Fragment
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.ResourceUtils
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@JvmOverloads
fun globalToast(var0: Int) {
   globalToast$default(var0, 0, 2, null);
}

@JvmOverloads
public fun globalToast(messageId: Int, gravity: Int) {
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      showToast(var2.getApplicationContext(), ResourceUtils.getString(var0), var1);
   }
}

@JvmOverloads
fun globalToast(var0: java.lang.String) {
   Intrinsics.g(var0, "message");
   globalToast$default(var0, 0, 2, null);
}

@JvmOverloads
public fun globalToast(message: String, gravity: Int) {
   Intrinsics.g(var0, "message");
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      showToast(var2.getApplicationContext(), var0, var1);
   }
}

@JvmSynthetic
fun `globalToast$default`(var0: Int, var1: Int, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = 80;
   }

   globalToast(var0, var1);
}

@JvmSynthetic
fun `globalToast$default`(var0: java.lang.String, var1: Int, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = 80;
   }

   globalToast(var0, var1);
}

@SuppressLint(["ShowToast"])
private fun showToast(context: Context?, message: String?, showGravity: Int) {
   if (var1 != null) {
      BuildersKt.d(GlobalScope.a, Dispatchers.c(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, var2, null) {
         final Context $context;
         final java.lang.String $message;
         final int $showGravity;
         int label;

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return null;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return null;
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            return null;
         }
      }, 2, null);
   }
}

@JvmSynthetic
fun `showToast$default`(var0: Context, var1: java.lang.String, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 4) != 0) {
      var2 = 80;
   }

   showToast(var0, var1, var2);
}

public fun Activity?.toast(message: Int) {
   if (var0 != null) {
      toast$default(var0, ResourceUtils.getString(var1), 0, 2, null);
   }
}

@JvmOverloads
fun toast(var0: Activity?, var1: java.lang.String?) {
   toast$default(var0, var1, 0, 2, null);
}

@JvmOverloads
public fun Activity?.toast(message: String?, gravity: Int) {
   if (var0 != null) {
      showToast(var0, var1, var2);
   }
}

@JvmOverloads
fun toast(var0: Context?, var1: Int) {
   toast$default(var0, var1, 0, 2, null);
}

@JvmOverloads
public fun Context?.toast(message: Int, gravity: Int) {
   if (var0 != null) {
      toast(var0, ResourceUtils.getString(var1), var2);
   }
}

@JvmOverloads
fun toast(var0: Context?, var1: java.lang.String?) {
   toast$default(var0, var1, 0, 2, null);
}

@JvmOverloads
public fun Context?.toast(message: String?, gravity: Int) {
   if (var0 != null) {
      showToast(var0, var1, var2);
   }
}

public fun Fragment?.toast(message: Int) {
   if (var0 != null) {
      toast$default(var0, ResourceUtils.getString(var1), 0, 2, null);
   }
}

@JvmOverloads
fun toast(var0: Fragment?, var1: java.lang.String?) {
   toast$default(var0, var1, 0, 2, null);
}

@JvmOverloads
public fun Fragment?.toast(message: String?, gravity: Int) {
   if (var0 != null) {
      showToast(var0.getContext(), var1, var2);
   }
}

@JvmSynthetic
fun `toast$default`(var0: Activity, var1: java.lang.String, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = 80;
   }

   toast(var0, var1, var2);
}

@JvmSynthetic
fun `toast$default`(var0: Context, var1: Int, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = 80;
   }

   toast(var0, var1, var2);
}

@JvmSynthetic
fun `toast$default`(var0: Context, var1: java.lang.String, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = 80;
   }

   toast(var0, var1, var2);
}

@JvmSynthetic
fun `toast$default`(var0: Fragment, var1: java.lang.String, var2: Int, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = 80;
   }

   toast(var0, var1, var2);
}

