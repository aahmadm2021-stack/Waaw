package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.MsgServiceObserve;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.services.RTCService;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.ApplyUpMicWaitingFragment;
import com.voiceroom.ui.dialog.AudienceApplyUpMicDialog;
import com.voiceroom.ui.dialog.VoiceRoomChatInputDialog;
import com.voiceroom.ui.dialog.VoiceRoomEmoticonsDialog;
import com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog;
import com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog;
import com.voiceroom.ui.viewmodel.VoiceRoomBottomBarViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import kotlin.jvm.internal.Lambda;
import rykwsojt.irayqsjb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomBottomBarFragment extends BaseFragment<irayqsjb> implements irmyhnqs.ameqpsol, irmyhnqs.rayksgxt {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final cmnpsoju vrmdykex = new cmnpsoju(this);
    public final String irdyhqob = "conversationDialogTag";

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomBottomBarViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomBottomBarViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomBottomBarViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomBottomBarViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomBottomBarViewModel voiceRoomBottomBarViewModel = this.rayksgxt;
            if (voiceRoomBottomBarViewModel != null) {
                return voiceRoomBottomBarViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomBottomBarViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_voice_room_bottom_bar, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.cl_apply_mic_list;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_apply_mic_list, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                i = R.id.iv_apply_up_mic_list;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_apply_up_mic_list, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_chat_emoji;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_chat_emoji, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.iv_func;
                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_func, constraintLayoutInflate);
                        if (imageViewIcdkqoxt3 != null) {
                            i = R.id.iv_microphone;
                            ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_microphone, constraintLayoutInflate);
                            if (imageViewIcdkqoxt4 != null) {
                                i = R.id.iv_p2p_chat_msg;
                                ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_p2p_chat_msg, constraintLayoutInflate);
                                if (imageViewIcdkqoxt5 != null) {
                                    i = R.id.ll_chat;
                                    LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_chat, constraintLayoutInflate);
                                    if (linearLayoutIcdkqoxt != null) {
                                        i = R.id.svga_send_gift;
                                        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_send_gift, constraintLayoutInflate);
                                        if (sVGAImageView2Icdkqoxt != null) {
                                            i = R.id.tv_apply_up_mic_count;
                                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_apply_up_mic_count, constraintLayoutInflate);
                                            if (viewIcdkqoxt != null) {
                                                i = R.id.v_voice_room_bottom_bar_msg_unread;
                                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_voice_room_bottom_bar_msg_unread, constraintLayoutInflate);
                                                if (viewIcdkqoxt2 != null) {
                                                    return new irayqsjb(constraintLayoutInflate, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, imageViewIcdkqoxt5, linearLayoutIcdkqoxt, sVGAImageView2Icdkqoxt, viewIcdkqoxt, viewIcdkqoxt2);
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

    public final VoiceRoomViewModel ircdkpjt() {
        return (VoiceRoomViewModel) this.ikhwpfjl.getValue();
    }

    @Override // irmyhnqs.rayksgxt
    public final void myweqsfj() {
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(constraintLayout, true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        VoiceRoomBottomBarViewModel voiceRoomBottomBarViewModel = (VoiceRoomBottomBarViewModel) this.vrmdykex.getValue();
        voiceRoomBottomBarViewModel.vrmdykex.ihpsofjb(Integer.valueOf(((MsgService) voiceRoomBottomBarViewModel.adhwqgfj.getValue()).getTotalUnreadCount()));
        ((MsgServiceObserve) voiceRoomBottomBarViewModel.ikhwpfjl.getValue()).observeRecentContact(voiceRoomBottomBarViewModel.irdyhqob, false);
    }

    @Override // irmyhnqs.ameqpsol
    public final void rcdeqgof() {
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        hnqsgjbt.cmnpsoju(constraintLayout, true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ikhwpfjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/dialog/bottom_sheet_conversation").navigation();
                kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                VoiceRoomBottomBarFragment voiceRoomBottomBarFragment = this.rayksgxt;
                FragmentManager parentFragmentManager = voiceRoomBottomBarFragment.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                com.example.common.utils.rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager, voiceRoomBottomBarFragment.irdyhqob);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomChatInputDialog voiceRoomChatInputDialog = new VoiceRoomChatInputDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                voiceRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomFuncV2Dialog voiceRoomFuncV2Dialog = new VoiceRoomFuncV2Dialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                voiceRoomFuncV2Dialog.iadhwegf(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().irdyhqob, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomBottomBarFragment voiceRoomBottomBarFragment = this.rayksgxt;
                Fragment fragmentIvhgbltu = voiceRoomBottomBarFragment.getParentFragmentManager().ivhgbltu("VoiceRoomGiftDialog");
                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                    VoiceRoomGiftDialog voiceRoomGiftDialog = new VoiceRoomGiftDialog();
                    FragmentManager parentFragmentManager = voiceRoomBottomBarFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    voiceRoomGiftDialog.ryqsgofu(parentFragmentManager);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomBottomBarFragment voiceRoomBottomBarFragment = this.rayksgxt;
                VoiceRoomViewModel voiceRoomViewModelIrcdkpjt = voiceRoomBottomBarFragment.ircdkpjt();
                boolean z = !voiceRoomBottomBarFragment.vrahqpbl().adhwqgfj.isSelected();
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomViewModelIrcdkpjt.iramdesf;
                if (cmnpsojuVar != null) {
                    ((RTCService) cmnpsojuVar.rayksgxt(RTCService.class)).ikhwpfjl(z);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                new VoiceRoomEmoticonsDialog().show(this.rayksgxt.getChildFragmentManager(), "VoiceRoomEmoticonsDialog");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomBottomBarFragment voiceRoomBottomBarFragment = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) voiceRoomBottomBarFragment.ircdkpjt().adhwqgfj.rayksgxt();
                if ((voiceRoomInfoBean == null || !voiceRoomInfoBean.ivmyhnfx()) && (voiceRoomInfoBean == null || !voiceRoomInfoBean.cmhnepox())) {
                    new AudienceApplyUpMicDialog().show(voiceRoomBottomBarFragment.getChildFragmentManager(), "AudienceApplyUpMicDialog");
                } else {
                    new ApplyUpMicWaitingFragment().show(voiceRoomBottomBarFragment.getChildFragmentManager(), "ApplyUpMicWaitingFragment");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().irdyhqob.rmdnweqx("icon_send_gift.svga");
        cmnpsoju cmnpsojuVar = this.vrmdykex;
        ((VoiceRoomBottomBarViewModel) cmnpsojuVar.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer it = num;
                View view = this.rayksgxt.vrahqpbl().rmdnweqx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view, "mBinding.vVoiceRoomBottomBarMsgUnread");
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                hnqsgjbt.adhwqgfj(view, it.intValue() > 0);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cdhnwfbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = rmykpgbtVar;
                VoiceRoomBottomBarFragment voiceRoomBottomBarFragment = this.rayksgxt;
                hnqsgjbt.adhwqgfj(voiceRoomBottomBarFragment.vrahqpbl().adhwqgfj, rmykpgbtVar2.cmnpsoju);
                irayqsjb irayqsjbVarVrahqpbl = voiceRoomBottomBarFragment.vrahqpbl();
                irayqsjbVarVrahqpbl.adhwqgfj.setSelected(rmykpgbtVar2.ivramyku);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                ConstraintLayout constraintLayout = this.rayksgxt.vrahqpbl().cmnpsoju;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.clApplyMicList");
                hnqsgjbt.adhwqgfj(constraintLayout, !voiceRoomInfoBean.icmykgfx());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer it = num;
                View view = this.rayksgxt.vrahqpbl().cmdkheqj;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(view, "mBinding.tvApplyUpMicCount");
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                hnqsgjbt.adhwqgfj(view, it.intValue() > 0);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomBottomBarFragment$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r3) {
                VoiceRoomBottomBarFragment voiceRoomBottomBarFragment = this.rayksgxt;
                hnqsgjbt.adhwqgfj(voiceRoomBottomBarFragment.vrahqpbl().cmnpsoju, !r3.rmdnweqx());
                hnqsgjbt.adhwqgfj(voiceRoomBottomBarFragment.vrahqpbl().cmdkheqj, false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomBottomBarViewModel voiceRoomBottomBarViewModel = (VoiceRoomBottomBarViewModel) cmnpsojuVar.getValue();
        voiceRoomBottomBarViewModel.vrmdykex.ihpsofjb(Integer.valueOf(((MsgService) voiceRoomBottomBarViewModel.adhwqgfj.getValue()).getTotalUnreadCount()));
        ((MsgServiceObserve) voiceRoomBottomBarViewModel.ikhwpfjl.getValue()).observeRecentContact(voiceRoomBottomBarViewModel.irdyhqob, true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}