package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.mdeqsofl;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.MarqueeTextView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.ui.adapter.cpRankingAdapter.CpRankingListAdapter;
import com.wanxing.module_main.ui.viewmodel.cpRanking.CpRankingViewModel;
import java.util.Arrays;
import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.rcwepsjb;
import rcmqpgjt.vacysoft;

public final class CpRankingActivity extends BaseActivity<vadyqpsf.adhwqgfj> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public final kotlin.rayksgxt cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<CpRankingListAdapter>() { // from class: com.wanxing.module_main.ui.activity.CpRankingActivity$cpRankingListAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final CpRankingListAdapter invoke() {
            return new CpRankingListAdapter();
        }
    });
    public int irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public CpRankingActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(CpRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.CpRankingActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.CpRankingActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.CpRankingActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public final CpRankingListAdapter dkqsgfxu() {
        return (CpRankingListAdapter) this.cmdkheqj.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ircdkpjt().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<CpRankingViewModel.MyCpRank, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.CpRankingActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CpRankingViewModel.MyCpRank myCpRank) {
                CpRankingViewModel.MyCpRank myCpRank2 = myCpRank;
                CpRankingActivity cpRankingActivity = this.rayksgxt;
                cpRankingActivity.irdyhqob = 0;
                if (myCpRank2 == null || !CpRankingViewModel.MyCpRank.vmkneqpo(myCpRank2)) {
                    cpRankingActivity.adynwesg().vrmdykex.setShowGradient(false);
                    cpRankingActivity.adynwesg().vrmdykex.setSelected(false);
                    cpRankingActivity.adynwesg().ikhwpfjl.setShowGradient(true);
                    cpRankingActivity.adynwesg().ikhwpfjl.setSelected(true);
                } else {
                    cpRankingActivity.adynwesg().vrmdykex.setShowGradient(true);
                    cpRankingActivity.adynwesg().vrmdykex.setSelected(true);
                    cpRankingActivity.adynwesg().ikhwpfjl.setShowGradient(false);
                    cpRankingActivity.adynwesg().ikhwpfjl.setSelected(false);
                }
                cpRankingActivity.ircdkpjt().adhwqgfj();
                cpRankingActivity.ircdkpjt().ivramyku(cpRankingActivity.irdyhqob);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<vacysoft, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.CpRankingActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vacysoft vacysoftVar) {
                vacysoft vacysoftVar2 = vacysoftVar;
                if (vacysoftVar2 != null) {
                    String strIkhwpfjl = vacysoftVar2.ikhwpfjl();
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "YES");
                    CpRankingActivity cpRankingActivity = this.rayksgxt;
                    if (zVmkneqpo) {
                        float f = 50;
                        com.example.common.utils.myweqsfj.cmdkheqj(cpRankingActivity.adynwesg().adhwqgfj, vacysoftVar2.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                        com.example.common.utils.myweqsfj.cmdkheqj(cpRankingActivity.adynwesg().rayksgxt, vacysoftVar2.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                        cpRankingActivity.adynwesg().vryhnwqf.setText(vacysoftVar2.irdyhqob());
                        cpRankingActivity.adynwesg().ihpsofjb.setText(vacysoftVar2.ivramyku());
                        vadyqpsf.adhwqgfj adhwqgfjVarAdynwesg = cpRankingActivity.adynwesg();
                        String strAdhwqgfj = vacysoftVar2.adhwqgfj();
                        if (strAdhwqgfj == null) {
                            strAdhwqgfj = "0";
                        }
                        adhwqgfjVarAdynwesg.vrdkhpbx.setText(strAdhwqgfj);
                        cpRankingActivity.adynwesg().rmykpgbt.setText(String.format(StringExtKt.rayksgxt(R.string.text_cp_format_day), Arrays.copyOf(new Object[]{vacysoftVar2.ameqpsol()}, 1)));
                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vacysoftVar2.vrmdykex(), "NO")) {
                            cpRankingActivity.adynwesg().rmdnweqx.setText("--");
                        } else {
                            cpRankingActivity.adynwesg().rmdnweqx.setText(vacysoftVar2.cmdkheqj());
                        }
                    } else {
                        com.example.common.utils.myweqsfj.irdyhqob(cpRankingActivity.adynwesg().rayksgxt);
                        float f2 = 50;
                        com.example.common.utils.myweqsfj.cmdkheqj(cpRankingActivity.adynwesg().adhwqgfj, vacysoftVar2.vmkneqpo(), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                        cpRankingActivity.adynwesg().vryhnwqf.setText(vacysoftVar2.irdyhqob());
                        cpRankingActivity.adynwesg().vrdkhpbx.setText("--");
                        cpRankingActivity.adynwesg().rmdnweqx.setText("--");
                        cpRankingActivity.adynwesg().ihpsofjb.setText("--");
                        cpRankingActivity.adynwesg().rmykpgbt.setText("--");
                    }
                    com.example.common.utils.myweqsfj.rmykpgbt(cpRankingActivity.adynwesg().ameqpsol, StringExtKt.vrmdykex(vacysoftVar2.rayksgxt()), iramdesf.vmkneqpo(30), iramdesf.vmkneqpo(24), 0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().cmdkheqj.idwesgbx = new vryhnwqf(this);
        dkqsgfxu().iramdesf(new vryhnwqf(this), adynwesg().irdyhqob);
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rcwepsjb, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.CpRankingActivity$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcwepsjb rcwepsjbVar) {
                Collection collectionCmnpsoju;
                Iterable iterableCmnpsoju;
                rcwepsjb rcwepsjbVar2 = rcwepsjbVar;
                CpRankingActivity cpRankingActivity = this.rayksgxt;
                cpRankingActivity.rmykpgbt(false);
                cpRankingActivity.adynwesg().cmdkheqj.ihpsofjb(true);
                if (cpRankingActivity.irdyhqob != 0) {
                    collectionCmnpsoju = rcwepsjbVar2 != null ? rcwepsjbVar2.cmnpsoju() : null;
                } else if (rcwepsjbVar2 == null || (iterableCmnpsoju = rcwepsjbVar2.cmnpsoju()) == null || (collectionCmnpsoju = kotlin.collections.neqsfblt.rcmdsgjl(iterableCmnpsoju, 3)) == null) {
                    collectionCmnpsoju = EmptyList.rayksgxt;
                }
                if (cpRankingActivity.irdyhqob == 0) {
                    cpRankingActivity.dkqsgfxu().vmnepjlt(collectionCmnpsoju);
                } else if (collectionCmnpsoju != null) {
                    cpRankingActivity.dkqsgfxu().ameqpsol(collectionCmnpsoju);
                }
                if (rcwepsjbVar2 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(rcwepsjbVar2.vmkneqpo(), Boolean.TRUE) : false) {
                    cpRankingActivity.dkqsgfxu().rachnptu();
                } else {
                    cpRankingActivity.dkqsgfxu().ircmdwst(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.ihpsofjb(CpRankingViewModel.MyCpRank.DAY);
    }

    public final CpRankingViewModel ircdkpjt() {
        return (CpRankingViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_cp_ranking, (ViewGroup) null, false);
        int i = R.id.cl_cp_ranking_me;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_cp_ranking_me, constraintLayoutInflate) != null) {
            i = R.id.cl_cp_ranking_me_day;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_cp_ranking_me_day, constraintLayoutInflate) != null) {
                i = R.id.cp_ranking_tab;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cp_ranking_tab, constraintLayoutInflate) != null) {
                    i = R.id.fl_cp_back;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_cp_back, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.im_man_cp_icon;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.im_man_cp_icon, constraintLayoutInflate) != null) {
                            i = R.id.img_cp_me_day;
                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_cp_me_day, constraintLayoutInflate);
                            if (imageViewIcdkqoxt != null) {
                                i = R.id.img_cp_ranking_end_me;
                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_end_me, constraintLayoutInflate);
                                if (imageViewIcdkqoxt2 != null) {
                                    i = R.id.img_cp_ranking_rule;
                                    ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_rule, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt3 != null) {
                                        i = R.id.img_cp_ranking_start_me;
                                        ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_cp_ranking_start_me, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt4 != null) {
                                            i = R.id.rb_cp_ranking_all;
                                            GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_cp_ranking_all, constraintLayoutInflate);
                                            if (gradientTextViewIcdkqoxt != null) {
                                                i = R.id.rb_cp_ranking_day;
                                                GradientTextView gradientTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_cp_ranking_day, constraintLayoutInflate);
                                                if (gradientTextViewIcdkqoxt2 != null) {
                                                    i = R.id.refer_to_line;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.refer_to_line, constraintLayoutInflate) != null) {
                                                        i = R.id.rv_cp_ranking_list;
                                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_cp_ranking_list, constraintLayoutInflate);
                                                        if (recyclerViewIcdkqoxt != null) {
                                                            i = R.id.srl_cp_ranking_list;
                                                            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_cp_ranking_list, constraintLayoutInflate);
                                                            if (smartRefreshLayoutIcdkqoxt != null) {
                                                                i = R.id.tv_cp_ranking_me;
                                                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_me, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt != null) {
                                                                    i = R.id.tv_cp_ranking_me_day;
                                                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_me_day, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt2 != null) {
                                                                        i = R.id.tv_cp_ranking_me_end_name;
                                                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_me_end_name, constraintLayoutInflate);
                                                                        if (marqueeTextViewIcdkqoxt != null) {
                                                                            i = R.id.tv_cp_ranking_me_number;
                                                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_me_number, constraintLayoutInflate);
                                                                            if (textViewIcdkqoxt3 != null) {
                                                                                i = R.id.tv_cp_ranking_me_start_name;
                                                                                MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_ranking_me_start_name, constraintLayoutInflate);
                                                                                if (marqueeTextViewIcdkqoxt2 != null) {
                                                                                    i = R.id.view_cp_ranking_bg;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_cp_ranking_bg, constraintLayoutInflate) != null) {
                                                                                        i = R.id.view_cp_ranking_checkout;
                                                                                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_cp_ranking_checkout, constraintLayoutInflate);
                                                                                        if (viewIcdkqoxt2 != null) {
                                                                                            return new vadyqpsf.adhwqgfj(constraintLayoutInflate, viewIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt, textViewIcdkqoxt3, marqueeTextViewIcdkqoxt2, viewIcdkqoxt2);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() throws NullPointerException {
        vcdkgjlt();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            WindowInsetsController windowInsetsControllerVrmdykex = mdeqsofl.vrmdykex(getWindow());
            if (windowInsetsControllerVrmdykex != null) {
                mdeqsofl.rcmdsgjl(windowInsetsControllerVrmdykex);
                getWindow().setNavigationBarColor(getResources().getColor(R.color.color_990c47));
            }
        } else if (i < 30) {
            getWindow().setNavigationBarColor(getResources().getColor(R.color.color_990c47));
        }
        vadyqpsf.adhwqgfj adhwqgfjVarAdynwesg = adynwesg();
        adhwqgfjVarAdynwesg.irdyhqob.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().irdyhqob.setAdapter(dkqsgfxu());
        if (((com.chad.library.adapter.base.vmkneqpo) dkqsgfxu()).myweqsfj == null) {
            akeqsjxt.rayksgxt rayksgxtVarVrmdykex = akeqsjxt.rayksgxt.vrmdykex(getLayoutInflater(), adynwesg().irdyhqob);
            rayksgxtVarVrmdykex.ameqpsol.setTextColor(getResources().getColor(R.color.color_white));
            dkqsgfxu().rkepsjbu(rayksgxtVarVrmdykex.cmnpsoju);
        }
        vadyqpsf.adhwqgfj adhwqgfjVarAdynwesg2 = adynwesg();
        adhwqgfjVarAdynwesg2.cmnpsoju.setOnClickListener(new vrdkhpbx(this, 0));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        vadyqpsf.adhwqgfj adhwqgfjVarAdynwesg = adynwesg();
        adhwqgfjVarAdynwesg.vrmdykex.setOnClickListener(new vrdkhpbx(this, 1));
        vadyqpsf.adhwqgfj adhwqgfjVarAdynwesg2 = adynwesg();
        adhwqgfjVarAdynwesg2.ivramyku.setOnClickListener(new vrdkhpbx(this, 2));
        vadyqpsf.adhwqgfj adhwqgfjVarAdynwesg3 = adynwesg();
        adhwqgfjVarAdynwesg3.ikhwpfjl.setOnClickListener(new vrdkhpbx(this, 3));
    }
}