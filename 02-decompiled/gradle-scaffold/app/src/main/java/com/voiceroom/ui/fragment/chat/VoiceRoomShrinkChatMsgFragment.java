package com.voiceroom.ui.fragment.chat;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import dykhpgtu.rmwqpsgb;
import irckwqgf.rmykpgbt;
import irmyhnqs.ameqpsol;
import irmyhnqs.ivramyku;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomShrinkChatMsgFragment extends BaseFragment<rmwqpsgb> implements ivramyku {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkChatMsgFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkChatMsgFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final String vrmdykex = "micChatMsgFragmentTag";

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public static final void ircdkpjt(VoiceRoomShrinkChatMsgFragment voiceRoomShrinkChatMsgFragment, String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null) {
            ikhwpfjl.vmkneqpo(R.string.voiceroom_text_mic_mode_error);
            return;
        }
        FragmentManager childFragmentManager = voiceRoomShrinkChatMsgFragment.getChildFragmentManager();
        String str2 = voiceRoomShrinkChatMsgFragment.vrmdykex;
        Fragment fragmentIvhgbltu = childFragmentManager.ivhgbltu(str2);
        Class cls = fragmentIvhgbltu != null ? fragmentIvhgbltu.getClass() : null;
        Class<? extends Fragment> cls2 = seatsTypeVmkneqpo.adhwqgfj;
        if (cdhnwfbx.vmkneqpo(cls, cls2)) {
            return;
        }
        if (fragmentIvhgbltu != null || voiceRoomShrinkChatMsgFragment.getParentFragmentManager().ivhgbltu("VoiceRoomTwentyChatMsgFragment") != null) {
            voiceRoomShrinkChatMsgFragment.idywqpfx();
        }
        FragmentManager childFragmentManager2 = voiceRoomShrinkChatMsgFragment.getChildFragmentManager();
        childFragmentManager2.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(childFragmentManager2);
        vmkneqpoVar2.vrmdykex(str2, R.id.fragment_chat_msg_wrapper, cls2);
        vmkneqpoVar2.rmykpgbt(true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_chat_msg_shrink, (ViewGroup) null, false);
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fragment_chat_msg_wrapper, frameLayoutInflate) != null) {
            return new rmwqpsgb(frameLayoutInflate, 4);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(R.id.fragment_chat_msg_wrapper)));
    }

    @Override // irmyhnqs.ivramyku
    public final void idywqpfx() {
        irmyhnqs.vmkneqpo vmkneqpoVarIvhgbltu = getParentFragmentManager().ivhgbltu("VoiceRoomTwentyChatMsgFragment");
        if (vmkneqpoVarIvhgbltu instanceof irmyhnqs.vmkneqpo) {
            vmkneqpoVarIvhgbltu.icmykgfx(new VoiceRoomShrinkChatMsgFragment$hideTwentyChatMsg$1(this, vmkneqpoVarIvhgbltu));
            return;
        }
        if (vmkneqpoVarIvhgbltu == null) {
            irmysgfb();
            return;
        }
        FragmentManager parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(parentFragmentManager);
        vmkneqpoVar.rachnptu(vmkneqpoVarIvhgbltu);
        vmkneqpoVar.rmykpgbt(true);
        irmysgfb();
    }

    public final void irmysgfb() {
        List listIvramyku = requireActivity().getSupportFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "requireActivity().supportFragmentManager.fragments");
        rcmdsgjl.ivramyku(listIvramyku, irmyhnqs.rayksgxt.class, new rmykpgbt<irmyhnqs.rayksgxt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkChatMsgFragment$dispatchFoldUpState$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irmyhnqs.rayksgxt rayksgxtVar) {
                irmyhnqs.rayksgxt it = rayksgxtVar;
                cdhnwfbx.adhwqgfj(it, "it");
                it.myweqsfj();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // irmyhnqs.ivramyku
    public final void vhneqgbt(int i) {
        if (getParentFragmentManager().ivhgbltu("VoiceRoomTwentyChatMsgFragment") != null) {
            return;
        }
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.rayksgxt = R.id.voice_room_twenty_chat_msg;
        List listIvramyku = requireActivity().getSupportFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku, "requireActivity().supportFragmentManager.fragments");
        rcmdsgjl.rayksgxt(listIvramyku, irmyhnqs.cmnpsoju.class, new rmykpgbt<irmyhnqs.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkChatMsgFragment$showTwentyChatMsg$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irmyhnqs.cmnpsoju cmnpsojuVar) {
                irmyhnqs.cmnpsoju it = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(it, "it");
                ref$IntRef.rayksgxt = it.vahqsobl();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        List listIvramyku2 = requireActivity().getSupportFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(listIvramyku2, "requireActivity().supportFragmentManager.fragments");
        rcmdsgjl.ivramyku(listIvramyku2, ameqpsol.class, new VoiceRoomShrinkChatMsgFragment$showTwentyChatMsg$2(1));
        FragmentManager parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(parentFragmentManager);
        int i2 = ref$IntRef.rayksgxt;
        VoiceRoomExpandChatMsgFragment.myweqsfj.getClass();
        VoiceRoomExpandChatMsgFragment voiceRoomExpandChatMsgFragment = new VoiceRoomExpandChatMsgFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("default_tab", i);
        voiceRoomExpandChatMsgFragment.setArguments(bundle);
        vmkneqpoVar.ikhwpfjl(i2, voiceRoomExpandChatMsgFragment, "VoiceRoomTwentyChatMsgFragment");
        vmkneqpoVar.vrdkhpbx();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkChatMsgFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomShrinkChatMsgFragment.ircdkpjt(this.rayksgxt, voiceRoomInfoBean.rcmdsgjl());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new cmnpsoju(new rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomShrinkChatMsgFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r2) {
                VoiceRoomShrinkChatMsgFragment.ircdkpjt(this.rayksgxt, r2.ivramyku());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}