package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.VoiceRoomAdminSetByAdminAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomAdminSetViewModel;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.mkhqofbl;
import rykwsojt.cdykhepx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomAdminSetByAdminFragment extends BaseFragment<cdykhepx> {
    public akeqsjxt.rayksgxt irdyhqob;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomAdminSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAdminSetByAdminFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAdminSetByAdminFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final VoiceRoomAdminSetByAdminAdapter vrmdykex = new VoiceRoomAdminSetByAdminAdapter();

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
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_admin_set_by_admin, (ViewGroup) null, false);
        int i = R.id.recyclerview;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerview, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.srl_voice_room_admin;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_admin, constraintLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                return new cdykhepx(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final akeqsjxt.rayksgxt ircdkpjt() throws NullPointerException {
        if (this.irdyhqob == null) {
            ConstraintLayout constraintLayoutInflate = LayoutInflater.from(requireContext()).inflate(R.layout.voiceroom_headview_admin_set_by_admin, (ViewGroup) null, false);
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_admin_set_by_member_count, constraintLayoutInflate);
            if (textViewIcdkqoxt == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.tv_voice_admin_set_by_member_count)));
            }
            this.irdyhqob = new akeqsjxt.rayksgxt(constraintLayoutInflate, textViewIcdkqoxt, 6);
        }
        return this.irdyhqob;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        vrahqpbl().ameqpsol.myweqsfj(false);
        vrahqpbl().ameqpsol.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().ameqpsol.idwesgbx = new cmnpsoju(this);
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).rmdnweqx = new cmnpsoju(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        cdykhepx cdykhepxVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = cdykhepxVarVrahqpbl.cmnpsoju;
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
        akeqsjxt.rayksgxt rayksgxtVarIrcdkpjt = ircdkpjt();
        ConstraintLayout constraintLayout = rayksgxtVarIrcdkpjt != null ? rayksgxtVarIrcdkpjt.cmnpsoju : null;
        VoiceRoomAdminSetByAdminAdapter voiceRoomAdminSetByAdminAdapter = this.vrmdykex;
        voiceRoomAdminSetByAdminAdapter.imynwpfb(constraintLayout);
        voiceRoomAdminSetByAdminAdapter.rweobxtu(vrahqpbl().cmnpsoju, R.layout.voiceroom_empty_no_list);
        recyclerView.setAdapter(voiceRoomAdminSetByAdminAdapter);
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((VoiceRoomAdminSetViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends mkhqofbl.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAdminSetByAdminFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends mkhqofbl.vmkneqpo> list) {
                VoiceRoomAdminSetByAdminFragment voiceRoomAdminSetByAdminFragment = this.rayksgxt;
                voiceRoomAdminSetByAdminFragment.vrmdykex.vmnepjlt(list);
                voiceRoomAdminSetByAdminFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                voiceRoomAdminSetByAdminFragment.vrahqpbl().ameqpsol.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomAdminSetViewModel) viewModelLazy.getValue()).cmdkheqj.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAdminSetByAdminFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) throws NullPointerException {
                String str2 = str;
                akeqsjxt.rayksgxt rayksgxtVarIrcdkpjt2 = this.rayksgxt.ircdkpjt();
                TextView textView = rayksgxtVarIrcdkpjt2 != null ? rayksgxtVarIrcdkpjt2.ameqpsol : null;
                if (textView != null) {
                    acdywgoj.rayksgxt.neqsfblt(new Object[]{str2}, 1, StringExtKt.rayksgxt(R.string.text_admin_set_by_admin_count), textView);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}