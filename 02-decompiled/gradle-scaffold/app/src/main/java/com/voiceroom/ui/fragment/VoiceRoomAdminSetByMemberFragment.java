package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.VoiceRoomAdminSetByMemberAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomAdminSetViewModel;
import rcmqpgjt.dnwesjlx;
import rcmqpgjt.mkhqofbl;
import rykwsojt.iykhqblx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomAdminSetByMemberFragment extends BaseFragment<iykhqblx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomAdminSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAdminSetByMemberFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAdminSetByMemberFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final VoiceRoomAdminSetByMemberAdapter vrmdykex = new VoiceRoomAdminSetByMemberAdapter();

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_admin_set_by_member, (ViewGroup) null, false);
        int i = R.id.recyclerview;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerview, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.srl_voice_room_member;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_member, constraintLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                return new iykhqblx(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        VoiceRoomAdminSetViewModel voiceRoomAdminSetViewModel = (VoiceRoomAdminSetViewModel) this.ikhwpfjl.getValue();
        voiceRoomAdminSetViewModel.adhwqgfj(voiceRoomAdminSetViewModel.adhwqgfj, null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((VoiceRoomAdminSetViewModel) this.ikhwpfjl.getValue()).irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<dnwesjlx<mkhqofbl.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAdminSetByMemberFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<mkhqofbl.vmkneqpo> dnwesjlxVar) {
                dnwesjlx<mkhqofbl.vmkneqpo> dnwesjlxVar2 = dnwesjlxVar;
                VoiceRoomAdminSetByMemberFragment voiceRoomAdminSetByMemberFragment = VoiceRoomAdminSetByMemberFragment.this;
                if (dnwesjlxVar2 != null) {
                    boolean z = dnwesjlxVar2.ameqpsol;
                    VoiceRoomAdminSetByMemberAdapter voiceRoomAdminSetByMemberAdapter = voiceRoomAdminSetByMemberFragment.vrmdykex;
                    if (z) {
                        voiceRoomAdminSetByMemberAdapter.vmnepjlt(dnwesjlxVar2.cmnpsoju);
                    } else {
                        voiceRoomAdminSetByMemberAdapter.ameqpsol(dnwesjlxVar2.cmnpsoju);
                    }
                }
                voiceRoomAdminSetByMemberFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                voiceRoomAdminSetByMemberFragment.vrahqpbl().ameqpsol.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().ameqpsol.idwesgbx = new ameqpsol(this);
        iykhqblx iykhqblxVarVrahqpbl = vrahqpbl();
        iykhqblxVarVrahqpbl.ameqpsol.rmkwqpsb(new ameqpsol(this));
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).rmdnweqx = new ameqpsol(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        iykhqblx iykhqblxVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = iykhqblxVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(linearLayoutManager);
        int color = Color.parseColor("#0DFFFFFF");
        com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        int iVmkneqpo = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 8.0f);
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
        int iVmkneqpo2 = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext2, 1.0f);
        int color2 = Color.parseColor("#1AFFFFFF");
        Context contextRequireContext3 = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext3, "requireContext()");
        recyclerView.addItemDecoration(new irayqsjb.vmkneqpo(color, iVmkneqpo, iVmkneqpo2, color2, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext3, 16.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        RecyclerView recyclerView2 = vrahqpbl().cmnpsoju;
        VoiceRoomAdminSetByMemberAdapter voiceRoomAdminSetByMemberAdapter = this.vrmdykex;
        voiceRoomAdminSetByMemberAdapter.rweobxtu(recyclerView2, R.layout.voiceroom_empty_no_list);
        recyclerView.setAdapter(voiceRoomAdminSetByMemberAdapter);
    }
}