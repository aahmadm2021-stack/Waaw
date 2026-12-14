package com.voiceroom.ui.fragment.cp;

import android.content.Context;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.ui.fragment.VoiceRoomMicFragment;
import kotlin.jvm.internal.cdhnwfbx;
import rykwsojt.dykhepgf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class CPMicSeatFragment extends VoiceRoomMicFragment {
    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment
    public final void ircdkpjt(String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null || !CPMicSeatLayoutFragment.class.equals(seatsTypeVmkneqpo.ivramyku) || this.ikhwpfjl == seatsTypeVmkneqpo) {
            return;
        }
        this.ikhwpfjl = seatsTypeVmkneqpo;
        dykhepgf dykhepgfVarVrahqpbl = vrahqpbl();
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        dykhepgfVarVrahqpbl.cmnpsoju.setLayoutManager(seatsTypeVmkneqpo.ikhwpfjl.invoke(contextRequireContext));
    }
}