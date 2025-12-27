package com.tpln.network.entity

import kotlin.jvm.internal.Intrinsics

sealed class Result<T> protected constructor() {
   object Cancel private constructor() : Result() {
      @JvmStatic
      public Result.Cancel INSTANCE = new Result.Cancel();

   }

   data class Error<T>(exception: Throwable?, message: String?, data: Any?, code: Long) : Result() {
      public final val code: Long
      public final val data: Any?
      public final val exception: Throwable?
      public final val message: String?

      init {
         this.exception = var1;
         this.message = var2;
         this.data = (T)var3;
         this.code = var4;
      }

      public operator fun component1(): Throwable? {
         return this.exception;
      }

      public operator fun component2(): String? {
         return this.message;
      }

      public operator fun component3(): Any? {
         return this.data;
      }

      public operator fun component4(): Long {
         return this.code;
      }

      public fun copy(exception: Throwable?, message: String?, data: Any?, code: Long): com.tpln.network.entity.Result.Error<Any> {
         return new Result.Error<>(var1, var2, (T)var3, var4);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === var1) {
            return true;
         } else if (var1 !is Result.Error) {
            return false;
         } else {
            var1 = var1;
            if (!Intrinsics.b(this.exception, var1.exception)) {
               return false;
            } else if (!Intrinsics.b(this.message, var1.message)) {
               return false;
            } else if (!Intrinsics.b(this.data, var1.data)) {
               return false;
            } else {
               return this.code == var1.code;
            }
         }
      }

