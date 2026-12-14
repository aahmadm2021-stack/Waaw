package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.ui.viewmodel.CoinRebateViewModel;
import rcmqpgjt.ivknsgbu;
import rykwsojt.ivdwsofx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomHomeownerCoinRebateDialog extends BaseDialogFragment<ivdwsofx> {
    public final ViewModelLazy ivramyku;
    public String rayksgxt;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public VoiceRoomHomeownerCoinRebateDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomHomeownerCoinRebateDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(CoinRebateViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomHomeownerCoinRebateDialog$special$$inlined$viewModels$default$2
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
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivdwsofx) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomHomeownerCoinRebateDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomHomeownerCoinRebateDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((CoinRebateViewModel) this.ivramyku.getValue()).ivramyku(this.rayksgxt);
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_locale_dialog;
    }

    public final float getDimAmount() {
        return 0.5f;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_homeowner_coin_rebate, viewGroup, false);
        int i = R.id.bg;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.cl_homeowner_coin_rebate_estimated;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_homeowner_coin_rebate_estimated, constraintLayoutInflate) != null) {
                i = R.id.cl_homeowner_coin_rebate_ratio;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_homeowner_coin_rebate_ratio, constraintLayoutInflate) != null) {
                    i = R.id.cl_homeowner_coin_rebate_revenue;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_homeowner_coin_rebate_revenue, constraintLayoutInflate) != null) {
                        i = R.id.iv_homeowner_coin_rebate_close;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_homeowner_coin_rebate_close, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.iv_homeowner_coin_rebate_estimated_coin;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_homeowner_coin_rebate_estimated_coin, constraintLayoutInflate) != null) {
                                i = R.id.iv_homeowner_coin_rebate_revenue_coin;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_homeowner_coin_rebate_revenue_coin, constraintLayoutInflate) != null) {
                                    i = R.id.llRules;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llRules, constraintLayoutInflate) != null) {
                                        i = R.id.navigation_bar_height;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.navigation_bar_height, constraintLayoutInflate) != null) {
                                            i = R.id.nsv_homeowner_coin_rebate_rules;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsv_homeowner_coin_rebate_rules, constraintLayoutInflate) != null) {
                                                i = R.id.tv_homeowner_coin_rebate_activity_rules;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_activity_rules, constraintLayoutInflate) != null) {
                                                    i = R.id.tv_homeowner_coin_rebate_estimated_label;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_estimated_label, constraintLayoutInflate) != null) {
                                                        i = R.id.tv_homeowner_coin_rebate_estimated_value;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_estimated_value, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt != null) {
                                                            i = R.id.tv_homeowner_coin_rebate_ratio_label;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_ratio_label, constraintLayoutInflate) != null) {
                                                                i = R.id.tv_homeowner_coin_rebate_ratio_value;
                                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_ratio_value, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt2 != null) {
                                                                    i = R.id.tv_homeowner_coin_rebate_revenue_label;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_revenue_label, constraintLayoutInflate) != null) {
                                                                        i = R.id.tv_homeowner_coin_rebate_revenue_value;
                                                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_revenue_value, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt3 != null) {
                                                                            i = R.id.tv_homeowner_coin_rebate_title;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_homeowner_coin_rebate_title, constraintLayoutInflate) != null) {
                                                                                return new ivdwsofx(constraintLayoutInflate, viewIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        CoinRebateViewModel coinRebateViewModel = (CoinRebateViewModel) this.ivramyku.getValue();
        coinRebateViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<ivknsgbu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomHomeownerCoinRebateDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivknsgbu ivknsgbuVar) {
                ivknsgbu ivknsgbuVar2 = ivknsgbuVar;
                if (ivknsgbuVar2 != null) {
                    VoiceRoomHomeownerCoinRebateDialog voiceRoomHomeownerCoinRebateDialog = VoiceRoomHomeownerCoinRebateDialog.this;
                    ((ivdwsofx) ((BaseDialogFragment) voiceRoomHomeownerCoinRebateDialog).mBinding).adhwqgfj.setText(ivknsgbuVar2.vmkneqpo());
                    ((ivdwsofx) ((BaseDialogFragment) voiceRoomHomeownerCoinRebateDialog).mBinding).ivramyku.setText(ivknsgbuVar2.ameqpsol() + "%");
                    ((ivdwsofx) ((BaseDialogFragment) voiceRoomHomeownerCoinRebateDialog).mBinding).rayksgxt.setText(ivknsgbuVar2.cmnpsoju());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}