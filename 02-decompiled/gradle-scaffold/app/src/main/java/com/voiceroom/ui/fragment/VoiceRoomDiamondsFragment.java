package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.VoiceRoomDiamondsAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomDiamondsFragmentViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.cdykhepx;
import rcmqpgjt.vayknqxu;
import rykwsojt.imdwqblu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomDiamondsFragment extends BaseFragment<imdwqblu> {
    public com.example.common.basemvp.dialog.vrmdykex cmdkheqj;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final VoiceRoomDiamondsAdapter irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo extends RecyclerView.ItemDecoration {
        public final boolean ameqpsol;
        public final int cmnpsoju;
        public final int vmkneqpo;

        public vmkneqpo(int i, int i2, boolean z) {
            this.vmkneqpo = i;
            this.cmnpsoju = i2;
            this.ameqpsol = z;
        }

        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(outRect, "outRect");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(parent, "parent");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(state, "state");
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int i = this.vmkneqpo;
            int i2 = childAdapterPosition % i;
            boolean z = this.ameqpsol;
            int i3 = this.cmnpsoju;
            if (z) {
                outRect.left = i3 - ((i2 * i3) / i);
                outRect.right = ((i2 + 1) * i3) / i;
                outRect.top = childAdapterPosition >= i ? i3 : 0;
                outRect.bottom = i3;
                return;
            }
            outRect.left = (i2 * i3) / i;
            outRect.right = i3 - (((i2 + 1) * i3) / i);
            if (childAdapterPosition < i) {
                i3 = 0;
            }
            outRect.top = i3;
            outRect.bottom = 0;
        }
    }

    public VoiceRoomDiamondsFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomDiamondsFragmentViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = new VoiceRoomDiamondsAdapter();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final boolean dkqsgfxu() {
        return true;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_diamonds, (ViewGroup) null, false);
        int i = R.id.img_gold_icon;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_gold_icon, constraintLayoutInflate) != null) {
            i = R.id.iv_diamond;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_diamond, constraintLayoutInflate) != null) {
                i = R.id.iv_dollar;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_dollar, constraintLayoutInflate) != null) {
                    i = R.id.rv_voice_room_diamond_top_up_list;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_diamond_top_up_list, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.sbv_voice_room_wallet_bar;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_voice_room_wallet_bar, constraintLayoutInflate) != null) {
                            i = R.id.tv_voice_room_diamond;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_diamond, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_voice_room_diamond_dollar;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_diamond_dollar, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    return new imdwqblu(constraintLayoutInflate, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final VoiceRoomDiamondsFragmentViewModel ircdkpjt() {
        return (VoiceRoomDiamondsFragmentViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((VoiceRoomWalletViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                VoiceRoomDiamondsFragment voiceRoomDiamondsFragment = VoiceRoomDiamondsFragment.this;
                voiceRoomDiamondsFragment.vrahqpbl().ameqpsol.setText(cdykhepxVar2 != null ? cdykhepxVar2.vmkneqpo() : null);
                voiceRoomDiamondsFragment.vrahqpbl().rayksgxt.setText(cdykhepxVar2 != null ? cdykhepxVar2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomDiamondsFragmentViewModel voiceRoomDiamondsFragmentViewModelIrcdkpjt = ircdkpjt();
        voiceRoomDiamondsFragmentViewModelIrcdkpjt.vrmdykex.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                VoiceRoomDiamondsFragment.this.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends vayknqxu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vayknqxu> list) {
                VoiceRoomDiamondsFragment.this.irdyhqob.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    VoiceRoomDiamondsFragment voiceRoomDiamondsFragment = VoiceRoomDiamondsFragment.this;
                    ((VoiceRoomWalletViewModel) voiceRoomDiamondsFragment.ikhwpfjl.getValue()).adhwqgfj();
                    mdhnqpfx.ikhwpfjl.cmnpsoju(voiceRoomDiamondsFragment.getString(R.string.voiceroom_text_redemption_successful));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).irdyhqob = new adhwqgfj(this, 1);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        imdwqblu imdwqbluVarVrahqpbl = vrahqpbl();
        imdwqbluVarVrahqpbl.cmnpsoju.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        imdwqblu imdwqbluVarVrahqpbl2 = vrahqpbl();
        imdwqbluVarVrahqpbl2.cmnpsoju.addItemDecoration(new vmkneqpo(3, com.example.common.utils.ikhwpfjl.vmkneqpo(12.0f), true));
        vrahqpbl().cmnpsoju.setAdapter(this.irdyhqob);
    }
}