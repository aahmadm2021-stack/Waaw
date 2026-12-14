package com.voiceroom.ui.fragment.voiceroomPreview.chat;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.voiceroom.base.BaseFragment;
import icdyhqxu.vmkneqpo;
import java.util.ArrayList;
import kotlin.reflect.cdhnwfbx;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rykwsojt.ivaepsbu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public class VoiceRoomChatPreviewFragment extends BaseFragment<ivaepsbu> {
    public final ArrayList<Integer> ikhwpfjl = new ArrayList<>();

    @Override // com.voiceroom.base.BaseFragment
    public final vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_voice_room_chat_preview, (ViewGroup) null, false);
        MagicIndicator magicIndicatorIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.voice_room_mi_voice_room_chat, linearLayoutInflate);
        if (magicIndicatorIcdkqoxt != null) {
            return new ivaepsbu(linearLayoutInflate, magicIndicatorIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(R.id.voice_room_mi_voice_room_chat)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ArrayList<Integer> arrayList = this.ikhwpfjl;
        arrayList.clear();
        arrayList.add(R.string.voiceroom_text_all);
        arrayList.add(R.string.voiceroom_text_chat);
        arrayList.add(R.string.voiceroom_text_gift);
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(getContext());
        vmkneqpoVar.setAdapter(new imkwgobt.vmkneqpo(this));
        vrahqpbl().cmnpsoju.setNavigator(vmkneqpoVar);
        vrahqpbl().cmnpsoju.vmkneqpo(0);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}