package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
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
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RankCountDownLinearLayout;
import com.example.common.widget.RoundImageView;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.RoomListItemAdapter;
import com.voiceroom.ui.viewmodel.RankListByRoomViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.iraweftu;
import rykwsojt.rdynqpgu;

public final class RoomListFragment extends BaseFragment<rdynqpgu> {
    public final RoomListItemAdapter ikhwpfjl = new RoomListItemAdapter();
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

    public RoomListFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.RoomListFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(RankListByRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.RoomListFragment$special$$inlined$viewModels$default$2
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
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_rank_by_room_list, (ViewGroup) null, false);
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
                                        RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgMineAvatar, constraintLayoutInflate);
                                        if (roundImageViewIcdkqoxt != null) {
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
                                                                i = R.id.ll_rank_room_top_count_down;
                                                                RankCountDownLinearLayout rankCountDownLinearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_rank_room_top_count_down, constraintLayoutInflate);
                                                                if (rankCountDownLinearLayoutIcdkqoxt != null) {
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
                                                                                        RoundImageView roundImageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvTop1, constraintLayoutInflate);
                                                                                        if (roundImageViewIcdkqoxt2 != null) {
                                                                                            i = R.id.rvTop2;
                                                                                            RoundImageView roundImageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvTop2, constraintLayoutInflate);
                                                                                            if (roundImageViewIcdkqoxt3 != null) {
                                                                                                i = R.id.rvTop3;
                                                                                                RoundImageView roundImageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvTop3, constraintLayoutInflate);
                                                                                                if (roundImageViewIcdkqoxt4 != null) {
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
                                                                                                                                        return new rdynqpgu(constraintLayoutInflate, roundImageViewIcdkqoxt, rankCountDownLinearLayoutIcdkqoxt, radioGroupIcdkqoxt, recyclerViewIcdkqoxt, roundImageViewIcdkqoxt2, roundImageViewIcdkqoxt3, roundImageViewIcdkqoxt4, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3, marqueeTextViewIcdkqoxt4);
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

    public final RankListByRoomViewModel ircdkpjt() {
        return (RankListByRoomViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().ikhwpfjl("DAY");
        ircdkpjt().adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends iraweftu.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.RoomListFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends iraweftu.vmkneqpo> list) {
                RoomListFragment.this.ikhwpfjl.vmnepjlt(new ArrayList((Collection) list));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.RoomListFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                RoomListFragment.this.vrahqpbl().ameqpsol.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<iraweftu.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.RoomListFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iraweftu.vmkneqpo vmkneqpoVar) {
                String strRayksgxt;
                iraweftu.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                RoomListFragment roomListFragment = RoomListFragment.this;
                com.example.common.utils.myweqsfj.rmdnweqx(roomListFragment.vrahqpbl().cmnpsoju, vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo() : null);
                String strIvramyku = vmkneqpoVar2 != null ? vmkneqpoVar2.ivramyku() : null;
                if (strIvramyku == null || strIvramyku.length() == 0) {
                    roomListFragment.vrahqpbl().vrdkhpbx.setText(R.string.text_rank_room_creat);
                } else {
                    roomListFragment.vrahqpbl().vrdkhpbx.setText(vmkneqpoVar2 != null ? vmkneqpoVar2.ameqpsol() : null);
                }
                rdynqpgu rdynqpguVarVrahqpbl = roomListFragment.vrahqpbl();
                String strRayksgxt2 = vmkneqpoVar2 != null ? vmkneqpoVar2.rayksgxt() : null;
                if (strRayksgxt2 == null || strRayksgxt2.length() == 0) {
                    strRayksgxt = "--";
                } else {
                    strRayksgxt = vmkneqpoVar2 != null ? vmkneqpoVar2.rayksgxt() : null;
                }
                rdynqpguVarVrahqpbl.rmykpgbt.setText(strRayksgxt);
                roomListFragment.vrahqpbl().ihpsofjb.setText(vmkneqpoVar2 != null ? vmkneqpoVar2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends iraweftu.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.RoomListFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends iraweftu.vmkneqpo> list) {
                List<? extends iraweftu.vmkneqpo> it = list;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                iraweftu.vmkneqpo vmkneqpoVar = (iraweftu.vmkneqpo) kotlin.collections.neqsfblt.ivhgbltu(it, 0);
                RoomListFragment roomListFragment = RoomListFragment.this;
                RoundImageView roundImageView = roomListFragment.vrahqpbl().adhwqgfj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView, "mBinding.rvTop1");
                com.example.common.utils.myweqsfj.rmdnweqx(roundImageView, (String) null);
                roomListFragment.vrahqpbl().vryhnwqf.setText("");
                roomListFragment.vrahqpbl().irdyhqob.setText("");
                MarqueeTextView marqueeTextView = roomListFragment.vrahqpbl().vryhnwqf;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(marqueeTextView, "mBinding.tvTop1");
                hnqsgjbt.cmnpsoju(marqueeTextView, vmkneqpoVar == null);
                TextView textView = roomListFragment.vrahqpbl().irdyhqob;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.tvGoldTop1");
                hnqsgjbt.cmnpsoju(textView, vmkneqpoVar == null);
                if (vmkneqpoVar != null) {
                    RoundImageView roundImageView2 = roomListFragment.vrahqpbl().adhwqgfj;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView2, "mBinding.rvTop1");
                    com.example.common.utils.myweqsfj.rmdnweqx(roundImageView2, vmkneqpoVar.vmkneqpo());
                    roomListFragment.vrahqpbl().vryhnwqf.setText(vmkneqpoVar.ameqpsol());
                    roomListFragment.vrahqpbl().irdyhqob.setText(vmkneqpoVar.cmnpsoju());
                }
                iraweftu.vmkneqpo vmkneqpoVar2 = (iraweftu.vmkneqpo) kotlin.collections.neqsfblt.ivhgbltu(it, 1);
                RoundImageView roundImageView3 = roomListFragment.vrahqpbl().ikhwpfjl;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView3, "mBinding.rvTop2");
                com.example.common.utils.myweqsfj.rmdnweqx(roundImageView3, (String) null);
                roomListFragment.vrahqpbl().cdhnwfbx.setText("");
                roomListFragment.vrahqpbl().cmdkheqj.setText("");
                MarqueeTextView marqueeTextView2 = roomListFragment.vrahqpbl().cdhnwfbx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(marqueeTextView2, "mBinding.tvTop2");
                hnqsgjbt.cmnpsoju(marqueeTextView2, vmkneqpoVar2 == null);
                TextView textView2 = roomListFragment.vrahqpbl().cmdkheqj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView2, "mBinding.tvGoldTop2");
                hnqsgjbt.cmnpsoju(textView2, vmkneqpoVar2 == null);
                if (vmkneqpoVar2 != null) {
                    RoundImageView roundImageView4 = roomListFragment.vrahqpbl().ikhwpfjl;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView4, "mBinding.rvTop2");
                    com.example.common.utils.myweqsfj.rmdnweqx(roundImageView4, vmkneqpoVar2.vmkneqpo());
                    roomListFragment.vrahqpbl().cdhnwfbx.setText(vmkneqpoVar2.ameqpsol());
                    roomListFragment.vrahqpbl().cmdkheqj.setText(vmkneqpoVar2.cmnpsoju());
                }
                iraweftu.vmkneqpo vmkneqpoVar3 = (iraweftu.vmkneqpo) kotlin.collections.neqsfblt.ivhgbltu(it, 2);
                RoundImageView roundImageView5 = roomListFragment.vrahqpbl().vrmdykex;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView5, "mBinding.rvTop3");
                com.example.common.utils.myweqsfj.rmdnweqx(roundImageView5, (String) null);
                roomListFragment.vrahqpbl().rachnptu.setText("");
                roomListFragment.vrahqpbl().rmdnweqx.setText("");
                MarqueeTextView marqueeTextView3 = roomListFragment.vrahqpbl().rachnptu;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(marqueeTextView3, "mBinding.tvTop3");
                hnqsgjbt.cmnpsoju(marqueeTextView3, vmkneqpoVar3 == null);
                TextView textView3 = roomListFragment.vrahqpbl().rmdnweqx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView3, "mBinding.tvGoldTop3");
                hnqsgjbt.cmnpsoju(textView3, vmkneqpoVar3 == null);
                if (vmkneqpoVar3 != null) {
                    RoundImageView roundImageView6 = roomListFragment.vrahqpbl().vrmdykex;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView6, "mBinding.rvTop3");
                    com.example.common.utils.myweqsfj.rmdnweqx(roundImageView6, vmkneqpoVar3.vmkneqpo());
                    roomListFragment.vrahqpbl().rachnptu.setText(vmkneqpoVar3.ameqpsol());
                    roomListFragment.vrahqpbl().rmdnweqx.setText(vmkneqpoVar3.cmnpsoju());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rdynqpgu rdynqpguVarVrahqpbl = vrahqpbl();
        rdynqpguVarVrahqpbl.rayksgxt.setOnCheckedChangeListener(new com.voiceroom.ui.fragment.vmkneqpo(this, 0));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rdynqpgu rdynqpguVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireActivity());
        RecyclerView recyclerView = rdynqpguVarVrahqpbl.ivramyku;
        recyclerView.setLayoutManager(linearLayoutManager);
        RoomListItemAdapter roomListItemAdapter = this.ikhwpfjl;
        recyclerView.setAdapter(roomListItemAdapter);
        roomListItemAdapter.rkepsjbu(akeqsjxt.rayksgxt.vrmdykex(getLayoutInflater(), vrahqpbl().ivramyku).cmnpsoju);
    }
}