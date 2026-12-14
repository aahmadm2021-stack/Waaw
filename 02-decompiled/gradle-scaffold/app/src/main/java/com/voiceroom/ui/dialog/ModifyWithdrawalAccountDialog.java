package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import java.io.Serializable;
import kotlin.jvm.internal.Lambda;
import rykwsojt.ivacdwgj;

public final class ModifyWithdrawalAccountDialog extends BaseDialogFragment<ivacdwgj> {
    public static final vmkneqpo ivramyku = new vmkneqpo(null);
    public Lambda rayksgxt;

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void vmkneqpo(FragmentManager fragmentManager, String defaultValue, int i, irckwqgf.cdhnwfbx cdhnwfbxVar) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(defaultValue, "defaultValue");
            ModifyWithdrawalAccountDialog modifyWithdrawalAccountDialog = new ModifyWithdrawalAccountDialog();
            Bundle bundle = new Bundle();
            bundle.putInt("key_title", i);
            bundle.putString("key_default_value", defaultValue);
            modifyWithdrawalAccountDialog.setArguments(bundle);
            modifyWithdrawalAccountDialog.rayksgxt = (Lambda) cdhnwfbxVar;
            com.example.common.utils.rcmdsgjl.rmdnweqx(modifyWithdrawalAccountDialog, fragmentManager, "ModifyWithdrawalAccountDialog");
        }
    }

    public static void vrahqpbl(ModifyWithdrawalAccountDialog modifyWithdrawalAccountDialog) {
        Serializable serializable = modifyWithdrawalAccountDialog.rayksgxt;
        if (serializable != null) {
            serializable.invoke(((ivacdwgj) ((BaseDialogFragment) modifyWithdrawalAccountDialog).mBinding).cmnpsoju.getText().toString(), modifyWithdrawalAccountDialog);
        }
    }

    public final void bindData() {
        String string;
        Window window;
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt("key_title", 0) : 0;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("key_default_value")) == null) {
            string = "";
        }
        ((ivacdwgj) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(i);
        ((ivacdwgj) ((BaseDialogFragment) this).mBinding).cmnpsoju.setText(string);
        ((ivacdwgj) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new vrmdykex(this, 0));
        EditText editText = ((ivacdwgj) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_modify_account_withdrawal_account, viewGroup, false);
        int i = R.id.ed_voice_room_modify_withdrawal_account_number;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_voice_room_modify_withdrawal_account_number, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.tv_voice_room_modify_withdrawal_account_commit;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_modify_withdrawal_account_commit, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_voice_room_modify_withdrawal_account_tip;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_modify_withdrawal_account_tip, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    return new ivacdwgj(editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}