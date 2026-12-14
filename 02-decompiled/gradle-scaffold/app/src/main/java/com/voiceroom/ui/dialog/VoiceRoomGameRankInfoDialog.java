package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import dykhpgtu.ivknsgbu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGameRankInfoDialog extends BaseDialogFragment<ivknsgbu> {
    public final float getDimAmount() {
        return 0.5f;
    }

    public final int getScreenHeightProportion() {
        return getResources().getDimensionPixelSize(R.dimen.sw_249dp);
    }

    public final float getScreenWidthProportion() {
        return 0.86f;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_rank_info, viewGroup, false);
        int i = R.id.sv_content;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sv_content, constraintLayoutInflate) != null) {
            i = R.id.tv_content;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_content, constraintLayoutInflate) != null) {
                i = R.id.tv_title;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                    return new ivknsgbu(constraintLayoutInflate, 6);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void bindData() {
    }
}