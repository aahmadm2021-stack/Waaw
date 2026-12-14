package com.voiceroom.ui.fragment.withdrawsalary;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.WithdrawSalaryWay;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.dialog.ModifyWithdrawalAccountDialog;
import com.voiceroom.ui.viewmodel.WithdrawSalaryViewModel;
import com.voiceroom.widgets.ameqpsol;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;
import rcmqpgjt.vrcyjxtu;
import rykwsojt.mdhnqpfx;

public final class WithdrawSalaryMyselfAccountFragment extends BaseFragment<mdhnqpfx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(WithdrawSalaryViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfAccountFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfAccountFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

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

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    public static final void ircdkpjt(WithdrawSalaryMyselfAccountFragment withdrawSalaryMyselfAccountFragment) {
        String strVmkneqpo;
        vrcyjxtu vrcyjxtuVar;
        boolean z;
        vrcyjxtu.cmnpsoju cmnpsojuVar = (vrcyjxtu.cmnpsoju) withdrawSalaryMyselfAccountFragment.irmysgfb().adhwqgfj.rayksgxt();
        if (cmnpsojuVar == null || (strVmkneqpo = cmnpsojuVar.vmkneqpo()) == null || (vrcyjxtuVar = (vrcyjxtu) withdrawSalaryMyselfAccountFragment.irmysgfb().ivramyku.rayksgxt()) == null) {
            return;
        }
        String strAmeqpsol = vrcyjxtuVar.ameqpsol();
        boolean z2 = false;
        if (strAmeqpsol != null) {
            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
            if (strAmeqpsol.equals("ENABLE")) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean z3 = (cdhnwfbx.vmkneqpo(vrcyjxtuVar.adhwqgfj(), "SELF_COLLECT") && strVmkneqpo.equals(vrcyjxtuVar.vrmdykex()) && cdhnwfbx.vmkneqpo(vrcyjxtuVar.ikhwpfjl(), withdrawSalaryMyselfAccountFragment.vrahqpbl().ameqpsol.getText().toString())) ? false : true;
        CharSequence text = withdrawSalaryMyselfAccountFragment.vrahqpbl().ameqpsol.getText();
        cdhnwfbx.ivramyku(text, "mBinding.tvPaymentAccount.text");
        boolean z4 = text.length() > 0;
        mdhnqpfx mdhnqpfxVarVrahqpbl = withdrawSalaryMyselfAccountFragment.vrahqpbl();
        if (z3 && z && z4) {
            z2 = true;
        }
        mdhnqpfxVarVrahqpbl.cmnpsoju.setEnabled(z2);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_withdraw_salary_myself_account, (ViewGroup) null, false);
        int i = R.id.cl_head;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_head, constraintLayoutInflate) != null) {
            i = R.id.tv_confirm;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_payment_account;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_payment_account, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.tv_payment_account_tip;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_payment_account_tip, constraintLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.tv_title;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                            return new mdhnqpfx(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final WithdrawSalaryViewModel irmysgfb() {
        return (WithdrawSalaryViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfAccountFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ModifyWithdrawalAccountDialog.vmkneqpo vmkneqpoVar = ModifyWithdrawalAccountDialog.ivramyku;
                final WithdrawSalaryMyselfAccountFragment withdrawSalaryMyselfAccountFragment = this.rayksgxt;
                FragmentManager parentFragmentManager = withdrawSalaryMyselfAccountFragment.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                String string = withdrawSalaryMyselfAccountFragment.vrahqpbl().ameqpsol.getText().toString();
                irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx> cdhnwfbxVar = new irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfAccountFragment$initData$1.1
                    {
                        super(2);
                    }

                    @Override // irckwqgf.cdhnwfbx
                    public final kotlin.cdhnwfbx invoke(String str, DialogFragment dialogFragment) {
                        String txt = str;
                        DialogFragment dialog = dialogFragment;
                        cdhnwfbx.adhwqgfj(txt, "txt");
                        cdhnwfbx.adhwqgfj(dialog, "dialog");
                        WithdrawSalaryMyselfAccountFragment withdrawSalaryMyselfAccountFragment2 = withdrawSalaryMyselfAccountFragment;
                        withdrawSalaryMyselfAccountFragment2.vrahqpbl().ameqpsol.setText(txt);
                        WithdrawSalaryMyselfAccountFragment.ircdkpjt(withdrawSalaryMyselfAccountFragment2);
                        dialog.dismissAllowingStateLoss();
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                };
                vmkneqpoVar.getClass();
                ModifyWithdrawalAccountDialog.vmkneqpo.vmkneqpo(parentFragmentManager, string, R.string.voiceroom_payment_account, cdhnwfbxVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfAccountFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                WithdrawSalaryMyselfAccountFragment withdrawSalaryMyselfAccountFragment = this.rayksgxt;
                vrcyjxtu.cmnpsoju cmnpsojuVar = (vrcyjxtu.cmnpsoju) withdrawSalaryMyselfAccountFragment.irmysgfb().adhwqgfj.rayksgxt();
                String strVmkneqpo = cmnpsojuVar != null ? cmnpsojuVar.vmkneqpo() : null;
                String string = withdrawSalaryMyselfAccountFragment.vrahqpbl().ameqpsol.getText().toString();
                if (strVmkneqpo == null || strVmkneqpo.length() == 0) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_text_please_select_channel);
                } else if (string.length() == 0) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_text_please_input_account);
                } else {
                    withdrawSalaryMyselfAccountFragment.irmysgfb().adhwqgfj(WithdrawSalaryWay.ivramyku, strVmkneqpo, string);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        vrahqpbl().ameqpsol.addTextChangedListener(new vmkneqpo());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        irmysgfb().ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<vrcyjxtu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfAccountFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrcyjxtu vrcyjxtuVar) {
                vrcyjxtu vrcyjxtuVar2 = vrcyjxtuVar;
                String strVrmdykex = vrcyjxtuVar2 != null ? vrcyjxtuVar2.vrmdykex() : null;
                WithdrawSalaryMyselfAccountFragment withdrawSalaryMyselfAccountFragment = this.rayksgxt;
                vrcyjxtu.cmnpsoju cmnpsojuVar = (vrcyjxtu.cmnpsoju) withdrawSalaryMyselfAccountFragment.irmysgfb().adhwqgfj.rayksgxt();
                if (cdhnwfbx.vmkneqpo(strVrmdykex, cmnpsojuVar != null ? cmnpsojuVar.vmkneqpo() : null)) {
                    withdrawSalaryMyselfAccountFragment.vrahqpbl().ameqpsol.setText(vrcyjxtuVar2 != null ? vrcyjxtuVar2.ikhwpfjl() : null);
                }
                WithdrawSalaryMyselfAccountFragment.ircdkpjt(withdrawSalaryMyselfAccountFragment);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vrcyjxtu.cmnpsoju cmnpsojuVar = (vrcyjxtu.cmnpsoju) irmysgfb().adhwqgfj.rayksgxt();
        SpannableString spannableString = new SpannableString(rayksgxt.rmykpgbt("  ", cmnpsojuVar != null ? cmnpsojuVar.rayksgxt() : null));
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        spannableString.setSpan(new ameqpsol(contextRequireContext, R.mipmap.icon_withdraw_salary_tip), 0, 1, 17);
        vrahqpbl().rayksgxt.setText(spannableString);
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            int length = editable != null ? editable.length() : 0;
            WithdrawSalaryMyselfAccountFragment withdrawSalaryMyselfAccountFragment = WithdrawSalaryMyselfAccountFragment.this;
            withdrawSalaryMyselfAccountFragment.vrahqpbl().ameqpsol.setSelected(length > 0);
            withdrawSalaryMyselfAccountFragment.vrahqpbl().cmnpsoju.setEnabled(length > 0);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}