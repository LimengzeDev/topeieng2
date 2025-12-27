package com.tpln.core.utils

import android.media.AudioRecord
import android.os.Process
import kotlin.jvm.internal.Intrinsics

public fun hasAudioRecordPermission(): Boolean {
   var var0: Boolean = true;

   var var8: AudioRecord;
   label62: {
      label64: {
         var var3: AudioRecord;
         label56: {
            try {
               Process.setThreadPriority(-19);
               var8 = new AudioRecord(1, 16000, 2, 2, 8192);
            } catch (IllegalArgumentException var6) {
               var8 = null;
               break label64;
            } catch (IllegalStateException var7) {
               var1 = var7;
               var3 = null;
               break label56;
            }

            try {
               var8.startRecording();
               if (var8.read(new byte[8192], 0, 8192) <= 0) {
                  var8.stop();
                  var8.release();
                  return false;
               }
               break label62;
            } catch (IllegalArgumentException var4) {
               break label64;
            } catch (IllegalStateException var5) {
               var3 = var8;
               var1 = var5;
            }
         }

         if (var3 == null || var3.getRecordingState() != 3) {
            var0 = false;
         }

         if (var0) {
            var3.stop();
         }

         if (var3 != null) {
            var3.release();
         }

         var1.printStackTrace();
         return false;
      }

      if (var8 != null) {
         var8.stop();
      }

      if (var8 != null) {
         var8.release();
      }

      return false;
   }

   var8.stop();
   var8.release();
   return true;
}

public fun isPermissionRequestSuccess(grantResults: IntArray): Boolean {
   Intrinsics.g(var0, "grantResults");
   var var1: Int = var0.length;
   var var2: Boolean = true;
   var var3: Boolean;
   if (var1 == 0) {
      var3 = true;
   } else {
      var3 = false;
   }

   if (!(var3 xor true) || var0[0] != 0) {
      var2 = false;
   }

   return var2;
}

