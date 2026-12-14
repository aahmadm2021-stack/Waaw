package com.showroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.ui.viewmodel.anim.SRSendLuckyBagAnimViewModel;
import dykhpgtu.ivknsgbu;
import kotlin.reflect.cdhnwfbx;

public final class SRSendLuckyBagAnimFragment extends ShowRoomBaseFragment<SRSendLuckyBagAnimViewModel, ivknsgbu> {
    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_send_lucky_bag_anim, (ViewGroup) null, false);
        if (cdhnwfbx.icdkqoxt(R.id.svga_lucky_bag, constraintLayoutInflate) != null) {
            return new ivknsgbu(constraintLayoutInflate, 1);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.svga_lucky_bag)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<SRSendLuckyBagAnimViewModel> irmysgfb() {
        return SRSendLuckyBagAnimViewModel.class;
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