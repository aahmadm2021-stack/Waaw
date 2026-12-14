package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.widget.RankCountDownLinearLayout;
import com.net.retrofit.bean.VoiceRoomRankingUserResponse;
import com.showroom.ui.adapter.ranking.SRRoomRankingAdapter;
import com.showroom.ui.viewmodel.ranking.SRRoomRankingDialogViewModel;
import dykhpgtu.rweobxtu;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRRoomRankingDialog extends BaseDialogFragment<rweobxtu> {
    public final SRRoomRankingAdapter adhwqgfj;
    public final ViewModelLazy ivramyku;
    public String rayksgxt;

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

    public SRRoomRankingDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.SRRoomRankingDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRRoomRankingDialogViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRRoomRankingDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.adhwqgfj = new SRRoomRankingAdapter();
    }

    public static final void vrahqpbl(SRRoomRankingDialog sRRoomRankingDialog) {
        boolean z = sRRoomRankingDialog.iadhwegf().ikhwpfjl.rayksgxt() != SRRoomRankingDialogViewModel.RankingStatisticType.TOTAL;
        ((rweobxtu) ((BaseDialogFragment) sRRoomRankingDialog).mBinding).cmnpsoju.setVisibility(z ? 0 : 8);
        Long l = (Long) sRRoomRankingDialog.iadhwegf().vrmdykex.rayksgxt();
        if (!z || l == null) {
            return;
        }
        ((rweobxtu) ((BaseDialogFragment) sRRoomRankingDialog).mBinding).ameqpsol.setText(com.example.common.utils.cmykqsjt.ameqpsol(l));
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        String str = this.rayksgxt;
        if (str == null) {
            dismissAllowingStateLoss();
            return;
        }
        RecyclerView recyclerView = ((rweobxtu) ((BaseDialogFragment) this).mBinding).ivramyku;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        SRRoomRankingAdapter sRRoomRankingAdapter = this.adhwqgfj;
        recyclerView.setAdapter(sRRoomRankingAdapter);
        if (((com.chad.library.adapter.base.vmkneqpo) sRRoomRankingAdapter).myweqsfj == null) {
            sRRoomRankingAdapter.rweobxtu(((rweobxtu) ((BaseDialogFragment) this).mBinding).ivramyku, R.layout.view_sr_ranking_empty);
        }
        ((rweobxtu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnCheckedChangeListener(new ameqpsol(this, 1));
        ((com.chad.library.adapter.base.vmkneqpo) sRRoomRankingAdapter).irdyhqob = new ikhwpfjl(this, 0);
        iadhwegf().ikhwpfjl(str);
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_room_ranking, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.cl_rank_room_top_count_down;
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
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_daily, constraintLayoutInflate) != null) {
                                    i = R.id.rb_total;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_total, constraintLayoutInflate) != null) {
                                        i = R.id.rb_weekly;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_weekly, constraintLayoutInflate) != null) {
                                            i = R.id.rv_ranking_member;
                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_ranking_member, constraintLayoutInflate);
                                            if (recyclerViewIcdkqoxt != null) {
                                                i = R.id.tv_deadline;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_deadline, constraintLayoutInflate) != null) {
                                                    return new rweobxtu(constraintLayoutInflate, constraintLayoutIcdkqoxt, rankCountDownLinearLayoutIcdkqoxt, radioGroupIcdkqoxt, recyclerViewIcdkqoxt);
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

    public final SRRoomRankingDialogViewModel iadhwegf() {
        return (SRRoomRankingDialogViewModel) this.ivramyku.getValue();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        iadhwegf().adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<List<? extends VoiceRoomRankingUserResponse>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomRankingDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomRankingUserResponse> list) {
                SRRoomRankingDialog.this.adhwqgfj.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<SRRoomRankingDialogViewModel.RankingStatisticType, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomRankingDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRRoomRankingDialogViewModel.RankingStatisticType rankingStatisticType) {
                SRRoomRankingDialog.vrahqpbl(SRRoomRankingDialog.this);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomRankingDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                SRRoomRankingDialog.vrahqpbl(SRRoomRankingDialog.this);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}