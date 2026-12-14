package com.voiceroom.ui.fragment.voiceroomPreview.chat;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.irdyhqob;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.voiceroom.base.BaseFragment;
import icdyhqxu.vmkneqpo;
import kotlin.reflect.cdhnwfbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTwentyChatPreviewFragment extends BaseFragment<irdyhqob> {
    @Override // com.voiceroom.base.BaseFragment
    public final vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_preview_twenty_text_chat, (ViewGroup) null, false);
        View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.bg_view_line, linearLayoutInflate);
        if (viewIcdkqoxt == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(R.id.bg_view_line)));
        }
        return new irdyhqob(4, viewIcdkqoxt, linearLayoutInflate);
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