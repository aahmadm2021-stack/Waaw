package com.example.common.view.web;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.cdhnwfbx;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.android.billingclient.api.Purchase;
import com.example.common.utils.ApiPoint;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.log.L;
import com.example.common.view.dialog.myweqsfj;
import com.example.common.widget.NavigationBarHeightView;
import com.example.common.widget.StatusBarView;
import com.example.module_net.http.RetrofitManager;
import com.example.module_net.response.PriceListBean;
import com.example.module_net.response.UserBean;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.just.agentweb.AgentWeb;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.base.BaseActivity;
import irckwqgf.rmykpgbt;
import ivrknqgj.rmdnweqx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.cmykqsjt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.irayejlu;
import mhneqsgj.cmhnepox;
import mhneqsgj.imykhjxu;
import mhneqsgj.imynwpfb;
import mhneqsgj.irdyhqob;
import mhneqsgj.ivcywqou;
import mhneqsgj.rcwepsjb;
import mhneqsgj.vmnepjlt;
import org.greenrobot.eventbus.ThreadMode;
import rcmqpgjt.ichnqpsf;
import rcmqpgjt.icmdnblx;
import rcmqpgjt.vcdkgjlt;
import rcmqpgjt.vknwsglu;

public class H5WebActivity extends BaseActivity<akeqsjxt.vmkneqpo> {

    public static final /* synthetic */ int f٧٥٨٩ircmdwst = 0;

    public String f٧٥٩١cmdkheqj;

    public imykhjxu f٧٥٩٢ihpsofjb;

    public String f٧٥٩٣irdyhqob;

    public irdyhqob f٧٥٩٥rmdnweqx;

    public AgentWeb f٧٥٩٦rmykpgbt;

    public final ViewModelLazy f٧٥٩٨vrmdykex;

    public final String f٧٥٩٧vrdkhpbx = "android";

    public final String f٧٥٩٩vryhnwqf = "H5WebActivity";

    public final vmkneqpo f٧٥٩٠cdhnwfbx = new vmkneqpo();

    public final cmnpsoju f٧٥٩٤rachnptu = new cmnpsoju();

    public static final class ameqpsol extends cdhnwfbx {
        public ameqpsol() {
            super(true);
        }

        @Override // androidx.activity.cdhnwfbx
        public final void vmkneqpo() {
            H5WebActivity h5WebActivity = H5WebActivity.this;
            irdyhqob irdyhqobVar = h5WebActivity.f٧٥٩٥rmdnweqx;
            if (irdyhqobVar == null || !irdyhqobVar.canGoBack()) {
                h5WebActivity.finish();
                return;
            }
            irdyhqob irdyhqobVar2 = h5WebActivity.f٧٥٩٥rmdnweqx;
            if (irdyhqobVar2 != null) {
                irdyhqobVar2.goBack();
            }
        }
    }

    public static final class rayksgxt implements neqsfblt, ihpsofjb {

        public final /* synthetic */ Lambda f٧٦٣٠vmkneqpo;

        public rayksgxt(rmykpgbt rmykpgbtVar) {
            this.f٧٦٣٠vmkneqpo = (Lambda) rmykpgbtVar;
        }

