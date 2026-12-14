package com.voiceroom.ui.fragment.gift;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.bumptech.glide.cmdkheqj;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.rkepsjbu;
import com.example.common.widget.constraintLayout.AspectRatioConstraintLayout;
import com.example.common.widget.vap.VapAnimView;
import com.tencent.qgame.animplayer.mix.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.idywqpfx;
import rykwsojt.ivrceofj;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomBatterAnimFragment extends BaseFragment<ivrceofj> {
    public idywqpfx rmykpgbt;
    public final rayksgxt ikhwpfjl = new rayksgxt(this);
    public final ivramyku vrmdykex = new ivramyku(this);
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomBatterAnimFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomBatterAnimFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ArrayList<idywqpfx> cmdkheqj = new ArrayList<>();
    public boolean rmdnweqx = true;

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(rmykpgbt rmykpgbtVar) {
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

    public static final class ivramyku implements kotlin.rayksgxt<com.voiceroom.ui.viewmodel.gift.cmnpsoju> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.gift.cmnpsoju rayksgxt;

        public ivramyku(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.gift.cmnpsoju, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.gift.cmnpsoju getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.gift.cmnpsoju cmnpsojuVar = this.rayksgxt;
            if (cmnpsojuVar != null) {
                return cmnpsojuVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.gift.cmnpsoju.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomBatterAnimFragment$special$$inlined$voiceRoomViewModels$2$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar2) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar3 = cmnpsojuVar2;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar3 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar3);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class rayksgxt implements kotlin.rayksgxt<com.voiceroom.ui.viewmodel.gift.cmnpsoju> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.gift.cmnpsoju rayksgxt;

        public rayksgxt(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.gift.cmnpsoju, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.gift.cmnpsoju getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.gift.cmnpsoju cmnpsojuVar = this.rayksgxt;
            if (cmnpsojuVar != null) {
                return cmnpsojuVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.gift.cmnpsoju.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomBatterAnimFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar2) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar3 = cmnpsojuVar2;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar3 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar3);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final void ircdkpjt(VoiceRoomBatterAnimFragment voiceRoomBatterAnimFragment) {
        ArrayList<idywqpfx> arrayList = voiceRoomBatterAnimFragment.cmdkheqj;
        if (arrayList.isEmpty() || !voiceRoomBatterAnimFragment.rmdnweqx) {
            return;
        }
        voiceRoomBatterAnimFragment.rmdnweqx = false;
        voiceRoomBatterAnimFragment.rmykpgbt = (idywqpfx) arrayList.get(0);
        arrayList.remove(0);
        ivrceofj ivrceofjVarVrahqpbl = voiceRoomBatterAnimFragment.vrahqpbl();
        idywqpfx idywqpfxVar = voiceRoomBatterAnimFragment.rmykpgbt;
        ivrceofjVarVrahqpbl.cmnpsoju.cmdkheqj(idywqpfxVar != null ? idywqpfxVar.cmnpsoju() : null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        AspectRatioConstraintLayout aspectRatioConstraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_batter_anmin, (ViewGroup) null, false);
        VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_fragment_batter_anim, aspectRatioConstraintLayoutInflate);
        if (vapAnimViewIcdkqoxt != null) {
            return new ivrceofj(aspectRatioConstraintLayoutInflate, vapAnimViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(aspectRatioConstraintLayoutInflate.getResources().getResourceName(R.id.vap_fragment_batter_anim)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((VoiceRoomViewModel) this.irdyhqob.getValue()).cdhnwfbx.adhwqgfj(this, new ameqpsol(new rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomBatterAnimFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = rmykpgbtVar;
                if (rmykpgbtVar2 != null && !rmykpgbtVar2.vmkneqpo()) {
                    this.rayksgxt.cmdkheqj.clear();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.voiceroom.ui.viewmodel.gift.cmnpsoju) this.vrmdykex.getValue()).adhwqgfj.adhwqgfj(this, new ameqpsol(new rmykpgbt<idywqpfx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomBatterAnimFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(idywqpfx idywqpfxVar) {
                idywqpfx idywqpfxVar2 = idywqpfxVar;
                VoiceRoomBatterAnimFragment voiceRoomBatterAnimFragment = this.rayksgxt;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) ((VoiceRoomViewModel) voiceRoomBatterAnimFragment.irdyhqob.getValue()).cdhnwfbx.rayksgxt();
                if ((rmykpgbtVar == null || rmykpgbtVar.vmkneqpo()) && idywqpfxVar2 != null) {
                    voiceRoomBatterAnimFragment.cmdkheqj.add(idywqpfxVar2);
                    VoiceRoomBatterAnimFragment.ircdkpjt(voiceRoomBatterAnimFragment);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.voiceroom.ui.viewmodel.gift.cmnpsoju) this.ikhwpfjl.getValue()).ikhwpfjl.adhwqgfj(this, new ameqpsol(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomBatterAnimFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    this.rayksgxt.cmdkheqj.clear();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ivrceofj ivrceofjVarVrahqpbl = vrahqpbl();
        ivrceofjVarVrahqpbl.cmnpsoju.setAnimListener(new vmkneqpo());
        ivrceofj ivrceofjVarVrahqpbl2 = vrahqpbl();
        ivrceofjVarVrahqpbl2.cmnpsoju.setFetchResource(new cmnpsoju());
    }

    public static final class vmkneqpo implements rdyhnpjl.vmkneqpo {
        public vmkneqpo() {
        }

        public final void cmnpsoju() {
            VoiceRoomBatterAnimFragment voiceRoomBatterAnimFragment = VoiceRoomBatterAnimFragment.this;
            voiceRoomBatterAnimFragment.rmdnweqx = true;
            VoiceRoomBatterAnimFragment.ircdkpjt(voiceRoomBatterAnimFragment);
        }

        public final void onFinish() {
            VoiceRoomBatterAnimFragment voiceRoomBatterAnimFragment = VoiceRoomBatterAnimFragment.this;
            voiceRoomBatterAnimFragment.rmdnweqx = true;
            VoiceRoomBatterAnimFragment.ircdkpjt(voiceRoomBatterAnimFragment);
        }

        public final void vmkneqpo() {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }

    public static final class cmnpsoju implements rayhgolt.cmnpsoju {

        public static final class vmkneqpo extends ayhpflxt.ameqpsol<Bitmap> {
            public final /* synthetic */ rmykpgbt<Bitmap, kotlin.cdhnwfbx> ikhwpfjl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public vmkneqpo(rmykpgbt<? super Bitmap, kotlin.cdhnwfbx> rmykpgbtVar, int i, int i2) {
                super(i, i2);
                this.ikhwpfjl = rmykpgbtVar;
            }

            public final void cmdkheqj(Drawable drawable) {
                this.ikhwpfjl.invoke(null);
            }

            public final void cmnpsoju(Object obj) {
                this.ikhwpfjl.invoke((Bitmap) obj);
            }

            public final void ikhwpfjl(Drawable drawable) {
                this.ikhwpfjl.invoke(null);
            }
        }

        public cmnpsoju() {
        }

        @Override // rayhgolt.cmnpsoju
        public final void ameqpsol(ikhwpfjl ikhwpfjlVar, rmykpgbt<? super Bitmap, kotlin.cdhnwfbx> rmykpgbtVar) {
            if (cdhnwfbx.vmkneqpo(ikhwpfjlVar.vmkneqpo, "profile1")) {
                int i = rkepsjbu.vmkneqpo;
                VoiceRoomBatterAnimFragment voiceRoomBatterAnimFragment = VoiceRoomBatterAnimFragment.this;
                idywqpfx idywqpfxVar = voiceRoomBatterAnimFragment.rmykpgbt;
                float f = 66;
                String strAmeqpsol = rkepsjbu.ameqpsol(StringExtKt.vrmdykex(idywqpfxVar != null ? idywqpfxVar.vmkneqpo() : null), Integer.valueOf(iramdesf.vmkneqpo(f)), Integer.valueOf(iramdesf.vmkneqpo(f)));
                FragmentActivity fragmentActivityRequireActivity = voiceRoomBatterAnimFragment.requireActivity();
                cmdkheqj cmdkheqjVarCmkwpsfu = com.bumptech.glide.ameqpsol.cmnpsoju(fragmentActivityRequireActivity).ivramyku(fragmentActivityRequireActivity).irdyhqob().ameqpsol().cmkwpsfu(strAmeqpsol);
                cmdkheqjVarCmkwpsfu.ivcywqou(new vmkneqpo(rmykpgbtVar, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f)), (com.bumptech.glide.request.ivramyku) null, cmdkheqjVarCmkwpsfu, rcdywqpf.ivramyku.vmkneqpo);
            }
        }

        @Override // rayhgolt.cmnpsoju
        public final void vmkneqpo(ArrayList arrayList) {
        }

        @Override // rayhgolt.cmnpsoju
        public final void cmnpsoju(ikhwpfjl ikhwpfjlVar, rmykpgbt<? super String, kotlin.cdhnwfbx> rmykpgbtVar) {
        }
    }
}