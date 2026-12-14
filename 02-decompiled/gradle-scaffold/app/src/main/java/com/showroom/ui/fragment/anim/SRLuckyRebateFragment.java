package com.showroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.example.common.widget.vap.VapAnimView;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.ui.viewmodel.anim.rayksgxt;
import dykhpgtu.adynwesg;

public final class SRLuckyRebateFragment extends ShowRoomBaseFragment<rayksgxt, adynwesg> {
    /* JADX WARN: Multi-variable type inference failed */
    public final void dyhsfjxt() {
        if (((adynwesg) vrahqpbl()).cmnpsoju.getChildCount() == 0) {
            return;
        }
        int childCount = ((adynwesg) vrahqpbl()).cmnpsoju.getChildCount();
        for (int i = 0; i < childCount; i++) {
            VapAnimView childAt = ((adynwesg) vrahqpbl()).cmnpsoju.getChildAt(i);
            if (childAt instanceof VapAnimView) {
                childAt.ikhwpfjl();
            }
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_lucky_rebate, (ViewGroup) null, false);
        if (frameLayoutInflate == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = frameLayoutInflate;
        return new adynwesg(frameLayout, frameLayout);
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<rayksgxt> irmysgfb() {
        return rayksgxt.class;
    }

    public final void onDestroy() {
        super.onDestroy();
        dyhsfjxt();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        dyhsfjxt();
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        dyhsfjxt();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}