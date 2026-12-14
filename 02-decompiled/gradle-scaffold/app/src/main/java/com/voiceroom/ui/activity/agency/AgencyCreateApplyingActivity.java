package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.voiceroom.base.BaseActivity;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.rcmdsgjl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyCreateApplyingActivity extends BaseActivity<rcmdsgjl> {
    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_create_applying, (ViewGroup) null, false);
        View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
        if (viewIcdkqoxt == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.titleBar)));
        }
        return new rcmdsgjl(constraintLayoutInflate, akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        akeqsjxt.cmnpsoju cmnpsojuVar = adynwesg().cmnpsoju;
        cmnpsojuVar.cmnpsoju.setText(getString(R.string.voiceroom_agency_applying_title));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(cmnpsojuVar.adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyCreateApplyingActivity$initView$1$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
    }
}