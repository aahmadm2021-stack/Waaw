package com.wanxing.module_main.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RankCountDownLinearLayout;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.adapter.CharmListItemAdapter;
import com.wanxing.module_main.ui.viewmodel.CharmListViewModel;
import iamdkhob.rkepsjbu;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import vadyqpsf.icdkqoxt;

public final class CharmListFragment extends BaseFragment<icdkqoxt> {
    public final CharmListItemAdapter ikhwpfjl = new CharmListItemAdapter();
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public CharmListFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.wanxing.module_main.ui.fragment.CharmListFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(CharmListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.CharmListFragment$special$$inlined$viewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_charm_list, (ViewGroup) null, false);
        int i = R.id.bg_no_3;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_no_3, constraintLayoutInflate) != null) {
            i = R.id.bg_view;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_view, constraintLayoutInflate) != null) {
                i = R.id.clMineInfo;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clMineInfo, constraintLayoutInflate) != null) {
                    i = R.id.gold_icon;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gold_icon, constraintLayoutInflate) != null) {
                        i = R.id.gold_icon_1;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gold_icon_1, constraintLayoutInflate) != null) {
                            i = R.id.gold_icon_2;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gold_icon_2, constraintLayoutInflate) != null) {
                                i = R.id.gold_icon_3;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gold_icon_3, constraintLayoutInflate) != null) {
                                    i = R.id.gold_view_group;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gold_view_group, constraintLayoutInflate) != null) {
                                        i = R.id.imgMineAvatar;
                                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgMineAvatar, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt != null) {
                                            i = R.id.iv_ranking_bottom;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_bottom, constraintLayoutInflate) != null) {
                                                i = R.id.iv_ranking_top1;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_top1, constraintLayoutInflate) != null) {
                                                    i = R.id.iv_ranking_top2;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_top2, constraintLayoutInflate) != null) {
                                                        i = R.id.iv_ranking_top3;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_top3, constraintLayoutInflate) != null) {
                                                            i = R.id.iv_rich_list_ride;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_rich_list_ride, constraintLayoutInflate) != null) {
                                                                i = R.id.ll_rank_charm_top_count_down;
                                                                RankCountDownLinearLayout rankCountDownLinearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_rank_charm_top_count_down, constraintLayoutInflate);
                                                                if (rankCountDownLinearLayoutIcdkqoxt != null) {
                                                                    i = R.id.ll_rank_rich_top_count_down;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_rank_rich_top_count_down, constraintLayoutInflate) != null) {
                                                                        i = R.id.radioDay;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDay, constraintLayoutInflate) != null) {
                                                                            i = R.id.radioMonth;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioMonth, constraintLayoutInflate) != null) {
                                                                                i = R.id.radioWeek;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioWeek, constraintLayoutInflate) != null) {
                                                                                    i = R.id.rgRankType;
                                                                                    RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rgRankType, constraintLayoutInflate);
                                                                                    if (radioGroupIcdkqoxt != null) {
                                                                                        i = R.id.rvRichList;
                                                                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvRichList, constraintLayoutInflate);
                                                                                        if (recyclerViewIcdkqoxt != null) {
                                                                                            i = R.id.rvTop1;
                                                                                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvTop1, constraintLayoutInflate);
                                                                                            if (imageViewIcdkqoxt2 != null) {
                                                                                                i = R.id.rvTop2;
                                                                                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvTop2, constraintLayoutInflate);
                                                                                                if (imageViewIcdkqoxt3 != null) {
                                                                                                    i = R.id.rvTop3;
                                                                                                    ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvTop3, constraintLayoutInflate);
                                                                                                    if (imageViewIcdkqoxt4 != null) {
                                                                                                        i = R.id.tvGoldTop1;
                                                                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvGoldTop1, constraintLayoutInflate);
                                                                                                        if (textViewIcdkqoxt != null) {
                                                                                                            i = R.id.tvGoldTop2;
                                                                                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvGoldTop2, constraintLayoutInflate);
                                                                                                            if (textViewIcdkqoxt2 != null) {
                                                                                                                i = R.id.tvGoldTop3;
                                                                                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvGoldTop3, constraintLayoutInflate);
                                                                                                                if (textViewIcdkqoxt3 != null) {
                                                                                                                    i = R.id.tvMine;
                                                                                                                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMine, constraintLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt4 != null) {
                                                                                                                        i = R.id.tvMineGold;
                                                                                                                        TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMineGold, constraintLayoutInflate);
                                                                                                                        if (textViewIcdkqoxt5 != null) {
                                                                                                                            i = R.id.tvMineName;
                                                                                                                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMineName, constraintLayoutInflate);
                                                                                                                            if (marqueeTextViewIcdkqoxt != null) {
                                                                                                                                i = R.id.tvTop1;
                                                                                                                                MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTop1, constraintLayoutInflate);
                                                                                                                                if (marqueeTextViewIcdkqoxt2 != null) {
                                                                                                                                    i = R.id.tvTop2;
                                                                                                                                    MarqueeTextView marqueeTextViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTop2, constraintLayoutInflate);
                                                                                                                                    if (marqueeTextViewIcdkqoxt3 != null) {
                                                                                                                                        i = R.id.tvTop3;
                                                                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTop3, constraintLayoutInflate);
                                                                                                                                        if (marqueeTextViewIcdkqoxt4 != null) {
                                                                                                                                            return new icdkqoxt(constraintLayoutInflate, imageViewIcdkqoxt, rankCountDownLinearLayoutIcdkqoxt, radioGroupIcdkqoxt, recyclerViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3, marqueeTextViewIcdkqoxt4);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final CharmListViewModel ircdkpjt() {
        return (CharmListViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().adhwqgfj("DAY");
        ircdkpjt().ivramyku();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rkepsjbu>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.CharmListFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rkepsjbu> list) {
                CharmListFragment.this.ikhwpfjl.vmnepjlt(new ArrayList((Collection) list));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.CharmListFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                CharmListFragment.this.vrahqpbl().ameqpsol.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        CharmListViewModel charmListViewModelIrcdkpjt = ircdkpjt();
        charmListViewModelIrcdkpjt.irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.CharmListFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                CharmListFragment.this.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<iamdkhob.cmykqsjt, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.CharmListFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.cmykqsjt cmykqsjtVar) {
                Integer numIvramyku;
                iamdkhob.cmykqsjt cmykqsjtVar2 = cmykqsjtVar;
                CharmListFragment charmListFragment = CharmListFragment.this;
                float f = 50;
                myweqsfj.cmdkheqj(charmListFragment.vrahqpbl().cmnpsoju, cmykqsjtVar2 != null ? cmykqsjtVar2.vmkneqpo() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                charmListFragment.vrahqpbl().vrdkhpbx.setText(cmykqsjtVar2 != null ? cmykqsjtVar2.rayksgxt() : null);
                if (((cmykqsjtVar2 == null || (numIvramyku = cmykqsjtVar2.ivramyku()) == null) ? 0 : numIvramyku.intValue()) > 0) {
                    charmListFragment.vrahqpbl().rmykpgbt.setText(String.valueOf(cmykqsjtVar2 != null ? cmykqsjtVar2.ivramyku() : null));
                } else {
                    charmListFragment.vrahqpbl().rmykpgbt.setText("- -");
                }
                charmListFragment.vrahqpbl().ihpsofjb.setText(cmykqsjtVar2 != null ? cmykqsjtVar2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rkepsjbu>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.CharmListFragment.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rkepsjbu> list) {
                List<? extends rkepsjbu> it = list;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                rkepsjbu rkepsjbuVar = (rkepsjbu) kotlin.collections.neqsfblt.ivhgbltu(it, 0);
                CharmListFragment charmListFragment = CharmListFragment.this;
                charmListFragment.vrahqpbl().adhwqgfj.setImageResource(R.mipmap.icon_default_circular);
                charmListFragment.vrahqpbl().vryhnwqf.setText("");
                charmListFragment.vrahqpbl().irdyhqob.setText("");
                TextView textView = charmListFragment.vrahqpbl().irdyhqob;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.tvGoldTop1");
                hnqsgjbt.cmnpsoju(textView, rkepsjbuVar == null);
                MarqueeTextView marqueeTextView = charmListFragment.vrahqpbl().vryhnwqf;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(marqueeTextView, "mBinding.tvTop1");
                hnqsgjbt.cmnpsoju(marqueeTextView, rkepsjbuVar == null);
                if (rkepsjbuVar != null) {
                    ImageView imageView = charmListFragment.vrahqpbl().adhwqgfj;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.rvTop1");
                    float f = 50;
                    myweqsfj.cmdkheqj(imageView, rkepsjbuVar.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    charmListFragment.vrahqpbl().vryhnwqf.setText(rkepsjbuVar.rayksgxt());
                    charmListFragment.vrahqpbl().irdyhqob.setText(rkepsjbuVar.cmnpsoju());
                }
                rkepsjbu rkepsjbuVar2 = (rkepsjbu) kotlin.collections.neqsfblt.ivhgbltu(it, 1);
                charmListFragment.vrahqpbl().ikhwpfjl.setImageResource(R.mipmap.icon_default_circular);
                charmListFragment.vrahqpbl().cdhnwfbx.setText("");
                charmListFragment.vrahqpbl().cmdkheqj.setText("");
                MarqueeTextView marqueeTextView2 = charmListFragment.vrahqpbl().cdhnwfbx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(marqueeTextView2, "mBinding.tvTop2");
                hnqsgjbt.cmnpsoju(marqueeTextView2, rkepsjbuVar2 == null);
                TextView textView2 = charmListFragment.vrahqpbl().cmdkheqj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView2, "mBinding.tvGoldTop2");
                hnqsgjbt.cmnpsoju(textView2, rkepsjbuVar2 == null);
                if (rkepsjbuVar2 != null) {
                    ImageView imageView2 = charmListFragment.vrahqpbl().ikhwpfjl;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView2, "mBinding.rvTop2");
                    float f2 = 50;
                    myweqsfj.cmdkheqj(imageView2, rkepsjbuVar2.vmkneqpo(), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                    charmListFragment.vrahqpbl().cdhnwfbx.setText(rkepsjbuVar2.rayksgxt());
                    charmListFragment.vrahqpbl().cmdkheqj.setText(rkepsjbuVar2.cmnpsoju());
                }
                rkepsjbu rkepsjbuVar3 = (rkepsjbu) kotlin.collections.neqsfblt.ivhgbltu(it, 2);
                charmListFragment.vrahqpbl().vrmdykex.setImageResource(R.mipmap.icon_default_circular);
                charmListFragment.vrahqpbl().rachnptu.setText("");
                charmListFragment.vrahqpbl().rmdnweqx.setText("");
                MarqueeTextView marqueeTextView3 = charmListFragment.vrahqpbl().rachnptu;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(marqueeTextView3, "mBinding.tvTop3");
                hnqsgjbt.cmnpsoju(marqueeTextView3, rkepsjbuVar3 == null);
                TextView textView3 = charmListFragment.vrahqpbl().rmdnweqx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView3, "mBinding.tvGoldTop3");
                hnqsgjbt.cmnpsoju(textView3, rkepsjbuVar3 == null);
                if (rkepsjbuVar3 != null) {
                    ImageView imageView3 = charmListFragment.vrahqpbl().vrmdykex;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView3, "mBinding.rvTop3");
                    float f3 = 50;
                    myweqsfj.cmdkheqj(imageView3, rkepsjbuVar3.vmkneqpo(), iramdesf.vmkneqpo(f3), iramdesf.vmkneqpo(f3));
                    charmListFragment.vrahqpbl().rachnptu.setText(rkepsjbuVar3.rayksgxt());
                    charmListFragment.vrahqpbl().rmdnweqx.setText(rkepsjbuVar3.cmnpsoju());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        icdkqoxt icdkqoxtVarVrahqpbl = vrahqpbl();
        icdkqoxtVarVrahqpbl.rayksgxt.setOnCheckedChangeListener(new irdyhqob(this, 0));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        icdkqoxt icdkqoxtVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        RecyclerView recyclerView = icdkqoxtVarVrahqpbl.ivramyku;
        recyclerView.setLayoutManager(linearLayoutManager);
        CharmListItemAdapter charmListItemAdapter = this.ikhwpfjl;
        recyclerView.setAdapter(charmListItemAdapter);
        charmListItemAdapter.rkepsjbu(akeqsjxt.rayksgxt.vrmdykex(getLayoutInflater(), vrahqpbl().ivramyku).cmnpsoju);
    }
}