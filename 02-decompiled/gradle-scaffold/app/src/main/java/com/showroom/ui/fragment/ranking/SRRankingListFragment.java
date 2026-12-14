package com.showroom.ui.fragment.ranking;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.ui.adapter.ranking.ShowRoomRankingAdapter;
import com.showroom.ui.viewmodel.ranking.SRRoomRankingViewModel;
import dykhpgtu.dnqpsglx;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.Pair;
import kotlin.cmnpsoju;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.reflect.cdhnwfbx;
import ryheqgbt.adhwqgfj;

public final class SRRankingListFragment extends ShowRoomBaseFragment<SRRoomRankingViewModel, dnqpsglx> {
    public final ShowRoomRankingAdapter vrmdykex = new ShowRoomRankingAdapter();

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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_ranking_list, (ViewGroup) null, false);
        int i = R.id.icon_hide_ranking;
        View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.icon_hide_ranking, linearLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.icon_show_ranking;
            View viewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.icon_show_ranking, linearLayoutInflate);
            if (viewIcdkqoxt2 != null) {
                i = R.id.iconSwitchData;
                View viewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.iconSwitchData, linearLayoutInflate);
                if (viewIcdkqoxt3 != null) {
                    i = R.id.income_context;
                    TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.income_context, linearLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.income_title;
                        TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.income_title, linearLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.onSwitchData;
                            View viewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.onSwitchData, linearLayoutInflate);
                            if (viewIcdkqoxt4 != null) {
                                i = R.id.rv_ranking;
                                RecyclerView recyclerViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.rv_ranking, linearLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.time_context;
                                    TextView textViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.time_context, linearLayoutInflate);
                                    if (textViewIcdkqoxt3 != null) {
                                        i = R.id.time_title;
                                        TextView textViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.time_title, linearLayoutInflate);
                                        if (textViewIcdkqoxt4 != null) {
                                            i = R.id.titleSwitchData;
                                            TextView textViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.titleSwitchData, linearLayoutInflate);
                                            if (textViewIcdkqoxt5 != null) {
                                                i = R.id.v_bg;
                                                View viewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.v_bg, linearLayoutInflate);
                                                if (viewIcdkqoxt5 != null) {
                                                    return new dnqpsglx(linearLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt4, recyclerViewIcdkqoxt, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, viewIcdkqoxt5);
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
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<SRRoomRankingViewModel> irmysgfb() {
        return SRRoomRankingViewModel.class;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        ircdkpjt().rmdnweqx.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ranking.SRRankingListFragment.onViewCreated.1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                ((dnqpsglx) SRRankingListFragment.this.vrahqpbl()).irdyhqob.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cmdkheqj.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<Pair<? extends Boolean, ? extends adhwqgfj>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ranking.SRRankingListFragment.onViewCreated.2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends Boolean, ? extends adhwqgfj> pair) {
                String strAmeqpsol;
                List listVmkneqpo;
                List listRayksgxt;
                Pair<? extends Boolean, ? extends adhwqgfj> pair2 = pair;
                if (pair2 != null) {
                    SRRankingListFragment sRRankingListFragment = SRRankingListFragment.this;
                    dnqpsglx dnqpsglxVar = (dnqpsglx) sRRankingListFragment.vrahqpbl();
                    adhwqgfj adhwqgfjVar = (adhwqgfj) pair2.ivramyku;
                    if (adhwqgfjVar == null || (strAmeqpsol = adhwqgfjVar.ameqpsol()) == null) {
                        strAmeqpsol = "0";
                    }
                    dnqpsglxVar.ivramyku.setText(strAmeqpsol);
                    RecyclerView recyclerView = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).vrmdykex;
                    ShowRoomRankingAdapter showRoomRankingAdapter = sRRankingListFragment.vrmdykex;
                    showRoomRankingAdapter.rweobxtu(recyclerView, R.layout.view_sr_empty);
                    if (((Boolean) pair2.rayksgxt).booleanValue()) {
                        ((dnqpsglx) sRRankingListFragment.vrahqpbl()).rmdnweqx.setText(sRRankingListFragment.getString(R.string.showroom_text_ranking_title_wealth));
                        if (adhwqgfjVar == null || (listRayksgxt = adhwqgfjVar.rayksgxt()) == null) {
                            listRayksgxt = EmptyList.rayksgxt;
                        }
                        showRoomRankingAdapter.vmnepjlt(listRayksgxt);
                    } else {
                        ((dnqpsglx) sRRankingListFragment.vrahqpbl()).rmdnweqx.setText(sRRankingListFragment.getString(R.string.showroom_text_ranking_title_diamond));
                        if (adhwqgfjVar == null || (listVmkneqpo = adhwqgfjVar.vmkneqpo()) == null) {
                            listVmkneqpo = EmptyList.rayksgxt;
                        }
                        showRoomRankingAdapter.vmnepjlt(listVmkneqpo);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.example.common.basemvvm.cmnpsoju<Pair<Boolean, Boolean>> cmnpsojuVar = ircdkpjt().rmykpgbt;
        ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        cmnpsojuVar.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Pair<? extends Boolean, ? extends Boolean>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ranking.SRRankingListFragment.onViewCreated.3
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
                Pair<? extends Boolean, ? extends Boolean> it = pair;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                boolean zBooleanValue = ((Boolean) it.rayksgxt).booleanValue();
                boolean zBooleanValue2 = ((Boolean) it.ivramyku).booleanValue();
                SRRankingListFragment sRRankingListFragment = SRRankingListFragment.this;
                View view2 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view2, "mBinding.iconSwitchData");
                boolean z = false;
                hnqsgjbt.adhwqgfj(view2, zBooleanValue && zBooleanValue2);
                View view3 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).ikhwpfjl;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view3, "mBinding.onSwitchData");
                hnqsgjbt.adhwqgfj(view3, zBooleanValue && zBooleanValue2);
                TextView textView = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).adhwqgfj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.incomeTitle");
                hnqsgjbt.adhwqgfj(textView, zBooleanValue && zBooleanValue2);
                TextView textView2 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).ivramyku;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView2, "mBinding.incomeContext");
                if (zBooleanValue && zBooleanValue2) {
                    z = true;
                }
                hnqsgjbt.adhwqgfj(textView2, z);
                View view4 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).rmykpgbt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view4, "mBinding.vBg");
                hnqsgjbt.adhwqgfj(view4, zBooleanValue);
                TextView textView3 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).rmdnweqx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView3, "mBinding.titleSwitchData");
                hnqsgjbt.adhwqgfj(textView3, zBooleanValue);
                TextView textView4 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).irdyhqob;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView4, "mBinding.timeContext");
                hnqsgjbt.adhwqgfj(textView4, zBooleanValue);
                TextView textView5 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).cmdkheqj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView5, "mBinding.timeTitle");
                hnqsgjbt.adhwqgfj(textView5, zBooleanValue);
                RecyclerView recyclerView = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).vrmdykex;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(recyclerView, "mBinding.rvRanking");
                hnqsgjbt.adhwqgfj(recyclerView, zBooleanValue);
                View view5 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view5, "mBinding.iconHideRanking");
                hnqsgjbt.adhwqgfj(view5, zBooleanValue);
                View view6 = ((dnqpsglx) sRRankingListFragment.vrahqpbl()).ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view6, "mBinding.iconShowRanking");
                hnqsgjbt.adhwqgfj(view6, !zBooleanValue);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        dnqpsglx dnqpsglxVar = (dnqpsglx) vrahqpbl();
        final int i = 0;
        dnqpsglxVar.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.ranking.vmkneqpo
            public final /* synthetic */ SRRankingListFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        SRRankingListFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt().adhwqgfj(null);
                        break;
                    case 1:
                        SRRankingListFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt().ikhwpfjl(false);
                        break;
                    default:
                        SRRankingListFragment this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt().ikhwpfjl(true);
                        break;
                }
            }
        });
        dnqpsglx dnqpsglxVar2 = (dnqpsglx) vrahqpbl();
        final int i2 = 1;
        dnqpsglxVar2.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.ranking.vmkneqpo
            public final /* synthetic */ SRRankingListFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        SRRankingListFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt().adhwqgfj(null);
                        break;
                    case 1:
                        SRRankingListFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt().ikhwpfjl(false);
                        break;
                    default:
                        SRRankingListFragment this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt().ikhwpfjl(true);
                        break;
                }
            }
        });
        dnqpsglx dnqpsglxVar3 = (dnqpsglx) vrahqpbl();
        final int i3 = 2;
        dnqpsglxVar3.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.fragment.ranking.vmkneqpo
            public final /* synthetic */ SRRankingListFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        SRRankingListFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt().adhwqgfj(null);
                        break;
                    case 1:
                        SRRankingListFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt().ikhwpfjl(false);
                        break;
                    default:
                        SRRankingListFragment this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ircdkpjt().ikhwpfjl(true);
                        break;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        dnqpsglx dnqpsglxVar = (dnqpsglx) vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = dnqpsglxVar.vrmdykex;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.vrmdykex);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}