      public override fun hashCode(): Int {
         var var3: Int = 0;
         var var1: Int;
         if (this.exception == null) {
            var1 = 0;
         } else {
            var1 = this.exception.hashCode();
         }

         var var2: Int;
         if (this.message == null) {
            var2 = 0;
         } else {
            var2 = this.message.hashCode();
         }

         if (this.data != null) {
            var3 = this.data.hashCode();
         }

         return ((var1 * 31 + var2) * 31 + var3) * 31 + c.a(this.code);
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("Error(exception=");
         var1.append(this.exception);
         var1.append(", message=");
         var1.append(this.message);
         var1.append(", data=");
         var1.append(this.data);
         var1.append(", code=");
         var1.append(this.code);
         var1.append(')');
         return var1.toString();
      }
   }

   data class Loading(showLoading: Int?, isShowDialog: Boolean) : Result() {
      public final val isShowDialog: Boolean
      public final val showLoading: Int?

      fun Loading() {
         this(null, false, 3, null);
      }

      init {
         this.showLoading = var1;
         this.isShowDialog = var2;
      }

      public operator fun component1(): Int? {
         return this.showLoading;
      }

      public operator fun component2(): Boolean {
         return this.isShowDialog;
      }

      public fun copy(showLoading: Int?, isShowDialog: Boolean): com.tpln.network.entity.Result.Loading {
         return new Result.Loading(var1, var2);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === var1) {
            return true;
         } else if (var1 !is Result.Loading) {
            return false;
         } else {
            var1 = var1;
            if (!Intrinsics.b(this.showLoading, var1.showLoading)) {
               return false;
            } else {
               return this.isShowDialog == var1.isShowDialog;
            }
         }
      }

      public override fun hashCode(): Int {
         var var1: Int;
         if (this.showLoading == null) {
            var1 = 0;
         } else {
            var1 = this.showLoading.hashCode();
         }

         var var2: Byte = this.isShowDialog;
         if (this.isShowDialog != 0) {
            var2 = 1;
         }

         return var1 * 31 + var2;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("Loading(showLoading=");
         var1.append(this.showLoading);
         var1.append(", isShowDialog=");
         var1.append(this.isShowDialog);
         var1.append(')');
         return var1.toString();
      }
   }

   data class NoData(text: Int?, drawable: Int?, message: String?) : Result() {
      public final var drawable: Int?
         internal set
      public final val message: String?
      public final var text: Int?
         internal set

      fun NoData() {
         this(null, null, null, 7, null);
      }

      init {
         this.text = var1;
         this.drawable = var2;
         this.message = var3;
      }

      public operator fun component1(): Int? {
         return this.text;
      }

      public operator fun component2(): Int? {
         return this.drawable;
      }

      public operator fun component3(): String? {
         return this.message;
      }

      public fun copy(text: Int?, drawable: Int?, message: String?): com.tpln.network.entity.Result.NoData {
         return new Result.NoData(var1, var2, var3);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === var1) {
            return true;
         } else if (var1 !is Result.NoData) {
            return false;
         } else {
            var1 = var1;
            if (!Intrinsics.b(this.text, var1.text)) {
               return false;
            } else if (!Intrinsics.b(this.drawable, var1.drawable)) {
               return false;
            } else {
               return Intrinsics.b(this.message, var1.message);
            }
         }
      }

      public override fun hashCode(): Int {
         var var3: Int = 0;
         var var1: Int;
         if (this.text == null) {
            var1 = 0;
         } else {
            var1 = this.text.hashCode();
         }

         var var2: Int;
         if (this.drawable == null) {
            var2 = 0;
         } else {
            var2 = this.drawable.hashCode();
         }

         if (this.message != null) {
            var3 = this.message.hashCode();
         }

         return (var1 * 31 + var2) * 31 + var3;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("NoData(text=");
         var1.append(this.text);
         var1.append(", drawable=");
         var1.append(this.drawable);
         var1.append(", message=");
         var1.append(this.message);
         var1.append(')');
         return var1.toString();
      }
   }

   data class NoNet(isShowDialog: Boolean) : Result() {
      public final val isShowDialog: Boolean

      fun NoNet() {
         this(false, 1, null);
      }

      init {
         this.isShowDialog = var1;
      }

      public operator fun component1(): Boolean {
         return this.isShowDialog;
      }

      public fun copy(isShowDialog: Boolean): com.tpln.network.entity.Result.NoNet {
         return new Result.NoNet(var1);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === var1) {
            return true;
         } else if (var1 !is Result.NoNet) {
            return false;
         } else {
            return this.isShowDialog == (var1 as Result.NoNet).isShowDialog;
         }
      }

      public override fun hashCode(): Int {
         var var1: Byte = this.isShowDialog;
         if (this.isShowDialog != 0) {
            var1 = 1;
         }

         return var1;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("NoNet(isShowDialog=");
         var1.append(this.isShowDialog);
         var1.append(')');
         return var1.toString();
      }
   }

   data class Success<T>(data: Any?, message: String?) : Result() {
      public final val data: Any?
      public final var isDismissLoading: Boolean
         internal set
      public final val message: String?

      fun Success() {
         this(null, null, 3, null);
      }

      init {
         this.data = (T)var1;
         this.message = var2;
         this.isDismissLoading = true;
      }

      public operator fun component1(): Any? {
         return this.data;
      }

      public operator fun component2(): String? {
         return this.message;
      }

      public fun copy(data: Any?, message: String?): com.tpln.network.entity.Result.Success<Any> {
         return new Result.Success<>((T)var1, var2);
      }

      public override operator fun equals(other: Any?): Boolean {
         if (this === var1) {
            return true;
         } else if (var1 !is Result.Success) {
            return false;
         } else {
            var1 = var1;
            if (!Intrinsics.b(this.data, var1.data)) {
               return false;
            } else {
               return Intrinsics.b(this.message, var1.message);
            }
         }
      }

      public override fun hashCode(): Int {
         var var2: Int = 0;
         var var1: Int;
         if (this.data == null) {
            var1 = 0;
         } else {
            var1 = this.data.hashCode();
         }

         if (this.message != null) {
            var2 = this.message.hashCode();
         }

         return var1 * 31 + var2;
      }

      public override fun toString(): String {
         var var1: StringBuilder = new StringBuilder();
         var1.append("Success(data=");
         var1.append(this.data);
         var1.append(", message=");
         var1.append(this.message);
         var1.append(')');
         return var1.toString();
      }
   }
}
