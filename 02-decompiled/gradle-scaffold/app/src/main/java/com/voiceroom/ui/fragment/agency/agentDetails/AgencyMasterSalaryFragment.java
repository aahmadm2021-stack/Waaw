package com.voiceroom.ui.fragment.agency.agentDetails;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.adhwqgfj;
import com.example.common.view.dialog.vrmdykex;
import com.example.common.widget.DateView;
import com.net.retrofit.bean.AgencyInfoResponse;
import com.net.retrofit.bean.AgencyMasterSalaryInfoResponse;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.agency.masterDetails.AgencyMasterSalaryAdapter;
import com.voiceroom.ui.viewmodel.AgencyInfoViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyMasterAndMemberDetailsViewModel;
import irckwqgf.rmykpgbt;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.rakeqpfl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Host / Room Owner vs Audience, Agency / Agent / Celebrity / Official
 * Domain Role Signals: masterDetails, voiceroom
 */

public final class AgencyMasterSalaryFragment extends BaseFragment<rakeqpfl> {
    public static final vmkneqpo rmdnweqx = new vmkneqpo(null);
    public vrmdykex cmdkheqj;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    public AgencyMasterSalaryFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyMasterAndMemberDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyMasterSalaryAdapter>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$mAdapter$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final AgencyMasterSalaryAdapter invoke() {
                AgencyMasterSalaryAdapter agencyMasterSalaryAdapter = new AgencyMasterSalaryAdapter();
                agencyMasterSalaryAdapter.rweobxtu(this.rayksgxt.vrahqpbl().rayksgxt, R.layout.voiceroom_base_empty_view);
                return agencyMasterSalaryAdapter;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_master_salary, (ViewGroup) null, false);
        int i = R.id.agencyMember;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.agencyMember, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.agencyMemberLl;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.agencyMemberLl, constraintLayoutInflate) != null) {
                i = R.id.dateTv;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.dateTv, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.recyclerView;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerView, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.topLine;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.topLine, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            i = R.id.totalDiamond;
                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.totalDiamond, constraintLayoutInflate);
                            if (textViewIcdkqoxt3 != null) {
                                i = R.id.totalDiamondLl;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.totalDiamondLl, constraintLayoutInflate) != null) {
                                    i = R.id.totalIncome;
                                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.totalIncome, constraintLayoutInflate);
                                    if (textViewIcdkqoxt4 != null) {
                                        i = R.id.totalIncomeLl;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.totalIncomeLl, constraintLayoutInflate) != null) {
                                            i = R.id.totalLl;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.totalLl, constraintLayoutInflate) != null) {
                                                return new rakeqpfl(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, recyclerViewIcdkqoxt, viewIcdkqoxt, textViewIcdkqoxt3, textViewIcdkqoxt4);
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
        ((AgencyInfoViewModel) viewModelLazy.getValue()).ivramyku(false);
        ((AgencyInfoViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyInfoResponse agencyInfoResponse) {
                AgencyInfoResponse agencyInfoResponse2 = agencyInfoResponse;
                AgencyMasterSalaryFragment agencyMasterSalaryFragment = this.rayksgxt;
                agencyMasterSalaryFragment.vrahqpbl().cmnpsoju.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.ivramyku() : null);
                agencyMasterSalaryFragment.vrahqpbl().adhwqgfj.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.rachnptu() : null);
                agencyMasterSalaryFragment.vrahqpbl().ikhwpfjl.setText(agencyInfoResponse2 != null ? agencyInfoResponse2.vryhnwqf() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy2 = this.vrmdykex;
        AgencyMasterAndMemberDetailsViewModel agencyMasterAndMemberDetailsViewModel = (AgencyMasterAndMemberDetailsViewModel) viewModelLazy2.getValue();
        adhwqgfj.vmkneqpo.getClass();
        agencyMasterAndMemberDetailsViewModel.adhwqgfj(adhwqgfj.vmkneqpo.ivramyku(), adhwqgfj.vmkneqpo.ivramyku());
        ((AgencyMasterAndMemberDetailsViewModel) viewModelLazy2.getValue()).ikhwpfjl.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyMasterSalaryInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyMasterSalaryInfoResponse agencyMasterSalaryInfoResponse) {
                AgencyMasterSalaryInfoResponse agencyMasterSalaryInfoResponse2 = agencyMasterSalaryInfoResponse;
                AgencyMasterSalaryFragment.vmkneqpo vmkneqpoVar = AgencyMasterSalaryFragment.rmdnweqx;
                ((AgencyMasterSalaryAdapter) this.rayksgxt.irdyhqob.getValue()).vmnepjlt(agencyMasterSalaryInfoResponse2 != null ? agencyMasterSalaryInfoResponse2.vmkneqpo() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyMasterSalaryFragment agencyMasterSalaryFragment = this.rayksgxt;
                if (agencyMasterSalaryFragment.cmdkheqj == null) {
                    Context contextRequireContext = agencyMasterSalaryFragment.requireContext();
                    cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    vrmdykex vrmdykexVar = new vrmdykex(contextRequireContext, DateView.Type.adhwqgfj);
                    agencyMasterSalaryFragment.cmdkheqj = vrmdykexVar;
                    vrmdykexVar.rmykpgbt = new cmnpsoju(agencyMasterSalaryFragment);
                }
                vrmdykex vrmdykexVar2 = agencyMasterSalaryFragment.cmdkheqj;
                cdhnwfbx.ameqpsol(vrmdykexVar2);
                vrmdykexVar2.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rakeqpfl rakeqpflVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = rakeqpflVarVrahqpbl.rayksgxt;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter((AgencyMasterSalaryAdapter) this.irdyhqob.getValue());
        rakeqpfl rakeqpflVarVrahqpbl2 = vrahqpbl();
        adhwqgfj.vmkneqpo.getClass();
        rakeqpflVarVrahqpbl2.ameqpsol.setText(cmpsfbxt.vrmdykex.cmdkheqj(adhwqgfj.vmkneqpo.ivramyku(), "-", adhwqgfj.vmkneqpo.ivramyku()));
    }
}