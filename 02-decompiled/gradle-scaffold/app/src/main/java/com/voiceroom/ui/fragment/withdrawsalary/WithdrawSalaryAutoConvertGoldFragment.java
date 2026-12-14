package com.voiceroom.ui.fragment.withdrawsalary;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.WithdrawSalaryWay;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.WithdrawSalaryViewModel;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.vrcyjxtu;
import rykwsojt.iamdkhob;

public final class WithdrawSalaryAutoConvertGoldFragment extends BaseFragment<iamdkhob> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(WithdrawSalaryViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAutoConvertGoldFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAutoConvertGoldFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_withdraw_auto_convert_gold, (ViewGroup) null, false);
        int i = R.id.tv_automatically_transfer_gold_coins;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_automatically_transfer_gold_coins, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tv_automatically_transfer_gold_number;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_automatically_transfer_gold_number, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tv_confirm;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    i = R.id.tv_salary_extraction_rules;
                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_salary_extraction_rules, constraintLayoutInflate);
                    if (textViewIcdkqoxt4 != null) {
                        i = R.id.view_automatically_transfer_gold_coins;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_automatically_transfer_gold_coins, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            return new iamdkhob(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, viewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAutoConvertGoldFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ((WithdrawSalaryViewModel) this.rayksgxt.ikhwpfjl.getValue()).adhwqgfj(WithdrawSalaryWay.ikhwpfjl, null, null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ((WithdrawSalaryViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<vrcyjxtu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAutoConvertGoldFragment$initView$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:9:0x0022  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrcyjxtu vrcyjxtuVar) {
                boolean z;
                String strCmnpsoju;
                boolean z2;
                String strAmeqpsol;
                String strCmdkheqj;
                String strAmeqpsol2;
                vrcyjxtu vrcyjxtuVar2 = vrcyjxtuVar;
                WithdrawSalaryAutoConvertGoldFragment withdrawSalaryAutoConvertGoldFragment = this.rayksgxt;
                TextView textView = withdrawSalaryAutoConvertGoldFragment.vrahqpbl().ivramyku;
                boolean z3 = false;
                if (vrcyjxtuVar2 == null || (strAmeqpsol2 = vrcyjxtuVar2.ameqpsol()) == null) {
                    z = false;
                } else {
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (strAmeqpsol2.equals("ENABLE")) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                hnqsgjbt.cmnpsoju(textView, !z);
                withdrawSalaryAutoConvertGoldFragment.vrahqpbl().ivramyku.setText(vrcyjxtuVar2 != null ? vrcyjxtuVar2.irdyhqob() : null);
                iamdkhob iamdkhobVarVrahqpbl = withdrawSalaryAutoConvertGoldFragment.vrahqpbl();
                String string = withdrawSalaryAutoConvertGoldFragment.getString(R.string.voiceroom_automatically_transfer_gold_coins_format);
                cdhnwfbx.ivramyku(string, "getString(R.string.voice…ansfer_gold_coins_format)");
                String str = "0";
                if (vrcyjxtuVar2 == null || (strCmnpsoju = vrcyjxtuVar2.cmnpsoju()) == null) {
                    strCmnpsoju = "0";
                }
                iamdkhobVarVrahqpbl.cmnpsoju.setText(String.format(string, Arrays.copyOf(new Object[]{strCmnpsoju}, 1)));
                iamdkhob iamdkhobVarVrahqpbl2 = withdrawSalaryAutoConvertGoldFragment.vrahqpbl();
                String string2 = withdrawSalaryAutoConvertGoldFragment.getString(R.string.voiceroom_automatically_transfer_gold_number_format);
                cdhnwfbx.ivramyku(string2, "getString(R.string.voice…nsfer_gold_number_format)");
                if (vrcyjxtuVar2 != null && (strCmdkheqj = vrcyjxtuVar2.cmdkheqj()) != null) {
                    str = strCmdkheqj;
                }
                iamdkhobVarVrahqpbl2.ameqpsol.setText(String.format(string2, Arrays.copyOf(new Object[]{"1", str}, 2)));
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(vrcyjxtuVar2 != null ? vrcyjxtuVar2.adhwqgfj() : null, "AUTO_EXCHANGE_GOLD");
                if (vrcyjxtuVar2 == null || (strAmeqpsol = vrcyjxtuVar2.ameqpsol()) == null) {
                    z2 = false;
                } else {
                    kotlin.rayksgxt rayksgxtVar2 = StringExtKt.vmkneqpo;
                    if (strAmeqpsol.equals("ENABLE")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                iamdkhob iamdkhobVarVrahqpbl3 = withdrawSalaryAutoConvertGoldFragment.vrahqpbl();
                if (!zVmkneqpo && z2) {
                    z3 = true;
                }
                iamdkhobVarVrahqpbl3.rayksgxt.setEnabled(z3);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}