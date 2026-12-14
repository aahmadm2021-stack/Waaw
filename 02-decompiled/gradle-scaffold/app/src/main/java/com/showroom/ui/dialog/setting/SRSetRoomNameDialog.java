package com.showroom.ui.dialog.setting;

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
import dykhpgtu.iramdesf;
import irckwqgf.rmykpgbt;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.text.rcmdsgjl;
import mdhnqpfx.ikhwpfjl;

public final class SRSetRoomNameDialog extends BaseDialogFragment<iramdesf> {
    public String ivramyku = "";
    public Lambda rayksgxt;

    public static void vrahqpbl(SRSetRoomNameDialog sRSetRoomNameDialog) {
        EditText editText = ((iramdesf) ((BaseDialogFragment) sRSetRoomNameDialog).mBinding).cmnpsoju;
        editText.requestFocus();
        Object systemService = editText.getContext().getSystemService("input_method");
        cdhnwfbx.rayksgxt(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(editText, 1);
    }

    public final void bindData() {
        EditText editText = ((iramdesf) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        editText.addTextChangedListener(new vmkneqpo(editText, this, 0));
        ((iramdesf) ((BaseDialogFragment) this).mBinding).cmnpsoju.setText(this.ivramyku);
        ((iramdesf) ((BaseDialogFragment) this).mBinding).ivramyku.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 8));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((iramdesf) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.setting.SRSetRoomNameDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRSetRoomNameDialog sRSetRoomNameDialog = SRSetRoomNameDialog.this;
                String string = ((iramdesf) ((BaseDialogFragment) sRSetRoomNameDialog).mBinding).cmnpsoju.getText().toString();
                if (string.length() <= 0 || rcmdsgjl.mdeqsofl(string).toString().length() <= 0) {
                    ikhwpfjl.cmnpsoju(sRSetRoomNameDialog.getString(R.string.text_please_fill_in));
                } else {
                    Serializable serializable = sRSetRoomNameDialog.rayksgxt;
                    if (serializable != null) {
                        serializable.invoke(string);
                    }
                    sRSetRoomNameDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_set_room_name, viewGroup, false);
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
                                return new iramdesf(constraintLayoutInflate, editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void mdkepoxu(FragmentManager fragmentManager, String str, rmykpgbt<? super String, kotlin.cdhnwfbx> rmykpgbtVar) {
        this.ivramyku = str;
        this.rayksgxt = (Lambda) rmykpgbtVar;
        super.show(fragmentManager, "SRSetRoomNameDialog");
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}