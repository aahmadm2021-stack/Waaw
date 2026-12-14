package com.voiceroom.ui.fragment.game.baishun;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.micseat.VoiceRoomBaiShunMicSeatAdapter;
import com.voiceroom.ui.fragment.VoiceRoomMicFragment;
import com.voiceroom.ui.viewmodel.game.baishun.BaiShunMicSeatViewModel;
import com.voiceroom.widgets.diff.MicDiff;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.dykhepgf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom, micseat
 */

public final class BaiShunMicSeatFragment extends VoiceRoomMicFragment {
    public final ameqpsol rmykpgbt = new ameqpsol(this);
    public final VoiceRoomBaiShunMicSeatAdapter ihpsofjb = new VoiceRoomBaiShunMicSeatAdapter(false, 1, null);

    public static final class ameqpsol implements rayksgxt<BaiShunMicSeatViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public BaiShunMicSeatViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.game.baishun.BaiShunMicSeatViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final BaiShunMicSeatViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            BaiShunMicSeatViewModel baiShunMicSeatViewModel = this.rayksgxt;
            if (baiShunMicSeatViewModel != null) {
                return baiShunMicSeatViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(BaiShunMicSeatViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.baishun.BaiShunMicSeatFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment
    public final void ircdkpjt(String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null || !BaiShunMicSeatFragment.class.equals(seatsTypeVmkneqpo.ivramyku) || this.ikhwpfjl == seatsTypeVmkneqpo) {
            return;
        }
        this.ikhwpfjl = seatsTypeVmkneqpo;
        dykhepgf dykhepgfVarVrahqpbl = vrahqpbl();
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        dykhepgfVarVrahqpbl.cmnpsoju.setLayoutManager(seatsTypeVmkneqpo.ikhwpfjl.invoke(contextRequireContext));
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment
    public final com.chad.library.adapter.base.vmkneqpo vayhefxu() {
        return this.ihpsofjb;
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment, com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        super.vknwsglu();
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        VoiceRoomBaiShunMicSeatAdapter voiceRoomBaiShunMicSeatAdapter = this.ihpsofjb;
        voiceRoomBaiShunMicSeatAdapter.getClass();
        voiceRoomBaiShunMicSeatAdapter.idynwqps = vmkneqpoVar;
        ((BaiShunMicSeatViewModel) this.rmykpgbt.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.baishun.BaiShunMicSeatFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                VoiceRoomBaiShunMicSeatAdapter voiceRoomBaiShunMicSeatAdapter2 = this.rayksgxt.ihpsofjb;
                cdhnwfbx.ivramyku(it, "it");
                voiceRoomBaiShunMicSeatAdapter2.iramdesf = it.booleanValue();
                Iterable<VoiceRoomInfoBean.MicInfo> data = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomBaiShunMicSeatAdapter2).neqsfblt;
                cdhnwfbx.ivramyku(data, "data");
                int i = 0;
                for (VoiceRoomInfoBean.MicInfo micInfo : data) {
                    String strCmnpsoju = micInfo != null ? micInfo.cmnpsoju() : null;
                    rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                        i++;
                    }
                }
                voiceRoomBaiShunMicSeatAdapter2.notifyItemRangeChanged(0, i, MicDiff.ihpsofjb);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}