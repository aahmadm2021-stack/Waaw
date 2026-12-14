package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.lifecycle.rweobxtu;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.showroom.services.ServiceManager;
import com.showroom.services.dispatcher.attachment.MicModeInfoAttachment;
import com.showroom.services.dispatcher.attachment.SRDisconnectConnectAttachment;
import com.showroom.services.ikhwpfjl;
import com.showroom.services.ivhgbltu;
import com.showroom.ui.viewmodel.linkMic.SRHostLiveInteractionViewModel;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.showroom.ui.viewmodel.vrmdykex;
import dykhpgtu.vrdkhpbx;
import irckwqgf.rmykpgbt;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRHostLiveInteractionDialog extends BaseDialogFragment<vrdkhpbx> {
    public Boolean adhwqgfj;
    public final ViewModelLazy cmdkheqj;
    public Boolean ikhwpfjl;
    public Boolean irdyhqob;
    public String ivramyku;
    public String rayksgxt;
    public final ViewModelLazy rmdnweqx;
    public final ViewModelLazy rmykpgbt;
    public Boolean vrmdykex;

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

    public SRHostLiveInteractionDialog() {
        Boolean bool = Boolean.FALSE;
        this.adhwqgfj = bool;
        this.ikhwpfjl = bool;
        this.vrmdykex = Boolean.TRUE;
        this.irdyhqob = bool;
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.cmdkheqj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRHostLiveInteractionViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog$special$$inlined$viewModels$default$2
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
        this.rmdnweqx = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.rmykpgbt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog$special$$inlined$activityViewModels$default$4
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
        hnqsgjbt.ameqpsol(((vrdkhpbx) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRHostLiveInteractionDialog sRHostLiveInteractionDialog = SRHostLiveInteractionDialog.this;
                if (cdhnwfbx.vmkneqpo(sRHostLiveInteractionDialog.irdyhqob, Boolean.TRUE)) {
                    String str = sRHostLiveInteractionDialog.ivramyku;
                    if (str != null) {
                        FragmentManager parentFragmentManager = sRHostLiveInteractionDialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                        }
                    }
                } else {
                    SRLinkMicViewModel sRLinkMicViewModel = (SRLinkMicViewModel) sRHostLiveInteractionDialog.rmdnweqx.getValue();
                    String str2 = sRHostLiveInteractionDialog.ivramyku;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sRLinkMicViewModel.rachnptu.ihpsofjb(new SRLinkMicViewModel.cmnpsoju.ameqpsol(str2));
                }
                sRHostLiveInteractionDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((vrdkhpbx) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRHostLiveInteractionDialog sRHostLiveInteractionDialog = SRHostLiveInteractionDialog.this;
                if (cdhnwfbx.vmkneqpo(sRHostLiveInteractionDialog.irdyhqob, Boolean.TRUE)) {
                    sRHostLiveInteractionDialog.iadhwegf().adhwqgfj();
                } else {
                    SRLinkMicViewModel.vryhnwqf((SRLinkMicViewModel) sRHostLiveInteractionDialog.rmdnweqx.getValue());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((vrdkhpbx) ((BaseDialogFragment) this).mBinding).adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRHostLiveInteractionDialog sRHostLiveInteractionDialog = SRHostLiveInteractionDialog.this;
                if (cdhnwfbx.vmkneqpo(sRHostLiveInteractionDialog.irdyhqob, Boolean.TRUE)) {
                    SRHostLiveInteractionViewModel sRHostLiveInteractionViewModelIadhwegf = sRHostLiveInteractionDialog.iadhwegf();
                    rweobxtu<SRHostLiveInteractionViewModel.vmkneqpo> rweobxtuVar = sRHostLiveInteractionViewModelIadhwegf.irdyhqob;
                    SRHostLiveInteractionViewModel.vmkneqpo vmkneqpoVar = (SRHostLiveInteractionViewModel.vmkneqpo) rweobxtuVar.rayksgxt();
                    if (vmkneqpoVar != null) {
                        boolean z = !vmkneqpoVar.ameqpsol;
                        rweobxtuVar.ihpsofjb(new SRHostLiveInteractionViewModel.vmkneqpo(vmkneqpoVar.vmkneqpo, vmkneqpoVar.cmnpsoju, z));
                        sRHostLiveInteractionViewModelIadhwegf.cmdkheqj.ihpsofjb(Boolean.valueOf(z));
                    }
                } else {
                    SRLinkMicViewModel sRLinkMicViewModel = (SRLinkMicViewModel) sRHostLiveInteractionDialog.rmdnweqx.getValue();
                    rweobxtu<SRLinkMicViewModel.vmkneqpo> rweobxtuVar2 = sRLinkMicViewModel.ircmdwst;
                    Object obj = (SRLinkMicViewModel.vmkneqpo) rweobxtuVar2.rayksgxt();
                    if (obj == null) {
                        Boolean bool = sRLinkMicViewModel.ikhwpfjl;
                        obj = new SRLinkMicViewModel.vmkneqpo.C٠٠٢٩vmkneqpo(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                    }
                    if (!(obj instanceof SRLinkMicViewModel.vmkneqpo.C٠٠٢٩vmkneqpo) && !(obj instanceof SRLinkMicViewModel.vmkneqpo.cmnpsoju) && (obj instanceof SRLinkMicViewModel.vmkneqpo.ameqpsol)) {
                        SRLinkMicViewModel.vmkneqpo.ameqpsol ameqpsolVar = (SRLinkMicViewModel.vmkneqpo.ameqpsol) obj;
                        ameqpsolVar.cmnpsoju = !ameqpsolVar.cmnpsoju;
                        rweobxtuVar2.ihpsofjb(obj);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((vrdkhpbx) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRHostLiveInteractionDialog sRHostLiveInteractionDialog = SRHostLiveInteractionDialog.this;
                FragmentActivity fragmentActivityRequireActivity = sRHostLiveInteractionDialog.requireActivity();
                cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(fragmentActivityRequireActivity, -1);
                vrmdykexVar.irdyhqob(sRHostLiveInteractionDialog.getString(R.string.showroom_text_confirm_disconnect_title));
                vrmdykexVar.adhwqgfj(sRHostLiveInteractionDialog.getString(R.string.showroom_text_confirm_disconnect_tips));
                vrmdykexVar.irdyhqob = new rayksgxt(sRHostLiveInteractionDialog);
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_host_live_interaction, viewGroup, false);
        int i = R.id.allFunIcon;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.allFunIcon, constraintLayoutInflate) != null) {
            i = R.id.barrierBottom;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.barrierBottom, constraintLayoutInflate) != null) {
                i = R.id.funShowVideo;
                LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.funShowVideo, constraintLayoutInflate);
                if (linearLayoutIcdkqoxt != null) {
                    i = R.id.ivDisconnectIcon;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivDisconnectIcon, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.ivMuteIcon;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivMuteIcon, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.ivProfile;
                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivProfile, constraintLayoutInflate);
                            if (imageViewIcdkqoxt3 != null) {
                                i = R.id.ivShowVideo;
                                ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivShowVideo, constraintLayoutInflate);
                                if (imageViewIcdkqoxt4 != null) {
                                    i = R.id.tvDisconnect;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvDisconnect, constraintLayoutInflate) != null) {
                                        i = R.id.tvMute;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMute, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.tvProfile;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvProfile, constraintLayoutInflate) != null) {
                                                i = R.id.tvShowVideo;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvShowVideo, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tvTitle;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate) != null) {
                                                        return new vrdkhpbx(constraintLayoutInflate, linearLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, textViewIcdkqoxt, textViewIcdkqoxt2);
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

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final SRHostLiveInteractionViewModel iadhwegf() {
        return (SRHostLiveInteractionViewModel) this.cmdkheqj.getValue();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        SRHostLiveInteractionViewModel sRHostLiveInteractionViewModelIadhwegf = iadhwegf();
        Boolean bool = Boolean.FALSE;
        sRHostLiveInteractionViewModelIadhwegf.ikhwpfjl.ihpsofjb(bool);
        iadhwegf().ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                if (bool2.booleanValue()) {
                    SRHostLiveInteractionDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                Boolean bool3 = bool2;
                bool3.booleanValue();
                SRHostLiveInteractionDialog.this.showLoading(bool3);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        Boolean bool2 = this.irdyhqob;
        Boolean bool3 = Boolean.TRUE;
        if (cdhnwfbx.vmkneqpo(bool2, bool3)) {
            iadhwegf().irdyhqob.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<SRHostLiveInteractionViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.setLiveDataObserve.3
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(SRHostLiveInteractionViewModel.vmkneqpo vmkneqpoVar) {
                    SRHostLiveInteractionViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                    if (vmkneqpoVar2 != null) {
                        SRHostLiveInteractionDialog sRHostLiveInteractionDialog = SRHostLiveInteractionDialog.this;
                        LinearLayout linearLayout = ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).cmnpsoju;
                        cdhnwfbx.ivramyku(linearLayout, "mBinding.funShowVideo");
                        hnqsgjbt.adhwqgfj(linearLayout, vmkneqpoVar2.vmkneqpo);
                        ImageView imageView = ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).adhwqgfj;
                        boolean z = vmkneqpoVar2.ameqpsol;
                        imageView.setSelected(!z);
                        ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).vrmdykex.setText(sRHostLiveInteractionDialog.getString(z ? R.string.showroom_text_view_hide_video : R.string.showroom_text_view_show_video));
                        ImageView imageView2 = ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).rayksgxt;
                        boolean z2 = vmkneqpoVar2.cmnpsoju;
                        imageView2.setSelected(z2);
                        ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).ikhwpfjl.setText(sRHostLiveInteractionDialog.getString(z2 ? R.string.showroom_text_unmute : R.string.showroom_text_mute));
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            iadhwegf().cmdkheqj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.setLiveDataObserve.4
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Boolean bool4) throws NullPointerException {
                    Boolean bool5 = bool4;
                    bool5.getClass();
                    SRHostLiveInteractionDialog sRHostLiveInteractionDialog = SRHostLiveInteractionDialog.this;
                    vrmdykex vrmdykexVar = (vrmdykex) sRHostLiveInteractionDialog.rmykpgbt.getValue();
                    String str = sRHostLiveInteractionDialog.ivramyku;
                    if (str != null) {
                        Iterator it = vrmdykexVar.rcmdsgjl.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i = -1;
                                break;
                            }
                            SRCommonVideoChat sRCommonVideoChat = (SRCommonVideoChat) it.next();
                            if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, str)) {
                                break;
                            }
                            i++;
                        }
                        SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) kotlin.collections.neqsfblt.ivhgbltu(vrmdykexVar.rcmdsgjl, i);
                        if (sRCommonVideoChat2 != null) {
                            vrmdykexVar.myweqsfj.put(str, bool5);
                            vrmdykexVar.rcmdsgjl.set(i, SRCommonVideoChat.vmkneqpo(sRCommonVideoChat2, bool5, (String) null, 65527));
                            vrmdykexVar.adhwqgfj();
                        }
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        } else {
            ((SRLinkMicViewModel) this.rmdnweqx.getValue()).ircmdwst.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<SRLinkMicViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRHostLiveInteractionDialog.setLiveDataObserve.5
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(SRLinkMicViewModel.vmkneqpo vmkneqpoVar) {
                    SRLinkMicViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                    if (!(vmkneqpoVar2 instanceof SRLinkMicViewModel.vmkneqpo.C٠٠٢٩vmkneqpo) && !(vmkneqpoVar2 instanceof SRLinkMicViewModel.vmkneqpo.cmnpsoju) && (vmkneqpoVar2 instanceof SRLinkMicViewModel.vmkneqpo.ameqpsol)) {
                        SRLinkMicViewModel.vmkneqpo.ameqpsol ameqpsolVar = (SRLinkMicViewModel.vmkneqpo.ameqpsol) vmkneqpoVar2;
                        Boolean boolVryhnwqf = ameqpsolVar.ameqpsol.vryhnwqf();
                        Boolean bool4 = Boolean.TRUE;
                        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4);
                        SRHostLiveInteractionDialog sRHostLiveInteractionDialog = SRHostLiveInteractionDialog.this;
                        LinearLayout linearLayout = ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).cmnpsoju;
                        cdhnwfbx.ivramyku(linearLayout, "mBinding.funShowVideo");
                        hnqsgjbt.adhwqgfj(linearLayout, zVmkneqpo);
                        ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).adhwqgfj.setSelected(ameqpsolVar.cmnpsoju);
                        ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).vrmdykex.setText(sRHostLiveInteractionDialog.getString(ameqpsolVar.cmnpsoju ? R.string.showroom_text_view_show_video : R.string.showroom_text_view_hide_video));
                        boolean zVmkneqpo2 = cdhnwfbx.vmkneqpo(ameqpsolVar.ameqpsol.vrdkhpbx(), bool4);
                        ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).rayksgxt.setSelected(zVmkneqpo2);
                        ((vrdkhpbx) ((BaseDialogFragment) sRHostLiveInteractionDialog).mBinding).ikhwpfjl.setText(sRHostLiveInteractionDialog.getString(zVmkneqpo2 ? R.string.showroom_text_unmute : R.string.showroom_text_mute));
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        }
        SRHostLiveInteractionViewModel sRHostLiveInteractionViewModelIadhwegf2 = iadhwegf();
        String str = this.rayksgxt;
        if (str == null) {
            str = sRHostLiveInteractionViewModelIadhwegf2.ivramyku;
        }
        sRHostLiveInteractionViewModelIadhwegf2.ivramyku = str;
        SRHostLiveInteractionViewModel sRHostLiveInteractionViewModelIadhwegf3 = iadhwegf();
        String str2 = this.ivramyku;
        if (str2 == null) {
            str2 = sRHostLiveInteractionViewModelIadhwegf3.adhwqgfj;
        }
        sRHostLiveInteractionViewModelIadhwegf3.adhwqgfj = str2;
        iadhwegf().irdyhqob.ihpsofjb(new SRHostLiveInteractionViewModel.vmkneqpo(cdhnwfbx.vmkneqpo(this.adhwqgfj, bool3), cdhnwfbx.vmkneqpo(this.ikhwpfjl, bool3), !cdhnwfbx.vmkneqpo(this.vrmdykex, bool)));
        final SRHostLiveInteractionViewModel sRHostLiveInteractionViewModelIadhwegf4 = iadhwegf();
        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(this.irdyhqob, bool3);
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = sRHostLiveInteractionViewModelIadhwegf4.rayksgxt;
        if (zVmkneqpo) {
            final int i = 1;
            rayknepf.vmkneqpo.vrdkhpbx(((ikhwpfjl) ServiceManager.cmnpsoju(ikhwpfjl.class)).vrdkhpbx.cmnpsoju(new amdyhsgb.ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.cmnpsoju
                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Object obj2;
                    switch (i) {
                        case 0:
                            SRHostLiveInteractionViewModel this$0 = sRHostLiveInteractionViewModelIadhwegf4;
                            cdhnwfbx.adhwqgfj(this$0, "this$0");
                            SRDisconnectConnectAttachment.DisconnectConnectData data = ((SRDisconnectConnectAttachment) obj).getData();
                            if (data != null) {
                                Integer numVmkneqpo = data.vmkneqpo();
                                if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, this$0.ivramyku)) {
                                    this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        default:
                            SRHostLiveInteractionViewModel sRHostLiveInteractionViewModel = sRHostLiveInteractionViewModelIadhwegf4;
                            MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                            if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), sRHostLiveInteractionViewModel.ivramyku)) {
                                Iterable iterableRayksgxt = data2.rayksgxt();
                                if (iterableRayksgxt == null) {
                                    iterableRayksgxt = EmptyList.rayksgxt;
                                }
                                Iterator it = iterableRayksgxt.iterator();
                                while (true) {
                                    obj2 = null;
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        SRCommonVideoChat sRCommonVideoChat = (SRCommonVideoChat) next;
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, sRHostLiveInteractionViewModel.adhwqgfj) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<SRHostLiveInteractionViewModel.vmkneqpo> rweobxtuVar = sRHostLiveInteractionViewModel.irdyhqob;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    boolean zVmkneqpo2 = cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4);
                                    boolean zVmkneqpo3 = cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4);
                                    SRHostLiveInteractionViewModel.vmkneqpo vmkneqpoVar2 = (SRHostLiveInteractionViewModel.vmkneqpo) rweobxtuVar.rayksgxt();
                                    rweobxtuVar.ihpsofjb(new SRHostLiveInteractionViewModel.vmkneqpo(zVmkneqpo2, zVmkneqpo3, vmkneqpoVar2 != null ? vmkneqpoVar2.ameqpsol : !cdhnwfbx.vmkneqpo(sRCommonVideoChat2.cdhnwfbx(), Boolean.FALSE)));
                                } else {
                                    sRHostLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        } else {
            final int i2 = 0;
            rayknepf.vmkneqpo.vrdkhpbx(((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).cmdkheqj.cmnpsoju(new amdyhsgb.ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.cmnpsoju
                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Object obj2;
                    switch (i2) {
                        case 0:
                            SRHostLiveInteractionViewModel this$0 = sRHostLiveInteractionViewModelIadhwegf4;
                            cdhnwfbx.adhwqgfj(this$0, "this$0");
                            SRDisconnectConnectAttachment.DisconnectConnectData data = ((SRDisconnectConnectAttachment) obj).getData();
                            if (data != null) {
                                Integer numVmkneqpo = data.vmkneqpo();
                                if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, this$0.ivramyku)) {
                                    this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        default:
                            SRHostLiveInteractionViewModel sRHostLiveInteractionViewModel = sRHostLiveInteractionViewModelIadhwegf4;
                            MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                            if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), sRHostLiveInteractionViewModel.ivramyku)) {
                                Iterable iterableRayksgxt = data2.rayksgxt();
                                if (iterableRayksgxt == null) {
                                    iterableRayksgxt = EmptyList.rayksgxt;
                                }
                                Iterator it = iterableRayksgxt.iterator();
                                while (true) {
                                    obj2 = null;
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        SRCommonVideoChat sRCommonVideoChat = (SRCommonVideoChat) next;
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, sRHostLiveInteractionViewModel.adhwqgfj) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<SRHostLiveInteractionViewModel.vmkneqpo> rweobxtuVar = sRHostLiveInteractionViewModel.irdyhqob;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    boolean zVmkneqpo2 = cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4);
                                    boolean zVmkneqpo3 = cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4);
                                    SRHostLiveInteractionViewModel.vmkneqpo vmkneqpoVar2 = (SRHostLiveInteractionViewModel.vmkneqpo) rweobxtuVar.rayksgxt();
                                    rweobxtuVar.ihpsofjb(new SRHostLiveInteractionViewModel.vmkneqpo(zVmkneqpo2, zVmkneqpo3, vmkneqpoVar2 != null ? vmkneqpoVar2.ameqpsol : !cdhnwfbx.vmkneqpo(sRCommonVideoChat2.cdhnwfbx(), Boolean.FALSE)));
                                } else {
                                    sRHostLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}