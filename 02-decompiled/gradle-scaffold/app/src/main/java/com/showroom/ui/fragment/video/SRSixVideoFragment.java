package com.showroom.ui.fragment.video;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.showroom.ui.view.SRMultiVideoMicSeatLayout;
import dykhpgtu.iadhwegf;
import icdyhqxu.vmkneqpo;
import kotlin.reflect.cdhnwfbx;

public final class SRSixVideoFragment extends SRMultiVideoFragment<iadhwegf> {
    @Override // com.voiceroom.base.BaseFragment
    public final vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_six_video, (ViewGroup) null, false);
        SRMultiVideoMicSeatLayout sRMultiVideoMicSeatLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.srSixVideoMicSeatLayout, constraintLayoutInflate);
        if (sRMultiVideoMicSeatLayoutIcdkqoxt != null) {
            return new iadhwegf(constraintLayoutInflate, sRMultiVideoMicSeatLayoutIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.srSixVideoMicSeatLayout)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.ui.fragment.video.SRMultiVideoFragment
    public final SRMultiVideoMicSeatLayout iamdjlxu() {
        SRMultiVideoMicSeatLayout sRMultiVideoMicSeatLayout = ((iadhwegf) vrahqpbl()).cmnpsoju;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(sRMultiVideoMicSeatLayout, "mBinding.srSixVideoMicSeatLayout");
        return sRMultiVideoMicSeatLayout;
    }

    @Override // com.showroom.ui.fragment.video.SRMultiVideoFragment
    public final com.showroom.ui.view.vmkneqpo vradeblt() {
        com.showroom.ui.view.vmkneqpo.rayksgxt.getClass();
        return com.showroom.ui.view.vmkneqpo.vrmdykex;
    }
}