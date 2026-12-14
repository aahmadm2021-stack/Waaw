package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.lucky_bag.SendLuckyBagDialogViewModel;
import dkwegfbl.vmkneqpo;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rcmqpgjt.cdykhepx;
import rykwsojt.icknpfbx;

public final class SendLuckyBagDialog extends BaseDialogFragment<icknpfbx> {
    public long irdyhqob;
    public final cmnpsoju rayksgxt = new cmnpsoju(this);
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt adhwqgfj = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<SendLuckyBagSelectCoinGiftParentFragment>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog$sendLuckyBagFragment$2
        @Override // irckwqgf.vmkneqpo
        public final SendLuckyBagSelectCoinGiftParentFragment invoke() {
            return new SendLuckyBagSelectCoinGiftParentFragment();
        }
    });
    public final kotlin.rayksgxt ikhwpfjl = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<SendLuckyBagRulesFragment>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog$luckyBagRulesFragment$2
        @Override // irckwqgf.vmkneqpo
        public final SendLuckyBagRulesFragment invoke() {
            return new SendLuckyBagRulesFragment();
        }
    });
    public boolean vrmdykex = true;

    public static final class cmnpsoju implements kotlin.rayksgxt<SendLuckyBagDialogViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SendLuckyBagDialogViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.lucky_bag.SendLuckyBagDialogViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SendLuckyBagDialogViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            SendLuckyBagDialogViewModel sendLuckyBagDialogViewModel = this.rayksgxt;
            if (sendLuckyBagDialogViewModel != null) {
                return sendLuckyBagDialogViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SendLuckyBagDialogViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final void mdkepoxu(SendLuckyBagDialog sendLuckyBagDialog) {
        ((icknpfbx) ((BaseDialogFragment) sendLuckyBagDialog).mBinding).cmnpsoju.setImageResource(R.mipmap.send_lucky_bag_rules_back);
        FragmentManager childFragmentManager = sendLuckyBagDialog.getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
        if (sendLuckyBagDialog.vknwsglu().isAdded()) {
            vmkneqpoVar.cdhnwfbx(sendLuckyBagDialog.vknwsglu());
        }
        kotlin.rayksgxt rayksgxtVar = sendLuckyBagDialog.ikhwpfjl;
        if (((SendLuckyBagRulesFragment) rayksgxtVar.getValue()).isAdded()) {
            vmkneqpoVar.cmdkheqj((SendLuckyBagRulesFragment) rayksgxtVar.getValue());
        } else {
            vmkneqpoVar.adhwqgfj(R.id.fl_lucky_bag_content, (SendLuckyBagRulesFragment) rayksgxtVar.getValue(), (String) null, 1);
        }
        vmkneqpoVar.vrdkhpbx();
    }

    public static final void vrahqpbl(SendLuckyBagDialog sendLuckyBagDialog) {
        ((icknpfbx) ((BaseDialogFragment) sendLuckyBagDialog).mBinding).cmnpsoju.setImageResource(R.mipmap.send_lucky_bag_rules);
        FragmentManager childFragmentManager = sendLuckyBagDialog.getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
        kotlin.rayksgxt rayksgxtVar = sendLuckyBagDialog.ikhwpfjl;
        if (((SendLuckyBagRulesFragment) rayksgxtVar.getValue()).isAdded()) {
            vmkneqpoVar.cdhnwfbx((SendLuckyBagRulesFragment) rayksgxtVar.getValue());
        }
        if (sendLuckyBagDialog.vknwsglu().isAdded()) {
            vmkneqpoVar.cmdkheqj(sendLuckyBagDialog.vknwsglu());
        } else {
            vmkneqpoVar.adhwqgfj(R.id.fl_lucky_bag_content, sendLuckyBagDialog.vknwsglu(), (String) null, 1);
        }
        vmkneqpoVar.vrdkhpbx();
    }

    public final void bindData() {
        SendLuckyBagDialogViewModel sendLuckyBagDialogViewModelVcdkgjlt = vcdkgjlt();
        long j = sendLuckyBagDialogViewModelVcdkgjlt.vrdkhpbx + 1;
        sendLuckyBagDialogViewModelVcdkgjlt.vrdkhpbx = j;
        sendLuckyBagDialogViewModelVcdkgjlt.vryhnwqf = Long.valueOf(j);
        sendLuckyBagDialogViewModelVcdkgjlt.rmykpgbt.ihpsofjb((Object) null);
        sendLuckyBagDialogViewModelVcdkgjlt.rmdnweqx.ihpsofjb((Object) null);
        this.irdyhqob = sendLuckyBagDialogViewModelVcdkgjlt.vrdkhpbx;
        FragmentManager childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = rayksgxt.ivramyku(childFragmentManager, childFragmentManager);
        vmkneqpoVarIvramyku.ikhwpfjl(R.id.fl_lucky_bag_content, vknwsglu(), (String) null);
        vmkneqpoVarIvramyku.vrdkhpbx();
        this.vrmdykex = true;
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((icknpfbx) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SendLuckyBagDialog sendLuckyBagDialog = SendLuckyBagDialog.this;
                boolean z = sendLuckyBagDialog.vrmdykex;
                sendLuckyBagDialog.vrmdykex = !z;
                if (z) {
                    SendLuckyBagDialog.mdkepoxu(sendLuckyBagDialog);
                } else {
                    SendLuckyBagDialog.vrahqpbl(sendLuckyBagDialog);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((icknpfbx) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog.bindData.2
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 0).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        vcdkgjlt().cmdkheqj();
        vcdkgjlt().irdyhqob();
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_send_lucky_bag, viewGroup, false);
        int i = R.id.fl_lucky_bag_content;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_lucky_bag_content, constraintLayoutInflate) != null) {
            i = R.id.iv_lucky_bag_rules;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_lucky_bag_rules, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.ll_wallet;
                FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_wallet, constraintLayoutInflate);
                if (frameLayoutIcdkqoxt != null) {
                    i = R.id.tv_wallet_coin_count;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_wallet_coin_count, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.view_bg;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_bg, constraintLayoutInflate) != null) {
                            return new icknpfbx(frameLayoutIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt, constraintLayoutInflate);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onDestroyView() {
        SendLuckyBagDialogViewModel sendLuckyBagDialogViewModelVcdkgjlt = vcdkgjlt();
        long j = this.irdyhqob;
        Long l = sendLuckyBagDialogViewModelVcdkgjlt.vryhnwqf;
        if (l != null && l.longValue() == j) {
            sendLuckyBagDialogViewModelVcdkgjlt.vryhnwqf = null;
            sendLuckyBagDialogViewModelVcdkgjlt.rmykpgbt.ihpsofjb((Object) null);
            sendLuckyBagDialogViewModelVcdkgjlt.rmdnweqx.ihpsofjb((Object) null);
        }
        super.onDestroyView();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        super.setLiveDataObserve(viewLifecycleOwner);
        SendLuckyBagDialogViewModel sendLuckyBagDialogViewModelVcdkgjlt = vcdkgjlt();
        sendLuckyBagDialogViewModelVcdkgjlt.rmykpgbt.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                Long l2 = l;
                if (l2 != null) {
                    SendLuckyBagDialog sendLuckyBagDialog = SendLuckyBagDialog.this;
                    if (l2.longValue() == sendLuckyBagDialog.irdyhqob) {
                        sendLuckyBagDialog.vcdkgjlt().rmykpgbt.ihpsofjb((Object) null);
                        sendLuckyBagDialog.dismissAllowingStateLoss();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().ihpsofjb.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                SendLuckyBagDialog.this.showLoading(Boolean.valueOf(cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().irdyhqob.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                ((icknpfbx) ((BaseDialogFragment) SendLuckyBagDialog.this).mBinding).rayksgxt.setText(cdykhepxVar.ameqpsol());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) this.ivramyku.getValue()).vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.SendLuckyBagDialog.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r2) {
                SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                String strIvramyku = r2.ivramyku();
                if (strIvramyku == null) {
                    strIvramyku = "";
                }
                vmkneqpoVar.getClass();
                if (SeatsType.vmkneqpo.rayksgxt(strIvramyku)) {
                    SendLuckyBagDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final SendLuckyBagDialogViewModel vcdkgjlt() {
        return (SendLuckyBagDialogViewModel) this.rayksgxt.getValue();
    }

    public final SendLuckyBagSelectCoinGiftParentFragment vknwsglu() {
        return (SendLuckyBagSelectCoinGiftParentFragment) this.adhwqgfj.getValue();
    }
}