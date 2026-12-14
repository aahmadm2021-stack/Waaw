package com.voiceroom.ui.dialog.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import rykwsojt.rayksgxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class ConfirmVoiceRoomPreviewDialog extends BaseDialogFragment<rayksgxt> {
    public Lambda adhwqgfj;
    public boolean ikhwpfjl = true;
    public String ivramyku;
    public String rayksgxt;

    public final void bindData() {
        String str = this.rayksgxt;
        if (str != null) {
            ((rayksgxt) ((BaseDialogFragment) this).mBinding).ivramyku.setText(str);
        }
        String str2 = this.ivramyku;
        if (str2 != null) {
            ((rayksgxt) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(str2);
        }
        ((rayksgxt) ((BaseDialogFragment) this).mBinding).cmnpsoju.setVisibility(this.ikhwpfjl ? 0 : 8);
        final int i = 0;
        ((rayksgxt) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroomPreview.vmkneqpo
            public final /* synthetic */ ConfirmVoiceRoomPreviewDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        ConfirmVoiceRoomPreviewDialog confirmVoiceRoomPreviewDialog = this.ivramyku;
                        Serializable serializable = confirmVoiceRoomPreviewDialog.adhwqgfj;
                        if (serializable != null) {
                            serializable.invoke();
                        }
                        confirmVoiceRoomPreviewDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((rayksgxt) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroomPreview.vmkneqpo
            public final /* synthetic */ ConfirmVoiceRoomPreviewDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        ConfirmVoiceRoomPreviewDialog confirmVoiceRoomPreviewDialog = this.ivramyku;
                        Serializable serializable = confirmVoiceRoomPreviewDialog.adhwqgfj;
                        if (serializable != null) {
                            serializable.invoke();
                        }
                        confirmVoiceRoomPreviewDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_voiceroom_background, viewGroup, false);
        int i = R.id.btn_dialog_cancel;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_cancel, linearLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.btn_dialog_confirm;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_confirm, linearLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tv_dialog_message;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_message, linearLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    i = R.id.tv_dialog_title;
                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_title, linearLayoutInflate);
                    if (textViewIcdkqoxt4 != null) {
                        return new rayksgxt(linearLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }
}