package com.tpln.core.utils.download

import android.os.CountDownTimer
import kotlin.jvm.internal.Intrinsics

data class DownloadCountDownEntity(current: Long, total: Long, last: Long, countDownTimer: CountDownTimer?) {
   public final var countDownTimer: CountDownTimer?
      internal set
   public final var current: Long
      internal set
   public final var last: Long
      internal set
   public final var total: Long
      internal set

   fun DownloadCountDownEntity() {
      this(0L, 0L, 0L, null, 15, null);
   }

   init {
      this.current = var1;
      this.total = var3;
      this.last = var5;
      this.countDownTimer = var7;
   }

   public operator fun component1(): Long {
      return this.current;
   }

   public operator fun component2(): Long {
      return this.total;
   }

   public operator fun component3(): Long {
      return this.last;
   }

   public operator fun component4(): CountDownTimer? {
      return this.countDownTimer;
   }

   public fun copy(current: Long, total: Long, last: Long, countDownTimer: CountDownTimer?): DownloadCountDownEntity {
      return new DownloadCountDownEntity(var1, var3, var5, var7);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DownloadCountDownEntity) {
         return false;
      } else {
         var1 = var1;
         if (this.current != var1.current) {
            return false;
         } else if (this.total != var1.total) {
            return false;
         } else if (this.last != var1.last) {
            return false;
         } else {
            return Intrinsics.b(this.countDownTimer, var1.countDownTimer);
         }
      }
   }

   public override fun hashCode(): Int {
      var var3: Int = c.a(this.current);
      var var2: Int = c.a(this.total);
      var var4: Int = c.a(this.last);
      var var1: Int;
      if (this.countDownTimer == null) {
         var1 = 0;
      } else {
         var1 = this.countDownTimer.hashCode();
      }

      return ((var3 * 31 + var2) * 31 + var4) * 31 + var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadCountDownEntity(current=");
      var1.append(this.current);
      var1.append(", total=");
      var1.append(this.total);
      var1.append(", last=");
      var1.append(this.last);
      var1.append(", countDownTimer=");
      var1.append(this.countDownTimer);
      var1.append(')');
      return var1.toString();
   }
}
