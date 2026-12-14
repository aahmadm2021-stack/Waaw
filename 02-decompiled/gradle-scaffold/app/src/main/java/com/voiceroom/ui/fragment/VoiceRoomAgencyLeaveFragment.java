package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.AgencyReviewBaseAdapter;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Lambda;
import rykwsojt.cwegjlxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomAgencyLeaveFragment extends BaseFragment<cwegjlxu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.cmnpsoju.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAgencyLeaveFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAgencyLeaveFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final AgencyReviewBaseAdapter vrmdykex = new AgencyReviewBaseAdapter();

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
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
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return cwegjlxu.vmkneqpo(layoutInflater);
    }

    public final com.voiceroom.ui.viewmodel.cmnpsoju ircdkpjt() {
        return (com.voiceroom.ui.viewmodel.cmnpsoju) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        vrahqpbl().ameqpsol.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.ui.viewmodel.ameqpsol, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAgencyLeaveFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.ui.viewmodel.ameqpsol ameqpsolVar) {
                com.voiceroom.ui.viewmodel.ameqpsol ameqpsolVar2 = ameqpsolVar;
                if (!ameqpsolVar2.ivramyku && !ameqpsolVar2.adhwqgfj) {
                    VoiceRoomAgencyLeaveFragment voiceRoomAgencyLeaveFragment = VoiceRoomAgencyLeaveFragment.this;
                    voiceRoomAgencyLeaveFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                    Collection collection = ameqpsolVar2.vmkneqpo;
                    ArrayList arrayList = new ArrayList(collection);
                    AgencyReviewBaseAdapter agencyReviewBaseAdapter = voiceRoomAgencyLeaveFragment.vrmdykex;
                    agencyReviewBaseAdapter.vmnepjlt(arrayList);
                    if (ameqpsolVar2.ikhwpfjl) {
                        if (ameqpsolVar2.rayksgxt) {
                            agencyReviewBaseAdapter.rachnptu();
                        } else {
                            agencyReviewBaseAdapter.ircmdwst(true);
                        }
                    } else if (!ameqpsolVar2.ameqpsol) {
                        agencyReviewBaseAdapter.rcmdsgjl();
                    }
                    if (collection.isEmpty()) {
                        voiceRoomAgencyLeaveFragment.vrahqpbl().cmnpsoju.setBackgroundResource(R.drawable.theme_bg_page2);
                    } else {
                        voiceRoomAgencyLeaveFragment.vrahqpbl().cmnpsoju.setBackgroundResource(R.drawable.bg_white_r8);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAgencyLeaveFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                VoiceRoomAgencyLeaveFragment.this.rmykpgbt(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().ameqpsol.idwesgbx = new ivramyku(this);
        ivramyku ivramykuVar = new ivramyku(this);
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        AgencyReviewBaseAdapter agencyReviewBaseAdapter = this.vrmdykex;
        agencyReviewBaseAdapter.iramdesf(ivramykuVar, recyclerView);
        ((com.chad.library.adapter.base.vmkneqpo) agencyReviewBaseAdapter).rmdnweqx = new ivramyku(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        com.voiceroom.ui.viewmodel.cmnpsoju cmnpsojuVarIrcdkpjt = ircdkpjt();
        Bundle arguments = getArguments();
        cmnpsojuVarIrcdkpjt.ikhwpfjl = arguments != null ? arguments.getString("guildId") : null;
        cwegjlxu cwegjlxuVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        RecyclerView recyclerView = cwegjlxuVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(linearLayoutManager);
        AgencyReviewBaseAdapter agencyReviewBaseAdapter = this.vrmdykex;
        recyclerView.setAdapter(agencyReviewBaseAdapter);
        if (((com.chad.library.adapter.base.vmkneqpo) agencyReviewBaseAdapter).myweqsfj == null) {
            agencyReviewBaseAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(getLayoutInflater(), vrahqpbl().cmnpsoju).cmnpsoju);
        }
    }
}