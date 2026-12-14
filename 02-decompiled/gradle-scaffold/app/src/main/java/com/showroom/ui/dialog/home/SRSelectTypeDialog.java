package com.showroom.ui.dialog.home;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.showroom.ui.viewmodel.home.SRStartLiveViewModel;
import dykhpgtu.vmnepjlt;
import irckwqgf.rmykpgbt;
import irckwqgf.vmkneqpo;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;

public final class SRSelectTypeDialog extends BaseDialogFragment<vmnepjlt> {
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

    public SRSelectTypeDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRStartLiveViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog$special$$inlined$viewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_select_type, (ViewGroup) null, false);
        int i = R.id.iv_close;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.iv_video_icon;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_video_icon, constraintLayoutInflate) != null) {
                i = R.id.iv_voice_icon;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_icon, constraintLayoutInflate) != null) {
                    i = R.id.tv_title;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                        i = R.id.v_video_bg;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_video_bg, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            i = R.id.v_voice_bg;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_voice_bg, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                return new vmnepjlt(constraintLayoutInflate, imageViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2);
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

    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        SRStartLiveViewModel sRStartLiveViewModelVrahqpbl = vrahqpbl();
        androidx.lifecycle.ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        sRStartLiveViewModelVrahqpbl.ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                SRSelectTypeDialog.this.showLoading(bool2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRStartLiveViewModel sRStartLiveViewModelVrahqpbl2 = vrahqpbl();
        androidx.lifecycle.ircmdwst viewLifecycleOwner2 = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner2, "viewLifecycleOwner");
        sRStartLiveViewModelVrahqpbl2.adhwqgfj.adhwqgfj(viewLifecycleOwner2, new vmkneqpo(new rmykpgbt<SRStartLiveViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog.onViewCreated.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRStartLiveViewModel.cmnpsoju cmnpsojuVar) {
                String strVmnepjlt;
                SRStartLiveViewModel.cmnpsoju it = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(it, "it");
                if (it instanceof SRStartLiveViewModel.cmnpsoju.C٠٠٢٦cmnpsoju) {
                    VoiceRoomInfoBean voiceRoomInfoBean = ((SRStartLiveViewModel.cmnpsoju.C٠٠٢٦cmnpsoju) it).vmkneqpo;
                    if (voiceRoomInfoBean != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                        EnterVoiceRoomUtils.ivramyku(strVmnepjlt, (irckwqgf.vmkneqpo) null);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
                if (it instanceof SRStartLiveViewModel.cmnpsoju.vmkneqpo) {
                    vrmdykex.ihpsofjb("/module_voiceroom/activity/voiceroom_create");
                } else if (it instanceof SRStartLiveViewModel.cmnpsoju.ameqpsol) {
                    ikhwpfjl.cmnpsoju(((SRStartLiveViewModel.cmnpsoju.ameqpsol) it).vmkneqpo);
                }
                SRSelectTypeDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRStartLiveViewModel sRStartLiveViewModelVrahqpbl3 = vrahqpbl();
        androidx.lifecycle.ircmdwst viewLifecycleOwner3 = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner3, "viewLifecycleOwner");
        sRStartLiveViewModelVrahqpbl3.ikhwpfjl.adhwqgfj(viewLifecycleOwner3, new vmkneqpo(new rmykpgbt<SRStartLiveViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog.onViewCreated.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRStartLiveViewModel.vmkneqpo vmkneqpoVar) {
                SRStartLiveViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof SRStartLiveViewModel.vmkneqpo.cmnpsoju;
                SRSelectTypeDialog sRSelectTypeDialog = SRSelectTypeDialog.this;
                if (z) {
                    FragmentManager parentFragmentManager = sRSelectTypeDialog.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/recover").navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    DialogFragment dialogFragment = (DialogFragment) objNavigation;
                    Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/recover");
                    if (!parentFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                        dialogFragment.show(parentFragmentManager, "/module_showroom/dialog/recover");
                    }
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.C٠٠٢٧vmkneqpo) {
                    vrmdykex.ihpsofjb("/module_showroom/activity/preview");
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.rayksgxt) {
                    FragmentActivity fragmentActivityRequireActivity = sRSelectTypeDialog.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(fragmentActivityRequireActivity, 1);
                    vrmdykexVar.irdyhqob((String) null);
                    vrmdykexVar.adhwqgfj(((SRStartLiveViewModel.vmkneqpo.rayksgxt) it).vmkneqpo);
                    vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                    vrmdykexVar.show();
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.ameqpsol) {
                    ikhwpfjl.cmnpsoju(((SRStartLiveViewModel.vmkneqpo.ameqpsol) it).vmkneqpo);
                }
                sRSelectTypeDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((vmnepjlt) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 7));
        hnqsgjbt.ameqpsol(((vmnepjlt) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog.onViewCreated.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view2) {
                View it = view2;
                cdhnwfbx.adhwqgfj(it, "it");
                final SRSelectTypeDialog sRSelectTypeDialog = SRSelectTypeDialog.this;
                PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((Fragment) sRSelectTypeDialog), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog$checkPermission$1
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
                            sRSelectTypeDialog.vrahqpbl().vrmdykex();
                        } else {
                            ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_live_permission_error));
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((vmnepjlt) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.home.SRSelectTypeDialog.onViewCreated.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view2) {
                irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar;
                irckwqgf.vmkneqpo vmkneqpoVar2;
                View it = view2;
                cdhnwfbx.adhwqgfj(it, "it");
                String str = rcmdsgjl.ameqpsol;
                if (str != null && str.length() != 0 && (vmkneqpoVar2 = rcmdsgjl.rayksgxt) != null) {
                    vmkneqpoVar2.invoke();
                }
                String str2 = com.showroom.cmnpsoju.ameqpsol;
                if (str2 != null && str2.length() != 0 && (vmkneqpoVar = com.showroom.cmnpsoju.rayksgxt) != null) {
                    vmkneqpoVar.invoke();
                }
                SRSelectTypeDialog.this.vrahqpbl().ikhwpfjl();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final SRStartLiveViewModel vrahqpbl() {
        return (SRStartLiveViewModel) this.rayksgxt.getValue();
    }

    public final void bindData() {
    }
}