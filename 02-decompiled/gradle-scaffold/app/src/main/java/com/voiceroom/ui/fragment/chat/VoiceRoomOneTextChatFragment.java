package com.voiceroom.ui.fragment.chat;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.GradientMarqueeTextView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.ameqpsol;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.ircmdwst;
import com.voiceroom.ui.viewmodel.myweqsfj;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.iryknexu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomOneTextChatFragment extends BaseFragment<iryknexu> implements irmyhnqs.ameqpsol, irmyhnqs.rayksgxt {
    public vmkneqpo irdyhqob;
    public final rayksgxt ikhwpfjl = new rayksgxt(this);
    public final ameqpsol vrmdykex = new ameqpsol(this);

    public static final class ameqpsol implements kotlin.rayksgxt<ircmdwst> {
        public final /* synthetic */ Fragment ivramyku;
        public ircmdwst rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.ircmdwst, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final ircmdwst getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            ircmdwst ircmdwstVar = this.rayksgxt;
            if (ircmdwstVar != null) {
                return ircmdwstVar;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(ircmdwst.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomOneTextChatFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class rayksgxt implements kotlin.rayksgxt<myweqsfj> {
        public final /* synthetic */ Fragment ivramyku;
        public myweqsfj rayksgxt;

        public rayksgxt(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.myweqsfj, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final myweqsfj getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            myweqsfj myweqsfjVar = this.rayksgxt;
            if (myweqsfjVar != null) {
                return myweqsfjVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(myweqsfj.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomOneTextChatFragment$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class vmkneqpo implements ViewTreeObserver.OnGlobalLayoutListener {
        public final WeakReference<ircmdwst> adhwqgfj;
        public final WeakReference<iryknexu> ivramyku;
        public final WeakReference<VoiceRoomOneTextChatFragment> rayksgxt;

        public vmkneqpo(VoiceRoomOneTextChatFragment fragment, iryknexu binding, ircmdwst layoutViewModel) {
            cdhnwfbx.adhwqgfj(fragment, "fragment");
            cdhnwfbx.adhwqgfj(binding, "binding");
            cdhnwfbx.adhwqgfj(layoutViewModel, "layoutViewModel");
            this.rayksgxt = new WeakReference<>(fragment);
            this.ivramyku = new WeakReference<>(binding);
            this.adhwqgfj = new WeakReference<>(layoutViewModel);
        }

        public final void onGlobalLayout() {
            iryknexu iryknexuVar;
            ircmdwst ircmdwstVar;
            VoiceRoomOneTextChatFragment voiceRoomOneTextChatFragment = (VoiceRoomOneTextChatFragment) this.rayksgxt.get();
            if (voiceRoomOneTextChatFragment == null || (iryknexuVar = (iryknexu) this.ivramyku.get()) == null || (ircmdwstVar = (ircmdwst) this.adhwqgfj.get()) == null || !voiceRoomOneTextChatFragment.isAdded() || voiceRoomOneTextChatFragment.getLifecycle().cmnpsoju().compareTo(Lifecycle.State.adhwqgfj) < 0) {
                return;
            }
            int[] iArr = new int[2];
            LinearLayout linearLayout = iryknexuVar.vmkneqpo;
            linearLayout.getLocationOnScreen(iArr);
            int i = iArr[0];
            ircmdwstVar.irdyhqob(new Rect(i, iArr[1], linearLayout.getWidth() + i, linearLayout.getHeight() + iArr[1]));
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_one_text_chat, (ViewGroup) null, false);
        int i = R.id.iv_avatar;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar, linearLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.llMsg;
            LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llMsg, linearLayoutInflate);
            if (linearLayoutIcdkqoxt != null) {
                i = R.id.tv_nickname;
                GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_nickname, linearLayoutInflate);
                if (gradientMarqueeTextViewIcdkqoxt != null) {
                    i = R.id.tv_text;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_text, linearLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        return new iryknexu(linearLayoutInflate, imageViewIcdkqoxt, linearLayoutIcdkqoxt, gradientMarqueeTextViewIcdkqoxt, textViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // irmyhnqs.rayksgxt
    public final void myweqsfj() {
        LinearLayout linearLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(linearLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(linearLayout, true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        vmkneqpo vmkneqpoVar = this.irdyhqob;
        if (vmkneqpoVar != null) {
            vrahqpbl().vmkneqpo.getViewTreeObserver().removeOnGlobalLayoutListener(vmkneqpoVar);
        }
        this.irdyhqob = null;
        super.onDestroyView();
    }

    @Override // irmyhnqs.ameqpsol
    public final void rcdeqgof() {
        LinearLayout linearLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(linearLayout, "mBinding.root");
        hnqsgjbt.cmnpsoju(linearLayout, true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        this.irdyhqob = new vmkneqpo(this, vrahqpbl(), (ircmdwst) this.vrmdykex.getValue());
        vrahqpbl().vmkneqpo.getViewTreeObserver().addOnGlobalLayoutListener(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ((myweqsfj) this.ikhwpfjl.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<com.voiceroom.bean.ameqpsol, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.chat.VoiceRoomOneTextChatFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ameqpsol ameqpsolVar) {
                ameqpsol ameqpsolVar2 = ameqpsolVar;
                VoiceRoomOneTextChatFragment voiceRoomOneTextChatFragment = this.rayksgxt;
                voiceRoomOneTextChatFragment.getClass();
                ImageView imageView = voiceRoomOneTextChatFragment.vrahqpbl().cmnpsoju;
                cdhnwfbx.ivramyku(imageView, "mBinding.ivAvatar");
                VoiceRoomInfoBean.User userRayksgxt = ameqpsolVar2.rayksgxt();
                float f = 20;
                com.example.common.utils.myweqsfj.cmdkheqj(imageView, StringExtKt.vrmdykex(userRayksgxt != null ? userRayksgxt.getAvatar() : null), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                iryknexu iryknexuVarVrahqpbl = voiceRoomOneTextChatFragment.vrahqpbl();
                VoiceRoomInfoBean.User userRayksgxt2 = ameqpsolVar2.rayksgxt();
                iryknexuVarVrahqpbl.rayksgxt.setText(userRayksgxt2 != null ? userRayksgxt2.irdyhqob() : null);
                GradientMarqueeTextView gradientMarqueeTextView = voiceRoomOneTextChatFragment.vrahqpbl().rayksgxt;
                cdhnwfbx.ivramyku(gradientMarqueeTextView, "mBinding.tvNickname");
                VoiceRoomInfoBean.User userRayksgxt3 = ameqpsolVar2.rayksgxt();
                hnqsgjbt.rayksgxt(gradientMarqueeTextView, String.valueOf(userRayksgxt3 != null ? userRayksgxt3.ihpsofjb() : null), R.color.color_b1b1b1);
                voiceRoomOneTextChatFragment.vrahqpbl().ivramyku.setText(ameqpsolVar2.ameqpsol());
                LinearLayout linearLayout = voiceRoomOneTextChatFragment.vrahqpbl().ameqpsol;
                cdhnwfbx.ivramyku(linearLayout, "mBinding.llMsg");
                hnqsgjbt.adhwqgfj(linearLayout, true);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}