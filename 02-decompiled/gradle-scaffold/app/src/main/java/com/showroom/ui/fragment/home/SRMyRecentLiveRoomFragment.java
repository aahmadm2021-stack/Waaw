package com.showroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.EnterShowRoomUtils;
import com.showroom.ui.adapter.home.SRLiveRoomStateAdapter;
import com.showroom.ui.viewmodel.home.SRRecommendViewModel;
import com.showroom.ui.viewmodel.home.SRStartLiveViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.idwesgbx;
import dykhpgtu.vmdynsjx;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;
import rcmqpgjt.dnwesjlx;

public final class SRMyRecentLiveRoomFragment extends BaseFragment<idwesgbx> {
    public vmdynsjx cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public final SRLiveRoomStateAdapter ikhwpfjl = new SRLiveRoomStateAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRRecommendViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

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

    public SRMyRecentLiveRoomFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRStartLiveViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$special$$inlined$viewModels$default$2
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
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return idwesgbx.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((SRRecommendViewModel) this.vrmdykex.getValue()).ivramyku(0);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRRecommendViewModel) this.vrmdykex.getValue()).vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<dnwesjlx<SRCommonRoomInfoBean>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<SRCommonRoomInfoBean> dnwesjlxVar) {
                dnwesjlx<SRCommonRoomInfoBean> dnwesjlxVar2 = dnwesjlxVar;
                SRMyRecentLiveRoomFragment sRMyRecentLiveRoomFragment = SRMyRecentLiveRoomFragment.this;
                if (dnwesjlxVar2 != null) {
                    ConstraintLayout constraintLayout = sRMyRecentLiveRoomFragment.vrahqpbl().rayksgxt.cmnpsoju;
                    cdhnwfbx.ivramyku(constraintLayout, "mBinding.viewEmpty.root");
                    hnqsgjbt.adhwqgfj(constraintLayout, dnwesjlxVar2.vmkneqpo.isEmpty());
                    boolean z = dnwesjlxVar2.rayksgxt;
                    SRLiveRoomStateAdapter sRLiveRoomStateAdapter = sRMyRecentLiveRoomFragment.ikhwpfjl;
                    if (sRLiveRoomStateAdapter.iramdesf != z) {
                        sRLiveRoomStateAdapter.iramdesf = z;
                    }
                    if (dnwesjlxVar2.ameqpsol) {
                        sRLiveRoomStateAdapter.vmnepjlt(dnwesjlxVar2.cmnpsoju);
                    } else {
                        sRLiveRoomStateAdapter.ameqpsol(dnwesjlxVar2.cmnpsoju);
                    }
                }
                sRMyRecentLiveRoomFragment.vrahqpbl().cmnpsoju.ihpsofjb(true);
                sRMyRecentLiveRoomFragment.vrahqpbl().cmnpsoju.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy = this.irdyhqob;
        SRStartLiveViewModel sRStartLiveViewModel = (SRStartLiveViewModel) viewModelLazy.getValue();
        sRStartLiveViewModel.ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                SRMyRecentLiveRoomFragment.this.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRStartLiveViewModel sRStartLiveViewModel2 = (SRStartLiveViewModel) viewModelLazy.getValue();
        sRStartLiveViewModel2.ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<SRStartLiveViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRStartLiveViewModel.vmkneqpo vmkneqpoVar) {
                SRStartLiveViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof SRStartLiveViewModel.vmkneqpo.cmnpsoju;
                SRMyRecentLiveRoomFragment sRMyRecentLiveRoomFragment = SRMyRecentLiveRoomFragment.this;
                if (z) {
                    FragmentManager parentFragmentManager = sRMyRecentLiveRoomFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/recover").navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    DialogFragment dialogFragment = (DialogFragment) objNavigation;
                    Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/recover");
                    if (!parentFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                        dialogFragment.show(parentFragmentManager, "/module_showroom/dialog/recover");
                    }
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.C٠٠٢٧vmkneqpo) {
                    vrmdykex.ihpsofjb("/module_showroom/activity/preview");
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.rayksgxt) {
                    FragmentActivity fragmentActivityRequireActivity = sRMyRecentLiveRoomFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(fragmentActivityRequireActivity, 1);
                    vrmdykexVar.irdyhqob((String) null);
                    vrmdykexVar.adhwqgfj(((SRStartLiveViewModel.vmkneqpo.rayksgxt) it).vmkneqpo);
                    vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                    vrmdykexVar.show();
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.ameqpsol) {
                    ikhwpfjl.cmnpsoju(((SRStartLiveViewModel.vmkneqpo.ameqpsol) it).vmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().cmnpsoju.idwesgbx = new com.showroom.ui.fragment.home.vmkneqpo(this);
        idwesgbx idwesgbxVarVrahqpbl = vrahqpbl();
        idwesgbxVarVrahqpbl.cmnpsoju.rmkwqpsb(new com.showroom.ui.fragment.home.vmkneqpo(this));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$initView$2, kotlin.jvm.internal.Lambda] */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        SRLiveRoomStateAdapter sRLiveRoomStateAdapter = this.ikhwpfjl;
        sRLiveRoomStateAdapter.neqsfblt();
        if (this.cmdkheqj == null) {
            ConstraintLayout constraintLayoutInflate = LayoutInflater.from(requireContext()).inflate(R.layout.view_sr_home_follow_list_head, (ViewGroup) null, false);
            int i = R.id.onClick;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.onClick, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.startBg;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.startBg, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    this.cmdkheqj = new vmdynsjx(constraintLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, 0);
                    hnqsgjbt.ameqpsol(viewIcdkqoxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$getHeadViewBinding$1
                        {
                            super(1);
                        }

                        @Override // irckwqgf.rmykpgbt
                        public final kotlin.cdhnwfbx invoke(View view) {
                            View it = view;
                            cdhnwfbx.adhwqgfj(it, "it");
                            final SRMyRecentLiveRoomFragment sRMyRecentLiveRoomFragment = this.rayksgxt;
                            sRMyRecentLiveRoomFragment.getClass();
                            PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo(sRMyRecentLiveRoomFragment), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$checkPermission$1
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(Boolean bool) {
                                    irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar;
                                    irckwqgf.vmkneqpo vmkneqpoVar2;
                                    if (bool.booleanValue()) {
                                        String str = rcmdsgjl.ameqpsol;
                                        if (str != null && str.length() != 0 && (vmkneqpoVar2 = rcmdsgjl.rayksgxt) != null) {
                                            vmkneqpoVar2.invoke();
                                        }
                                        String str2 = com.showroom.cmnpsoju.ameqpsol;
                                        if (str2 != null && str2.length() != 0 && (vmkneqpoVar = com.showroom.cmnpsoju.rayksgxt) != null) {
                                            vmkneqpoVar.invoke();
                                        }
                                        ((SRStartLiveViewModel) sRMyRecentLiveRoomFragment.irdyhqob.getValue()).vrmdykex();
                                    } else {
                                        ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_chat_call_permission_error));
                                    }
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            });
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
        }
        vmdynsjx vmdynsjxVar = this.cmdkheqj;
        sRLiveRoomStateAdapter.imynwpfb(vmdynsjxVar != null ? vmdynsjxVar.cmnpsoju : null);
        sRLiveRoomStateAdapter.idynwqps = new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRMyRecentLiveRoomFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                String id;
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRCommonRoomInfoBean;
                if (sRCommonRoomInfoBean2 != null && (id = sRCommonRoomInfoBean2.getId()) != null) {
                    FragmentManager childFragmentManager = this.rayksgxt.getChildFragmentManager();
                    cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                    EnterShowRoomUtils.vmkneqpo(childFragmentManager, id, Boolean.FALSE, null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        idwesgbx idwesgbxVarVrahqpbl = vrahqpbl();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
        RecyclerView recyclerView = idwesgbxVarVrahqpbl.ameqpsol;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(sRLiveRoomStateAdapter);
        recyclerView.addItemDecoration(new com.showroom.widgets.cmnpsoju());
    }
}