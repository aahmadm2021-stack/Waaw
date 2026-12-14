package com.voiceroom.ui.dialog.voiceroom;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import kotlin.jvm.internal.cdhnwfbx;
import rykwsojt.icdyhqxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTipDialog extends BaseDialogFragment<icdyhqxu> {
    public final void bindData() {
        ((icdyhqxu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new vmkneqpo(this, 1));
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_tip, (ViewGroup) null, false);
        int i = R.id.nsv_voice_room_tip;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsv_voice_room_tip, constraintLayoutInflate) != null) {
            i = R.id.tv_voice_room_commit;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_commit, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_voice_room_tip;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_tip, constraintLayoutInflate) != null) {
                    return new icdyhqxu(constraintLayoutInflate, textViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.vmkneqpo(295.0f), getScreenHeightProportion());
    }
}