package com.voiceroom.ui.fragment.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.hnqsgjbt;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.search.VoiceSelectRoomAdapter;
import com.voiceroom.ui.viewmodel.SearchVoiceRoomViewModel;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dkhefjbx;
import rykwsojt.acpsgofl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class SearchVoiceRoomListFragment extends BaseFragment<acpsgofl> {
    public final VoiceSelectRoomAdapter ikhwpfjl = new VoiceSelectRoomAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SearchVoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceRoomListFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceRoomListFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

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
        return acpsgofl.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        ((SearchVoiceRoomViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<List<? extends dkhefjbx>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceRoomListFragment.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends dkhefjbx> list) {
                List<? extends dkhefjbx> list2 = list;
                SearchVoiceRoomListFragment searchVoiceRoomListFragment = SearchVoiceRoomListFragment.this;
                ConstraintLayout constraintLayout = searchVoiceRoomListFragment.vrahqpbl().ameqpsol.cmnpsoju;
                cdhnwfbx.ivramyku(constraintLayout, "mBinding.viewEmpty.root");
                boolean z = false;
                if (list2 != null && list2.size() == 0) {
                    z = true;
                }
                hnqsgjbt.adhwqgfj(constraintLayout, z);
                searchVoiceRoomListFragment.ikhwpfjl.vmnepjlt(list2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        this.ikhwpfjl.iramdesf = new rmykpgbt<dkhefjbx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceRoomListFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dkhefjbx dkhefjbxVar) {
                String strCmnpsoju;
                dkhefjbx dkhefjbxVar2 = dkhefjbxVar;
                if (dkhefjbxVar2 != null && (strCmnpsoju = dkhefjbxVar2.cmnpsoju()) != null) {
                    FragmentManager childFragmentManager = this.rayksgxt.getChildFragmentManager();
                    cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                    EnterVoiceRoomUtils.cmnpsoju(childFragmentManager, strCmnpsoju, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        acpsgofl acpsgoflVarVrahqpbl = vrahqpbl();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
        RecyclerView recyclerView = acpsgoflVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.addItemDecoration(new rdynqpgu.adhwqgfj());
        recyclerView.setAdapter(this.ikhwpfjl);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}