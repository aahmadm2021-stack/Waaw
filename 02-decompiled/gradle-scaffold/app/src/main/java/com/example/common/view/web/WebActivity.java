package com.example.common.view.web;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.irdyhqob;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.hnqsgjbt;
import androidx.fragment.app.FragmentActivity;
import com.example.common.utils.pictureSelector.cmdkheqj;
import com.gyf.immersionbar.BarHide;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;

public final class WebActivity extends AppCompatActivity implements vrmdykex {

    public static final vmkneqpo f٧٦٧٢ihpsofjb = new vmkneqpo(null);

    public ProgressBar f٧٦٧٣adhwqgfj;

    public String f٧٦٧٤cmdkheqj;

    public TextView f٧٦٧٥ikhwpfjl;

    public View f٧٦٧٦irdyhqob;

    public WebView f٧٦٧٧ivramyku;

    public long f٧٦٧٨rmdnweqx;

    public ValueCallback<Uri[]> f٧٦٧٩rmykpgbt;

    public FrameLayout f٧٦٨٠vrmdykex;

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }

        public static void vmkneqpo(vmkneqpo vmkneqpoVar, FragmentActivity fragmentActivity, String str, String str2, int i) {
            vmkneqpoVar.getClass();
            if (str == null || str.length() == 0) {
                return;
            }
            Intent intent = new Intent(fragmentActivity, WebActivity.class);
            intent.putExtra("key_url", str);
            intent.putExtra("key_title", str2);
            intent.putExtra("key_navigation", false);
            intent.putExtra("key_green_mode", false);
            rykwepso.vmkneqpo.startActivity(fragmentActivity, intent, null);
        }
    }

    public static final void adynwesg(WebActivity webActivity, long j, Uri[] uriArr) {
        ValueCallback<Uri[]> valueCallback;
        if (j == webActivity.f٧٦٧٨rmdnweqx && (valueCallback = webActivity.f٧٦٧٩rmykpgbt) != null) {
            webActivity.f٧٦٧٩rmykpgbt = null;
            valueCallback.onReceiveValue(uriArr);
        }
    }

    @JavascriptInterface
    public final void finishForJs() {
        finish();
    }

    @Override // com.example.common.view.web.vrmdykex
    public final void icmykgfx(ValueCallback<Uri[]> valueCallback) throws Exception {
        ValueCallback<Uri[]> valueCallback2 = this.f٧٦٧٩rmykpgbt;
        if (valueCallback2 != null) {
            this.f٧٦٧٩rmykpgbt = null;
            valueCallback2.onReceiveValue((Object) null);
        }
        if (valueCallback == null) {
            return;
        }
        long j = this.f٧٦٧٨rmdnweqx + 1;
        this.f٧٦٧٨rmdnweqx = j;
        this.f٧٦٧٩rmykpgbt = valueCallback;
        cmdkheqj.cmnpsoju(this, 0, false, 0, null, false, false, 0.0f, 0.0f, null, null, new ikhwpfjl(j, this), 32762);
    }

    @Override // com.example.common.view.web.vrmdykex
    public final void ivhgbltu(String str) {
        if (mdhnqpfx.ivramyku.cmnpsoju(str) || mdhnqpfx.ivramyku.ameqpsol(this.f٧٦٧٤cmdkheqj)) {
            return;
        }
        TextView textView = this.f٧٦٧٥ikhwpfjl;
        if (textView != null) {
            textView.setText(str);
        } else {
            cdhnwfbx.vrdkhpbx("mTitle");
            throw null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        boolean booleanExtra = getIntent().getBooleanExtra("key_green_mode", false);
        if (booleanExtra) {
            irdyhqob.vmkneqpo(this);
            hnqsgjbt hnqsgjbtVar = new hnqsgjbt(getWindow(), getWindow().getDecorView());
            hnqsgjbtVar.cmnpsoju(false);
            hnqsgjbtVar.vmkneqpo(false);
        }
        setContentView(R.layout.activity_web);
        if (getIntent().getStringExtra("key_url") != null) {
            stringExtra = getIntent().getStringExtra("key_url");
            cdhnwfbx.ameqpsol(stringExtra);
        } else {
            stringExtra = null;
        }
        if (getIntent().getStringExtra("key_title") != null) {
            this.f٧٦٧٤cmdkheqj = getIntent().getStringExtra("key_title");
        }
        View viewFindViewById = findViewById(R.id.includedWeb);
        cdhnwfbx.ivramyku(viewFindViewById, "findViewById(R.id.includedWeb)");
        setTitleView(viewFindViewById);
        boolean booleanExtra2 = getIntent().getBooleanExtra("key_navigation", false);
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        rdywejbl.cmnpsoju cmnpsojuVar = adhwqgfjVarRachnptu.vrdkhpbx;
        int i = cmnpsojuVar.rachnptu;
        cmnpsojuVar.cdhnwfbx = true;
        cmnpsojuVar.rachnptu = i;
        adhwqgfjVarRachnptu.icdkqoxt = true;
        if (booleanExtra2) {
            cmnpsojuVar.vrmdykex = true;
            adhwqgfjVarRachnptu.ikhwpfjl(BarHide.ivramyku);
            View view = this.f٧٦٧٦irdyhqob;
            if (view == null) {
                cdhnwfbx.vrdkhpbx("titleView");
                throw null;
            }
            view.setVisibility(8);
        } else {
            if (!booleanExtra) {
                adhwqgfjVarRachnptu.vryhnwqf(true);
                adhwqgfjVarRachnptu.cmdkheqj(R.color.color_FFFFFF);
                adhwqgfjVarRachnptu.rmdnweqx(true);
                adhwqgfjVarRachnptu.vrdkhpbx.rayksgxt = rykwepso.vmkneqpo.getColor(adhwqgfjVarRachnptu.rayksgxt, R.color.color_FFFFFF);
            }
            View view2 = this.f٧٦٧٦irdyhqob;
            if (view2 == null) {
                cdhnwfbx.vrdkhpbx("titleView");
                throw null;
            }
            view2.setVisibility(0);
        }
        findViewById(R.id.clTitle).setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_FFFFFF, this));
        findViewById(R.id.sbv_title_bar).setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_FFFFFF, this));
        hnqsgjbt hnqsgjbtVar2 = new hnqsgjbt(getWindow(), getWindow().getDecorView());
        hnqsgjbtVar2.cmnpsoju(true);
        hnqsgjbtVar2.vmkneqpo(true);
        adhwqgfjVarRachnptu.vrmdykex();
        WebView webViewFindViewById = findViewById(R.id.mWebView);
        cdhnwfbx.ivramyku(webViewFindViewById, "findViewById(R.id.mWebView)");
        this.f٧٦٧٧ivramyku = webViewFindViewById;
        ProgressBar progressBarFindViewById = findViewById(R.id.mProgress);
        cdhnwfbx.ivramyku(progressBarFindViewById, "findViewById(R.id.mProgress)");
        this.f٧٦٧٣adhwqgfj = progressBarFindViewById;
        TextView textViewFindViewById = findViewById(R.id.tvTitle);
        cdhnwfbx.ivramyku(textViewFindViewById, "findViewById(R.id.tvTitle)");
        this.f٧٦٧٥ikhwpfjl = textViewFindViewById;
        FrameLayout frameLayoutFindViewById = findViewById(R.id.flTitleBack);
        cdhnwfbx.ivramyku(frameLayoutFindViewById, "findViewById(R.id.flTitleBack)");
        this.f٧٦٨٠vrmdykex = frameLayoutFindViewById;
        findViewById(R.id.imgTitleBack).setImageResource(R.mipmap.icon_back_black);
        TextView textView = this.f٧٦٧٥ikhwpfjl;
        if (textView == null) {
            cdhnwfbx.vrdkhpbx("mTitle");
            throw null;
        }
        textView.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        FrameLayout frameLayout = this.f٧٦٨٠vrmdykex;
        if (frameLayout == null) {
            cdhnwfbx.vrdkhpbx("flTitleBack");
            throw null;
        }
        frameLayout.setOnClickListener(new com.example.common.view.web.vmkneqpo(this, 2));
        if (booleanExtra) {
            ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.cl_web_all);
            if (constraintLayoutFindViewById != null) {
                constraintLayoutFindViewById.setBackgroundResource(R.drawable.theme_bg_page2);
            }
            TextView textView2 = this.f٧٦٧٥ikhwpfjl;
            if (textView2 == null) {
                cdhnwfbx.vrdkhpbx("mTitle");
                throw null;
            }
            textView2.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_FFFFFF, this));
            ImageView imageViewFindViewById = findViewById(R.id.imgTitleBack);
            if (imageViewFindViewById != null) {
                imageViewFindViewById.setColorFilter(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_FFFFFF, this));
            }
            rcdeqgof().setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.transparent, this));
        }
        rcdeqgof().clearCache(true);
        rcdeqgof().clearHistory();
        WebSettings settings = rcdeqgof().getSettings();
        cdhnwfbx.ivramyku(settings, "mWebView.settings");
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setCacheMode(-1);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(true);
        rcdeqgof().setHorizontalScrollBarEnabled(false);
        rcdeqgof().setVerticalScrollbarOverlay(true);
        rcdeqgof().setScrollBarStyle(33554432);
        rcdeqgof().setWebChromeClient(new ivramyku(this));
        rcdeqgof().setWebViewClient(new adhwqgfj(this));
        rcdeqgof().addJavascriptInterface(this, "CuteeBridge");
        settings.setCacheMode(-1);
        settings.setMixedContentMode(0);
        if (mdhnqpfx.ivramyku.ameqpsol(stringExtra) && mdhnqpfx.ivramyku.cmnpsoju(stringExtra)) {
            rcdeqgof().loadUrl(stringExtra);
        }
        if (mdhnqpfx.ivramyku.ameqpsol(this.f٧٦٧٤cmdkheqj)) {
            TextView textView3 = this.f٧٦٧٥ikhwpfjl;
            if (textView3 != null) {
                textView3.setText(this.f٧٦٧٤cmdkheqj);
            } else {
                cdhnwfbx.vrdkhpbx("mTitle");
                throw null;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() {
        ValueCallback<Uri[]> valueCallback = this.f٧٦٧٩rmykpgbt;
        if (valueCallback != null) {
            this.f٧٦٧٩rmykpgbt = null;
            valueCallback.onReceiveValue((Object) null);
        }
        super.onDestroy();
    }

    public final WebView rcdeqgof() {
        WebView webView = this.f٧٦٧٧ivramyku;
        if (webView != null) {
            return webView;
        }
        cdhnwfbx.vrdkhpbx("mWebView");
        throw null;
    }

    public final void setTitleView(View view) {
        cdhnwfbx.adhwqgfj(view, "<set-?>");
        this.f٧٦٧٦irdyhqob = view;
    }

    @Override // com.example.common.view.web.vrmdykex
    public final void vmnepjlt(int i) {
        if (i == 100) {
            ProgressBar progressBar = this.f٧٦٧٣adhwqgfj;
            if (progressBar != null) {
                progressBar.setVisibility(8);
                return;
            } else {
                cdhnwfbx.vrdkhpbx("mProgress");
                throw null;
            }
        }
        ProgressBar progressBar2 = this.f٧٦٧٣adhwqgfj;
        if (progressBar2 == null) {
            cdhnwfbx.vrdkhpbx("mProgress");
            throw null;
        }
        if (progressBar2.getVisibility() == 8) {
            ProgressBar progressBar3 = this.f٧٦٧٣adhwqgfj;
            if (progressBar3 == null) {
                cdhnwfbx.vrdkhpbx("mProgress");
                throw null;
            }
            progressBar3.setVisibility(0);
        }
        ProgressBar progressBar4 = this.f٧٦٧٣adhwqgfj;
        if (progressBar4 != null) {
            progressBar4.setProgress(i);
        } else {
            cdhnwfbx.vrdkhpbx("mProgress");
            throw null;
        }
    }
}