package com.showroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.EnterShowRoomUtils;
import com.showroom.bean.MainSRRecommendListData;
import com.showroom.ui.adapter.home.SRLiveRoomNoStateAdapter;
import com.showroom.ui.viewmodel.home.SRRecommendViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.idwesgbx;
import dykhpgtu.rhneqgoj;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRRecommendFragment extends BaseFragment<idwesgbx> {
    public rhneqgoj cmdkheqj;
    public final String ikhwpfjl = "banner_fragment";
    public final SRLiveRoomNoStateAdapter vrmdykex = new SRLiveRoomNoStateAdapter();
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRRecommendViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.home.SRRecommendFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.home.SRRecommendFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final LinkedHashMap rmdnweqx = new LinkedHashMap();

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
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
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return idwesgbx.vmkneqpo(layoutInflater);
    }

    public final SRRecommendViewModel ircdkpjt() {
        return (SRRecommendViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().ikhwpfjl();
        ircdkpjt().adhwqgfj(0);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        LinearLayout linearLayout;
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        LinkedHashMap linkedHashMap = this.rmdnweqx;
        for (ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener : linkedHashMap.values()) {
            rhneqgoj rhneqgojVar = this.cmdkheqj;
            if (rhneqgojVar != null && (linearLayout = rhneqgojVar.cmnpsoju) != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        }
        linkedHashMap.clear();
        Iterable<Fragment> iterableIvramyku = getChildFragmentManager().ameqpsol.ivramyku();
        cdhnwfbx.ivramyku(iterableIvramyku, "childFragmentManager.fragments");
        for (Fragment fragment : iterableIvramyku) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
            vmkneqpoVar.rachnptu(fragment);
            vmkneqpoVar.vrdkhpbx();
        }
        this.cmdkheqj = null;
        ircdkpjt().ikhwpfjl.ihpsofjb((Object) null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().cmnpsoju.idwesgbx = new cmnpsoju(this);
        idwesgbx idwesgbxVarVrahqpbl = vrahqpbl();
        idwesgbxVarVrahqpbl.cmnpsoju.rmkwqpsb(new cmnpsoju(this));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        SRRecommendFragment sRRecommendFragment;
        LinearLayout linearLayout;
        SRLiveRoomNoStateAdapter sRLiveRoomNoStateAdapter = this.vrmdykex;
        sRLiveRoomNoStateAdapter.neqsfblt();
        if (this.cmdkheqj == null) {
            LinearLayout linearLayoutInflate = LayoutInflater.from(requireContext()).inflate(R.layout.view_sr_home_recommend_list_head, (ViewGroup) null, false);
            int i = R.id.container_banner;
            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.container_banner, linearLayoutInflate);
            if (frameLayoutIcdkqoxt != null) {
                i = R.id.container_filter;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.container_filter, linearLayoutInflate) != null) {
                    this.cmdkheqj = new rhneqgoj(linearLayoutInflate, frameLayoutIcdkqoxt);
                    int id = frameLayoutIcdkqoxt.getId();
                    SRTopBannerFragment sRTopBannerFragment = new SRTopBannerFragment();
                    rhneqgoj rhneqgojVar = this.cmdkheqj;
                    View view = (rhneqgojVar == null || (linearLayout = rhneqgojVar.cmnpsoju) == null) ? null : (FrameLayout) linearLayout.findViewById(id);
                    if (view == null) {
                        rayksgxt.ivhgbltu(id, "容器View不存在，ID: ", "FragmentError");
                        sRRecommendFragment = this;
                    } else {
                        LinkedHashMap linkedHashMap = this.rmdnweqx;
                        String str = this.ikhwpfjl;
                        if (linkedHashMap.get(str) == null) {
                            sRRecommendFragment = this;
                            linkedHashMap.put(str, new ameqpsol(view, sRRecommendFragment, str, id, sRTopBannerFragment));
                        } else {
                            sRRecommendFragment = this;
                        }
                        view.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) linkedHashMap.get(str));
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
        }
        sRRecommendFragment = this;
        rhneqgoj rhneqgojVar2 = sRRecommendFragment.cmdkheqj;
        sRLiveRoomNoStateAdapter.imynwpfb(rhneqgojVar2 != null ? rhneqgojVar2.cmnpsoju : null);
        sRLiveRoomNoStateAdapter.imykhjxu = new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRRecommendFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                SRCommonRoomInfoBean it = sRCommonRoomInfoBean;
                cdhnwfbx.adhwqgfj(it, "it");
                String id2 = it.getId();
                if (id2 != null) {
                    FragmentManager childFragmentManager = this.rayksgxt.getChildFragmentManager();
                    cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                    EnterShowRoomUtils.vmkneqpo(childFragmentManager, id2, Boolean.FALSE, null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        idwesgbx idwesgbxVarVrahqpbl = vrahqpbl();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
        RecyclerView recyclerView = idwesgbxVarVrahqpbl.ameqpsol;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(sRLiveRoomNoStateAdapter);
        recyclerView.addItemDecoration(new com.showroom.widgets.cmnpsoju());
        ircdkpjt().ikhwpfjl.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<MainSRRecommendListData, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRRecommendFragment$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MainSRRecommendListData mainSRRecommendListData) {
                MainSRRecommendListData mainSRRecommendListData2 = mainSRRecommendListData;
                SRRecommendFragment sRRecommendFragment2 = this.rayksgxt;
                sRRecommendFragment2.vrahqpbl().cmnpsoju.ihpsofjb(true);
                sRRecommendFragment2.vrahqpbl().cmnpsoju.irdyhqob();
                if (mainSRRecommendListData2 != null) {
                    ConstraintLayout constraintLayout = sRRecommendFragment2.vrahqpbl().rayksgxt.cmnpsoju;
                    cdhnwfbx.ivramyku(constraintLayout, "mBinding.viewEmpty.root");
                    SRLiveRoomNoStateAdapter sRLiveRoomNoStateAdapter2 = sRRecommendFragment2.vrmdykex;
                    hnqsgjbt.adhwqgfj(constraintLayout, ((com.chad.library.adapter.base.vmkneqpo) sRLiveRoomNoStateAdapter2).neqsfblt.isEmpty() && (mainSRRecommendListData2.getList() == null || mainSRRecommendListData2.getList().isEmpty()));
                    boolean hasNext = mainSRRecommendListData2.getHasNext();
                    if (sRLiveRoomNoStateAdapter2.idynwqps != hasNext) {
                        sRLiveRoomNoStateAdapter2.idynwqps = hasNext;
                    }
                    if (mainSRRecommendListData2.isRefresh()) {
                        sRLiveRoomNoStateAdapter2.vmnepjlt(mainSRRecommendListData2.getList());
                    } else {
                        Collection list = mainSRRecommendListData2.getList();
                        if (list != null) {
                            sRLiveRoomNoStateAdapter2.ameqpsol(list);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}