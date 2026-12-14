package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.core.view.icmdnblx;
import androidx.core.view.ivmyhnfx;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.log.L;
import com.example.module_net.http.RetrofitManager;
import com.google.gson.Gson;
import com.just.agentweb.AgentWeb;
import java.util.WeakHashMap;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.irayejlu;
import kotlinx.coroutines.vmnepjlt;
import mhneqsgj.cmhnepox;
import mhneqsgj.imykhjxu;
import mhneqsgj.imynwpfb;
import mhneqsgj.ivcywqou;
import mhneqsgj.rcwepsjb;
import rcmqpgjt.ichnqpsf;
import rcmqpgjt.vknwsglu;
import rykwsojt.iadhwegf;

public final class ActivityH5BottomSheetDialog extends BaseDialogFragment<iadhwegf> {
    public String h5Url;
    private imykhjxu jsAccessEntrace;
    private AgentWeb mAgentWeb;
    private mhneqsgj.irdyhqob mAgentWebView;
    private final String TAG = "ActivityH5BottomSheet";
    private final cmhnepox mWebChromeClient = new vmkneqpo();
    private final ivcywqou mWebViewClient = new cmnpsoju();

    public static final class cmnpsoju extends ivcywqou {
        public cmnpsoju() {
        }

        public final void onPageFinished(WebView webView, String str) {
            ((iadhwegf) ((BaseDialogFragment) ActivityH5BottomSheetDialog.this).mBinding).ameqpsol.setVisibility(4);
        }

        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            ActivityH5BottomSheetDialog activityH5BottomSheetDialog = ActivityH5BottomSheetDialog.this;
            ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setProgress(0);
            ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setVisibility(0);
        }

        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            ActivityH5BottomSheetDialog activityH5BottomSheetDialog = ActivityH5BottomSheetDialog.this;
            L.ameqpsol(activityH5BottomSheetDialog.TAG, "页面加载失败: " + str2 + " - " + str);
            ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setVisibility(4);
        }

        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return false;
        }
    }

    @cwepslxu.ameqpsol(c = "com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog$runJavascriptOnMain$1", f = "ActivityH5BottomSheetDialog.kt", l = {}, m = "invokeSuspend")
    public static final class C٠٢٠٧1 extends SuspendLambda implements irckwqgf.cdhnwfbx<vmnepjlt, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx>, Object> {
        public final /* synthetic */ irckwqgf.vmkneqpo<kotlin.cdhnwfbx> ivramyku;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C٠٢٠٧1(irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar, kotlin.coroutines.ameqpsol<? super C٠٢٠٧1> ameqpsolVar) {
            super(2, ameqpsolVar);
            this.ivramyku = vmkneqpoVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.ameqpsol<kotlin.cdhnwfbx> create(Object obj, kotlin.coroutines.ameqpsol<?> ameqpsolVar) {
            return new C٠٢٠٧1(this.ivramyku, ameqpsolVar);
        }

        @Override // irckwqgf.cdhnwfbx
        public final Object invoke(vmnepjlt vmnepjltVar, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx> ameqpsolVar) {
            return ((C٠٢٠٧1) create(vmnepjltVar, ameqpsolVar)).invokeSuspend(kotlin.cdhnwfbx.vmkneqpo);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.ihpsofjb.cmnpsoju(obj);
            this.ivramyku.invoke();
            return kotlin.cdhnwfbx.vmkneqpo;
        }
    }

    public static final class vmkneqpo extends cmhnepox {
        public vmkneqpo() {
        }

        public final void onProgressChanged(WebView webView, int i) {
            ActivityH5BottomSheetDialog activityH5BottomSheetDialog = ActivityH5BottomSheetDialog.this;
            if (i < 100) {
                ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setVisibility(0);
                ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setProgress(i);
            } else {
                ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setProgress(i);
                ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setVisibility(4);
            }
        }
    }

    public static final icmdnblx bindData$lambda$0(View view, icmdnblx insets) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(insets, "insets");
        vacysoft.rayksgxt rayksgxtVarIkhwpfjl = insets.vmkneqpo.ikhwpfjl(7);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarIkhwpfjl, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        view.setPadding(rayksgxtVarIkhwpfjl.vmkneqpo, 0, rayksgxtVarIkhwpfjl.ameqpsol, rayksgxtVarIkhwpfjl.rayksgxt);
        return insets;
    }

    public final void callJs(String str, Object obj) {
        String json = new Gson().toJson(obj);
        mhneqsgj.ihpsofjb ihpsofjbVar = this.jsAccessEntrace;
        if (ihpsofjbVar != null) {
            ihpsofjbVar.cmnpsoju(str, new String[]{json});
        }
    }

    private final void initWebView() {
        rcwepsjb rcwepsjbVar;
        imynwpfb imynwpfbVar;
        FrameLayout frameLayout;
        com.just.agentweb.ikhwpfjl ikhwpfjlVar;
        mhneqsgj.adhwqgfj adhwqgfjVar;
        mhneqsgj.adhwqgfj adhwqgfjVar2;
        mhneqsgj.adhwqgfj adhwqgfjVar3;
        mhneqsgj.adhwqgfj adhwqgfjVar4;
        mhneqsgj.adhwqgfj adhwqgfjVar5;
        mhneqsgj.adhwqgfj adhwqgfjVar6;
        mhneqsgj.adhwqgfj adhwqgfjVar7;
        mhneqsgj.adhwqgfj adhwqgfjVar8;
        mhneqsgj.adhwqgfj adhwqgfjVar9;
        mhneqsgj.adhwqgfj adhwqgfjVar10;
        ((iadhwegf) ((BaseDialogFragment) this).mBinding).vmkneqpo.setBackgroundColor(0);
        ((iadhwegf) ((BaseDialogFragment) this).mBinding).cmnpsoju.setBackgroundColor(0);
        mhneqsgj.irdyhqob irdyhqobVar = new mhneqsgj.irdyhqob(getActivity());
        irdyhqobVar.setBackgroundColor(0);
        irdyhqobVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.mAgentWebView = irdyhqobVar;
        AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = AgentWeb.ameqpsol(this).vmkneqpo(((iadhwegf) ((BaseDialogFragment) this).mBinding).cmnpsoju, new FrameLayout.LayoutParams(-1, -1)).vmkneqpo();
        mhneqsgj.irdyhqob irdyhqobVar2 = this.mAgentWebView;
        AgentWeb.vmkneqpo vmkneqpoVar = cmnpsojuVarVmkneqpo.vmkneqpo;
        vmkneqpoVar.adhwqgfj = irdyhqobVar2;
        vmkneqpoVar.ivramyku = this.mWebChromeClient;
        vmkneqpoVar.rayksgxt = this.mWebViewClient;
        AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
        rayksgxtVarVmkneqpo.vmkneqpo();
        rayksgxtVarVmkneqpo.vmkneqpo();
        AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
        this.mAgentWeb = agentWeb;
        mhneqsgj.adhwqgfj adhwqgfjVar11 = agentWeb.ameqpsol;
        WebSettings webSettings = adhwqgfjVar11 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar11).vmkneqpo : null;
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(true);
        }
        AgentWeb agentWeb2 = this.mAgentWeb;
        WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar10 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar10).vmkneqpo;
        if (webSettings2 != null) {
            webSettings2.setAllowFileAccessFromFileURLs(true);
        }
        AgentWeb agentWeb3 = this.mAgentWeb;
        WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar9 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo;
        if (webSettings3 != null) {
            webSettings3.setAllowUniversalAccessFromFileURLs(true);
        }
        AgentWeb agentWeb4 = this.mAgentWeb;
        WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar8 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
        if (webSettings4 != null) {
            webSettings4.setUseWideViewPort(true);
        }
        AgentWeb agentWeb5 = this.mAgentWeb;
        WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar7 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
        if (webSettings5 != null) {
            webSettings5.setDomStorageEnabled(true);
        }
        AgentWeb agentWeb6 = this.mAgentWeb;
        WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar6 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
        if (webSettings6 != null) {
            webSettings6.setAllowFileAccess(true);
        }
        AgentWeb agentWeb7 = this.mAgentWeb;
        WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar5 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
        if (webSettings7 != null) {
            webSettings7.setDefaultTextEncodingName("UTF-8");
        }
        AgentWeb agentWeb8 = this.mAgentWeb;
        WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar4 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
        if (webSettings8 != null) {
            webSettings8.setMixedContentMode(0);
        }
        AgentWeb agentWeb9 = this.mAgentWeb;
        WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar3 = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
        if (webSettings9 != null) {
            webSettings9.setCacheMode(-1);
        }
        AgentWeb agentWeb10 = this.mAgentWeb;
        WebSettings webSettings10 = (agentWeb10 == null || (adhwqgfjVar2 = agentWeb10.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
        if (webSettings10 != null) {
            webSettings10.setDatabaseEnabled(true);
        }
        AgentWeb agentWeb11 = this.mAgentWeb;
        WebSettings webSettings11 = (agentWeb11 == null || (adhwqgfjVar = agentWeb11.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
        if (webSettings11 != null) {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            webSettings11.setDatabasePath(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getFilesDir().getAbsolutePath());
        }
        AgentWeb agentWeb12 = this.mAgentWeb;
        this.jsAccessEntrace = agentWeb12 != null ? agentWeb12.cmnpsoju() : null;
        AgentWeb agentWeb13 = this.mAgentWeb;
        if (agentWeb13 != null && (ikhwpfjlVar = agentWeb13.rcmdsgjl) != null) {
            ikhwpfjlVar.cmnpsoju(this, "android");
        }
        AgentWeb agentWeb14 = this.mAgentWeb;
        if (agentWeb14 != null && (imynwpfbVar = agentWeb14.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
            frameLayout.setBackgroundColor(0);
        }
        AgentWeb agentWeb15 = this.mAgentWeb;
        if (agentWeb15 == null || (rcwepsjbVar = agentWeb15.rmykpgbt) == null) {
            return;
        }
        rcwepsjbVar.vmkneqpo(this.h5Url);
    }

    private final void runJavascriptOnMain(irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplAmeqpsol = androidx.lifecycle.irdyhqob.ameqpsol(this);
        kotlinx.coroutines.scheduling.cmnpsoju cmnpsojuVar = irayejlu.vmkneqpo;
        iramdesf.cdhnwfbx(lifecycleCoroutineScopeImplAmeqpsol, kotlinx.coroutines.internal.ircmdwst.vmkneqpo.ircdkpjt(), null, new C٠٢٠٧1(vmkneqpoVar, null), 2);
    }

    public void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        LinearLayout linearLayout = ((iadhwegf) ((BaseDialogFragment) this).mBinding).vmkneqpo;
        com.netease.nimlib.j.vmkneqpo vmkneqpoVar = new com.netease.nimlib.j.vmkneqpo(29);
        WeakHashMap weakHashMap = androidx.core.view.vmnepjlt.vmkneqpo;
        androidx.core.view.vmnepjlt.vrmdykex.icdkqoxt(linearLayout, vmkneqpoVar);
        androidx.core.view.vmnepjlt.ikhwpfjl.ameqpsol(((iadhwegf) ((BaseDialogFragment) this).mBinding).vmkneqpo);
        String str = this.h5Url;
        if (str == null || kotlin.text.rachnptu.rmykpgbt(str)) {
            dismissAllowingStateLoss();
        } else {
            initWebView();
        }
    }

    @JavascriptInterface
    public final void closeDialog() {
        runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog.closeDialog.1
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                ActivityH5BottomSheetDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void enterVoiceRoom(final String str) {
        if (str != null) {
            runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog$enterVoiceRoom$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    FragmentManager supportFragmentManager = this.rayksgxt.requireActivity().getSupportFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "requireActivity().supportFragmentManager");
                    EnterVoiceRoomUtils.cmnpsoju(supportFragmentManager, str, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
    }

    @JavascriptInterface
    public final void exitActivity() {
        runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog.exitActivity.1
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                ActivityH5BottomSheetDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void getConfig() {
        String strConcat = "bearer ".concat(RetrofitManager.ivramyku());
        mdhnqpfx.cmnpsoju.vmkneqpo.getClass();
        String strVmkneqpo = mdhnqpfx.cmnpsoju.vmkneqpo.vmkneqpo();
        if (strVmkneqpo == null) {
            strVmkneqpo = "";
        }
        String str = RetrofitManager.ameqpsol;
        if (str == null) {
            str = "";
        }
        String strCmnpsoju = mdhnqpfx.cmnpsoju.vmkneqpo.cmnpsoju();
        String str2 = str;
        String strAmeqpsol = mdhnqpfx.cmnpsoju.vmkneqpo.ameqpsol();
        String strIvramyku = mdhnqpfx.cmnpsoju.vmkneqpo.ivramyku();
        String str3 = strIvramyku != null ? strIvramyku : "";
        String strCmnpsoju2 = RetrofitManager.cmnpsoju();
        String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
        String strVmkneqpo2 = RetrofitManager.vmkneqpo();
        String str4 = Build.BRAND;
        String str5 = Build.MODEL;
        callJs("getAppRequestHeaders", new ichnqpsf(strConcat, strVmkneqpo, str2, strCmnpsoju, strAmeqpsol, str3, strCmnpsoju2, "", strValueOf, "", strVmkneqpo2, ivdykwfb.cmnpsoju.irdyhqob(str4, str5), 206, 9, "waaw", Long.valueOf(System.currentTimeMillis()), mdhnqpfx.cmnpsoju.vmkneqpo.ikhwpfjl(), "", "", str5, str4, mdhnqpfx.cmnpsoju.ikhwpfjl));
    }

    public ivdyfjbu.vmkneqpo getDefaultViewModelCreationExtras() {
        return ivdyfjbu.vmkneqpo.vmkneqpo.cmnpsoju;
    }

    public int getGravity() {
        return 80;
    }

    @JavascriptInterface
    public final void getLangCode() {
        runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog.getLangCode.1
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                mdhnqpfx.cmnpsoju.vmkneqpo.getClass();
                ActivityH5BottomSheetDialog.this.callJs("getLangCode", new vknwsglu(mdhnqpfx.cmnpsoju.vmkneqpo.ivramyku()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void goActivity(final Boolean bool, final String routerPath) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(routerPath, "routerPath");
        runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog.goActivity.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    this.dismissAllowingStateLoss();
                }
                imdkhjlx.vmkneqpo vmkneqpoVarCmnpsoju = imdkhjlx.vmkneqpo.cmnpsoju();
                String str = routerPath;
                vmkneqpoVarCmnpsoju.getClass();
                imdkhjlx.vmkneqpo.vmkneqpo(str).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void goCPDetail(final String userId) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(userId, "userId");
        runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog.goCPDetail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", userId);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void goOtherUserInfo(final String userId) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(userId, "userId");
        runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog.goOtherUserInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                cmpsfbxt.vrmdykex.ivramyku("/module_main/activity/otherUserIfo").withString("userId", userId).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void isShowTopBar(final String str) {
        runJavascriptOnMain(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>(this) { // from class: com.voiceroom.ui.dialog.ActivityH5BottomSheetDialog.isShowTopBar.1
            public final /* synthetic */ ActivityH5BottomSheetDialog ivramyku;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.ivramyku = this;
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                String str2 = str;
                boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, "SHOW");
                ActivityH5BottomSheetDialog activityH5BottomSheetDialog = this.ivramyku;
                if (zVmkneqpo) {
                    ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setVisibility(0);
                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, "HIDE")) {
                    ((iadhwegf) ((BaseDialogFragment) activityH5BottomSheetDialog).mBinding).ameqpsol.setVisibility(4);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public void onDestroyView() {
        mhneqsgj.vmnepjlt vmnepjltVar;
        AgentWeb agentWeb = this.mAgentWeb;
        if (agentWeb != null && (vmnepjltVar = agentWeb.ihpsofjb) != null) {
            vmnepjltVar.vmkneqpo();
        }
        AgentWeb agentWeb2 = this.mAgentWeb;
        if (agentWeb2 != null) {
            agentWeb2.vmkneqpo();
        }
        mhneqsgj.irdyhqob irdyhqobVar = this.mAgentWebView;
        if (irdyhqobVar != null) {
            irdyhqobVar.destroy();
            irdyhqobVar.setLayerType(0, (Paint) null);
        }
        this.mAgentWeb = null;
        this.mAgentWebView = null;
        this.jsAccessEntrace = null;
        super.onDestroyView();
    }

    public void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        ivmyhnfx.vmkneqpo(window);
        window.setLayout(-1, (int) (getResources().getDisplayMetrics().heightPixels * 0.7f));
    }

    public Boolean useBottom() {
        return Boolean.TRUE;
    }

    public iadhwegf getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_activity_h5_bottom_sheet, viewGroup, false);
        int i = R.id.fl_webview_container;
        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_webview_container, linearLayoutInflate);
        if (frameLayoutIcdkqoxt != null) {
            i = R.id.progress_bar;
            ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.progress_bar, linearLayoutInflate);
            if (progressBarIcdkqoxt != null) {
                return new iadhwegf(linearLayoutInflate, frameLayoutIcdkqoxt, progressBarIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }
}