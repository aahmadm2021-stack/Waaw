package com.voiceroom.ui.dialog.voiceroom;

import com.bufallobill.pikatburungributmerdu.R;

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
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomInviteUpMicDialog extends BaseDialogFragment<rykwsojt.ameqpsol> {
    public SeatsType ikhwpfjl;
    public Integer ivramyku;
    public String rayksgxt = "";
    public final ViewModelLazy adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomInviteUpMicDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomInviteUpMicDialog$special$$inlined$activityViewModels$default$2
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

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        TextView textView = ((rykwsojt.ameqpsol) ((BaseDialogFragment) this).mBinding).rayksgxt;
        acdywgoj.rayksgxt.neqsfblt(new Object[]{this.rayksgxt}, 1, StringExtKt.rayksgxt(R.string.voiceroom_invite_by_other_up_mic_tips), textView);
        final int i = 1;
        ((rykwsojt.ameqpsol) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.rmdnweqx
            public final /* synthetic */ VoiceRoomInviteUpMicDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        final VoiceRoomInviteUpMicDialog voiceRoomInviteUpMicDialog = this.ivramyku;
                        PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((Fragment) voiceRoomInviteUpMicDialog), new String[]{"android.permission.RECORD_AUDIO"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomInviteUpMicDialog$bindData$2$1
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                                if (bool.booleanValue()) {
                                    VoiceRoomInviteUpMicDialog voiceRoomInviteUpMicDialog2 = voiceRoomInviteUpMicDialog;
                                    Integer num = voiceRoomInviteUpMicDialog2.ivramyku;
                                    if (num != null) {
                                        ((VoiceRoomViewModel) voiceRoomInviteUpMicDialog2.adhwqgfj.getValue()).adhwqgfj(num.intValue());
                                    }
                                    voiceRoomInviteUpMicDialog2.dismissAllowingStateLoss();
                                } else {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_chat_call_permission_error));
                                }
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        final int i2 = 0;
        ((rykwsojt.ameqpsol) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.rmdnweqx
            public final /* synthetic */ VoiceRoomInviteUpMicDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        final VoiceRoomInviteUpMicDialog voiceRoomInviteUpMicDialog = this.ivramyku;
                        PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((Fragment) voiceRoomInviteUpMicDialog), new String[]{"android.permission.RECORD_AUDIO"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomInviteUpMicDialog$bindData$2$1
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                                if (bool.booleanValue()) {
                                    VoiceRoomInviteUpMicDialog voiceRoomInviteUpMicDialog2 = voiceRoomInviteUpMicDialog;
                                    Integer num = voiceRoomInviteUpMicDialog2.ivramyku;
                                    if (num != null) {
                                        ((VoiceRoomViewModel) voiceRoomInviteUpMicDialog2.adhwqgfj.getValue()).adhwqgfj(num.intValue());
                                    }
                                    voiceRoomInviteUpMicDialog2.dismissAllowingStateLoss();
                                } else {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_chat_call_permission_error));
                                }
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                }
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_invite_up_mic, viewGroup, false);
        ConstraintLayout constraintLayout = constraintLayoutInflate;
        int i = R.id.iv_close;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close, constraintLayoutInflate) != null) {
            i = R.id.success;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.success, constraintLayoutInflate) != null) {
                i = R.id.topFl;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.topFl, constraintLayoutInflate) != null) {
                    i = R.id.tvCancel;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tvConfirm;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, constraintLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.tvMessage;
                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMessage, constraintLayoutInflate);
                            if (textViewIcdkqoxt3 != null) {
                                i = R.id.tvTips;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, constraintLayoutInflate) != null) {
                                    return new rykwsojt.ameqpsol(constraintLayout, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((VoiceRoomViewModel) this.adhwqgfj.getValue()).vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomInviteUpMicDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r3) {
                SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                String strIvramyku = r3.ivramyku();
                if (strIvramyku == null) {
                    strIvramyku = "";
                }
                vmkneqpoVar.getClass();
                SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(strIvramyku);
                if (seatsTypeVmkneqpo != null) {
                    VoiceRoomInviteUpMicDialog voiceRoomInviteUpMicDialog = VoiceRoomInviteUpMicDialog.this;
                    SeatsType seatsType = voiceRoomInviteUpMicDialog.ikhwpfjl;
                    if (seatsType == null) {
                        voiceRoomInviteUpMicDialog.ikhwpfjl = seatsTypeVmkneqpo;
                    } else if (seatsType != seatsTypeVmkneqpo) {
                        voiceRoomInviteUpMicDialog.dismissAllowingStateLoss();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}