package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.widget.RankCountDownLinearLayout;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.bean.VoiceRoomRankingUserResponse;
import com.voiceroom.ui.adapter.VoiceRoomRankingAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomRankingViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.acdnwqpo;
import rykwsojt.rdheqgof;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomRankingDialogFragment extends BaseDialogFragment<rdheqgof> {
    public final VoiceRoomRankingAdapter adhwqgfj;
    public io.reactivex.disposables.cmnpsoju ikhwpfjl;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt;
    public Long vrmdykex;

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

    public VoiceRoomRankingDialogFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment$special$$inlined$viewModels$default$2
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
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.adhwqgfj = new VoiceRoomRankingAdapter();
        this.vrmdykex = 0L;
    }

    public static void vrahqpbl(VoiceRoomRankingDialogFragment voiceRoomRankingDialogFragment, RadioGroup group, int i) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(group, "group");
        if (i == R.id.rb_daily) {
            voiceRoomRankingDialogFragment.mdkepoxu(VoiceRoomRankingViewModel.RankingStatisticType.DAY);
            acdnwqpo acdnwqpoVar = (acdnwqpo) voiceRoomRankingDialogFragment.vcdkgjlt().vrmdykex.rayksgxt();
            voiceRoomRankingDialogFragment.vknwsglu(acdnwqpoVar != null ? acdnwqpoVar.cmnpsoju() : null);
            ((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).cmnpsoju.setVisibility(0);
            return;
        }
        if (i == R.id.rb_weekly) {
            voiceRoomRankingDialogFragment.mdkepoxu(VoiceRoomRankingViewModel.RankingStatisticType.WEEK);
            acdnwqpo acdnwqpoVar2 = (acdnwqpo) voiceRoomRankingDialogFragment.vcdkgjlt().vrmdykex.rayksgxt();
            voiceRoomRankingDialogFragment.vknwsglu(acdnwqpoVar2 != null ? acdnwqpoVar2.ivramyku() : null);
            ((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).cmnpsoju.setVisibility(0);
            return;
        }
        if (i == R.id.rb_total) {
            voiceRoomRankingDialogFragment.mdkepoxu(VoiceRoomRankingViewModel.RankingStatisticType.TOTAL);
            ((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).cmnpsoju.setVisibility(8);
        }
    }

    public final void bindData() {
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) this.ivramyku.getValue()).adhwqgfj.rayksgxt();
        String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        if (strVmnepjlt == null) {
            dismissAllowingStateLoss();
            return;
        }
        vcdkgjlt().adhwqgfj = strVmnepjlt;
        ((rdheqgof) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.voiceroom.ui.dialog.rcmdsgjl
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                VoiceRoomRankingDialogFragment.vrahqpbl(this.vmkneqpo, radioGroup, i);
            }
        });
        RecyclerView recyclerView = ((rdheqgof) ((BaseDialogFragment) this).mBinding).vrmdykex;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        VoiceRoomRankingAdapter voiceRoomRankingAdapter = this.adhwqgfj;
        recyclerView.setAdapter(voiceRoomRankingAdapter);
        vcdkgjlt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomRankingUserResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomRankingUserResponse> list) {
                List<? extends VoiceRoomRankingUserResponse> list2 = list;
                Collection collection = (Collection) list2;
                VoiceRoomRankingDialogFragment voiceRoomRankingDialogFragment = VoiceRoomRankingDialogFragment.this;
                if (collection == null || collection.isEmpty()) {
                    VoiceRoomRankingAdapter voiceRoomRankingAdapter2 = voiceRoomRankingDialogFragment.adhwqgfj;
                    if (((com.chad.library.adapter.base.vmkneqpo) voiceRoomRankingAdapter2).myweqsfj == null) {
                        voiceRoomRankingAdapter2.rweobxtu(((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).vrmdykex, R.layout.voiceroom_empty_no_list);
                    }
                }
                voiceRoomRankingDialogFragment.adhwqgfj.vmnepjlt(list2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu(VoiceRoomRankingViewModel.RankingStatisticType.DAY);
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomRankingAdapter).irdyhqob = new com.voiceroom.ui.dialog.vmkneqpo(this, 5);
        vcdkgjlt().ivramyku();
        vcdkgjlt().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<acdnwqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(acdnwqpo acdnwqpoVar) {
                acdnwqpo acdnwqpoVar2 = acdnwqpoVar;
                VoiceRoomRankingDialogFragment voiceRoomRankingDialogFragment = VoiceRoomRankingDialogFragment.this;
                if (((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).ivramyku.isChecked()) {
                    voiceRoomRankingDialogFragment.vknwsglu(acdnwqpoVar2 != null ? acdnwqpoVar2.cmnpsoju() : null);
                    ((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).cmnpsoju.setVisibility(0);
                } else if (((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).ikhwpfjl.isChecked()) {
                    voiceRoomRankingDialogFragment.vknwsglu(acdnwqpoVar2 != null ? acdnwqpoVar2.ivramyku() : null);
                    ((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).cmnpsoju.setVisibility(0);
                } else if (((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).adhwqgfj.isChecked()) {
                    ((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).cmnpsoju.setVisibility(8);
                    io.reactivex.disposables.cmnpsoju cmnpsojuVar = voiceRoomRankingDialogFragment.ikhwpfjl;
                    if (cmnpsojuVar != null) {
                        cmnpsojuVar.dispose();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_fragment_ranking, (ViewGroup) null, false);
        int i = R.id.cl_rank_room_top_count_down;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_rank_room_top_count_down, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.iv_bg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bg, constraintLayoutInflate) != null) {
                i = R.id.iv_title;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_title, constraintLayoutInflate) != null) {
                    i = R.id.ll_rank_room_top_count_down;
                    RankCountDownLinearLayout rankCountDownLinearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_rank_room_top_count_down, constraintLayoutInflate);
                    if (rankCountDownLinearLayoutIcdkqoxt != null) {
                        i = R.id.radio_group;
                        RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_group, constraintLayoutInflate);
                        if (radioGroupIcdkqoxt != null) {
                            i = R.id.rb_daily;
                            RadioButton radioButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_daily, constraintLayoutInflate);
                            if (radioButtonIcdkqoxt != null) {
                                i = R.id.rb_total;
                                RadioButton radioButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_total, constraintLayoutInflate);
                                if (radioButtonIcdkqoxt2 != null) {
                                    i = R.id.rb_weekly;
                                    RadioButton radioButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_weekly, constraintLayoutInflate);
                                    if (radioButtonIcdkqoxt3 != null) {
                                        i = R.id.rv_ranking_member;
                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_ranking_member, constraintLayoutInflate);
                                        if (recyclerViewIcdkqoxt != null) {
                                            i = R.id.tv_deadline;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_deadline, constraintLayoutInflate) != null) {
                                                return new rdheqgof(constraintLayoutInflate, constraintLayoutIcdkqoxt, rankCountDownLinearLayoutIcdkqoxt, radioGroupIcdkqoxt, radioButtonIcdkqoxt, radioButtonIcdkqoxt2, radioButtonIcdkqoxt3, recyclerViewIcdkqoxt);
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

    public final void mdkepoxu(VoiceRoomRankingViewModel.RankingStatisticType rankingStatisticType) {
        vcdkgjlt().ivramyku = rankingStatisticType;
        vcdkgjlt().adhwqgfj();
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol(), (int) (((double) com.example.common.utils.ikhwpfjl.cmnpsoju()) * 0.7d));
    }

    public final void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.ikhwpfjl;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final VoiceRoomRankingViewModel vcdkgjlt() {
        return (VoiceRoomRankingViewModel) this.rayksgxt.getValue();
    }

    public final void vknwsglu(Long l) {
        if (l == null) {
            return;
        }
        this.vrmdykex = l;
        ((rdheqgof) ((BaseDialogFragment) this).mBinding).ameqpsol.setText(com.example.common.utils.cmykqsjt.ameqpsol(l));
        if (this.ikhwpfjl == null) {
            ivrknqgj.rmdnweqx<Long> rmdnweqxVarInterval = ivrknqgj.rmdnweqx.interval(1L, TimeUnit.SECONDS);
            com.example.module_net.http.ameqpsol.vmkneqpo.getClass();
            this.ikhwpfjl = rmdnweqxVarInterval.compose(new cmpsfbxt.vrmdykex(15)).subscribe(new com.voiceroom.ui.dialog.vmkneqpo(new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRankingDialogFragment$startCountDown$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Long l2) {
                    VoiceRoomRankingDialogFragment voiceRoomRankingDialogFragment = this.rayksgxt;
                    acdnwqpo acdnwqpoVar = (acdnwqpo) voiceRoomRankingDialogFragment.vcdkgjlt().vrmdykex.rayksgxt();
                    if (acdnwqpoVar != null) {
                        Long lCmnpsoju = acdnwqpoVar.cmnpsoju();
                        acdnwqpoVar.adhwqgfj(lCmnpsoju != null ? Long.valueOf(lCmnpsoju.longValue() - 1) : null);
                        Long lIvramyku = acdnwqpoVar.ivramyku();
                        acdnwqpoVar.vrmdykex(lIvramyku != null ? Long.valueOf(lIvramyku.longValue() - 1) : null);
                        Long lRayksgxt = acdnwqpoVar.rayksgxt();
                        acdnwqpoVar.ikhwpfjl(lRayksgxt != null ? Long.valueOf(lRayksgxt.longValue() - 1) : null);
                    }
                    Long l3 = voiceRoomRankingDialogFragment.vrmdykex;
                    voiceRoomRankingDialogFragment.vrmdykex = l3 != null ? Long.valueOf(l3.longValue() - 1) : null;
                    ((rdheqgof) ((BaseDialogFragment) voiceRoomRankingDialogFragment).mBinding).ameqpsol.setText(com.example.common.utils.cmykqsjt.ameqpsol(voiceRoomRankingDialogFragment.vrmdykex));
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, 4));
        }
    }
}