package com.voiceroom.ui.dialog.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.textview.CircleImageView;
import com.voiceroom.ui.viewmodel.SearchVoiceRoomViewModel;
import irckwqgf.rmykpgbt;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.cmywepol;
import rykwsojt.dkqsgfxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencySendInviteDialog extends BaseDialogFragment<dkqsgfxu> {
    public rmykpgbt<? super String, cdhnwfbx> ivramyku;
    public cmywepol rayksgxt;

    public AgencySendInviteDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.agency.AgencySendInviteDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SearchVoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.agency.AgencySendInviteDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
    }

    public final void bindData() {
        CircleImageView circleImageView = ((dkqsgfxu) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        cmywepol cmywepolVar = this.rayksgxt;
        float f = 48;
        myweqsfj.rmykpgbt(circleImageView, cmywepolVar != null ? cmywepolVar.cmnpsoju() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
        MarqueeTextView marqueeTextView = ((dkqsgfxu) ((BaseDialogFragment) this).mBinding).rayksgxt;
        cmywepol cmywepolVar2 = this.rayksgxt;
        marqueeTextView.setText(cmywepolVar2 != null ? cmywepolVar2.ikhwpfjl() : null);
        TextView textView = ((dkqsgfxu) ((BaseDialogFragment) this).mBinding).ameqpsol;
        cmywepol cmywepolVar3 = this.rayksgxt;
        textView.setText("ID: " + (cmywepolVar3 != null ? cmywepolVar3.rayksgxt() : null));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dkqsgfxu) ((BaseDialogFragment) this).mBinding).adhwqgfj, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencySendInviteDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencySendInviteDialog agencySendInviteDialog = AgencySendInviteDialog.this;
                rmykpgbt<? super String, cdhnwfbx> rmykpgbtVar = agencySendInviteDialog.ivramyku;
                if (rmykpgbtVar != null) {
                    cmywepol cmywepolVar4 = agencySendInviteDialog.rayksgxt;
                    rmykpgbtVar.invoke(String.valueOf(cmywepolVar4 != null ? cmywepolVar4.irdyhqob() : null));
                }
                agencySendInviteDialog.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dkqsgfxu) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencySendInviteDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencySendInviteDialog.this.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_agency_send_invite, viewGroup, false);
        int i = R.id.avatar;
        CircleImageView circleImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.avatar, constraintLayoutInflate);
        if (circleImageViewIcdkqoxt != null) {
            i = R.id.id;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.id, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.name;
                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.name, constraintLayoutInflate);
                if (marqueeTextViewIcdkqoxt != null) {
                    i = R.id.tvCancel;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.tvConfirm;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.tvMessage;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMessage, constraintLayoutInflate) != null) {
                                return new dkqsgfxu(constraintLayoutInflate, circleImageViewIcdkqoxt, textViewIcdkqoxt, marqueeTextViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vrahqpbl(FragmentManager fragmentManager, cmywepol cmywepolVar, rmykpgbt<? super String, cdhnwfbx> rmykpgbtVar) {
        this.rayksgxt = cmywepolVar;
        this.ivramyku = rmykpgbtVar;
        super.show(fragmentManager, "AgencySendInviteDialog");
    }
}