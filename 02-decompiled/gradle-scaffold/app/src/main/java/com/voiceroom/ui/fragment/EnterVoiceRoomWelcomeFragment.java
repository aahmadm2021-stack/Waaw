package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.room_effect_one_by_one.RoomEffectPlayer;
import com.example.common.widget.vap.VapAnimView;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Lambda;
import rykwsojt.ivmknwlx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class EnterVoiceRoomWelcomeFragment extends BaseFragment<ivmknwlx> {
    public final LinkedList<com.example.common.widget.room_effect_one_by_one.vmkneqpo> ikhwpfjl = new LinkedList<>();
    public final kotlin.rayksgxt vrmdykex = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<List<? extends RoomEffectPlayer>>() { // from class: com.voiceroom.ui.fragment.EnterVoiceRoomWelcomeFragment$roomEffectPlayerList$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final List<? extends RoomEffectPlayer> invoke() {
            EnterVoiceRoomWelcomeFragment enterVoiceRoomWelcomeFragment = this.rayksgxt;
            VapAnimView vapAnimView = enterVoiceRoomWelcomeFragment.vrahqpbl().cmnpsoju;
            kotlin.jvm.internal.cdhnwfbx.ivramyku(vapAnimView, "mBinding.vapView1");
            LinkedList<com.example.common.widget.room_effect_one_by_one.vmkneqpo> linkedList = enterVoiceRoomWelcomeFragment.ikhwpfjl;
            RoomEffectPlayer roomEffectPlayer = new RoomEffectPlayer(enterVoiceRoomWelcomeFragment, vapAnimView, (View) null, linkedList);
            VapAnimView vapAnimView2 = enterVoiceRoomWelcomeFragment.vrahqpbl().ameqpsol;
            kotlin.jvm.internal.cdhnwfbx.ivramyku(vapAnimView2, "mBinding.vapView2");
            RoomEffectPlayer roomEffectPlayer2 = new RoomEffectPlayer(enterVoiceRoomWelcomeFragment, vapAnimView2, (View) null, linkedList);
            VapAnimView vapAnimView3 = enterVoiceRoomWelcomeFragment.vrahqpbl().rayksgxt;
            kotlin.jvm.internal.cdhnwfbx.ivramyku(vapAnimView3, "mBinding.vapView3");
            return kotlin.collections.rachnptu.adhwqgfj(roomEffectPlayer, roomEffectPlayer2, new RoomEffectPlayer(enterVoiceRoomWelcomeFragment, vapAnimView3, (View) null, linkedList));
        }
    });
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.EnterVoiceRoomWelcomeFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.EnterVoiceRoomWelcomeFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_enter_voiceroom_welcome, (ViewGroup) null, false);
        int i = R.id.space_vap2;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.space_vap2, constraintLayoutInflate) != null) {
            i = R.id.space_vap3;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.space_vap3, constraintLayoutInflate) != null) {
                i = R.id.vap_view1;
                VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_view1, constraintLayoutInflate);
                if (vapAnimViewIcdkqoxt != null) {
                    i = R.id.vap_view2;
                    VapAnimView vapAnimViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_view2, constraintLayoutInflate);
                    if (vapAnimViewIcdkqoxt2 != null) {
                        i = R.id.vap_view3;
                        VapAnimView vapAnimViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_view3, constraintLayoutInflate);
                        if (vapAnimViewIcdkqoxt3 != null) {
                            return new ivmknwlx(constraintLayoutInflate, vapAnimViewIcdkqoxt, vapAnimViewIcdkqoxt2, vapAnimViewIcdkqoxt3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ViewModelLazy viewModelLazy = this.irdyhqob;
        ((VoiceRoomViewModel) viewModelLazy.getValue()).ircmdwst.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.ivramyku, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.EnterVoiceRoomWelcomeFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.ivramyku ivramykuVar) {
                String strVrmdykex;
                Object objPrevious;
                com.example.common.widget.room_effect_one_by_one.vmkneqpo cmnpsojuVar;
                com.voiceroom.bean.ivramyku ivramykuVar2 = ivramykuVar;
                EnterVoiceRoomWelcomeFragment enterVoiceRoomWelcomeFragment = this.rayksgxt;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) ((VoiceRoomViewModel) enterVoiceRoomWelcomeFragment.irdyhqob.getValue()).cdhnwfbx.rayksgxt();
                if (rmykpgbtVar != null && (!rmykpgbtVar.rayksgxt()) && (strVrmdykex = ivramykuVar2.vrmdykex()) != null) {
                    String strIrdyhqob = ivramykuVar2.irdyhqob();
                    if (strIrdyhqob == null) {
                        strIrdyhqob = "";
                    }
                    List list = (List) enterVoiceRoomWelcomeFragment.vrmdykex.getValue();
                    ListIterator listIterator = list.listIterator(list.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                        VapAnimView vapAnimView = ((RoomEffectPlayer) objPrevious).cmnpsoju;
                        if (!vapAnimView.rayksgxt() && !vapAnimView.myweqsfj) {
                            break;
                        }
                    }
                    RoomEffectPlayer roomEffectPlayer = (RoomEffectPlayer) objPrevious;
                    String strAdhwqgfj = ivramykuVar2.adhwqgfj();
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strAdhwqgfj, "YES")) {
                        String strIkhwpfjl = ivramykuVar2.ikhwpfjl();
                        cmnpsojuVar = new imywpgbx.vmkneqpo(strVrmdykex, strIrdyhqob, strIkhwpfjl != null ? strIkhwpfjl : "");
                    } else {
                        cmnpsojuVar = new imywpgbx.cmnpsoju(strVrmdykex, strIrdyhqob);
                    }
                    if (roomEffectPlayer == null) {
                        enterVoiceRoomWelcomeFragment.ikhwpfjl.add(cmnpsojuVar);
                    } else {
                        roomEffectPlayer.cmnpsoju(cmnpsojuVar);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) viewModelLazy.getValue()).cdhnwfbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.EnterVoiceRoomWelcomeFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                if (rmykpgbtVar.rayksgxt()) {
                    Iterator it = ((List) this.rayksgxt.vrmdykex.getValue()).iterator();
                    while (it.hasNext()) {
                        ((RoomEffectPlayer) it.next()).vmkneqpo();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}