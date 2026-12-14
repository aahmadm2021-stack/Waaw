package com.voiceroom.ui.fragment.game.sud;

import acdywgoj.rayksgxt;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.blankj.utilcode.util.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.micseat.VoiceRoomSudMicSeatAdapter;
import com.voiceroom.ui.fragment.VoiceRoomMicFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.game.sud.SudGameMicSeatViewModel;
import com.voiceroom.widgets.diff.MicDiff;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.dykhepgf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom, micseat
 */

public final class SudMicSeatFragment extends VoiceRoomMicFragment {
    public final ViewModelLazy rmykpgbt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.game.sud.SudMicSeatFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.game.sud.SudMicSeatFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ameqpsol ihpsofjb = new ameqpsol(this);
    public final VoiceRoomSudMicSeatAdapter vrdkhpbx = new VoiceRoomSudMicSeatAdapter(false, 1, null);

    public static final class ameqpsol implements kotlin.rayksgxt<SudGameMicSeatViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SudGameMicSeatViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.game.sud.SudGameMicSeatViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SudGameMicSeatViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            SudGameMicSeatViewModel sudGameMicSeatViewModel = this.rayksgxt;
            if (sudGameMicSeatViewModel != null) {
                return sudGameMicSeatViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SudGameMicSeatViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.sud.SudMicSeatFragment$special$$inlined$voiceRoomViewModels$1$1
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
        public vmkneqpo() {
        }
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment
    public final void ircdkpjt(String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null || !SudMicSeatFragment.class.equals(seatsTypeVmkneqpo.ivramyku) || this.ikhwpfjl == seatsTypeVmkneqpo) {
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
        return this.vrdkhpbx;
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment, com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        super.vknwsglu();
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        VoiceRoomSudMicSeatAdapter voiceRoomSudMicSeatAdapter = this.vrdkhpbx;
        voiceRoomSudMicSeatAdapter.getClass();
        voiceRoomSudMicSeatAdapter.idynwqps = vmkneqpoVar;
        ((SudGameMicSeatViewModel) this.ihpsofjb.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.sud.SudMicSeatFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                vrmdykex.vmkneqpo(new Object[]{"gameStartStatus", it});
                VoiceRoomSudMicSeatAdapter voiceRoomSudMicSeatAdapter2 = this.rayksgxt.vrdkhpbx;
                cdhnwfbx.ivramyku(it, "it");
                voiceRoomSudMicSeatAdapter2.iramdesf = it.booleanValue();
                Iterable<VoiceRoomInfoBean.MicInfo> data = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomSudMicSeatAdapter2).neqsfblt;
                cdhnwfbx.ivramyku(data, "data");
                int i = 0;
                for (VoiceRoomInfoBean.MicInfo micInfo : data) {
                    String strCmnpsoju = micInfo != null ? micInfo.cmnpsoju() : null;
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                        i++;
                    }
                }
                vrmdykex.vmkneqpo(new Object[]{"gameStartStatus", Integer.valueOf(i)});
                voiceRoomSudMicSeatAdapter2.notifyItemRangeChanged(0, i, MicDiff.ihpsofjb);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}