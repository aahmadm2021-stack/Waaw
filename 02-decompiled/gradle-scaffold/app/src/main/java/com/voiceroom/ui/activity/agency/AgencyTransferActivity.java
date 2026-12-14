package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.AgencyTransferBeforeCheckResponse;
import com.net.retrofit.bean.AgencyWalletDiamondResponse;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.dialog.agency.AgencyCommonSuccessDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import java.math.BigDecimal;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.acmynblt;
import rcmqpgjt.cdykhepx;
import rcmqpgjt.imynwpfb;
import rykwsojt.keqpflxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyTransferActivity extends BaseActivity<keqpflxu> {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public boolean ihpsofjb;
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy vrmdykex;
    public String cmdkheqj = "0";
    public String rmdnweqx = "0";
    public String rmykpgbt = "";

    public static final class ameqpsol implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public AgencyTransferActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$special$$inlined$viewModels$default$3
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
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$special$$inlined$viewModels$default$6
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

    /* JADX WARN: Code duplicated, block: B:7:0x0036  */
    public static final void dkqsgfxu(AgencyTransferActivity agencyTransferActivity) {
        boolean z;
        keqpflxu keqpflxuVarAdynwesg = agencyTransferActivity.adynwesg();
        Editable text = agencyTransferActivity.adynwesg().ihpsofjb.getText();
        cdhnwfbx.ivramyku(text, "mBinding.idEdit.text");
        if (text.length() > 0) {
            Editable text2 = agencyTransferActivity.adynwesg().cmnpsoju.getText();
            cdhnwfbx.ivramyku(text2, "mBinding.amountEdit.text");
            if (text2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        keqpflxuVarAdynwesg.ikhwpfjl.setEnabled(z);
    }

    public static final void ircdkpjt(AgencyTransferActivity agencyTransferActivity, AgencyTransferBeforeCheckResponse agencyTransferBeforeCheckResponse) {
        String strCmnpsoju;
        agencyTransferActivity.adynwesg().vryhnwqf.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_transfer_deter_confirm));
        hnqsgjbt.adhwqgfj(agencyTransferActivity.adynwesg().cdhnwfbx, false);
        hnqsgjbt.adhwqgfj(agencyTransferActivity.adynwesg().rachnptu, true);
        if (agencyTransferBeforeCheckResponse == null || (strCmnpsoju = agencyTransferBeforeCheckResponse.cmnpsoju()) == null) {
            strCmnpsoju = "";
        }
        agencyTransferActivity.rmykpgbt = strCmnpsoju;
        float f = 82;
        myweqsfj.cmdkheqj(agencyTransferActivity.adynwesg().ivramyku, agencyTransferBeforeCheckResponse != null ? agencyTransferBeforeCheckResponse.vmkneqpo() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        agencyTransferActivity.adynwesg().vrdkhpbx.setText(agencyTransferBeforeCheckResponse != null ? agencyTransferBeforeCheckResponse.ameqpsol() : null);
        agencyTransferActivity.adynwesg().rmykpgbt.setText(acdywgoj.rayksgxt.rmykpgbt("ID ", agencyTransferActivity.rmykpgbt));
        String string = agencyTransferActivity.adynwesg().cmnpsoju.getText().toString();
        BigDecimal bigDecimalSubtract = new BigDecimal(agencyTransferActivity.cmdkheqj).subtract(new BigDecimal(string));
        agencyTransferActivity.adynwesg().rayksgxt.setText(agencyTransferActivity.cmdkheqj);
        agencyTransferActivity.adynwesg().rmdnweqx.setText(acdywgoj.rayksgxt.rmykpgbt("-", string));
        agencyTransferActivity.adynwesg().adhwqgfj.setText(bigDecimalSubtract.toString());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        irmysgfb().ikhwpfjl.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                AgencyTransferActivity agencyTransferActivity = this.rayksgxt;
                agencyTransferActivity.adynwesg().ameqpsol.setText(str);
                AgencyTransferActivity.dkqsgfxu(agencyTransferActivity);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ivramyku.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                String strVmkneqpo;
                String strCmnpsoju;
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                String str = "0";
                if (cdykhepxVar2 == null || (strVmkneqpo = cdykhepxVar2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyTransferActivity agencyTransferActivity = this.rayksgxt;
                agencyTransferActivity.cmdkheqj = strVmkneqpo;
                if (cdykhepxVar2 != null && (strCmnpsoju = cdykhepxVar2.cmnpsoju()) != null) {
                    str = strCmnpsoju;
                }
                agencyTransferActivity.rmdnweqx = str;
                agencyTransferActivity.adynwesg().irdyhqob.setText(cdykhepxVar2 != null ? cdykhepxVar2.vmkneqpo() : null);
                agencyTransferActivity.adynwesg().cmdkheqj.setText(ivdykwfb.cmnpsoju.irdyhqob(agencyTransferActivity.rmdnweqx, "$"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().ircmdwst.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<AgencyWalletDiamondResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyWalletDiamondResponse agencyWalletDiamondResponse) {
                String strVmkneqpo;
                String strCmnpsoju;
                AgencyWalletDiamondResponse agencyWalletDiamondResponse2 = agencyWalletDiamondResponse;
                String str = "0";
                if (agencyWalletDiamondResponse2 == null || (strVmkneqpo = agencyWalletDiamondResponse2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyTransferActivity agencyTransferActivity = this.rayksgxt;
                agencyTransferActivity.cmdkheqj = strVmkneqpo;
                if (agencyWalletDiamondResponse2 != null && (strCmnpsoju = agencyWalletDiamondResponse2.cmnpsoju()) != null) {
                    str = strCmnpsoju;
                }
                agencyTransferActivity.rmdnweqx = str;
                agencyTransferActivity.adynwesg().irdyhqob.setText(agencyTransferActivity.cmdkheqj);
                agencyTransferActivity.adynwesg().cmdkheqj.setText(ivdykwfb.cmnpsoju.irdyhqob(agencyTransferActivity.rmdnweqx, "$"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().rkepsjbu.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<acmynblt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(acmynblt acmynbltVar) {
                acmynblt acmynbltVar2 = acmynbltVar;
                AgencyTransferActivity agencyTransferActivity = this.rayksgxt;
                if (agencyTransferActivity.ihpsofjb) {
                    agencyTransferActivity.adynwesg().cmdkheqj.setText(ivdykwfb.cmnpsoju.irdyhqob(agencyTransferActivity.rmdnweqx, "$"));
                }
                agencyTransferActivity.adynwesg().ameqpsol.setText(acdywgoj.rayksgxt.rmykpgbt("$", acmynbltVar2 != null ? acmynbltVar2.vmkneqpo() : null));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        final int i = 0;
        vayhefxu().irdyhqob.adhwqgfj(this, new neqsfblt(this) { // from class: com.voiceroom.ui.activity.agency.rmdnweqx
            public final /* synthetic */ AgencyTransferActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                final AgencyTransferActivity this$0 = this.cmnpsoju;
                switch (i) {
                    case 0:
                        int i2 = AgencyTransferActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        String strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_agency_transfer_transfer_success);
                        irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar2 = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$5$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                this$0.finish();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager, strRayksgxt, vmkneqpoVar2);
                        break;
                    default:
                        int i3 = AgencyTransferActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar3 = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager2 = this$0.getSupportFragmentManager();
                        cdhnwfbx.ivramyku(supportFragmentManager2, "supportFragmentManager");
                        String strRayksgxt2 = StringExtKt.rayksgxt(R.string.voiceroom_agency_transfer_transfer_success);
                        irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar4 = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$6$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                this$0.finish();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar3.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager2, strRayksgxt2, vmkneqpoVar4);
                        break;
                }
            }
        });
        final int i2 = 1;
        vayhefxu().rmdnweqx.adhwqgfj(this, new neqsfblt(this) { // from class: com.voiceroom.ui.activity.agency.rmdnweqx
            public final /* synthetic */ AgencyTransferActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                final AgencyTransferActivity this$0 = this.cmnpsoju;
                switch (i2) {
                    case 0:
                        int i3 = AgencyTransferActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        String strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_agency_transfer_transfer_success);
                        irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar2 = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$5$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                this$0.finish();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager, strRayksgxt, vmkneqpoVar2);
                        break;
                    default:
                        int i4 = AgencyTransferActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyCommonSuccessDialog.vmkneqpo vmkneqpoVar3 = AgencyCommonSuccessDialog.adhwqgfj;
                        FragmentManager supportFragmentManager2 = this$0.getSupportFragmentManager();
                        cdhnwfbx.ivramyku(supportFragmentManager2, "supportFragmentManager");
                        String strRayksgxt2 = StringExtKt.rayksgxt(R.string.voiceroom_agency_transfer_transfer_success);
                        irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar4 = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$6$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                this$0.finish();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        vmkneqpoVar3.getClass();
                        AgencyCommonSuccessDialog.vmkneqpo.vmkneqpo(supportFragmentManager2, strRayksgxt2, vmkneqpoVar4);
                        break;
                }
            }
        });
        vayhefxu().cdhnwfbx.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<AgencyTransferBeforeCheckResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyTransferBeforeCheckResponse agencyTransferBeforeCheckResponse) {
                AgencyTransferBeforeCheckResponse agencyTransferBeforeCheckResponse2 = agencyTransferBeforeCheckResponse;
                if (agencyTransferBeforeCheckResponse2 != null) {
                    AgencyTransferActivity.ircdkpjt(this.rayksgxt, agencyTransferBeforeCheckResponse2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().icdkqoxt.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<AgencyTransferBeforeCheckResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyTransferBeforeCheckResponse agencyTransferBeforeCheckResponse) {
                AgencyTransferBeforeCheckResponse agencyTransferBeforeCheckResponse2 = agencyTransferBeforeCheckResponse;
                if (agencyTransferBeforeCheckResponse2 != null) {
                    AgencyTransferActivity.ircdkpjt(this.rayksgxt, agencyTransferBeforeCheckResponse2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().rachnptu.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this.rayksgxt, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().rmkwqpsb.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this.rayksgxt, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().ivhgbltu.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initData$11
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

    public final VoiceRoomWalletViewModel irmysgfb() {
        return (VoiceRoomWalletViewModel) this.vrmdykex.getValue();
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.ihpsofjb) {
            vayhefxu().adhwqgfj();
        } else {
            irmysgfb().adhwqgfj();
        }
        irmysgfb().ivramyku();
        irmysgfb().ikhwpfjl();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_transfer, (ViewGroup) null, false);
        int i = R.id.amountEdit;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.amountEdit, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.amountEditDollar;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.amountEditDollar, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.availableBalance;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.availableBalance, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.avatar;
                    RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.avatar, constraintLayoutInflate);
                    if (roundImageViewIcdkqoxt != null) {
                        i = R.id.currentBalance;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.currentBalance, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.deter;
                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.deter, constraintLayoutInflate);
                            if (textViewIcdkqoxt4 != null) {
                                i = R.id.deterAgain;
                                TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.deterAgain, constraintLayoutInflate);
                                if (textViewIcdkqoxt5 != null) {
                                    i = R.id.diamond;
                                    GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamond, constraintLayoutInflate);
                                    if (gradientTextViewIcdkqoxt != null) {
                                        i = R.id.diamondCl;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondCl, constraintLayoutInflate) != null) {
                                            i = R.id.diamond_dollar;
                                            GradientTextView gradientTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamond_dollar, constraintLayoutInflate);
                                            if (gradientTextViewIcdkqoxt2 != null) {
                                                i = R.id.diamondTitle;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondTitle, constraintLayoutInflate) != null) {
                                                    i = R.id.editLl;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.editLl, constraintLayoutInflate) != null) {
                                                        i = R.id.giftQuantity;
                                                        TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.giftQuantity, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt6 != null) {
                                                            i = R.id.id;
                                                            TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.id, constraintLayoutInflate);
                                                            if (textViewIcdkqoxt7 != null) {
                                                                i = R.id.idEdit;
                                                                EditText editTextIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idEdit, constraintLayoutInflate);
                                                                if (editTextIcdkqoxt2 != null) {
                                                                    i = R.id.infoLl;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.infoLl, constraintLayoutInflate) != null) {
                                                                        i = R.id.name;
                                                                        TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.name, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt8 != null) {
                                                                            i = R.id.titleBar;
                                                                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
                                                                            if (viewIcdkqoxt != null) {
                                                                                akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                                                                                i = R.id.transferCl;
                                                                                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.transferCl, constraintLayoutInflate);
                                                                                if (constraintLayoutIcdkqoxt != null) {
                                                                                    i = R.id.transferDeterCl;
                                                                                    ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.transferDeterCl, constraintLayoutInflate);
                                                                                    if (constraintLayoutIcdkqoxt2 != null) {
                                                                                        return new keqpflxu(constraintLayoutInflate, editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, roundImageViewIcdkqoxt, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, textViewIcdkqoxt6, textViewIcdkqoxt7, editTextIcdkqoxt2, textViewIcdkqoxt8, cmnpsojuVarVmkneqpo, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        this.ihpsofjb = getIntent().getBooleanExtra("isGuild", false);
        mdkepoxu(true);
        adynwesg().vryhnwqf.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_data_transfer));
    }

    public final AgencyWithdrawViewModel vayhefxu() {
        return (AgencyWithdrawViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vryhnwqf.ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ikhwpfjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyTransferActivity agencyTransferActivity = this.rayksgxt;
                if (agencyTransferActivity.adynwesg().ihpsofjb.getText().toString().length() != 0 && agencyTransferActivity.adynwesg().cmnpsoju.getText().toString().length() != 0) {
                    String string = agencyTransferActivity.adynwesg().cmnpsoju.getText().toString();
                    agencyTransferActivity.rmykpgbt = agencyTransferActivity.adynwesg().ihpsofjb.getText().toString();
                    if (agencyTransferActivity.ihpsofjb) {
                        agencyTransferActivity.vayhefxu().irdyhqob(agencyTransferActivity.rmykpgbt, string);
                    } else {
                        agencyTransferActivity.vayhefxu().rachnptu(agencyTransferActivity.rmykpgbt, string);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyTransferActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyTransferActivity agencyTransferActivity = this.rayksgxt;
                String string = agencyTransferActivity.adynwesg().cmnpsoju.getText().toString();
                if (agencyTransferActivity.ihpsofjb) {
                    agencyTransferActivity.vayhefxu().cmdkheqj(agencyTransferActivity.rmykpgbt, string);
                } else {
                    agencyTransferActivity.vayhefxu().ihpsofjb(agencyTransferActivity.rmykpgbt, string);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        adynwesg().ihpsofjb.addTextChangedListener(new vmkneqpo());
        keqpflxu keqpflxuVarAdynwesg = adynwesg();
        keqpflxuVarAdynwesg.cmnpsoju.addTextChangedListener(new cmnpsoju());
    }

    public static final class cmnpsoju implements TextWatcher {
        public cmnpsoju() {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            int i4 = AgencyTransferActivity.vrdkhpbx;
            VoiceRoomWalletViewModel voiceRoomWalletViewModelIrmysgfb = AgencyTransferActivity.this.irmysgfb();
            String string = charSequence != null ? charSequence.toString() : null;
            if (string == null) {
                string = "";
            }
            voiceRoomWalletViewModelIrmysgfb.vrmdykex.setValue(string);
        }

        public final void afterTextChanged(Editable editable) {
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            AgencyTransferActivity.dkqsgfxu(AgencyTransferActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}