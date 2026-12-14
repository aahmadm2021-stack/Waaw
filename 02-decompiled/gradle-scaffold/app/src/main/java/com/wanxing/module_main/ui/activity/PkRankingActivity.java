package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.MarqueeTextView;
import com.gyf.immersionbar.BarHide;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.ui.adapter.pkRanking.PkRankingListAdapter;
import com.wanxing.module_main.ui.adapter.pkRanking.PkRewardFactory$PKRankingListStatisticType;
import com.wanxing.module_main.ui.adapter.pkRanking.PkRewardFactory$PKRankingListType;
import com.wanxing.module_main.ui.viewmodel.pkRanking.PkRankingViewModel;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.ivcdeofx;
import rcmqpgjt.ivdyfjbu;

public final class PkRankingActivity extends BaseActivity<vadyqpsf.vrmdykex> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final PkRankingListAdapter irdyhqob = new PkRankingListAdapter();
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

    public PkRankingActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(PkRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.PkRankingActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.PkRankingActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.PkRankingActivity$special$$inlined$viewModels$default$3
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

    public final PkRankingViewModel dkqsgfxu() {
        return (PkRankingViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.ikhwpfjl(BarHide.ikhwpfjl);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.color_black);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().adhwqgfj();
        PkRankingViewModel.ikhwpfjl(dkqsgfxu(), null, null, 3);
        dkqsgfxu().cmdkheqj();
        PkRankingViewModel.vrmdykex(dkqsgfxu(), null, null, 3);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_pk_ranking, (ViewGroup) null, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.clMyInfo;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clMyInfo, constraintLayoutInflate) != null) {
                i = R.id.imgTitleBack;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgTitleBack, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.ivNumberEnd;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivNumberEnd, constraintLayoutInflate) != null) {
                        i = R.id.ivNumberStart;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivNumberStart, constraintLayoutInflate) != null) {
                            i = R.id.ivPkIcon;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivPkIcon, constraintLayoutInflate) != null) {
                                i = R.id.iv_pk_ranking_list_me_avatar;
                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_list_me_avatar, constraintLayoutInflate);
                                if (imageViewIcdkqoxt2 != null) {
                                    i = R.id.iv_pk_ranking_top;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_pk_ranking_top, constraintLayoutInflate) != null) {
                                        i = R.id.ivRankingBg;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivRankingBg, constraintLayoutInflate) != null) {
                                            i = R.id.ivRankingTitle;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivRankingTitle, constraintLayoutInflate) != null) {
                                                i = R.id.rb_pk_ranking_charm;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_pk_ranking_charm, constraintLayoutInflate) != null) {
                                                    i = R.id.rb_pk_ranking_day;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_pk_ranking_day, constraintLayoutInflate) != null) {
                                                        i = R.id.rb_pk_ranking_room;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_pk_ranking_room, constraintLayoutInflate) != null) {
                                                            i = R.id.rb_pk_ranking_wealth;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_pk_ranking_wealth, constraintLayoutInflate) != null) {
                                                                i = R.id.rb_pk_ranking_week;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_pk_ranking_week, constraintLayoutInflate) != null) {
                                                                    i = R.id.rg_pk_ranking_top_list_checkout;
                                                                    RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rg_pk_ranking_top_list_checkout, constraintLayoutInflate);
                                                                    if (radioGroupIcdkqoxt != null) {
                                                                        i = R.id.rg_tab;
                                                                        RadioGroup radioGroupIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rg_tab, constraintLayoutInflate);
                                                                        if (radioGroupIcdkqoxt2 != null) {
                                                                            i = R.id.rv_pk_ranking_list;
                                                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_pk_ranking_list, constraintLayoutInflate);
                                                                            if (recyclerViewIcdkqoxt != null) {
                                                                                i = R.id.sbv_title_bar;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_pk_ranking_list_me_nike;
                                                                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_list_me_nike, constraintLayoutInflate);
                                                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                                                        i = R.id.tv_pk_ranking_list_me_number;
                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_list_me_number, constraintLayoutInflate);
                                                                                        if (marqueeTextViewIcdkqoxt2 != null) {
                                                                                            i = R.id.tv_pk_ranking_me_index;
                                                                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_me_index, constraintLayoutInflate);
                                                                                            if (textViewIcdkqoxt != null) {
                                                                                                i = R.id.tv_pk_ranking_top_list_title;
                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_ranking_top_list_title, constraintLayoutInflate) != null) {
                                                                                                    i = R.id.vPkRankingFrame;
                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vPkRankingFrame, constraintLayoutInflate) != null) {
                                                                                                        return new vadyqpsf.vrmdykex(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, radioGroupIcdkqoxt, radioGroupIcdkqoxt2, recyclerViewIcdkqoxt, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, textViewIcdkqoxt);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        vadyqpsf.vrmdykex vrmdykexVarAdynwesg = adynwesg();
        vrmdykexVarAdynwesg.adhwqgfj.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().adhwqgfj.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        vadyqpsf.vrmdykex vrmdykexVarAdynwesg = adynwesg();
        vrmdykexVarAdynwesg.cmnpsoju.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 16));
        vadyqpsf.vrmdykex vrmdykexVarAdynwesg2 = adynwesg();
        final int i = 0;
        vrmdykexVarAdynwesg2.ivramyku.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: com.wanxing.module_main.ui.activity.myweqsfj
            public final /* synthetic */ PkRankingActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                PkRankingActivity this$0 = this.cmnpsoju;
                switch (i) {
                    case 0:
                        int i3 = PkRankingActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(radioGroup, "<anonymous parameter 0>");
                        if (i2 == R.id.rb_pk_ranking_wealth) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType = PkRewardFactory$PKRankingListType.WEALTH;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu, pkRewardFactory$PKRankingListType, null, 2);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), pkRewardFactory$PKRankingListType, null, 2);
                        } else if (i2 == R.id.rb_pk_ranking_charm) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu2 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType2 = PkRewardFactory$PKRankingListType.CHARM;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu2, pkRewardFactory$PKRankingListType2, null, 2);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), pkRewardFactory$PKRankingListType2, null, 2);
                        } else if (i2 == R.id.rb_pk_ranking_room) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu3 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType3 = PkRewardFactory$PKRankingListType.OVERALL;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu3, pkRewardFactory$PKRankingListType3, null, 2);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), pkRewardFactory$PKRankingListType3, null, 2);
                        }
                        break;
                    default:
                        int i4 = PkRankingActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(radioGroup, "<anonymous parameter 0>");
                        if (i2 == R.id.rb_pk_ranking_day) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu4 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListStatisticType pkRewardFactory$PKRankingListStatisticType = PkRewardFactory$PKRankingListStatisticType.DAY;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu4, null, pkRewardFactory$PKRankingListStatisticType, 1);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), null, pkRewardFactory$PKRankingListStatisticType, 1);
                        } else if (i2 == R.id.rb_pk_ranking_week) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu5 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListStatisticType pkRewardFactory$PKRankingListStatisticType2 = PkRewardFactory$PKRankingListStatisticType.WEEK;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu5, null, pkRewardFactory$PKRankingListStatisticType2, 1);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), null, pkRewardFactory$PKRankingListStatisticType2, 1);
                        }
                        break;
                }
            }
        });
        vadyqpsf.vrmdykex vrmdykexVarAdynwesg3 = adynwesg();
        final int i2 = 1;
        vrmdykexVarAdynwesg3.rayksgxt.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: com.wanxing.module_main.ui.activity.myweqsfj
            public final /* synthetic */ PkRankingActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void onCheckedChanged(RadioGroup radioGroup, int i3) {
                PkRankingActivity this$0 = this.cmnpsoju;
                switch (i2) {
                    case 0:
                        int i4 = PkRankingActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(radioGroup, "<anonymous parameter 0>");
                        if (i3 == R.id.rb_pk_ranking_wealth) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType = PkRewardFactory$PKRankingListType.WEALTH;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu, pkRewardFactory$PKRankingListType, null, 2);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), pkRewardFactory$PKRankingListType, null, 2);
                        } else if (i3 == R.id.rb_pk_ranking_charm) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu2 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType2 = PkRewardFactory$PKRankingListType.CHARM;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu2, pkRewardFactory$PKRankingListType2, null, 2);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), pkRewardFactory$PKRankingListType2, null, 2);
                        } else if (i3 == R.id.rb_pk_ranking_room) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu3 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType3 = PkRewardFactory$PKRankingListType.OVERALL;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu3, pkRewardFactory$PKRankingListType3, null, 2);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), pkRewardFactory$PKRankingListType3, null, 2);
                        }
                        break;
                    default:
                        int i5 = PkRankingActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(radioGroup, "<anonymous parameter 0>");
                        if (i3 == R.id.rb_pk_ranking_day) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu4 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListStatisticType pkRewardFactory$PKRankingListStatisticType = PkRewardFactory$PKRankingListStatisticType.DAY;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu4, null, pkRewardFactory$PKRankingListStatisticType, 1);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), null, pkRewardFactory$PKRankingListStatisticType, 1);
                        } else if (i3 == R.id.rb_pk_ranking_week) {
                            PkRankingViewModel pkRankingViewModelDkqsgfxu5 = this$0.dkqsgfxu();
                            PkRewardFactory$PKRankingListStatisticType pkRewardFactory$PKRankingListStatisticType2 = PkRewardFactory$PKRankingListStatisticType.WEEK;
                            PkRankingViewModel.ikhwpfjl(pkRankingViewModelDkqsgfxu5, null, pkRewardFactory$PKRankingListStatisticType2, 1);
                            PkRankingViewModel.vrmdykex(this$0.dkqsgfxu(), null, pkRewardFactory$PKRankingListStatisticType2, 1);
                        }
                        break;
                }
            }
        });
        dkqsgfxu().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends ivdyfjbu>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.PkRankingActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ivdyfjbu> list) {
                this.rayksgxt.irdyhqob.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<ivcdeofx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.PkRankingActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivcdeofx ivcdeofxVar) {
                String strCmnpsoju;
                String strRayksgxt;
                String strRayksgxt2;
                String strCmnpsoju2;
                ivcdeofx ivcdeofxVar2 = ivcdeofxVar;
                PkRankingActivity pkRankingActivity = this.rayksgxt;
                float f = 53;
                com.example.common.utils.myweqsfj.cmdkheqj(pkRankingActivity.adynwesg().ameqpsol, ivcdeofxVar2 != null ? ivcdeofxVar2.vmkneqpo() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                pkRankingActivity.adynwesg().ikhwpfjl.setText(ivcdeofxVar2 != null ? ivcdeofxVar2.ameqpsol() : null);
                vadyqpsf.vrmdykex vrmdykexVarAdynwesg4 = pkRankingActivity.adynwesg();
                if (ivcdeofxVar2 == null || (strCmnpsoju2 = ivcdeofxVar2.cmnpsoju()) == null || strCmnpsoju2.length() != 0) {
                    strCmnpsoju = ivcdeofxVar2 != null ? ivcdeofxVar2.cmnpsoju() : null;
                } else {
                    strCmnpsoju = StringExtKt.rayksgxt(R.string.text_no_data);
                }
                vrmdykexVarAdynwesg4.vrmdykex.setText(strCmnpsoju);
                vadyqpsf.vrmdykex vrmdykexVarAdynwesg5 = pkRankingActivity.adynwesg();
                if (ivcdeofxVar2 == null || (strRayksgxt2 = ivcdeofxVar2.rayksgxt()) == null || strRayksgxt2.length() != 0) {
                    strRayksgxt = ivcdeofxVar2 != null ? ivcdeofxVar2.rayksgxt() : null;
                } else {
                    strRayksgxt = "--";
                }
                vrmdykexVarAdynwesg5.irdyhqob.setText(strRayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<PkRewardFactory$PKRankingListType, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.PkRankingActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(PkRewardFactory$PKRankingListType pkRewardFactory$PKRankingListType) {
                if (pkRewardFactory$PKRankingListType != null) {
                    int i3 = PkRankingActivity.cmdkheqj;
                    this.rayksgxt.dkqsgfxu().cmdkheqj();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        PkRankingViewModel pkRankingViewModelDkqsgfxu = dkqsgfxu();
        pkRankingViewModelDkqsgfxu.ihpsofjb.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.PkRankingActivity$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}