package com.voiceroom.ui.fragment.voiceroomAc;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.playresource.AnimTypeEnum;
import com.example.common.widget.playresource.PlayAnimType;
import com.example.common.widget.playresource.RoomPlayResourceView;
import com.example.common.widget.playresource.cmnpsoju;
import com.example.common.widget.vap.VapAnimView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.showroom.ui.dialog.ikhwpfjl;
import com.tencent.qgame.animplayer.util.ScaleType;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.VoiceRoomActLevelUpGradeAttachment;
import com.voiceroom.bean.rachnptu;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import dkwegfbl.vmkneqpo;
import java.util.LinkedList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.aneqpofl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomRocketActAnimFragment extends BaseFragment<aneqpofl> {
    public final LinkedList<rachnptu> ikhwpfjl = new LinkedList<>();
    public final Handler vrmdykex = new Handler(Looper.getMainLooper());
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.voiceroomAc.VoiceRoomRocketActAnimFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.voiceroomAc.VoiceRoomRocketActAnimFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final cmnpsoju cmdkheqj = new cmnpsoju(this);
    public final LinkedList<VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg> rmdnweqx = new LinkedList<>();
    public final cmdkheqj rmykpgbt = new cmdkheqj(this, 5);

    public static final class cmnpsoju implements kotlin.rayksgxt<com.voiceroom.ui.viewmodel.voiceroomAc.cmnpsoju> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.voiceroomAc.cmnpsoju rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.voiceroomAc.cmnpsoju, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.voiceroomAc.cmnpsoju getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.voiceroomAc.cmnpsoju cmnpsojuVar = this.rayksgxt;
            if (cmnpsojuVar != null) {
                return cmnpsojuVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.voiceroomAc.cmnpsoju.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomAc.VoiceRoomRocketActAnimFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar2) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar3 = cmnpsojuVar2;
                    vmkneqpo vmkneqpoVar = r2;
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

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_room_rocket_act_anim, (ViewGroup) null, false);
        int i = R.id.vap_border_effects;
        VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_border_effects, constraintLayoutInflate);
        if (vapAnimViewIcdkqoxt != null) {
            i = R.id.vap_rocket_effects;
            RoomPlayResourceView roomPlayResourceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_rocket_effects, constraintLayoutInflate);
            if (roomPlayResourceViewIcdkqoxt != null) {
                return new aneqpofl(constraintLayoutInflate, vapAnimViewIcdkqoxt, roomPlayResourceViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.vrmdykex.removeCallbacksAndMessages((Object) null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rayknepf.vmkneqpo.vrdkhpbx(vrahqpbl().ameqpsol.getPlayAnimFinishCallback().cmnpsoju(new ikhwpfjl(this, 26)), ((VoiceRoomViewModel) this.irdyhqob.getValue()).rayksgxt);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        aneqpofl aneqpoflVarVrahqpbl = vrahqpbl();
        aneqpoflVarVrahqpbl.cmnpsoju.setScaleType(ScaleType.rayksgxt);
        ((com.voiceroom.ui.viewmodel.voiceroomAc.cmnpsoju) this.cmdkheqj.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomAc.VoiceRoomRocketActAnimFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg voiceRoomActLevelUpGradeMsg) {
                String avatar;
                VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg voiceRoomActLevelUpGradeMsg2 = voiceRoomActLevelUpGradeMsg;
                VoiceRoomRocketActAnimFragment voiceRoomRocketActAnimFragment = this.rayksgxt;
                ViewModelLazy viewModelLazy = voiceRoomRocketActAnimFragment.irdyhqob;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) ((VoiceRoomViewModel) viewModelLazy.getValue()).cdhnwfbx.rayksgxt();
                if (rmykpgbtVar == null || (rmykpgbtVar.rmdnweqx && !rmykpgbtVar.rayksgxt())) {
                    VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt = voiceRoomActLevelUpGradeMsg2.rayksgxt();
                    if (voiceRoomActLevelUpGradeBeanRayksgxt == null || (avatar = voiceRoomActLevelUpGradeBeanRayksgxt.getAvatar()) == null) {
                        avatar = "";
                    }
                    String strRayksgxt = StringExtKt.rayksgxt(R.string.text_rocket_takes_off);
                    String strVmkneqpo = voiceRoomActLevelUpGradeMsg2.vmkneqpo();
                    if (strVmkneqpo == null) {
                        strVmkneqpo = "";
                    }
                    String strCmnpsoju = voiceRoomActLevelUpGradeMsg2.cmnpsoju();
                    if (strCmnpsoju == null) {
                        strCmnpsoju = "";
                    }
                    String strAmeqpsol = voiceRoomActLevelUpGradeMsg2.ameqpsol();
                    if (strAmeqpsol == null) {
                        strAmeqpsol = "";
                    }
                    rachnptu rachnptuVar = new rachnptu(avatar, strRayksgxt, strVmkneqpo, strCmnpsoju, strAmeqpsol);
                    String strAdhwqgfj = voiceRoomActLevelUpGradeMsg2.adhwqgfj();
                    if (strAdhwqgfj != null) {
                        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.rayksgxt();
                        if (strAdhwqgfj.equals(voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null)) {
                            voiceRoomRocketActAnimFragment.rmdnweqx.add(voiceRoomActLevelUpGradeMsg2);
                            voiceRoomRocketActAnimFragment.vrahqpbl().ameqpsol.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                            aneqpofl aneqpoflVarVrahqpbl2 = voiceRoomRocketActAnimFragment.vrahqpbl();
                            cmnpsoju cmnpsojuVar = new cmnpsoju(rachnptuVar.ameqpsol, AnimTypeEnum.irdyhqob, PlayAnimType.vrmdykex, (rayhgolt.cmnpsoju) null, 8, (rmykpgbt) null);
                            RoomPlayResourceView roomPlayResourceView = aneqpoflVarVrahqpbl2.ameqpsol;
                            roomPlayResourceView.adhwqgfj.add(cmnpsojuVar);
                            if (!roomPlayResourceView.cmnpsoju() && !roomPlayResourceView.rayksgxt.ivhgbltu && !roomPlayResourceView.ivramyku.myweqsfj) {
                                roomPlayResourceView.ivramyku();
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) this.irdyhqob.getValue()).cdhnwfbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomAc.VoiceRoomRocketActAnimFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = rmykpgbtVar;
                if (!rmykpgbtVar2.rmdnweqx || rmykpgbtVar2.rayksgxt()) {
                    VoiceRoomRocketActAnimFragment voiceRoomRocketActAnimFragment = this.rayksgxt;
                    voiceRoomRocketActAnimFragment.vrahqpbl().ameqpsol.vmkneqpo();
                    voiceRoomRocketActAnimFragment.vrmdykex.removeCallbacksAndMessages((Object) null);
                    voiceRoomRocketActAnimFragment.vrahqpbl().cmnpsoju.ikhwpfjl();
                    voiceRoomRocketActAnimFragment.ikhwpfjl.clear();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}