package com.voiceroom.ui.fragment.agency.withdraw;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.vmkneqpo;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.GradientTextView;
import com.net.retrofit.bean.AgencyWalletDiamondResponse;
import com.net.retrofit.bean.AgencyWithdrawBeforeCheckResponse;
import com.net.retrofit.bean.AgencyWithdrawPriceListResponse;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.agency.withdraw.AgencyWithdrawPriceAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import irckwqgf.rmykpgbt;
import ivdykwfb.cmnpsoju;
import java.util.List;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.cdykhepx;
import rcmqpgjt.imynwpfb;
import rykwsojt.rwefjblt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyWithdrawAgentFragment extends BaseFragment<rwefjblt> {
    public static final vmkneqpo rmdnweqx = new vmkneqpo(null);
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$special$$inlined$activityViewModels$default$4
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public String irdyhqob = "0";
    public final kotlin.rayksgxt cmdkheqj = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyWithdrawPriceAdapter>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$adapter$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final AgencyWithdrawPriceAdapter invoke() {
            AgencyWithdrawPriceAdapter agencyWithdrawPriceAdapter = new AgencyWithdrawPriceAdapter();
            agencyWithdrawPriceAdapter.rweobxtu(this.rayksgxt.vrahqpbl().ivramyku, R.layout.voiceroom_base_empty_view);
            return agencyWithdrawPriceAdapter;
        }
    });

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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_withdraw_agent, (ViewGroup) null, false);
        int i = R.id.deter;
        TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.deter, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.diamond;
            GradientTextView gradientTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.diamond, constraintLayoutInflate);
            if (gradientTextViewIcdkqoxt != null) {
                i = R.id.diamondCl;
                if (cdhnwfbx.icdkqoxt(R.id.diamondCl, constraintLayoutInflate) != null) {
                    i = R.id.diamond_dollar;
                    GradientTextView gradientTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.diamond_dollar, constraintLayoutInflate);
                    if (gradientTextViewIcdkqoxt2 != null) {
                        i = R.id.diamondTitle;
                        if (cdhnwfbx.icdkqoxt(R.id.diamondTitle, constraintLayoutInflate) != null) {
                            i = R.id.recyclerView;
                            RecyclerView recyclerViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.recyclerView, constraintLayoutInflate);
                            if (recyclerViewIcdkqoxt != null) {
                                return new rwefjblt(constraintLayoutInflate, textViewIcdkqoxt, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, recyclerViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final AgencyWithdrawPriceAdapter ircdkpjt() {
        return (AgencyWithdrawPriceAdapter) this.cmdkheqj.getValue();
    }

    public final AgencyWithdrawViewModel irmysgfb() {
        return (AgencyWithdrawViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((VoiceRoomWalletViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                String strVmkneqpo;
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                if (cdykhepxVar2 == null || (strVmkneqpo = cdykhepxVar2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyWithdrawAgentFragment agencyWithdrawAgentFragment = this.rayksgxt;
                agencyWithdrawAgentFragment.irdyhqob = strVmkneqpo;
                agencyWithdrawAgentFragment.vrahqpbl().ameqpsol.setText(cdykhepxVar2 != null ? cdykhepxVar2.vmkneqpo() : null);
                agencyWithdrawAgentFragment.vrahqpbl().rayksgxt.setText(cmnpsoju.irdyhqob(cdykhepxVar2 != null ? cdykhepxVar2.cmnpsoju() : null, "$"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ircmdwst.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyWalletDiamondResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyWalletDiamondResponse agencyWalletDiamondResponse) {
                String strVmkneqpo;
                AgencyWalletDiamondResponse agencyWalletDiamondResponse2 = agencyWalletDiamondResponse;
                if (agencyWalletDiamondResponse2 == null || (strVmkneqpo = agencyWalletDiamondResponse2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyWithdrawAgentFragment agencyWithdrawAgentFragment = this.rayksgxt;
                agencyWithdrawAgentFragment.irdyhqob = strVmkneqpo;
                agencyWithdrawAgentFragment.vrahqpbl().ameqpsol.setText(agencyWithdrawAgentFragment.irdyhqob);
                agencyWithdrawAgentFragment.vrahqpbl().rayksgxt.setText(cmnpsoju.irdyhqob(agencyWalletDiamondResponse2 != null ? agencyWalletDiamondResponse2.cmnpsoju() : null, "$"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl();
        irmysgfb().vrmdykex.adhwqgfj(this, new cmnpsoju(new rmykpgbt<List<? extends AgencyWithdrawPriceListResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends AgencyWithdrawPriceListResponse> list) {
                AgencyWithdrawAgentFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawAgentFragment.rmdnweqx;
                this.rayksgxt.ircdkpjt().vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrdkhpbx.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyWithdrawBeforeCheckResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyWithdrawBeforeCheckResponse agencyWithdrawBeforeCheckResponse) {
                AgencyWithdrawAgentFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawAgentFragment.rmdnweqx;
                AgencyWithdrawAgentFragment agencyWithdrawAgentFragment = this.rayksgxt;
                AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = (AgencyWithdrawPriceListResponse) ((vmkneqpo) agencyWithdrawAgentFragment.ircdkpjt()).neqsfblt.get(agencyWithdrawAgentFragment.ircdkpjt().iramdesf);
                String balance = agencyWithdrawAgentFragment.irdyhqob;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(balance, "balance");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/withdraw_agent_confirm_again").withString("balance", balance).withSerializable("price", agencyWithdrawPriceListResponse).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vryhnwqf.adhwqgfj(this, new cmnpsoju(new rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                FragmentActivity fragmentActivityRequireActivity = this.rayksgxt.requireActivity();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ivhgbltu.adhwqgfj(this, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$initData$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                this.rayksgxt.rmykpgbt(it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strAmeqpsol;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyWithdrawAgentFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawAgentFragment.rmdnweqx;
                AgencyWithdrawAgentFragment agencyWithdrawAgentFragment = this.rayksgxt;
                AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = (AgencyWithdrawPriceListResponse) ((vmkneqpo) agencyWithdrawAgentFragment.ircdkpjt()).neqsfblt.get(agencyWithdrawAgentFragment.ircdkpjt().iramdesf);
                AgencyWithdrawViewModel agencyWithdrawViewModelIrmysgfb = agencyWithdrawAgentFragment.irmysgfb();
                if (agencyWithdrawPriceListResponse == null || (strAmeqpsol = agencyWithdrawPriceListResponse.ameqpsol()) == null) {
                    strAmeqpsol = "";
                }
                agencyWithdrawViewModelIrmysgfb.ircmdwst("GUILD", strAmeqpsol, null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) ircdkpjt()).irdyhqob = new ikhwpfjl(this, 18);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rwefjblt rwefjbltVarVrahqpbl = vrahqpbl();
        rwefjbltVarVrahqpbl.ivramyku.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        vrahqpbl().ivramyku.setAdapter(ircdkpjt());
    }
}