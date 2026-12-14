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
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.AgencyWithdrawPriceListResponse;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import java.math.BigDecimal;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.ivknsgbu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyWithdrawAgentConfirmAgainActivity extends BaseActivity<ivknsgbu> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public AgencyWithdrawPriceListResponse cmdkheqj;
    public String irdyhqob = "0";
    public final ViewModelLazy vrmdykex;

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
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public AgencyWithdrawAgentConfirmAgainActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity$special$$inlined$viewModels$default$3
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
        String strVmkneqpo;
        adynwesg().cmnpsoju.setText(this.irdyhqob);
        AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = this.cmdkheqj;
        if (agencyWithdrawPriceListResponse == null || (strVmkneqpo = agencyWithdrawPriceListResponse.vmkneqpo()) == null) {
            strVmkneqpo = "0";
        }
        adynwesg().adhwqgfj.setText("-".concat(strVmkneqpo));
        adynwesg().ameqpsol.setText(new BigDecimal(this.irdyhqob).subtract(new BigDecimal(strVmkneqpo)).toString());
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).cmdkheqj.adhwqgfj(this, new rmykpgbt(this, 0));
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ivhgbltu.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                cdhnwfbx.ivramyku(it, "it");
                this.rayksgxt.rmykpgbt(it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_withdraw_agent_confirm_again, (ViewGroup) null, false);
        int i = R.id.accountTitle;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.accountTitle, constraintLayoutInflate) != null) {
            i = R.id.availableBalance;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.availableBalance, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.currentBalance;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.currentBalance, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.deter;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.deter, constraintLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.infoLl;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.infoLl, constraintLayoutInflate) != null) {
                            i = R.id.titleBar;
                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
                            if (viewIcdkqoxt != null) {
                                akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                                i = R.id.transferDeterCl;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.transferDeterCl, constraintLayoutInflate) != null) {
                                    i = R.id.withdraw;
                                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.withdraw, constraintLayoutInflate);
                                    if (textViewIcdkqoxt4 != null) {
                                        return new ivknsgbu(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, cmnpsojuVarVmkneqpo, textViewIcdkqoxt4);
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
        mdkepoxu(true);
        adynwesg().ivramyku.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_withdraw_withdrawal_confirm));
        String stringExtra = getIntent().getStringExtra("balance");
        if (stringExtra == null) {
            stringExtra = "0";
        }
        this.irdyhqob = stringExtra;
        AgencyWithdrawPriceListResponse serializableExtra = getIntent().getSerializableExtra("price");
        this.cmdkheqj = serializableExtra instanceof AgencyWithdrawPriceListResponse ? serializableExtra : null;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku.ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawAgentConfirmAgainActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strAmeqpsol;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = AgencyWithdrawAgentConfirmAgainActivity.rmdnweqx;
                AgencyWithdrawAgentConfirmAgainActivity agencyWithdrawAgentConfirmAgainActivity = this.rayksgxt;
                AgencyWithdrawViewModel agencyWithdrawViewModel = (AgencyWithdrawViewModel) agencyWithdrawAgentConfirmAgainActivity.vrmdykex.getValue();
                AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = agencyWithdrawAgentConfirmAgainActivity.cmdkheqj;
                if (agencyWithdrawPriceListResponse == null || (strAmeqpsol = agencyWithdrawPriceListResponse.ameqpsol()) == null) {
                    strAmeqpsol = "";
                }
                agencyWithdrawViewModel.vrdkhpbx("GUILD", strAmeqpsol, null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}