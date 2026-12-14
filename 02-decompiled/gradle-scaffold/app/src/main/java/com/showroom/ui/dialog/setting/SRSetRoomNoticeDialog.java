package com.showroom.ui.dialog.setting;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import dykhpgtu.idynwqps;
import irckwqgf.rmykpgbt;
import kotlin.cdhnwfbx;
import kotlin.text.rcmdsgjl;
import mdhnqpfx.ikhwpfjl;

public final class SRSetRoomNoticeDialog extends BaseDialogFragment<idynwqps> {
    public String ivramyku = "";
    public rmykpgbt<? super String, cdhnwfbx> rayksgxt;

    public final void bindData() {
        EditText editText = ((idynwqps) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        editText.addTextChangedListener(new vmkneqpo(editText, this, 1));
        ((idynwqps) ((BaseDialogFragment) this).mBinding).cmnpsoju.setText(this.ivramyku);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((idynwqps) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.showroom.ui.dialog.setting.SRSetRoomNoticeDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRSetRoomNoticeDialog sRSetRoomNoticeDialog = SRSetRoomNoticeDialog.this;
                String string = ((idynwqps) ((BaseDialogFragment) sRSetRoomNoticeDialog).mBinding).cmnpsoju.getText().toString();
                if (string.length() <= 0 || rcmdsgjl.mdeqsofl(string).toString().length() <= 0) {
                    ikhwpfjl.cmnpsoju(sRSetRoomNoticeDialog.getString(R.string.text_please_fill_in));
                } else {
                    rmykpgbt<? super String, cdhnwfbx> rmykpgbtVar = sRSetRoomNoticeDialog.rayksgxt;
                    if (rmykpgbtVar != null) {
                        rmykpgbtVar.invoke(string);
                    }
                    sRSetRoomNoticeDialog.dismissAllowingStateLoss();
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_set_room_notice, viewGroup, false);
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
                            return new idynwqps(editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf(FragmentManager fragmentManager, String str, rmykpgbt<? super String, cdhnwfbx> rmykpgbtVar) {
        this.ivramyku = str;
        this.rayksgxt = rmykpgbtVar;
        super.show(fragmentManager, "SRSetRoomNoticeDialog");
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}