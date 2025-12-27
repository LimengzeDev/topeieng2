package com.tpln.enbook.base.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tpln.core.utils.L;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class FormatBookUtil {
   public static LinkedHashMap FormatBook(
      List<HashMap<String, String>> param0, ArrayList<String> param1, List<Map<String, Object>> param2, boolean param3, String param4, String param5
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ifnull 008
      // 004: aload 1
      // 005: invokevirtual java/util/ArrayList.clear ()V
      // 008: new java/io/FileInputStream
      // 00b: astore 9
      // 00d: aload 9
      // 00f: aload 4
      // 011: invokespecial java/io/FileInputStream.<init> (Ljava/lang/String;)V
      // 014: aload 0
      // 015: ifnull 039
      // 018: aload 0
      // 019: invokeinterface java/util/List.size ()I 1
      // 01e: ifle 039
      // 021: aload 0
      // 022: invokeinterface java/util/List.clear ()V 1
      // 027: aload 0
      // 028: astore 12
      // 02a: goto 042
      // 02d: astore 4
      // 02f: aload 9
      // 031: astore 2
      // 032: aconst_null
      // 033: astore 0
      // 034: aconst_null
      // 035: astore 1
      // 036: goto 82a
      // 039: new java/util/ArrayList
      // 03c: dup
      // 03d: invokespecial java/util/ArrayList.<init> ()V
      // 040: astore 12
      // 042: aload 2
      // 043: ifnull 05b
      // 046: aload 2
      // 047: invokeinterface java/util/List.size ()I 1
      // 04c: ifle 05b
      // 04f: aload 2
      // 050: invokeinterface java/util/List.clear ()V 1
      // 055: aload 2
      // 056: astore 11
      // 058: goto 064
      // 05b: new java/util/ArrayList
      // 05e: dup
      // 05f: invokespecial java/util/ArrayList.<init> ()V
      // 062: astore 11
      // 064: new java/io/BufferedReader
      // 067: astore 0
      // 068: new java/io/InputStreamReader
      // 06b: astore 2
      // 06c: aload 2
      // 06d: aload 9
      // 06f: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
      // 072: aload 0
      // 073: aload 2
      // 074: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 077: ldc "#%title%#"
      // 079: astore 16
      // 07b: ldc "##%subtitle%"
      // 07d: astore 18
      // 07f: ldc "#######"
      // 081: astore 17
      // 083: ldc "        "
      // 085: astore 4
      // 087: iload 3
      // 088: ifeq 08f
      // 08b: ldc ""
      // 08d: astore 4
      // 08f: aload 9
      // 091: astore 15
      // 093: aload 0
      // 094: astore 10
      // 096: aload 9
      // 098: astore 14
      // 09a: aload 0
      // 09b: astore 13
      // 09d: aload 4
      // 09f: invokevirtual java/lang/String.length ()I
      // 0a2: istore 6
      // 0a4: bipush 1
      // 0a5: istore 8
      // 0a7: bipush 0
      // 0a8: istore 7
      // 0aa: aload 9
      // 0ac: astore 2
      // 0ad: aload 2
      // 0ae: astore 15
      // 0b0: aload 0
      // 0b1: astore 10
      // 0b3: aload 2
      // 0b4: astore 14
      // 0b6: aload 0
      // 0b7: astore 13
      // 0b9: aload 0
      // 0ba: invokevirtual java/io/BufferedReader.ready ()Z
      // 0bd: istore 3
      // 0be: ldc "Title"
      // 0c0: astore 20
      // 0c2: ldc "sentenceNum"
      // 0c4: astore 15
      // 0c6: ldc "1"
      // 0c8: astore 19
      // 0ca: aload 11
      // 0cc: astore 9
      // 0ce: iload 3
      // 0cf: ifeq 36c
      // 0d2: aload 0
      // 0d3: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 0d6: astore 11
      // 0d8: aload 11
      // 0da: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0dd: istore 3
      // 0de: aload 11
      // 0e0: astore 10
      // 0e2: iload 3
      // 0e3: ifne 0f9
      // 0e6: aload 11
      // 0e8: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0eb: astore 10
      // 0ed: goto 0f9
      // 0f0: astore 1
      // 0f1: goto 854
      // 0f4: astore 4
      // 0f6: goto 034
      // 0f9: aload 10
      // 0fb: ifnonnull 101
      // 0fe: goto 36c
      // 101: aload 10
      // 103: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 106: ifeq 10c
      // 109: goto 27f
      // 10c: aload 10
      // 10e: aload 16
      // 110: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 113: istore 3
      // 114: iload 3
      // 115: ifeq 16a
      // 118: aload 10
      // 11a: bipush 9
      // 11c: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 11f: astore 10
      // 121: new java/util/HashMap
      // 124: astore 11
      // 126: aload 11
      // 128: invokespecial java/util/HashMap.<init> ()V
      // 12b: aload 11
      // 12d: ldc "text"
      // 12f: aload 10
      // 131: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 134: pop
      // 135: aload 11
      // 137: ldc "image"
      // 139: aconst_null
      // 13a: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 13d: pop
      // 13e: aload 11
      // 140: ldc "isNewParagraph"
      // 142: ldc "1"
      // 144: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 147: pop
      // 148: aload 11
      // 14a: ldc "sentenceStartIndex"
      // 14c: ldc "0"
      // 14e: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 151: pop
      // 152: aload 11
      // 154: ldc "isTitle"
      // 156: ldc "Title"
      // 158: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 15b: pop
      // 15c: aload 1
      // 15d: ifnull 167
      // 160: aload 1
      // 161: aload 10
      // 163: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 166: pop
      // 167: goto 27f
      // 16a: aload 10
      // 16c: aload 18
      // 16e: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 171: ifeq 208
      // 174: aload 10
      // 176: bipush 12
      // 178: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 17b: astore 13
      // 17d: aload 13
      // 17f: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 182: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 185: ifeq 18b
      // 188: goto 109
      // 18b: new java/util/HashMap
      // 18e: astore 11
      // 190: aload 11
      // 192: invokespecial java/util/HashMap.<init> ()V
      // 195: aload 11
      // 197: ldc "text"
      // 199: aload 13
      // 19b: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 19e: pop
      // 19f: aload 11
      // 1a1: ldc "image"
      // 1a3: aconst_null
      // 1a4: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1a7: pop
      // 1a8: aload 11
      // 1aa: ldc "isTitle"
      // 1ac: ldc "SubTitle"
      // 1ae: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1b1: pop
      // 1b2: aload 11
      // 1b4: ldc "isNewParagraph"
      // 1b6: ldc "1"
      // 1b8: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1bb: pop
      // 1bc: aload 11
      // 1be: ldc "sentenceStartIndex"
      // 1c0: ldc "0"
      // 1c2: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1c5: pop
      // 1c6: new java/lang/StringBuilder
      // 1c9: astore 13
      // 1cb: aload 13
      // 1cd: invokespecial java/lang/StringBuilder.<init> ()V
      // 1d0: aload 13
      // 1d2: iload 8
      // 1d4: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1d7: pop
      // 1d8: aload 13
      // 1da: ldc ""
      // 1dc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1df: pop
      // 1e0: aload 11
      // 1e2: ldc "sentenceNum"
      // 1e4: aload 13
      // 1e6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1e9: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1ec: pop
      // 1ed: aload 1
      // 1ee: ifnull 1f8
      // 1f1: aload 1
      // 1f2: aload 10
      // 1f4: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 1f7: pop
      // 1f8: iinc 8 1
      // 1fb: aload 12
      // 1fd: aload 11
      // 1ff: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 204: pop
      // 205: goto 167
      // 208: aload 10
      // 20a: ldc "#######%img%#"
      // 20c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 20f: ifeq 264
      // 212: new java/util/HashMap
      // 215: astore 11
      // 217: aload 11
      // 219: invokespecial java/util/HashMap.<init> ()V
      // 21c: new java/lang/String
      // 21f: astore 13
      // 221: new java/lang/StringBuilder
      // 224: astore 10
      // 226: aload 10
      // 228: invokespecial java/lang/StringBuilder.<init> ()V
      // 22b: aload 10
      // 22d: ldc ""
      // 22f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 232: pop
      // 233: aload 10
      // 235: bipush 1
      // 236: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 239: pop
      // 23a: aload 13
      // 23c: aload 10
      // 23e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 241: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 244: aload 11
      // 246: ldc "image"
      // 248: aload 13
      // 24a: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 24d: pop
      // 24e: aload 11
      // 250: ldc "text"
      // 252: aconst_null
      // 253: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 256: pop
      // 257: aload 12
      // 259: aload 11
      // 25b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 260: pop
      // 261: goto 26e
      // 264: aload 10
      // 266: aload 17
      // 268: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 26b: ifeq 274
      // 26e: bipush 1
      // 26f: istore 7
      // 271: goto 27f
      // 274: aload 10
      // 276: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 279: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 27c: ifeq 286
      // 27f: aload 9
      // 281: astore 11
      // 283: goto 0ad
      // 286: new java/util/HashMap
      // 289: astore 11
      // 28b: aload 11
      // 28d: invokespecial java/util/HashMap.<init> ()V
      // 290: aload 11
      // 292: ldc "text"
      // 294: aload 10
      // 296: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 299: pop
      // 29a: aload 11
      // 29c: ldc "image"
      // 29e: aconst_null
      // 29f: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 2a2: pop
      // 2a3: new java/lang/StringBuilder
      // 2a6: astore 13
      // 2a8: aload 13
      // 2aa: invokespecial java/lang/StringBuilder.<init> ()V
      // 2ad: aload 13
      // 2af: iload 8
      // 2b1: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 2b4: pop
      // 2b5: aload 13
      // 2b7: ldc ""
      // 2b9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2bc: pop
      // 2bd: aload 11
      // 2bf: ldc "sentenceNum"
      // 2c1: aload 13
      // 2c3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 2c6: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 2c9: pop
      // 2ca: aload 1
      // 2cb: ifnull 2d5
      // 2ce: aload 1
      // 2cf: aload 10
      // 2d1: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 2d4: pop
      // 2d5: iinc 8 1
      // 2d8: iload 7
      // 2da: ifeq 31b
      // 2dd: aload 4
      // 2df: invokevirtual java/lang/String.length ()I
      // 2e2: istore 6
      // 2e4: aload 11
      // 2e6: ldc "isNewParagraph"
      // 2e8: ldc "1"
      // 2ea: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 2ed: pop
      // 2ee: new java/lang/StringBuilder
      // 2f1: astore 10
      // 2f3: aload 10
      // 2f5: invokespecial java/lang/StringBuilder.<init> ()V
      // 2f8: aload 10
      // 2fa: iload 6
      // 2fc: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 2ff: pop
      // 300: aload 10
      // 302: ldc ""
      // 304: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 307: pop
      // 308: aload 11
      // 30a: ldc "sentenceStartIndex"
      // 30c: aload 10
      // 30e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 311: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 314: pop
      // 315: bipush 0
      // 316: istore 7
      // 318: goto 356
      // 31b: iload 6
      // 31d: aload 10
      // 31f: invokevirtual java/lang/String.length ()I
      // 322: iadd
      // 323: istore 6
      // 325: aload 11
      // 327: ldc "isNewParagraph"
      // 329: ldc "0"
      // 32b: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 32e: pop
      // 32f: new java/lang/StringBuilder
      // 332: astore 10
      // 334: aload 10
      // 336: invokespecial java/lang/StringBuilder.<init> ()V
      // 339: aload 10
      // 33b: iload 6
      // 33d: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 340: pop
      // 341: aload 10
      // 343: ldc ""
      // 345: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 348: pop
      // 349: aload 11
      // 34b: ldc "sentenceStartIndex"
      // 34d: aload 10
      // 34f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 352: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 355: pop
      // 356: aload 12
      // 358: aload 11
      // 35a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 35f: pop
      // 360: goto 27f
      // 363: astore 1
      // 364: goto 7ef
      // 367: astore 4
      // 369: goto 034
      // 36c: aload 0
      // 36d: astore 11
      // 36f: aload 1
      // 370: ifnull 383
      // 373: aload 1
      // 374: invokestatic com/tpln/enbook/base/utils/KnowledgeDataUtils.setBookList (Ljava/util/ArrayList;)V
      // 377: goto 383
      // 37a: astore 1
      // 37b: goto 7ef
      // 37e: astore 4
      // 380: goto 369
      // 383: aload 12
      // 385: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 38a: astore 16
      // 38c: ldc ""
      // 38e: astore 10
      // 390: ldc ""
      // 392: astore 17
      // 394: bipush 0
      // 395: istore 7
      // 397: bipush 1
      // 398: istore 6
      // 39a: bipush 0
      // 39b: istore 8
      // 39d: aload 9
      // 39f: astore 13
      // 3a1: aload 4
      // 3a3: astore 14
      // 3a5: aload 20
      // 3a7: astore 4
      // 3a9: aload 17
      // 3ab: astore 9
      // 3ad: aload 19
      // 3af: astore 17
      // 3b1: aload 16
      // 3b3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3b8: istore 3
      // 3b9: iload 3
      // 3ba: ifeq 758
      // 3bd: aload 16
      // 3bf: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3c4: checkcast java/util/Map
      // 3c7: astore 20
      // 3c9: aload 20
      // 3cb: ldc "image"
      // 3cd: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3d2: astore 18
      // 3d4: aload 18
      // 3d6: ifnull 4ae
      // 3d9: aload 10
      // 3db: invokevirtual java/lang/String.length ()I
      // 3de: ifeq 422
      // 3e1: new java/util/HashMap
      // 3e4: astore 18
      // 3e6: aload 18
      // 3e8: invokespecial java/util/HashMap.<init> ()V
      // 3eb: aload 18
      // 3ed: ldc "image"
      // 3ef: aconst_null
      // 3f0: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 3f5: pop
      // 3f6: aload 18
      // 3f8: ldc "text"
      // 3fa: aload 10
      // 3fc: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 401: pop
      // 402: aload 18
      // 404: ldc "sentencesIndex"
      // 406: aload 9
      // 408: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 40d: pop
      // 40e: aload 13
      // 410: aload 18
      // 412: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 417: pop
      // 418: iinc 7 1
      // 41b: ldc ""
      // 41d: astore 10
      // 41f: goto 422
      // 422: new java/util/HashMap
      // 425: astore 9
      // 427: aload 9
      // 429: invokespecial java/util/HashMap.<init> ()V
      // 42c: aload 9
      // 42e: ldc "image"
      // 430: aload 20
      // 432: ldc "image"
      // 434: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 439: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 43e: pop
      // 43f: aload 9
      // 441: ldc "text"
      // 443: aconst_null
      // 444: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 449: pop
      // 44a: aload 9
      // 44c: ldc "path"
      // 44e: iload 6
      // 450: aload 5
      // 452: invokestatic com/tpln/enbook/base/utils/FormatBookUtil.getImagePath (ILjava/lang/String;)Ljava/lang/String;
      // 455: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 45a: pop
      // 45b: aload 9
      // 45d: ldc "sentencesIndex"
      // 45f: ldc ""
      // 461: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 466: pop
      // 467: aload 13
      // 469: aload 9
      // 46b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 470: pop
      // 471: new java/lang/StringBuilder
      // 474: astore 9
      // 476: aload 9
      // 478: invokespecial java/lang/StringBuilder.<init> ()V
      // 47b: aload 9
      // 47d: ldc ""
      // 47f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 482: pop
      // 483: aload 9
      // 485: iload 7
      // 487: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 48a: pop
      // 48b: aload 20
      // 48d: ldc "indexInList"
      // 48f: aload 9
      // 491: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 494: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 499: pop
      // 49a: iinc 7 1
      // 49d: ldc ""
      // 49f: astore 9
      // 4a1: iinc 6 1
      // 4a4: aload 4
      // 4a6: astore 18
      // 4a8: bipush 1
      // 4a9: istore 8
      // 4ab: goto 755
      // 4ae: aload 10
      // 4b0: astore 19
      // 4b2: aload 20
      // 4b4: ldc "isTitle"
      // 4b6: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4bb: checkcast java/lang/String
      // 4be: astore 22
      // 4c0: aload 20
      // 4c2: aload 15
      // 4c4: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4c9: checkcast java/lang/String
      // 4cc: astore 21
      // 4ce: aload 19
      // 4d0: astore 18
      // 4d2: aload 9
      // 4d4: astore 10
      // 4d6: aload 22
      // 4d8: ifnull 524
      // 4db: aload 19
      // 4dd: astore 18
      // 4df: aload 9
      // 4e1: astore 10
      // 4e3: aload 22
      // 4e5: ldc "isTitle"
      // 4e7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 4ea: ifeq 524
      // 4ed: aload 20
      // 4ef: ldc "text"
      // 4f1: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 4f6: checkcast java/lang/String
      // 4f9: astore 18
      // 4fb: new java/lang/StringBuilder
      // 4fe: astore 10
      // 500: aload 10
      // 502: invokespecial java/lang/StringBuilder.<init> ()V
      // 505: aload 10
      // 507: aload 9
      // 509: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 50c: pop
      // 50d: aload 10
      // 50f: aload 21
      // 511: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 514: pop
      // 515: aload 10
      // 517: ldc ","
      // 519: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 51c: pop
      // 51d: aload 10
      // 51f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 522: astore 10
      // 524: aload 20
      // 526: ldc "isNewParagraph"
      // 528: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 52d: ifnull 63c
      // 530: aload 17
      // 532: aload 20
      // 534: ldc "isNewParagraph"
      // 536: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 53b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 53e: ifeq 639
      // 541: aload 18
      // 543: invokevirtual java/lang/String.length ()I
      // 546: ifeq 639
      // 549: new java/util/HashMap
      // 54c: astore 9
      // 54e: aload 9
      // 550: invokespecial java/util/HashMap.<init> ()V
      // 553: aload 9
      // 555: ldc "isTitle"
      // 557: aload 22
      // 559: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 55e: pop
      // 55f: aload 9
      // 561: ldc "image"
      // 563: aconst_null
      // 564: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 569: pop
      // 56a: aload 9
      // 56c: ldc "text"
      // 56e: aload 18
      // 570: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 575: pop
      // 576: aload 9
      // 578: ldc "sentencesIndex"
      // 57a: aload 10
      // 57c: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 581: pop
      // 582: aload 13
      // 584: aload 9
      // 586: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 58b: pop
      // 58c: aload 4
      // 58e: astore 9
      // 590: aload 22
      // 592: ifnull 5aa
      // 595: aload 22
      // 597: aload 9
      // 599: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 59c: ifeq 5aa
      // 59f: ldc ""
      // 5a1: astore 9
      // 5a3: ldc ""
      // 5a5: astore 10
      // 5a7: goto 5fe
      // 5aa: new java/lang/StringBuilder
      // 5ad: astore 9
      // 5af: aload 9
      // 5b1: invokespecial java/lang/StringBuilder.<init> ()V
      // 5b4: aload 9
      // 5b6: aload 14
      // 5b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5bb: pop
      // 5bc: aload 9
      // 5be: aload 20
      // 5c0: ldc "text"
      // 5c2: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 5c7: checkcast java/lang/String
      // 5ca: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5cd: pop
      // 5ce: aload 9
      // 5d0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5d3: astore 9
      // 5d5: new java/lang/StringBuilder
      // 5d8: astore 10
      // 5da: aload 10
      // 5dc: invokespecial java/lang/StringBuilder.<init> ()V
      // 5df: aload 10
      // 5e1: ldc ""
      // 5e3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5e6: pop
      // 5e7: aload 10
      // 5e9: aload 21
      // 5eb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5ee: pop
      // 5ef: aload 10
      // 5f1: ldc ","
      // 5f3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5f6: pop
      // 5f7: aload 10
      // 5f9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5fc: astore 10
      // 5fe: iinc 7 1
      // 601: new java/lang/StringBuilder
      // 604: astore 18
      // 606: aload 18
      // 608: invokespecial java/lang/StringBuilder.<init> ()V
      // 60b: aload 18
      // 60d: ldc ""
      // 60f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 612: pop
      // 613: aload 18
      // 615: iload 7
      // 617: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 61a: pop
      // 61b: aload 20
      // 61d: ldc "indexInList"
      // 61f: aload 18
      // 621: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 624: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 629: pop
      // 62a: aload 10
      // 62c: astore 18
      // 62e: aload 9
      // 630: astore 10
      // 632: aload 18
      // 634: astore 9
      // 636: goto 755
      // 639: goto 63c
      // 63c: aload 4
      // 63e: astore 9
      // 640: iload 8
      // 642: ifeq 6cc
      // 645: new java/lang/StringBuilder
      // 648: astore 9
      // 64a: aload 9
      // 64c: invokespecial java/lang/StringBuilder.<init> ()V
      // 64f: aload 9
      // 651: aload 14
      // 653: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 656: pop
      // 657: aload 9
      // 659: aload 20
      // 65b: ldc "text"
      // 65d: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 662: checkcast java/lang/String
      // 665: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 668: pop
      // 669: aload 9
      // 66b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 66e: astore 18
      // 670: new java/lang/StringBuilder
      // 673: astore 9
      // 675: aload 9
      // 677: invokespecial java/lang/StringBuilder.<init> ()V
      // 67a: aload 9
      // 67c: aload 10
      // 67e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 681: pop
      // 682: aload 9
      // 684: aload 21
      // 686: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 689: pop
      // 68a: aload 9
      // 68c: ldc ","
      // 68e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 691: pop
      // 692: aload 9
      // 694: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 697: astore 9
      // 699: new java/lang/StringBuilder
      // 69c: astore 10
      // 69e: aload 10
      // 6a0: invokespecial java/lang/StringBuilder.<init> ()V
      // 6a3: aload 10
      // 6a5: ldc ""
      // 6a7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6aa: pop
      // 6ab: aload 10
      // 6ad: iload 7
      // 6af: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 6b2: pop
      // 6b3: aload 20
      // 6b5: ldc "indexInList"
      // 6b7: aload 10
      // 6b9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 6bc: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 6c1: pop
      // 6c2: bipush 0
      // 6c3: istore 8
      // 6c5: aload 18
      // 6c7: astore 10
      // 6c9: goto 755
      // 6cc: new java/lang/StringBuilder
      // 6cf: astore 9
      // 6d1: aload 9
      // 6d3: invokespecial java/lang/StringBuilder.<init> ()V
      // 6d6: aload 9
      // 6d8: aload 18
      // 6da: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6dd: pop
      // 6de: aload 9
      // 6e0: ldc " "
      // 6e2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6e5: pop
      // 6e6: aload 9
      // 6e8: aload 20
      // 6ea: ldc "text"
      // 6ec: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 6f1: checkcast java/lang/String
      // 6f4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6f7: pop
      // 6f8: aload 9
      // 6fa: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 6fd: astore 18
      // 6ff: new java/lang/StringBuilder
      // 702: astore 9
      // 704: aload 9
      // 706: invokespecial java/lang/StringBuilder.<init> ()V
      // 709: aload 9
      // 70b: aload 10
      // 70d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 710: pop
      // 711: aload 9
      // 713: aload 21
      // 715: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 718: pop
      // 719: aload 9
      // 71b: ldc ","
      // 71d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 720: pop
      // 721: aload 9
      // 723: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 726: astore 9
      // 728: new java/lang/StringBuilder
      // 72b: astore 10
      // 72d: aload 10
      // 72f: invokespecial java/lang/StringBuilder.<init> ()V
      // 732: aload 10
      // 734: ldc ""
      // 736: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 739: pop
      // 73a: aload 10
      // 73c: iload 7
      // 73e: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 741: pop
      // 742: aload 20
      // 744: ldc "indexInList"
      // 746: aload 10
      // 748: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 74b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 750: pop
      // 751: aload 18
      // 753: astore 10
      // 755: goto 3b1
      // 758: aload 10
      // 75a: invokevirtual java/lang/String.length ()I
      // 75d: ifeq 79a
      // 760: new java/util/HashMap
      // 763: astore 4
      // 765: aload 4
      // 767: invokespecial java/util/HashMap.<init> ()V
      // 76a: aload 4
      // 76c: ldc "image"
      // 76e: aconst_null
      // 76f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 774: pop
      // 775: aload 4
      // 777: ldc "text"
      // 779: aload 10
      // 77b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 780: pop
      // 781: aload 4
      // 783: ldc "sentencesIndex"
      // 785: aload 9
      // 787: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 78c: pop
      // 78d: aload 13
      // 78f: aload 4
      // 791: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 796: pop
      // 797: goto 79a
      // 79a: new java/util/LinkedHashMap
      // 79d: astore 4
      // 79f: aload 4
      // 7a1: invokespecial java/util/LinkedHashMap.<init> ()V
      // 7a4: aload 4
      // 7a6: ldc "bookContentList"
      // 7a8: aload 12
      // 7aa: invokevirtual java/util/LinkedHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 7ad: pop
      // 7ae: aload 1
      // 7af: ifnull 7bb
      // 7b2: aload 4
      // 7b4: ldc "bookList"
      // 7b6: aload 1
      // 7b7: invokevirtual java/util/LinkedHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 7ba: pop
      // 7bb: aload 4
      // 7bd: ldc "displayContentList"
      // 7bf: aload 13
      // 7c1: invokevirtual java/util/LinkedHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 7c4: pop
      // 7c5: aload 11
      // 7c7: invokevirtual java/io/BufferedReader.close ()V
      // 7ca: aload 2
      // 7cb: invokevirtual java/io/InputStream.close ()V
      // 7ce: goto 850
      // 7d1: astore 0
      // 7d2: aload 0
      // 7d3: invokevirtual java/lang/Exception.printStackTrace ()V
      // 7d6: goto 850
      // 7d9: astore 0
      // 7da: aload 4
      // 7dc: astore 1
      // 7dd: goto 7fc
      // 7e0: astore 0
      // 7e1: goto 7fa
      // 7e4: astore 0
      // 7e5: goto 7fa
      // 7e8: astore 1
      // 7e9: aload 15
      // 7eb: astore 2
      // 7ec: aload 10
      // 7ee: astore 0
      // 7ef: goto 854
      // 7f2: astore 0
      // 7f3: aload 14
      // 7f5: astore 2
      // 7f6: aload 13
      // 7f8: astore 11
      // 7fa: aconst_null
      // 7fb: astore 1
      // 7fc: aload 0
      // 7fd: astore 4
      // 7ff: aload 11
      // 801: astore 0
      // 802: goto 82a
      // 805: astore 1
      // 806: aload 9
      // 808: astore 2
      // 809: aconst_null
      // 80a: astore 0
      // 80b: goto 854
      // 80e: astore 4
      // 810: aload 9
      // 812: astore 2
      // 813: aconst_null
      // 814: astore 0
      // 815: aconst_null
      // 816: astore 1
      // 817: goto 82a
      // 81a: astore 1
      // 81b: aconst_null
      // 81c: astore 0
      // 81d: aconst_null
      // 81e: astore 2
      // 81f: goto 854
      // 822: astore 4
      // 824: aconst_null
      // 825: astore 0
      // 826: aconst_null
      // 827: astore 1
      // 828: aconst_null
      // 829: astore 2
      // 82a: aload 4
      // 82c: invokevirtual java/io/IOException.printStackTrace ()V
      // 82f: aload 0
      // 830: ifnull 83e
      // 833: aload 0
      // 834: invokevirtual java/io/BufferedReader.close ()V
      // 837: goto 83e
      // 83a: astore 0
      // 83b: goto 849
      // 83e: aload 2
      // 83f: ifnull 84d
      // 842: aload 2
      // 843: invokevirtual java/io/InputStream.close ()V
      // 846: goto 84d
      // 849: aload 0
      // 84a: invokevirtual java/lang/Exception.printStackTrace ()V
      // 84d: aload 1
      // 84e: astore 4
      // 850: aload 4
      // 852: areturn
      // 853: astore 1
      // 854: aload 0
      // 855: ifnull 863
      // 858: aload 0
      // 859: invokevirtual java/io/BufferedReader.close ()V
      // 85c: goto 863
      // 85f: astore 0
      // 860: goto 86e
      // 863: aload 2
      // 864: ifnull 872
      // 867: aload 2
      // 868: invokevirtual java/io/InputStream.close ()V
      // 86b: goto 872
      // 86e: aload 0
      // 86f: invokevirtual java/lang/Exception.printStackTrace ()V
      // 872: aload 1
      // 873: athrow
   }

   private static String getImagePath(int var0, String var1) {
      String var2 = null;
      if (var0 < 1) {
         return null;
      } else {
         if (!TextUtils.isEmpty(var1)) {
            File var3 = new File(var1);
            if (!var3.exists()) {
               return null;
            }

            if (var3.length() == 0L) {
               return null;
            }

            StringBuilder var4 = new StringBuilder();
            var4.append(var1);
            var4.append("/img/");
            var4.append(var0);
            var4.append(".jpg");
            var2 = var4.toString();
         }

         return var2;
      }
   }

   @Nullable
   public static String getVoicePath(int var0, String var1) {
      if (var0 < 1) {
         return null;
      } else if (!TextUtils.isEmpty(var1)) {
         File var2 = new File(var1);
         if (!var2.exists()) {
            StringBuilder var5 = new StringBuilder();
            var5.append("getVoicePath bookfile not exists");
            var5.append(var2.getAbsolutePath());
            L.il("FormatBookUtil", var5.toString());
            return null;
         } else if (var2.length() == 0L) {
            StringBuilder var4 = new StringBuilder();
            var4.append("getVoicePath bookfile file size = 0");
            var4.append(var2.getAbsolutePath());
            L.il("FormatBookUtil", var4.toString());
            return null;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("wav/");
            var6.append(var0);
            var6.append(".mp3");
            String var7 = var6.toString();
            File var3 = new File(var7);
            if (!var3.exists()) {
               StringBuilder var9 = new StringBuilder();
               var9.append("getVoicePath mp3file not exists");
               var9.append(var3.getAbsolutePath());
               L.il("FormatBookUtil", var9.toString());
               return null;
            } else if (var3.length() == 0L) {
               StringBuilder var8 = new StringBuilder();
               var8.append("getVoicePath mp3file empty");
               var8.append(var3.getAbsolutePath());
               L.il("FormatBookUtil", var8.toString());
               return null;
            } else {
               return var7;
            }
         }
      } else {
         L.il("FormatBookUtil", "getVoicePath bookdir null");
         return null;
      }
   }
}