        @Override // androidx.lifecycle.neqsfblt
        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.f٧٦٣٠vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.f٧٦٣٠vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.f٧٦٣٠vmkneqpo.hashCode();
        }

        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.f٧٦٣٠vmkneqpo;
        }
    }

    public static final class vmkneqpo extends cmhnepox {
        public vmkneqpo() {
        }

        public final void onProgressChanged(WebView webView, int i) {
            H5WebActivity h5WebActivity = H5WebActivity.this;
            if (i >= 100) {
                ProgressBar progressBar = h5WebActivity.adynwesg().adhwqgfj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(progressBar, "mBinding.pbH5");
                hnqsgjbt.adhwqgfj(progressBar, false);
            } else {
                ProgressBar progressBar2 = h5WebActivity.adynwesg().adhwqgfj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(progressBar2, "mBinding.pbH5");
                hnqsgjbt.adhwqgfj(progressBar2, true);
                h5WebActivity.adynwesg().adhwqgfj.setProgress(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public H5WebActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.f٧٥٩٨vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(H5WebViewModel.class), new irckwqgf.vmkneqpo<androidx.lifecycle.cmhnepox>() { // from class: com.example.common.view.web.H5WebActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            public final Object invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.example.common.view.web.H5WebActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            public final Object invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.example.common.view.web.H5WebActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    @SafeVarargs
    public final void dkqsgfxu(String str, Object obj) {
        String json = new Gson().toJson(obj);
        L.vrmdykex(this.f٧٥٩٩vryhnwqf, com.voiceroom.ui.dialog.cmnpsoju.rmdnweqx("callJsmethod=", str, "  pairs=", json));
        mhneqsgj.ihpsofjb ihpsofjbVar = this.f٧٥٩٢ihpsofjb;
        if (ihpsofjbVar != null) {
            ihpsofjbVar.cmnpsoju(str, new String[]{json});
        }
    }

    @JavascriptInterface
    public final void enterVoiceRoom(final String str) {
        if (str == null) {
            return;
        }
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.enterVoiceRoom.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                FragmentManager supportFragmentManager = H5WebActivity.this.getSupportFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                EnterVoiceRoomUtils.cmnpsoju(supportFragmentManager, str, "", null, null, 24);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void exitActivity() {
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.exitActivity.1
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                L.vrmdykex(h5WebActivity.f٧٥٩٩vryhnwqf, "exitActivity");
                h5WebActivity.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void getConfig() {
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.getConfig.1
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                L.vrmdykex(h5WebActivity.f٧٥٩٩vryhnwqf, "getConfig");
                h5WebActivity.ircdkpjt();
                String strConcat = "bearer ".concat(RetrofitManager.ivramyku());
                mdhnqpfx.cmnpsoju.f١١٥٦٣vmkneqpo.getClass();
                String strVmkneqpo = mdhnqpfx.cmnpsoju.vmkneqpo.vmkneqpo();
                String str = strVmkneqpo == null ? "" : strVmkneqpo;
                String str2 = RetrofitManager.f٨٢٨١ameqpsol;
                String str3 = str2 == null ? "" : str2;
                String strCmnpsoju = mdhnqpfx.cmnpsoju.vmkneqpo.cmnpsoju();
                String strAmeqpsol = mdhnqpfx.cmnpsoju.vmkneqpo.ameqpsol();
                String strIvramyku = mdhnqpfx.cmnpsoju.vmkneqpo.ivramyku();
                String str4 = strIvramyku == null ? "" : strIvramyku;
                String strCmnpsoju2 = RetrofitManager.cmnpsoju();
                String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
                String strVmkneqpo2 = RetrofitManager.vmkneqpo();
                String str5 = Build.BRAND;
                String str6 = Build.MODEL;
                h5WebActivity.dkqsgfxu("getAppRequestHeaders", new ichnqpsf(strConcat, str, str3, strCmnpsoju, strAmeqpsol, str4, strCmnpsoju2, "", strValueOf, "", strVmkneqpo2, ivdykwfb.cmnpsoju.irdyhqob(str5, str6), 206, 9, "waaw", Long.valueOf(System.currentTimeMillis()), mdhnqpfx.cmnpsoju.vmkneqpo.ikhwpfjl(), mdhnqpfx.cmnpsoju.vmkneqpo.adhwqgfj(), mdhnqpfx.cmnpsoju.vmkneqpo.rayksgxt(), str6, str5, mdhnqpfx.cmnpsoju.f١١٥٦٠ikhwpfjl));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void getLangCode() {
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.getLangCode.1
            {
                super(0);
            }

            public final Object invoke() {
                mdhnqpfx.cmnpsoju.f١١٥٦٣vmkneqpo.getClass();
                H5WebActivity.this.dkqsgfxu("getLangCode", new vknwsglu(mdhnqpfx.cmnpsoju.vmkneqpo.ivramyku()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Resources getResources() {
        Resources resources = super/*androidx.appcompat.app.AppCompatActivity*/.getResources();
        Configuration configuration = new Configuration();
        configuration.setToDefaults();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return resources;
    }

    @JavascriptInterface
    public final void getVersion() {
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.getVersion.1
            {
                super(0);
            }

            public final Object invoke() {
                mdhnqpfx.cmnpsoju.f١١٥٦٣vmkneqpo.getClass();
                H5WebActivity.this.dkqsgfxu("getAppVersion", new vcdkgjlt(mdhnqpfx.cmnpsoju.vmkneqpo.vmkneqpo()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void goActivity(final Boolean bool, final String str) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(str, "routerPath");
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.goActivity.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                StringBuilder sb = new StringBuilder("goActivity");
                Boolean bool2 = bool;
                sb.append(bool2);
                sb.append("==");
                String str2 = str;
                sb.append(str2);
                L.vrmdykex(h5WebActivity.f٧٥٩٩vryhnwqf, sb.toString());
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool2, Boolean.TRUE)) {
                    h5WebActivity.finish();
                }
                cmpsfbxt.vrmdykex.ihpsofjb(str2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void goCPDetail(final String str) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(str, "userId");
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.goCPDetail.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void goNewH5WebActivity(final boolean z, final String str) {
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.goNewH5WebActivity.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                StringBuilder sb = new StringBuilder("goNewH5WebActivity");
                boolean z2 = z;
                sb.append(z2);
                sb.append("==");
                String str2 = str;
                sb.append(str2);
                L.vrmdykex(h5WebActivity.f٧٥٩٩vryhnwqf, sb.toString());
                cmpsfbxt.vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", h5WebActivity.f٧٥٩١cmdkheqj, ImagesContract.URL, str2);
                if (z2) {
                    h5WebActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void goOtherUserInfo(final String str) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(str, "userId");
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.goOtherUserInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                cmpsfbxt.vrmdykex.ivramyku("/module_main/activity/otherUserIfo").withString("userId", str).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final cdhnwfbx iadhwegf() {
        return new ameqpsol();
    }

    public final H5WebViewModel ircdkpjt() {
        return (H5WebViewModel) this.f٧٥٩٨vrmdykex.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void irmysgfb(irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImplAmeqpsol = androidx.lifecycle.irdyhqob.ameqpsol(this);
        kotlinx.coroutines.scheduling.cmnpsoju cmnpsojuVar = irayejlu.vmkneqpo;
        iramdesf.cdhnwfbx(lifecycleCoroutineScopeImplAmeqpsol, kotlinx.coroutines.internal.ircmdwst.vmkneqpo.ircdkpjt(), (CoroutineStart) null, new H5WebActivity$runJavascriptOnMain$1(vmkneqpoVar, null), 2);
    }

    @JavascriptInterface
    public final void isFullScreen(final String str) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(str, SessionDescription.ATTR_TYPE);
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.isFullScreen.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                String str2 = h5WebActivity.f٧٥٩٩vryhnwqf;
                StringBuilder sb = new StringBuilder("isFullScreen:");
                String str3 = str;
                sb.append(str3);
                L.vrmdykex(str2, sb.toString());
                h5WebActivity.adynwesg().ivramyku.setVisibility(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str3, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? 0 : 8);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void isShowTopBar(final String str) {
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.isShowTopBar.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                String str2 = h5WebActivity.f٧٥٩٩vryhnwqf;
                StringBuilder sb = new StringBuilder("isShowTopBar");
                String str3 = str;
                sb.append(str3);
                L.vrmdykex(str2, sb.toString());
                if ("SHOW".equals(str3)) {
                    h5WebActivity.adynwesg().cmnpsoju.setVisibility(0);
                    h5WebActivity.adynwesg().ikhwpfjl.setVisibility(0);
                } else {
                    h5WebActivity.adynwesg().cmnpsoju.setVisibility(8);
                    h5WebActivity.adynwesg().ikhwpfjl.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        Integer numVmkneqpo = mdhnqpfx.ameqpsol.vmkneqpo(-2, "LANGUAFE");
        if (numVmkneqpo.intValue() != -2) {
            rcmwqgoj.ameqpsol.cmnpsoju(numVmkneqpo.intValue(), getApplicationContext());
        }
        super.onCreate(bundle);
    }

    public final void onDestroy() {
        vmnepjlt vmnepjltVar;
        super.onDestroy();
        try {
            AgentWeb agentWeb = this.f٧٥٩٦rmykpgbt;
            if (agentWeb != null && (vmnepjltVar = agentWeb.ihpsofjb) != null) {
                vmnepjltVar.vmkneqpo();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.f٧٥٩٦rmykpgbt = null;
        this.f٧٥٩٥rmdnweqx = null;
    }

    @JavascriptInterface
    public final void onDownloadPicture(final boolean z, final String str) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(str, "picture");
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.onDownloadPicture.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                int i = H5WebActivity.f٧٥٨٩ircmdwst;
                H5WebActivity h5WebActivity = H5WebActivity.this;
                H5WebViewModel h5WebViewModelIrcdkpjt = h5WebActivity.ircdkpjt();
                Context applicationContext = h5WebActivity.getApplicationContext();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(applicationContext, "applicationContext");
                H5WebViewModel.rayksgxt rayksgxtVar = new H5WebViewModel.rayksgxt(z, str);
                if (Build.VERSION.SDK_INT >= 29 || rykwepso.vmkneqpo.checkSelfPermission(applicationContext, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(applicationContext2, "context.applicationContext");
                    h5WebViewModelIrcdkpjt.adhwqgfj(applicationContext2, rayksgxtVar);
                } else {
                    h5WebViewModelIrcdkpjt.f٧٦٤١cmdkheqj = rayksgxtVar;
                    h5WebViewModelIrcdkpjt.f٧٦٤٠adhwqgfj.ihpsofjb(kotlin.cdhnwfbx.vmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @JavascriptInterface
    public final void openPayChannel(final String str) {
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.openPayChannel.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                StringBuilder sb = new StringBuilder("openPayChannel");
                String str2 = str;
                sb.append(str2);
                L.vrmdykex(h5WebActivity.f٧٥٩٩vryhnwqf, sb.toString());
                final H5WebViewModel h5WebViewModelIrcdkpjt = h5WebActivity.ircdkpjt();
                UserBean.f٨٢٩٦rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                String strRcmdsgjl = userBeanAmeqpsol != null ? userBeanAmeqpsol.rcmdsgjl() : null;
                if (str2 != null && str2.length() != 0) {
                    h5WebViewModelIrcdkpjt.ikhwpfjl(true);
                    rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().rahnofbx(strRcmdsgjl, str2), new rmykpgbt<iamdkhob.cmnpsoju<List<? extends PriceListBean>>, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebViewModel$openPayChannel$1
                        {
                            super(1);
                        }

                        public final Object invoke(Object obj) {
                            String strRayksgxt;
                            List list;
                            iamdkhob.cmnpsoju cmnpsojuVar = (iamdkhob.cmnpsoju) obj;
                            final PriceListBean priceListBean = (cmnpsojuVar == null || (list = (List) cmnpsojuVar.cmnpsoju()) == null) ? null : (PriceListBean) kotlin.collections.neqsfblt.rmkwqpsb(list);
                            final H5WebViewModel h5WebViewModel = h5WebViewModelIrcdkpjt;
                            if (priceListBean == null || (strRayksgxt = priceListBean.rayksgxt()) == null || strRayksgxt.length() == 0) {
                                int i = H5WebViewModel.f٧٦٣٩rmykpgbt;
                                h5WebViewModel.ikhwpfjl(false);
                            } else {
                                kotlin.rayksgxt rayksgxtVar = ApiPoint.f٦٩٠٠vmkneqpo;
                                ApiPoint.vmkneqpo("Google充值", "H5-创建订单:" + priceListBean.getId());
                                myweqsfj myweqsfjVar = (myweqsfj) h5WebViewModel.f٧٦٤٣irdyhqob.getValue();
                                rmykpgbt<String, kotlin.cdhnwfbx> rmykpgbtVar = new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebViewModel$openPayChannel$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    public final Object invoke(Object obj2) {
                                        kotlin.rayksgxt rayksgxtVar2 = StringExtKt.f٧٠٠٤vmkneqpo;
                                        String strConcat = "From=H5Recharge".concat("&");
                                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(strConcat, "<this>");
                                        final String strConcat2 = strConcat.concat("packageName=Waaw");
                                        nesgojbt.vmkneqpo vmkneqpoVarVmkneqpo = RetrofitManager2.vmkneqpo();
                                        final PriceListBean priceListBean2 = priceListBean;
                                        rmdnweqx rmdnweqxVarIrahqgxt = vmkneqpoVarVmkneqpo.irahqgxt(priceListBean2.getId(), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, strConcat2, (String) obj2);
                                        final H5WebViewModel h5WebViewModel2 = h5WebViewModel;
                                        rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(rmdnweqxVarIrahqgxt, new rmykpgbt<iamdkhob.cmnpsoju<icmdnblx>, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebViewModel.openPayChannel.1.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            public final Object invoke(Object obj3) {
                                                icmdnblx icmdnblxVar;
                                                iamdkhob.cmnpsoju cmnpsojuVar2 = (iamdkhob.cmnpsoju) obj3;
                                                if (cmnpsojuVar2 != null && (icmdnblxVar = (icmdnblx) cmnpsojuVar2.cmnpsoju()) != null) {
                                                    String strVmkneqpo = icmdnblxVar.vmkneqpo();
                                                    if (strVmkneqpo == null) {
                                                        strVmkneqpo = priceListBean2.rayksgxt();
                                                    }
                                                    if (strVmkneqpo != null && strVmkneqpo.length() != 0) {
                                                        kotlin.rayksgxt rayksgxtVar3 = ApiPoint.f٦٩٠٠vmkneqpo;
                                                        ApiPoint.vmkneqpo("Google充值", "H5-创建订单成功:" + strVmkneqpo + "_" + icmdnblxVar.cmnpsoju());
                                                        H5WebViewModel h5WebViewModel3 = h5WebViewModel2;
                                                        myweqsfj myweqsfjVar2 = (myweqsfj) h5WebViewModel3.f٧٦٤٣irdyhqob.getValue();
                                                        String strCmnpsoju = icmdnblxVar.cmnpsoju();
                                                        if (strCmnpsoju == null) {
                                                            strCmnpsoju = "";
                                                        }
                                                        myweqsfjVar2.cmnpsoju(strVmkneqpo, StringExtKt.irdyhqob(strConcat2, strCmnpsoju), h5WebViewModel3.f٧٦٤٥rmdnweqx);
                                                    }
                                                }
                                                return kotlin.cdhnwfbx.vmkneqpo;
                                            }
                                        }, null, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebViewModel.openPayChannel.1.1.2
                                            {
                                                super(0);
                                            }

                                            public final Object invoke() {
                                                int i2 = H5WebViewModel.f٧٦٣٩rmykpgbt;
                                                h5WebViewModel2.ikhwpfjl(false);
                                                return kotlin.cdhnwfbx.vmkneqpo;
                                            }
                                        }, true, 18), h5WebViewModel2.f٦٨٥٢rayksgxt);
                                        return kotlin.cdhnwfbx.vmkneqpo;
                                    }
                                };
                                myweqsfjVar.getClass();
                                myweqsfj.vmkneqpo(rmykpgbtVar);
                            }
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebViewModel$openPayChannel$2
                        {
                            super(2);
                        }

                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj).intValue();
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj((String) obj2, "<anonymous parameter 1>");
                            int i = H5WebViewModel.f٧٦٣٩rmykpgbt;
                            h5WebViewModelIrcdkpjt.ikhwpfjl(false);
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    }, null, true, 20), h5WebViewModelIrcdkpjt.f٦٨٥٢rayksgxt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.activity_h5_web, (ViewGroup) null, false);
        int i = R.id.cl_H5_title;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_H5_title, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.flTitleBack;
            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flTitleBack, constraintLayoutInflate);
            if (frameLayoutIcdkqoxt != null) {
                i = R.id.flWebViewH5;
                FrameLayout frameLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flWebViewH5, constraintLayoutInflate);
                if (frameLayoutIcdkqoxt2 != null) {
                    i = R.id.imgTitleBack;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgTitleBack, constraintLayoutInflate) != null) {
                        i = R.id.navigationBar;
                        NavigationBarHeightView navigationBarHeightView = (NavigationBarHeightView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.navigationBar, constraintLayoutInflate);
                        if (navigationBarHeightView != null) {
                            i = R.id.pb_h5;
                            ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pb_h5, constraintLayoutInflate);
                            if (progressBarIcdkqoxt != null) {
                                i = R.id.sbv_title_bar;
                                StatusBarView statusBarView = (StatusBarView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate);
                                if (statusBarView != null) {
                                    i = R.id.tvTitle;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        return new akeqsjxt.vmkneqpo(constraintLayoutInflate, constraintLayoutIcdkqoxt, frameLayoutIcdkqoxt, frameLayoutIcdkqoxt2, navigationBarHeightView, progressBarIcdkqoxt, statusBarView, textViewIcdkqoxt);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(com.example.common.event.vmkneqpo<?> vmkneqpoVar) {
        mhneqsgj.ihpsofjb ihpsofjbVar;
        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar != null ? vmkneqpoVar.f٦٨٩٠vmkneqpo : null, "app/pay/success") || (ihpsofjbVar = this.f٧٥٩٢ihpsofjb) == null) {
            return;
        }
        ihpsofjbVar.cmnpsoju("payState", new String[]{"success"});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void rkepsjbu() throws NullPointerException {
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
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        int i = 1;
        mdkepoxu(true);
        adynwesg().vrmdykex.setText(this.f٧٥٩١cmdkheqj);
        irdyhqob irdyhqobVar = new irdyhqob(this);
        this.f٧٥٩٥rmdnweqx = irdyhqobVar;
        irdyhqobVar.setBackgroundColor(0);
        irdyhqob irdyhqobVar2 = this.f٧٥٩٥rmdnweqx;
        if (irdyhqobVar2 != null) {
            irdyhqobVar2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.view_h5_load_error, (ViewGroup) null, false);
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_load_again, constraintLayoutInflate);
        if (textViewIcdkqoxt == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.tv_load_again)));
        }
        textViewIcdkqoxt.setOnClickListener(new com.example.common.view.web.vmkneqpo(this, i));
        AgentWeb.cmnpsoju cmnpsojuVarVmkneqpo = new AgentWeb.vmkneqpo(this).vmkneqpo(adynwesg().rayksgxt, new FrameLayout.LayoutParams(-1, -1)).vmkneqpo();
        irdyhqob irdyhqobVar3 = this.f٧٥٩٥rmdnweqx;
        AgentWeb.vmkneqpo vmkneqpoVar = cmnpsojuVarVmkneqpo.vmkneqpo;
        vmkneqpoVar.adhwqgfj = irdyhqobVar3;
        vmkneqpoVar.ivramyku = this.f٧٥٩٠cdhnwfbx;
        vmkneqpoVar.rayksgxt = this.f٧٥٩٤rachnptu;
        vmkneqpoVar.irdyhqob = constraintLayoutInflate;
        AgentWeb.rayksgxt rayksgxtVarVmkneqpo = cmnpsojuVarVmkneqpo.vmkneqpo();
        rayksgxtVarVmkneqpo.vmkneqpo();
        rayksgxtVarVmkneqpo.vmkneqpo();
        AgentWeb agentWeb = rayksgxtVarVmkneqpo.vmkneqpo;
        this.f٧٥٩٦rmykpgbt = agentWeb;
        mhneqsgj.adhwqgfj adhwqgfjVar9 = agentWeb.ameqpsol;
        WebSettings webSettings = adhwqgfjVar9 != null ? ((mhneqsgj.vmkneqpo) adhwqgfjVar9).vmkneqpo : null;
        if (webSettings != null) {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        }
        AgentWeb agentWeb2 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings2 = (agentWeb2 == null || (adhwqgfjVar8 = agentWeb2.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar8).vmkneqpo;
        if (webSettings2 != null) {
            webSettings2.setJavaScriptEnabled(true);
        }
        AgentWeb agentWeb3 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings3 = (agentWeb3 == null || (adhwqgfjVar7 = agentWeb3.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar7).vmkneqpo;
        if (webSettings3 != null) {
            webSettings3.setAllowFileAccessFromFileURLs(true);
        }
        AgentWeb agentWeb4 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings4 = (agentWeb4 == null || (adhwqgfjVar6 = agentWeb4.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar6).vmkneqpo;
        if (webSettings4 != null) {
            webSettings4.setAllowUniversalAccessFromFileURLs(true);
        }
        AgentWeb agentWeb5 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings5 = (agentWeb5 == null || (adhwqgfjVar5 = agentWeb5.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar5).vmkneqpo;
        if (webSettings5 != null) {
            webSettings5.setUseWideViewPort(true);
        }
        AgentWeb agentWeb6 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings6 = (agentWeb6 == null || (adhwqgfjVar4 = agentWeb6.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar4).vmkneqpo;
        if (webSettings6 != null) {
            webSettings6.setDomStorageEnabled(true);
        }
        AgentWeb agentWeb7 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings7 = (agentWeb7 == null || (adhwqgfjVar3 = agentWeb7.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar3).vmkneqpo;
        if (webSettings7 != null) {
            webSettings7.setAllowFileAccess(true);
        }
        AgentWeb agentWeb8 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings8 = (agentWeb8 == null || (adhwqgfjVar2 = agentWeb8.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar2).vmkneqpo;
        if (webSettings8 != null) {
            webSettings8.setDefaultTextEncodingName(C.UTF8_NAME);
        }
        AgentWeb agentWeb9 = this.f٧٥٩٦rmykpgbt;
        WebSettings webSettings9 = (agentWeb9 == null || (adhwqgfjVar = agentWeb9.ameqpsol) == null) ? null : ((mhneqsgj.vmkneqpo) adhwqgfjVar).vmkneqpo;
        if (webSettings9 != null) {
            webSettings9.setMixedContentMode(0);
        }
        AgentWeb agentWeb10 = this.f٧٥٩٦rmykpgbt;
        this.f٧٥٩٢ihpsofjb = agentWeb10 != null ? agentWeb10.cmnpsoju() : null;
        AgentWeb agentWeb11 = this.f٧٥٩٦rmykpgbt;
        if (agentWeb11 != null && (ikhwpfjlVar = agentWeb11.rcmdsgjl) != null) {
            ikhwpfjlVar.cmnpsoju(this, this.f٧٥٩٧vrdkhpbx);
        }
        AgentWeb agentWeb12 = this.f٧٥٩٦rmykpgbt;
        if (agentWeb12 != null && (imynwpfbVar = agentWeb12.cmnpsoju) != null && (frameLayout = imynwpfbVar.cmdkheqj) != null) {
            frameLayout.setBackgroundColor(0);
        }
        AgentWeb agentWeb13 = this.f٧٥٩٦rmykpgbt;
        if (agentWeb13 == null || (rcwepsjbVar = agentWeb13.rmykpgbt) == null) {
            return;
        }
        rcwepsjbVar.vmkneqpo(this.f٧٥٩٣irdyhqob);
    }

    @JavascriptInterface
    public final void setTopBarTitle(final String str) {
        if (str == null) {
            return;
        }
        irmysgfb(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity.setTopBarTitle.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                H5WebActivity h5WebActivity = H5WebActivity.this;
                String str2 = h5WebActivity.f٧٥٩٩vryhnwqf;
                StringBuilder sb = new StringBuilder("isShowTopBar");
                String str3 = str;
                sb.append(str3);
                L.vrmdykex(str2, sb.toString());
                h5WebActivity.adynwesg().vrmdykex.setText(str3);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vrahqpbl() throws IllegalStateException, IllegalArgumentException {
        akeqsjxt.vmkneqpo vmkneqpoVarAdynwesg = adynwesg();
        vmkneqpoVarAdynwesg.ameqpsol.setOnClickListener(new com.example.common.view.web.vmkneqpo(this, 0));
        H5WebViewModel h5WebViewModelIrcdkpjt = ircdkpjt();
        h5WebViewModelIrcdkpjt.f٧٦٤٤ivramyku.adhwqgfj(this, new rayksgxt(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity$initListener$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                this.f٧٦١٥rayksgxt.rmykpgbt(((Boolean) obj).booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        H5WebViewModel h5WebViewModelIrcdkpjt2 = ircdkpjt();
        h5WebViewModelIrcdkpjt2.f٧٦٤٠adhwqgfj.adhwqgfj(this, new rayksgxt(new rmykpgbt<kotlin.cdhnwfbx, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity$initListener$3
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.fragment.app.FragmentActivity, com.example.common.view.web.H5WebActivity] */
            public final Object invoke(Object obj) {
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj((kotlin.cdhnwfbx) obj, "it");
                final ?? r0 = this.f٧٦١٦rayksgxt;
                new cykhqpso.vmkneqpo((FragmentActivity) r0).cmnpsoju(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).ivramyku(new icdkhsol.vmkneqpo() { // from class: com.example.common.view.web.cmnpsoju
                    public final void rayksgxt(final boolean z, ArrayList arrayList, ArrayList arrayList2) {
                        final H5WebActivity h5WebActivity = r0;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(h5WebActivity, "this$0");
                        irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity$initListener$3$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public final Object invoke() {
                                int i = H5WebActivity.f٧٥٨٩ircmdwst;
                                H5WebActivity h5WebActivity2 = h5WebActivity;
                                H5WebViewModel h5WebViewModelIrcdkpjt3 = h5WebActivity2.ircdkpjt();
                                Context applicationContext = h5WebActivity2.getApplicationContext();
                                kotlin.jvm.internal.cdhnwfbx.ivramyku(applicationContext, "applicationContext");
                                H5WebViewModel.rayksgxt rayksgxtVar = h5WebViewModelIrcdkpjt3.f٧٦٤١cmdkheqj;
                                if (rayksgxtVar != null) {
                                    h5WebViewModelIrcdkpjt3.f٧٦٤١cmdkheqj = null;
                                    if (z) {
                                        Context applicationContext2 = applicationContext.getApplicationContext();
                                        kotlin.jvm.internal.cdhnwfbx.ivramyku(applicationContext2, "context.applicationContext");
                                        h5WebViewModelIrcdkpjt3.adhwqgfj(applicationContext2, rayksgxtVar);
                                    } else {
                                        h5WebViewModelIrcdkpjt3.ivramyku(applicationContext, false);
                                    }
                                }
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        int i = H5WebActivity.f٧٥٨٩ircmdwst;
                        h5WebActivity.irmysgfb(vmkneqpoVar);
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        H5WebViewModel h5WebViewModelIrcdkpjt3 = ircdkpjt();
        h5WebViewModelIrcdkpjt3.f٧٦٤٢ikhwpfjl.adhwqgfj(this, new rayksgxt(new rmykpgbt<H5WebViewModel.ameqpsol, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity$initListener$4
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                H5WebViewModel.ameqpsol ameqpsolVar = (H5WebViewModel.ameqpsol) obj;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(ameqpsolVar, "it");
                this.f٧٦١٩rayksgxt.dkqsgfxu("onDownloadPictureCallback", cmykqsjt.ivramyku(new Pair[]{new Pair("success", Boolean.valueOf(ameqpsolVar.f٧٦٤٨vmkneqpo)), new Pair("message", ameqpsolVar.f٧٦٤٧cmnpsoju)}));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        H5WebViewModel h5WebViewModelIrcdkpjt4 = ircdkpjt();
        h5WebViewModelIrcdkpjt4.f٧٦٤٦vrmdykex.adhwqgfj(this, new rayksgxt(new rmykpgbt<Purchase, kotlin.cdhnwfbx>() { // from class: com.example.common.view.web.H5WebActivity$initListener$5
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Purchase purchase = (Purchase) obj;
                if (purchase != null && purchase.rayksgxt() == 1) {
                    FragmentManager supportFragmentManager = this.f٧٦٢٠rayksgxt.getSupportFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                    String strCmnpsoju = purchase.cmnpsoju();
                    Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("PayOrderStatusDialog");
                    if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                        ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/pay_order_state", "orderId", strCmnpsoju, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "PayOrderStatusDialog");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void idywqpfx() {
    }

    public static final class cmnpsoju extends ivcywqou {
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        }
    }
}