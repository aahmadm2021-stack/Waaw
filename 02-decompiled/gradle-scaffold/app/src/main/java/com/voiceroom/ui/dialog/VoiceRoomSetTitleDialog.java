package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;
import rykwsojt.dkhefjbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomSetTitleDialog extends BaseDialogFragment<dkhefjbx> {
    public String ivramyku = "";
    public Lambda rayksgxt;

    public static void vrahqpbl(VoiceRoomSetTitleDialog voiceRoomSetTitleDialog) {
        EditText editText = ((dkhefjbx) ((BaseDialogFragment) voiceRoomSetTitleDialog).mBinding).cmnpsoju;
        editText.requestFocus();
        Object systemService = editText.getContext().getSystemService("input_method");
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(editText, 1);
    }

    public final void bindData() {
        EditText editText = ((dkhefjbx) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        editText.addTextChangedListener(new com.showroom.ui.dialog.setting.vmkneqpo(editText, this, 4));
        ((dkhefjbx) ((BaseDialogFragment) this).mBinding).cmnpsoju.setText(this.ivramyku);
        ((dkhefjbx) ((BaseDialogFragment) this).mBinding).ivramyku.setOnClickListener(new vrmdykex(this, 7));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dkhefjbx) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomSetTitleDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomSetTitleDialog voiceRoomSetTitleDialog = VoiceRoomSetTitleDialog.this;
                String string = ((dkhefjbx) ((BaseDialogFragment) voiceRoomSetTitleDialog).mBinding).cmnpsoju.getText().toString();
                if (string.length() > 0) {
                    Serializable serializable = voiceRoomSetTitleDialog.rayksgxt;
                    if (serializable != null) {
                        serializable.invoke(string);
                    }
                    voiceRoomSetTitleDialog.dismiss();
                } else {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(voiceRoomSetTitleDialog.getString(R.string.voiceroom_tips_input));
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_name_set, viewGroup, false);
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
                            i = R.id.v_bg_edit_text;
                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_bg_edit_text, constraintLayoutInflate);
                            if (viewIcdkqoxt != null) {
                                return new dkhefjbx(constraintLayoutInflate, editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void mdkepoxu(FragmentManager fragmentManager, String oldText, irckwqgf.rmykpgbt<? super String, kotlin.cdhnwfbx> rmykpgbtVar) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(oldText, "oldText");
        this.ivramyku = oldText;
        this.rayksgxt = (Lambda) rmykpgbtVar;
        super.show(fragmentManager, "VoiceRoomSetTitleDialog");
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}