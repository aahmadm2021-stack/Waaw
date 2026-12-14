package com.showroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ircmdwst;
import com.example.common.utils.hnqsgjbt;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.anwgbxtu;
import icdyhqxu.vmkneqpo;
import kotlin.reflect.cdhnwfbx;

public final class SRGiftTopBannerFragment extends BaseFragment<anwgbxtu> {
    @Override // com.voiceroom.base.BaseFragment
    public final vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_gift_top_banner_valentines, (ViewGroup) null, false);
        int i = R.id.cl_progress_parent;
        if (cdhnwfbx.icdkqoxt(R.id.cl_progress_parent, constraintLayoutInflate) != null) {
            i = R.id.cl_valentines_layout;
            if (cdhnwfbx.icdkqoxt(R.id.cl_valentines_layout, constraintLayoutInflate) != null) {
                i = R.id.iv_bg;
                if (cdhnwfbx.icdkqoxt(R.id.iv_bg, constraintLayoutInflate) != null) {
                    i = R.id.iv_box;
                    if (cdhnwfbx.icdkqoxt(R.id.iv_box, constraintLayoutInflate) != null) {
                        i = R.id.iv_click_close_view;
                        if (cdhnwfbx.icdkqoxt(R.id.iv_click_close_view, constraintLayoutInflate) != null) {
                            i = R.id.iv_click_open_layout;
                            if (cdhnwfbx.icdkqoxt(R.id.iv_click_open_layout, constraintLayoutInflate) != null) {
                                i = R.id.iv_close_view_box;
                                if (cdhnwfbx.icdkqoxt(R.id.iv_close_view_box, constraintLayoutInflate) != null) {
                                    i = R.id.iv_icon_love;
                                    if (cdhnwfbx.icdkqoxt(R.id.iv_icon_love, constraintLayoutInflate) != null) {
                                        i = R.id.progress_bar_cp;
                                        if (cdhnwfbx.icdkqoxt(R.id.progress_bar_cp, constraintLayoutInflate) != null) {
                                            i = R.id.tv_content;
                                            if (cdhnwfbx.icdkqoxt(R.id.tv_content, constraintLayoutInflate) != null) {
                                                i = R.id.tv_current_level;
                                                if (cdhnwfbx.icdkqoxt(R.id.tv_current_level, constraintLayoutInflate) != null) {
                                                    i = R.id.tv_level_progress;
                                                    if (cdhnwfbx.icdkqoxt(R.id.tv_level_progress, constraintLayoutInflate) != null) {
                                                        i = R.id.tv_next_level;
                                                        if (cdhnwfbx.icdkqoxt(R.id.tv_next_level, constraintLayoutInflate) != null) {
                                                            return new anwgbxtu(constraintLayoutInflate);
                                                        }
                                                    }
                                                }
                                            }
                                        }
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

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(constraintLayout, false);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
    }
}