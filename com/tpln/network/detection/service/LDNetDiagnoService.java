package com.tpln.network.detection.service;

import android.content.Context;
import android.telephony.TelephonyManager;
import java.net.InetAddress;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

public class LDNetDiagnoService
   extends LDNetAsyncTaskEx<String, String, String>
   implements LDNetPing.LDNetPingListener,
   LDNetTraceRoute.LDNetTraceRouteListener,
   LDNetSocket.LDNetSocketListener {
   private static final int CORE_POOL_SIZE = 1;
   private static final int KEEP_ALIVE = 10;
   private static final int MAXIMUM_POOL_SIZE = 1;
   private static ThreadPoolExecutor sExecutor = null;
   private static final ThreadFactory sThreadFactory = new ThreadFactory() {
      private final AtomicInteger mCount;

      @Override
      public Thread newThread(Runnable var1) {
         return null;
      }
   };
   private static final BlockingQueue<Runnable> sWorkQueue = new LinkedBlockingQueue<>(2);
   private String _ISOCountryCode;
   private String _MobileCountryCode;
   private String _MobileNetCode;
   private String _UID;
   private boolean _alwaysPing;
   private String _appCode;
   private String _appName;
   private String _appVersion;
   private String _carrierName;
   private Context _context;
   private String _deviceID;
   private String _dns1;
   private String _dns2;
   private String _dormain;
   private String _gateWay;
   private boolean _isDomainParseOk;
   private boolean _isNetConnected;
   private boolean _isRunning;
   private boolean _isSocketConnected;
   private String _localIp;
   private final StringBuilder _logInfo;
   private LDNetDiagnoListener _netDiagnolistener;
   private LDNetPing _netPinger;
   private LDNetSocket _netSocker;
   private String _netType;
   private InetAddress[] _remoteInet;
   private List<String> _remoteIpList;
   private TelephonyManager _telManager;
   private LDNetTraceRoute _traceRouter;

   public LDNetDiagnoService(
      Context var1,
      String var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      Boolean var12,
      LDNetDiagnoListener var13
   ) {
   }

   private boolean parseDomain(String var1) {
      return false;
   }

   private void recordCurrentAppVersion() {
   }

   private void recordLocalNetEnvironmentInfo() {
   }

   private void recordStepInfo(String var1) {
   }

   private String requestOperatorInfo() {
      return null;
   }

   @Override
   public void OnNetPingFinished(String var1) {
   }

   @Override
   public void OnNetSocketFinished(String var1) {
   }

   @Override
   public void OnNetSocketUpdated(String var1) {
   }

   @Override
   public void OnNetTraceFinished() {
   }

   @Override
   public void OnNetTraceUpdated(String var1) {
   }

   protected String doInBackground(String... var1) {
      return null;
   }

   @Override
   protected ThreadPoolExecutor getThreadPoolExecutor() {
      return null;
   }

   @Override
   protected void onCancelled() {
   }

   protected void onPostExecute(String var1) {
   }

   protected void onProgressUpdate(String... var1) {
   }

   public void printLogInfo() {
   }

   public String startNetDiagnosis() {
      return null;
   }

   public void stopNetDialogsis() {
   }
}
