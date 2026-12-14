package com.showroom.ui.fragment.settlement;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.MarqueeTextView;
import com.showroom.ui.viewmodel.settlement.ShowRoomSettlementViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.iamhqsgx;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRLinkMicDataFragment extends BaseFragment<iamhqsgx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomSettlementViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.settlement.SRLinkMicDataFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.settlement.SRLinkMicDataFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_settlement_link_mic_data, (ViewGroup) null, false);
        int i = R.id.bg;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.durationContext;
            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.durationContext, constraintLayoutInflate);
            if (marqueeTextViewIcdkqoxt != null) {
                i = R.id.end_line;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.end_line, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    i = R.id.fans_title;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fans_title, constraintLayoutInflate) != null) {
                        i = R.id.gift_title;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gift_title, constraintLayoutInflate) != null) {
                            i = R.id.start_line;
                            View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.start_line, constraintLayoutInflate);
                            if (viewIcdkqoxt3 != null) {
                                i = R.id.title;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title, constraintLayoutInflate) != null) {
                                    i = R.id.usersContext;
                                    MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.usersContext, constraintLayoutInflate);
                                    if (marqueeTextViewIcdkqoxt2 != null) {
                                        i = R.id.views_context;
                                        MarqueeTextView marqueeTextViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.views_context, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt3 != null) {
                                            i = R.id.views_title;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.views_title, constraintLayoutInflate) != null) {
                                                return new iamhqsgx(constraintLayoutInflate, viewIcdkqoxt, marqueeTextViewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3);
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
        ((ShowRoomSettlementViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<ryheqgbt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.settlement.SRLinkMicDataFragment.onViewCreated.1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x005f  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ryheqgbt.cmnpsoju cmnpsojuVar) {
                ryheqgbt.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                SRLinkMicDataFragment sRLinkMicDataFragment = SRLinkMicDataFragment.this;
                if (cmnpsojuVar2 == null || cmnpsojuVar2.irdyhqob() == null) {
                    ConstraintLayout constraintLayout = sRLinkMicDataFragment.vrahqpbl().vmkneqpo;
                    cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
                    hnqsgjbt.adhwqgfj(constraintLayout, false);
                } else {
                    if (cdhnwfbx.vmkneqpo(cmnpsojuVar2.irdyhqob(), "0")) {
                        ConstraintLayout constraintLayout2 = sRLinkMicDataFragment.vrahqpbl().vmkneqpo;
                        cdhnwfbx.ivramyku(constraintLayout2, "mBinding.root");
                        hnqsgjbt.adhwqgfj(constraintLayout2, false);
                    } else {
                        ConstraintLayout constraintLayout3 = sRLinkMicDataFragment.vrahqpbl().vmkneqpo;
                        cdhnwfbx.ivramyku(constraintLayout3, "mBinding.root");
                        hnqsgjbt.adhwqgfj(constraintLayout3, true);
                        sRLinkMicDataFragment.vrahqpbl().ikhwpfjl.setText(cmnpsojuVar2.irdyhqob());
                        iamhqsgx iamhqsgxVarVrahqpbl = sRLinkMicDataFragment.vrahqpbl();
                        CharSequence charSequenceCmdkheqj = cmnpsojuVar2.cmdkheqj();
                        if (charSequenceCmdkheqj == null) {
                            charSequenceCmdkheqj = "0";
                        }
                        iamhqsgxVarVrahqpbl.adhwqgfj.setText(charSequenceCmdkheqj);
                        iamhqsgx iamhqsgxVarVrahqpbl2 = sRLinkMicDataFragment.vrahqpbl();
                        CharSequence charSequenceIvramyku = cmnpsojuVar2.ivramyku();
                        iamhqsgxVarVrahqpbl2.ameqpsol.setText(charSequenceIvramyku != null ? charSequenceIvramyku : "0");
                    }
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