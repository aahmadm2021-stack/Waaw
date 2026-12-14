package com.example.common.view.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.vmnepjlt;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import kotlin.jvm.internal.Lambda;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */

public final class VoiceRoomTipsDialog extends BaseDialogFragment<vmnepjlt> {

    public Lambda f٧٤١٨adhwqgfj;

    public Lambda f٧٤١٩ivramyku;

    public final int f٧٤٢٠rayksgxt;

    public VoiceRoomTipsDialog(int i) {
        this.f٧٤٢٠rayksgxt = i;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() {
        if (this.f٧٤٢٠rayksgxt == 0) {
            this.mBinding.ivramyku.setText(R.string.text_tips);
            this.mBinding.rayksgxt.setText(R.string.text_room_follow);
        }
        final int i = 0;
        this.mBinding.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.view.dialog.rweobxtu

            public final /* synthetic */ VoiceRoomTipsDialog f٧٤٧١ivramyku;

            {
                this.f٧٤٧١ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        VoiceRoomTipsDialog voiceRoomTipsDialog = this.f٧٤٧١ivramyku;
                        Lambda lambda = voiceRoomTipsDialog.f٧٤١٩ivramyku;
                        if (lambda != null) {
                            lambda.invoke();
                        }
                        voiceRoomTipsDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        VoiceRoomTipsDialog voiceRoomTipsDialog2 = this.f٧٤٧١ivramyku;
                        Lambda lambda2 = voiceRoomTipsDialog2.f٧٤١٨adhwqgfj;
                        if (lambda2 != null) {
                            lambda2.invoke();
                        }
                        voiceRoomTipsDialog2.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.mBinding.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.view.dialog.rweobxtu

            public final /* synthetic */ VoiceRoomTipsDialog f٧٤٧١ivramyku;

            {
                this.f٧٤٧١ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        VoiceRoomTipsDialog voiceRoomTipsDialog = this.f٧٤٧١ivramyku;
                        Lambda lambda = voiceRoomTipsDialog.f٧٤١٩ivramyku;
                        if (lambda != null) {
                            lambda.invoke();
                        }
                        voiceRoomTipsDialog.dismissAllowingStateLoss();
                        break;
                    default:
                        VoiceRoomTipsDialog voiceRoomTipsDialog2 = this.f٧٤٧١ivramyku;
                        Lambda lambda2 = voiceRoomTipsDialog2.f٧٤١٨adhwqgfj;
                        if (lambda2 != null) {
                            lambda2.invoke();
                        }
                        voiceRoomTipsDialog2.dismissAllowingStateLoss();
                        break;
                }
            }
        });
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_tips, viewGroup, false);
        int i = R.id.btn_dialog_anim_set_confirm;
        Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_anim_set_confirm, constraintLayoutInflate);
        if (buttonIcdkqoxt != null) {
            i = R.id.btn_dialog_tips_cancel;
            Button buttonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_tips_cancel, constraintLayoutInflate);
            if (buttonIcdkqoxt2 != null) {
                i = R.id.tv_dialog_tips_content;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_tips_content, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tv_dialog_tips_title;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_tips_title, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        return new vmnepjlt(constraintLayoutInflate, buttonIcdkqoxt, buttonIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol() - com.example.common.utils.ikhwpfjl.vmkneqpo(28.0f), getScreenHeightProportion());
    }

    public final void vrahqpbl(FragmentManager fragmentManager) {
        super.show(fragmentManager, "VoiceRoomTipsDialog");
    }
}