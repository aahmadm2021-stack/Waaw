package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.net.retrofit.bean.AgencyInfoResponse;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawAgentFragment;
import com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment;
import com.voiceroom.ui.viewmodel.AgencyInfoViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import com.voiceroom.ui.viewmodel.WithdrawSalaryViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import dykhpgtu.vdwqojbx;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.rcdeqgof;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyWithdrawActivity extends BaseActivity<rcdeqgof> {
    public static final /* synthetic */ int ihpsofjb = 0;
    public final ViewModelLazy cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy rmdnweqx;
    public boolean rmykpgbt;
    public final ViewModelLazy vrmdykex;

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

    public AgencyWithdrawActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(WithdrawSalaryViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        this.cmdkheqj = new ViewModelLazy(ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        this.rmdnweqx = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$10
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$special$$inlined$viewModels$default$12
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((AgencyInfoViewModel) this.rmdnweqx.getValue()).ivramyku(false);
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.rmykpgbt) {
            ((AgencyWithdrawViewModel) this.irdyhqob.getValue()).adhwqgfj();
        } else {
            ((VoiceRoomWalletViewModel) this.cmdkheqj.getValue()).adhwqgfj();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_withdraw_salary, (ViewGroup) null, false);
        int i = R.id.tab_view;
        TabLayout tabLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tab_view, linearLayoutInflate);
        if (tabLayoutIcdkqoxt != null) {
            i = R.id.title_bar;
            View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.title_bar, linearLayoutInflate);
            if (viewIcdkqoxt != null) {
                vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
                ViewPager2 viewPager2Icdkqoxt = cdhnwfbx.icdkqoxt(R.id.viewpager, linearLayoutInflate);
                if (viewPager2Icdkqoxt != null) {
                    return new rcdeqgof(linearLayoutInflate, tabLayoutIcdkqoxt, vdwqojbxVarVmkneqpo, viewPager2Icdkqoxt);
                }
                i = R.id.viewpager;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        this.rmykpgbt = getIntent().getBooleanExtra("isGuild", false);
        mdkepoxu(true);
        adynwesg().ameqpsol.ameqpsol.setText(R.string.voiceroom_agency_data_withdrawal);
        vdwqojbx vdwqojbxVar = adynwesg().ameqpsol;
        vdwqojbxVar.ivramyku.setBackgroundColor(getResources().getColor(R.color.color_white));
        vdwqojbxVar.ameqpsol.setTextColor(getResources().getColor(R.color.color_voice_333333));
        vdwqojbxVar.cmnpsoju.setColorFilter(getResources().getColor(R.color.color_voice_black));
        ((WithdrawSalaryViewModel) this.vrmdykex.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$initView$2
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
        ((AgencyInfoViewModel) this.rmdnweqx.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyInfoResponse agencyInfoResponse) {
                List listAdhwqgfj;
                int i = 2;
                AgencyInfoResponse agencyInfoResponse2 = agencyInfoResponse;
                int i2 = AgencyWithdrawActivity.ihpsofjb;
                AgencyWithdrawActivity agencyWithdrawActivity = this.rayksgxt;
                agencyWithdrawActivity.getClass();
                String strRmykpgbt = agencyInfoResponse2 != null ? agencyInfoResponse2.rmykpgbt() : null;
                kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strRmykpgbt, "MASTER");
                hnqsgjbt.adhwqgfj(agencyWithdrawActivity.adynwesg().cmnpsoju, !zVmkneqpo);
                List listCmnpsoju = zVmkneqpo ? kotlin.collections.cdhnwfbx.cmnpsoju(R.string.voiceroom_agency_withdraw_withdrawal_personal) : rachnptu.adhwqgfj(R.string.voiceroom_agency_withdraw_withdrawal_personal, R.string.voiceroom_agency_withdraw_withdrawal_agent);
                if (zVmkneqpo) {
                    AgencyWithdrawPersonalFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawPersonalFragment.vryhnwqf;
                    boolean z = agencyWithdrawActivity.rmykpgbt;
                    vmkneqpoVar.getClass();
                    AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment = new AgencyWithdrawPersonalFragment();
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isGuild", z);
                    agencyWithdrawPersonalFragment.setArguments(bundle);
                    listAdhwqgfj = kotlin.collections.cdhnwfbx.cmnpsoju(agencyWithdrawPersonalFragment);
                } else {
                    AgencyWithdrawPersonalFragment.vmkneqpo vmkneqpoVar2 = AgencyWithdrawPersonalFragment.vryhnwqf;
                    boolean z2 = agencyWithdrawActivity.rmykpgbt;
                    vmkneqpoVar2.getClass();
                    AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment2 = new AgencyWithdrawPersonalFragment();
                    Bundle bundle2 = new Bundle();
                    bundle2.putBoolean("isGuild", z2);
                    agencyWithdrawPersonalFragment2.setArguments(bundle2);
                    AgencyWithdrawAgentFragment.rmdnweqx.getClass();
                    listAdhwqgfj = rachnptu.adhwqgfj(agencyWithdrawPersonalFragment2, new AgencyWithdrawAgentFragment());
                }
                agencyWithdrawActivity.adynwesg().rayksgxt.setAdapter(new rdynqpgu.ameqpsol(agencyWithdrawActivity, listAdhwqgfj));
                new TabLayoutMediator(agencyWithdrawActivity.adynwesg().cmnpsoju, agencyWithdrawActivity.adynwesg().rayksgxt, new rayksgxt(listCmnpsoju, i)).attach();
                agencyWithdrawActivity.adynwesg().rayksgxt.setOffscreenPageLimit(listCmnpsoju.size());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
    }
}