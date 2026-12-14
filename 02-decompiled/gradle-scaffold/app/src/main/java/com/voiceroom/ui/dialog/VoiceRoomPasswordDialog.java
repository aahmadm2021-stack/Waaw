package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.http.RetrofitManager2;
import rcmqpgjt.akwqpsfx;
import rykwsojt.acmynblt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPasswordDialog extends BaseDialogFragment<acmynblt> {
    public String ivramyku;
    public String rayksgxt;

    public final void bindData() {
        Bundle arguments = getArguments();
        this.rayksgxt = arguments != null ? arguments.getString("roomId") : null;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("type") : null;
        this.ivramyku = string;
        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(string, "SET") && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.rayksgxt, com.example.common.utils.rcmdsgjl.ameqpsol)) {
            dismissAllowingStateLoss();
            EnterVoiceRoomUtils.rayksgxt((String) null, true, (irckwqgf.vmkneqpo) null);
            return;
        }
        String str = this.rayksgxt;
        if (str == null || str.length() == 0) {
            ((acmynblt) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_dialog_password_set));
            ((acmynblt) ((BaseDialogFragment) this).mBinding).ameqpsol.setVisibility(8);
        } else {
            ((acmynblt) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_dialog_password_enter));
            ((acmynblt) ((BaseDialogFragment) this).mBinding).ameqpsol.setVisibility(0);
            acdywgoj.rayksgxt.neqsfblt(new Object[]{this.rayksgxt}, 1, StringExtKt.rayksgxt(R.string.text_id_format), ((acmynblt) ((BaseDialogFragment) this).mBinding).ameqpsol);
        }
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((acmynblt) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomPasswordDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomPasswordDialog voiceRoomPasswordDialog = VoiceRoomPasswordDialog.this;
                String string2 = ((acmynblt) ((BaseDialogFragment) voiceRoomPasswordDialog).mBinding).cmnpsoju.getText().toString();
                if (string2.length() != 0) {
                    if (kotlin.text.rachnptu.rmdnweqx(voiceRoomPasswordDialog.ivramyku, "SET", false)) {
                        voiceRoomPasswordDialog.mdkepoxu(string2);
                    } else {
                        voiceRoomPasswordDialog.iadhwegf(string2);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((acmynblt) ((BaseDialogFragment) this).mBinding).cmnpsoju.addTextChangedListener(new vmkneqpo());
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_password, viewGroup, false);
        int i = R.id.edit_dialog_room_password;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edit_dialog_room_password, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.tv_dialog_room_password_id;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_room_password_id, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_dialog_room_password_title;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_room_password_title, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.voice_room_btn_room_password_confirm;
                    Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_room_password_confirm, constraintLayoutInflate);
                    if (buttonIcdkqoxt != null) {
                        return new acmynblt(constraintLayoutInflate, editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, buttonIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf(String str) {
        final String str2 = this.rayksgxt;
        if (str2 != null) {
            rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().rcdynwpb(str2, str), new irckwqgf.rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomPasswordDialog$checkoutVoiceRoomState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                    this.rayksgxt.dismissAllowingStateLoss();
                    EnterVoiceRoomUtils.ivramyku(str2, (irckwqgf.vmkneqpo) null);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomPasswordDialog$checkoutVoiceRoomState$1$2
                @Override // irckwqgf.cdhnwfbx
                public final kotlin.cdhnwfbx invoke(Integer num, String str3) {
                    ((Number) num).intValue();
                    String msg = str3;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, null, true, null, 52), ((BaseDialogFragment) this).mCompositeDisposable);
        }
    }

    public final void mdkepoxu(String str) {
        String str2 = this.rayksgxt;
        if (str2 != null) {
            rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().icmykgfx(str2, str), new irckwqgf.rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomPasswordDialog$setPassword$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                    this.rayksgxt.dismissAllowingStateLoss();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomPasswordDialog$setPassword$1$2
                @Override // irckwqgf.cdhnwfbx
                public final kotlin.cdhnwfbx invoke(Integer num, String str3) {
                    ((Number) num).intValue();
                    String msg = str3;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }, null, true, null, 52), ((BaseDialogFragment) this).mCompositeDisposable);
        }
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        Context context = window.getContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(context, "context");
        window.setLayout((int) ((295.0f * context.getResources().getDisplayMetrics().density) + 0.5f), getScreenHeightProportion());
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            ((acmynblt) ((BaseDialogFragment) VoiceRoomPasswordDialog.this).mBinding).ivramyku.setEnabled(String.valueOf(editable).length() > 0);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}