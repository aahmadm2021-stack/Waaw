package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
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
import dykhpgtu.vryhnwqf;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;

public final class SRInviteConnectDialog extends BaseDialogFragment<vryhnwqf> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public String adhwqgfj;
    public MicMode cmdkheqj;
    public final ViewModelLazy ikhwpfjl;
    public final ViewModelLazy irdyhqob;
    public String ivramyku;
    public String rayksgxt;
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public SRInviteConnectDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRInviteSelectConnectModeViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog$special$$inlined$viewModels$default$2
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
        this.vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog$special$$inlined$activityViewModels$default$4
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
        setCancelable(false);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        this.cmdkheqj = (MicMode) ((vrmdykex) this.irdyhqob.getValue()).vrdkhpbx.rayksgxt();
        TextView textView = ((vryhnwqf) ((BaseDialogFragment) this).mBinding).rayksgxt;
        String str = this.rayksgxt;
        if (str == null) {
            str = "";
        }
        textView.setText(getString(R.string.showroom_text_invite_to_connect, new Object[]{str}));
        hnqsgjbt.ameqpsol(((vryhnwqf) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = SRInviteConnectDialog.rmdnweqx;
                SRInviteConnectDialog sRInviteConnectDialog = SRInviteConnectDialog.this;
                ((SRLinkMicViewModel) sRInviteConnectDialog.vrmdykex.getValue()).cdhnwfbx(sRInviteConnectDialog.ivramyku, sRInviteConnectDialog.adhwqgfj);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((vryhnwqf) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                Fragment fragmentIvhgbltu;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = SRInviteConnectDialog.rmdnweqx;
                final SRInviteConnectDialog sRInviteConnectDialog = SRInviteConnectDialog.this;
                ViewModelLazy viewModelLazy = sRInviteConnectDialog.ikhwpfjl;
                if (((SRInviteSelectConnectModeViewModel) viewModelLazy.getValue()).ikhwpfjl()) {
                    String[] strArr = cdhnwfbx.vmkneqpo(((SRInviteSelectConnectModeViewModel) viewModelLazy.getValue()).adhwqgfj.rayksgxt(), Boolean.TRUE) ? new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"} : new String[]{"android.permission.RECORD_AUDIO"};
                    PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((Fragment) sRInviteConnectDialog), (String[]) Arrays.copyOf(strArr, strArr.length), new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog.bindData.2.1
                        {
                            super(1);
                        }

                        @Override // irckwqgf.rmykpgbt
                        public final kotlin.cdhnwfbx invoke(Boolean bool) {
                            boolean zBooleanValue = bool.booleanValue();
                            SRInviteConnectDialog sRInviteConnectDialog2 = sRInviteConnectDialog;
                            if (zBooleanValue) {
                                int i2 = SRInviteConnectDialog.rmdnweqx;
                                ((SRInviteSelectConnectModeViewModel) sRInviteConnectDialog2.ikhwpfjl.getValue()).adhwqgfj(sRInviteConnectDialog2.ivramyku, sRInviteConnectDialog2.adhwqgfj);
                            } else {
                                ikhwpfjl.cmnpsoju(sRInviteConnectDialog2.getString(R.string.showroom_text_live_permission_error));
                            }
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                } else {
                    ((SRLinkMicViewModel) sRInviteConnectDialog.vrmdykex.getValue()).ikhwpfjl();
                    FragmentManager parentFragmentManager = sRInviteConnectDialog.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    String str2 = sRInviteConnectDialog.ivramyku;
                    String str3 = sRInviteConnectDialog.adhwqgfj;
                    if (!parentFragmentManager.imykhjxu() && ((fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/inviteSelectConnectMode")) == null || !fragmentIvhgbltu.isAdded())) {
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/inviteSelectConnectMode").withString("liveRoomId", str2).withString("inviteId", str3).navigation();
                        cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_showroom/dialog/inviteSelectConnectMode");
                    }
                    sRInviteConnectDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_invite_connect, viewGroup, false);
        int i = R.id.tvCancel;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, linearLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tvConfirm;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, linearLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tvMessage;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMessage, linearLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    i = R.id.tvTips;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, linearLayoutInflate) != null) {
                        return new vryhnwqf(linearLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onDismiss(DialogInterface dialog) {
        cdhnwfbx.adhwqgfj(dialog, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
        getParentFragmentManager().irmneolu(new Bundle(), "showroom_invite_connect_dismiss");
    }

    public final void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ViewModelLazy viewModelLazy = this.vrmdykex;
        SRLinkMicViewModel sRLinkMicViewModel = (SRLinkMicViewModel) viewModelLazy.getValue();
        sRLinkMicViewModel.akwqpsfx.ihpsofjb(Boolean.FALSE);
        SRLinkMicViewModel sRLinkMicViewModel2 = (SRLinkMicViewModel) viewModelLazy.getValue();
        sRLinkMicViewModel2.akwqpsfx.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    SRInviteConnectDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRInviteSelectConnectModeViewModel sRInviteSelectConnectModeViewModel = (SRInviteSelectConnectModeViewModel) this.ikhwpfjl.getValue();
        sRInviteSelectConnectModeViewModel.vrmdykex.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    SRInviteConnectDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy2 = this.irdyhqob;
        vrmdykex vrmdykexVar = (vrmdykex) viewModelLazy2.getValue();
        vrmdykexVar.ihpsofjb.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    SRInviteConnectDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((vrmdykex) viewModelLazy2.getValue()).vrdkhpbx.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new rmykpgbt<MicMode, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRInviteConnectDialog.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicMode micMode) {
                MicMode micMode2 = micMode;
                SRInviteConnectDialog sRInviteConnectDialog = SRInviteConnectDialog.this;
                MicMode micMode3 = sRInviteConnectDialog.cmdkheqj;
                if (micMode3 == null) {
                    sRInviteConnectDialog.cmdkheqj = micMode2;
                } else if (micMode2 != null && micMode2 != micMode3) {
                    sRInviteConnectDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}