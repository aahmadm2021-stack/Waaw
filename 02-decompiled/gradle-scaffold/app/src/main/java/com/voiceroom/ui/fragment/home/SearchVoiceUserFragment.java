package com.voiceroom.ui.fragment.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.hnqsgjbt;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.search.SelectUserAdapter;
import com.voiceroom.ui.viewmodel.SearchVoiceRoomViewModel;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.cmywepol;
import rykwsojt.acpsgofl;

public final class SearchVoiceUserFragment extends BaseFragment<acpsgofl> {
    public final SelectUserAdapter ikhwpfjl = new SelectUserAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SearchVoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceUserFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceUserFragment$special$$inlined$activityViewModels$default$2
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
        ((SearchVoiceRoomViewModel) this.vrmdykex.getValue()).adhwqgfj.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<List<? extends cmywepol>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceUserFragment.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends cmywepol> list) {
                List<? extends cmywepol> list2 = list;
                SearchVoiceUserFragment searchVoiceUserFragment = SearchVoiceUserFragment.this;
                ConstraintLayout constraintLayout = searchVoiceUserFragment.vrahqpbl().ameqpsol.cmnpsoju;
                cdhnwfbx.ivramyku(constraintLayout, "mBinding.viewEmpty.root");
                boolean z = false;
                if (list2 != null && list2.size() == 0) {
                    z = true;
                }
                hnqsgjbt.adhwqgfj(constraintLayout, z);
                searchVoiceUserFragment.ikhwpfjl.vmnepjlt(list2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        this.ikhwpfjl.iramdesf = new rmykpgbt<cmywepol, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.SearchVoiceUserFragment$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmywepol cmywepolVar) {
                String strIrdyhqob;
                cmywepol cmywepolVar2 = cmywepolVar;
                if (cmywepolVar2 != null && (strIrdyhqob = cmywepolVar2.irdyhqob()) != null) {
                    vrmdykex.vrdkhpbx("/module_main/activity/otherUserIfo", "userId", strIrdyhqob);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        acpsgofl acpsgoflVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = acpsgoflVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.ikhwpfjl);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}