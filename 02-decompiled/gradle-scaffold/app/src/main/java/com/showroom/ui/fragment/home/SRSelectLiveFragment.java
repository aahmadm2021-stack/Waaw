package com.showroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.EnterShowRoomUtils;
import com.showroom.ui.adapter.home.SRLiveRoomStateAdapter;
import com.showroom.ui.viewmodel.home.SRSelectLiveViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.idywqpfx;
import dykhpgtu.ivknsgbu;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;

public final class SRSelectLiveFragment extends BaseFragment<idywqpfx> {
    public SRSelectLiveViewModel ikhwpfjl;
    public final SRLiveRoomStateAdapter vrmdykex = new SRLiveRoomStateAdapter();
    public String irdyhqob = "";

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
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_select_live_room, (ViewGroup) null, false);
        int i = R.id.liveRoom;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.liveRoom, linearLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.viewEmpty;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewEmpty, linearLayoutInflate);
            if (viewIcdkqoxt != null) {
                return new idywqpfx(linearLayoutInflate, recyclerViewIcdkqoxt, ivknsgbu.vmkneqpo(viewIcdkqoxt));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
        SRSelectLiveViewModel sRSelectLiveViewModelVmkneqpo = new icmykgfx(fragmentActivityRequireActivity).vmkneqpo(SRSelectLiveViewModel.class);
        this.ikhwpfjl = sRSelectLiveViewModelVmkneqpo;
        sRSelectLiveViewModelVmkneqpo.rayksgxt(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        SRSelectLiveViewModel sRSelectLiveViewModel = this.ikhwpfjl;
        if (sRSelectLiveViewModel != null) {
            sRSelectLiveViewModel.ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends SRCommonRoomInfoBean>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRSelectLiveFragment.setLiveDataObserve.1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(List<? extends SRCommonRoomInfoBean> list) {
                    List<? extends SRCommonRoomInfoBean> list2 = list;
                    SRSelectLiveFragment sRSelectLiveFragment = SRSelectLiveFragment.this;
                    ConstraintLayout constraintLayout = sRSelectLiveFragment.vrahqpbl().ameqpsol.cmnpsoju;
                    cdhnwfbx.ivramyku(constraintLayout, "mBinding.viewEmpty.root");
                    boolean z = false;
                    if (list2 != null && list2.size() == 0) {
                        z = true;
                    }
                    hnqsgjbt.adhwqgfj(constraintLayout, z);
                    sRSelectLiveFragment.vrmdykex.vmnepjlt(list2);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        } else {
            cdhnwfbx.vrdkhpbx("mViewModel");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.showroom.ui.fragment.home.SRSelectLiveFragment$initListener$1, kotlin.jvm.internal.Lambda] */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        this.vrmdykex.idynwqps = new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.home.SRSelectLiveFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                String id;
                String string;
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRCommonRoomInfoBean;
                if (sRCommonRoomInfoBean2 != null && (id = sRCommonRoomInfoBean2.getId()) != null && (string = id.toString()) != null) {
                    FragmentManager childFragmentManager = this.rayksgxt.getChildFragmentManager();
                    cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                    EnterShowRoomUtils.vmkneqpo(childFragmentManager, string, Boolean.FALSE, null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        idywqpfx idywqpfxVarVrahqpbl = vrahqpbl();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
        RecyclerView recyclerView = idywqpfxVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(this.vrmdykex);
        recyclerView.addItemDecoration(new com.showroom.widgets.cmnpsoju());
    }
}