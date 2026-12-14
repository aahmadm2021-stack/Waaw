package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import rykwsojt.ryheqobl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomChatInputDialog extends BaseDialogFragment<ryheqobl> {
    public boolean adhwqgfj;
    public final ViewModelLazy ivramyku;
    public final String rayksgxt;

    public VoiceRoomChatInputDialog() {
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomChatInputDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomChatInputDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
    }

    public static void vrahqpbl(VoiceRoomChatInputDialog this$0) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
        ImageView imageView = ((ryheqobl) ((BaseDialogFragment) this$0).mBinding).ameqpsol;
        imageView.setSelected(!imageView.isSelected());
    }

    public final void bindData() {
        Window window;
        boolean z = this.adhwqgfj;
        String str = this.rayksgxt;
        if (z) {
            if (str != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#F7AB00")), 0, str.length(), 33);
                ((ryheqobl) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(spannableStringBuilder);
                Editable text = ((ryheqobl) ((BaseDialogFragment) this).mBinding).rayksgxt.getText();
                if (text != null) {
                    text.append("\t");
                }
            }
        } else if (str != null) {
            ((ryheqobl) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(str);
        }
        mdkepoxu();
        AppCompatEditText appCompatEditText = ((ryheqobl) ((BaseDialogFragment) this).mBinding).rayksgxt;
        appCompatEditText.setFocusable(true);
        appCompatEditText.setFocusableInTouchMode(true);
        appCompatEditText.requestFocus();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(5);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_voice_room_chat_input, viewGroup, false);
        int i = R.id.ll_bottom_layout;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_bottom_layout, constraintLayoutInflate) != null) {
            i = R.id.voice_room_btn_dialog_voice_room_chat_input;
            Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_dialog_voice_room_chat_input, constraintLayoutInflate);
            if (buttonIcdkqoxt != null) {
                i = R.id.voice_room_edit_dialog_voice_room_chat_danmu;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_edit_dialog_voice_room_chat_danmu, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.voice_room_edit_dialog_voice_room_chat_input;
                    AppCompatEditText appCompatEditTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_edit_dialog_voice_room_chat_input, constraintLayoutInflate);
                    if (appCompatEditTextIcdkqoxt != null) {
                        i = R.id.voice_room_ibtn_dialog_voice_room_chat_input;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ibtn_dialog_voice_room_chat_input, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            return new ryheqobl(constraintLayoutInflate, buttonIcdkqoxt, imageViewIcdkqoxt, appCompatEditTextIcdkqoxt, textViewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void mdkepoxu() {
        ((ryheqobl) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new vrmdykex(this, 2));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ryheqobl) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomChatInputDialog$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomChatInputDialog voiceRoomChatInputDialog = this.rayksgxt;
                ((VoiceRoomViewModel) voiceRoomChatInputDialog.ivramyku.getValue()).vrdkhpbx(String.valueOf(((ryheqobl) ((BaseDialogFragment) voiceRoomChatInputDialog).mBinding).rayksgxt.getText()), voiceRoomChatInputDialog.adhwqgfj ? voiceRoomChatInputDialog.rayksgxt : null, ((ryheqobl) ((BaseDialogFragment) voiceRoomChatInputDialog).mBinding).ameqpsol.isSelected() ? "barrage" : null);
                voiceRoomChatInputDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ryheqobl) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomChatInputDialog$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((ryheqobl) ((BaseDialogFragment) this).mBinding).ivramyku.setEnabled(false);
        ((ryheqobl) ((BaseDialogFragment) this).mBinding).rayksgxt.addTextChangedListener(new com.example.common.utils.rmykpgbt(this, 2));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vcdkgjlt(FragmentManager fragmentManager) {
        super.show(fragmentManager, "VoiceRoomChatInputDialog");
    }

    public VoiceRoomChatInputDialog(String str, boolean z) {
        this();
        this.rayksgxt = str;
        this.adhwqgfj = z;
    }

    public /* synthetic */ VoiceRoomChatInputDialog(String str, boolean z, int i, kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        this(str, (i & 2) != 0 ? false : z);
    }
}