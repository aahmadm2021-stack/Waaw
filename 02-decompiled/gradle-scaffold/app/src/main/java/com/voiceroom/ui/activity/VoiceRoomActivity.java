package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.utils.StringExtKt;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.InviteUpMicAttachment;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.services.LuckyBagService;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.dialog.ExitVoiceRoomDialog;
import com.voiceroom.ui.dialog.voiceroom.VoiceRoomTipDialog;
import com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment;
import com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomFloatingButtonFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.lucky_bag.SendLuckyBagDialogViewModel;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.rdyhnjxu;
import rykwsojt.rcdynqst;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomActivity extends BaseActivity<rcdynqst> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public static final class vmkneqpo extends androidx.activity.cdhnwfbx {
        public vmkneqpo() {
            super(true);
        }

        public final void vmkneqpo() {
            new ExitVoiceRoomDialog().show(VoiceRoomActivity.this.getSupportFragmentManager(), (String) null);
        }
    }

    public VoiceRoomActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        this.irdyhqob = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(SendLuckyBagDialogViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    public static final void dkqsgfxu(VoiceRoomActivity voiceRoomActivity, String str) {
        boolean z;
        Class<? extends Fragment> cls;
        voiceRoomActivity.getClass();
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(str);
        if (seatsTypeVmkneqpo != null && (cls = seatsTypeVmkneqpo.adhwqgfj) != null) {
            z = irmyhnqs.ameqpsol.class.isAssignableFrom(cls);
        }
        voiceRoomActivity.adynwesg().cmnpsoju.setVisibility(8);
        if (z) {
            if (!(voiceRoomActivity.getSupportFragmentManager().rmkwqpsb(R.id.voice_room_floating_button) instanceof VoiceRoomExpandFloatingButtonFragment)) {
                FragmentManager supportFragmentManager = voiceRoomActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                vmkneqpoVar2.vrmdykex((String) null, R.id.voice_room_floating_button, VoiceRoomExpandFloatingButtonFragment.class);
                vmkneqpoVar2.vrdkhpbx();
            }
        } else if (!(voiceRoomActivity.getSupportFragmentManager().rmkwqpsb(R.id.voice_room_floating_button) instanceof VoiceRoomFloatingButtonFragment)) {
            FragmentManager supportFragmentManager2 = voiceRoomActivity.getSupportFragmentManager();
            supportFragmentManager2.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar3 = new androidx.fragment.app.vmkneqpo(supportFragmentManager2);
            vmkneqpoVar3.vrmdykex((String) null, R.id.voice_room_floating_button, VoiceRoomFloatingButtonFragment.class);
            vmkneqpoVar3.vrdkhpbx();
        }
        voiceRoomActivity.adynwesg().cmnpsoju.setVisibility(0);
        View viewFindViewById = voiceRoomActivity.findViewById(R.id.fl_voice_room_fragment_by_chat);
        ConstraintLayout.vmkneqpo layoutParams = viewFindViewById.getLayoutParams();
        ConstraintLayout.vmkneqpo vmkneqpoVar4 = layoutParams instanceof ConstraintLayout.vmkneqpo ? layoutParams : null;
        if (vmkneqpoVar4 != null) {
            viewFindViewById.setVisibility(0);
            if (z) {
                ((ViewGroup.MarginLayoutParams) vmkneqpoVar4).width = 0;
                ((ViewGroup.MarginLayoutParams) vmkneqpoVar4).height = -2;
                vmkneqpoVar4.myweqsfj = 0;
                vmkneqpoVar4.icdkqoxt = R.id.voice_room_floating_button;
                vmkneqpoVar4.rmkwqpsb = -1;
            } else {
                ((ViewGroup.MarginLayoutParams) vmkneqpoVar4).width = -1;
                ((ViewGroup.MarginLayoutParams) vmkneqpoVar4).height = 0;
                vmkneqpoVar4.myweqsfj = 0;
                vmkneqpoVar4.icdkqoxt = -1;
                vmkneqpoVar4.rmkwqpsb = 0;
            }
            viewFindViewById.setLayoutParams(vmkneqpoVar4);
        }
        View viewFindViewById2 = voiceRoomActivity.findViewById(R.id.fl_voice_room_fragment_by_mic);
        ConstraintLayout.vmkneqpo layoutParams2 = viewFindViewById2.getLayoutParams();
        ConstraintLayout.vmkneqpo vmkneqpoVar5 = layoutParams2 instanceof ConstraintLayout.vmkneqpo ? layoutParams2 : null;
        if (vmkneqpoVar5 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) vmkneqpoVar5).height = z ? 0 : -2;
        vmkneqpoVar5.rmdnweqx = z ? R.id.fl_voice_room_fragment_by_chat : -1;
        viewFindViewById2.setLayoutParams(vmkneqpoVar5);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final androidx.activity.cdhnwfbx iadhwegf() {
        return new vmkneqpo();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        String stringExtra = getIntent().getStringExtra("roomId");
        if (!getIntent().getBooleanExtra("isRecovery", false)) {
            if (stringExtra != null) {
                ircdkpjt().irdyhqob(this, stringExtra);
                ircdkpjt().rmdnweqx(stringExtra);
                return;
            }
            return;
        }
        VoiceRoomViewModel voiceRoomViewModelIrcdkpjt = ircdkpjt();
        voiceRoomViewModelIrcdkpjt.imykhjxu = Boolean.TRUE;
        Intent intent = new Intent(this, VoiceRoomService.class);
        VoiceRoomService.cmdkheqj.getClass();
        intent.putExtra(VoiceRoomService.rmykpgbt, true);
        voiceRoomViewModelIrcdkpjt.rachnptu(this, intent);
    }

    public final VoiceRoomViewModel ircdkpjt() {
        return (VoiceRoomViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SendLuckyBagDialogViewModel sendLuckyBagDialogViewModel = (SendLuckyBagDialogViewModel) this.irdyhqob.getValue();
        sendLuckyBagDialogViewModel.cmdkheqj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity.onCreate.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    int i = VoiceRoomActivity.cmdkheqj;
                    VoiceRoomActivity voiceRoomActivity = VoiceRoomActivity.this;
                    ((SendLuckyBagDialogViewModel) voiceRoomActivity.irdyhqob.getValue()).cmdkheqj.ihpsofjb((Object) null);
                    if (!voiceRoomActivity.isFinishing() && !voiceRoomActivity.isDestroyed()) {
                        UserBean.rayksgxt.getClass();
                        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                        if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                            FragmentManager supportFragmentManager = voiceRoomActivity.getSupportFragmentManager();
                            Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager, "supportFragmentManager", DialogFragment.class);
                            if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, DialogFragment.class.getName());
                            }
                        } else {
                            FragmentManager supportFragmentManager2 = voiceRoomActivity.getSupportFragmentManager();
                            Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager2, "supportFragmentManager", DialogFragment.class);
                            if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                                ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(supportFragmentManager2, DialogFragment.class.getName());
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        getWindow().getDecorView().post(new Runnable() { // from class: com.voiceroom.ui.activity.rachnptu
            public final void run() {
                int i = VoiceRoomActivity.cmdkheqj;
                VoiceRoomActivity voiceRoomActivity = this.rayksgxt;
                com.example.common.utils.akwqpsfx.adhwqgfj.getClass();
                com.example.common.utils.akwqpsfx.vrmdykex = new com.example.common.utils.akwqpsfx(voiceRoomActivity, (kotlin.jvm.internal.rmykpgbt) null);
                com.voiceroom.utils.rayksgxt.vmkneqpo.getClass();
                new com.voiceroom.utils.rayksgxt(voiceRoomActivity, null);
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        ircdkpjt().adhwqgfj.rmykpgbt(this);
        ircdkpjt().vrmdykex.rmykpgbt(this);
        ircdkpjt().rweobxtu.rmykpgbt(this);
        ircdkpjt().rmkwqpsb.rmykpgbt(this);
        ircdkpjt().ivhgbltu.rmykpgbt(this);
        rmykpgbt(false);
        getWindow().clearFlags(128);
        super.onDestroy();
        VoiceRoomViewModel voiceRoomViewModelIrcdkpjt = ircdkpjt();
        if (voiceRoomViewModelIrcdkpjt.idynwqps) {
            try {
                unbindService(voiceRoomViewModelIrcdkpjt.irneqjbt);
                voiceRoomViewModelIrcdkpjt.idynwqps = false;
                voiceRoomViewModelIrcdkpjt.iramdesf = null;
                voiceRoomViewModelIrcdkpjt.icdkqoxt.ihpsofjb((Object) null);
            } catch (Exception unused) {
            }
        }
    }

    public final void onPause() {
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        if (isFinishing()) {
            ivhnwsfx.cmnpsoju.vmkneqpo.clear();
        }
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        VoiceRoomService.cmnpsoju cmnpsojuVar = (VoiceRoomService.cmnpsoju) ircdkpjt().icdkqoxt.rayksgxt();
        if (cmnpsojuVar != null) {
            ((LuckyBagService) cmnpsojuVar.rayksgxt(LuckyBagService.class)).vrmdykex();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_voice_room, (ViewGroup) null, false);
        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_floating_button, constraintLayoutInflate);
        if (frameLayoutIcdkqoxt != null) {
            return new rcdynqst(constraintLayoutInflate, frameLayoutIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.voice_room_floating_button)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        getWindow().addFlags(128);
        ircdkpjt().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                VoiceRoomActivity voiceRoomActivity = this.rayksgxt;
                if (!voiceRoomActivity.isFinishing() && !voiceRoomActivity.isDestroyed()) {
                    VoiceRoomActivity.dkqsgfxu(voiceRoomActivity, voiceRoomInfoBean2.rcmdsgjl());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r3) {
                UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r4 = r3;
                VoiceRoomActivity voiceRoomActivity = this.rayksgxt;
                if (!voiceRoomActivity.isFinishing() && !voiceRoomActivity.isDestroyed()) {
                    VoiceRoomActivity.dkqsgfxu(voiceRoomActivity, r4.ivramyku());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rweobxtu.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<rdyhnjxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rdyhnjxu rdyhnjxuVar) {
                rdyhnjxu rdyhnjxuVar2 = rdyhnjxuVar;
                VoiceRoomActivity voiceRoomActivity = this.rayksgxt;
                if (!voiceRoomActivity.isFinishing() && !voiceRoomActivity.isDestroyed() && rdyhnjxuVar2 != null) {
                    String strVmkneqpo = rdyhnjxuVar2.vmkneqpo();
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "YES")) {
                        new VoiceRoomTipDialog().show(voiceRoomActivity.getSupportFragmentManager(), "VoiceRoomTipDialog");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        rayknepf.vmkneqpo.vrdkhpbx(ircdkpjt().rachnptu.cmnpsoju(new rayksgxt(this, 3)), ircdkpjt().rayksgxt);
        ircdkpjt().rmkwqpsb.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<InviteUpMicAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(InviteUpMicAttachment.vmkneqpo vmkneqpoVar) {
                Integer numVmkneqpo;
                InviteUpMicAttachment.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                VoiceRoomActivity voiceRoomActivity = this.rayksgxt;
                if (!voiceRoomActivity.isFinishing() && !voiceRoomActivity.isDestroyed() && vmkneqpoVar2 != null && (numVmkneqpo = vmkneqpoVar2.vmkneqpo()) != null) {
                    int iIntValue = numVmkneqpo.intValue();
                    String strCmnpsoju = vmkneqpoVar2.cmnpsoju();
                    if (strCmnpsoju != null) {
                        FragmentManager supportFragmentManager = voiceRoomActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_voiceroom/dialog/inviteUpMic");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/inviteUpMic").withInt("micNum", iIntValue).withString("inviterNick", strCmnpsoju).navigation();
                            kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_voiceroom/dialog/inviteUpMic");
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivhgbltu.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomActivity$initView$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                VoiceRoomActivity voiceRoomActivity = this.rayksgxt;
                if (!voiceRoomActivity.isFinishing() && !voiceRoomActivity.isDestroyed() && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool2, Boolean.TRUE)) {
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                        FragmentManager supportFragmentManager = voiceRoomActivity.getSupportFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager, "supportFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager supportFragmentManager2 = voiceRoomActivity.getSupportFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager2, "supportFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(supportFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                    voiceRoomActivity.ircdkpjt().ivhgbltu.ihpsofjb(Boolean.FALSE);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        androidx.lifecycle.irdyhqob.ameqpsol(this).rayksgxt(new VoiceRoomActivity$initView$7(this, null));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
    }
}