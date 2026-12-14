package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.activity.BaseUIActivity;
import dykhpgtu.vmdynsjx;

public final class ChatSearchActivity extends BaseUIActivity<com.wanxing.module_main.present.ivramyku, vmdynsjx> implements irmdqstu.ikhwpfjl {
    public final ivrchsgj.vmkneqpo adynwesg() {
        return new com.wanxing.module_main.present.ivramyku(this);
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.chat_activity_search, (ViewGroup) null, false);
        int i = R.id.imgTitleBack;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgTitleBack, constraintLayoutInflate) != null) {
            i = R.id.line;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.sbv_title_bar;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate) != null) {
                    i = R.id.search_input;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.search_input, constraintLayoutInflate) != null) {
                        i = R.id.title_bg;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bg, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            i = R.id.tv_search;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_search, constraintLayoutInflate) != null) {
                                return new vmdynsjx(constraintLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, 1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void rkepsjbu() {
    }
}