package ai.dui.sdk.log;

import java.util.List;

public class SalvageTask {
   private final String a;
   private final String b;
   private final List<Integer> c;
   private String d;

   SalvageTask(String var1, String var2, List<Integer> var3) {
      this.a = var2;
      this.b = var1;
      this.c = var3;
   }

   public String getDescription() {
      return this.d;
   }

   public String getFilePath() {
      return this.a;
   }

   public String getName() {
      return this.b;
   }

   public List<Integer> getTask() {
      return this.c;
   }

   public void setDescription(String var1) {
      this.d = var1;
   }
}
