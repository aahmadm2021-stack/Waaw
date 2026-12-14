package com.showroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.neqsfblt;
import com.beauty.dialog.BeautySettingDialog;
import com.beauty.manager.BeautyManager;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.SVGAImageView2;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.showroom.MicMode;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.ServiceManager;
import com.showroom.ui.dialog.SRFuncDialog;
import com.showroom.ui.dialog.ShowRoomChatInputDialog;
import com.showroom.ui.dialog.ShowRoomEmoticonsDialog;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.showroom.ui.viewmodel.vrmdykex;
import dykhpgtu.icmykgfx;
import irckwqgf.rmykpgbt;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmdnweqx;
import kotlin.rayksgxt;
import kotlin.reflect.cdhnwfbx;
import mdhnqpfx.ikhwpfjl;

public final class SRBottomFragment extends ShowRoomBaseFragment<com.showroom.ui.viewmodel.vmkneqpo, icmykgfx> {
    public final rayksgxt vrmdykex = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<SRLinkMicViewModel>() { // from class: com.showroom.ui.fragment.SRBottomFragment$mVideoChatViewModel$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final SRLinkMicViewModel invoke() {
            rmdnweqx rmdnweqxVarVmkneqpo = ircmdwst.vmkneqpo(SRLinkMicViewModel.class);
            final SRBottomFragment sRBottomFragment = this.rayksgxt;
            return (SRLinkMicViewModel) cmykqsjt.vmkneqpo(sRBottomFragment, rmdnweqxVarVmkneqpo, new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.SRBottomFragment$mVideoChatViewModel$2$invoke$$inlined$activityViewModels$default$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final cmhnepox invoke() {
                    return acdywgoj.rayksgxt.ikhwpfjl(sRBottomFragment, "requireActivity()", "requireActivity().viewModelStore");
                }
            }, new irckwqgf.vmkneqpo<androidx.lifecycle.icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.SRBottomFragment$mVideoChatViewModel$2$invoke$$inlined$activityViewModels$default$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final androidx.lifecycle.icmykgfx.cmnpsoju invoke() {
                    return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", sRBottomFragment);
                }
            }).getValue();
        }
    });
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.SRBottomFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<androidx.lifecycle.icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.SRBottomFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final androidx.lifecycle.icmykgfx.cmnpsoju invoke() {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_bottom, (ViewGroup) null, false);
        int i = R.id.bottomLine;
        if (cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.ivBeauty;
            ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.ivBeauty, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.ivChatEmoji;
                ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.ivChatEmoji, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.ivFun;
                    ImageView imageViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.ivFun, constraintLayoutInflate);
                    if (imageViewIcdkqoxt3 != null) {
                        i = R.id.ivInteraction;
                        ImageView imageViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.ivInteraction, constraintLayoutInflate);
                        if (imageViewIcdkqoxt4 != null) {
                            i = R.id.llChat;
                            LinearLayout linearLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.llChat, constraintLayoutInflate);
                            if (linearLayoutIcdkqoxt != null) {
                                i = R.id.svgaSendGift;
                                SVGAImageView2 sVGAImageView2Icdkqoxt = cdhnwfbx.icdkqoxt(R.id.svgaSendGift, constraintLayoutInflate);
                                if (sVGAImageView2Icdkqoxt != null) {
                                    i = R.id.tvInteraction;
                                    TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tvInteraction, constraintLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        return new icmykgfx(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, linearLayoutIcdkqoxt, sVGAImageView2Icdkqoxt, textViewIcdkqoxt);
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

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<com.showroom.ui.viewmodel.vmkneqpo> irmysgfb() {
        return com.showroom.ui.viewmodel.vmkneqpo.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void ryqsgofu(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
        ConstraintLayout constraintLayout = ((icmykgfx) vrahqpbl()).vmkneqpo;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(constraintLayout, true);
        ((icmykgfx) vrahqpbl()).ikhwpfjl.rmdnweqx("icon_send_gift.svga");
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean isShow = bool;
                ImageView imageView = ((icmykgfx) SRBottomFragment.this.vrahqpbl()).cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivBeauty");
                kotlin.jvm.internal.cdhnwfbx.ivramyku(isShow, "isShow");
                hnqsgjbt.adhwqgfj(imageView, isShow.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        rayksgxt rayksgxtVar = this.vrmdykex;
        ((SRLinkMicViewModel) rayksgxtVar.getValue()).rmykpgbt.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Pair<? extends Boolean, ? extends Boolean>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment.setLiveDataObserve.2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
                Pair<? extends Boolean, ? extends Boolean> pair2 = pair;
                if (pair2 != null) {
                    SRBottomFragment sRBottomFragment = SRBottomFragment.this;
                    ImageView imageView = ((icmykgfx) sRBottomFragment.vrahqpbl()).ivramyku;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivInteraction");
                    hnqsgjbt.adhwqgfj(imageView, ((Boolean) pair2.rayksgxt).booleanValue());
                    icmykgfx icmykgfxVar = (icmykgfx) sRBottomFragment.vrahqpbl();
                    icmykgfxVar.ivramyku.setSelected(((Boolean) pair2.ivramyku).booleanValue());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((SRLinkMicViewModel) rayksgxtVar.getValue()).vryhnwqf.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Pair<? extends Boolean, ? extends String>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment.setLiveDataObserve.3
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends Boolean, ? extends String> pair) {
                Pair<? extends Boolean, ? extends String> pair2 = pair;
                SRBottomFragment sRBottomFragment = SRBottomFragment.this;
                TextView textView = ((icmykgfx) sRBottomFragment.vrahqpbl()).vrmdykex;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.tvInteraction");
                hnqsgjbt.adhwqgfj(textView, ((Boolean) pair2.rayksgxt).booleanValue());
                icmykgfx icmykgfxVar = (icmykgfx) sRBottomFragment.vrahqpbl();
                icmykgfxVar.vrmdykex.setText((CharSequence) pair2.ivramyku);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        ConstraintLayout constraintLayout = ((icmykgfx) vrahqpbl()).vmkneqpo;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(constraintLayout, false);
        ((icmykgfx) vrahqpbl()).ikhwpfjl.vrmdykex();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        hnqsgjbt.ameqpsol(((icmykgfx) vrahqpbl()).adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomChatInputDialog showRoomChatInputDialog = new ShowRoomChatInputDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                showRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((icmykgfx) vrahqpbl()).ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomEmoticonsDialog showRoomEmoticonsDialog = new ShowRoomEmoticonsDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                showRoomEmoticonsDialog.iadhwegf(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((icmykgfx) vrahqpbl()).ivramyku, 1000L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final SRBottomFragment sRBottomFragment = this.rayksgxt;
                PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo(sRBottomFragment), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$3.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(Boolean bool) {
                        Object next;
                        SRCommonVideoChat sRCommonVideoChat;
                        if (bool.booleanValue()) {
                            SRBottomFragment sRBottomFragment2 = sRBottomFragment;
                            vrmdykex vrmdykexVar = (vrmdykex) sRBottomFragment2.irdyhqob.getValue();
                            MicMode micMode = (MicMode) vrmdykexVar.vrdkhpbx.rayksgxt();
                            SRCommonVideoChat sRCommonVideoChat2 = null;
                            if (micMode != null && micMode.vmkneqpo()) {
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                                String strRayksgxt = ihpsofjbVarRayksgxt != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt) : null;
                                Iterable iterable = (List) vrmdykexVar.vryhnwqf.rayksgxt();
                                if (iterable != null) {
                                    Iterator it2 = iterable.iterator();
                                    do {
                                        if (!it2.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it2.next();
                                        sRCommonVideoChat = ((vrmdykex.cmnpsoju) next).vmkneqpo;
                                    } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null, strRayksgxt));
                                    vrmdykex.cmnpsoju cmnpsojuVar = (vrmdykex.cmnpsoju) next;
                                    if (cmnpsojuVar != null) {
                                        sRCommonVideoChat2 = cmnpsojuVar.vmkneqpo;
                                    }
                                }
                            }
                            SRLinkMicViewModel.rmdnweqx((SRLinkMicViewModel) sRBottomFragment2.vrmdykex.getValue(), sRCommonVideoChat2, 1);
                        } else {
                            ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_live_permission_error));
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((icmykgfx) vrahqpbl()).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                irkhnesg.cmnpsoju cmnpsojuVar = ServiceManager.vmkneqpo().rmykpgbt;
                BeautyManager beautyManager = cmnpsojuVar != null ? cmnpsojuVar.adhwqgfj : null;
                if (beautyManager != null) {
                    BeautySettingDialog.vmkneqpo vmkneqpoVar = BeautySettingDialog.vryhnwqf;
                    SRBottomFragment$initListener$4$1$dialog$1 downloadSuccess = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$4$1$dialog$1
                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            ServiceManager.vmkneqpo().adhwqgfj();
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    };
                    vmkneqpoVar.getClass();
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(downloadSuccess, "downloadSuccess");
                    BeautySettingDialog beautySettingDialog = new BeautySettingDialog();
                    beautySettingDialog.adhwqgfj = beautyManager;
                    beautySettingDialog.cmdkheqj = downloadSuccess;
                    beautySettingDialog.show(this.rayksgxt.getChildFragmentManager(), "BeautySettingDialog");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((icmykgfx) vrahqpbl()).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRFuncDialog sRFuncDialog = new SRFuncDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                sRFuncDialog.iadhwegf(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((icmykgfx) vrahqpbl()).ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRBottomFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRBottomFragment sRBottomFragment = this.rayksgxt;
                String str = sRBottomFragment.ircdkpjt().adhwqgfj;
                String str2 = sRBottomFragment.ircdkpjt().ikhwpfjl;
                FragmentManager parentFragmentManager = sRBottomFragment.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/send_gift").withString("sendWay", "/module_showroom/activity/showroom_list").withString("roomId", str).withString("receiveUser", str2).navigation();
                kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_showroom/dialog/send_gift");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}