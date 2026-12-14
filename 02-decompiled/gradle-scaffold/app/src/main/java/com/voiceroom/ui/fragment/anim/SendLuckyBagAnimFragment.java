package com.voiceroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.irdyhqob;
import androidx.lifecycle.neqsfblt;
import com.blankj.utilcode.util.cmdkheqj;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.ikhwpfjl;
import com.example.common.utils.imynwpfb;
import com.example.common.widget.SVGAImageView2;
import com.opensource.svgaplayer.ivramyku;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.anim.SendLuckyBagAnimViewModel;
import java.util.LinkedList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rykwsojt.ivrchsgj;
import vhwegflt.rkepsjbu;

public final class SendLuckyBagAnimFragment extends BaseFragment<ivrchsgj> {
    public boolean rmykpgbt;
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.anim.SendLuckyBagAnimFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.anim.SendLuckyBagAnimFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final LinkedList<rkepsjbu.vmkneqpo> irdyhqob = new LinkedList<>();
    public final float cmdkheqj = cmdkheqj.vmkneqpo() - ikhwpfjl.vmkneqpo(66.0f);
    public final float rmdnweqx = ikhwpfjl.vmkneqpo(66.0f);

    public static final class ameqpsol implements kotlin.rayksgxt<SendLuckyBagAnimViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SendLuckyBagAnimViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.anim.SendLuckyBagAnimViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SendLuckyBagAnimViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            SendLuckyBagAnimViewModel sendLuckyBagAnimViewModel = this.rayksgxt;
            if (sendLuckyBagAnimViewModel != null) {
                return sendLuckyBagAnimViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SendLuckyBagAnimViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.anim.SendLuckyBagAnimFragment$special$$inlined$voiceRoomViewModels$1$1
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

    public static final void ircdkpjt(SendLuckyBagAnimFragment sendLuckyBagAnimFragment) {
        if (sendLuckyBagAnimFragment.getLifecycle().cmnpsoju().compareTo(Lifecycle.State.adhwqgfj) >= 0) {
            LinkedList<rkepsjbu.vmkneqpo> linkedList = sendLuckyBagAnimFragment.irdyhqob;
            if (linkedList.isEmpty() || sendLuckyBagAnimFragment.rmykpgbt) {
                return;
            }
            hnqsgjbt.adhwqgfj(sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju, true);
            linkedList.pop();
            sendLuckyBagAnimFragment.rmykpgbt = true;
            if (sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju.getDrawable() instanceof ivramyku) {
                sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju.ivramyku();
            } else {
                imynwpfb.vmkneqpo(sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju, "voiceroom_lucky_bag.svga");
            }
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_send_lucky_bag_anim, (ViewGroup) null, false);
        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_lucky_bag, constraintLayoutInflate);
        if (sVGAImageView2Icdkqoxt != null) {
            return new ivrchsgj(constraintLayoutInflate, sVGAImageView2Icdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.svga_lucky_bag)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        vrahqpbl().cmnpsoju.clearAnimation();
        vrahqpbl().cmnpsoju.vrmdykex();
        vrahqpbl().cmnpsoju.setCallback(null);
        this.irdyhqob.clear();
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ivrchsgj ivrchsgjVarVrahqpbl = vrahqpbl();
        ivrchsgjVarVrahqpbl.cmnpsoju.setCallback(new vmkneqpo());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        irdyhqob.ameqpsol(this).ameqpsol(new SendLuckyBagAnimFragment$initView$1(this, null));
        ((VoiceRoomViewModel) this.vrmdykex.getValue()).cdhnwfbx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.anim.SendLuckyBagAnimFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                if (!rmykpgbtVar.cmnpsoju()) {
                    this.rayksgxt.irdyhqob.clear();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public static final class vmkneqpo implements com.opensource.svgaplayer.ameqpsol {
        public vmkneqpo() {
        }

        @Override // com.opensource.svgaplayer.ameqpsol
        public final void cmnpsoju() {
            int i;
            FragmentManager supportFragmentManager;
            Fragment fragmentRmkwqpsb;
            View view;
            View viewFindViewById;
            SendLuckyBagAnimFragment sendLuckyBagAnimFragment = SendLuckyBagAnimFragment.this;
            if (sendLuckyBagAnimFragment.getLifecycle().cmnpsoju().compareTo(Lifecycle.State.adhwqgfj) >= 0) {
                sendLuckyBagAnimFragment.rmykpgbt = true;
                WindowManager windowManager = (WindowManager) com.blankj.utilcode.util.ihpsofjb.vmkneqpo().getSystemService("window");
                if (windowManager == null) {
                    i = -1;
                } else {
                    Point point = new Point();
                    windowManager.getDefaultDisplay().getRealSize(point);
                    i = point.y;
                }
                int i2 = i / 2;
                FragmentActivity activity = sendLuckyBagAnimFragment.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentRmkwqpsb = supportFragmentManager.rmkwqpsb(R.id.voice_room_floating_button)) != null && (view = fragmentRmkwqpsb.getView()) != null && (viewFindViewById = view.findViewById(R.id.svga_lucky_bag_float)) != null) {
                    int[] iArr = new int[2];
                    viewFindViewById.getLocationOnScreen(iArr);
                    i2 = iArr[1];
                }
                boolean z = sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju.getLayoutDirection() == 0;
                int[] iArr2 = new int[2];
                sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju.getLocationOnScreen(iArr2);
                AnimationSet animationSet = new AnimationSet(false);
                animationSet.setDuration(800L);
                int width = sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju.getWidth();
                float f = iArr2[0];
                float f2 = iArr2[1];
                float f3 = width;
                float fVmkneqpo = ikhwpfjl.vmkneqpo(52.0f) / f3;
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, fVmkneqpo, 1.0f, fVmkneqpo, z ? 0.0f : f3, 0.0f);
                scaleAnimation.setInterpolator(new DecelerateInterpolator());
                TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, z ? sendLuckyBagAnimFragment.cmdkheqj - f : (sendLuckyBagAnimFragment.rmdnweqx - f) - f3, 0, 0.0f, 0, i2 - f2);
                translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
                animationSet.addAnimation(scaleAnimation);
                animationSet.addAnimation(translateAnimation);
                animationSet.setAnimationListener(new com.voiceroom.ui.fragment.anim.vmkneqpo(sendLuckyBagAnimFragment));
                sendLuckyBagAnimFragment.vrahqpbl().cmnpsoju.startAnimation(animationSet);
            }
        }

        @Override // com.opensource.svgaplayer.ameqpsol
        public final void vmkneqpo() {
        }

        @Override // com.opensource.svgaplayer.ameqpsol
        public final void ameqpsol(int i) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}