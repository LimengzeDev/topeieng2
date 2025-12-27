package com.tpln.network.detection.service;

public class LDNetTraceRoute {
   private static final String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
   private static final String MATCH_PING_TIME = "(?<=time=).*?ms";
   private static final String MATCH_TRACE_IP = "(?<=From )(?:[0-9]{1,3}\\.){3}[0-9]{1,3}";
   private static LDNetTraceRoute instance;
   LDNetTraceRoute.LDNetTraceRouteListener listener;

   private LDNetTraceRoute() {
   }

   private String execPing(LDNetTraceRoute.PingTask var1) {
      return null;
   }

   private void execTrace(LDNetTraceRoute.TraceTask var1) {
   }

   public static LDNetTraceRoute getInstance() {
      return null;
   }

   public void initListenter(LDNetTraceRoute.LDNetTraceRouteListener var1) {
   }

   public void resetInstance() {
   }

   public void startTraceRoute(String var1) {
   }

   public interface LDNetTraceRouteListener {
      void OnNetTraceFinished();

      void OnNetTraceUpdated(String var1);
   }

   private class PingTask {
      private static final String MATCH_PING_HOST_IP = "(?<=\\().*?(?=\\))";
      private String host;
      final LDNetTraceRoute this$0;

      public PingTask(LDNetTraceRoute var1, String var2) {
      }

      public String getHost() {
         return null;
      }
   }

   private class TraceTask {
      private int hop;
      private final String host;
      final LDNetTraceRoute this$0;

      public TraceTask(LDNetTraceRoute var1, String var2, int var3) {
      }

      public int getHop() {
         return 0;
      }

      public String getHost() {
         return null;
      }

      public void setHop(int var1) {
      }
   }
}
