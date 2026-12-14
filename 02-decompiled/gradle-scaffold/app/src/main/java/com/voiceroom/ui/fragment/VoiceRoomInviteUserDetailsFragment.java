package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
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
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.InviteUserDetailsAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomInviteDetailsViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.amkpfblt;
import rcmqpgjt.rdheqgof;
import rykwsojt.vrckhqlu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomInviteUserDetailsFragment extends BaseFragment<vrckhqlu> {
    public int irdyhqob;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomInviteDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteUserDetailsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteUserDetailsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final InviteUserDetailsAdapter vrmdykex = new InviteUserDetailsAdapter();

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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_invite_user_details, (ViewGroup) null, false);
        int i = R.id.bg_top;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_top, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.cl_content_bottom;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_content_bottom, constraintLayoutInflate) != null) {
                i = R.id.cl_invite_users;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_invite_users, constraintLayoutInflate) != null) {
                    i = R.id.rv_user_details;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_details, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.srl_user_details;
                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_user_details, constraintLayoutInflate);
                        if (smartRefreshLayoutIcdkqoxt != null) {
                            i = R.id.tv_user_details_month;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_details_month, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_user_details_month_tip;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_details_month_tip, constraintLayoutInflate) != null) {
                                    i = R.id.tv_user_details_total;
                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_details_total, constraintLayoutInflate);
                                    if (textViewIcdkqoxt2 != null) {
                                        i = R.id.tv_user_details_total_tip;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_details_total_tip, constraintLayoutInflate) != null) {
                                            i = R.id.tv_user_details_week;
                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_details_week, constraintLayoutInflate);
                                            if (textViewIcdkqoxt3 != null) {
                                                i = R.id.tv_user_details_week_tip;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_details_week_tip, constraintLayoutInflate) != null) {
                                                    i = R.id.view_user_details;
                                                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_user_details, constraintLayoutInflate);
                                                    if (viewIcdkqoxt2 != null) {
                                                        return new vrckhqlu(constraintLayoutInflate, viewIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((VoiceRoomInviteDetailsViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends amkpfblt>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteUserDetailsFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends amkpfblt> list) {
                List<? extends amkpfblt> list2 = list;
                VoiceRoomInviteUserDetailsFragment voiceRoomInviteUserDetailsFragment = this.rayksgxt;
                voiceRoomInviteUserDetailsFragment.vrahqpbl().rayksgxt.ihpsofjb(true);
                int i = voiceRoomInviteUserDetailsFragment.irdyhqob;
                InviteUserDetailsAdapter inviteUserDetailsAdapter = voiceRoomInviteUserDetailsFragment.vrmdykex;
                if (i == 0) {
                    inviteUserDetailsAdapter.vmnepjlt(list2);
                } else if (list2 != null) {
                    inviteUserDetailsAdapter.ameqpsol((Collection) list2);
                }
                voiceRoomInviteUserDetailsFragment.irdyhqob = ((com.chad.library.adapter.base.vmkneqpo) inviteUserDetailsAdapter).neqsfblt.size();
                if (((com.chad.library.adapter.base.vmkneqpo) inviteUserDetailsAdapter).myweqsfj == null) {
                    inviteUserDetailsAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(voiceRoomInviteUserDetailsFragment.getLayoutInflater(), voiceRoomInviteUserDetailsFragment.vrahqpbl().ameqpsol).cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomInviteDetailsViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rdheqgof, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteUserDetailsFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rdheqgof rdheqgofVar) {
                rdheqgof rdheqgofVar2 = rdheqgofVar;
                VoiceRoomInviteUserDetailsFragment voiceRoomInviteUserDetailsFragment = this.rayksgxt;
                voiceRoomInviteUserDetailsFragment.vrahqpbl().ikhwpfjl.setText(rdheqgofVar2 != null ? rdheqgofVar2.cmnpsoju() : null);
                voiceRoomInviteUserDetailsFragment.vrahqpbl().adhwqgfj.setText(rdheqgofVar2 != null ? rdheqgofVar2.ameqpsol() : null);
                voiceRoomInviteUserDetailsFragment.vrahqpbl().ivramyku.setText(rdheqgofVar2 != null ? rdheqgofVar2.vmkneqpo() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vryhnwqf vryhnwqfVar = new vryhnwqf(this);
        InviteUserDetailsAdapter inviteUserDetailsAdapter = this.vrmdykex;
        ((com.chad.library.adapter.base.vmkneqpo) inviteUserDetailsAdapter).rmdnweqx = vryhnwqfVar;
        vrahqpbl().rayksgxt.idwesgbx = new vryhnwqf(this);
        inviteUserDetailsAdapter.iramdesf(new vryhnwqf(this), vrahqpbl().ameqpsol);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrckhqlu vrckhqluVarVrahqpbl = vrahqpbl();
        vrckhqluVarVrahqpbl.ameqpsol.setLayoutManager(new LinearLayoutManager(getActivity()));
        vrahqpbl().ameqpsol.setAdapter(this.vrmdykex);
        vrahqpbl().rayksgxt.vrmdykex();
    }
}