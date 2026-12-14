package com.voiceroom.ui.fragment.voiceroomTopBar;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.voiceroom.base.BaseFragment;
import icdyhqxu.vmkneqpo;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.rcmynsbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTopBarPkRankingFragment extends BaseFragment<rcmynsbx> {
    @Override // com.voiceroom.base.BaseFragment
    public final vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_top_bar_pk_ranking, (ViewGroup) null, false);
        int i = R.id.banner_ranking;
        if (cdhnwfbx.icdkqoxt(R.id.banner_ranking, constraintLayoutInflate) != null) {
            i = R.id.iv_ranking_list;
            if (cdhnwfbx.icdkqoxt(R.id.iv_ranking_list, constraintLayoutInflate) != null) {
                i = R.id.iv_ranking_list_bg;
                if (cdhnwfbx.icdkqoxt(R.id.iv_ranking_list_bg, constraintLayoutInflate) != null) {
                    return new rcmynsbx(constraintLayoutInflate);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        vrahqpbl().vmkneqpo.setOnClickListener((View.OnClickListener) null);
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rcmynsbx rcmynsbxVarVrahqpbl = vrahqpbl();
        rcmynsbxVarVrahqpbl.vmkneqpo.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(10));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}