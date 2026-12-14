package com.wanxing.module_main.ui.fragment.cpRanking;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.MarqueeTextView;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_login.present.vmkneqpo;
import com.wanxing.module_main.ui.viewmodel.cpRanking.CpRankingViewModel;
import io.reactivex.disposables.cmnpsoju;
import irckwqgf.rmykpgbt;
import ivrknqgj.rmdnweqx;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.acdnwqpo;
import rcmqpgjt.racdwgtu;
import rweobxtu.ameqpsol;
import vadyqpsf.rhqgofbl;

public final class CpRankingTopFragment extends BaseFragment<rhqgofbl> {
    public cmnpsoju ikhwpfjl;
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(CpRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.cpRanking.CpRankingTopFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.cpRanking.CpRankingTopFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public long vrmdykex;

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

    public static final void ircdkpjt(CpRankingTopFragment cpRankingTopFragment) {
        long j = cpRankingTopFragment.vrmdykex % ((long) 86400);
        long j2 = 3600;
        long j3 = j / j2;
        cpRankingTopFragment.vrahqpbl().akwqpsfx.setText((j3 > 9 ? Long.valueOf(j3) : ameqpsol.ikhwpfjl(j3, "0")).toString());
        long j4 = j % j2;
        long j5 = 60;
        long j6 = j4 / j5;
        cpRankingTopFragment.vrahqpbl().imynwpfb.setText((j6 > 9 ? Long.valueOf(j6) : ameqpsol.ikhwpfjl(j6, "0")).toString());
        long j7 = j4 % j5;
        cpRankingTopFragment.vrahqpbl().vmnepjlt.setText((j7 > 9 ? Long.valueOf(j7) : ameqpsol.ikhwpfjl(j7, "0")).toString());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mian_fragment_cp_ranking_top, (ViewGroup) null, false);
        int i = R.id.cl_cp_top1;
        if (cdhnwfbx.icdkqoxt(R.id.cl_cp_top1, constraintLayoutInflate) != null) {
            i = R.id.cl_cp_top2;
            if (cdhnwfbx.icdkqoxt(R.id.cl_cp_top2, constraintLayoutInflate) != null) {
                i = R.id.cl_cp_top3;
                if (cdhnwfbx.icdkqoxt(R.id.cl_cp_top3, constraintLayoutInflate) != null) {
                    i = R.id.img_cp_ranking_end_top1;
                    ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_end_top1, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.img_cp_ranking_end_top2;
                        ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_end_top2, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.img_cp_ranking_end_top3;
                            ImageView imageViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_end_top3, constraintLayoutInflate);
                            if (imageViewIcdkqoxt3 != null) {
                                i = R.id.img_cp_ranking_start_top1;
                                ImageView imageViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_start_top1, constraintLayoutInflate);
                                if (imageViewIcdkqoxt4 != null) {
                                    i = R.id.img_cp_ranking_start_top2;
                                    ImageView imageViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_start_top2, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt5 != null) {
                                        i = R.id.img_cp_ranking_start_top3;
                                        ImageView imageViewIcdkqoxt6 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_start_top3, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt6 != null) {
                                            i = R.id.img_cp_ranking_top1;
                                            ImageView imageViewIcdkqoxt7 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_top1, constraintLayoutInflate);
                                            if (imageViewIcdkqoxt7 != null) {
                                                i = R.id.img_cp_ranking_top1_level;
                                                ImageView imageViewIcdkqoxt8 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_top1_level, constraintLayoutInflate);
                                                if (imageViewIcdkqoxt8 != null) {
                                                    i = R.id.img_cp_ranking_top2;
                                                    ImageView imageViewIcdkqoxt9 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_top2, constraintLayoutInflate);
                                                    if (imageViewIcdkqoxt9 != null) {
                                                        i = R.id.img_cp_ranking_top2_level;
                                                        ImageView imageViewIcdkqoxt10 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_top2_level, constraintLayoutInflate);
                                                        if (imageViewIcdkqoxt10 != null) {
                                                            i = R.id.img_cp_ranking_top3;
                                                            ImageView imageViewIcdkqoxt11 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_top3, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt11 != null) {
                                                                i = R.id.img_cp_ranking_top3_level;
                                                                ImageView imageViewIcdkqoxt12 = cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_top3_level, constraintLayoutInflate);
                                                                if (imageViewIcdkqoxt12 != null) {
                                                                    i = R.id.linear_time;
                                                                    LinearLayout linearLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.linear_time, constraintLayoutInflate);
                                                                    if (linearLayoutIcdkqoxt != null) {
                                                                        i = R.id.tv_cp_ranking_end_top1_name;
                                                                        MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_end_top1_name, constraintLayoutInflate);
                                                                        if (marqueeTextViewIcdkqoxt != null) {
                                                                            i = R.id.tv_cp_ranking_end_top2_name;
                                                                            MarqueeTextView marqueeTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_end_top2_name, constraintLayoutInflate);
                                                                            if (marqueeTextViewIcdkqoxt2 != null) {
                                                                                i = R.id.tv_cp_ranking_end_top3_name;
                                                                                MarqueeTextView marqueeTextViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_end_top3_name, constraintLayoutInflate);
                                                                                if (marqueeTextViewIcdkqoxt3 != null) {
                                                                                    i = R.id.tv_cp_ranking_start_top1_name;
                                                                                    MarqueeTextView marqueeTextViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_start_top1_name, constraintLayoutInflate);
                                                                                    if (marqueeTextViewIcdkqoxt4 != null) {
                                                                                        i = R.id.tv_cp_ranking_start_top2_name;
                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_start_top2_name, constraintLayoutInflate);
                                                                                        if (marqueeTextViewIcdkqoxt5 != null) {
                                                                                            i = R.id.tv_cp_ranking_start_top3_name;
                                                                                            MarqueeTextView marqueeTextViewIcdkqoxt6 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_start_top3_name, constraintLayoutInflate);
                                                                                            if (marqueeTextViewIcdkqoxt6 != null) {
                                                                                                i = R.id.tv_cp_ranking_top1_day;
                                                                                                TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_top1_day, constraintLayoutInflate);
                                                                                                if (textViewIcdkqoxt != null) {
                                                                                                    i = R.id.tv_cp_ranking_top1_number;
                                                                                                    TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_top1_number, constraintLayoutInflate);
                                                                                                    if (textViewIcdkqoxt2 != null) {
                                                                                                        i = R.id.tv_cp_ranking_top2_day;
                                                                                                        TextView textViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_top2_day, constraintLayoutInflate);
                                                                                                        if (textViewIcdkqoxt3 != null) {
                                                                                                            i = R.id.tv_cp_ranking_top2_number;
                                                                                                            TextView textViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_top2_number, constraintLayoutInflate);
                                                                                                            if (textViewIcdkqoxt4 != null) {
                                                                                                                i = R.id.tv_cp_ranking_top3_day;
                                                                                                                TextView textViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_top3_day, constraintLayoutInflate);
                                                                                                                if (textViewIcdkqoxt5 != null) {
                                                                                                                    i = R.id.tv_cp_ranking_top3_number;
                                                                                                                    TextView textViewIcdkqoxt6 = cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_top3_number, constraintLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt6 != null) {
                                                                                                                        i = R.id.tv_hour;
                                                                                                                        GradientTextView gradientTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_hour, constraintLayoutInflate);
                                                                                                                        if (gradientTextViewIcdkqoxt != null) {
                                                                                                                            i = R.id.tv_min;
                                                                                                                            GradientTextView gradientTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_min, constraintLayoutInflate);
                                                                                                                            if (gradientTextViewIcdkqoxt2 != null) {
                                                                                                                                i = R.id.tv_sec;
                                                                                                                                GradientTextView gradientTextViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.tv_sec, constraintLayoutInflate);
                                                                                                                                if (gradientTextViewIcdkqoxt3 != null) {
                                                                                                                                    i = R.id.view_cp_ranking_end_top1;
                                                                                                                                    View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.view_cp_ranking_end_top1, constraintLayoutInflate);
                                                                                                                                    if (viewIcdkqoxt != null) {
                                                                                                                                        i = R.id.view_cp_ranking_end_top2;
                                                                                                                                        View viewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.view_cp_ranking_end_top2, constraintLayoutInflate);
                                                                                                                                        if (viewIcdkqoxt2 != null) {
                                                                                                                                            i = R.id.view_cp_ranking_end_top3;
                                                                                                                                            View viewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.view_cp_ranking_end_top3, constraintLayoutInflate);
                                                                                                                                            if (viewIcdkqoxt3 != null) {
                                                                                                                                                return new rhqgofbl(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, imageViewIcdkqoxt5, imageViewIcdkqoxt6, imageViewIcdkqoxt7, imageViewIcdkqoxt8, imageViewIcdkqoxt9, imageViewIcdkqoxt10, imageViewIcdkqoxt11, imageViewIcdkqoxt12, linearLayoutIcdkqoxt, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3, marqueeTextViewIcdkqoxt4, marqueeTextViewIcdkqoxt5, marqueeTextViewIcdkqoxt6, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, gradientTextViewIcdkqoxt3, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ViewModelLazy viewModelLazy = this.irdyhqob;
        ((CpRankingViewModel) viewModelLazy.getValue()).rayksgxt();
        ((CpRankingViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<CpRankingViewModel.MyCpRank, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.cpRanking.CpRankingTopFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CpRankingViewModel.MyCpRank myCpRank) {
                CpRankingViewModel.MyCpRank myCpRank2 = myCpRank;
                CpRankingTopFragment cpRankingTopFragment = this.rayksgxt;
                cpRankingTopFragment.vrahqpbl().vrmdykex.setSelected((myCpRank2 == null || CpRankingViewModel.MyCpRank.vmkneqpo(myCpRank2)) ? false : true);
                cpRankingTopFragment.vrahqpbl().cmdkheqj.setSelected((myCpRank2 == null || CpRankingViewModel.MyCpRank.vmkneqpo(myCpRank2)) ? false : true);
                cpRankingTopFragment.vrahqpbl().rmykpgbt.setSelected((myCpRank2 == null || CpRankingViewModel.MyCpRank.vmkneqpo(myCpRank2)) ? false : true);
                if (myCpRank2 == null || !CpRankingViewModel.MyCpRank.vmkneqpo(myCpRank2)) {
                    hnqsgjbt.adhwqgfj(cpRankingTopFragment.vrahqpbl().vrdkhpbx, false);
                } else {
                    hnqsgjbt.adhwqgfj(cpRankingTopFragment.vrahqpbl().vrdkhpbx, true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((CpRankingViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<List<? extends racdwgtu>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.cpRanking.CpRankingTopFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends racdwgtu> list) {
                int i;
                int i2;
                List<? extends racdwgtu> list2 = list;
                racdwgtu racdwgtuVar = list2 != null ? (racdwgtu) kotlin.collections.neqsfblt.rmkwqpsb(list2) : null;
                CpRankingTopFragment cpRankingTopFragment = this.rayksgxt;
                if (racdwgtuVar != null) {
                    float f = 81;
                    myweqsfj.cmdkheqj(cpRankingTopFragment.vrahqpbl().ivramyku, racdwgtuVar.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    myweqsfj.cmdkheqj(cpRankingTopFragment.vrahqpbl().cmnpsoju, racdwgtuVar.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    cpRankingTopFragment.vrahqpbl().ircmdwst.setText(racdwgtuVar.ikhwpfjl());
                    cpRankingTopFragment.vrahqpbl().vryhnwqf.setText(racdwgtuVar.ivramyku());
                    cpRankingTopFragment.vrahqpbl().rmkwqpsb.setText(racdwgtuVar.adhwqgfj());
                    cpRankingTopFragment.vrahqpbl().icdkqoxt.setText(String.format(StringExtKt.rayksgxt(R.string.text_cp_format_day), Arrays.copyOf(new Object[]{racdwgtuVar.ameqpsol()}, 1)));
                    myweqsfj.rmykpgbt(cpRankingTopFragment.vrahqpbl().irdyhqob, StringExtKt.vrmdykex(racdwgtuVar.rayksgxt()), iramdesf.vmkneqpo(30), iramdesf.vmkneqpo(25), 0);
                } else {
                    myweqsfj.irdyhqob(cpRankingTopFragment.vrahqpbl().ivramyku);
                    myweqsfj.irdyhqob(cpRankingTopFragment.vrahqpbl().cmnpsoju);
                    cpRankingTopFragment.vrahqpbl().ircmdwst.setText("--");
                    cpRankingTopFragment.vrahqpbl().vryhnwqf.setText("--");
                    cpRankingTopFragment.vrahqpbl().rmkwqpsb.setText("--");
                    cpRankingTopFragment.vrahqpbl().icdkqoxt.setText("--");
                    myweqsfj.ikhwpfjl(cpRankingTopFragment.vrahqpbl().irdyhqob, R.mipmap.icon_cp_no_level);
                }
                racdwgtu racdwgtuVar2 = (list2 == null || !(((Collection) list2).isEmpty() ^ true) || list2.size() < 2) ? null : (racdwgtu) list2.get(1);
                if (racdwgtuVar2 != null) {
                    float f2 = 45;
                    i = 0;
                    i2 = R.mipmap.icon_cp_no_level;
                    myweqsfj.cmdkheqj(cpRankingTopFragment.vrahqpbl().adhwqgfj, racdwgtuVar2.vmkneqpo(), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                    myweqsfj.cmdkheqj(cpRankingTopFragment.vrahqpbl().ameqpsol, racdwgtuVar2.cmnpsoju(), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                    cpRankingTopFragment.vrahqpbl().rcmdsgjl.setText(racdwgtuVar2.ikhwpfjl());
                    cpRankingTopFragment.vrahqpbl().cdhnwfbx.setText(racdwgtuVar2.ivramyku());
                    cpRankingTopFragment.vrahqpbl().rkepsjbu.setText(racdwgtuVar2.adhwqgfj());
                    cpRankingTopFragment.vrahqpbl().ivhgbltu.setText(String.format(StringExtKt.rayksgxt(R.string.text_cp_format_day), Arrays.copyOf(new Object[]{racdwgtuVar2.ameqpsol()}, 1)));
                    myweqsfj.rmykpgbt(cpRankingTopFragment.vrahqpbl().rmdnweqx, StringExtKt.vrmdykex(racdwgtuVar2.rayksgxt()), iramdesf.vmkneqpo(30), iramdesf.vmkneqpo(25), 0);
                } else {
                    i = 0;
                    i2 = R.mipmap.icon_cp_no_level;
                    myweqsfj.irdyhqob(cpRankingTopFragment.vrahqpbl().adhwqgfj);
                    myweqsfj.irdyhqob(cpRankingTopFragment.vrahqpbl().ameqpsol);
                    cpRankingTopFragment.vrahqpbl().rcmdsgjl.setText("--");
                    cpRankingTopFragment.vrahqpbl().cdhnwfbx.setText("--");
                    cpRankingTopFragment.vrahqpbl().rkepsjbu.setText("--");
                    cpRankingTopFragment.vrahqpbl().ivhgbltu.setText("--");
                    myweqsfj.ikhwpfjl(cpRankingTopFragment.vrahqpbl().rmdnweqx, R.mipmap.icon_cp_no_level);
                }
                racdwgtu racdwgtuVar3 = (list2 == null || !(((Collection) list2).isEmpty() ^ true) || list2.size() < 3) ? null : (racdwgtu) list2.get(2);
                if (racdwgtuVar3 != null) {
                    float f3 = 45;
                    myweqsfj.cmdkheqj(cpRankingTopFragment.vrahqpbl().ikhwpfjl, racdwgtuVar3.vmkneqpo(), iramdesf.vmkneqpo(f3), iramdesf.vmkneqpo(f3));
                    myweqsfj.cmdkheqj(cpRankingTopFragment.vrahqpbl().rayksgxt, racdwgtuVar3.cmnpsoju(), iramdesf.vmkneqpo(f3), iramdesf.vmkneqpo(f3));
                    cpRankingTopFragment.vrahqpbl().myweqsfj.setText(racdwgtuVar3.ikhwpfjl());
                    cpRankingTopFragment.vrahqpbl().rachnptu.setText(racdwgtuVar3.ivramyku());
                    cpRankingTopFragment.vrahqpbl().neqsfblt.setText(racdwgtuVar3.adhwqgfj());
                    cpRankingTopFragment.vrahqpbl().rweobxtu.setText(String.format(StringExtKt.rayksgxt(R.string.text_cp_format_day), Arrays.copyOf(new Object[]{racdwgtuVar3.ameqpsol()}, 1)));
                    myweqsfj.rmykpgbt(cpRankingTopFragment.vrahqpbl().ihpsofjb, StringExtKt.vrmdykex(racdwgtuVar3.rayksgxt()), iramdesf.vmkneqpo(30), iramdesf.vmkneqpo(25), Integer.valueOf(i));
                } else {
                    myweqsfj.irdyhqob(cpRankingTopFragment.vrahqpbl().ikhwpfjl);
                    myweqsfj.irdyhqob(cpRankingTopFragment.vrahqpbl().rayksgxt);
                    cpRankingTopFragment.vrahqpbl().myweqsfj.setText("--");
                    cpRankingTopFragment.vrahqpbl().rachnptu.setText("--");
                    cpRankingTopFragment.vrahqpbl().neqsfblt.setText("--");
                    cpRankingTopFragment.vrahqpbl().rweobxtu.setText("--");
                    myweqsfj.ikhwpfjl(cpRankingTopFragment.vrahqpbl().ihpsofjb, Integer.valueOf(i2));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((CpRankingViewModel) viewModelLazy.getValue()).irdyhqob.adhwqgfj(this, new vmkneqpo(new rmykpgbt<acdnwqpo, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.cpRanking.CpRankingTopFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(acdnwqpo acdnwqpoVar) {
                Long lCmnpsoju;
                acdnwqpo acdnwqpoVar2 = acdnwqpoVar;
                if (acdnwqpoVar2 != null && (lCmnpsoju = acdnwqpoVar2.cmnpsoju()) != null) {
                    long jLongValue = lCmnpsoju.longValue();
                    final CpRankingTopFragment cpRankingTopFragment = this.rayksgxt;
                    cpRankingTopFragment.vrmdykex = jLongValue;
                    CpRankingTopFragment.ircdkpjt(cpRankingTopFragment);
                    if (cpRankingTopFragment.ikhwpfjl == null) {
                        rmdnweqx<Long> rmdnweqxVarInterval = rmdnweqx.interval(1L, TimeUnit.SECONDS);
                        com.example.module_net.http.ameqpsol.vmkneqpo.getClass();
                        cmnpsoju cmnpsojuVarSubscribe = rmdnweqxVarInterval.compose(new vrmdykex(15)).subscribe(new vmkneqpo(8, new rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.cpRanking.CpRankingTopFragment$initView$3$1$1
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final kotlin.cdhnwfbx invoke(Long l) {
                                CpRankingTopFragment cpRankingTopFragment2 = cpRankingTopFragment;
                                long j = cpRankingTopFragment2.vrmdykex - 1;
                                cpRankingTopFragment2.vrmdykex = j;
                                if (j >= 0) {
                                    CpRankingTopFragment.ircdkpjt(cpRankingTopFragment2);
                                }
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        }));
                        cpRankingTopFragment.ikhwpfjl = cmnpsojuVarSubscribe;
                        if (cmnpsojuVarSubscribe != null) {
                            rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, cpRankingTopFragment.ivramyku);
                        }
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
}