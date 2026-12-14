package com.voiceroom.ui.fragment.withdrawsalary;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.lifecycle.rweobxtu;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.view.videoPhotoView.vmkneqpo;
import com.google.android.flexbox.FlexboxLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.WithdrawSalaryViewModel;
import irckwqgf.rmykpgbt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.vrcyjxtu;
import rykwsojt.vdkepflu;

public final class WithdrawSalaryMyselfFragment extends BaseFragment<vdkepflu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(WithdrawSalaryViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final LinkedHashMap vrmdykex = new LinkedHashMap();

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final void ircdkpjt(WithdrawSalaryMyselfFragment withdrawSalaryMyselfFragment) {
        String strVmkneqpo;
        vrcyjxtu.cmnpsoju cmnpsojuVar = (vrcyjxtu.cmnpsoju) ((WithdrawSalaryViewModel) withdrawSalaryMyselfFragment.ikhwpfjl.getValue()).adhwqgfj.rayksgxt();
        if (cmnpsojuVar == null || (strVmkneqpo = cmnpsojuVar.vmkneqpo()) == null) {
            return;
        }
        for (Map.Entry entry : withdrawSalaryMyselfFragment.vrmdykex.entrySet()) {
            boolean zVmkneqpo = cdhnwfbx.vmkneqpo(entry.getKey(), strVmkneqpo);
            ((View) entry.getValue()).setSelected(zVmkneqpo);
            ((View) entry.getValue()).findViewById(R.id.tv_payment_name).setSelected(zVmkneqpo);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_withdraw_salary_myself, (ViewGroup) null, false);
        int i = R.id.cl_head;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_head, constraintLayoutInflate) != null) {
            i = R.id.fl_account_info;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_account_info, constraintLayoutInflate) != null) {
                i = R.id.payment_layout;
                FlexboxLayout flexboxLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.payment_layout, constraintLayoutInflate);
                if (flexboxLayoutIcdkqoxt != null) {
                    i = R.id.tv_salary_extraction_rules;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_salary_extraction_rules, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tv_title;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                            return new vdkepflu(constraintLayoutInflate, flexboxLayoutIcdkqoxt, textViewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((WithdrawSalaryViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<vrcyjxtu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfFragment$initView$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0022  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrcyjxtu vrcyjxtuVar) throws NullPointerException {
                boolean z;
                String strAmeqpsol;
                vrcyjxtu vrcyjxtuVar2 = vrcyjxtuVar;
                final WithdrawSalaryMyselfFragment withdrawSalaryMyselfFragment = this.rayksgxt;
                TextView textView = withdrawSalaryMyselfFragment.vrahqpbl().ameqpsol;
                if (vrcyjxtuVar2 == null || (strAmeqpsol = vrcyjxtuVar2.ameqpsol()) == null) {
                    z = false;
                } else {
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (strAmeqpsol.equals("ENABLE")) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                hnqsgjbt.cmnpsoju(textView, true ^ z);
                withdrawSalaryMyselfFragment.vrahqpbl().ameqpsol.setText(vrcyjxtuVar2 != null ? vrcyjxtuVar2.irdyhqob() : null);
                List listIvramyku = vrcyjxtuVar2 != null ? vrcyjxtuVar2.ivramyku() : null;
                withdrawSalaryMyselfFragment.vrahqpbl().cmnpsoju.removeAllViews();
                if (listIvramyku != null) {
                    for (final vrcyjxtu.cmnpsoju cmnpsojuVar : (Iterable) listIvramyku) {
                        FrameLayout frameLayoutInflate = withdrawSalaryMyselfFragment.getLayoutInflater().inflate(R.layout.voiceroom_item_withdraw_salary_payment, withdrawSalaryMyselfFragment.vrahqpbl().cmnpsoju, false);
                        int i = R.id.iv_payment_icon;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_payment_icon, frameLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.tv_payment_name;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_payment_name, frameLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                FrameLayout frameLayout = frameLayoutInflate;
                                float f = 24;
                                myweqsfj.rmykpgbt(imageViewIcdkqoxt, cmnpsojuVar.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                                textViewIcdkqoxt.setText(cmnpsojuVar.ameqpsol());
                                cdhnwfbx.ivramyku(frameLayout, "binding.root");
                                vmkneqpo.ameqpsol(frameLayout, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfFragment$buildPaymentList$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // irckwqgf.rmykpgbt
                                    public final kotlin.cdhnwfbx invoke(View view) {
                                        View it = view;
                                        cdhnwfbx.adhwqgfj(it, "it");
                                        WithdrawSalaryViewModel withdrawSalaryViewModel = (WithdrawSalaryViewModel) withdrawSalaryMyselfFragment.ikhwpfjl.getValue();
                                        vrcyjxtu.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                                        rweobxtu<vrcyjxtu.cmnpsoju> rweobxtuVar = withdrawSalaryViewModel.adhwqgfj;
                                        if (!cdhnwfbx.vmkneqpo((vrcyjxtu.cmnpsoju) rweobxtuVar.rayksgxt(), cmnpsojuVar2)) {
                                            rweobxtuVar.ihpsofjb(cmnpsojuVar2);
                                        }
                                        return kotlin.cdhnwfbx.vmkneqpo;
                                    }
                                });
                                LinkedHashMap linkedHashMap = withdrawSalaryMyselfFragment.vrmdykex;
                                String strVmkneqpo = cmnpsojuVar.vmkneqpo();
                                if (strVmkneqpo == null) {
                                    strVmkneqpo = "";
                                }
                                linkedHashMap.put(strVmkneqpo, frameLayout);
                                withdrawSalaryMyselfFragment.vrahqpbl().cmnpsoju.addView(frameLayout);
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
                    }
                }
                WithdrawSalaryMyselfFragment.ircdkpjt(withdrawSalaryMyselfFragment);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((WithdrawSalaryViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<vrcyjxtu.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryMyselfFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrcyjxtu.cmnpsoju cmnpsojuVar) {
                vrcyjxtu.cmnpsoju it = cmnpsojuVar;
                WithdrawSalaryMyselfFragment withdrawSalaryMyselfFragment = this.rayksgxt;
                WithdrawSalaryMyselfFragment.ircdkpjt(withdrawSalaryMyselfFragment);
                cdhnwfbx.ivramyku(it, "it");
                FragmentManager childFragmentManager = withdrawSalaryMyselfFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
                vmkneqpoVar.ikhwpfjl(R.id.fl_account_info, it.ivramyku() ? new WithdrawSalaryMyselfBankFragment() : new WithdrawSalaryMyselfAccountFragment(), (String) null);
                vmkneqpoVar.rmykpgbt(true);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}