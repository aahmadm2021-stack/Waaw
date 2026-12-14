package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import dykhpgtu.akwqpsfx;
import kotlin.jvm.internal.cdhnwfbx;

public final class SRRoomWarningDialog extends BaseDialogFragment<akwqpsfx> {
    public String rayksgxt = "";

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        TextView textView = ((akwqpsfx) ((BaseDialogFragment) this).mBinding).ameqpsol;
        String str = this.rayksgxt;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        ((akwqpsfx) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 5));
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_room_warning, (ViewGroup) null, false);
        LinearLayout linearLayout = linearLayoutInflate;
        int i = R.id.ivWarning;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivWarning, linearLayoutInflate) != null) {
            i = R.id.tipsScroll;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tipsScroll, linearLayoutInflate) != null) {
                i = R.id.tvConfirm;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, linearLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tvMessage;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMessage, linearLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.warningTitle;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.warningTitle, linearLayoutInflate) != null) {
                            return new akwqpsfx(linearLayout, textViewIcdkqoxt, textViewIcdkqoxt2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
    }
}