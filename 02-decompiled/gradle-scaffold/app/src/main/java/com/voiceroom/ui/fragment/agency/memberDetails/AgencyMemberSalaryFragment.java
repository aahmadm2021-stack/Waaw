package com.voiceroom.ui.fragment.agency.memberDetails;

import com.bufallobill.pikatburungributmerdu.R;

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
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.adhwqgfj;
import com.example.common.view.dialog.rayksgxt;
import com.net.retrofit.bean.AgencyMemberSalaryInfoResponse;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.agency.AgencyMasterAndMemberDetailsViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.cyhsgfjx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyMemberSalaryFragment extends BaseFragment<cyhsgfjx> {
    public static final vmkneqpo rmykpgbt = new vmkneqpo(null);
    public int cmdkheqj;
    public final ViewModelLazy ikhwpfjl;
    public final StringBuilder irdyhqob;
    public int rmdnweqx;
    public rayksgxt vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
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

    public AgencyMemberSalaryFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberSalaryFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyMasterAndMemberDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberSalaryFragment$special$$inlined$viewModels$default$2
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
        this.irdyhqob = new StringBuilder();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_member_salary, (ViewGroup) null, false);
        int i = R.id.coinConversion;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.coinConversion, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.dateTv;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.dateTv, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.diamondTransfer;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondTransfer, constraintLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    i = R.id.line;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.monthlyBalance;
                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.monthlyBalance, constraintLayoutInflate);
                        if (textViewIcdkqoxt4 != null) {
                            i = R.id.monthlyDiamond;
                            TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.monthlyDiamond, constraintLayoutInflate);
                            if (textViewIcdkqoxt5 != null) {
                                i = R.id.salaryWithdrawal;
                                TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.salaryWithdrawal, constraintLayoutInflate);
                                if (textViewIcdkqoxt6 != null) {
                                    i = R.id.targetLl;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.targetLl, constraintLayoutInflate) != null) {
                                        return new cyhsgfjx(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6);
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
        AgencyMasterAndMemberDetailsViewModel agencyMasterAndMemberDetailsViewModel = (AgencyMasterAndMemberDetailsViewModel) viewModelLazy.getValue();
        adhwqgfj.vmkneqpo.getClass();
        agencyMasterAndMemberDetailsViewModel.vrmdykex(adhwqgfj.vmkneqpo.ivramyku());
        ((AgencyMasterAndMemberDetailsViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyMemberSalaryInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberSalaryFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyMemberSalaryInfoResponse agencyMemberSalaryInfoResponse) {
                String strIvramyku;
                String strVmkneqpo;
                String strRayksgxt;
                String strCmnpsoju;
                CharSequence charSequenceAmeqpsol;
                AgencyMemberSalaryInfoResponse agencyMemberSalaryInfoResponse2 = agencyMemberSalaryInfoResponse;
                AgencyMemberSalaryFragment agencyMemberSalaryFragment = this.rayksgxt;
                cyhsgfjx cyhsgfjxVarVrahqpbl = agencyMemberSalaryFragment.vrahqpbl();
                CharSequence charSequence = "0.00";
                if (agencyMemberSalaryInfoResponse2 == null || (strIvramyku = agencyMemberSalaryInfoResponse2.ivramyku()) == null) {
                    strIvramyku = "0.00";
                }
                cyhsgfjxVarVrahqpbl.ikhwpfjl.setText(strIvramyku);
                cyhsgfjx cyhsgfjxVarVrahqpbl2 = agencyMemberSalaryFragment.vrahqpbl();
                if (agencyMemberSalaryInfoResponse2 == null || (strVmkneqpo = agencyMemberSalaryInfoResponse2.vmkneqpo()) == null) {
                    strVmkneqpo = "0.00";
                }
                cyhsgfjxVarVrahqpbl2.adhwqgfj.setText(strVmkneqpo);
                cyhsgfjx cyhsgfjxVarVrahqpbl3 = agencyMemberSalaryFragment.vrahqpbl();
                if (agencyMemberSalaryInfoResponse2 == null || (strRayksgxt = agencyMemberSalaryInfoResponse2.rayksgxt()) == null) {
                    strRayksgxt = "0.00";
                }
                cyhsgfjxVarVrahqpbl3.vrmdykex.setText(strRayksgxt);
                cyhsgfjx cyhsgfjxVarVrahqpbl4 = agencyMemberSalaryFragment.vrahqpbl();
                if (agencyMemberSalaryInfoResponse2 == null || (strCmnpsoju = agencyMemberSalaryInfoResponse2.cmnpsoju()) == null) {
                    strCmnpsoju = "0.00";
                }
                cyhsgfjxVarVrahqpbl4.cmnpsoju.setText(strCmnpsoju);
                cyhsgfjx cyhsgfjxVarVrahqpbl5 = agencyMemberSalaryFragment.vrahqpbl();
                if (agencyMemberSalaryInfoResponse2 != null && (charSequenceAmeqpsol = agencyMemberSalaryInfoResponse2.ameqpsol()) != null) {
                    charSequence = charSequenceAmeqpsol;
                }
                cyhsgfjxVarVrahqpbl5.rayksgxt.setText(charSequence);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberSalaryFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyMemberSalaryFragment agencyMemberSalaryFragment = this.rayksgxt;
                if (agencyMemberSalaryFragment.vrmdykex == null) {
                    Context contextRequireContext = agencyMemberSalaryFragment.requireContext();
                    cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    rayksgxt rayksgxtVar = new rayksgxt(contextRequireContext, false);
                    agencyMemberSalaryFragment.vrmdykex = rayksgxtVar;
                    rayksgxtVar.vrdkhpbx = new cmnpsoju(agencyMemberSalaryFragment);
                }
                rayksgxt rayksgxtVar2 = agencyMemberSalaryFragment.vrmdykex;
                cdhnwfbx.ameqpsol(rayksgxtVar2);
                int i = agencyMemberSalaryFragment.cmdkheqj;
                int i2 = agencyMemberSalaryFragment.rmdnweqx;
                rayksgxtVar2.vrmdykex = i;
                rayksgxtVar2.irdyhqob = i2;
                rayksgxt rayksgxtVar3 = agencyMemberSalaryFragment.vrmdykex;
                cdhnwfbx.ameqpsol(rayksgxtVar3);
                rayksgxtVar3.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        cyhsgfjx cyhsgfjxVarVrahqpbl = vrahqpbl();
        adhwqgfj.vmkneqpo.getClass();
        cyhsgfjxVarVrahqpbl.ameqpsol.setText(adhwqgfj.vmkneqpo.ivramyku());
    }
}