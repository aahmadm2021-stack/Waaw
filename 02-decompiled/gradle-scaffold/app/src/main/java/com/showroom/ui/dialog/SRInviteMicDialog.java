package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.hnqsgjbt;
import dykhpgtu.cdhnwfbx;
import irckwqgf.rmykpgbt;

public final class SRInviteMicDialog extends BaseDialogFragment<cdhnwfbx> {
    public final void bindData() {
        hnqsgjbt.ameqpsol(((cdhnwfbx) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRInviteMicDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                Fragment fragmentIvhgbltu;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRInviteMicDialog sRInviteMicDialog = SRInviteMicDialog.this;
                FragmentManager parentFragmentManager = sRInviteMicDialog.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                if (!parentFragmentManager.imykhjxu() && ((fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/inviteMicUser")) == null || !fragmentIvhgbltu.isAdded())) {
                    ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_showroom/dialog/inviteMicUser", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_showroom/dialog/inviteMicUser");
                }
                sRInviteMicDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((cdhnwfbx) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRInviteMicDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRInviteMicDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_invite_mic, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.btnCancel;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btnCancel, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tvInviteToMic;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvInviteToMic, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.vBackground;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vBackground, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.vDivider;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vDivider, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            return new cdhnwfbx(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt, viewIcdkqoxt2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}