package com.tpln.core.base.constants

enum class PluginEnterPath {
   @JvmStatic
   AUDIOVISUAL,
   @JvmStatic
   DUB,
   @JvmStatic
   ENSPRINT,
   @JvmStatic
   ETP,
   @JvmStatic
   GRINDINGEARS,
   @JvmStatic
   GROWTHPARADISE,
   @JvmStatic
   GROWTHPARADISESEA,
   @JvmStatic
   GROWTHSPACE;
   @JvmStatic
   private PluginEnterPath[] $VALUES = $values();

   public abstract var enterActivityPath: String
      internal final set
   public abstract var packageName: String
      internal final set


   class AUDIOVISUAL : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun AUDIOVISUAL(var1: java.lang.String, var2: Int) {
      }
   }

   class DUB : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun DUB(var1: java.lang.String, var2: Int) {
      }
   }

   class ENSPRINT : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun ENSPRINT(var1: java.lang.String, var2: Int) {
      }
   }

   class ETP : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun ETP(var1: java.lang.String, var2: Int) {
      }
   }

   class GRINDINGEARS : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun GRINDINGEARS(var1: java.lang.String, var2: Int) {
      }
   }

   class GROWTHPARADISE : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun GROWTHPARADISE(var1: java.lang.String, var2: Int) {
      }
   }

   class GROWTHPARADISESEA : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun GROWTHPARADISESEA(var1: java.lang.String, var2: Int) {
      }
   }

   class GROWTHSPACE : PluginEnterPath {
      public open var enterActivityPath: String
         internal final set
      public open var packageName: String
         internal final set

      fun GROWTHSPACE(var1: java.lang.String, var2: Int) {
      }
   }
}
