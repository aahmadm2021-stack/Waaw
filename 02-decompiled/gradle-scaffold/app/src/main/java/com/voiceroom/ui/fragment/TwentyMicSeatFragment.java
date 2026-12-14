package com.voiceroom.ui.fragment;

import android.content.Context;
import android.view.ViewGroup;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.widgets.layoutmanager.TwentyMicGridLayoutManager;
import rykwsojt.dykhepgf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class TwentyMicSeatFragment extends VoiceRoomMicFragment {
    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment
    public final void ircdkpjt(String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null || seatsTypeVmkneqpo != SeatsType.Guild_20 || this.ikhwpfjl == seatsTypeVmkneqpo) {
            return;
        }
        this.ikhwpfjl = seatsTypeVmkneqpo;
        dykhepgf dykhepgfVarVrahqpbl = vrahqpbl();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        dykhepgfVarVrahqpbl.cmnpsoju.setLayoutManager(new TwentyMicGridLayoutManager(contextRequireContext));
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment, com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        super.vknwsglu();
        dykhepgf dykhepgfVarVrahqpbl = vrahqpbl();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        dykhepgfVarVrahqpbl.cmnpsoju.setLayoutManager(new TwentyMicGridLayoutManager(contextRequireContext));
        dykhepgf dykhepgfVarVrahqpbl2 = vrahqpbl();
        ViewGroup.LayoutParams layoutParams = vrahqpbl().cmnpsoju.getLayoutParams();
        layoutParams.height = -2;
        dykhepgfVarVrahqpbl2.cmnpsoju.setLayoutParams(layoutParams);
    }
}