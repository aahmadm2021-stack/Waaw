package com.voiceroom.ui.dialog.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.irdyhqob;
import irahqgxt.rayksgxt;
import irckwqgf.rmykpgbt;
import kotlin.cdhnwfbx;
import rykwsojt.vdwqojbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class ExitVoiceRoomPreviewDialog extends BaseDialogFragment<vdwqojbx> {
    public final void bindData() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vdwqojbx) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroomPreview.ExitVoiceRoomPreviewDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ExitVoiceRoomPreviewDialog exitVoiceRoomPreviewDialog = ExitVoiceRoomPreviewDialog.this;
                exitVoiceRoomPreviewDialog.dismissAllowingStateLoss();
                rmkpgoxt.cmnpsoju.cmnpsoju().adhwqgfj(new rayksgxt(false));
                FragmentActivity activity = exitVoiceRoomPreviewDialog.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vdwqojbx) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroomPreview.ExitVoiceRoomPreviewDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ExitVoiceRoomPreviewDialog exitVoiceRoomPreviewDialog = ExitVoiceRoomPreviewDialog.this;
                exitVoiceRoomPreviewDialog.dismissAllowingStateLoss();
                rmkpgoxt.cmnpsoju.cmnpsoju().adhwqgfj(new rayksgxt(true));
                FragmentActivity activity = exitVoiceRoomPreviewDialog.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        irdyhqob.vmkneqpo vmkneqpoVar = irdyhqob.vmkneqpo;
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        adkhejbu.vmkneqpo vmkneqpoVarVmkneqpo = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo();
        vmkneqpoVar.getClass();
        return irdyhqob.vmkneqpo.vmkneqpo(vmkneqpoVarVmkneqpo, 192.0f);
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_voice_room_exit_preview, viewGroup, false);
        int i = R.id.tips;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tips, linearLayoutInflate) != null) {
            i = R.id.tv_cancel;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cancel, linearLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_confirm;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, linearLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.vertical_line;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vertical_line, linearLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        return new vdwqojbx(linearLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}