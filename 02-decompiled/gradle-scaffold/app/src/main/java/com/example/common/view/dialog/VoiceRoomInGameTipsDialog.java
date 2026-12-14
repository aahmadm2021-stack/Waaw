package com.example.common.view.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.EnterVoiceRoomUtils;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 */

public final class VoiceRoomInGameTipsDialog extends BaseDialogFragment<akeqsjxt.rachnptu> {

    public String f٧٤١٧rayksgxt;

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() {
        Bundle arguments = getArguments();
        this.f٧٤١٧rayksgxt = arguments != null ? arguments.getString("roomId") : null;
        final int i = 0;
        this.mBinding.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.view.dialog.rkepsjbu

            public final /* synthetic */ VoiceRoomInGameTipsDialog f٧٤٦٧ivramyku;

            {
                this.f٧٤٦٧ivramyku = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                switch (i) {
                    case 0:
                        this.f٧٤٦٧ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        VoiceRoomInGameTipsDialog voiceRoomInGameTipsDialog = this.f٧٤٦٧ivramyku;
                        String str = voiceRoomInGameTipsDialog.f٧٤١٧rayksgxt;
                        if (str != null) {
                            FragmentManager parentFragmentManager = voiceRoomInGameTipsDialog.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, str, "", null, null, 24);
                        }
                        voiceRoomInGameTipsDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.mBinding.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.view.dialog.rkepsjbu

            public final /* synthetic */ VoiceRoomInGameTipsDialog f٧٤٦٧ivramyku;

            {
                this.f٧٤٦٧ivramyku = this;
            }

            public final void onClick(View view) throws IllegalStateException {
                switch (i2) {
                    case 0:
                        this.f٧٤٦٧ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        VoiceRoomInGameTipsDialog voiceRoomInGameTipsDialog = this.f٧٤٦٧ivramyku;
                        String str = voiceRoomInGameTipsDialog.f٧٤١٧rayksgxt;
                        if (str != null) {
                            FragmentManager parentFragmentManager = voiceRoomInGameTipsDialog.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, str, "", null, null, 24);
                        }
                        voiceRoomInGameTipsDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_in_game, viewGroup, false);
        int i = R.id.btn_dialog_anim_set_confirm;
        Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_anim_set_confirm, constraintLayoutInflate);
        if (buttonIcdkqoxt != null) {
            i = R.id.btn_dialog_tips_cancel;
            Button buttonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_tips_cancel, constraintLayoutInflate);
            if (buttonIcdkqoxt2 != null) {
                i = R.id.tv_dialog_tips_content;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_tips_content, constraintLayoutInflate) != null) {
                    i = R.id.tv_dialog_tips_title;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_tips_title, constraintLayoutInflate) != null) {
                        return new akeqsjxt.rachnptu(constraintLayoutInflate, buttonIcdkqoxt, buttonIcdkqoxt2);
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
        window.setLayout(com.example.common.utils.ikhwpfjl.vmkneqpo(264.0f), getScreenHeightProportion());
    }
}