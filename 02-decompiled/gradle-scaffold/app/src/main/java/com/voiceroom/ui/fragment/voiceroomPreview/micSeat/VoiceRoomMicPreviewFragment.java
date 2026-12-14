package com.voiceroom.ui.fragment.voiceroomPreview.micSeat;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.vmkneqpo;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.SeatsPreviewType;
import com.voiceroom.ui.adapter.VoiceRoomMIcAdapter;
import com.voiceroom.widgets.MicRecyclerView;
import irckwqgf.rmykpgbt;
import ivykpsjb.cmnpsoju;
import java.util.ArrayList;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.mykweofu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom, micSeat
 */

public class VoiceRoomMicPreviewFragment extends BaseFragment<mykweofu> {
    public SeatsPreviewType ikhwpfjl;
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(rpsgjblx.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.micSeat.VoiceRoomMicPreviewFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.micSeat.VoiceRoomMicPreviewFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt irdyhqob = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.chad.library.adapter.base.vmkneqpo<VoiceRoomInfoBean.MicInfo, ? extends cmnpsoju>>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.micSeat.VoiceRoomMicPreviewFragment$voiceRoomMIcAdapter$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final vmkneqpo<VoiceRoomInfoBean.MicInfo, ? extends cmnpsoju> invoke() {
            this.rayksgxt.getClass();
            return new VoiceRoomMIcAdapter();
        }
    });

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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_voice_room_mic_fragment_preview, (ViewGroup) null, false);
        MicRecyclerView micRecyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_mic, constraintLayoutInflate);
        if (micRecyclerViewIcdkqoxt != null) {
            return new mykweofu(constraintLayoutInflate, micRecyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_voice_room_mic)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((rpsgjblx.vmkneqpo) this.vrmdykex.getValue()).irdyhqob.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.micSeat.VoiceRoomMicPreviewFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                VoiceRoomMicPreviewFragment voiceRoomMicPreviewFragment = this.rayksgxt;
                SeatsPreviewType.vmkneqpo vmkneqpoVar = SeatsPreviewType.cmdkheqj;
                if (str2 == null) {
                    str2 = "";
                }
                vmkneqpoVar.getClass();
                SeatsPreviewType seatsPreviewTypeVmkneqpo = SeatsPreviewType.vmkneqpo.vmkneqpo(str2);
                if (seatsPreviewTypeVmkneqpo != null && VoiceRoomMicPreviewFragment.class.equals(seatsPreviewTypeVmkneqpo.adhwqgfj)) {
                    if (voiceRoomMicPreviewFragment.ikhwpfjl != seatsPreviewTypeVmkneqpo) {
                        voiceRoomMicPreviewFragment.ikhwpfjl = seatsPreviewTypeVmkneqpo;
                        mykweofu mykweofuVarVrahqpbl = voiceRoomMicPreviewFragment.vrahqpbl();
                        Context contextRequireContext = voiceRoomMicPreviewFragment.requireContext();
                        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                        mykweofuVarVrahqpbl.cmnpsoju.setLayoutManager((RecyclerView.LayoutManager) seatsPreviewTypeVmkneqpo.vrmdykex.invoke(contextRequireContext));
                    }
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    while (i < seatsPreviewTypeVmkneqpo.ivramyku) {
                        int i2 = i + 1;
                        arrayList.add(new VoiceRoomInfoBean.MicInfo("OPEN", "OPEN", (VoiceRoomInfoBean.User) null, i2, (String) null));
                        i = i2;
                    }
                    kotlin.rayksgxt rayksgxtVar = voiceRoomMicPreviewFragment.irdyhqob;
                    ((vmkneqpo) rayksgxtVar.getValue()).neqsfblt.clear();
                    ((vmkneqpo) rayksgxtVar.getValue()).neqsfblt.addAll(arrayList);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().cmnpsoju.setAdapter((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob.getValue());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}