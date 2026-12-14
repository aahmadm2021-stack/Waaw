package com.showroom.ui.dialog.home;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.ui.viewmodel.home.SRStartLiveViewModel;
import dykhpgtu.imykhjxu;
import irckwqgf.rmykpgbt;
import irckwqgf.vmkneqpo;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;

public final class SRRecoverDialog extends BaseDialogFragment<imykhjxu> {
    public final ViewModelLazy rayksgxt;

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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public SRRecoverDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.home.SRRecoverDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRStartLiveViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.home.SRRecoverDialog$special$$inlined$viewModels$default$2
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
    }

    public final void bindData() {
        hnqsgjbt.ameqpsol(((imykhjxu) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRRecoverDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/end_settlement").navigation();
                SRRecoverDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((imykhjxu) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRRecoverDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final SRRecoverDialog sRRecoverDialog = SRRecoverDialog.this;
                PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((Fragment) sRRecoverDialog), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRRecoverDialog$checkPermission$1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(Boolean bool) {
                        vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar;
                        vmkneqpo vmkneqpoVar2;
                        if (bool.booleanValue()) {
                            String str = rcmdsgjl.ameqpsol;
                            if (str != null && str.length() != 0 && (vmkneqpoVar2 = rcmdsgjl.rayksgxt) != null) {
                                vmkneqpoVar2.invoke();
                            }
                            String str2 = com.showroom.cmnpsoju.ameqpsol;
                            if (str2 != null && str2.length() != 0 && (vmkneqpoVar = com.showroom.cmnpsoju.rayksgxt) != null) {
                                vmkneqpoVar.invoke();
                            }
                            ((SRStartLiveViewModel) sRRecoverDialog.rayksgxt.getValue()).ivramyku();
                        } else {
                            ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_live_permission_error));
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((SRStartLiveViewModel) this.rayksgxt.getValue()).vrmdykex.ihpsofjb((Object) null);
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_show_recover_live, (ViewGroup) null, false);
        LinearLayout linearLayout = linearLayoutInflate;
        int i = R.id.tvCancel;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, linearLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tvConfirm;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, linearLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tvMessage;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMessage, linearLayoutInflate) != null) {
                    i = R.id.tvTips;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, linearLayoutInflate) != null) {
                        return new imykhjxu(linearLayout, textViewIcdkqoxt, textViewIcdkqoxt2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        ViewModelLazy viewModelLazy = this.rayksgxt;
        SRStartLiveViewModel sRStartLiveViewModel = (SRStartLiveViewModel) viewModelLazy.getValue();
        androidx.lifecycle.ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        sRStartLiveViewModel.ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRRecoverDialog.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                SRRecoverDialog.this.showLoading(bool2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRStartLiveViewModel sRStartLiveViewModel2 = (SRStartLiveViewModel) viewModelLazy.getValue();
        androidx.lifecycle.ircmdwst viewLifecycleOwner2 = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner2, "viewLifecycleOwner");
        sRStartLiveViewModel2.vrmdykex.adhwqgfj(viewLifecycleOwner2, new vmkneqpo(new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRRecoverDialog.onViewCreated.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRCommonRoomInfoBean;
                if (sRCommonRoomInfoBean2 != null) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/showroom_list").withSerializable("roomInfo", sRCommonRoomInfoBean2).navigation();
                    SRRecoverDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}