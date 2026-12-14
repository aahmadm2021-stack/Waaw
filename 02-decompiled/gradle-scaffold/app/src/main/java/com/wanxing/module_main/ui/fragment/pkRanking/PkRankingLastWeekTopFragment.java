package com.wanxing.module_main.ui.fragment.pkRanking;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.adapter.pkRanking.PkRewardFactory$PKRankingListType;
import com.wanxing.module_main.ui.viewmodel.pkRanking.PkRankingViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.cyhsoblu;
import vadyqpsf.iramdesf;

public final class PkRankingLastWeekTopFragment extends BaseFragment<iramdesf> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(PkRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingLastWeekTopFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingLastWeekTopFragment$special$$inlined$activityViewModels$default$2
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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_pk_ranking_last_week_top, (ViewGroup) null, false);
        int i = R.id.iv_bg_pk_ranking_last_week_top;
        if (cdhnwfbx.icdkqoxt(R.id.iv_bg_pk_ranking_last_week_top, constraintLayoutInflate) != null) {
            i = R.id.iv_pk_ranking_last_week_bottom;
            if (cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_last_week_bottom, constraintLayoutInflate) != null) {
                i = R.id.iv_pk_ranking_last_week_top;
                if (cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_last_week_top, constraintLayoutInflate) != null) {
                    i = R.id.iv_pk_ranking_last_week_top_avatar;
                    ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_last_week_top_avatar, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.iv_pk_ranking_last_week_top_bg;
                        if (cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_last_week_top_bg, constraintLayoutInflate) != null) {
                            i = R.id.tv_pk_ranking_last_week_top1_des;
                            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_last_week_top1_des, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_pk_ranking_last_week_top1_title;
                                if (cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_last_week_top1_title, constraintLayoutInflate) != null) {
                                    i = R.id.tv_pk_ranking_last_week_top_nike;
                                    MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_last_week_top_nike, constraintLayoutInflate);
                                    if (marqueeTextViewIcdkqoxt != null) {
                                        i = R.id.tv_pk_ranking_last_week_top_number;
                                        TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_last_week_top_number, constraintLayoutInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            return new iramdesf(imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate, marqueeTextViewIcdkqoxt);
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
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((PkRankingViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<PkRewardFactory$PKRankingListType, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingLastWeekTopFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType) {
                PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType2 = pkRewardFactory$PKRankingListType;
                PkRankingLastWeekTopFragment.this.vrahqpbl().ameqpsol.setText(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(pkRewardFactory$PKRankingListType2 != null ? pkRewardFactory$PKRankingListType2.rayksgxt : null, "CHARM") ? StringExtKt.rayksgxt(R.string.text_pk_ranking_pk_charm_ranking_top1) : StringExtKt.rayksgxt(R.string.text_pk_ranking_pk_support_ranking_top1));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((PkRankingViewModel) viewModelLazy.getValue()).irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<cyhsoblu, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingLastWeekTopFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cyhsoblu cyhsobluVar) {
                cyhsoblu cyhsobluVar2 = cyhsobluVar;
                PkRankingLastWeekTopFragment pkRankingLastWeekTopFragment = PkRankingLastWeekTopFragment.this;
                if (cyhsobluVar2 != null) {
                    hnqsgjbt.adhwqgfj(pkRankingLastWeekTopFragment.vrahqpbl().rayksgxt, true);
                    hnqsgjbt.adhwqgfj(pkRankingLastWeekTopFragment.vrahqpbl().ivramyku, true);
                    float f = 71;
                    myweqsfj.cmdkheqj(pkRankingLastWeekTopFragment.vrahqpbl().cmnpsoju, cyhsobluVar2.vmkneqpo(), com.example.common.utils.iramdesf.vmkneqpo(f), com.example.common.utils.iramdesf.vmkneqpo(f));
                    pkRankingLastWeekTopFragment.vrahqpbl().rayksgxt.setText(cyhsobluVar2.ameqpsol());
                    pkRankingLastWeekTopFragment.vrahqpbl().ivramyku.setText(cyhsobluVar2.cmnpsoju());
                } else {
                    myweqsfj.ikhwpfjl(pkRankingLastWeekTopFragment.vrahqpbl().cmnpsoju, R.mipmap.icon_default_circular);
                    hnqsgjbt.adhwqgfj(pkRankingLastWeekTopFragment.vrahqpbl().rayksgxt, false);
                    hnqsgjbt.adhwqgfj(pkRankingLastWeekTopFragment.vrahqpbl().ivramyku, false);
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