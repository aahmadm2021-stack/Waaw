package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.widget.webview.RuleWebView;
import java.util.Arrays;
import kotlin.jvm.internal.cdhnwfbx;
import vadyqpsf.rachnptu;

public final class PkRankingRuleDialog extends BaseDialogFragment<rachnptu> {
    public final void bindData() {
        ((rachnptu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new vrmdykex(this, 2));
        RuleWebView ruleWebView = ((rachnptu) ((BaseDialogFragment) this).mBinding).ameqpsol;
        String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
        if (str == null) {
            str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
            Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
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
        ruleWebView.loadUrl(str.concat("rules/pk-ranking.html"));
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_dialog_pk_ranking_rule, viewGroup, false);
        int i = R.id.iv_pk_ranking_rule_dismiss;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_rule_dismiss, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.tv_pk_ranking_rule_title;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_rule_title, constraintLayoutInflate) != null) {
                i = R.id.wb_pk_ranking_rule;
                RuleWebView ruleWebViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wb_pk_ranking_rule, constraintLayoutInflate);
                if (ruleWebViewIcdkqoxt != null) {
                    return new rachnptu(constraintLayoutInflate, imageViewIcdkqoxt, ruleWebViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}