package com.voiceroom.ui.fragment.pk;

import com.bufallobill.pikatburungributmerdu.R;

import android.animation.AnimatorSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.imynwpfb;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.PKUserBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.showroom.ui.dialog.ikhwpfjl;
import com.ss.bytertc.engine.type.UserMessageSendResult;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.mic_holder.PkMicSeatType;
import com.voiceroom.ui.adapter.mic_holder.PkMicSeatViewHolder;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.widgets.diff.MicDiff;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.ivykpsjb;
import rykwsojt.rahweqgl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), PK Team Leader vs Challenger
 * Domain Role Signals: PKUserBean, pKUserBean, pKUserBean2, voiceroom
 * Key Role Branches:
 *   - L381 [PK Role]: if (pKUserBean2 == null) {
 *   - L395 [PK Role]: if (cdhnwfbx.vmkneqpo(pKUserBean2.vmkneqpo(), "YES")) {
 *   - L423 [PK Role]: if (pKUserBean2 == null) {
 *   - L437 [PK Role]: if (cdhnwfbx.vmkneqpo(pKUserBean2.vmkneqpo(), "YES")) {
 *   - L537 [PK Role]: if (pKUserBean != null && !cdhnwfbx.vmkneqpo(pKUserBean.vmkneqpo(), "YES")) {
 */

public final class VoiceRoomPkHostFragment extends BaseFragment<ivykpsjb> {
    public com.voiceroom.ui.fragment.pk.cmnpsoju cdhnwfbx;
    public PkMicSeatViewHolder cmdkheqj;
    public AnimatorSet ihpsofjb;
    public com.voiceroom.ui.fragment.pk.vmkneqpo rachnptu;
    public VoiceRoomInfoBean.MicInfo rmdnweqx;
    public boolean vrdkhpbx;
    public boolean vryhnwqf;
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final cmnpsoju vrmdykex = new cmnpsoju(this);
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final int[] rmykpgbt = new int[2];

    public static final class ameqpsol implements kotlin.rayksgxt<com.voiceroom.ui.viewmodel.pk.cmnpsoju> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.pk.cmnpsoju rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.pk.cmnpsoju, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.pk.cmnpsoju getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.pk.cmnpsoju cmnpsojuVar = this.rayksgxt;
            if (cmnpsojuVar != null) {
                return cmnpsojuVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.pk.cmnpsoju.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar2) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar3 = cmnpsojuVar2;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar3 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar3);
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

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r1;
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

    public static final void ircdkpjt(VoiceRoomPkHostFragment voiceRoomPkHostFragment, PKUserBean pKUserBean) {
        voiceRoomPkHostFragment.getClass();
        String strCmnpsoju = pKUserBean.cmnpsoju();
        if (strCmnpsoju != null) {
            FragmentManager parentFragmentManager = voiceRoomPkHostFragment.getParentFragmentManager();
            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("VoiceRoomCardDialog");
            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/userCard", "userId", strCmnpsoju, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "VoiceRoomCardDialog");
            }
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_pk_host_mic, (ViewGroup) null, false);
        int i = R.id.host_mic;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.host_mic, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            rahweqgl rahweqglVarVmkneqpo = rahweqgl.vmkneqpo(viewIcdkqoxt);
            i = R.id.iv_mvp_avatar;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_mvp_avatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.ivMvpSeat;
                SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivMvpSeat, constraintLayoutInflate);
                if (sVGAImageView2Icdkqoxt != null) {
                    i = R.id.iv_star_avatar;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_star_avatar, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.ivStarSeat;
                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivStarSeat, constraintLayoutInflate);
                        if (imageViewIcdkqoxt3 != null) {
                            i = R.id.tv_mvp_name;
                            GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mvp_name, constraintLayoutInflate);
                            if (gradientMarqueeTextViewIcdkqoxt != null) {
                                i = R.id.tv_mvp_value;
                                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mvp_value, constraintLayoutInflate);
                                if (marqueeTextViewIcdkqoxt != null) {
                                    i = R.id.tv_star_name;
                                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_star_name, constraintLayoutInflate);
                                    if (gradientMarqueeTextViewIcdkqoxt2 != null) {
                                        i = R.id.tv_star_value;
                                        MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_star_value, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt2 != null) {
                                            return new ivykpsjb(constraintLayoutInflate, rahweqglVarVmkneqpo, imageViewIcdkqoxt, sVGAImageView2Icdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, gradientMarqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt2);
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

    public final com.voiceroom.ui.viewmodel.pk.cmnpsoju irmysgfb() {
        return (com.voiceroom.ui.viewmodel.pk.cmnpsoju) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        com.voiceroom.ui.fragment.pk.cmnpsoju cmnpsojuVar = this.cdhnwfbx;
        if (cmnpsojuVar != null && vrahqpbl().vmkneqpo.getViewTreeObserver().isAlive()) {
            vrahqpbl().vmkneqpo.getViewTreeObserver().removeOnPreDrawListener(cmnpsojuVar);
        }
        this.cdhnwfbx = null;
        AnimatorSet animatorSet = this.ihpsofjb;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.ihpsofjb = null;
        this.vryhnwqf = false;
        com.voiceroom.ui.fragment.pk.vmkneqpo vmkneqpoVar = this.rachnptu;
        if (vmkneqpoVar != null) {
            vrahqpbl().cmnpsoju.vmkneqpo.removeOnLayoutChangeListener(vmkneqpoVar);
        }
        this.rachnptu = null;
        vrahqpbl().cmnpsoju.vmkneqpo.setOnClickListener((View.OnClickListener) null);
        vrahqpbl().ameqpsol.setOnClickListener((View.OnClickListener) null);
        vrahqpbl().ivramyku.setOnClickListener((View.OnClickListener) null);
        vrahqpbl().rayksgxt.irdyhqob(true);
        this.cmdkheqj = null;
        this.rmdnweqx = null;
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        cmnpsoju cmnpsojuVar = this.vrmdykex;
        ((VoiceRoomMicViewModel) cmnpsojuVar.getValue()).vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:104:0x0132  */
            /* JADX WARN: Code duplicated, block: B:106:0x0136  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                PkMicSeatViewHolder pkMicSeatViewHolder;
                VoiceRoomInfoBean.User userIvramyku;
                VoiceRoomInfoBean.User userIvramyku2;
                VoiceRoomInfoBean.User userIvramyku3;
                VoiceRoomInfoBean.User userIvramyku4;
                VoiceRoomInfoBean.User userIvramyku5;
                VoiceRoomInfoBean.User userIvramyku6;
                VoiceRoomInfoBean.User userIvramyku7;
                VoiceRoomInfoBean.User userIvramyku8;
                VoiceRoomInfoBean.User userIvramyku9;
                VoiceRoomInfoBean.User userIvramyku10;
                List<? extends VoiceRoomInfoBean.MicInfo> list2 = list;
                String strCmdkheqj = null;
                VoiceRoomInfoBean.MicInfo micInfo = list2 != null ? (VoiceRoomInfoBean.MicInfo) kotlin.collections.neqsfblt.rmkwqpsb(list2) : null;
                VoiceRoomInfoBean.MicInfo micInfo2 = list2 != null ? (VoiceRoomInfoBean.MicInfo) kotlin.collections.neqsfblt.rmkwqpsb(list2) : null;
                VoiceRoomPkHostFragment voiceRoomPkHostFragment = VoiceRoomPkHostFragment.this;
                VoiceRoomInfoBean.MicInfo micInfo3 = voiceRoomPkHostFragment.rmdnweqx;
                if (cdhnwfbx.vmkneqpo((micInfo3 == null || (userIvramyku10 = micInfo3.ivramyku()) == null) ? null : userIvramyku10.getId(), (micInfo2 == null || (userIvramyku9 = micInfo2.ivramyku()) == null) ? null : userIvramyku9.getId())) {
                    if (cdhnwfbx.vmkneqpo(micInfo3 != null ? micInfo3.ameqpsol() : null, micInfo2 != null ? micInfo2.ameqpsol() : null)) {
                        List<Object> arrayList = new ArrayList<>();
                        if (!cdhnwfbx.vmkneqpo((micInfo3 == null || (userIvramyku8 = micInfo3.ivramyku()) == null) ? null : userIvramyku8.getAvatar(), (micInfo2 == null || (userIvramyku7 = micInfo2.ivramyku()) == null) ? null : userIvramyku7.getAvatar())) {
                            arrayList.add(MicDiff.rayksgxt);
                        }
                        if (!cdhnwfbx.vmkneqpo((micInfo3 == null || (userIvramyku6 = micInfo3.ivramyku()) == null) ? null : userIvramyku6.rayksgxt(), (micInfo2 == null || (userIvramyku5 = micInfo2.ivramyku()) == null) ? null : userIvramyku5.rayksgxt())) {
                            arrayList.add(MicDiff.ivramyku);
                        }
                        if (!cdhnwfbx.vmkneqpo((micInfo3 == null || (userIvramyku4 = micInfo3.ivramyku()) == null) ? null : userIvramyku4.irdyhqob(), (micInfo2 == null || (userIvramyku3 = micInfo2.ivramyku()) == null) ? null : userIvramyku3.irdyhqob())) {
                            arrayList.add(MicDiff.adhwqgfj);
                        }
                        if (!cdhnwfbx.vmkneqpo(micInfo3 != null ? micInfo3.rayksgxt() : null, micInfo2 != null ? micInfo2.rayksgxt() : null)) {
                            arrayList.add(MicDiff.ikhwpfjl);
                        }
                        if (!cdhnwfbx.vmkneqpo(micInfo3 != null ? micInfo3.ameqpsol() : null, micInfo2 != null ? micInfo2.ameqpsol() : null)) {
                            arrayList.add(MicDiff.vrmdykex);
                        }
                        String strCmdkheqj2 = (micInfo3 == null || (userIvramyku2 = micInfo3.ivramyku()) == null) ? null : userIvramyku2.cmdkheqj();
                        if (micInfo2 != null && (userIvramyku = micInfo2.ivramyku()) != null) {
                            strCmdkheqj = userIvramyku.cmdkheqj();
                        }
                        if (!cdhnwfbx.vmkneqpo(strCmdkheqj2, strCmdkheqj)) {
                            arrayList.add(MicDiff.irdyhqob);
                        }
                        PkMicSeatViewHolder pkMicSeatViewHolder2 = voiceRoomPkHostFragment.cmdkheqj;
                        if (pkMicSeatViewHolder2 != null) {
                            pkMicSeatViewHolder2.rayksgxt(micInfo2, arrayList);
                        }
                    } else {
                        pkMicSeatViewHolder = voiceRoomPkHostFragment.cmdkheqj;
                        if (pkMicSeatViewHolder != null) {
                            pkMicSeatViewHolder.ameqpsol(micInfo2, PkMicSeatType.Host);
                        }
                    }
                } else {
                    pkMicSeatViewHolder = voiceRoomPkHostFragment.cmdkheqj;
                    if (pkMicSeatViewHolder != null) {
                        pkMicSeatViewHolder.ameqpsol(micInfo2, PkMicSeatType.Host);
                    }
                }
                voiceRoomPkHostFragment.rmdnweqx = micInfo;
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<PKUserBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(PKUserBean pKUserBean) {
                Long lIrdyhqob;
                PKUserBean pKUserBean2 = pKUserBean;
                VoiceRoomPkHostFragment voiceRoomPkHostFragment = VoiceRoomPkHostFragment.this;
                if (pKUserBean2 == null) { // [ROLE: PK Role]
                    voiceRoomPkHostFragment.vrahqpbl().ameqpsol.setImageResource(R.mipmap.voiceroom_pk_mic_seat_mvp);
                } else {
                    ImageView imageView = voiceRoomPkHostFragment.vrahqpbl().ameqpsol;
                    cdhnwfbx.ivramyku(imageView, "mBinding.ivMvpAvatar");
                    String avatar = pKUserBean2.getAvatar();
                    String strRmykpgbt = null;
                    myweqsfj.ihpsofjb(imageView, avatar != null ? StringExtKt.vrmdykex(avatar) : null, iramdesf.vmkneqpo(94), iramdesf.vmkneqpo(UserMessageSendResult.USER_MESSAGE_SEND_RESULT_SERVER_PARAMS_NOT_SET));
                    ivykpsjb ivykpsjbVarVrahqpbl = voiceRoomPkHostFragment.vrahqpbl();
                    String strAmeqpsol = pKUserBean2.ameqpsol();
                    if (strAmeqpsol != null && (lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(strAmeqpsol)) != null) {
                        strRmykpgbt = rcmdsgjl.rmykpgbt(lIrdyhqob.longValue());
                    }
                    ivykpsjbVarVrahqpbl.vrmdykex.setText(strRmykpgbt);
                    if (cdhnwfbx.vmkneqpo(pKUserBean2.vmkneqpo(), "YES")) { // [ROLE: PK Role]
                        voiceRoomPkHostFragment.vrahqpbl().ikhwpfjl.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_mystery_man));
                    } else {
                        voiceRoomPkHostFragment.vrahqpbl().ikhwpfjl.setText(pKUserBean2.getName());
                        GradientMarqueeTextView gradientMarqueeTextView = voiceRoomPkHostFragment.vrahqpbl().ikhwpfjl;
                        cdhnwfbx.ivramyku(gradientMarqueeTextView, "mBinding.tvMvpName");
                        hnqsgjbt.rayksgxt(gradientMarqueeTextView, pKUserBean2.rayksgxt(), R.color.color_white);
                    }
                }
                GradientMarqueeTextView gradientMarqueeTextView2 = voiceRoomPkHostFragment.vrahqpbl().ikhwpfjl;
                cdhnwfbx.ivramyku(gradientMarqueeTextView2, "mBinding.tvMvpName");
                hnqsgjbt.cmnpsoju(gradientMarqueeTextView2, pKUserBean2 == null);
                MarqueeTextView marqueeTextView = voiceRoomPkHostFragment.vrahqpbl().vrmdykex;
                cdhnwfbx.ivramyku(marqueeTextView, "mBinding.tvMvpValue");
                hnqsgjbt.cmnpsoju(marqueeTextView, pKUserBean2 == null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<PKUserBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(PKUserBean pKUserBean) {
                Long lIrdyhqob;
                PKUserBean pKUserBean2 = pKUserBean;
                VoiceRoomPkHostFragment voiceRoomPkHostFragment = VoiceRoomPkHostFragment.this;
                if (pKUserBean2 == null) { // [ROLE: PK Role]
                    voiceRoomPkHostFragment.vrahqpbl().ivramyku.setImageResource(R.mipmap.voiceroom_pk_mic_seat_star);
                } else {
                    ImageView imageView = voiceRoomPkHostFragment.vrahqpbl().ivramyku;
                    cdhnwfbx.ivramyku(imageView, "mBinding.ivStarAvatar");
                    String avatar = pKUserBean2.getAvatar();
                    String strRmykpgbt = null;
                    myweqsfj.ihpsofjb(imageView, avatar != null ? StringExtKt.vrmdykex(avatar) : null, iramdesf.vmkneqpo(94), iramdesf.vmkneqpo(UserMessageSendResult.USER_MESSAGE_SEND_RESULT_SERVER_PARAMS_NOT_SET));
                    ivykpsjb ivykpsjbVarVrahqpbl = voiceRoomPkHostFragment.vrahqpbl();
                    String strAmeqpsol = pKUserBean2.ameqpsol();
                    if (strAmeqpsol != null && (lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(strAmeqpsol)) != null) {
                        strRmykpgbt = rcmdsgjl.rmykpgbt(lIrdyhqob.longValue());
                    }
                    ivykpsjbVarVrahqpbl.cmdkheqj.setText(strRmykpgbt);
                    if (cdhnwfbx.vmkneqpo(pKUserBean2.vmkneqpo(), "YES")) { // [ROLE: PK Role]
                        voiceRoomPkHostFragment.vrahqpbl().irdyhqob.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_mystery_man));
                    } else {
                        voiceRoomPkHostFragment.vrahqpbl().irdyhqob.setText(pKUserBean2.getName());
                        GradientMarqueeTextView gradientMarqueeTextView = voiceRoomPkHostFragment.vrahqpbl().irdyhqob;
                        cdhnwfbx.ivramyku(gradientMarqueeTextView, "mBinding.tvStarName");
                        hnqsgjbt.rayksgxt(gradientMarqueeTextView, pKUserBean2.rayksgxt(), R.color.color_white);
                    }
                }
                GradientMarqueeTextView gradientMarqueeTextView2 = voiceRoomPkHostFragment.vrahqpbl().irdyhqob;
                cdhnwfbx.ivramyku(gradientMarqueeTextView2, "mBinding.tvStarName");
                hnqsgjbt.cmnpsoju(gradientMarqueeTextView2, pKUserBean2 == null);
                MarqueeTextView marqueeTextView = voiceRoomPkHostFragment.vrahqpbl().cmdkheqj;
                cdhnwfbx.ivramyku(marqueeTextView, "mBinding.tvStarValue");
                hnqsgjbt.cmnpsoju(marqueeTextView, pKUserBean2 == null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                Long lIrdyhqob;
                String str2 = str;
                VoiceRoomPkHostFragment.this.vrahqpbl().vrmdykex.setText((str2 == null || (lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(str2)) == null) ? null : rcmdsgjl.rmykpgbt(lIrdyhqob.longValue()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                Long lIrdyhqob;
                String str2 = str;
                VoiceRoomPkHostFragment.this.vrahqpbl().cmdkheqj.setText((str2 == null || (lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(str2)) == null) ? null : rcmdsgjl.rmykpgbt(lIrdyhqob.longValue()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomMicViewModel) cmnpsojuVar.getValue()).cmdkheqj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<HashMap<String, Float>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment.setLiveDataObserve.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HashMap<String, Float> map) {
                VoiceRoomInfoBean.User userIvramyku;
                String strRmykpgbt;
                Float f;
                HashMap<String, Float> map2 = map;
                VoiceRoomPkHostFragment voiceRoomPkHostFragment = VoiceRoomPkHostFragment.this;
                VoiceRoomInfoBean.MicInfo micInfo = voiceRoomPkHostFragment.rmdnweqx;
                if (micInfo != null && (userIvramyku = micInfo.ivramyku()) != null && (strRmykpgbt = userIvramyku.rmykpgbt()) != null && (f = (Float) map2.get(strRmykpgbt)) != null) {
                    voiceRoomPkHostFragment.vrahqpbl().cmnpsoju.irdyhqob.setMicSoundLevel(f.floatValue());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.voiceroom.ui.fragment.pk.vmkneqpo vmkneqpoVar = new com.voiceroom.ui.fragment.pk.vmkneqpo(this, 0);
        this.rachnptu = vmkneqpoVar;
        vrahqpbl().cmnpsoju.vmkneqpo.addOnLayoutChangeListener(vmkneqpoVar);
        ConstraintLayout constraintLayout = vrahqpbl().cmnpsoju.vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.hostMic.root");
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(constraintLayout, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomPkHostFragment voiceRoomPkHostFragment = this.rayksgxt;
                VoiceRoomInfoBean.MicInfo micInfo = voiceRoomPkHostFragment.rmdnweqx;
                if (micInfo != null) {
                    ((VoiceRoomMicViewModel) voiceRoomPkHostFragment.vrmdykex.getValue()).rmdnweqx(micInfo, voiceRoomPkHostFragment);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomPkHostFragment voiceRoomPkHostFragment = this.rayksgxt;
                PKUserBean pKUserBean = (PKUserBean) voiceRoomPkHostFragment.irmysgfb().adhwqgfj.rayksgxt();
                if (pKUserBean != null && !cdhnwfbx.vmkneqpo(pKUserBean.vmkneqpo(), "YES")) { // [ROLE: PK Role]
                    VoiceRoomPkHostFragment.ircdkpjt(voiceRoomPkHostFragment, pKUserBean);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkHostFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomPkHostFragment voiceRoomPkHostFragment = this.rayksgxt;
                PKUserBean pKUserBean = (PKUserBean) voiceRoomPkHostFragment.irmysgfb().ikhwpfjl.rayksgxt();
                if (pKUserBean != null && !cdhnwfbx.vmkneqpo(pKUserBean.vmkneqpo(), "YES")) { // [ROLE: PK Role]
                    VoiceRoomPkHostFragment.ircdkpjt(voiceRoomPkHostFragment, pKUserBean);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        this.vryhnwqf = true;
        View view = vrahqpbl().ameqpsol;
        View view2 = vrahqpbl().rayksgxt;
        View view3 = vrahqpbl().ikhwpfjl;
        View view4 = vrahqpbl().vrmdykex;
        View view5 = vrahqpbl().ivramyku;
        View view6 = vrahqpbl().adhwqgfj;
        View view7 = vrahqpbl().irdyhqob;
        View view8 = vrahqpbl().cmdkheqj;
        View view9 = vrahqpbl().cmnpsoju.vmkneqpo;
        cdhnwfbx.ivramyku(view9, "mBinding.hostMic.root");
        for (View view10 : rachnptu.adhwqgfj(view, view2, view3, view4, view5, view6, view7, view8, view9)) {
            view10.setAlpha(0.0f);
            view10.setTranslationX(0.0f);
        }
        com.voiceroom.ui.fragment.pk.cmnpsoju cmnpsojuVar = this.cdhnwfbx;
        if (cmnpsojuVar != null && vrahqpbl().vmkneqpo.getViewTreeObserver().isAlive()) {
            vrahqpbl().vmkneqpo.getViewTreeObserver().removeOnPreDrawListener(cmnpsojuVar);
        }
        this.cdhnwfbx = new com.voiceroom.ui.fragment.pk.cmnpsoju(this);
        vrahqpbl().vmkneqpo.getViewTreeObserver().addOnPreDrawListener(this.cdhnwfbx);
        imynwpfb.vmkneqpo(vrahqpbl().rayksgxt, "voicerroom_pk_mvp_avatar_frame.svga");
        this.cmdkheqj = new PkMicSeatViewHolder(vrahqpbl().cmnpsoju);
        rayknepf.vmkneqpo.vrdkhpbx(((VoiceRoomViewModel) this.irdyhqob.getValue()).myweqsfj.cmnpsoju(new ikhwpfjl(this, 25)), this.ivramyku);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}