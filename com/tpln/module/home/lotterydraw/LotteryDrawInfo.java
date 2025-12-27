package com.tpln.module.home.lotterydraw

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class LotteryDrawInfo(rewardName: String?, alertStatus: String?, prizeName: String?, lotteryUrl: String?, addressUrl: String?) : Serializable {
   public final val addressUrl: String?
   public final var alertStatus: String?
      internal set
   public final val lotteryUrl: String?
   public final val prizeName: String?
   public final val rewardName: String?

   fun LotteryDrawInfo() {
      this(null, null, null, null, null, 31, null);
   }

   init {
      this.rewardName = var1;
      this.alertStatus = var2;
      this.prizeName = var3;
      this.lotteryUrl = var4;
      this.addressUrl = var5;
   }

   private fun isNeedAddressDialog(): Boolean {
      return Intrinsics.b(this.alertStatus, "2");
   }

   private fun isNeedLotteryDialog(): Boolean {
      return Intrinsics.b(this.alertStatus, "1");
   }

   public operator fun component1(): String? {
      return this.rewardName;
   }

   public operator fun component2(): String? {
      return this.alertStatus;
   }

   public operator fun component3(): String? {
      return this.prizeName;
   }

   public operator fun component4(): String? {
      return this.lotteryUrl;
   }

   public operator fun component5(): String? {
      return this.addressUrl;
   }

   public fun copy(rewardName: String?, alertStatus: String?, prizeName: String?, lotteryUrl: String?, addressUrl: String?): LotteryDrawInfo {
      return new LotteryDrawInfo(var1, var2, var3, var4, var5);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is LotteryDrawInfo) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.rewardName, var1.rewardName)) {
            return false;
         } else if (!Intrinsics.b(this.alertStatus, var1.alertStatus)) {
            return false;
         } else if (!Intrinsics.b(this.prizeName, var1.prizeName)) {
            return false;
         } else if (!Intrinsics.b(this.lotteryUrl, var1.lotteryUrl)) {
            return false;
         } else {
            return Intrinsics.b(this.addressUrl, var1.addressUrl);
         }
      }
   }

   public fun getLotteryDrawDialogType(): LotteryDrawDialogType {
      var var1: LotteryDrawDialogType;
      if (this.isNeedLotteryDialog()) {
         var1 = LotteryDrawDialogType.LOTTERY_DRAW_GO;
      } else if (this.isNeedAddressDialog()) {
         var1 = LotteryDrawDialogType.LOTTERY_DRAW_ADDRESS;
      } else {
         var1 = LotteryDrawDialogType.LOTTERY_DRAW_FINISHED;
      }

      return var1;
   }

   public fun getRewardTitle(): String {
      var var2: java.lang.String;
      try {
         var2 = this.rewardName;
      } catch (Exception var9) {
         return "";
      }

      var var1: Boolean;
      label54: {
         label53: {
            if (var2 != null) {
               try {
                  if (var2.length() != 0) {
                     break label53;
                  }
               } catch (Exception var8) {
                  return "";
               }
            }

            var1 = true;
            break label54;
         }

         var1 = false;
      }

      label70: {
         if (!var1) {
            try {
               if (StringsKt.P(this.rewardName, ";", false, 2, null)) {
                  break label70;
               }
            } catch (Exception var7) {
               return "";
            }
         }

         var var4: java.lang.String;
         try {
            var4 = this.rewardName;
         } catch (Exception var6) {
            return "";
         }

         var2 = var4;
         if (var4 == null) {
            var2 = "";
         }

         return var2;
      }

      try {
         return StringsKt.W0(this.rewardName, ";", null, 2, null);
      } catch (Exception var5) {
         return "";
      }
   }

   public override fun hashCode(): Int {
      var var5: Int = 0;
      var var1: Int;
      if (this.rewardName == null) {
         var1 = 0;
      } else {
         var1 = this.rewardName.hashCode();
      }

      var var2: Int;
      if (this.alertStatus == null) {
         var2 = 0;
      } else {
         var2 = this.alertStatus.hashCode();
      }

      var var3: Int;
      if (this.prizeName == null) {
         var3 = 0;
      } else {
         var3 = this.prizeName.hashCode();
      }

      var var4: Int;
      if (this.lotteryUrl == null) {
         var4 = 0;
      } else {
         var4 = this.lotteryUrl.hashCode();
      }

      if (this.addressUrl != null) {
         var5 = this.addressUrl.hashCode();
      }

      return (((var1 * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5;
   }

   public fun isNeedDialog(): Boolean {
      var var1: Boolean;
      if (!this.isNeedLotteryDialog() && !this.isNeedAddressDialog()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("LotteryDrawInfo(rewardName=");
      var1.append(this.rewardName);
      var1.append(", alertStatus=");
      var1.append(this.alertStatus);
      var1.append(", prizeName=");
      var1.append(this.prizeName);
      var1.append(", lotteryUrl=");
      var1.append(this.lotteryUrl);
      var1.append(", addressUrl=");
      var1.append(this.addressUrl);
      var1.append(')');
      return var1.toString();
   }
}
