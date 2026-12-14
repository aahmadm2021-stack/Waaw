package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomGoldSellerDiamondsFragmentViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.cdykhepx;
import rykwsojt.vramwqsf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGoldSellerDiamondsFragment extends BaseFragment<vramwqsf> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public VoiceRoomGoldSellerDiamondsFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomGoldSellerDiamondsFragmentViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final boolean dkqsgfxu() {
        return true;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_gold_seller_diamonds, (ViewGroup) null, false);
        int i = R.id.et_gold_seller_exchange_diamond;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.et_gold_seller_exchange_diamond, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.iv_gold_seller_diamond;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gold_seller_diamond, constraintLayoutInflate) != null) {
                i = R.id.iv_gold_seller_dollar;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gold_seller_dollar, constraintLayoutInflate) != null) {
                    i = R.id.iv_gold_seller_wallet_background;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gold_seller_wallet_background, constraintLayoutInflate) != null) {
                        i = R.id.iv_gold_seller_wallet_icon;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gold_seller_wallet_icon, constraintLayoutInflate) != null) {
                            i = R.id.nsv_gold_seller_exchange;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsv_gold_seller_exchange, constraintLayoutInflate) != null) {
                                i = R.id.sbv_gold_seller_wallet_bar;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_gold_seller_wallet_bar, constraintLayoutInflate) != null) {
                                    i = R.id.sv_gold_seller_exchange_rules;
                                    ScrollView scrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sv_gold_seller_exchange_rules, constraintLayoutInflate);
                                    if (scrollViewIcdkqoxt != null) {
                                        i = R.id.tv_gold_seller_confirm_exchange;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_confirm_exchange, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.tv_gold_seller_diamond;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_diamond, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                i = R.id.tv_gold_seller_diamond_dollar;
                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_diamond_dollar, constraintLayoutInflate);
                                                if (textViewIcdkqoxt3 != null) {
                                                    i = R.id.tv_gold_seller_exchange_dollar;
                                                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_exchange_dollar, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt4 != null) {
                                                        i = R.id.tv_gold_seller_exchange_gold;
                                                        TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_exchange_gold, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt5 != null) {
                                                            i = R.id.tv_gold_seller_exchange_rules1;
                                                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_exchange_rules1, constraintLayoutInflate);
                                                            if (textViewIcdkqoxt6 != null) {
                                                                i = R.id.tv_gold_seller_exchange_rules2;
                                                                TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_exchange_rules2, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt7 != null) {
                                                                    i = R.id.tv_gold_seller_exchange_rules3;
                                                                    TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gold_seller_exchange_rules3, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt8 != null) {
                                                                        return new vramwqsf(constraintLayoutInflate, editTextIcdkqoxt, scrollViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, textViewIcdkqoxt8);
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

    public final VoiceRoomGoldSellerDiamondsFragmentViewModel ircdkpjt() {
        return (VoiceRoomGoldSellerDiamondsFragmentViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().ikhwpfjl();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((VoiceRoomWalletViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                VoiceRoomGoldSellerDiamondsFragment voiceRoomGoldSellerDiamondsFragment = VoiceRoomGoldSellerDiamondsFragment.this;
                voiceRoomGoldSellerDiamondsFragment.vrahqpbl().ivramyku.setText(cdykhepxVar2 != null ? cdykhepxVar2.vmkneqpo() : null);
                voiceRoomGoldSellerDiamondsFragment.vrahqpbl().adhwqgfj.setText(cdykhepxVar2 != null ? cdykhepxVar2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends String>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends String> list) {
                List<? extends String> list2 = list;
                VoiceRoomGoldSellerDiamondsFragment voiceRoomGoldSellerDiamondsFragment = VoiceRoomGoldSellerDiamondsFragment.this;
                ScrollView scrollView = voiceRoomGoldSellerDiamondsFragment.vrahqpbl().ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(scrollView, "mBinding.svGoldSellerExchangeRules");
                hnqsgjbt.adhwqgfj(scrollView, !list2.isEmpty());
                if (!list2.isEmpty()) {
                    if (kotlin.collections.neqsfblt.ivhgbltu(list2, 0) != null) {
                        TextView textView = voiceRoomGoldSellerDiamondsFragment.vrahqpbl().irdyhqob;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.tvGoldSellerExchangeRules1");
                        hnqsgjbt.adhwqgfj(textView, true);
                        voiceRoomGoldSellerDiamondsFragment.vrahqpbl().irdyhqob.setText((CharSequence) list2.get(0));
                    }
                    if (kotlin.collections.neqsfblt.ivhgbltu(list2, 1) != null) {
                        TextView textView2 = voiceRoomGoldSellerDiamondsFragment.vrahqpbl().cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(textView2, "mBinding.tvGoldSellerExchangeRules2");
                        hnqsgjbt.adhwqgfj(textView2, true);
                        voiceRoomGoldSellerDiamondsFragment.vrahqpbl().cmdkheqj.setText((CharSequence) list2.get(1));
                    }
                    if (kotlin.collections.neqsfblt.ivhgbltu(list2, 2) != null) {
                        TextView textView3 = voiceRoomGoldSellerDiamondsFragment.vrahqpbl().rmdnweqx;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(textView3, "mBinding.tvGoldSellerExchangeRules3");
                        hnqsgjbt.adhwqgfj(textView3, true);
                        voiceRoomGoldSellerDiamondsFragment.vrahqpbl().rmdnweqx.setText((CharSequence) list2.get(2));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                VoiceRoomGoldSellerDiamondsFragment voiceRoomGoldSellerDiamondsFragment = VoiceRoomGoldSellerDiamondsFragment.this;
                vramwqsf vramwqsfVarVrahqpbl = voiceRoomGoldSellerDiamondsFragment.vrahqpbl();
                String string = voiceRoomGoldSellerDiamondsFragment.getString(R.string.voiceroom_gold_seller_exchange_dollar_format);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(R.string.voice…r_exchange_dollar_format)");
                vramwqsfVarVrahqpbl.ikhwpfjl.setText(String.format(string, Arrays.copyOf(new Object[]{str}, 1)));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                VoiceRoomGoldSellerDiamondsFragment.this.vrahqpbl().vrmdykex.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                vramwqsf vramwqsfVarVrahqpbl = VoiceRoomGoldSellerDiamondsFragment.this.vrahqpbl();
                vramwqsfVarVrahqpbl.rayksgxt.setEnabled(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomGoldSellerDiamondsFragmentViewModel voiceRoomGoldSellerDiamondsFragmentViewModelIrcdkpjt = ircdkpjt();
        voiceRoomGoldSellerDiamondsFragmentViewModelIrcdkpjt.irdyhqob.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment.setLiveDataObserve.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                VoiceRoomGoldSellerDiamondsFragment voiceRoomGoldSellerDiamondsFragment = VoiceRoomGoldSellerDiamondsFragment.this;
                ((VoiceRoomWalletViewModel) voiceRoomGoldSellerDiamondsFragment.ikhwpfjl.getValue()).adhwqgfj();
                voiceRoomGoldSellerDiamondsFragment.vrahqpbl().cmnpsoju.setText("");
                if (str2 != null) {
                    if (kotlin.text.rachnptu.rmykpgbt(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        mdhnqpfx.ikhwpfjl.cmnpsoju(str2);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().cmnpsoju.addTextChangedListener(new vmkneqpo());
        vramwqsf vramwqsfVarVrahqpbl = vrahqpbl();
        vramwqsfVarVrahqpbl.rayksgxt.setOnClickListener(new cmdkheqj(this, 1));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            VoiceRoomGoldSellerDiamondsFragmentViewModel voiceRoomGoldSellerDiamondsFragmentViewModelIrcdkpjt = VoiceRoomGoldSellerDiamondsFragment.this.ircdkpjt();
            String string = editable != null ? editable.toString() : null;
            if (string == null) {
                string = "";
            }
            voiceRoomGoldSellerDiamondsFragmentViewModelIrcdkpjt.rmdnweqx.setValue(string);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}