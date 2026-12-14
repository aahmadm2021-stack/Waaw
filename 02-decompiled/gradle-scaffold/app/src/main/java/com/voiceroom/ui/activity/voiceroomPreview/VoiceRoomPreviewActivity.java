package com.voiceroom.ui.activity.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.activity.cdhnwfbx;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.rweobxtu;
import com.example.common.utils.StringExtKt;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.bean.SeatsPreviewType;
import com.voiceroom.ui.dialog.cmnpsoju;
import iamdkhob.ihpsofjb;
import ivdyfjbu.vmkneqpo;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rcmdsgjl;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.cmpsfbxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPreviewActivity extends BaseActivity<cmpsfbxt> {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public final ViewModelLazy vrmdykex;
    public String irdyhqob = "";
    public String cmdkheqj = "";
    public String rmdnweqx = "";
    public String rmykpgbt = "";
    public String ihpsofjb = "FREE";

    public static final class vmkneqpo extends cdhnwfbx {
        public vmkneqpo() {
            super(true);
        }

        public final void vmkneqpo() {
            int i = VoiceRoomPreviewActivity.vrdkhpbx;
            VoiceRoomPreviewActivity.this.ircdkpjt();
        }
    }

    public VoiceRoomPreviewActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(rpsgjblx.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomPreviewActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomPreviewActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomPreviewActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final vmkneqpo invoke() {
                vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public final rpsgjblx.vmkneqpo dkqsgfxu() {
        return (rpsgjblx.vmkneqpo) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final cdhnwfbx iadhwegf() {
        return new vmkneqpo();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        String strRayksgxt;
        rweobxtu<String> rweobxtuVar = dkqsgfxu().ikhwpfjl;
        UserBean.rayksgxt.getClass();
        ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
        if (ihpsofjbVarRayksgxt == null || (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) == null) {
            strRayksgxt = "*******";
        }
        rweobxtuVar.ihpsofjb(strRayksgxt);
        rpsgjblx.vmkneqpo vmkneqpoVarDkqsgfxu = dkqsgfxu();
        String roomBackground = this.irdyhqob;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(roomBackground, "roomBackground");
        vmkneqpoVarDkqsgfxu.ivramyku.ihpsofjb(roomBackground);
        rpsgjblx.vmkneqpo vmkneqpoVarDkqsgfxu2 = dkqsgfxu();
        String micMode = this.rmykpgbt;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(micMode, "micMode");
        SeatsPreviewType.cmdkheqj.getClass();
        SeatsPreviewType seatsPreviewTypeVmkneqpo = SeatsPreviewType.vmkneqpo.vmkneqpo(micMode);
        if (seatsPreviewTypeVmkneqpo == null) {
            ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.voiceroom_default_preview_microphone_position));
            seatsPreviewTypeVmkneqpo = SeatsPreviewType.rmdnweqx;
        }
        vmkneqpoVarDkqsgfxu2.irdyhqob.ihpsofjb(seatsPreviewTypeVmkneqpo.rayksgxt);
        dkqsgfxu().cmdkheqj.ihpsofjb(Boolean.valueOf(!"APPLY".equals(this.ihpsofjb)));
        rpsgjblx.vmkneqpo vmkneqpoVarDkqsgfxu3 = dkqsgfxu();
        String str = this.cmdkheqj;
        if (str != null && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(rcmdsgjl.mdeqsofl(str).toString(), "")) {
            vmkneqpoVarDkqsgfxu3.adhwqgfj.ihpsofjb(str);
        }
        rpsgjblx.vmkneqpo vmkneqpoVarDkqsgfxu4 = dkqsgfxu();
        String str2 = this.rmdnweqx;
        if (str2 != null && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(rcmdsgjl.mdeqsofl(str2).toString(), "")) {
            vmkneqpoVarDkqsgfxu4.vrmdykex.ihpsofjb(str2);
        }
        adynwesg().vmkneqpo.post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(this, 27));
    }

    public final void ircdkpjt() {
        Object objIrdyhqob = cmnpsoju.irdyhqob("/module_voiceroom/dialog/preview_confirm");
        DialogFragment dialogFragment = objIrdyhqob instanceof DialogFragment ? (DialogFragment) objIrdyhqob : null;
        if (dialogFragment == null) {
            return;
        }
        dialogFragment.show(getSupportFragmentManager(), "/module_voiceroom/dialog/preview_confirm");
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_voice_room_preview, (ViewGroup) null, false);
        if (constraintLayoutInflate != null) {
            return new cmpsfbxt(constraintLayoutInflate);
        }
        throw new NullPointerException("rootView");
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
    }
}