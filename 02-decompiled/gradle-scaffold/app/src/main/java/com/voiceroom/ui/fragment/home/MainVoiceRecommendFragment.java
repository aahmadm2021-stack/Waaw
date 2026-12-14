package com.voiceroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.net.retrofit.bean.MainVoiceRoomRecommendListBeanV2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.irdyhqob;
import com.voiceroom.ui.adapter.MainVoiceRecommendListAdapter;
import com.voiceroom.ui.fragment.mainlist.MainVoiceRoomFilterFragment;
import com.voiceroom.ui.fragment.mainlist.MainVoiceRoomRankingEnterFragment;
import com.voiceroom.ui.fragment.mainlist.MainVoiceRoomTopBannerFragment;
import com.voiceroom.ui.viewmodel.MainVoiceRecommendViewModel;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.vryhnwqf;
import rykwsojt.vcyhnsft;

public final class MainVoiceRecommendFragment extends BaseFragment<vcyhnsft> {
    public akeqsjxt.ameqpsol rmykpgbt;
    public final String ikhwpfjl = "banner_fragment";
    public final String vrmdykex = "ranking_fragment";
    public final String irdyhqob = "filter_fragment";
    public final MainVoiceRecommendListAdapter cmdkheqj = new MainVoiceRecommendListAdapter();
    public final ViewModelLazy rmdnweqx = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MainVoiceRecommendViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceRecommendFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceRecommendFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final LinkedHashMap ihpsofjb = new LinkedHashMap();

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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_main_recommend_list_v2, (ViewGroup) null, false);
        int i = R.id.refresh_view;
        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.refresh_view, linearLayoutInflate);
        if (smartRefreshLayoutIcdkqoxt != null) {
            i = R.id.rv_recommend_voice_room;
            RecyclerView recyclerViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.rv_recommend_voice_room, linearLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                return new vcyhnsft(linearLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt(int i, String str, BaseFragment baseFragment) {
        String str2;
        LinearLayout linearLayout;
        akeqsjxt.ameqpsol ameqpsolVar = this.rmykpgbt;
        FrameLayout frameLayoutFindViewById = (ameqpsolVar == null || (linearLayout = ameqpsolVar.cmnpsoju) == null) ? null : linearLayout.findViewById(i);
        if (frameLayoutFindViewById == null) {
            acdywgoj.rayksgxt.ivhgbltu(i, "容器View不存在，ID: ", "FragmentError");
            return;
        }
        LinkedHashMap linkedHashMap = this.ihpsofjb;
        if (linkedHashMap.get(str) == null) {
            str2 = str;
            linkedHashMap.put(str2, new ivramyku(frameLayoutFindViewById, this, str2, i, baseFragment));
        } else {
            str2 = str;
        }
        frameLayoutFindViewById.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) linkedHashMap.get(str2));
    }

    public final MainVoiceRecommendViewModel irmysgfb() {
        return (MainVoiceRecommendViewModel) this.rmdnweqx.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        MainVoiceRecommendViewModel mainVoiceRecommendViewModelIrmysgfb = irmysgfb();
        mainVoiceRecommendViewModelIrmysgfb.rmdnweqx();
        mainVoiceRecommendViewModelIrmysgfb.ikhwpfjl();
        mainVoiceRecommendViewModelIrmysgfb.adhwqgfj();
        mainVoiceRecommendViewModelIrmysgfb.ivramyku();
        mainVoiceRecommendViewModelIrmysgfb.cmdkheqj();
        mainVoiceRecommendViewModelIrmysgfb.vrmdykex();
        mainVoiceRecommendViewModelIrmysgfb.ihpsofjb(true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        LinearLayout linearLayout;
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        LinkedHashMap linkedHashMap = this.ihpsofjb;
        for (ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener : linkedHashMap.values()) {
            akeqsjxt.ameqpsol ameqpsolVar = this.rmykpgbt;
            if (ameqpsolVar != null && (linearLayout = ameqpsolVar.cmnpsoju) != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        }
        linkedHashMap.clear();
        Iterable<Fragment> iterableIvramyku = getChildFragmentManager().ameqpsol.ivramyku();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterableIvramyku, "childFragmentManager.fragments");
        for (Fragment fragment : iterableIvramyku) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
            vmkneqpoVar.rachnptu(fragment);
            vmkneqpoVar.vrdkhpbx();
        }
        this.rmykpgbt = null;
        irmysgfb().irdyhqob.ihpsofjb((Object) null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        irmysgfb().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<irdyhqob, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceRecommendFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irdyhqob irdyhqobVar) {
                irdyhqob irdyhqobVar2 = irdyhqobVar;
                MainVoiceRecommendFragment mainVoiceRecommendFragment = MainVoiceRecommendFragment.this;
                mainVoiceRecommendFragment.vrahqpbl().cmnpsoju.ihpsofjb(true);
                mainVoiceRecommendFragment.vrahqpbl().cmnpsoju.irdyhqob();
                if (irdyhqobVar2 != null) {
                    SmartRefreshLayout smartRefreshLayout = mainVoiceRecommendFragment.vrahqpbl().cmnpsoju;
                    boolean z = irdyhqobVar2.cmnpsoju;
                    smartRefreshLayout.myweqsfj(z);
                    MainVoiceRecommendListAdapter mainVoiceRecommendListAdapter = mainVoiceRecommendFragment.cmdkheqj;
                    if (mainVoiceRecommendListAdapter.idynwqps != z) {
                        mainVoiceRecommendListAdapter.idynwqps = z;
                    }
                    boolean z2 = irdyhqobVar2.ameqpsol;
                    Collection collection = irdyhqobVar2.vmkneqpo;
                    if (z2) {
                        mainVoiceRecommendListAdapter.vmnepjlt(collection);
                    } else if (collection != null) {
                        mainVoiceRecommendListAdapter.ameqpsol(collection);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MainVoiceRecommendViewModel mainVoiceRecommendViewModelIrmysgfb = irmysgfb();
        mainVoiceRecommendViewModelIrmysgfb.myweqsfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceRecommendFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                ((Number) num).intValue();
                MainVoiceRecommendFragment mainVoiceRecommendFragment = MainVoiceRecommendFragment.this;
                vcyhnsft vcyhnsftVarVrahqpbl = mainVoiceRecommendFragment.vrahqpbl();
                GridLayoutManager gridLayoutManager = new GridLayoutManager(mainVoiceRecommendFragment.requireContext(), 2);
                gridLayoutManager.setSpanSizeLookup(new adhwqgfj(mainVoiceRecommendFragment));
                vcyhnsftVarVrahqpbl.ameqpsol.setLayoutManager(gridLayoutManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rmykpgbt<vryhnwqf, kotlin.cdhnwfbx> rmykpgbtVar = new rmykpgbt<vryhnwqf, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceRecommendFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vryhnwqf vryhnwqfVar) {
                vryhnwqf bean = vryhnwqfVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bean, "bean");
                String strCmnpsoju = bean.cmnpsoju();
                if (strCmnpsoju != null) {
                    FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, strCmnpsoju, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        MainVoiceRecommendListAdapter mainVoiceRecommendListAdapter = this.cmdkheqj;
        mainVoiceRecommendListAdapter.imykhjxu = rmykpgbtVar;
        mainVoiceRecommendListAdapter.irneqjbt = new rmykpgbt<MainVoiceRoomRecommendListBeanV2.RecommendRoomVO, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceRecommendFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MainVoiceRoomRecommendListBeanV2.RecommendRoomVO recommendRoomVO) {
                MainVoiceRoomRecommendListBeanV2.RecommendRoomVO bean = recommendRoomVO;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bean, "bean");
                String id = bean.getId();
                if (id != null) {
                    FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, id, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        vrahqpbl().cmnpsoju.idwesgbx = new rayksgxt(this);
        vcyhnsft vcyhnsftVarVrahqpbl = vrahqpbl();
        vcyhnsftVarVrahqpbl.cmnpsoju.rmkwqpsb(new rayksgxt(this));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        MainVoiceRecommendListAdapter mainVoiceRecommendListAdapter = this.cmdkheqj;
        mainVoiceRecommendListAdapter.neqsfblt();
        if (this.rmykpgbt == null) {
            LinearLayout linearLayoutInflate = LayoutInflater.from(requireContext()).inflate(R.layout.voiceroom_main_recommend_list_v2_head, (ViewGroup) null, false);
            int i = R.id.container_banner;
            FrameLayout frameLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.container_banner, linearLayoutInflate);
            if (frameLayoutIcdkqoxt != null) {
                i = R.id.container_filter;
                FrameLayout frameLayoutIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.container_filter, linearLayoutInflate);
                if (frameLayoutIcdkqoxt2 != null) {
                    i = R.id.container_ranking;
                    FrameLayout frameLayoutIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.container_ranking, linearLayoutInflate);
                    if (frameLayoutIcdkqoxt3 != null) {
                        this.rmykpgbt = new akeqsjxt.ameqpsol(linearLayoutInflate, frameLayoutIcdkqoxt, frameLayoutIcdkqoxt2, frameLayoutIcdkqoxt3);
                        ircdkpjt(frameLayoutIcdkqoxt.getId(), this.ikhwpfjl, new MainVoiceRoomTopBannerFragment());
                        akeqsjxt.ameqpsol ameqpsolVar = this.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(ameqpsolVar);
                        ircdkpjt(ameqpsolVar.rayksgxt.getId(), this.vrmdykex, new MainVoiceRoomRankingEnterFragment());
                        akeqsjxt.ameqpsol ameqpsolVar2 = this.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(ameqpsolVar2);
                        ircdkpjt(ameqpsolVar2.ameqpsol.getId(), this.irdyhqob, new MainVoiceRoomFilterFragment());
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
        }
        akeqsjxt.ameqpsol ameqpsolVar3 = this.rmykpgbt;
        mainVoiceRecommendListAdapter.imynwpfb(ameqpsolVar3 != null ? ameqpsolVar3.cmnpsoju : null);
        vcyhnsft vcyhnsftVarVrahqpbl = vrahqpbl();
        vcyhnsft vcyhnsftVarVrahqpbl2 = vrahqpbl();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
        gridLayoutManager.setSpanSizeLookup(new adhwqgfj(this));
        vcyhnsftVarVrahqpbl2.ameqpsol.setLayoutManager(gridLayoutManager);
        rdynqpgu.adhwqgfj adhwqgfjVar = new rdynqpgu.adhwqgfj();
        RecyclerView recyclerView = vcyhnsftVarVrahqpbl.ameqpsol;
        recyclerView.addItemDecoration(adhwqgfjVar);
        recyclerView.setAdapter(mainVoiceRecommendListAdapter);
    }
}