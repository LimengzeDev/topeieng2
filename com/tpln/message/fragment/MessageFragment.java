package com.tpln.message.fragment

import android.view.View

class MessageFragment : CMMessageFragment {
   open public java.util.Map<Integer, View> _$_findViewCache;


   override fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.getView();
         if (var2 != null) {
            var2 = var2.findViewById(var1);
            if (var2 != null) {
               var4.put(var1, var2);
               return var2;
            }
         }

         var2 = null;
      }

      return var2;
   }
}
