package com.voiceroom.ui.dialog.agency;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.ui.viewmodel.AgencySettingsViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.rcmobxtu;
import rykwsojt.vknwsglu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyLeaveNoticeDialog extends BaseDialogFragment<vknwsglu> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencySettingsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.agency.AgencyLeaveNoticeDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.agency.AgencyLeaveNoticeDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public final void bindData() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vknwsglu) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyLeaveNoticeDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyLeaveNoticeDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vknwsglu) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyLeaveNoticeDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyLeaveNoticeDialog agencyLeaveNoticeDialog = AgencyLeaveNoticeDialog.this;
                ((AgencySettingsViewModel) agencyLeaveNoticeDialog.rayksgxt.getValue()).ivramyku();
                agencyLeaveNoticeDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_agency_leave_notice, viewGroup, false);
        int i = R.id.tvCancel;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, linearLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tvConfirm;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, linearLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tvExplanation;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvExplanation, linearLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    i = R.id.tvInfo;
                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvInfo, linearLayoutInflate);
                    if (textViewIcdkqoxt4 != null) {
                        return new vknwsglu(linearLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((AgencySettingsViewModel) this.rayksgxt.getValue()).ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<rcmobxtu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyLeaveNoticeDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmobxtu rcmobxtuVar) {
                rcmobxtu rcmobxtuVar2 = rcmobxtuVar;
                StringBuilder sb = new StringBuilder();
                AgencyLeaveNoticeDialog agencyLeaveNoticeDialog = AgencyLeaveNoticeDialog.this;
                sb.append(agencyLeaveNoticeDialog.getString(R.string.voiceroom_coin_balance));
                sb.append(":");
                sb.append(rcmobxtuVar2 != null ? rcmobxtuVar2.vmkneqpo() : null);
                sb.append("\n");
                sb.append(agencyLeaveNoticeDialog.getString(R.string.voiceroom_penalty));
                sb.append(":");
                sb.append(rcmobxtuVar2 != null ? rcmobxtuVar2.ameqpsol() : null);
                sb.append("\n");
                sb.append(agencyLeaveNoticeDialog.getString(R.string.voiceroom_current_balance));
                sb.append(":");
                sb.append(rcmobxtuVar2 != null ? rcmobxtuVar2.cmnpsoju() : null);
                ((vknwsglu) ((BaseDialogFragment) agencyLeaveNoticeDialog).mBinding).ivramyku.setText(sb.toString());
                TextView textView = ((vknwsglu) ((BaseDialogFragment) agencyLeaveNoticeDialog).mBinding).rayksgxt;
                String string = agencyLeaveNoticeDialog.getString(R.string.voiceroom_liquidated_damages);
                cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo…eroom_liquidated_damages)");
                rayksgxt.neqsfblt(new Object[]{rcmobxtuVar2 != null ? rcmobxtuVar2.ameqpsol() : null}, 1, string, textView);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}