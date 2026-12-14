package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.hnqsgjbt;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import dykhpgtu.imynwpfb;
import irckwqgf.rmykpgbt;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRSelectConnectModeDialog extends BaseDialogFragment<imynwpfb> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRSelectConnectModeDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRSelectConnectModeDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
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
        hnqsgjbt.ameqpsol(((imynwpfb) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRSelectConnectModeDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRSelectConnectModeDialog.this.iadhwegf().cdhnwfbx.ihpsofjb(Boolean.FALSE);
                return cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((imynwpfb) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRSelectConnectModeDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRSelectConnectModeDialog.this.iadhwegf().cdhnwfbx.ihpsofjb(Boolean.TRUE);
                return cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((imynwpfb) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRSelectConnectModeDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRSelectConnectModeDialog.this.iadhwegf().rachnptu();
                return cdhnwfbx.vmkneqpo;
            }
        });
        ((imynwpfb) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnCheckedChangeListener(new ivramyku(this, 1));
        iadhwegf().vrmdykex();
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_select_connect_mode, viewGroup, false);
        int i = R.id.butApply;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.butApply, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.checkBox;
            CheckBox checkBoxIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.checkBox, constraintLayoutInflate);
            if (checkBoxIcdkqoxt != null) {
                i = R.id.ivVideoIcon;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVideoIcon, constraintLayoutInflate) != null) {
                    i = R.id.ivVideoSelect;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVideoSelect, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.ivVoiceIcon;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceIcon, constraintLayoutInflate) != null) {
                            i = R.id.ivVoiceSelect;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceSelect, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                i = R.id.tvTips;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, constraintLayoutInflate) != null) {
                                    i = R.id.tvTitle;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate) != null) {
                                        i = R.id.vVideoBg;
                                        View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVideoBg, constraintLayoutInflate);
                                        if (viewIcdkqoxt3 != null) {
                                            i = R.id.vVoiceBg;
                                            View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVoiceBg, constraintLayoutInflate);
                                            if (viewIcdkqoxt4 != null) {
                                                return new imynwpfb(constraintLayoutInflate, textViewIcdkqoxt, checkBoxIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3, viewIcdkqoxt4);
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

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final SRLinkMicViewModel iadhwegf() {
        return (SRLinkMicViewModel) this.rayksgxt.getValue();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        SRLinkMicViewModel sRLinkMicViewModelIadhwegf = iadhwegf();
        sRLinkMicViewModelIadhwegf.ivhgbltu.ihpsofjb(Boolean.FALSE);
        SRLinkMicViewModel sRLinkMicViewModelIadhwegf2 = iadhwegf();
        sRLinkMicViewModelIadhwegf2.ivhgbltu.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRSelectConnectModeDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    SRSelectConnectModeDialog.this.dismissAllowingStateLoss();
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().cdhnwfbx.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRSelectConnectModeDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2 != null) {
                    boolean zBooleanValue = bool2.booleanValue();
                    SRSelectConnectModeDialog sRSelectConnectModeDialog = SRSelectConnectModeDialog.this;
                    ((imynwpfb) ((BaseDialogFragment) sRSelectConnectModeDialog).mBinding).ivramyku.setSelected(!zBooleanValue);
                    ((imynwpfb) ((BaseDialogFragment) sRSelectConnectModeDialog).mBinding).rayksgxt.setSelected(zBooleanValue);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}