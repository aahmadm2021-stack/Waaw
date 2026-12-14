package com.showroom.ui.dialog.linkMic;

import com.bufallobill.pikatburungributmerdu.R;

import amdyhsgb.ikhwpfjl;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.lifecycle.rweobxtu;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.hnqsgjbt;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.showroom.services.ServiceManager;
import com.showroom.services.dispatcher.attachment.MicModeInfoAttachment;
import com.showroom.services.dispatcher.attachment.SRCloseConnectAttachment;
import com.showroom.services.dispatcher.attachment.SRDisconnectConnectAttachment;
import com.showroom.services.dispatcher.attachment.SRMuteMicTypeAttachment;
import com.showroom.services.dispatcher.attachment.SRRejectMicAttachment;
import com.showroom.services.ivhgbltu;
import com.showroom.ui.viewmodel.linkMic.SRLiveInteractionViewModel;
import dykhpgtu.rcmdsgjl;
import irckwqgf.rmykpgbt;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import racmeofx.adhwqgfj;

public final class SRLiveInteractionDialog extends BaseDialogFragment<rcmdsgjl> {
    public Boolean adhwqgfj;
    public Boolean ikhwpfjl;
    public Boolean ivramyku;
    public String rayksgxt = "";
    public final ViewModelLazy vrmdykex;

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

