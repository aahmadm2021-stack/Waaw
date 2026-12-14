package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.GradientTextView;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.AgencyMemberWithdrawRecordResponse;
import com.net.retrofit.bean.AgencyWalletDiamondResponse;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.agency.withdraw.AgencyMemberWithdrawRecordAdapter;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.neqsfblt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyMemberWithdrawRecordActivity extends BaseActivity<neqsfblt> {
    public final kotlin.rayksgxt irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyMemberWithdrawRecordAdapter>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$mAdapter$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final AgencyMemberWithdrawRecordAdapter invoke() {
            AgencyMemberWithdrawRecordAdapter agencyMemberWithdrawRecordAdapter = new AgencyMemberWithdrawRecordAdapter();
            agencyMemberWithdrawRecordAdapter.rweobxtu(this.rayksgxt.adynwesg().rayksgxt, R.layout.voiceroom_base_empty_view);
            return agencyMemberWithdrawRecordAdapter;
        }
    });
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public AgencyMemberWithdrawRecordActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$special$$inlined$viewModels$default$3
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
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ivramyku();
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ihpsofjb.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyMemberWithdrawRecordResponse, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(AgencyMemberWithdrawRecordResponse agencyMemberWithdrawRecordResponse) {
                AgencyMemberWithdrawRecordResponse agencyMemberWithdrawRecordResponse2 = agencyMemberWithdrawRecordResponse;
                AgencyMemberWithdrawRecordActivity agencyMemberWithdrawRecordActivity = this.rayksgxt;
                agencyMemberWithdrawRecordActivity.adynwesg().cmnpsoju.setText(agencyMemberWithdrawRecordResponse2 != null ? agencyMemberWithdrawRecordResponse2.vmkneqpo() : null);
                agencyMemberWithdrawRecordActivity.adynwesg().ameqpsol.setText(ivdykwfb.cmnpsoju.irdyhqob(agencyMemberWithdrawRecordResponse2 != null ? agencyMemberWithdrawRecordResponse2.cmnpsoju() : null, "$"));
                agencyMemberWithdrawRecordActivity.adynwesg().ikhwpfjl.setText(agencyMemberWithdrawRecordResponse2 != null ? agencyMemberWithdrawRecordResponse2.rayksgxt() : null);
                ((AgencyMemberWithdrawRecordAdapter) agencyMemberWithdrawRecordActivity.irdyhqob.getValue()).vmnepjlt(agencyMemberWithdrawRecordResponse2 != null ? agencyMemberWithdrawRecordResponse2.ameqpsol() : null);
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ircmdwst.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyWalletDiamondResponse, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(AgencyWalletDiamondResponse agencyWalletDiamondResponse) {
                AgencyWalletDiamondResponse agencyWalletDiamondResponse2 = agencyWalletDiamondResponse;
                this.rayksgxt.adynwesg().cmnpsoju.setText(agencyWalletDiamondResponse2 != null ? agencyWalletDiamondResponse2.vmkneqpo() : null);
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        ((AgencyWithdrawViewModel) this.vrmdykex.getValue()).adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_member_withdraw_record, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.diamondBalance;
            GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondBalance, constraintLayoutInflate);
            if (gradientTextViewIcdkqoxt != null) {
                i = R.id.diamondBalanceDollar;
                GradientTextView gradientTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondBalanceDollar, constraintLayoutInflate);
                if (gradientTextViewIcdkqoxt2 != null) {
                    i = R.id.diamondCl;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondCl, constraintLayoutInflate) != null) {
                        i = R.id.diamondTitle;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondTitle, constraintLayoutInflate) != null) {
                            i = R.id.recyclerView;
                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerView, constraintLayoutInflate);
                            if (recyclerViewIcdkqoxt != null) {
                                i = R.id.titleBar;
                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
                                if (viewIcdkqoxt != null) {
                                    akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                                    i = R.id.transfer;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.transfer, constraintLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        i = R.id.transferCl;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.transferCl, constraintLayoutInflate) != null) {
                                            i = R.id.withDrawDiamond;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.withDrawDiamond, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                i = R.id.withDrawDiamondLl;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.withDrawDiamondLl, constraintLayoutInflate) != null) {
                                                    i = R.id.withdrawal;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.withdrawal, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        return new neqsfblt(constraintLayoutInflate, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, recyclerViewIcdkqoxt, cmnpsojuVarVmkneqpo, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        TextView textView = adynwesg().vrmdykex;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        boolean z = false;
        if (userBeanAmeqpsol != null && userBeanAmeqpsol.rkepsjbu()) {
            z = true;
        }
        hnqsgjbt.adhwqgfj(textView, !z);
        mdkepoxu(true);
        adynwesg().ivramyku.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_member_withdrawal_record));
        neqsfblt neqsfbltVarAdynwesg = adynwesg();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = neqsfbltVarAdynwesg.rayksgxt;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter((AgencyMemberWithdrawRecordAdapter) this.irdyhqob.getValue());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku.ivramyku, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$initListener$2
            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/withdraw_salary").withBoolean("isGuild", true).navigation();
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMemberWithdrawRecordActivity$initListener$3
            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_transfer").withBoolean("isGuild", true).navigation();
                return cdhnwfbx.vmkneqpo;
            }
        });
    }
}