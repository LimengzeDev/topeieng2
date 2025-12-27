package com.tope365.readapp.maincomponent.ui.activity.webview;

import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.componentservice.login.LoginService;
import com.tpln.core.router.provider.SecurityProvider;
import java.util.List;
import kotlin.Unit;

public class GameWebViewActivity extends BaseMvcActivity {
    private int gType;
    @Autowired(name = "/loginservice/login")
    LoginService loginService;
    @Autowired(name = "/security/provider_pwd_box")
    SecurityProvider securityProvider;

    private void getParentList() {
    }

    private /* synthetic */ Unit j(List list) {
        return null;
    }

    public void getSource(String str) {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public /* synthetic */ Unit k(List list) {
        return null;
    }

    public <E> void onSuccess(int i, String str, E e) {
    }

    public void onfail(int i, String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return false;
    }

    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }

    public void toRead() {
    }

    public void toWriteDiary() {
    }

    public void toWriteMail() {
    }
}