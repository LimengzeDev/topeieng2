package com.tpln.module.home.view

import android.app.Activity

class PowerWarn {
   private final var isShow: Boolean


   public fun reset() {
      this.isShow = false;
   }

   public fun show(activity: Activity?) {
      if (!this.isShow) {
         var var2: Boolean;
         if (var1 != null && var1.isFinishing()) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            var2 = false;
            if (var1 != null) {
               var2 = false;
               if (var1.isDestroyed()) {
                  var2 = true;
               }
            }

            if (!var2) {
               this.isShow = true;
               if (var1 != null) {
                  new PowerWarnDialog(var1, <unrepresentable>.INSTANCE).show();
               }
            }
         }
      }
   }
}
