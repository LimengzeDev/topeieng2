package com.tope365.readapp.logincomponent.ui.activity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.AdapterView.OnItemSelectedListener;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import s.h.e.l.l.C;

public class PingToolsActivity extends Activity implements OnClickListener {
   private static final String[] p = new String[]{"readapp.tope365.com", "ppe.tope365.com", "10.10.0.92:8383", "mtreadapp.tope365.com"};
   private int a;
   private TextView b;
   private TextView c;
   String d;
   final Message e;
   private Button f;
   private Button g;
   private Button h;
   private EditText i;
   private TextView j;
   private boolean k;
   private Thread l;
   private PingToolsActivity.UIHandler m;
   private Spinner n;
   private ArrayAdapter<String> o;

   static {
      C.i(167772174);
   }

   private void n() {
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
   }

   protected native void onCreate(Bundle var1);

   protected void onStart() {
   }

   class SpinnerSelectedListener implements OnItemSelectedListener {
      final PingToolsActivity a;

      SpinnerSelectedListener(PingToolsActivity var1) {
      }

      @SensorsDataInstrumented
      public void onItemSelected(AdapterView<?> var1, View var2, int var3, long var4) {
      }

      public void onNothingSelected(AdapterView<?> var1) {
      }
   }

   private class UIHandler extends Handler {
      final PingToolsActivity a;

      private UIHandler(PingToolsActivity var1) {
      }

      public void handleMessage(Message var1) {
      }
   }
}
