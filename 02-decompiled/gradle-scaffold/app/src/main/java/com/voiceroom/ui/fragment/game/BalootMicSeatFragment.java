package com.voiceroom.ui.fragment.game;

import acdywgoj.rayksgxt;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.micseat.VoiceRoomBalootMicSeatAdapter;
import com.voiceroom.ui.fragment.VoiceRoomMicFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.game.BalootMicSeatViewModel;
import com.voiceroom.widgets.diff.MicDiff;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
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

public final class BalootMicSeatFragment extends VoiceRoomMicFragment {
    public final LinkedHashSet vrdkhpbx;
    public final VoiceRoomBalootMicSeatAdapter vryhnwqf;
    public final ameqpsol rmykpgbt = new ameqpsol(this);
    public final ViewModelLazy ihpsofjb = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class ameqpsol implements kotlin.rayksgxt<BalootMicSeatViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public BalootMicSeatViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.game.BalootMicSeatViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final BalootMicSeatViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            BalootMicSeatViewModel balootMicSeatViewModel = this.rayksgxt;
            if (balootMicSeatViewModel != null) {
                return balootMicSeatViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(BalootMicSeatViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatFragment$special$$inlined$voiceRoomViewModels$1$1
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
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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
        public vmkneqpo() {
        }
    }

    public BalootMicSeatFragment() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.vrdkhpbx = linkedHashSet;
        this.vryhnwqf = new VoiceRoomBalootMicSeatAdapter(linkedHashSet, false, 2, null);
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment
    public final void ircdkpjt(String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo == null || !BalootMicSeatLayoutFragment.class.equals(seatsTypeVmkneqpo.ivramyku) || this.ikhwpfjl == seatsTypeVmkneqpo) {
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
        return this.vryhnwqf;
    }

    @Override // com.voiceroom.ui.fragment.VoiceRoomMicFragment, com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        super.vknwsglu();
        ameqpsol ameqpsolVar = this.rmykpgbt;
        ((BalootMicSeatViewModel) ameqpsolVar.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Set<? extends String>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Set<? extends String> set) {
                Set<? extends String> it = set;
                BalootMicSeatFragment balootMicSeatFragment = this.rayksgxt;
                LinkedHashSet linkedHashSet = balootMicSeatFragment.vrdkhpbx;
                linkedHashSet.clear();
                cdhnwfbx.ivramyku(it, "it");
                linkedHashSet.addAll(it);
                for (int i = 0; i < 4; i++) {
                    balootMicSeatFragment.vryhnwqf.notifyItemChanged(i, MicDiff.rmdnweqx);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((BalootMicSeatViewModel) ameqpsolVar.getValue()).vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.game.BalootMicSeatFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                BalootMicSeatFragment balootMicSeatFragment = this.rayksgxt;
                VoiceRoomBalootMicSeatAdapter voiceRoomBalootMicSeatAdapter = balootMicSeatFragment.vryhnwqf;
                cdhnwfbx.ivramyku(it, "it");
                voiceRoomBalootMicSeatAdapter.idynwqps = it.booleanValue();
                voiceRoomBalootMicSeatAdapter.notifyItemRangeChanged(0, 4, MicDiff.rmykpgbt);
                boolean zBooleanValue = it.booleanValue();
                VoiceRoomBalootMicSeatAdapter voiceRoomBalootMicSeatAdapter2 = balootMicSeatFragment.vryhnwqf;
                voiceRoomBalootMicSeatAdapter2.imykhjxu = zBooleanValue;
                Iterable<VoiceRoomInfoBean.MicInfo> data = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomBalootMicSeatAdapter2).neqsfblt;
                cdhnwfbx.ivramyku(data, "data");
                int i = 0;
                for (VoiceRoomInfoBean.MicInfo micInfo : data) {
                    String strCmnpsoju = micInfo != null ? micInfo.cmnpsoju() : null;
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                        i++;
                    }
                }
                voiceRoomBalootMicSeatAdapter2.notifyItemRangeChanged(0, i, MicDiff.ihpsofjb);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        VoiceRoomBalootMicSeatAdapter voiceRoomBalootMicSeatAdapter = this.vryhnwqf;
        voiceRoomBalootMicSeatAdapter.getClass();
        voiceRoomBalootMicSeatAdapter.irneqjbt = vmkneqpoVar;
    }
}