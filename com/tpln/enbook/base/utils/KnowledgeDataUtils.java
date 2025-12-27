package com.tpln.enbook.base.utils;

import com.google.gson.Gson;
import com.tpln.core.storage.TPSKV;
import com.tpln.enbook.readBook.bean.KnowledgeModel;
import com.tpln.enbook.readBook.bean.KnowledgeModel.KnowledgeBean;
import com.tpln.enbook.readBook.bean.KnowledgeModel.KnowledgeBean.DetailBean;
import com.tpln.enbook.readBook.dialog.KnowledgeDetailsDialog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KnowledgeDataUtils {
   private static final int MIN_CLICK_DELAY_TIME2s = 2000;
   private static ArrayList<String> bookList = new ArrayList<>();
   private static boolean havaKnowledge = false;
   private static String json;
   private static List<KnowledgeBean> knowLedgeBeans;
   private static ArrayList<Map<String, String>> knowledgeList = new ArrayList<>();
   private static long lastClickTime2s;
   private static ArrayList<Integer> sentenceCount = new ArrayList<>();

   public static List<KnowledgeBean> getDataBean() {
      return knowLedgeBeans;
   }

   public static boolean getHavaKnowledge() {
      boolean var0;
      if ("3".equals(com.tpln.enbook.base.global.EnBookTPSKVKt.getBookBranch(TPSKV.INSTANCE)) && havaKnowledge) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean getIsKnowledge(String var0, String var1) {
      knowledgeList.clear();
      sentenceCount.clear();
      boolean var6 = false;

      Exception var10000;
      label95: {
         try {
            var1 = var1.split(",");
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label95;
         }

         int var2 = 0;

         while (true) {
            try {
               if (var2 >= var1.length) {
                  break;
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var16 = false;
               break label95;
            }

            int var3 = 0;

            while (true) {
               label85: {
                  label84: {
                     int var4;
                     try {
                        if (var3 >= knowLedgeBeans.size()) {
                           break label84;
                        }

                        var4 = knowLedgeBeans.get(var3).getSentenceIndex();
                        if (var4 == Integer.parseInt(var1[var2])) {
                           sentenceCount.add(var3);
                           break label85;
                        }
                     } catch (Exception var12) {
                        var10000 = var12;
                        boolean var17 = false;
                        break label95;
                     }

                     try {
                        if (var4 <= Integer.parseInt(var1[var1.length - 1])) {
                           break label85;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        boolean var18 = false;
                        break label95;
                     }
                  }

                  var2++;
                  break;
               }

               var3++;
            }
         }

         try {
            if (sentenceCount.size() == 0) {
               return false;
            }
         } catch (Exception var9) {
            var10000 = var9;
            boolean var19 = false;
            break label95;
         }

         var2 = 0;

         while (true) {
            boolean var5 = var6;

            label101: {
               try {
                  if (var2 >= sentenceCount.size()) {
                     return var5;
                  }

                  if (knowLedgeBeans.get(sentenceCount.get(var2)).getDetail().size() == 0
                     || !((DetailBean)knowLedgeBeans.get(sentenceCount.get(var2)).getDetail().get(0)).getSentenceContent().equals(var0)) {
                     break label101;
                  }

                  KnowledgeDetailsDialog.setDialogDataPosition(sentenceCount.get(var2));
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var20 = false;
                  break;
               }

               return true;
            }

            var2++;
         }
      }

      Exception var13 = var10000;
      var13.printStackTrace();
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static ArrayList<Map<String, String>> getKnowledgeList(String var0) {
      Exception var10000;
      label119: {
         try {
            knowledgeList.clear();
            sentenceCount.clear();
            var0 = var0.split(",");
         } catch (Exception var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label119;
         }

         int var1 = 0;

         while (true) {
            try {
               if (var1 >= var0.length) {
                  break;
               }
            } catch (Exception var13) {
               var10000 = var13;
               boolean var24 = false;
               break label119;
            }

            int var2 = 0;

            while (true) {
               label110: {
                  label109: {
                     int var3;
                     try {
                        if (var2 >= knowLedgeBeans.size()) {
                           break label109;
                        }

                        var3 = knowLedgeBeans.get(var2).getSentenceIndex();
                        if (var3 == Integer.parseInt(var0[var1])) {
                           sentenceCount.add(var2);
                           break label109;
                        }
                     } catch (Exception var15) {
                        var10000 = var15;
                        boolean var25 = false;
                        break label119;
                     }

                     try {
                        if (var3 <= Integer.parseInt(var0[var0.length - 1])) {
                           break label110;
                        }
                     } catch (Exception var14) {
                        var10000 = var14;
                        boolean var26 = false;
                        break label119;
                     }
                  }

                  var1++;
                  break;
               }

               var2++;
            }
         }

         try {
            if (sentenceCount.size() == 0) {
               return knowledgeList;
            }
         } catch (Exception var12) {
            var10000 = var12;
            boolean var27 = false;
            break label119;
         }

         var1 = 0;

         label83:
         while (true) {
            try {
               if (var1 >= sentenceCount.size()) {
                  return knowledgeList;
               }

               var17 = knowLedgeBeans.get(sentenceCount.get(var1)).getDetail();
            } catch (Exception var8) {
               var10000 = var8;
               boolean var28 = false;
               break;
            }

            int var20 = 0;

            while (true) {
               int var21;
               try {
                  if (var20 >= var17.size()) {
                     break;
                  }

                  var21 = ((DetailBean)var17.get(var20)).getKeyWordType();
               } catch (Exception var10) {
                  var10000 = var10;
                  boolean var29 = false;
                  break label83;
               }

               if (var21 == 3) {
                  String[] var4;
                  try {
                     var4 = ((DetailBean)var17.get(var1)).getKeyWord().split("\\.\\.\\.");
                  } catch (Exception var7) {
                     var10000 = var7;
                     boolean var30 = false;
                     break label83;
                  }

                  var21 = 0;

                  while (true) {
                     try {
                        if (var21 >= var4.length) {
                           break;
                        }

                        HashMap var5 = new HashMap();
                        var5.put("keyWord", var4[var21]);
                        var5.put("sentence", ((DetailBean)var17.get(var1)).getSentenceContent());
                        knowledgeList.add(var5);
                     } catch (Exception var9) {
                        var10000 = var9;
                        boolean var31 = false;
                        break label83;
                     }

                     var21++;
                  }
               } else {
                  try {
                     HashMap var23 = new HashMap();
                     var23.put("keyWord", ((DetailBean)var17.get(var20)).getKeyWord());
                     var23.put("sentence", ((DetailBean)var17.get(var20)).getSentenceContent());
                     knowledgeList.add(var23);
                  } catch (Exception var6) {
                     var10000 = var6;
                     boolean var32 = false;
                     break label83;
                  }
               }

               var20++;
            }

            var1++;
         }
      }

      Exception var18 = var10000;
      var18.printStackTrace();
      return knowledgeList;
   }

   public static boolean isFastClick2s() {
      long var1 = EnBookFileUtilsKt.getSystemTime();
      boolean var0;
      if (var1 - lastClickTime2s >= 2000L) {
         var0 = true;
      } else {
         var0 = false;
      }

      lastClickTime2s = var1;
      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean isKnowledgeDetails(String var0, String var1) {
      boolean var6 = false;

      Exception var10000;
      label92: {
         try {
            knowledgeList.clear();
            sentenceCount.clear();
            var1 = var1.split(",");
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label92;
         }

         int var2 = 0;

         while (true) {
            try {
               if (var2 >= var1.length) {
                  break;
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var16 = false;
               break label92;
            }

            int var3 = 0;

            while (true) {
               label82: {
                  label81: {
                     int var4;
                     try {
                        if (var3 >= knowLedgeBeans.size()) {
                           break label81;
                        }

                        var4 = knowLedgeBeans.get(var3).getSentenceIndex();
                        if (var4 == Integer.parseInt(var1[var2])) {
                           sentenceCount.add(var3);
                           break label82;
                        }
                     } catch (Exception var12) {
                        var10000 = var12;
                        boolean var17 = false;
                        break label92;
                     }

                     try {
                        if (var4 <= Integer.parseInt(var1[var1.length - 1])) {
                           break label82;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        boolean var18 = false;
                        break label92;
                     }
                  }

                  var2++;
                  break;
               }

               var3++;
            }
         }

         try {
            if (sentenceCount.size() == 0) {
               return false;
            }
         } catch (Exception var9) {
            var10000 = var9;
            boolean var19 = false;
            break label92;
         }

         var2 = 0;

         while (true) {
            boolean var5 = var6;

            label98: {
               try {
                  if (var2 >= sentenceCount.size()) {
                     return var5;
                  }

                  if (!((DetailBean)knowLedgeBeans.get(sentenceCount.get(var2)).getDetail().get(0)).getSentenceContent().equals(var0)) {
                     break label98;
                  }

                  KnowledgeDetailsDialog.setDialogDataPosition(sentenceCount.get(var2));
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var20 = false;
                  break;
               }

               return true;
            }

            var2++;
         }
      }

      Exception var13 = var10000;
      var13.printStackTrace();
      return false;
   }

   public static void setAgainData() {
      knowLedgeBeans = ((KnowledgeModel)new Gson().fromJson(json, KnowledgeModel.class)).getKnowledge();
   }

   public static void setBookList(ArrayList<String> var0) {
      bookList = var0;
   }

   public static void setDataBean(String var0) {
      try {
         Gson var1 = new Gson();
         knowLedgeBeans = ((KnowledgeModel)var1.fromJson(var0, KnowledgeModel.class)).getKnowledge();
         json = var0;
      } catch (Exception var2) {
         setHavaKnowledge(false);
         knowLedgeBeans = new ArrayList<>();
         var2.printStackTrace();
      }
   }

   public static void setHavaKnowledge(boolean var0) {
      havaKnowledge = var0;
   }
}
