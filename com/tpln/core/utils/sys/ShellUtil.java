package com.tpln.core.utils.sys

import kotlin.jvm.internal.Intrinsics

object ShellUtil private constructor() {
   @JvmStatic
   public ShellUtil INSTANCE = new ShellUtil();

   private final val LINE_SEP: String = System.getProperty("line.separator")


   public fun execCmd(command: String, isRooted: Boolean): CommandResult {
      Intrinsics.g(var1, "command");
      return this.execCmd(new java.lang.String[]{var1}, var2, true);
   }

   public fun execCmd(command: String, isRooted: Boolean, isNeedResultMsg: Boolean): CommandResult {
      Intrinsics.g(var1, "command");
      return this.execCmd(new java.lang.String[]{var1}, var2, var3);
   }

   public fun execCmd(commands: List<String?>?, isRooted: Boolean): CommandResult {
      var var4: Array<java.lang.String>;
      if (var1 != null) {
         var var3: Array<Any> = var1.toArray(new java.lang.String[0]);
         Intrinsics.e(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var4 = var3 as java.lang.String[];
      } else {
         var4 = null;
      }

      return this.execCmd(var4, var2, true);
   }

   public fun execCmd(commands: List<String?>?, isRooted: Boolean, isNeedResultMsg: Boolean): CommandResult {
      var var5: Array<java.lang.String>;
      if (var1 != null) {
         var var4: Array<Any> = var1.toArray(new java.lang.String[0]);
         Intrinsics.e(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var5 = var4 as java.lang.String[];
      } else {
         var5 = null;
      }

      return this.execCmd(var5, var2, var3);
   }

   public fun execCmd(commands: Array<String?>?, isRooted: Boolean): CommandResult {
      return this.execCmd(var1, var2, true);
   }

   public fun execCmd(commands: Array<String?>?, isRooted: Boolean, isNeedResultMsg: Boolean): CommandResult {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: ldc ""
      // 002: astore 14
      // 004: bipush -1
      // 005: istore 4
      // 007: aload 1
      // 008: ifnull 3d1
      // 00b: aload 1
      // 00c: arraylength
      // 00d: ifne 016
      // 010: bipush 1
      // 011: istore 5
      // 013: goto 019
      // 016: bipush 0
      // 017: istore 5
      // 019: iload 5
      // 01b: ifeq 021
      // 01e: goto 3d1
      // 021: aconst_null
      // 022: astore 12
      // 024: aconst_null
      // 025: astore 7
      // 027: aconst_null
      // 028: astore 8
      // 02a: invokestatic java/lang/Runtime.getRuntime ()Ljava/lang/Runtime;
      // 02d: astore 9
      // 02f: iload 2
      // 030: ifeq 03a
      // 033: ldc "su"
      // 035: astore 6
      // 037: goto 03e
      // 03a: ldc "sh"
      // 03c: astore 6
      // 03e: aload 9
      // 040: aload 6
      // 042: invokevirtual java/lang/Runtime.exec (Ljava/lang/String;)Ljava/lang/Process;
      // 045: astore 9
      // 047: new java/io/DataOutputStream
      // 04a: astore 6
      // 04c: aload 6
      // 04e: aload 9
      // 050: invokevirtual java/lang/Process.getOutputStream ()Ljava/io/OutputStream;
      // 053: invokespecial java/io/DataOutputStream.<init> (Ljava/io/OutputStream;)V
      // 056: iload 4
      // 058: istore 5
      // 05a: aload 1
      // 05b: invokestatic kotlin/jvm/internal/ArrayIteratorKt.a ([Ljava/lang/Object;)Ljava/util/Iterator;
      // 05e: astore 1
      // 05f: iload 4
      // 061: istore 5
      // 063: aload 1
      // 064: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 069: ifeq 0bc
      // 06c: iload 4
      // 06e: istore 5
      // 070: aload 1
      // 071: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 076: checkcast java/lang/String
      // 079: astore 7
      // 07b: aload 7
      // 07d: ifnull 05f
      // 080: iload 4
      // 082: istore 5
      // 084: aload 7
      // 086: getstatic kotlin/text/Charsets.b Ljava/nio/charset/Charset;
      // 089: invokevirtual java/lang/String.getBytes (Ljava/nio/charset/Charset;)[B
      // 08c: astore 7
      // 08e: iload 4
      // 090: istore 5
      // 092: aload 7
      // 094: ldc "this as java.lang.String).getBytes(charset)"
      // 096: invokestatic kotlin/jvm/internal/Intrinsics.f (Ljava/lang/Object;Ljava/lang/String;)V
      // 099: iload 4
      // 09b: istore 5
      // 09d: aload 6
      // 09f: aload 7
      // 0a1: invokevirtual java/io/DataOutputStream.write ([B)V
      // 0a4: iload 4
      // 0a6: istore 5
      // 0a8: aload 6
      // 0aa: getstatic com/tpln/core/utils/sys/ShellUtil.LINE_SEP Ljava/lang/String;
      // 0ad: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 0b0: iload 4
      // 0b2: istore 5
      // 0b4: aload 6
      // 0b6: invokevirtual java/io/DataOutputStream.flush ()V
      // 0b9: goto 05f
      // 0bc: iload 4
      // 0be: istore 5
      // 0c0: new java/lang/StringBuilder
      // 0c3: astore 1
      // 0c4: iload 4
      // 0c6: istore 5
      // 0c8: aload 1
      // 0c9: invokespecial java/lang/StringBuilder.<init> ()V
      // 0cc: iload 4
      // 0ce: istore 5
      // 0d0: aload 1
      // 0d1: ldc "exit"
      // 0d3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d6: pop
      // 0d7: iload 4
      // 0d9: istore 5
      // 0db: aload 1
      // 0dc: getstatic com/tpln/core/utils/sys/ShellUtil.LINE_SEP Ljava/lang/String;
      // 0df: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e2: pop
      // 0e3: iload 4
      // 0e5: istore 5
      // 0e7: aload 6
      // 0e9: aload 1
      // 0ea: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ed: invokevirtual java/io/DataOutputStream.writeBytes (Ljava/lang/String;)V
      // 0f0: iload 4
      // 0f2: istore 5
      // 0f4: aload 6
      // 0f6: invokevirtual java/io/DataOutputStream.flush ()V
      // 0f9: iload 4
      // 0fb: istore 5
      // 0fd: aload 9
      // 0ff: invokevirtual java/lang/Process.waitFor ()I
      // 102: istore 4
      // 104: iload 3
      // 105: ifeq 226
      // 108: iload 4
      // 10a: istore 5
      // 10c: new java/lang/StringBuilder
      // 10f: astore 7
      // 111: iload 4
      // 113: istore 5
      // 115: aload 7
      // 117: invokespecial java/lang/StringBuilder.<init> ()V
      // 11a: new java/lang/StringBuilder
      // 11d: astore 12
      // 11f: aload 12
      // 121: invokespecial java/lang/StringBuilder.<init> ()V
      // 124: new java/io/BufferedReader
      // 127: astore 8
      // 129: new java/io/InputStreamReader
      // 12c: astore 1
      // 12d: aload 1
      // 12e: aload 9
      // 130: invokevirtual java/lang/Process.getInputStream ()Ljava/io/InputStream;
      // 133: ldc "UTF-8"
      // 135: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/lang/String;)V
      // 138: aload 8
      // 13a: aload 1
      // 13b: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 13e: new java/io/BufferedReader
      // 141: astore 10
      // 143: new java/io/InputStreamReader
      // 146: astore 1
      // 147: aload 1
      // 148: aload 9
      // 14a: invokevirtual java/lang/Process.getErrorStream ()Ljava/io/InputStream;
      // 14d: ldc "UTF-8"
      // 14f: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/lang/String;)V
      // 152: aload 10
      // 154: aload 1
      // 155: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 158: aload 8
      // 15a: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 15d: astore 1
      // 15e: aload 1
      // 15f: ifnull 186
      // 162: aload 7
      // 164: aload 1
      // 165: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 168: pop
      // 169: aload 8
      // 16b: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 16e: astore 1
      // 16f: aload 1
      // 170: ifnull 186
      // 173: aload 7
      // 175: getstatic com/tpln/core/utils/sys/ShellUtil.LINE_SEP Ljava/lang/String;
      // 178: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17b: pop
      // 17c: aload 7
      // 17e: aload 1
      // 17f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 182: pop
      // 183: goto 169
      // 186: aload 10
      // 188: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 18b: astore 1
      // 18c: aload 1
      // 18d: ifnull 1b4
      // 190: aload 12
      // 192: aload 1
      // 193: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 196: pop
      // 197: aload 10
      // 199: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 19c: astore 1
      // 19d: aload 1
      // 19e: ifnull 1b4
      // 1a1: aload 12
      // 1a3: getstatic com/tpln/core/utils/sys/ShellUtil.LINE_SEP Ljava/lang/String;
      // 1a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a9: pop
      // 1aa: aload 12
      // 1ac: aload 1
      // 1ad: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1b0: pop
      // 1b1: goto 197
      // 1b4: aload 12
      // 1b6: astore 1
      // 1b7: goto 22e
      // 1ba: astore 1
      // 1bb: aload 10
      // 1bd: astore 7
      // 1bf: goto 28f
      // 1c2: astore 1
      // 1c3: aload 8
      // 1c5: astore 11
      // 1c7: aload 10
      // 1c9: astore 8
      // 1cb: goto 1eb
      // 1ce: astore 1
      // 1cf: aconst_null
      // 1d0: astore 7
      // 1d2: goto 28f
      // 1d5: astore 1
      // 1d6: aconst_null
      // 1d7: astore 10
      // 1d9: aload 8
      // 1db: astore 11
      // 1dd: aload 10
      // 1df: astore 8
      // 1e1: goto 1eb
      // 1e4: astore 1
      // 1e5: aconst_null
      // 1e6: astore 11
      // 1e8: aconst_null
      // 1e9: astore 8
      // 1eb: aload 7
      // 1ed: astore 13
      // 1ef: aload 1
      // 1f0: astore 10
      // 1f2: aload 12
      // 1f4: astore 1
      // 1f5: aload 11
      // 1f7: astore 7
      // 1f9: aload 9
      // 1fb: astore 11
      // 1fd: aload 13
      // 1ff: astore 9
      // 201: goto 2ea
      // 204: astore 11
      // 206: aconst_null
      // 207: astore 1
      // 208: aconst_null
      // 209: astore 10
      // 20b: aload 10
      // 20d: astore 8
      // 20f: aload 7
      // 211: astore 12
      // 213: aload 10
      // 215: astore 7
      // 217: aload 11
      // 219: astore 10
      // 21b: aload 9
      // 21d: astore 11
      // 21f: aload 12
      // 221: astore 9
      // 223: goto 2ea
      // 226: aconst_null
      // 227: astore 7
      // 229: aconst_null
      // 22a: astore 1
      // 22b: aload 1
      // 22c: astore 10
      // 22e: aload 6
      // 230: invokevirtual java/io/DataOutputStream.close ()V
      // 233: goto 23d
      // 236: astore 6
      // 238: aload 6
      // 23a: invokevirtual java/io/IOException.printStackTrace ()V
      // 23d: aload 8
      // 23f: ifnull 251
      // 242: aload 8
      // 244: invokevirtual java/io/BufferedReader.close ()V
      // 247: goto 251
      // 24a: astore 6
      // 24c: aload 6
      // 24e: invokevirtual java/io/IOException.printStackTrace ()V
      // 251: aload 10
      // 253: ifnull 265
      // 256: aload 10
      // 258: invokevirtual java/io/BufferedReader.close ()V
      // 25b: goto 265
      // 25e: astore 6
      // 260: aload 6
      // 262: invokevirtual java/io/IOException.printStackTrace ()V
      // 265: iload 4
      // 267: istore 5
      // 269: aload 7
      // 26b: astore 8
      // 26d: aload 1
      // 26e: astore 6
      // 270: aload 9
      // 272: ifnull 340
      // 275: aload 9
      // 277: invokevirtual java/lang/Process.destroy ()V
      // 27a: iload 4
      // 27c: istore 5
      // 27e: aload 7
      // 280: astore 8
      // 282: aload 1
      // 283: astore 6
      // 285: goto 340
      // 288: astore 1
      // 289: aconst_null
      // 28a: astore 8
      // 28c: aconst_null
      // 28d: astore 7
      // 28f: aload 8
      // 291: astore 10
      // 293: aload 7
      // 295: astore 8
      // 297: goto 389
      // 29a: astore 10
      // 29c: aconst_null
      // 29d: astore 12
      // 29f: aconst_null
      // 2a0: astore 1
      // 2a1: aload 1
      // 2a2: astore 7
      // 2a4: aload 7
      // 2a6: astore 8
      // 2a8: iload 5
      // 2aa: istore 4
      // 2ac: aload 9
      // 2ae: astore 11
      // 2b0: aload 12
      // 2b2: astore 9
      // 2b4: goto 2ea
      // 2b7: astore 1
      // 2b8: goto 2c8
      // 2bb: astore 10
      // 2bd: aload 9
      // 2bf: astore 11
      // 2c1: goto 2da
      // 2c4: astore 1
      // 2c5: aconst_null
      // 2c6: astore 9
      // 2c8: aconst_null
      // 2c9: astore 10
      // 2cb: aconst_null
      // 2cc: astore 8
      // 2ce: aload 7
      // 2d0: astore 6
      // 2d2: goto 389
      // 2d5: astore 10
      // 2d7: aconst_null
      // 2d8: astore 11
      // 2da: aconst_null
      // 2db: astore 9
      // 2dd: aconst_null
      // 2de: astore 1
      // 2df: aconst_null
      // 2e0: astore 7
      // 2e2: aload 7
      // 2e4: astore 8
      // 2e6: aload 12
      // 2e8: astore 6
      // 2ea: aload 10
      // 2ec: invokevirtual java/lang/Exception.printStackTrace ()V
      // 2ef: aload 6
      // 2f1: ifnull 303
      // 2f4: aload 6
      // 2f6: invokevirtual java/io/DataOutputStream.close ()V
      // 2f9: goto 303
      // 2fc: astore 6
      // 2fe: aload 6
      // 300: invokevirtual java/io/IOException.printStackTrace ()V
      // 303: aload 7
      // 305: ifnull 317
      // 308: aload 7
      // 30a: invokevirtual java/io/BufferedReader.close ()V
      // 30d: goto 317
      // 310: astore 6
      // 312: aload 6
      // 314: invokevirtual java/io/IOException.printStackTrace ()V
      // 317: aload 8
      // 319: ifnull 32b
      // 31c: aload 8
      // 31e: invokevirtual java/io/BufferedReader.close ()V
      // 321: goto 32b
      // 324: astore 6
      // 326: aload 6
      // 328: invokevirtual java/io/IOException.printStackTrace ()V
      // 32b: aload 11
      // 32d: ifnull 335
      // 330: aload 11
      // 332: invokevirtual java/lang/Process.destroy ()V
      // 335: aload 9
      // 337: astore 8
      // 339: aload 1
      // 33a: astore 6
      // 33c: iload 4
      // 33e: istore 5
      // 340: aload 8
      // 342: ifnull 354
      // 345: aload 8
      // 347: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 34a: astore 7
      // 34c: aload 7
      // 34e: astore 1
      // 34f: aload 7
      // 351: ifnonnull 357
      // 354: ldc ""
      // 356: astore 1
      // 357: aload 14
      // 359: astore 7
      // 35b: aload 6
      // 35d: ifnull 373
      // 360: aload 6
      // 362: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 365: astore 7
      // 367: aload 7
      // 369: ifnonnull 373
      // 36c: aload 14
      // 36e: astore 7
      // 370: goto 373
      // 373: new com/tpln/core/utils/sys/CommandResult
      // 376: dup
      // 377: iload 5
      // 379: aload 1
      // 37a: aload 7
      // 37c: invokespecial com/tpln/core/utils/sys/CommandResult.<init> (ILjava/lang/String;Ljava/lang/String;)V
      // 37f: areturn
      // 380: astore 1
      // 381: aload 11
      // 383: astore 9
      // 385: aload 7
      // 387: astore 10
      // 389: aload 6
      // 38b: ifnull 39d
      // 38e: aload 6
      // 390: invokevirtual java/io/DataOutputStream.close ()V
      // 393: goto 39d
      // 396: astore 6
      // 398: aload 6
      // 39a: invokevirtual java/io/IOException.printStackTrace ()V
      // 39d: aload 10
      // 39f: ifnull 3b1
      // 3a2: aload 10
      // 3a4: invokevirtual java/io/BufferedReader.close ()V
      // 3a7: goto 3b1
      // 3aa: astore 6
      // 3ac: aload 6
      // 3ae: invokevirtual java/io/IOException.printStackTrace ()V
      // 3b1: aload 8
      // 3b3: ifnull 3c5
      // 3b6: aload 8
      // 3b8: invokevirtual java/io/BufferedReader.close ()V
      // 3bb: goto 3c5
      // 3be: astore 6
      // 3c0: aload 6
      // 3c2: invokevirtual java/io/IOException.printStackTrace ()V
      // 3c5: aload 9
      // 3c7: ifnull 3cf
      // 3ca: aload 9
      // 3cc: invokevirtual java/lang/Process.destroy ()V
      // 3cf: aload 1
      // 3d0: athrow
      // 3d1: new com/tpln/core/utils/sys/CommandResult
      // 3d4: dup
      // 3d5: bipush -1
      // 3d6: ldc ""
      // 3d8: ldc ""
      // 3da: invokespecial com/tpln/core/utils/sys/CommandResult.<init> (ILjava/lang/String;Ljava/lang/String;)V
      // 3dd: areturn
   }
}
