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
import com.example.common.widget.StringPickerDialog;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.dialog.ModifyWithdrawalAccountDialog;
import com.voiceroom.ui.viewmodel.WithdrawSalaryViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;
import rcmqpgjt.imdpgltu;
import rcmqpgjt.vrcyjxtu;
import rykwsojt.racgoblu;
import vckhqsbl.ivramyku;

public final class WithdrawSalaryMyselfBankFragment extends BaseFragment<racgoblu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(WithdrawSalaryViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public int vrmdykex;

    public static final class ivramyku implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public ivramyku(rmykpgbt rmykpgbtVar) {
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

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public static final void ircdkpjt(WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment) {
        boolean z;
        vrcyjxtu vrcyjxtuVar = (vrcyjxtu) withdrawSalaryMyselfBankFragment.irmysgfb().ivramyku.rayksgxt();
        if (vrcyjxtuVar == null) {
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
        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(vrcyjxtuVar.vrmdykex(), "BANK");
        vrcyjxtu.vmkneqpo vmkneqpoVarVmkneqpo = vrcyjxtuVar.vmkneqpo();
        boolean z3 = (cdhnwfbx.vmkneqpo(vrcyjxtuVar.adhwqgfj(), "SELF_COLLECT") && zVmkneqpo && !(!cdhnwfbx.vmkneqpo(withdrawSalaryMyselfBankFragment.vrahqpbl().ameqpsol.getText().toString(), vmkneqpoVarVmkneqpo != null ? vmkneqpoVarVmkneqpo.vmkneqpo() : null) || !cdhnwfbx.vmkneqpo(withdrawSalaryMyselfBankFragment.vrahqpbl().rayksgxt.getText().toString(), vmkneqpoVarVmkneqpo.rayksgxt()) || !cdhnwfbx.vmkneqpo(withdrawSalaryMyselfBankFragment.vrahqpbl().adhwqgfj.getText().toString(), vmkneqpoVarVmkneqpo.ameqpsol()) || !cdhnwfbx.vmkneqpo(withdrawSalaryMyselfBankFragment.vrahqpbl().cmnpsoju.getText().toString(), vmkneqpoVarVmkneqpo.cmnpsoju()))) ? false : true;
        racgoblu racgobluVarVrahqpbl = withdrawSalaryMyselfBankFragment.vrahqpbl();
        if (z3 && z) {
            z2 = true;
        }
        racgobluVarVrahqpbl.ivramyku.setEnabled(z2);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_withdraw_salary_myself_bank, (ViewGroup) null, false);
        int i = R.id.tv_address;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_address, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tv_bank_account;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_bank_account, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tv_bank_name;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_bank_name, constraintLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    i = R.id.tv_confirm;
                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
                    if (textViewIcdkqoxt4 != null) {
                        i = R.id.tv_full_name;
                        TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_full_name, constraintLayoutInflate);
                        if (textViewIcdkqoxt5 != null) {
                            i = R.id.tv_payment_account_tip;
                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_payment_account_tip, constraintLayoutInflate);
                            if (textViewIcdkqoxt6 != null) {
                                return new racgoblu(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6);
                            }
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
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ModifyWithdrawalAccountDialog.vmkneqpo vmkneqpoVar = ModifyWithdrawalAccountDialog.ivramyku;
                final WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment = this.rayksgxt;
                FragmentManager parentFragmentManager = withdrawSalaryMyselfBankFragment.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                String string = withdrawSalaryMyselfBankFragment.vrahqpbl().ameqpsol.getText().toString();
                irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx> cdhnwfbxVar = new irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$1.1
                    {
                        super(2);
                    }

                    @Override // irckwqgf.cdhnwfbx
                    public final kotlin.cdhnwfbx invoke(String str, DialogFragment dialogFragment) {
                        String txt = str;
                        DialogFragment dialog = dialogFragment;
                        cdhnwfbx.adhwqgfj(txt, "txt");
                        cdhnwfbx.adhwqgfj(dialog, "dialog");
                        WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment2 = withdrawSalaryMyselfBankFragment;
                        withdrawSalaryMyselfBankFragment2.vrahqpbl().ameqpsol.setText(txt);
                        dialog.dismissAllowingStateLoss();
                        WithdrawSalaryMyselfBankFragment.ircdkpjt(withdrawSalaryMyselfBankFragment2);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                };
                vmkneqpoVar.getClass();
                ModifyWithdrawalAccountDialog.vmkneqpo.vmkneqpo(parentFragmentManager, string, R.string.voiceroom_text_bank_number, cdhnwfbxVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment = this.rayksgxt;
                final Iterable iterable = (List) withdrawSalaryMyselfBankFragment.irmysgfb().vrmdykex.rayksgxt();
                Collection collection = (Collection) iterable;
                if (collection == null || collection.isEmpty()) {
                    withdrawSalaryMyselfBankFragment.irmysgfb().ivramyku();
                } else {
                    Iterable iterable2 = iterable;
                    ArrayList arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable2, 10));
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((imdpgltu) it2.next()).vmkneqpo());
                    }
                    ArrayList arrayListMyweqsfj = kotlin.collections.neqsfblt.myweqsfj(arrayList);
                    StringPickerDialog.vmkneqpo vmkneqpoVar = StringPickerDialog.ikhwpfjl;
                    FragmentManager childFragmentManager = withdrawSalaryMyselfBankFragment.getChildFragmentManager();
                    cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                    int i = withdrawSalaryMyselfBankFragment.vrmdykex;
                    rmykpgbt<Integer, kotlin.cdhnwfbx> rmykpgbtVar = new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // irckwqgf.rmykpgbt
                        public final kotlin.cdhnwfbx invoke(Integer num) {
                            int iIntValue = ((Number) num).intValue();
                            WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment2 = withdrawSalaryMyselfBankFragment;
                            withdrawSalaryMyselfBankFragment2.vrmdykex = iIntValue;
                            withdrawSalaryMyselfBankFragment2.vrahqpbl().rayksgxt.setText(((imdpgltu) iterable.get(iIntValue)).vmkneqpo());
                            WithdrawSalaryMyselfBankFragment.ircdkpjt(withdrawSalaryMyselfBankFragment2);
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    };
                    vmkneqpoVar.getClass();
                    StringPickerDialog stringPickerDialog = new StringPickerDialog();
                    stringPickerDialog.rayksgxt = arrayListMyweqsfj;
                    stringPickerDialog.ivramyku = rmykpgbtVar;
                    stringPickerDialog.adhwqgfj = i;
                    stringPickerDialog.show(childFragmentManager, "StringPickerDialog");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ModifyWithdrawalAccountDialog.vmkneqpo vmkneqpoVar = ModifyWithdrawalAccountDialog.ivramyku;
                final WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment = this.rayksgxt;
                FragmentManager parentFragmentManager = withdrawSalaryMyselfBankFragment.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                String string = withdrawSalaryMyselfBankFragment.vrahqpbl().adhwqgfj.getText().toString();
                irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx> cdhnwfbxVar = new irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$3.1
                    {
                        super(2);
                    }

                    @Override // irckwqgf.cdhnwfbx
                    public final kotlin.cdhnwfbx invoke(String str, DialogFragment dialogFragment) {
                        String txt = str;
                        DialogFragment dialog = dialogFragment;
                        cdhnwfbx.adhwqgfj(txt, "txt");
                        cdhnwfbx.adhwqgfj(dialog, "dialog");
                        WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment2 = withdrawSalaryMyselfBankFragment;
                        withdrawSalaryMyselfBankFragment2.vrahqpbl().adhwqgfj.setText(txt);
                        dialog.dismissAllowingStateLoss();
                        WithdrawSalaryMyselfBankFragment.ircdkpjt(withdrawSalaryMyselfBankFragment2);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                };
                vmkneqpoVar.getClass();
                ModifyWithdrawalAccountDialog.vmkneqpo.vmkneqpo(parentFragmentManager, string, R.string.voiceroom_text_full_name, cdhnwfbxVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ModifyWithdrawalAccountDialog.vmkneqpo vmkneqpoVar = ModifyWithdrawalAccountDialog.ivramyku;
                final WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment = this.rayksgxt;
                FragmentManager parentFragmentManager = withdrawSalaryMyselfBankFragment.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                String string = withdrawSalaryMyselfBankFragment.vrahqpbl().cmnpsoju.getText().toString();
                irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx> cdhnwfbxVar = new irckwqgf.cdhnwfbx<String, DialogFragment, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$4.1
                    {
                        super(2);
                    }

                    @Override // irckwqgf.cdhnwfbx
                    public final kotlin.cdhnwfbx invoke(String str, DialogFragment dialogFragment) {
                        String txt = str;
                        DialogFragment dialog = dialogFragment;
                        cdhnwfbx.adhwqgfj(txt, "txt");
                        cdhnwfbx.adhwqgfj(dialog, "dialog");
                        WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment2 = withdrawSalaryMyselfBankFragment;
                        withdrawSalaryMyselfBankFragment2.vrahqpbl().cmnpsoju.setText(txt);
                        dialog.dismissAllowingStateLoss();
                        WithdrawSalaryMyselfBankFragment.ircdkpjt(withdrawSalaryMyselfBankFragment2);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                };
                vmkneqpoVar.getClass();
                ModifyWithdrawalAccountDialog.vmkneqpo.vmkneqpo(parentFragmentManager, string, R.string.voiceroom_text_address, cdhnwfbxVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment = this.rayksgxt;
                String string = withdrawSalaryMyselfBankFragment.vrahqpbl().ameqpsol.getText().toString();
                String string2 = withdrawSalaryMyselfBankFragment.vrahqpbl().rayksgxt.getText().toString();
                String string3 = withdrawSalaryMyselfBankFragment.vrahqpbl().adhwqgfj.getText().toString();
                String string4 = withdrawSalaryMyselfBankFragment.vrahqpbl().cmnpsoju.getText().toString();
                if (string.length() == 0) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_text_input_bank_number);
                } else if (string2.length() == 0) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_text_select_bank_full_name);
                } else if (string3.length() == 0) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_text_input_full_name_tips);
                } else if (string4.length() == 0) {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_text_input_address_tips);
                } else {
                    withdrawSalaryMyselfBankFragment.irmysgfb().ikhwpfjl(new ivramyku.vmkneqpo(string, string2, string3, string4));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        vrahqpbl().ameqpsol.addTextChangedListener(new vmkneqpo());
        vrahqpbl().rayksgxt.addTextChangedListener(new cmnpsoju());
        vrahqpbl().adhwqgfj.addTextChangedListener(new ameqpsol());
        vrahqpbl().cmnpsoju.addTextChangedListener(new rayksgxt());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        irmysgfb().ivramyku.adhwqgfj(this, new ivramyku(new rmykpgbt<vrcyjxtu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfBankFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrcyjxtu vrcyjxtuVar) {
                vrcyjxtu vrcyjxtuVar2 = vrcyjxtuVar;
                vrcyjxtu.vmkneqpo vmkneqpoVarVmkneqpo = vrcyjxtuVar2 != null ? vrcyjxtuVar2.vmkneqpo() : null;
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(vrcyjxtuVar2 != null ? vrcyjxtuVar2.vrmdykex() : null, "BANK");
                WithdrawSalaryMyselfBankFragment withdrawSalaryMyselfBankFragment = this.rayksgxt;
                if (zVmkneqpo && vmkneqpoVarVmkneqpo != null) {
                    withdrawSalaryMyselfBankFragment.vrahqpbl().ameqpsol.setText(vmkneqpoVarVmkneqpo.vmkneqpo());
                    withdrawSalaryMyselfBankFragment.vrahqpbl().rayksgxt.setText(vmkneqpoVarVmkneqpo.rayksgxt());
                    withdrawSalaryMyselfBankFragment.vrahqpbl().adhwqgfj.setText(vmkneqpoVarVmkneqpo.ameqpsol());
                    withdrawSalaryMyselfBankFragment.vrahqpbl().cmnpsoju.setText(vmkneqpoVarVmkneqpo.cmnpsoju());
                }
                WithdrawSalaryMyselfBankFragment.ircdkpjt(withdrawSalaryMyselfBankFragment);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vrcyjxtu.cmnpsoju cmnpsojuVar = (vrcyjxtu.cmnpsoju) irmysgfb().adhwqgfj.rayksgxt();
        SpannableString spannableString = new SpannableString(acdywgoj.rayksgxt.rmykpgbt("  ", cmnpsojuVar != null ? cmnpsojuVar.rayksgxt() : null));
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        spannableString.setSpan(new com.voiceroom.widgets.ameqpsol(contextRequireContext, R.mipmap.icon_withdraw_salary_tip), 0, 1, 17);
        vrahqpbl().ikhwpfjl.setText(spannableString);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    public static final class ameqpsol implements TextWatcher {
        public ameqpsol() {
        }

        public final void afterTextChanged(Editable editable) {
            int length = editable != null ? editable.length() : 0;
            WithdrawSalaryMyselfBankFragment.this.vrahqpbl().adhwqgfj.setSelected(length > 0);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class cmnpsoju implements TextWatcher {
        public cmnpsoju() {
        }

        public final void afterTextChanged(Editable editable) {
            int length = editable != null ? editable.length() : 0;
            WithdrawSalaryMyselfBankFragment.this.vrahqpbl().rayksgxt.setSelected(length > 0);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class rayksgxt implements TextWatcher {
        public rayksgxt() {
        }

        public final void afterTextChanged(Editable editable) {
            int length = editable != null ? editable.length() : 0;
            WithdrawSalaryMyselfBankFragment.this.vrahqpbl().cmnpsoju.setSelected(length > 0);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            int length = editable != null ? editable.length() : 0;
            WithdrawSalaryMyselfBankFragment.this.vrahqpbl().ameqpsol.setSelected(length > 0);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}