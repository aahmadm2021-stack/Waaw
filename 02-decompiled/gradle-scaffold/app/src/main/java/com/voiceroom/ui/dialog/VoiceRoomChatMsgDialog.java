package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.ui.fragment.chat.VoiceRoomChatFragment;
import rykwsojt.vakesoft;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomChatMsgDialog extends BaseDialogFragment<vakesoft> {
    public final ChatContentFragment rayksgxt = new ChatContentFragment();

    public static final class ChatContentFragment extends VoiceRoomChatFragment {
    }

    public final void bindData() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = acdywgoj.rayksgxt.ivramyku(childFragmentManager, childFragmentManager);
        vmkneqpoVarIvramyku.ikhwpfjl(R.id.fl_fragment, this.rayksgxt, (String) null);
        vmkneqpoVarIvramyku.vrdkhpbx();
        ((vakesoft) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new vrmdykex(this, 3));
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return com.example.common.utils.ikhwpfjl.vmkneqpo(400.0f);
    }

    public final float getVerticalMovement() {
        return -50.0f;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_chat_msg, viewGroup, false);
        int i = R.id.blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.fl_fragment;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_fragment, constraintLayoutInflate) != null) {
                i = R.id.iv_close;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    return new vakesoft(constraintLayoutInflate, viewIcdkqoxt, imageViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onStart() {
        Window window;
        WindowManager.LayoutParams attributes;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        attributes.dimAmount = 0.0f;
        Dialog dialog2 = getDialog();
        Window window2 = dialog2 != null ? dialog2.getWindow() : null;
        if (window2 == null) {
            return;
        }
        window2.setAttributes(attributes);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}