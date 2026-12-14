package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.net.retrofit.bean.MainVoiceRoomRecommendListBeanV2;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.VoiceRoomHotMendListAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import dykhpgtu.rhneqgoj;
import java.util.Collection;
import rykwsojt.vmyegltu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomHotRoomsFragment extends BaseFragment<vmyegltu> implements VoiceRoomHotMendListAdapter.vmkneqpo {
    public akeqsjxt.rayksgxt cmdkheqj;
    public rhneqgoj irdyhqob;
    public long rmdnweqx;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomHotRoomsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomHotRoomsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final VoiceRoomHotMendListAdapter vrmdykex = new VoiceRoomHotMendListAdapter(this);

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.ui.adapter.VoiceRoomHotMendListAdapter.vmkneqpo
    public final void cmpsfbxt(MainVoiceRoomRecommendListBeanV2.RecommendRoomVO bean) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bean, "bean");
        if (System.currentTimeMillis() - this.rmdnweqx < 500) {
            return;
        }
        this.rmdnweqx = System.currentTimeMillis();
        String id = bean.getId();
        if (id != null) {
            VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ircdkpjt().adhwqgfj.rayksgxt();
            if (id.equals(voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null)) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_you_in_room);
                return;
            }
            FragmentManager parentFragmentManager = getParentFragmentManager();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
            EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, id, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_hot_rooms, (ViewGroup) null, false);
        int i = R.id.hot_list;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.hot_list, linearLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.recycler;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recycler, linearLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                i = R.id.tv_hot_rooms;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_hot_rooms, linearLayoutInflate) != null) {
                    return new vmyegltu(linearLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final VoiceRoomViewModel ircdkpjt() {
        return (VoiceRoomViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().ikhwpfjl(0);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        vrahqpbl().cmnpsoju.getRecycledViewPool().clear();
        vrahqpbl().cmnpsoju.setAdapter((RecyclerView.Adapter) null);
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().ameqpsol.idwesgbx = new ihpsofjb(this);
        vmyegltu vmyegltuVarVrahqpbl = vrahqpbl();
        vmyegltuVarVrahqpbl.ameqpsol.rmkwqpsb(new ihpsofjb(this));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        LinearLayout linearLayoutInflate = getLayoutInflater().inflate(R.layout.voiceroom_fragment_hot_rooms_skeleton, (ViewGroup) null, false);
        if (linearLayoutInflate == null) {
            throw new NullPointerException("rootView");
        }
        this.irdyhqob = new rhneqgoj((ViewGroup) linearLayoutInflate, 3);
        this.cmdkheqj = akeqsjxt.rayksgxt.vmkneqpo(getLayoutInflater().inflate(R.layout.view_empty, (ViewGroup) null, false));
        VoiceRoomHotMendListAdapter voiceRoomHotMendListAdapter = this.vrmdykex;
        voiceRoomHotMendListAdapter.neqsfblt();
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ircdkpjt().adhwqgfj.rayksgxt();
        voiceRoomHotMendListAdapter.imykhjxu = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(voiceRoomHotMendListAdapter);
        rhneqgoj rhneqgojVar = this.irdyhqob;
        if (rhneqgojVar == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mRoomsSkeletonBinding");
            throw null;
        }
        voiceRoomHotMendListAdapter.rkepsjbu(rhneqgojVar.cmnpsoju);
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        recyclerView.addItemDecoration(new rdynqpgu.ikhwpfjl((int) ((12.0f * adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDisplayMetrics().density) + 0.5f), false));
        ircdkpjt().vmnepjlt.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.irdyhqob, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomHotRoomsFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.irdyhqob irdyhqobVar) {
                com.voiceroom.bean.irdyhqob irdyhqobVar2 = irdyhqobVar;
                VoiceRoomHotRoomsFragment voiceRoomHotRoomsFragment = this.rayksgxt;
                if (voiceRoomHotRoomsFragment.vrahqpbl().ameqpsol.mykqpfbt == RefreshState.Refreshing) {
                    voiceRoomHotRoomsFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                }
                if (voiceRoomHotRoomsFragment.vrahqpbl().ameqpsol.mykqpfbt == RefreshState.Loading) {
                    voiceRoomHotRoomsFragment.vrahqpbl().ameqpsol.irdyhqob();
                }
                akeqsjxt.rayksgxt rayksgxtVar = voiceRoomHotRoomsFragment.cmdkheqj;
                if (rayksgxtVar == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mViewEmptyBinding");
                    throw null;
                }
                VoiceRoomHotMendListAdapter voiceRoomHotMendListAdapter2 = voiceRoomHotRoomsFragment.vrmdykex;
                voiceRoomHotMendListAdapter2.rkepsjbu(rayksgxtVar.cmnpsoju);
                if (irdyhqobVar2 != null) {
                    voiceRoomHotRoomsFragment.vrahqpbl().ameqpsol.myweqsfj(irdyhqobVar2.cmnpsoju);
                    boolean z = irdyhqobVar2.ameqpsol;
                    Collection collection = irdyhqobVar2.vmkneqpo;
                    if (z) {
                        voiceRoomHotMendListAdapter2.vmnepjlt(collection);
                    } else if (collection != null) {
                        voiceRoomHotMendListAdapter2.ameqpsol(collection);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}