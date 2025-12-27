package com.tpln.deepread.utilsremote

class SynObserver {
   @JvmStatic
   public SynObserver.Companion Companion = new SynObserver.Companion(null);

   private final val map: MutableMap<Any, com.tpln.deepread.utilsremote.SynObserver.OnSynController?>


   public fun registerSynController(type: Any, controller: com.tpln.deepread.utilsremote.SynObserver.OnSynController?) {
   }

   public fun synEvent(action: Int, o: Any?, vararg type: Any?) {
   }

   public fun unRegisterSynController(type: Any?) {
   }

   companion object Companion private constructor() {
      public final val instance: SynObserver
         public final get() {
            return null;
         }


   }

   private object Holder private constructor() {
      @JvmStatic
      public SynObserver.Holder INSTANCE = new SynObserver.Holder();

      public final var instance: SynObserver = new SynObserver()
         internal set

   }

   interface OnSynController {
      public abstract fun synEvent(action: Int, o: Any?) {
      }
   }
}
