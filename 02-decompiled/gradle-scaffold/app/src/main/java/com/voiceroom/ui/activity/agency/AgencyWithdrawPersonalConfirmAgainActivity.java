package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.AgencyWalletDiamondResponse;
import com.net.retrofit.bean.AgencyWithdrawBeforeCheckResponse;
import com.net.retrofit.bean.AgencyWithdrawPriceListResponse;
import com.net.retrofit.bean.AgencyWithdrawWayListResponse;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.dialog.agency.AgencyCommonSuccessDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.cdykhepx;
import rykwsojt.irayejlu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyWithdrawPersonalConfirmAgainActivity extends BaseActivity<irayejlu> {
    public static final /* synthetic */ int vryhnwqf = 0;
    public String cmdkheqj = "0";
    public AgencyWithdrawWayListResponse ihpsofjb;
    public final ViewModelLazy irdyhqob;
    public boolean rmdnweqx;
    public AgencyWithdrawPriceListResponse rmykpgbt;
    public AgencyWithdrawBeforeCheckResponse vrdkhpbx;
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

    public AgencyWithdrawPersonalConfirmAgainActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$special$$inlined$viewModels$default$3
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
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$special$$inlined$viewModels$default$6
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

    public static final void dkqsgfxu(AgencyWithdrawPersonalConfirmAgainActivity agencyWithdrawPersonalConfirmAgainActivity) {
        irayejlu irayejluVarAdynwesg = agencyWithdrawPersonalConfirmAgainActivity.adynwesg();
        AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = agencyWithdrawPersonalConfirmAgainActivity.rmykpgbt;
        irayejluVarAdynwesg.adhwqgfj.setText(acdywgoj.rayksgxt.rmykpgbt("$", agencyWithdrawPriceListResponse != null ? agencyWithdrawPriceListResponse.cmnpsoju() : null));
        irayejlu irayejluVarAdynwesg2 = agencyWithdrawPersonalConfirmAgainActivity.adynwesg();
        AgencyWithdrawBeforeCheckResponse agencyWithdrawBeforeCheckResponse = agencyWithdrawPersonalConfirmAgainActivity.vrdkhpbx;
        irayejluVarAdynwesg2.cmnpsoju.setText(agencyWithdrawBeforeCheckResponse != null ? agencyWithdrawBeforeCheckResponse.vmkneqpo() : null);
        AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse2 = agencyWithdrawPersonalConfirmAgainActivity.rmykpgbt;
        String strVmkneqpo = agencyWithdrawPriceListResponse2 != null ? agencyWithdrawPriceListResponse2.vmkneqpo() : null;
        BigDecimal bigDecimalSubtract = new BigDecimal(agencyWithdrawPersonalConfirmAgainActivity.cmdkheqj).subtract(new BigDecimal(strVmkneqpo));
        agencyWithdrawPersonalConfirmAgainActivity.adynwesg().ameqpsol.setText(agencyWithdrawPersonalConfirmAgainActivity.cmdkheqj);
        agencyWithdrawPersonalConfirmAgainActivity.adynwesg().vrmdykex.setText(acdywgoj.rayksgxt.rmykpgbt("-", strVmkneqpo));
        agencyWithdrawPersonalConfirmAgainActivity.adynwesg().rayksgxt.setText(bigDecimalSubtract.toString());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((VoiceRoomWalletViewModel) this.irdyhqob.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<cdykhepx, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                String strVmkneqpo;
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                if (cdykhepxVar2 == null || (strVmkneqpo = cdykhepxVar2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyWithdrawPersonalConfirmAgainActivity agencyWithdrawPersonalConfirmAgainActivity = this.rayksgxt;
                agencyWithdrawPersonalConfirmAgainActivity.cmdkheqj = strVmkneqpo;
                AgencyWithdrawPersonalConfirmAgainActivity.dkqsgfxu(agencyWithdrawPersonalConfirmAgainActivity);
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ircmdwst.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyWalletDiamondResponse, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(AgencyWalletDiamondResponse agencyWalletDiamondResponse) {
                String strVmkneqpo;
                AgencyWalletDiamondResponse agencyWalletDiamondResponse2 = agencyWalletDiamondResponse;
                if (agencyWalletDiamondResponse2 == null || (strVmkneqpo = agencyWalletDiamondResponse2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyWithdrawPersonalConfirmAgainActivity agencyWithdrawPersonalConfirmAgainActivity = this.rayksgxt;
                agencyWithdrawPersonalConfirmAgainActivity.cmdkheqj = strVmkneqpo;
                AgencyWithdrawPersonalConfirmAgainActivity.dkqsgfxu(agencyWithdrawPersonalConfirmAgainActivity);
                return cdhnwfbx.vmkneqpo;
            }
        }));
        final int i = 0;
        ircdkpjt().rmykpgbt.adhwqgfj(this, new neqsfblt(this) { // from class: com.voiceroom.ui.activity.agency.vrdkhpbx
            public final /* synthetic */ AgencyWithdrawPersonalConfirmAgainActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                final AgencyWithdrawPersonalConfirmAgainActivity this$0 = this.cmnpsoju;
                switch (i) {
                    case 0:
                        int i2 = AgencyWithdrawPersonalConfirmAgainActivity.vryhnwqf;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        String strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_agency_withdraw_withdrawal_apply_success);
                        irckwqgf.vmkneqpo<cdhnwfbx> vmkneqpoVar2 = new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initData$3$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                this$0.finish();
                                return cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager, strRayksgxt, vmkneqpoVar2);
                        break;
                    default:
                        int i3 = AgencyWithdrawPersonalConfirmAgainActivity.vryhnwqf;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar3 = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager2 = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager2, "supportFragmentManager");
                        String strRayksgxt2 = StringExtKt.rayksgxt(R.string.voiceroom_agency_withdraw_withdrawal_apply_success);
                        irckwqgf.vmkneqpo<cdhnwfbx> vmkneqpoVar4 = new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initData$4$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                this$0.finish();
                                return cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar3.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager2, strRayksgxt2, vmkneqpoVar4);
                        break;
                }
            }
        });
        final int i2 = 1;
        ircdkpjt().cmdkheqj.adhwqgfj(this, new neqsfblt(this) { // from class: com.voiceroom.ui.activity.agency.vrdkhpbx
            public final /* synthetic */ AgencyWithdrawPersonalConfirmAgainActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                final AgencyWithdrawPersonalConfirmAgainActivity this$0 = this.cmnpsoju;
                switch (i2) {
                    case 0:
                        int i3 = AgencyWithdrawPersonalConfirmAgainActivity.vryhnwqf;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        String strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_agency_withdraw_withdrawal_apply_success);
                        irckwqgf.vmkneqpo<cdhnwfbx> vmkneqpoVar2 = new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initData$3$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                this$0.finish();
                                return cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager, strRayksgxt, vmkneqpoVar2);
                        break;
                    default:
                        int i4 = AgencyWithdrawPersonalConfirmAgainActivity.vryhnwqf;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar3 = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager2 = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager2, "supportFragmentManager");
                        String strRayksgxt2 = StringExtKt.rayksgxt(R.string.voiceroom_agency_withdraw_withdrawal_apply_success);
                        irckwqgf.vmkneqpo<cdhnwfbx> vmkneqpoVar4 = new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initData$4$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                this$0.finish();
                                return cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar3.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager2, strRayksgxt2, vmkneqpoVar4);
                        break;
                }
            }
        });
        ircdkpjt().ivhgbltu.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                this.rayksgxt.rmykpgbt(it.booleanValue());
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final AgencyWithdrawViewModel ircdkpjt() {
        return (AgencyWithdrawViewModel) this.vrmdykex.getValue();
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.rmdnweqx) {
            ircdkpjt().adhwqgfj();
        } else {
            ((VoiceRoomWalletViewModel) this.irdyhqob.getValue()).adhwqgfj();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_withdraw_personal_confirm_again, (ViewGroup) null, false);
        int i = R.id.account;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.account, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.accountTitle;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.accountTitle, constraintLayoutInflate) != null) {
                i = R.id.availableBalance;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.availableBalance, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.currentBalance;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.currentBalance, constraintLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.deter;
                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.deter, constraintLayoutInflate);
                        if (textViewIcdkqoxt4 != null) {
                            i = R.id.infoLl;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.infoLl, constraintLayoutInflate) != null) {
                                i = R.id.money;
                                TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.money, constraintLayoutInflate);
                                if (textViewIcdkqoxt5 != null) {
                                    i = R.id.titleBar;
                                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
                                    if (viewIcdkqoxt != null) {
                                        akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                                        i = R.id.transferDeterCl;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.transferDeterCl, constraintLayoutInflate) != null) {
                                            i = R.id.withdraw;
                                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.withdraw, constraintLayoutInflate);
                                            if (textViewIcdkqoxt6 != null) {
                                                return new irayejlu(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, cmnpsojuVarVmkneqpo, textViewIcdkqoxt6);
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
        this.rmdnweqx = getIntent().getBooleanExtra("isGuild", false);
        getIntent().getStringExtra("money");
        AgencyWithdrawPriceListResponse serializableExtra = getIntent().getSerializableExtra("price");
        this.rmykpgbt = serializableExtra instanceof AgencyWithdrawPriceListResponse ? serializableExtra : null;
        AgencyWithdrawWayListResponse serializableExtra2 = getIntent().getSerializableExtra("way");
        this.ihpsofjb = serializableExtra2 instanceof AgencyWithdrawWayListResponse ? serializableExtra2 : null;
        Serializable serializableExtra3 = getIntent().getSerializableExtra("info");
        this.vrdkhpbx = serializableExtra3 instanceof AgencyWithdrawBeforeCheckResponse ? (AgencyWithdrawBeforeCheckResponse) serializableExtra3 : null;
        mdkepoxu(true);
        adynwesg().ikhwpfjl.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_withdraw_withdrawal_confirm));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ikhwpfjl.ivramyku, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawPersonalConfirmAgainActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                String strAmeqpsol;
                String strCmnpsoju;
                String strAmeqpsol2;
                String strCmnpsoju2;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyWithdrawPersonalConfirmAgainActivity agencyWithdrawPersonalConfirmAgainActivity = this.rayksgxt;
                String str = "";
                if (agencyWithdrawPersonalConfirmAgainActivity.rmdnweqx) {
                    AgencyWithdrawViewModel agencyWithdrawViewModelIrcdkpjt = agencyWithdrawPersonalConfirmAgainActivity.ircdkpjt();
                    AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = agencyWithdrawPersonalConfirmAgainActivity.rmykpgbt;
                    if (agencyWithdrawPriceListResponse == null || (strAmeqpsol2 = agencyWithdrawPriceListResponse.ameqpsol()) == null) {
                        strAmeqpsol2 = "";
                    }
                    AgencyWithdrawWayListResponse agencyWithdrawWayListResponse = agencyWithdrawPersonalConfirmAgainActivity.ihpsofjb;
                    if (agencyWithdrawWayListResponse != null && (strCmnpsoju2 = agencyWithdrawWayListResponse.cmnpsoju()) != null) {
                        str = strCmnpsoju2;
                    }
                    agencyWithdrawViewModelIrcdkpjt.rmdnweqx(strAmeqpsol2, str);
                } else {
                    AgencyWithdrawViewModel agencyWithdrawViewModelIrcdkpjt2 = agencyWithdrawPersonalConfirmAgainActivity.ircdkpjt();
                    AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse2 = agencyWithdrawPersonalConfirmAgainActivity.rmykpgbt;
                    if (agencyWithdrawPriceListResponse2 == null || (strAmeqpsol = agencyWithdrawPriceListResponse2.ameqpsol()) == null) {
                        strAmeqpsol = "";
                    }
                    AgencyWithdrawWayListResponse agencyWithdrawWayListResponse2 = agencyWithdrawPersonalConfirmAgainActivity.ihpsofjb;
                    if (agencyWithdrawWayListResponse2 != null && (strCmnpsoju = agencyWithdrawWayListResponse2.cmnpsoju()) != null) {
                        str = strCmnpsoju;
                    }
                    agencyWithdrawViewModelIrcdkpjt2.vrdkhpbx("PERSONAL", strAmeqpsol, str);
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
    }
}