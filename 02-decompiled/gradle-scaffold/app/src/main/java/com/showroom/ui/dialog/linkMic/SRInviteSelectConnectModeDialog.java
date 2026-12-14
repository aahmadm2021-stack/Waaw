package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.showroom.MicMode;
import com.showroom.ui.viewmodel.linkMic.SRInviteSelectConnectModeViewModel;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.showroom.ui.viewmodel.vrmdykex;
import dykhpgtu.rachnptu;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;

public final class SRInviteSelectConnectModeDialog extends BaseDialogFragment<rachnptu> {
    public final ViewModelLazy adhwqgfj;
    public MicMode ikhwpfjl;
    public String irdyhqob;
    public final ViewModelLazy ivramyku;
    public final ViewModelLazy rayksgxt;
    public String vrmdykex;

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

    public SRInviteSelectConnectModeDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRInviteSelectConnectModeViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog$special$$inlined$activityViewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        this.ikhwpfjl = (MicMode) ((vrmdykex) this.ivramyku.getValue()).vrdkhpbx.rayksgxt();
        hnqsgjbt.ameqpsol(((rachnptu) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRInviteSelectConnectModeDialog.this.iadhwegf().adhwqgfj.ihpsofjb(Boolean.FALSE);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((rachnptu) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRInviteSelectConnectModeDialog.this.iadhwegf().adhwqgfj.ihpsofjb(Boolean.TRUE);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((rachnptu) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final SRInviteSelectConnectModeDialog sRInviteSelectConnectModeDialog = SRInviteSelectConnectModeDialog.this;
                String[] strArr = cdhnwfbx.vmkneqpo(sRInviteSelectConnectModeDialog.iadhwegf().adhwqgfj.rayksgxt(), Boolean.TRUE) ? new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"} : new String[]{"android.permission.RECORD_AUDIO"};
                PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((Fragment) sRInviteSelectConnectModeDialog), (String[]) Arrays.copyOf(strArr, strArr.length), new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.bindData.3.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        SRInviteSelectConnectModeDialog sRInviteSelectConnectModeDialog2 = sRInviteSelectConnectModeDialog;
                        if (zBooleanValue) {
                            sRInviteSelectConnectModeDialog2.iadhwegf().adhwqgfj(sRInviteSelectConnectModeDialog2.vrmdykex, sRInviteSelectConnectModeDialog2.irdyhqob);
                        } else {
                            ikhwpfjl.cmnpsoju(sRInviteSelectConnectModeDialog2.getString(R.string.showroom_text_live_permission_error));
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((rachnptu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnCheckedChangeListener(new ivramyku(this, 0));
        iadhwegf().ikhwpfjl();
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final float getDimAmount() {
        return 0.6f;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_invite_select_connect_mode, viewGroup, false);
        int i = R.id.checkSkipMode;
        CheckBox checkBoxIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.checkSkipMode, constraintLayoutInflate);
        if (checkBoxIcdkqoxt != null) {
            i = R.id.ivVideoIcon;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVideoIcon, constraintLayoutInflate) != null) {
                i = R.id.ivVoiceIcon;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceIcon, constraintLayoutInflate) != null) {
                    i = R.id.tvConfirm;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tvTips;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, constraintLayoutInflate) != null) {
                            i = R.id.tvTitle;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate) != null) {
                                i = R.id.tvVideo;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVideo, constraintLayoutInflate) != null) {
                                    i = R.id.tvVoice;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoice, constraintLayoutInflate) != null) {
                                        i = R.id.vVideoBg;
                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVideoBg, constraintLayoutInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            i = R.id.vVoiceBg;
                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVoiceBg, constraintLayoutInflate);
                                            if (textViewIcdkqoxt3 != null) {
                                                return new rachnptu(constraintLayoutInflate, checkBoxIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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

    public final SRInviteSelectConnectModeViewModel iadhwegf() {
        return (SRInviteSelectConnectModeViewModel) this.rayksgxt.getValue();
    }

    public final void onCancel(DialogInterface dialog) {
        cdhnwfbx.adhwqgfj(dialog, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onCancel(dialog);
        ((SRLinkMicViewModel) this.adhwqgfj.getValue()).cdhnwfbx(this.vrmdykex, this.irdyhqob);
    }

    public final void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        SRInviteSelectConnectModeViewModel sRInviteSelectConnectModeViewModelIadhwegf = iadhwegf();
        Boolean bool = Boolean.FALSE;
        sRInviteSelectConnectModeViewModelIadhwegf.vrmdykex.ihpsofjb(bool);
        ViewModelLazy viewModelLazy = this.adhwqgfj;
        ((SRLinkMicViewModel) viewModelLazy.getValue()).rkepsjbu.ihpsofjb(bool);
        SRInviteSelectConnectModeViewModel sRInviteSelectConnectModeViewModelIadhwegf2 = iadhwegf();
        sRInviteSelectConnectModeViewModelIadhwegf2.vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                if (bool2.booleanValue()) {
                    SRInviteSelectConnectModeDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy2 = this.ivramyku;
        vrmdykex vrmdykexVar = (vrmdykex) viewModelLazy2.getValue();
        vrmdykexVar.ihpsofjb.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                if (cdhnwfbx.vmkneqpo(bool2, Boolean.TRUE)) {
                    SRInviteSelectConnectModeDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRLinkMicViewModel sRLinkMicViewModel = (SRLinkMicViewModel) viewModelLazy.getValue();
        sRLinkMicViewModel.rkepsjbu.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                if (bool2.booleanValue()) {
                    SRInviteSelectConnectModeDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((vrmdykex) viewModelLazy2.getValue()).vrdkhpbx.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<MicMode, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicMode micMode) {
                MicMode micMode2 = micMode;
                SRInviteSelectConnectModeDialog sRInviteSelectConnectModeDialog = SRInviteSelectConnectModeDialog.this;
                MicMode micMode3 = sRInviteSelectConnectModeDialog.ikhwpfjl;
                if (micMode3 == null) {
                    sRInviteSelectConnectModeDialog.ikhwpfjl = micMode2;
                } else if (micMode2 != null && micMode2 != micMode3) {
                    sRInviteSelectConnectModeDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                Boolean bool3 = bool2;
                SRInviteSelectConnectModeDialog sRInviteSelectConnectModeDialog = SRInviteSelectConnectModeDialog.this;
                TextView textView = ((rachnptu) ((BaseDialogFragment) sRInviteSelectConnectModeDialog).mBinding).ivramyku;
                Boolean bool4 = Boolean.TRUE;
                textView.setSelected(!cdhnwfbx.vmkneqpo(bool3, bool4));
                ((rachnptu) ((BaseDialogFragment) sRInviteSelectConnectModeDialog).mBinding).rayksgxt.setSelected(cdhnwfbx.vmkneqpo(bool3, bool4));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteSelectConnectModeDialog.setLiveDataObserve.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                Boolean bool3 = bool2;
                SRInviteSelectConnectModeDialog sRInviteSelectConnectModeDialog = SRInviteSelectConnectModeDialog.this;
                if (!Boolean.valueOf(((rachnptu) ((BaseDialogFragment) sRInviteSelectConnectModeDialog).mBinding).cmnpsoju.isChecked()).equals(bool3)) {
                    ((rachnptu) ((BaseDialogFragment) sRInviteSelectConnectModeDialog).mBinding).cmnpsoju.setChecked(cdhnwfbx.vmkneqpo(bool3, Boolean.TRUE));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}