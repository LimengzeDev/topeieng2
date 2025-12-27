package com.tpln.network.detection.service;

public class LDNetPing {
   private static final String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
   private final int _sendCount;
   LDNetPing.LDNetPingListener listener;

   public LDNetPing(LDNetPing.LDNetPingListener var1, int var2) {
   }

   private String execPing(LDNetPing.PingTask var1, boolean var2) {
      return null;
   }

   public void exec(String var1, boolean var2) {
   }

   public interface LDNetPingListener {
      void OnNetPingFinished(String var1);
   }

   private class PingTask {
      private static final String MATCH_PING_HOST_IP = "(?<=\\().*?(?=\\))";
      private String host;
      final LDNetPing this$0;

      public PingTask(LDNetPing var1, String var2) {
      }

      public String getHost() {
         return null;
      }
   }
}
