package com.voiceroom.ui.fragment.pk;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.PkDevoteRankListResponse;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.VoiceRoomPkRankingAdapter;
import com.voiceroom.ui.viewmodel.pk.VoiceRoomPKRankingViewModel;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import rykwsojt.imepsfbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPKRedBlueRakingFragment extends BaseFragment<imepsfbx> {
    public final String ikhwpfjl;
    public final VoiceRoomPkRankingAdapter irdyhqob;
    public final ViewModelLazy vrmdykex;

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

    /* JADX WARN: Illegal instructions before constructor call */
    public VoiceRoomPKRedBlueRakingFragment() {
        String str = null;
        this(str, 1, str);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return imepsfbx.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((VoiceRoomPKRankingViewModel) this.vrmdykex.getValue()).ivramyku("BLUE", this.ikhwpfjl);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        ((VoiceRoomPKRankingViewModel) this.vrmdykex.getValue()).adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends PkDevoteRankListResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPKRedBlueRakingFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends PkDevoteRankListResponse> list) {
                List<? extends PkDevoteRankListResponse> list2 = list;
                VoiceRoomPKRedBlueRakingFragment voiceRoomPKRedBlueRakingFragment = VoiceRoomPKRedBlueRakingFragment.this;
                ConstraintLayout constraintLayout = voiceRoomPKRedBlueRakingFragment.vrahqpbl().cmnpsoju.cmnpsoju;
                cdhnwfbx.ivramyku(constraintLayout, "mBinding.pkNoData.root");
                boolean z = false;
                if (list2 != null && list2.isEmpty()) {
                    z = true;
                }
                hnqsgjbt.adhwqgfj(constraintLayout, z);
                voiceRoomPKRedBlueRakingFragment.irdyhqob.vmnepjlt(list2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new ikhwpfjl(this, 23);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        imepsfbx imepsfbxVarVrahqpbl = vrahqpbl();
        imepsfbxVarVrahqpbl.ameqpsol.setLayoutManager(new LinearLayoutManager(requireActivity()));
        vrahqpbl().ameqpsol.setAdapter(this.irdyhqob);
        TextView textView = vrahqpbl().cmnpsoju.ameqpsol;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
        textView.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_white, fragmentActivityRequireActivity));
    }

    public /* synthetic */ VoiceRoomPKRedBlueRakingFragment(String str, int i, kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        this((i & 1) != 0 ? null : str);
    }

    public VoiceRoomPKRedBlueRakingFragment(String str) {
        this.ikhwpfjl = str;
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPKRedBlueRakingFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomPKRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPKRedBlueRakingFragment$special$$inlined$viewModels$default$2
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
        this.irdyhqob = new VoiceRoomPkRankingAdapter();
    }
}