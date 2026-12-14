package com.showroom.ui.fragment.settlement;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.os.Bundle;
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
import com.example.common.widget.MarqueeTextView;
import com.showroom.ui.viewmodel.settlement.ShowRoomSettlementViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.cykqpgfx;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRRevenueDataFragment extends BaseFragment<cykqpgfx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomSettlementViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.settlement.SRRevenueDataFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.settlement.SRRevenueDataFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_settlement_revenue_data, (ViewGroup) null, false);
        int i = R.id.bg;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.diamond;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamond, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.end_line;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.end_line, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    i = R.id.fans_context;
                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fans_context, constraintLayoutInflate);
                    if (marqueeTextViewIcdkqoxt != null) {
                        i = R.id.fans_title;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fans_title, constraintLayoutInflate) != null) {
                            i = R.id.gift_context;
                            MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gift_context, constraintLayoutInflate);
                            if (marqueeTextViewIcdkqoxt2 != null) {
                                i = R.id.gift_title;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gift_title, constraintLayoutInflate) != null) {
                                    i = R.id.income_bg;
                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.income_bg, constraintLayoutInflate);
                                    if (viewIcdkqoxt3 != null) {
                                        i = R.id.start_line;
                                        View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.start_line, constraintLayoutInflate);
                                        if (viewIcdkqoxt4 != null) {
                                            i = R.id.title;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title, constraintLayoutInflate) != null) {
                                                i = R.id.views_context;
                                                MarqueeTextView marqueeTextViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.views_context, constraintLayoutInflate);
                                                if (marqueeTextViewIcdkqoxt3 != null) {
                                                    i = R.id.views_title;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.views_title, constraintLayoutInflate) != null) {
                                                        return new cykqpgfx(constraintLayoutInflate, viewIcdkqoxt, textViewIcdkqoxt, viewIcdkqoxt2, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, viewIcdkqoxt3, viewIcdkqoxt4, marqueeTextViewIcdkqoxt3);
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

    @Override // com.voiceroom.base.BaseFragment
    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        ((ShowRoomSettlementViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<ryheqgbt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.settlement.SRRevenueDataFragment.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ryheqgbt.cmnpsoju cmnpsojuVar) {
                ryheqgbt.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                if (cmnpsojuVar2 != null) {
                    SRRevenueDataFragment sRRevenueDataFragment = SRRevenueDataFragment.this;
                    cykqpgfx cykqpgfxVarVrahqpbl = sRRevenueDataFragment.vrahqpbl();
                    CharSequence charSequenceCmnpsoju = cmnpsojuVar2.cmnpsoju();
                    if (charSequenceCmnpsoju == null) {
                        charSequenceCmnpsoju = "0";
                    }
                    cykqpgfxVarVrahqpbl.ameqpsol.setText(charSequenceCmnpsoju);
                    cykqpgfx cykqpgfxVarVrahqpbl2 = sRRevenueDataFragment.vrahqpbl();
                    CharSequence charSequenceRmdnweqx = cmnpsojuVar2.rmdnweqx();
                    if (charSequenceRmdnweqx == null) {
                        charSequenceRmdnweqx = "0";
                    }
                    cykqpgfxVarVrahqpbl2.irdyhqob.setText(charSequenceRmdnweqx);
                    cykqpgfx cykqpgfxVarVrahqpbl3 = sRRevenueDataFragment.vrahqpbl();
                    CharSequence charSequenceIkhwpfjl = cmnpsojuVar2.ikhwpfjl();
                    if (charSequenceIkhwpfjl == null) {
                        charSequenceIkhwpfjl = "0";
                    }
                    cykqpgfxVarVrahqpbl3.ivramyku.setText(charSequenceIkhwpfjl);
                    cykqpgfx cykqpgfxVarVrahqpbl4 = sRRevenueDataFragment.vrahqpbl();
                    CharSequence charSequenceVrmdykex = cmnpsojuVar2.vrmdykex();
                    cykqpgfxVarVrahqpbl4.adhwqgfj.setText(charSequenceVrmdykex != null ? charSequenceVrmdykex : "0");
                }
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

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}