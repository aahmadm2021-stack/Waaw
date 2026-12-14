package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.webview.RuleWebView;
import com.voiceroom.base.BaseFragment;
import java.util.Arrays;
import kotlin.jvm.internal.cdhnwfbx;
import mdhnqpfx.adhwqgfj;
import mhneqsgj.cmhnepox;
import rykwsojt.ivhnwsfx;

public final class SendLuckyBagRulesFragment extends BaseFragment<ivhnwsfx> {
    public final vmkneqpo ikhwpfjl = new vmkneqpo();

    public static final class vmkneqpo extends cmhnepox {
        public vmkneqpo() {
        }

        public final void onProgressChanged(WebView webView, int i) {
            super/*mhneqsgj.ivmyhnfx*/.onProgressChanged(webView, i);
            ProgressBar progressBar = SendLuckyBagRulesFragment.this.vrahqpbl().cmnpsoju;
            cdhnwfbx.ivramyku(progressBar, "mBinding.pbH5");
            hnqsgjbt.adhwqgfj(progressBar, i < 100);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_send_lucky_bag_rules, (ViewGroup) null, false);
        int i = R.id.pb_h5;
        ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pb_h5, constraintLayoutInflate);
        if (progressBarIcdkqoxt != null) {
            i = R.id.tv_title;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                i = R.id.view_bg;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_bg, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.webView;
                    RuleWebView ruleWebViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.webView, constraintLayoutInflate);
                    if (ruleWebViewIcdkqoxt != null) {
                        return new ivhnwsfx(constraintLayoutInflate, progressBarIcdkqoxt, viewIcdkqoxt, ruleWebViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ivhnwsfx ivhnwsfxVarVrahqpbl = vrahqpbl();
        String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
        if (str == null) {
            str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
            Context context = adhwqgfj.vmkneqpo;
            if (context == null) {
                cdhnwfbx.vrdkhpbx("sContext");
                throw null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
            cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
            String string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
            if (string != null) {
                str = string;
            }
            com.example.module_net.http.vmkneqpo.cmnpsoju = str;
        }
        ivhnwsfxVarVrahqpbl.rayksgxt.loadUrl(str.concat("rules/lucky-bag.html"));
        RuleWebView ruleWebView = vrahqpbl().rayksgxt;
        ruleWebView.setBackgroundColor(0);
        ruleWebView.getBackground().setAlpha(0);
        vrahqpbl().rayksgxt.setWebChromeClient(this.ikhwpfjl);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}