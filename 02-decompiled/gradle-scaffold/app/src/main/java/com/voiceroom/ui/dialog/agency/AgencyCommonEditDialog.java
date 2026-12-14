package com.voiceroom.ui.dialog.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import irckwqgf.rmykpgbt;
import kotlin.cdhnwfbx;
import kotlin.text.rcmdsgjl;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.vcdkgjlt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyCommonEditDialog extends BaseDialogFragment<vcdkgjlt> {
    public rmykpgbt<? super String, cdhnwfbx> rayksgxt;
    public String ivramyku = "";
    public String adhwqgfj = "";

    public final void bindData() {
        ((vcdkgjlt) ((BaseDialogFragment) this).mBinding).rayksgxt.setText(this.adhwqgfj);
        ((vcdkgjlt) ((BaseDialogFragment) this).mBinding).cmnpsoju.setText(this.ivramyku);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vcdkgjlt) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyCommonEditDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyCommonEditDialog agencyCommonEditDialog = AgencyCommonEditDialog.this;
                String string = ((vcdkgjlt) ((BaseDialogFragment) agencyCommonEditDialog).mBinding).cmnpsoju.getText().toString();
                if (rcmdsgjl.mdeqsofl(string).toString().length() > 0) {
                    rmykpgbt<? super String, cdhnwfbx> rmykpgbtVar = agencyCommonEditDialog.rayksgxt;
                    if (rmykpgbtVar != null) {
                        rmykpgbtVar.invoke(rcmdsgjl.mdeqsofl(string).toString());
                    }
                    agencyCommonEditDialog.dismissAllowingStateLoss();
                } else {
                    ikhwpfjl.cmnpsoju(agencyCommonEditDialog.getString(R.string.voiceroom_tips_input));
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
        ((vcdkgjlt) ((BaseDialogFragment) this).mBinding).cmnpsoju.addTextChangedListener(new vmkneqpo());
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_agency_common_eidt, viewGroup, false);
        int i = R.id.edit_text;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edit_text, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.tv_confirm;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_count;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_count, constraintLayoutInflate) != null) {
                    i = R.id.tv_count_tip;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_count_tip, constraintLayoutInflate) != null) {
                        i = R.id.tvTitle;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            return new vcdkgjlt(editTextIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf(FragmentManager fragmentManager, String str, String str2, rmykpgbt<? super String, cdhnwfbx> rmykpgbtVar) {
        this.adhwqgfj = str;
        this.ivramyku = str2;
        this.rayksgxt = rmykpgbtVar;
        super.show(fragmentManager, "AgencyCommonEditDialog");
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            TextView textView = ((vcdkgjlt) ((BaseDialogFragment) AgencyCommonEditDialog.this).mBinding).ameqpsol;
            boolean z = false;
            if (editable != null && editable.length() > 0) {
                z = true;
            }
            textView.setEnabled(z);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}