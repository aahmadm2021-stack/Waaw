package com.voiceroom.ui.dialog.agency;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.ikhwpfjl;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.UserIdView;
import com.example.module_net.response.UserBean;
import com.voiceroom.ui.viewmodel.agency.AgencyOverdrawViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.vrdkhpbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyOverdrawSuccessDialog extends BaseDialogFragment<vrdkhpbx> {
    public static final /* synthetic */ int adhwqgfj = 0;
    public String ivramyku;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyOverdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawSuccessDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawSuccessDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        this.ivramyku = arguments != null ? arguments.getString("key_over_draw") : null;
        UserBean.rayksgxt.getClass();
        vrahqpbl(UserBean.vmkneqpo.ameqpsol());
        ViewModelLazy viewModelLazy = this.rayksgxt;
        ((AgencyOverdrawViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new rmykpgbt<UserBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawSuccessDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UserBean userBean) {
                int i = AgencyOverdrawSuccessDialog.adhwqgfj;
                AgencyOverdrawSuccessDialog.this.vrahqpbl(userBean);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        AgencyOverdrawViewModel.ikhwpfjl((AgencyOverdrawViewModel) viewModelLazy.getValue());
        ((vrdkhpbx) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 15));
        ((vrdkhpbx) ((BaseDialogFragment) this).mBinding).ameqpsol.setText(this.ivramyku);
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voice_room_dialog_agency_overdraw_success, viewGroup, false);
        int i = R.id.iv_agency_overdraw_avatar;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_agency_overdraw_avatar, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.tv_agency_overdraw_gold;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_gold, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_agency_overdraw_id;
                UserIdView userIdViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_id, constraintLayoutInflate);
                if (userIdViewIcdkqoxt != null) {
                    i = R.id.tv_agency_overdraw_money_success;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_money_success, constraintLayoutInflate) != null) {
                        i = R.id.tv_agency_overdraw_name;
                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_name, constraintLayoutInflate);
                        if (marqueeTextViewIcdkqoxt != null) {
                            i = R.id.tv_agency_overdraw_success_ok;
                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_success_ok, constraintLayoutInflate);
                            if (textViewIcdkqoxt2 != null) {
                                i = R.id.tv_agency_overdraw_title;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_title, constraintLayoutInflate) != null) {
                                    return new vrdkhpbx(constraintLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt, userIdViewIcdkqoxt, marqueeTextViewIcdkqoxt, textViewIcdkqoxt2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(ikhwpfjl.ameqpsol() - ikhwpfjl.vmkneqpo(80.0f), getScreenHeightProportion());
    }

    public final Boolean useBottom() {
        return Boolean.FALSE;
    }

    public final void vrahqpbl(UserBean userBean) {
        ((vrdkhpbx) ((BaseDialogFragment) this).mBinding).ivramyku.setText(userBean != null ? userBean.rachnptu() : null);
        ImageView imageView = ((vrdkhpbx) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        cdhnwfbx.ivramyku(imageView, "mBinding.ivAgencyOverdrawAvatar");
        float f = 48;
        myweqsfj.cmdkheqj(imageView, userBean != null ? userBean.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ((vrdkhpbx) ((BaseDialogFragment) this).mBinding).rayksgxt.setUserId(new UserIdView.vmkneqpo(userBean != null ? userBean.ivhgbltu() : null, userBean != null ? userBean.getId() : null, userBean != null ? userBean.ivramyku() : null, userBean != null ? userBean.vryhnwqf() : null));
    }
}