package com.tpln.network.detection.service;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.List;

public class LDNetSocket {
   private static final int CONN_TIMES = 4;
   private static final String HOSTERR = "DNS解析失败,主机地址不可达";
   private static final String IOERR = "DNS解析正常,IO异常,TCP建立失败";
   private static final int PORT = 80;
   private static final String TIMEOUT = "DNS解析正常,连接超时,TCP建立失败";
   private static LDNetSocket instance;
   private final long[] RttTimes;
   public InetAddress[] _remoteInet;
   public List<String> _remoteIpList;
   private boolean[] isConnnected;
   private LDNetSocket.LDNetSocketListener listener;
   private int timeOut;

   private LDNetSocket() {
   }

   private boolean execIP(InetAddress var1, String var2) {
      return false;
   }

   private void execSocket(InetSocketAddress var1, int var2, int var3) {
   }

   private boolean execUseJava(String var1) {
      return false;
   }

   public static LDNetSocket getInstance() {
      return null;
   }

   public boolean exec(String var1) {
      return false;
   }

   public void initListener(LDNetSocket.LDNetSocketListener var1) {
   }

   public void resetInstance() {
   }

   public interface LDNetSocketListener {
      void OnNetSocketFinished(String var1);

      void OnNetSocketUpdated(String var1);
   }
}
