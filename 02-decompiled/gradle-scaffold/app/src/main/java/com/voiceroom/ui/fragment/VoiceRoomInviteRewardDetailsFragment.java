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
import com.voiceroom.ui.adapter.InviteRewardDetailsAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomInviteDetailsViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.iamdjlxu;
import rcmqpgjt.vradeblt;
import rykwsojt.mknwqslu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomInviteRewardDetailsFragment extends BaseFragment<mknwqslu> {
    public int irdyhqob;
    public final InviteRewardDetailsAdapter ikhwpfjl = new InviteRewardDetailsAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomInviteDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteRewardDetailsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteRewardDetailsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_invite_reward_details, (ViewGroup) null, false);
        int i = R.id.cl_head;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_head, constraintLayoutInflate) != null) {
            i = R.id.cl_invite_users;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_invite_users, constraintLayoutInflate) != null) {
                i = R.id.cl_list_head;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_list_head, constraintLayoutInflate) != null) {
                    i = R.id.rv_reward_details;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_reward_details, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.srl_reward_details;
                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_reward_details, constraintLayoutInflate);
                        if (smartRefreshLayoutIcdkqoxt != null) {
                            i = R.id.tv_reward_details;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details, constraintLayoutInflate) != null) {
                                i = R.id.tv_reward_details_bonus_gold;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_bonus_gold, constraintLayoutInflate) != null) {
                                    i = R.id.tv_reward_details_bonus_times;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_bonus_times, constraintLayoutInflate) != null) {
                                        i = R.id.tv_reward_details_month;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_month, constraintLayoutInflate) != null) {
                                            i = R.id.tv_reward_details_month_num;
                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_month_num, constraintLayoutInflate);
                                            if (textViewIcdkqoxt != null) {
                                                i = R.id.tv_reward_details_num;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_num, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_reward_details_total;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_total, constraintLayoutInflate) != null) {
                                                        i = R.id.tv_reward_details_total_num;
                                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_total_num, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt3 != null) {
                                                            i = R.id.tv_reward_details_user;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_user, constraintLayoutInflate) != null) {
                                                                i = R.id.tv_reward_details_week;
                                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_week, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt4 != null) {
                                                                    i = R.id.tv_reward_details_week_tip;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reward_details_week_tip, constraintLayoutInflate) != null) {
                                                                        i = R.id.view_user_details;
                                                                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_user_details, constraintLayoutInflate);
                                                                        if (viewIcdkqoxt != null) {
                                                                            return new mknwqslu(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, viewIcdkqoxt);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((VoiceRoomInviteDetailsViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends vradeblt>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteRewardDetailsFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vradeblt> list) {
                List<? extends vradeblt> list2 = list;
                VoiceRoomInviteRewardDetailsFragment voiceRoomInviteRewardDetailsFragment = this.rayksgxt;
                voiceRoomInviteRewardDetailsFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                int i = voiceRoomInviteRewardDetailsFragment.irdyhqob;
                InviteRewardDetailsAdapter inviteRewardDetailsAdapter = voiceRoomInviteRewardDetailsFragment.ikhwpfjl;
                if (i == 0) {
                    inviteRewardDetailsAdapter.vmnepjlt(list2);
                } else if (list2 != null) {
                    inviteRewardDetailsAdapter.ameqpsol((Collection) list2);
                }
                voiceRoomInviteRewardDetailsFragment.irdyhqob = ((com.chad.library.adapter.base.vmkneqpo) inviteRewardDetailsAdapter).neqsfblt.size();
                if (((com.chad.library.adapter.base.vmkneqpo) inviteRewardDetailsAdapter).myweqsfj == null) {
                    inviteRewardDetailsAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(voiceRoomInviteRewardDetailsFragment.getLayoutInflater(), voiceRoomInviteRewardDetailsFragment.vrahqpbl().cmnpsoju).cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomInviteDetailsViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<iamdjlxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomInviteRewardDetailsFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdjlxu iamdjlxuVar) {
                iamdjlxu iamdjlxuVar2 = iamdjlxuVar;
                VoiceRoomInviteRewardDetailsFragment voiceRoomInviteRewardDetailsFragment = this.rayksgxt;
                voiceRoomInviteRewardDetailsFragment.vrahqpbl().ikhwpfjl.setText(iamdjlxuVar2 != null ? iamdjlxuVar2.ameqpsol() : null);
                voiceRoomInviteRewardDetailsFragment.vrahqpbl().adhwqgfj.setText(iamdjlxuVar2 != null ? iamdjlxuVar2.rayksgxt() : null);
                voiceRoomInviteRewardDetailsFragment.vrahqpbl().rayksgxt.setText(iamdjlxuVar2 != null ? iamdjlxuVar2.vmkneqpo() : null);
                voiceRoomInviteRewardDetailsFragment.vrahqpbl().ivramyku.setText(iamdjlxuVar2 != null ? iamdjlxuVar2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrdkhpbx vrdkhpbxVar = new vrdkhpbx(this);
        InviteRewardDetailsAdapter inviteRewardDetailsAdapter = this.ikhwpfjl;
        ((com.chad.library.adapter.base.vmkneqpo) inviteRewardDetailsAdapter).rmdnweqx = vrdkhpbxVar;
        vrahqpbl().ameqpsol.idwesgbx = new vrdkhpbx(this);
        inviteRewardDetailsAdapter.iramdesf(new vrdkhpbx(this), vrahqpbl().cmnpsoju);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        mknwqslu mknwqsluVarVrahqpbl = vrahqpbl();
        mknwqsluVarVrahqpbl.cmnpsoju.setLayoutManager(new LinearLayoutManager(getActivity()));
        vrahqpbl().cmnpsoju.setAdapter(this.ikhwpfjl);
        vrahqpbl().ameqpsol.vrmdykex();
    }
}