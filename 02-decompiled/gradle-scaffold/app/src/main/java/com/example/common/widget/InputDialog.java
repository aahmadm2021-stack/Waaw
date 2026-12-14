package com.example.common.widget;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.ircmdwst;
import android.app.Dialog;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import kotlin.jvm.internal.cdhnwfbx;

public final class InputDialog extends BaseDialogFragment<ircmdwst> {

    public static final /* synthetic */ int f٧٨٢٨rayksgxt = 0;

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() {
        String string;
        Window window;
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("key_title", 0) : 0;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("key_default_value")) == null) {
            string = "";
        }
        Bundle arguments3 = getArguments();
        int i2 = arguments3 != null ? arguments3.getInt("key_max_length") : Integer.MAX_VALUE;
        this.mBinding.ivramyku.setText(i);
        this.mBinding.cmnpsoju.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i2)});
        this.mBinding.cmnpsoju.setText(string);
        final int i3 = 0;
        this.mBinding.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.widget.cmdkheqj

            public final /* synthetic */ InputDialog f٨٠٠٨ivramyku;

            {
                this.f٨٠٠٨ivramyku = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                InputDialog inputDialog = this.f٨٠٠٨ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = InputDialog.f٧٨٢٨rayksgxt;
                        inputDialog.dismiss();
                        break;
                    default:
                        int i5 = InputDialog.f٧٨٢٨rayksgxt;
                        cdhnwfbx.adhwqgfj(inputDialog, "this$0");
                        break;
                }
            }
        });
        final int i4 = 1;
        this.mBinding.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.example.common.widget.cmdkheqj

            public final /* synthetic */ InputDialog f٨٠٠٨ivramyku;

            {
                this.f٨٠٠٨ivramyku = this;
            }

            public final void onClick(View view) throws IllegalStateException, IllegalArgumentException {
                InputDialog inputDialog = this.f٨٠٠٨ivramyku;
                switch (i4) {
                    case 0:
                        int i5 = InputDialog.f٧٨٢٨rayksgxt;
                        inputDialog.dismiss();
                        break;
                    default:
                        int i6 = InputDialog.f٧٨٢٨rayksgxt;
                        cdhnwfbx.adhwqgfj(inputDialog, "this$0");
                        break;
                }
            }
        });
        EditText editText = this.mBinding.cmnpsoju;
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(5);
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final int getGravity() {
        return 80;
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_input, viewGroup, false);
        int i = R.id.edt_input;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edt_input, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.tv_cancel;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cancel, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_commit;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_commit, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.tv_title;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        return new ircmdwst(constraintLayoutInflate, editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}