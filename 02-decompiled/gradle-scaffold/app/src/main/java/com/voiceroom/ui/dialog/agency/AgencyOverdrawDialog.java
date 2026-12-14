package com.voiceroom.ui.dialog.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.ikhwpfjl;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.UserIdView;
import com.example.module_net.response.UserBean;
import com.voiceroom.ui.viewmodel.agency.AgencyOverdrawViewModel;
import irckwqgf.rmykpgbt;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import kotlin.rayksgxt;
import rcmqpgjt.hnqsgjbt;
import rykwsojt.ihpsofjb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyOverdrawDialog extends BaseDialogFragment<ihpsofjb> {
    public final rayksgxt ivramyku;
    public final ViewModelLazy rayksgxt;

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public interface vmkneqpo {
    }

    public AgencyOverdrawDialog(vmkneqpo overDrawListener) {
        cdhnwfbx.adhwqgfj(overDrawListener, "overDrawListener");
        this.rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyOverdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.ivramyku = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<BaseLoadingDialog>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawDialog$loadingDialog$2
            @Override // irckwqgf.vmkneqpo
            public final BaseLoadingDialog invoke() {
                return new BaseLoadingDialog(false, 1, (kotlin.jvm.internal.rmykpgbt) null);
            }
        });
    }

    public static final void vcdkgjlt(final AgencyOverdrawDialog agencyOverdrawDialog) {
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) agencyOverdrawDialog.ivramyku.getValue();
        FragmentManager parentFragmentManager = agencyOverdrawDialog.getParentFragmentManager();
        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
        baseLoadingDialog.iadhwegf(parentFragmentManager);
        agencyOverdrawDialog.mdkepoxu().adhwqgfj(((ihpsofjb) ((BaseDialogFragment) agencyOverdrawDialog).mBinding).ikhwpfjl.getText().toString(), ((ihpsofjb) ((BaseDialogFragment) agencyOverdrawDialog).mBinding).cmnpsoju.getText().toString(), new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawDialog$initListener$1$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                ((BaseLoadingDialog) this.rayksgxt.ivramyku.getValue()).dismissAllowingStateLoss();
                if (zBooleanValue) {
                    throw null;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static void vrahqpbl(AgencyOverdrawDialog agencyOverdrawDialog) {
        EditText editText = ((ihpsofjb) ((BaseDialogFragment) agencyOverdrawDialog).mBinding).cmnpsoju;
        hnqsgjbt hnqsgjbtVar = (hnqsgjbt) agencyOverdrawDialog.mdkepoxu().ivramyku.rayksgxt();
        editText.setText(String.valueOf(hnqsgjbtVar != null ? hnqsgjbtVar.vmkneqpo() : null));
    }

    public final void bindData() {
        mdkepoxu().ivramyku();
        UserBean.rayksgxt.getClass();
        vknwsglu(UserBean.vmkneqpo.ameqpsol());
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).cmnpsoju.setFilters(new raknwepj.vmkneqpo[]{new raknwepj.vmkneqpo(2)});
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).adhwqgfj.setEnabled(false);
        mdkepoxu().ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<hnqsgjbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawDialog$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(hnqsgjbt hnqsgjbtVar) {
                hnqsgjbt hnqsgjbtVar2 = hnqsgjbtVar;
                if (hnqsgjbtVar2 != null) {
                    TextView textView = ((ihpsofjb) ((BaseDialogFragment) this.rayksgxt).mBinding).irdyhqob;
                    acdywgoj.rayksgxt.neqsfblt(new Object[]{hnqsgjbtVar2.vmkneqpo()}, 1, StringExtKt.rayksgxt(R.string.voiceroom_text_salary_balance_tip), textView);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        final int i = 0;
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.agency.vmkneqpo
            public final /* synthetic */ AgencyOverdrawDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        AgencyOverdrawDialog.vcdkgjlt(this.ivramyku);
                        break;
                    case 1:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        AgencyOverdrawDialog.vrahqpbl(this.ivramyku);
                        break;
                }
            }
        });
        final int i2 = 1;
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.agency.vmkneqpo
            public final /* synthetic */ AgencyOverdrawDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        AgencyOverdrawDialog.vcdkgjlt(this.ivramyku);
                        break;
                    case 1:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        AgencyOverdrawDialog.vrahqpbl(this.ivramyku);
                        break;
                }
            }
        });
        final int i3 = 2;
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.agency.vmkneqpo
            public final /* synthetic */ AgencyOverdrawDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        AgencyOverdrawDialog.vcdkgjlt(this.ivramyku);
                        break;
                    case 1:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        AgencyOverdrawDialog.vrahqpbl(this.ivramyku);
                        break;
                }
            }
        });
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).cmnpsoju.addTextChangedListener(new com.example.common.utils.rmykpgbt(this, 3));
        mdkepoxu().adhwqgfj.adhwqgfj(this, new cmnpsoju(new rmykpgbt<UserBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.agency.AgencyOverdrawDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UserBean userBean) {
                AgencyOverdrawDialog.this.vknwsglu(userBean);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        AgencyOverdrawViewModel.ikhwpfjl(mdkepoxu());
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voice_room_dialog_agency_overdraw, viewGroup, false);
        int i = R.id.ed_agency_overdraw_money;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_agency_overdraw_money, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.iv_agency_overdraw_avatar;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_agency_overdraw_avatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.tv_agency_overdraw_all;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_all, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tv_agency_overdraw_cancel;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_cancel, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.tv_agency_overdraw_confirm;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_confirm, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.tv_agency_overdraw_gold;
                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_gold, constraintLayoutInflate);
                            if (textViewIcdkqoxt4 != null) {
                                i = R.id.tv_agency_overdraw_id;
                                UserIdView userIdViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_id, constraintLayoutInflate);
                                if (userIdViewIcdkqoxt != null) {
                                    i = R.id.tv_agency_overdraw_money;
                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_money, constraintLayoutInflate);
                                    if (textViewIcdkqoxt5 != null) {
                                        i = R.id.tv_agency_overdraw_money_tip;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_money_tip, constraintLayoutInflate) != null) {
                                            i = R.id.tv_agency_overdraw_name;
                                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_name, constraintLayoutInflate);
                                            if (marqueeTextViewIcdkqoxt != null) {
                                                i = R.id.tv_agency_overdraw_title;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_overdraw_title, constraintLayoutInflate) != null) {
                                                    return new ihpsofjb(constraintLayoutInflate, editTextIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, userIdViewIcdkqoxt, textViewIcdkqoxt5, marqueeTextViewIcdkqoxt);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final AgencyOverdrawViewModel mdkepoxu() {
        return (AgencyOverdrawViewModel) this.rayksgxt.getValue();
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

    public final void vknwsglu(UserBean userBean) {
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).cmdkheqj.setText(userBean != null ? userBean.rachnptu() : null);
        ImageView imageView = ((ihpsofjb) ((BaseDialogFragment) this).mBinding).ameqpsol;
        cdhnwfbx.ivramyku(imageView, "mBinding.ivAgencyOverdrawAvatar");
        float f = 48;
        myweqsfj.cmdkheqj(imageView, userBean != null ? userBean.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ((ihpsofjb) ((BaseDialogFragment) this).mBinding).vrmdykex.setUserId(new UserIdView.vmkneqpo(userBean != null ? userBean.ivhgbltu() : null, userBean != null ? userBean.getId() : null, userBean != null ? userBean.ivramyku() : null, userBean != null ? userBean.vryhnwqf() : null));
    }
}