package com.voiceroom.ui.fragment.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.fragment.app.vmkneqpo;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.SeatsPreviewType;
import dykhpgtu.rmwqpsgb;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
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

public final class VoiceRoomChatMsgWrapperPreviewFragment extends BaseFragment<rmwqpsgb> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(rpsgjblx.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomChatMsgWrapperPreviewFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomChatMsgWrapperPreviewFragment$special$$inlined$activityViewModels$default$2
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

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_chat_msg_wrapper_preview, (ViewGroup) null, false);
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fragment_chat_msg_wrapper, frameLayoutInflate) != null) {
            return new rmwqpsgb(frameLayoutInflate, 5);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(R.id.fragment_chat_msg_wrapper)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ((rpsgjblx.vmkneqpo) this.ikhwpfjl.getValue()).irdyhqob.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomChatMsgWrapperPreviewFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                VoiceRoomChatMsgWrapperPreviewFragment voiceRoomChatMsgWrapperPreviewFragment = this.rayksgxt;
                SeatsPreviewType.vmkneqpo vmkneqpoVar = SeatsPreviewType.cmdkheqj;
                if (str2 == null) {
                    str2 = "";
                }
                vmkneqpoVar.getClass();
                SeatsPreviewType seatsPreviewTypeVmkneqpo = SeatsPreviewType.vmkneqpo.vmkneqpo(str2);
                if (seatsPreviewTypeVmkneqpo == null) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_text_mic_mode_error);
                } else {
                    FragmentManager childFragmentManager = voiceRoomChatMsgWrapperPreviewFragment.getChildFragmentManager();
                    String str3 = voiceRoomChatMsgWrapperPreviewFragment.vrmdykex;
                    Fragment fragmentIvhgbltu = childFragmentManager.ivhgbltu(str3);
                    Class cls = fragmentIvhgbltu != null ? fragmentIvhgbltu.getClass() : null;
                    Class<? extends Fragment> cls2 = seatsPreviewTypeVmkneqpo.ikhwpfjl;
                    if (!cdhnwfbx.vmkneqpo(cls, cls2)) {
                        FragmentManager childFragmentManager2 = voiceRoomChatMsgWrapperPreviewFragment.getChildFragmentManager();
                        childFragmentManager2.getClass();
                        vmkneqpo vmkneqpoVar2 = new vmkneqpo(childFragmentManager2);
                        vmkneqpoVar2.vrmdykex(str3, R.id.fragment_chat_msg_wrapper, cls2);
                        vmkneqpoVar2.rmykpgbt(true);
                    }
                }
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