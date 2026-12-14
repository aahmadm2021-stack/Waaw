package com.voiceroom.ui.dialog.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import java.io.Serializable;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.ircdkpjt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyCommonSuccessDialog extends BaseDialogFragment<ircdkpjt> {
    public static final vmkneqpo adhwqgfj = new vmkneqpo(null);
    public Lambda ivramyku;
    public String rayksgxt = "";

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void vmkneqpo(FragmentManager fragmentManager, String str, irckwqgf.vmkneqpo vmkneqpoVar) {
            AgencyCommonSuccessDialog agencyCommonSuccessDialog = new AgencyCommonSuccessDialog();
            agencyCommonSuccessDialog.ivramyku = (Lambda) vmkneqpoVar;
            agencyCommonSuccessDialog.rayksgxt = str;
            agencyCommonSuccessDialog.show(fragmentManager, "AgencyTransferSuccessDialog");
        }
    }

    public final void bindData() {
        ((ircdkpjt) ((BaseDialogFragment) this).mBinding).ameqpsol.setText(this.rayksgxt);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ircdkpjt) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyCommonSuccessDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyCommonSuccessDialog agencyCommonSuccessDialog = AgencyCommonSuccessDialog.this;
                agencyCommonSuccessDialog.dismiss();
                Serializable serializable = agencyCommonSuccessDialog.ivramyku;
                if (serializable != null) {
                    serializable.invoke();
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_agency_transfer_successs, viewGroup, false);
        int i = R.id.deter;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.deter, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.title;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                return new ircdkpjt(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}