package com.voiceroom.ui.fragment.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.rhneqgoj;
import icdyhqxu.vmkneqpo;
import kotlin.reflect.cdhnwfbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomFloatingButtonPreviewFragment extends BaseFragment<rhneqgoj> {
    @Override // com.voiceroom.base.BaseFragment
    public final vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_floating_button_preview, (ViewGroup) null, false);
        int i = R.id.iv_act_rocket;
        if (cdhnwfbx.icdkqoxt(R.id.iv_act_rocket, linearLayoutInflate) != null) {
            i = R.id.iv_game_list;
            if (cdhnwfbx.icdkqoxt(R.id.iv_game_list, linearLayoutInflate) != null) {
                i = R.id.progress_bar_act_rocket;
                if (cdhnwfbx.icdkqoxt(R.id.progress_bar_act_rocket, linearLayoutInflate) != null) {
                    return new rhneqgoj((ViewGroup) linearLayoutInflate, 2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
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