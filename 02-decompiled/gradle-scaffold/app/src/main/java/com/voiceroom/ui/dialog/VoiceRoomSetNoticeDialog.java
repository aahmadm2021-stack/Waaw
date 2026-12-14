package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import rykwsojt.rcmobxtu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomSetNoticeDialog extends BaseDialogFragment<rcmobxtu> {
    public String ivramyku = "";
    public irckwqgf.rmykpgbt<? super String, kotlin.cdhnwfbx> rayksgxt;

    public final void bindData() {
        EditText editText = ((rcmobxtu) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        editText.addTextChangedListener(new com.showroom.ui.dialog.setting.vmkneqpo(editText, this, 3));
        ((rcmobxtu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setText(this.ivramyku);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rcmobxtu) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomSetNoticeDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomSetNoticeDialog voiceRoomSetNoticeDialog = VoiceRoomSetNoticeDialog.this;
                String string = ((rcmobxtu) ((BaseDialogFragment) voiceRoomSetNoticeDialog).mBinding).cmnpsoju.getText().toString();
                if (string.length() > 0) {
                    irckwqgf.rmykpgbt<? super String, kotlin.cdhnwfbx> rmykpgbtVar = voiceRoomSetNoticeDialog.rayksgxt;
                    if (rmykpgbtVar != null) {
                        rmykpgbtVar.invoke(string);
                    }
                    voiceRoomSetNoticeDialog.dismiss();
                } else {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(voiceRoomSetNoticeDialog.getString(R.string.voiceroom_tips_input));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_notice_set, viewGroup, false);
        int i = R.id.edit_text;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edit_text, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.tv_confirm;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_count;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_count, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.tv_count_tip;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_count_tip, constraintLayoutInflate) != null) {
                        i = R.id.tv_title;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                            return new rcmobxtu(editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf(FragmentManager fragmentManager, String oldText, irckwqgf.rmykpgbt<? super String, kotlin.cdhnwfbx> rmykpgbtVar) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(oldText, "oldText");
        this.ivramyku = oldText;
        this.rayksgxt = rmykpgbtVar;
        super.show(fragmentManager, "VoiceRoomSetNoticeDialog");
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}