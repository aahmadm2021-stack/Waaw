package com.voiceroom.ui.fragment.agencysign;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.mdyhesol;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyAgencySignFragment extends BaseFragment<mdyhesol> {
    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_agency_sign, (ViewGroup) null, false);
        int i = R.id.tv_enter;
        TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_enter, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tv_wait_enter;
            if (cdhnwfbx.icdkqoxt(R.id.tv_wait_enter, constraintLayoutInflate) != null) {
                return new mdyhesol(constraintLayoutInflate, textViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencyAgencySignFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                FragmentActivity activity = this.rayksgxt.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}