package com.example.common.utils.domain;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.ikhwpfjl;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;

public final class DomainAnnouncementDialog extends BaseDialogFragment<ikhwpfjl> {

    public static final vmkneqpo f٧٠٩٨rayksgxt = new vmkneqpo(null);

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() {
        setCancelable(false);
        TextView textView = this.mBinding.rayksgxt;
        Bundle arguments = getArguments();
        textView.setText(arguments != null ? arguments.getString("title") : null);
        TextView textView2 = this.mBinding.ameqpsol;
        Bundle arguments2 = getArguments();
        textView2.setText(arguments2 != null ? arguments2.getString("content") : null);
        setCancelable(false);
        this.mBinding.cmnpsoju.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 0));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_announcement_domain, viewGroup, false);
        int i = R.id.btn_dialog_notice_confirm;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_notice_confirm, linearLayoutInflate);
        if (textViewIcdkqoxt != null) {
            LinearLayout linearLayout = linearLayoutInflate;
            int i2 = R.id.svTips;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svTips, linearLayoutInflate) != null) {
                i2 = R.id.tvTips;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, linearLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i2 = R.id.tvTitle;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, linearLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        return new ikhwpfjl(linearLayout, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                    }
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }
}