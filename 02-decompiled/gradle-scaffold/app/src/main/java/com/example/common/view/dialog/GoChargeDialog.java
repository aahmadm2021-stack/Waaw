package com.example.common.view.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;

public final class GoChargeDialog extends BaseDialogFragment<akeqsjxt.cdhnwfbx> {

    public String f٧٤١٣rayksgxt = "";

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() {
        final int i = 0;
        this.mBinding.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.view.dialog.cdhnwfbx

            public final /* synthetic */ GoChargeDialog f٧٤٢٤ivramyku;

            {
                this.f٧٤٢٤ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.f٧٤٢٤ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        GoChargeDialog goChargeDialog = this.f٧٤٢٤ivramyku;
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 0).navigation();
                        goChargeDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.mBinding.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.view.dialog.cdhnwfbx

            public final /* synthetic */ GoChargeDialog f٧٤٢٤ivramyku;

            {
                this.f٧٤٢٤ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.f٧٤٢٤ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        GoChargeDialog goChargeDialog = this.f٧٤٢٤ivramyku;
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 0).navigation();
                        goChargeDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_go_charge, viewGroup, false);
        int i = R.id.tvCancel;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tvConfirm;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tvMessage;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMessage, constraintLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    return new akeqsjxt.cdhnwfbx(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        String str = this.f٧٤١٣rayksgxt;
        if (str == null || str.length() <= 0) {
            return;
        }
        this.mBinding.rayksgxt.setText(this.f٧٤١٣rayksgxt);
    }
}