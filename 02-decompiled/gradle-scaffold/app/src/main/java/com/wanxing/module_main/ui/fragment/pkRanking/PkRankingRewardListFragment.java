package com.wanxing.module_main.ui.fragment.pkRanking;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.adapter.pkRanking.PkRewardFactory$PkRewardBean;
import com.wanxing.module_main.ui.viewmodel.pkRanking.PkRankingViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import vadyqpsf.idynwqps;

public final class PkRankingRewardListFragment extends BaseFragment<idynwqps> {
    public boolean cmdkheqj;
    public LinearLayoutManager irdyhqob;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(PkRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingRewardListFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingRewardListFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final com.wanxing.module_main.ui.adapter.pkRanking.vmkneqpo vrmdykex = new com.wanxing.module_main.ui.adapter.pkRanking.vmkneqpo();

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo extends RecyclerView.SimpleOnItemTouchListener {
        public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
            cdhnwfbx.adhwqgfj(rv, "rv");
            cdhnwfbx.adhwqgfj(e, "e");
            return true;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_pk_ranking_reward_list, (ViewGroup) null, false);
        int i = R.id.onNext;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.onNext, linearLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.onPrevious;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.onPrevious, linearLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.rv_pk_ranking_list_reward_list;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_pk_ranking_list_reward_list, linearLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    return new idynwqps(linearLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final PkRankingViewModel ircdkpjt() {
        return (PkRankingViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ircdkpjt().cmdkheqj.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<ArrayList<ArrayList<PkRewardFactory$PkRewardBean>>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingRewardListFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ArrayList<ArrayList<PkRewardFactory$PkRewardBean>> arrayList) {
                ArrayList<ArrayList<PkRewardFactory$PkRewardBean>> arrayList2 = arrayList;
                PkRankingRewardListFragment pkRankingRewardListFragment = PkRankingRewardListFragment.this;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    LinearLayout linearLayout = pkRankingRewardListFragment.vrahqpbl().vmkneqpo;
                    cdhnwfbx.ivramyku(linearLayout, "mBinding.root");
                    hnqsgjbt.adhwqgfj(linearLayout, false);
                } else {
                    LinearLayout linearLayout2 = pkRankingRewardListFragment.vrahqpbl().vmkneqpo;
                    cdhnwfbx.ivramyku(linearLayout2, "mBinding.root");
                    hnqsgjbt.adhwqgfj(linearLayout2, true);
                    com.wanxing.module_main.ui.adapter.pkRanking.vmkneqpo vmkneqpoVar = pkRankingRewardListFragment.vrmdykex;
                    vmkneqpoVar.getClass();
                    vmkneqpoVar.rayksgxt = arrayList2;
                    vmkneqpoVar.notifyDataSetChanged();
                    pkRankingRewardListFragment.cmdkheqj = false;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmdnweqx.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.pkRanking.PkRankingRewardListFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer currentPageIndex = num;
                PkRankingRewardListFragment pkRankingRewardListFragment = PkRankingRewardListFragment.this;
                if (pkRankingRewardListFragment.cmdkheqj) {
                    com.wanxing.module_main.ui.fragment.pkRanking.cmnpsoju cmnpsojuVar = new com.wanxing.module_main.ui.fragment.pkRanking.cmnpsoju(pkRankingRewardListFragment.requireContext());
                    cdhnwfbx.ivramyku(currentPageIndex, "currentPageIndex");
                    cmnpsojuVar.setTargetPosition(currentPageIndex.intValue());
                    LinearLayoutManager linearLayoutManager = pkRankingRewardListFragment.irdyhqob;
                    if (linearLayoutManager != null) {
                        linearLayoutManager.startSmoothScroll(cmnpsojuVar);
                    }
                } else {
                    idynwqps idynwqpsVarVrahqpbl = pkRankingRewardListFragment.vrahqpbl();
                    cdhnwfbx.ivramyku(currentPageIndex, "currentPageIndex");
                    idynwqpsVarVrahqpbl.rayksgxt.scrollToPosition(currentPageIndex.intValue());
                }
                pkRankingRewardListFragment.cmdkheqj = false;
                boolean z = pkRankingRewardListFragment.ircdkpjt().irdyhqob() > 0;
                PkRankingViewModel pkRankingViewModelIrcdkpjt = pkRankingRewardListFragment.ircdkpjt();
                int iIrdyhqob = pkRankingViewModelIrcdkpjt.irdyhqob();
                ArrayList arrayList = (ArrayList) pkRankingViewModelIrcdkpjt.cmdkheqj.rayksgxt();
                boolean z2 = iIrdyhqob < (arrayList != null ? rachnptu.ivramyku(arrayList) : 0);
                pkRankingRewardListFragment.vrahqpbl().ameqpsol.setEnabled(z);
                pkRankingRewardListFragment.vrahqpbl().cmnpsoju.setEnabled(z2);
                pkRankingRewardListFragment.vrahqpbl().ameqpsol.setAlpha(z ? 1.0f : 0.4f);
                pkRankingRewardListFragment.vrahqpbl().cmnpsoju.setAlpha(z2 ? 1.0f : 0.4f);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        idynwqps idynwqpsVarVrahqpbl = vrahqpbl();
        final int i = 0;
        idynwqpsVarVrahqpbl.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.pkRanking.vmkneqpo
            public final /* synthetic */ PkRankingRewardListFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        PkRankingRewardListFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.cmdkheqj = this$0.ircdkpjt().irdyhqob() > 0;
                        PkRankingViewModel pkRankingViewModelIrcdkpjt = this$0.ircdkpjt();
                        int iIrdyhqob = pkRankingViewModelIrcdkpjt.irdyhqob();
                        if (iIrdyhqob > 0) {
                            pkRankingViewModelIrcdkpjt.rmdnweqx.ihpsofjb(Integer.valueOf(iIrdyhqob - 1));
                        }
                        break;
                    default:
                        PkRankingRewardListFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        PkRankingViewModel pkRankingViewModelIrcdkpjt2 = this$1.ircdkpjt();
                        int iIrdyhqob2 = pkRankingViewModelIrcdkpjt2.irdyhqob();
                        ArrayList arrayList = (ArrayList) pkRankingViewModelIrcdkpjt2.cmdkheqj.rayksgxt();
                        this$1.cmdkheqj = iIrdyhqob2 < (arrayList != null ? rachnptu.ivramyku(arrayList) : 0);
                        PkRankingViewModel pkRankingViewModelIrcdkpjt3 = this$1.ircdkpjt();
                        int iIrdyhqob3 = pkRankingViewModelIrcdkpjt3.irdyhqob();
                        ArrayList arrayList2 = (ArrayList) pkRankingViewModelIrcdkpjt3.cmdkheqj.rayksgxt();
                        if (iIrdyhqob3 < (arrayList2 != null ? rachnptu.ivramyku(arrayList2) : 0)) {
                            pkRankingViewModelIrcdkpjt3.rmdnweqx.ihpsofjb(Integer.valueOf(iIrdyhqob3 + 1));
                        }
                        break;
                }
            }
        });
        idynwqps idynwqpsVarVrahqpbl2 = vrahqpbl();
        final int i2 = 1;
        idynwqpsVarVrahqpbl2.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.pkRanking.vmkneqpo
            public final /* synthetic */ PkRankingRewardListFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        PkRankingRewardListFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.cmdkheqj = this$0.ircdkpjt().irdyhqob() > 0;
                        PkRankingViewModel pkRankingViewModelIrcdkpjt = this$0.ircdkpjt();
                        int iIrdyhqob = pkRankingViewModelIrcdkpjt.irdyhqob();
                        if (iIrdyhqob > 0) {
                            pkRankingViewModelIrcdkpjt.rmdnweqx.ihpsofjb(Integer.valueOf(iIrdyhqob - 1));
                        }
                        break;
                    default:
                        PkRankingRewardListFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        PkRankingViewModel pkRankingViewModelIrcdkpjt2 = this$1.ircdkpjt();
                        int iIrdyhqob2 = pkRankingViewModelIrcdkpjt2.irdyhqob();
                        ArrayList arrayList = (ArrayList) pkRankingViewModelIrcdkpjt2.cmdkheqj.rayksgxt();
                        this$1.cmdkheqj = iIrdyhqob2 < (arrayList != null ? rachnptu.ivramyku(arrayList) : 0);
                        PkRankingViewModel pkRankingViewModelIrcdkpjt3 = this$1.ircdkpjt();
                        int iIrdyhqob3 = pkRankingViewModelIrcdkpjt3.irdyhqob();
                        ArrayList arrayList2 = (ArrayList) pkRankingViewModelIrcdkpjt3.cmdkheqj.rayksgxt();
                        if (iIrdyhqob3 < (arrayList2 != null ? rachnptu.ivramyku(arrayList2) : 0)) {
                            pkRankingViewModelIrcdkpjt3.rmdnweqx.ihpsofjb(Integer.valueOf(iIrdyhqob3 + 1));
                        }
                        break;
                }
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        this.irdyhqob = new LinearLayoutManager(requireContext(), 0, false);
        vrahqpbl().rayksgxt.setLayoutManager(this.irdyhqob);
        vrahqpbl().rayksgxt.setAdapter(this.vrmdykex);
        vrahqpbl().rayksgxt.setOverScrollMode(2);
        vrahqpbl().rayksgxt.setNestedScrollingEnabled(false);
        idynwqps idynwqpsVarVrahqpbl = vrahqpbl();
        idynwqpsVarVrahqpbl.rayksgxt.addOnItemTouchListener(new vmkneqpo());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}