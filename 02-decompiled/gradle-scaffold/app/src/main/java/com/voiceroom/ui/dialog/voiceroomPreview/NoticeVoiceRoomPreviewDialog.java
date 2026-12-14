package com.voiceroom.ui.dialog.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.ikhwpfjl;
import kotlin.jvm.internal.cdhnwfbx;
import rykwsojt.ivramyku;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class NoticeVoiceRoomPreviewDialog extends BaseDialogFragment<ivramyku> {
    public final void bindData() {
        ((ivramyku) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 29));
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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_voiceroom_background_notice, viewGroup, false);
        int i = R.id.btn_dialog_confirm;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_confirm, linearLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tv_dialog_message;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_message, linearLayoutInflate) != null) {
                i = R.id.tv_dialog_title;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_title, linearLayoutInflate) != null) {
                    return new ivramyku(linearLayoutInflate, textViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(ikhwpfjl.vmkneqpo(295.0f), getScreenHeightProportion());
    }
}