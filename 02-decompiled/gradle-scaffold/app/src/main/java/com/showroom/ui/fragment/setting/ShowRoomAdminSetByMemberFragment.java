package com.showroom.ui.fragment.setting;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.irdyhqob;
import com.showroom.ui.adapter.setting.ShowRoomAdminSetByMemberAdapter;
import com.showroom.ui.viewmodel.setting.ShowRoomAdminSetViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.irayejlu;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dnwesjlx;
import ryheqgbt.vrmdykex;

public final class ShowRoomAdminSetByMemberFragment extends BaseFragment<irayejlu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomAdminSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.setting.ShowRoomAdminSetByMemberFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.setting.ShowRoomAdminSetByMemberFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ShowRoomAdminSetByMemberAdapter vrmdykex = new ShowRoomAdminSetByMemberAdapter();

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
        return irayejlu.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((ShowRoomAdminSetViewModel) this.ikhwpfjl.getValue()).vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<dnwesjlx<vrmdykex.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.setting.ShowRoomAdminSetByMemberFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<vrmdykex.vmkneqpo> dnwesjlxVar) {
                dnwesjlx<vrmdykex.vmkneqpo> dnwesjlxVar2 = dnwesjlxVar;
                ShowRoomAdminSetByMemberFragment showRoomAdminSetByMemberFragment = ShowRoomAdminSetByMemberFragment.this;
                if (dnwesjlxVar2 != null) {
                    boolean z = dnwesjlxVar2.ameqpsol;
                    ShowRoomAdminSetByMemberAdapter showRoomAdminSetByMemberAdapter = showRoomAdminSetByMemberFragment.vrmdykex;
                    if (z) {
                        showRoomAdminSetByMemberAdapter.vmnepjlt(dnwesjlxVar2.cmnpsoju);
                    } else {
                        showRoomAdminSetByMemberAdapter.ameqpsol(dnwesjlxVar2.cmnpsoju);
                    }
                    hnqsgjbt.adhwqgfj(showRoomAdminSetByMemberFragment.vrahqpbl().rayksgxt.cmnpsoju, dnwesjlxVar2.vmkneqpo.isEmpty());
                }
                showRoomAdminSetByMemberFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                showRoomAdminSetByMemberFragment.vrahqpbl().ameqpsol.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().ameqpsol.idwesgbx = new cmnpsoju(this);
        irayejlu irayejluVarVrahqpbl = vrahqpbl();
        irayejluVarVrahqpbl.ameqpsol.rmkwqpsb(new cmnpsoju(this));
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).rmdnweqx = new cmnpsoju(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        irayejlu irayejluVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = irayejluVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(linearLayoutManager);
        int color = Color.parseColor("#0DFFFFFF");
        irdyhqob.vmkneqpo vmkneqpoVar = irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        int iVmkneqpo = irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 8.0f);
        Context contextRequireContext2 = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
        int iVmkneqpo2 = irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext2, 1.0f);
        int color2 = Color.parseColor("#1AFFFFFF");
        Context contextRequireContext3 = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext3, "requireContext()");
        recyclerView.addItemDecoration(new irayqsjb.vmkneqpo(color, iVmkneqpo, iVmkneqpo2, color2, irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext3, 16.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        recyclerView.setAdapter(this.vrmdykex);
        vrahqpbl().ameqpsol.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}