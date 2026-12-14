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
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.pkRanking.PkRankingViewModel;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.ivdyfjbu;
import vadyqpsf.imykhjxu;

public final class PkRankingTopListFragment extends BaseFragment<imykhjxu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(PkRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingTopListFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingTopListFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_pk_ranking_top_list, (ViewGroup) null, false);
        int i = R.id.iv_pk_ranking_top_list_top1_avatar;
        ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_top_list_top1_avatar, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.iv_pk_ranking_top_list_top2_avatar;
            ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_top_list_top2_avatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.iv_pk_ranking_top_list_top3_avatar;
                ImageView imageViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_top_list_top3_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt3 != null) {
                    i = R.id.pcv_pk_ranking;
                    TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.pcv_pk_ranking, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tv_pk_ranking_top_list_top1_nike;
                        MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_top_list_top1_nike, constraintLayoutInflate);
                        if (marqueeTextViewIcdkqoxt != null) {
                            i = R.id.tv_pk_ranking_top_list_top1_number;
                            MarqueeTextView marqueeTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_top_list_top1_number, constraintLayoutInflate);
                            if (marqueeTextViewIcdkqoxt2 != null) {
                                i = R.id.tv_pk_ranking_top_list_top2_nike;
                                MarqueeTextView marqueeTextViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_top_list_top2_nike, constraintLayoutInflate);
                                if (marqueeTextViewIcdkqoxt3 != null) {
                                    i = R.id.tv_pk_ranking_top_list_top2_number;
                                    MarqueeTextView marqueeTextViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_top_list_top2_number, constraintLayoutInflate);
                                    if (marqueeTextViewIcdkqoxt4 != null) {
                                        i = R.id.tv_pk_ranking_top_list_top3_nike;
                                        MarqueeTextView marqueeTextViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_top_list_top3_nike, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt5 != null) {
                                            i = R.id.tv_pk_ranking_top_list_top3_number;
                                            TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_top_list_top3_number, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                return new imykhjxu(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, textViewIcdkqoxt, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3, marqueeTextViewIcdkqoxt4, marqueeTextViewIcdkqoxt5, textViewIcdkqoxt2);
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
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((PkRankingViewModel) viewModelLazy.getValue()).rmykpgbt.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingTopListFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                PkRankingTopListFragment.this.vrahqpbl().ivramyku.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((PkRankingViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends ivdyfjbu>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingTopListFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ivdyfjbu> list) {
                List<? extends ivdyfjbu> list2 = list;
                ivdyfjbu ivdyfjbuVar = null;
                ivdyfjbu ivdyfjbuVar2 = list2 != null ? (ivdyfjbu) kotlin.collections.neqsfblt.rmkwqpsb(list2) : null;
                PkRankingTopListFragment pkRankingTopListFragment = PkRankingTopListFragment.this;
                if (ivdyfjbuVar2 != null) {
                    ImageView imageView = pkRankingTopListFragment.vrahqpbl().cmnpsoju;
                    int iMin = Math.min((imageView.getResources().getDimensionPixelSize(R.dimen.sw_188dp) - imageView.getPaddingLeft()) - imageView.getPaddingRight(), (imageView.getResources().getDimensionPixelSize(R.dimen.sw_207dp) - imageView.getPaddingTop()) - imageView.getPaddingBottom());
                    myweqsfj.cmdkheqj(imageView, ivdyfjbuVar2.vmkneqpo(), iMin, iMin);
                    pkRankingTopListFragment.vrahqpbl().adhwqgfj.setText(ivdyfjbuVar2.ameqpsol());
                    pkRankingTopListFragment.vrahqpbl().ikhwpfjl.setText(ivdyfjbuVar2.cmnpsoju());
                } else {
                    pkRankingTopListFragment.vrahqpbl().adhwqgfj.setText("--");
                    pkRankingTopListFragment.vrahqpbl().ikhwpfjl.setText("0");
                    ImageView imageView2 = pkRankingTopListFragment.vrahqpbl().cmnpsoju;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView2, "mBinding.ivPkRankingTopListTop1Avatar");
                    myweqsfj.ikhwpfjl(imageView2, R.mipmap.icon_default_circular);
                }
                ivdyfjbu ivdyfjbuVar3 = (list2 == null || !(((Collection) list2).isEmpty() ^ true) || list2.size() < 2) ? null : (ivdyfjbu) list2.get(1);
                if (ivdyfjbuVar3 != null) {
                    ImageView imageView3 = pkRankingTopListFragment.vrahqpbl().ameqpsol;
                    int iMin2 = Math.min((imageView3.getResources().getDimensionPixelSize(R.dimen.sw_100dp) - imageView3.getPaddingLeft()) - imageView3.getPaddingRight(), (imageView3.getResources().getDimensionPixelSize(R.dimen.sw_140dp) - imageView3.getPaddingTop()) - imageView3.getPaddingBottom());
                    myweqsfj.cmdkheqj(imageView3, ivdyfjbuVar3.vmkneqpo(), iMin2, iMin2);
                    pkRankingTopListFragment.vrahqpbl().vrmdykex.setText(ivdyfjbuVar3.ameqpsol());
                    pkRankingTopListFragment.vrahqpbl().irdyhqob.setText(ivdyfjbuVar3.cmnpsoju());
                } else {
                    pkRankingTopListFragment.vrahqpbl().vrmdykex.setText("--");
                    pkRankingTopListFragment.vrahqpbl().irdyhqob.setText("0");
                    ImageView imageView4 = pkRankingTopListFragment.vrahqpbl().ameqpsol;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView4, "mBinding.ivPkRankingTopListTop2Avatar");
                    myweqsfj.ikhwpfjl(imageView4, R.mipmap.icon_default_circular);
                }
                if (list2 != null && (!((Collection) list2).isEmpty()) && list2.size() >= 3) {
                    ivdyfjbuVar = (ivdyfjbu) list2.get(2);
                }
                if (ivdyfjbuVar != null) {
                    ImageView imageView5 = pkRankingTopListFragment.vrahqpbl().rayksgxt;
                    int iMin3 = Math.min((imageView5.getResources().getDimensionPixelSize(R.dimen.sw_100dp) - imageView5.getPaddingLeft()) - imageView5.getPaddingRight(), (imageView5.getResources().getDimensionPixelSize(R.dimen.sw_140dp) - imageView5.getPaddingTop()) - imageView5.getPaddingBottom());
                    myweqsfj.cmdkheqj(imageView5, ivdyfjbuVar.vmkneqpo(), iMin3, iMin3);
                    pkRankingTopListFragment.vrahqpbl().cmdkheqj.setText(ivdyfjbuVar.ameqpsol());
                    pkRankingTopListFragment.vrahqpbl().rmdnweqx.setText(ivdyfjbuVar.cmnpsoju());
                } else {
                    pkRankingTopListFragment.vrahqpbl().cmdkheqj.setText("--");
                    pkRankingTopListFragment.vrahqpbl().rmdnweqx.setText("0");
                    ImageView imageView6 = pkRankingTopListFragment.vrahqpbl().rayksgxt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView6, "mBinding.ivPkRankingTopListTop3Avatar");
                    myweqsfj.ikhwpfjl(imageView6, R.mipmap.icon_default_circular);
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