    public SRLiveInteractionDialog() {
        Boolean bool = Boolean.FALSE;
        this.ivramyku = bool;
        this.adhwqgfj = bool;
        this.ikhwpfjl = bool;
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLiveInteractionViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog$special$$inlined$viewModels$default$2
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
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        hnqsgjbt.ameqpsol(((rcmdsgjl) ((BaseDialogFragment) this).mBinding).cmdkheqj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRLiveInteractionDialog sRLiveInteractionDialog = SRLiveInteractionDialog.this;
                sRLiveInteractionDialog.iadhwegf().adhwqgfj(sRLiveInteractionDialog.rayksgxt, false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((rcmdsgjl) ((BaseDialogFragment) this).mBinding).vrmdykex, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRLiveInteractionDialog sRLiveInteractionDialog = SRLiveInteractionDialog.this;
                sRLiveInteractionDialog.iadhwegf().adhwqgfj(sRLiveInteractionDialog.rayksgxt, true);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((rcmdsgjl) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRLiveInteractionDialog sRLiveInteractionDialog = SRLiveInteractionDialog.this;
                SRLiveInteractionViewModel.ikhwpfjl(sRLiveInteractionDialog.iadhwegf(), sRLiveInteractionDialog.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((rcmdsgjl) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.bindData.4
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ServiceManager.vmkneqpo().vrmdykex(null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((rcmdsgjl) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRLiveInteractionDialog sRLiveInteractionDialog = SRLiveInteractionDialog.this;
                FragmentActivity fragmentActivityRequireActivity = sRLiveInteractionDialog.requireActivity();
                cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, -1);
                vrmdykexVar.irdyhqob(sRLiveInteractionDialog.getString(R.string.showroom_text_confirm_disconnect_title));
                vrmdykexVar.adhwqgfj(sRLiveInteractionDialog.getString(R.string.showroom_text_confirm_disconnect_tips));
                vrmdykexVar.irdyhqob = new adhwqgfj(sRLiveInteractionDialog);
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_live_interaction, viewGroup, false);
        int i = R.id.barrierBottom;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.barrierBottom, constraintLayoutInflate) != null) {
            i = R.id.funBut;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.funBut, constraintLayoutInflate) != null) {
                i = R.id.ivCameraIcon;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivCameraIcon, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.ivCameraIconll;
                    LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivCameraIconll, constraintLayoutInflate);
                    if (linearLayoutIcdkqoxt != null) {
                        i = R.id.ivDisconnectIcon;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivDisconnectIcon, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.ivDisconnectIconll;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivDisconnectIconll, constraintLayoutInflate) != null) {
                                i = R.id.ivMuteIcon;
                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivMuteIcon, constraintLayoutInflate);
                                if (imageViewIcdkqoxt3 != null) {
                                    i = R.id.ivMuteIconll;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivMuteIconll, constraintLayoutInflate) != null) {
                                        i = R.id.ivVideoIcon;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVideoIcon, constraintLayoutInflate) != null) {
                                            i = R.id.ivVoiceIcon;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceIcon, constraintLayoutInflate) != null) {
                                                i = R.id.tvCamera;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCamera, constraintLayoutInflate) != null) {
                                                    i = R.id.tvDisconnect;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvDisconnect, constraintLayoutInflate) != null) {
                                                        i = R.id.tvMute;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMute, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt != null) {
                                                            i = R.id.tvTitle;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate) != null) {
                                                                i = R.id.vModeBg;
                                                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vModeBg, constraintLayoutInflate);
                                                                if (viewIcdkqoxt != null) {
                                                                    i = R.id.vVideoBg;
                                                                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVideoBg, constraintLayoutInflate);
                                                                    if (viewIcdkqoxt2 != null) {
                                                                        i = R.id.vVideoSelect;
                                                                        View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVideoSelect, constraintLayoutInflate);
                                                                        if (viewIcdkqoxt3 != null) {
                                                                            i = R.id.vVoiceBg;
                                                                            View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVoiceBg, constraintLayoutInflate);
                                                                            if (viewIcdkqoxt4 != null) {
                                                                                i = R.id.vVoiceSelect;
                                                                                View viewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vVoiceSelect, constraintLayoutInflate);
                                                                                if (viewIcdkqoxt5 != null) {
                                                                                    return new rcmdsgjl(constraintLayoutInflate, imageViewIcdkqoxt, linearLayoutIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, textViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3, viewIcdkqoxt4, viewIcdkqoxt5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final SRLiveInteractionViewModel iadhwegf() {
        return (SRLiveInteractionViewModel) this.vrmdykex.getValue();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        SRLiveInteractionViewModel sRLiveInteractionViewModelIadhwegf = iadhwegf();
        Boolean bool = Boolean.FALSE;
        sRLiveInteractionViewModelIadhwegf.ikhwpfjl.ihpsofjb(bool);
        SRLiveInteractionViewModel sRLiveInteractionViewModelIadhwegf2 = iadhwegf();
        sRLiveInteractionViewModelIadhwegf2.ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                if (bool2.booleanValue()) {
                    SRLiveInteractionDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRLiveInteractionViewModel sRLiveInteractionViewModelIadhwegf3 = iadhwegf();
        sRLiveInteractionViewModelIadhwegf3.vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                Boolean bool3 = bool2;
                bool3.booleanValue();
                SRLiveInteractionDialog.this.showLoading(bool3);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                Boolean bool3 = bool2;
                if (bool3 != null) {
                    boolean zBooleanValue = bool3.booleanValue();
                    SRLiveInteractionDialog sRLiveInteractionDialog = SRLiveInteractionDialog.this;
                    boolean z = !zBooleanValue;
                    ((rcmdsgjl) ((BaseDialogFragment) sRLiveInteractionDialog).mBinding).cmdkheqj.setSelected(z);
                    ((rcmdsgjl) ((BaseDialogFragment) sRLiveInteractionDialog).mBinding).rmdnweqx.setSelected(z);
                    ((rcmdsgjl) ((BaseDialogFragment) sRLiveInteractionDialog).mBinding).vrmdykex.setSelected(zBooleanValue);
                    ((rcmdsgjl) ((BaseDialogFragment) sRLiveInteractionDialog).mBinding).irdyhqob.setSelected(zBooleanValue);
                    LinearLayout linearLayout = ((rcmdsgjl) ((BaseDialogFragment) sRLiveInteractionDialog).mBinding).ameqpsol;
                    cdhnwfbx.ivramyku(linearLayout, "mBinding.ivCameraIconll");
                    hnqsgjbt.adhwqgfj(linearLayout, zBooleanValue);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.linkMic.SRLiveInteractionDialog.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool2) {
                Boolean bool3 = bool2;
                if (bool3 != null) {
                    boolean zBooleanValue = bool3.booleanValue();
                    SRLiveInteractionDialog sRLiveInteractionDialog = SRLiveInteractionDialog.this;
                    ((rcmdsgjl) ((BaseDialogFragment) sRLiveInteractionDialog).mBinding).adhwqgfj.setText(sRLiveInteractionDialog.getString(zBooleanValue ? R.string.showroom_text_unmute : R.string.showroom_text_mute));
                    ((rcmdsgjl) ((BaseDialogFragment) sRLiveInteractionDialog).mBinding).ivramyku.setSelected(zBooleanValue);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRLiveInteractionViewModel sRLiveInteractionViewModelIadhwegf4 = iadhwegf();
        Boolean bool2 = this.ivramyku;
        Boolean bool3 = this.adhwqgfj;
        rweobxtu<Boolean> rweobxtuVar = sRLiveInteractionViewModelIadhwegf4.ivramyku;
        if (bool2 == null) {
            bool2 = bool;
        }
        rweobxtuVar.ihpsofjb(bool2);
        rweobxtu<Boolean> rweobxtuVar2 = sRLiveInteractionViewModelIadhwegf4.adhwqgfj;
        if (bool3 != null) {
            bool = bool3;
        }
        rweobxtuVar2.ihpsofjb(bool);
        final SRLiveInteractionViewModel sRLiveInteractionViewModelIadhwegf5 = iadhwegf();
        final String str = this.rayksgxt;
        if (str == null) {
            str = "";
        }
        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(this.ikhwpfjl, Boolean.TRUE);
        final int i = 0;
        io.reactivex.disposables.cmnpsoju cmnpsojuVarCmnpsoju = ((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).rayksgxt.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strRayksgxt;
                Object obj2;
                Integer numRayksgxt;
                switch (i) {
                    case 0:
                        String roomId = str;
                        cdhnwfbx.adhwqgfj(roomId, "$roomId");
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numVmkneqpo = data.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 1:
                        String str2 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                        MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                        if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                            UserBean.rayksgxt.getClass();
                            iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                            if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                    sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                } else {
                                    sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 2:
                        SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                        String str3 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                        if (data3 != null) {
                            SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                            if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                String strIrdyhqob = data3.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                    rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                    Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                    if (boolVrdkhpbx != null) {
                                        rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        String str4 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                        SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                        if (data5 != null) {
                            Integer numVmkneqpo2 = data5.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                String strCmnpsoju = data5.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                    sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 4:
                        String str5 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                        if (data6 != null && str5.length() != 0) {
                            Integer numRayksgxt2 = data6.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                String strIrdyhqob2 = data6.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                    sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    adkhejbu.vmkneqpo.rayksgxt.getClass();
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                    break;
                                }
                            }
                        }
                        break;
                    case 5:
                        racmeofx.rayksgxt.vmkneqpo vmkneqpoVar = (racmeofx.rayksgxt.vmkneqpo) obj;
                        String str6 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                        if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar.vmkneqpo(), str6)) {
                            String strCmnpsoju2 = vmkneqpoVar.cmnpsoju();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 6:
                        adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                        String roomId2 = str;
                        cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        if (roomId2.length() != 0) {
                            adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                            if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    default:
                        racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                        String roomId3 = str;
                        cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        if (roomId3.length() != 0) {
                            racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                            if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = sRLiveInteractionViewModelIadhwegf5.rayksgxt;
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarCmnpsoju, vmkneqpoVar);
        final int i2 = 3;
        rayknepf.vmkneqpo.vrdkhpbx(((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).cmdkheqj.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strRayksgxt;
                Object obj2;
                Integer numRayksgxt;
                switch (i2) {
                    case 0:
                        String roomId = str;
                        cdhnwfbx.adhwqgfj(roomId, "$roomId");
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numVmkneqpo = data.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 1:
                        String str2 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                        MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                        if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                            UserBean.rayksgxt.getClass();
                            iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                            if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                    sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                } else {
                                    sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 2:
                        SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                        String str3 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                        if (data3 != null) {
                            SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                            if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                String strIrdyhqob = data3.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                    rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                    Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                    if (boolVrdkhpbx != null) {
                                        rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        String str4 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                        SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                        if (data5 != null) {
                            Integer numVmkneqpo2 = data5.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                String strCmnpsoju = data5.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                    sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 4:
                        String str5 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                        if (data6 != null && str5.length() != 0) {
                            Integer numRayksgxt2 = data6.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                String strIrdyhqob2 = data6.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                    sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    adkhejbu.vmkneqpo.rayksgxt.getClass();
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                    break;
                                }
                            }
                        }
                        break;
                    case 5:
                        racmeofx.rayksgxt.vmkneqpo vmkneqpoVar2 = (racmeofx.rayksgxt.vmkneqpo) obj;
                        String str6 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                        if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), str6)) {
                            String strCmnpsoju2 = vmkneqpoVar2.cmnpsoju();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 6:
                        adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                        String roomId2 = str;
                        cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        if (roomId2.length() != 0) {
                            adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                            if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    default:
                        racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                        String roomId3 = str;
                        cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        if (roomId3.length() != 0) {
                            racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                            if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i3 = 4;
        rayknepf.vmkneqpo.vrdkhpbx(((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).vrmdykex.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strRayksgxt;
                Object obj2;
                Integer numRayksgxt;
                switch (i3) {
                    case 0:
                        String roomId = str;
                        cdhnwfbx.adhwqgfj(roomId, "$roomId");
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numVmkneqpo = data.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 1:
                        String str2 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                        MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                        if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                            UserBean.rayksgxt.getClass();
                            iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                            if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                    sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                } else {
                                    sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 2:
                        SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                        String str3 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                        if (data3 != null) {
                            SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                            if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                String strIrdyhqob = data3.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                    rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                    Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                    if (boolVrdkhpbx != null) {
                                        rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        String str4 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                        SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                        if (data5 != null) {
                            Integer numVmkneqpo2 = data5.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                String strCmnpsoju = data5.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                    sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 4:
                        String str5 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                        if (data6 != null && str5.length() != 0) {
                            Integer numRayksgxt2 = data6.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                String strIrdyhqob2 = data6.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                    sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    adkhejbu.vmkneqpo.rayksgxt.getClass();
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                    break;
                                }
                            }
                        }
                        break;
                    case 5:
                        racmeofx.rayksgxt.vmkneqpo vmkneqpoVar2 = (racmeofx.rayksgxt.vmkneqpo) obj;
                        String str6 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                        if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), str6)) {
                            String strCmnpsoju2 = vmkneqpoVar2.cmnpsoju();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 6:
                        adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                        String roomId2 = str;
                        cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        if (roomId2.length() != 0) {
                            adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                            if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    default:
                        racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                        String roomId3 = str;
                        cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        if (roomId3.length() != 0) {
                            racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                            if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i4 = 5;
        rayknepf.vmkneqpo.vrdkhpbx(((com.showroom.services.ikhwpfjl) ServiceManager.cmnpsoju(com.showroom.services.ikhwpfjl.class)).ikhwpfjl.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strRayksgxt;
                Object obj2;
                Integer numRayksgxt;
                switch (i4) {
                    case 0:
                        String roomId = str;
                        cdhnwfbx.adhwqgfj(roomId, "$roomId");
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numVmkneqpo = data.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 1:
                        String str2 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                        MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                        if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                            UserBean.rayksgxt.getClass();
                            iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                            if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                    sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                } else {
                                    sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 2:
                        SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                        String str3 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                        if (data3 != null) {
                            SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                            if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                String strIrdyhqob = data3.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                    rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                    Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                    if (boolVrdkhpbx != null) {
                                        rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        String str4 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                        SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                        if (data5 != null) {
                            Integer numVmkneqpo2 = data5.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                String strCmnpsoju = data5.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                    sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 4:
                        String str5 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                        if (data6 != null && str5.length() != 0) {
                            Integer numRayksgxt2 = data6.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                String strIrdyhqob2 = data6.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                    sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    adkhejbu.vmkneqpo.rayksgxt.getClass();
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                    break;
                                }
                            }
                        }
                        break;
                    case 5:
                        racmeofx.rayksgxt.vmkneqpo vmkneqpoVar2 = (racmeofx.rayksgxt.vmkneqpo) obj;
                        String str6 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                        if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), str6)) {
                            String strCmnpsoju2 = vmkneqpoVar2.cmnpsoju();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 6:
                        adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                        String roomId2 = str;
                        cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        if (roomId2.length() != 0) {
                            adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                            if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    default:
                        racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                        String roomId3 = str;
                        cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        if (roomId3.length() != 0) {
                            racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                            if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i5 = 1;
        rayknepf.vmkneqpo.vrdkhpbx(((com.showroom.services.ikhwpfjl) ServiceManager.cmnpsoju(com.showroom.services.ikhwpfjl.class)).vrmdykex.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.ivramyku
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                switch (i5) {
                    case 0:
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 1:
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 2:
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    default:
                        SRLiveInteractionViewModel this$3 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i6 = 2;
        rayknepf.vmkneqpo.vrdkhpbx(((com.showroom.services.ikhwpfjl) ServiceManager.cmnpsoju(com.showroom.services.ikhwpfjl.class)).irdyhqob.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.ivramyku
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                switch (i6) {
                    case 0:
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 1:
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 2:
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    default:
                        SRLiveInteractionViewModel this$3 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i7 = 6;
        rayknepf.vmkneqpo.vrdkhpbx(((com.showroom.services.ikhwpfjl) ServiceManager.cmnpsoju(com.showroom.services.ikhwpfjl.class)).ameqpsol.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strRayksgxt;
                Object obj2;
                Integer numRayksgxt;
                switch (i7) {
                    case 0:
                        String roomId = str;
                        cdhnwfbx.adhwqgfj(roomId, "$roomId");
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numVmkneqpo = data.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 1:
                        String str2 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                        MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                        if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                            UserBean.rayksgxt.getClass();
                            iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                            if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                    sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                } else {
                                    sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 2:
                        SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                        String str3 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                        if (data3 != null) {
                            SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                            if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                String strIrdyhqob = data3.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                    rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                    Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                    if (boolVrdkhpbx != null) {
                                        rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        String str4 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                        SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                        if (data5 != null) {
                            Integer numVmkneqpo2 = data5.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                String strCmnpsoju = data5.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                    sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 4:
                        String str5 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                        if (data6 != null && str5.length() != 0) {
                            Integer numRayksgxt2 = data6.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                String strIrdyhqob2 = data6.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                    sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    adkhejbu.vmkneqpo.rayksgxt.getClass();
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                    break;
                                }
                            }
                        }
                        break;
                    case 5:
                        racmeofx.rayksgxt.vmkneqpo vmkneqpoVar2 = (racmeofx.rayksgxt.vmkneqpo) obj;
                        String str6 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                        if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), str6)) {
                            String strCmnpsoju2 = vmkneqpoVar2.cmnpsoju();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 6:
                        adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                        String roomId2 = str;
                        cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        if (roomId2.length() != 0) {
                            adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                            if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    default:
                        racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                        String roomId3 = str;
                        cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        if (roomId3.length() != 0) {
                            racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                            if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i8 = 7;
        rayknepf.vmkneqpo.vrdkhpbx(((com.showroom.services.ikhwpfjl) ServiceManager.cmnpsoju(com.showroom.services.ikhwpfjl.class)).rayksgxt.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strRayksgxt;
                Object obj2;
                Integer numRayksgxt;
                switch (i8) {
                    case 0:
                        String roomId = str;
                        cdhnwfbx.adhwqgfj(roomId, "$roomId");
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                        if (data != null) {
                            Integer numVmkneqpo = data.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 1:
                        String str2 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                        MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                        if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                            UserBean.rayksgxt.getClass();
                            iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                            if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                        if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                if (sRCommonVideoChat2 != null) {
                                    rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                    Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                    Boolean bool4 = Boolean.TRUE;
                                    rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                    sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                } else {
                                    sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 2:
                        SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                        String str3 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                        if (data3 != null) {
                            SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                            if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                String strIrdyhqob = data3.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                    rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                    Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                    if (boolVrdkhpbx != null) {
                                        rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 3:
                        String str4 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                        SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                        if (data5 != null) {
                            Integer numVmkneqpo2 = data5.vmkneqpo();
                            if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                String strCmnpsoju = data5.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                    sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                }
                                break;
                            }
                        }
                        break;
                    case 4:
                        String str5 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                        SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                        if (data6 != null && str5.length() != 0) {
                            Integer numRayksgxt2 = data6.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                String strIrdyhqob2 = data6.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                    sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    adkhejbu.vmkneqpo.rayksgxt.getClass();
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                    break;
                                }
                            }
                        }
                        break;
                    case 5:
                        racmeofx.rayksgxt.vmkneqpo vmkneqpoVar2 = (racmeofx.rayksgxt.vmkneqpo) obj;
                        String str6 = str;
                        SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                        if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), str6)) {
                            String strCmnpsoju2 = vmkneqpoVar2.cmnpsoju();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    case 6:
                        adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                        String roomId2 = str;
                        cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        if (roomId2.length() != 0) {
                            adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                            if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                    default:
                        racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                        String roomId3 = str;
                        cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        if (roomId3.length() != 0) {
                            racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                            if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                break;
                            }
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i9 = 3;
        rayknepf.vmkneqpo.vrdkhpbx(((com.showroom.services.ikhwpfjl) ServiceManager.cmnpsoju(com.showroom.services.ikhwpfjl.class)).ivramyku.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.ivramyku
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                switch (i9) {
                    case 0:
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 1:
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 2:
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    default:
                        SRLiveInteractionViewModel this$3 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                }
            }
        }), vmkneqpoVar);
        final int i10 = 0;
        rayknepf.vmkneqpo.vrdkhpbx(((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).ihpsofjb.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.ivramyku
            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 1:
                        SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    case 2:
                        SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                    default:
                        SRLiveInteractionViewModel this$3 = sRLiveInteractionViewModelIadhwegf5;
                        cdhnwfbx.adhwqgfj(this$3, "this$0");
                        this$3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                        break;
                }
            }
        }), vmkneqpoVar);
        if (zVmkneqpo) {
            final int i11 = 1;
            rayknepf.vmkneqpo.vrdkhpbx(((com.showroom.services.ikhwpfjl) ServiceManager.cmnpsoju(com.showroom.services.ikhwpfjl.class)).vrdkhpbx.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strRayksgxt;
                    Object obj2;
                    Integer numRayksgxt;
                    switch (i11) {
                        case 0:
                            String roomId = str;
                            cdhnwfbx.adhwqgfj(roomId, "$roomId");
                            SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                            cdhnwfbx.adhwqgfj(this$0, "this$0");
                            SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                            if (data != null) {
                                Integer numVmkneqpo = data.vmkneqpo();
                                if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                    this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            String str2 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                            MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                            if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                                if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                            if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                                obj2 = next;
                                            }
                                        }
                                    }
                                    SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                    if (sRCommonVideoChat2 != null) {
                                        rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                        Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                        Boolean bool4 = Boolean.TRUE;
                                        rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                        sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                    } else {
                                        sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    }
                                    break;
                                }
                            }
                            break;
                        case 2:
                            SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                            String str3 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                            SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                            if (data3 != null) {
                                SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                                if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                    String strIrdyhqob = data3.irdyhqob();
                                    UserBean.rayksgxt.getClass();
                                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                    if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                        rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                        Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                        if (boolVrdkhpbx != null) {
                                            rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            String str4 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                            SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                            if (data5 != null) {
                                Integer numVmkneqpo2 = data5.vmkneqpo();
                                if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                    String strCmnpsoju = data5.cmnpsoju();
                                    UserBean.rayksgxt.getClass();
                                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                        sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    }
                                    break;
                                }
                            }
                            break;
                        case 4:
                            String str5 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                            SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                            if (data6 != null && str5.length() != 0) {
                                Integer numRayksgxt2 = data6.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                    String strIrdyhqob2 = data6.irdyhqob();
                                    UserBean.rayksgxt.getClass();
                                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                    if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                        sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                                        mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                        break;
                                    }
                                }
                            }
                            break;
                        case 5:
                            racmeofx.rayksgxt.vmkneqpo vmkneqpoVar2 = (racmeofx.rayksgxt.vmkneqpo) obj;
                            String str6 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                            if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), str6)) {
                                String strCmnpsoju2 = vmkneqpoVar2.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                    sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        case 6:
                            adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                            String roomId2 = str;
                            cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                            SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                            cdhnwfbx.adhwqgfj(this$1, "this$0");
                            if (roomId2.length() != 0) {
                                adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                                if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                    this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        default:
                            racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                            String roomId3 = str;
                            cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                            SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                            cdhnwfbx.adhwqgfj(this$2, "this$0");
                            if (roomId3.length() != 0) {
                                racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                                if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                    this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        } else {
            final int i12 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(((ivhgbltu) ServiceManager.cmnpsoju(ivhgbltu.class)).rmykpgbt.cmnpsoju(new ikhwpfjl() { // from class: com.showroom.ui.viewmodel.linkMic.rayksgxt
                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strRayksgxt;
                    Object obj2;
                    Integer numRayksgxt;
                    switch (i12) {
                        case 0:
                            String roomId = str;
                            cdhnwfbx.adhwqgfj(roomId, "$roomId");
                            SRLiveInteractionViewModel this$0 = sRLiveInteractionViewModelIadhwegf5;
                            cdhnwfbx.adhwqgfj(this$0, "this$0");
                            SRCloseConnectAttachment.ConnectNumberData data = ((SRCloseConnectAttachment) obj).getData();
                            if (data != null) {
                                Integer numVmkneqpo = data.vmkneqpo();
                                if (cdhnwfbx.vmkneqpo(numVmkneqpo != null ? numVmkneqpo.toString() : null, roomId)) {
                                    this$0.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        case 1:
                            String str2 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel = sRLiveInteractionViewModelIadhwegf5;
                            MicModeInfoAttachment.MicModeInfoData data2 = ((MicModeInfoAttachment) obj).getData();
                            if (data2 != null && cdhnwfbx.vmkneqpo(data2.vmkneqpo(), str2)) {
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                                if (ihpsofjbVarRayksgxt != null && (strRayksgxt = com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt)) != null) {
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
                                            if (cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                                obj2 = next;
                                            }
                                        }
                                    }
                                    SRCommonVideoChat sRCommonVideoChat2 = (SRCommonVideoChat) obj2;
                                    if (sRCommonVideoChat2 != null) {
                                        rweobxtu<Boolean> rweobxtuVar3 = sRLiveInteractionViewModel.ivramyku;
                                        Boolean boolVryhnwqf = sRCommonVideoChat2.vryhnwqf();
                                        Boolean bool4 = Boolean.TRUE;
                                        rweobxtuVar3.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(boolVryhnwqf, bool4)));
                                        sRLiveInteractionViewModel.adhwqgfj.ihpsofjb(Boolean.valueOf(cdhnwfbx.vmkneqpo(sRCommonVideoChat2.vrdkhpbx(), bool4)));
                                    } else {
                                        sRLiveInteractionViewModel.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    }
                                    break;
                                }
                            }
                            break;
                        case 2:
                            SRMuteMicTypeAttachment sRMuteMicTypeAttachment = (SRMuteMicTypeAttachment) obj;
                            String str3 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel2 = sRLiveInteractionViewModelIadhwegf5;
                            SRCommonVideoChat data3 = sRMuteMicTypeAttachment.getData();
                            if (data3 != null) {
                                SRCommonVideoChat data4 = sRMuteMicTypeAttachment.getData();
                                if (cdhnwfbx.vmkneqpo((data4 == null || (numRayksgxt = data4.rayksgxt()) == null) ? null : numRayksgxt.toString(), str3) && data3.irdyhqob() != null) {
                                    String strIrdyhqob = data3.irdyhqob();
                                    UserBean.rayksgxt.getClass();
                                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
                                    if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt2 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt2) : null)) {
                                        rweobxtu<Boolean> rweobxtuVar4 = sRLiveInteractionViewModel2.adhwqgfj;
                                        Boolean boolVrdkhpbx = data3.vrdkhpbx();
                                        if (boolVrdkhpbx != null) {
                                            rweobxtuVar4.ihpsofjb(boolVrdkhpbx);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            String str4 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel3 = sRLiveInteractionViewModelIadhwegf5;
                            SRDisconnectConnectAttachment.DisconnectConnectData data5 = ((SRDisconnectConnectAttachment) obj).getData();
                            if (data5 != null) {
                                Integer numVmkneqpo2 = data5.vmkneqpo();
                                if (cdhnwfbx.vmkneqpo(numVmkneqpo2 != null ? numVmkneqpo2.toString() : null, str4)) {
                                    String strCmnpsoju = data5.cmnpsoju();
                                    UserBean.rayksgxt.getClass();
                                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt3 = UserBean.vmkneqpo.rayksgxt();
                                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, ihpsofjbVarRayksgxt3 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt3) : null)) {
                                        sRLiveInteractionViewModel3.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    }
                                    break;
                                }
                            }
                            break;
                        case 4:
                            String str5 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel4 = sRLiveInteractionViewModelIadhwegf5;
                            SRCommonVideoChat data6 = ((SRRejectMicAttachment) obj).getData();
                            if (data6 != null && str5.length() != 0) {
                                Integer numRayksgxt2 = data6.rayksgxt();
                                if (cdhnwfbx.vmkneqpo(numRayksgxt2 != null ? numRayksgxt2.toString() : null, str5)) {
                                    String strIrdyhqob2 = data6.irdyhqob();
                                    UserBean.rayksgxt.getClass();
                                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt4 = UserBean.vmkneqpo.rayksgxt();
                                    if (cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt4 != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt4) : null)) {
                                        sRLiveInteractionViewModel4.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                                        mdhnqpfx.ikhwpfjl.cmnpsoju(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.showroom_text_you_rejected));
                                        break;
                                    }
                                }
                            }
                            break;
                        case 5:
                            racmeofx.rayksgxt.vmkneqpo vmkneqpoVar2 = (racmeofx.rayksgxt.vmkneqpo) obj;
                            String str6 = str;
                            SRLiveInteractionViewModel sRLiveInteractionViewModel5 = sRLiveInteractionViewModelIadhwegf5;
                            if (str6.length() != 0 && cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), str6)) {
                                String strCmnpsoju2 = vmkneqpoVar2.cmnpsoju();
                                UserBean.rayksgxt.getClass();
                                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                                if (cdhnwfbx.vmkneqpo(strCmnpsoju2, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                    sRLiveInteractionViewModel5.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        case 6:
                            adhwqgfj adhwqgfjVar = (adhwqgfj) obj;
                            String roomId2 = str;
                            cdhnwfbx.adhwqgfj(roomId2, "$roomId");
                            SRLiveInteractionViewModel this$1 = sRLiveInteractionViewModelIadhwegf5;
                            cdhnwfbx.adhwqgfj(this$1, "this$0");
                            if (roomId2.length() != 0) {
                                adhwqgfj.vmkneqpo data7 = adhwqgfjVar.getData();
                                if (cdhnwfbx.vmkneqpo(data7 != null ? data7.vmkneqpo() : null, roomId2)) {
                                    this$1.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
                                }
                            }
                            break;
                        default:
                            racmeofx.ivramyku ivramykuVar = (racmeofx.ivramyku) obj;
                            String roomId3 = str;
                            cdhnwfbx.adhwqgfj(roomId3, "$roomId");
                            SRLiveInteractionViewModel this$2 = sRLiveInteractionViewModelIadhwegf5;
                            cdhnwfbx.adhwqgfj(this$2, "this$0");
                            if (roomId3.length() != 0) {
                                racmeofx.ivramyku.vmkneqpo data8 = ivramykuVar.getData();
                                if (cdhnwfbx.vmkneqpo(data8 != null ? data8.vmkneqpo() : null, roomId3)) {
                                    this$2.ikhwpfjl.ihpsofjb(Boolean.TRUE);
                                    break;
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