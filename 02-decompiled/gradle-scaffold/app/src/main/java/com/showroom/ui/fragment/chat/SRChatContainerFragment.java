package com.showroom.ui.fragment.chat;

import achfjbtu.vrdkhpbx;
import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.net.retrofit.bean.showroom.MicMode;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SREnterRoomBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.ui.viewmodel.SRChatViewModel;
import dykhpgtu.ivmyhnfx;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRChatContainerFragment extends ShowRoomBaseFragment<SRChatViewModel, ivmyhnfx> implements acnwqgtu.vmkneqpo {
    public static final /* synthetic */ int rachnptu = 0;
    public Boolean cdhnwfbx;
    public Boolean cmdkheqj;
    public int ihpsofjb;
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.showroom.ui.viewmodel.vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.chat.SRChatContainerFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.chat.SRChatContainerFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public boolean rmdnweqx;
    public ValueAnimator rmykpgbt;
    public Integer vrdkhpbx;
    public rayksgxt vrmdykex;
    public ChatContentType vryhnwqf;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ChatContentType {
        public static final /* synthetic */ ChatContentType[] adhwqgfj;
        public static final ChatContentType ivramyku;
        public static final ChatContentType rayksgxt;

        static {
            ChatContentType chatContentType = new ChatContentType("FULL", 0);
            rayksgxt = chatContentType;
            ChatContentType chatContentType2 = new ChatContentType("ONE_TEXT", 1);
            ivramyku = chatContentType2;
            adhwqgfj = new ChatContentType[]{chatContentType, chatContentType2};
        }

        public ChatContentType() {
            throw null;
        }

        public static ChatContentType valueOf(String str) {
            return (ChatContentType) Enum.valueOf(ChatContentType.class, str);
        }

        public static ChatContentType[] values() {
            return (ChatContentType[]) adhwqgfj.clone();
        }
    }

    public static final class ameqpsol implements Animator.AnimatorListener {
        public final /* synthetic */ irckwqgf.vmkneqpo ameqpsol;
        public final /* synthetic */ SRChatContainerFragment cmnpsoju;
        public final /* synthetic */ int vmkneqpo;

        public ameqpsol(int i, SRChatContainerFragment sRChatContainerFragment, irckwqgf.vmkneqpo vmkneqpoVar) {
            this.vmkneqpo = i;
            this.cmnpsoju = sRChatContainerFragment;
            this.ameqpsol = vmkneqpoVar;
        }

        public final void onAnimationCancel(Animator animator) {
            cdhnwfbx.adhwqgfj(animator, "animator");
        }

        public final void onAnimationEnd(Animator animator) {
            cdhnwfbx.adhwqgfj(animator, "animator");
            SRChatContainerFragment sRChatContainerFragment = this.cmnpsoju;
            if (this.vmkneqpo == sRChatContainerFragment.ihpsofjb) {
                sRChatContainerFragment.rmykpgbt = null;
                irckwqgf.vmkneqpo vmkneqpoVar = this.ameqpsol;
                if (vmkneqpoVar != null) {
                    vmkneqpoVar.invoke();
                }
            }
        }

        public final void onAnimationRepeat(Animator animator) {
            cdhnwfbx.adhwqgfj(animator, "animator");
        }

        public final void onAnimationStart(Animator animator) {
            cdhnwfbx.adhwqgfj(animator, "animator");
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void amkpfblt(int i) {
        this.vrdkhpbx = Integer.valueOf(i);
        ViewGroup.LayoutParams layoutParams = ((ivmyhnfx) vrahqpbl()).vmkneqpo.getLayoutParams();
        if (layoutParams == null) {
            ivmyhnfx ivmyhnfxVar = (ivmyhnfx) vrahqpbl();
            ivmyhnfxVar.vmkneqpo.post(new Runnable() { // from class: com.showroom.ui.fragment.chat.cmnpsoju
                public final void run() {
                    Integer num;
                    int i2 = SRChatContainerFragment.rachnptu;
                    SRChatContainerFragment this$0 = this.rayksgxt;
                    cdhnwfbx.adhwqgfj(this$0, "this$0");
                    if (!this$0.isAdded() || this$0.getView() == null || (num = this$0.vrdkhpbx) == null) {
                        return;
                    }
                    this$0.amkpfblt(num.intValue());
                }
            });
        } else {
            layoutParams.height = i;
            ((ivmyhnfx) vrahqpbl()).vmkneqpo.setLayoutParams(layoutParams);
            this.vrdkhpbx = null;
        }
    }

    @Override // acnwqgtu.vmkneqpo
    public final void cmkwpsfu() {
        if (cdhnwfbx.vmkneqpo(this.cmdkheqj, Boolean.TRUE) && this.rmdnweqx) {
            this.rmdnweqx = false;
            rayksgxt rayksgxtVar = this.vrmdykex;
            if (rayksgxtVar == null) {
                cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
                throw null;
            }
            rayksgxtVar.vmkneqpo();
            mykqpfbt(getResources().getDimensionPixelSize(R.dimen.sw_110dp), new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SRChatContainerFragment$collapseChat$1
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    int i = SRChatContainerFragment.rachnptu;
                    this.rayksgxt.vradeblt();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
    }

    public final void dyhsfjxt(boolean z) {
        View view;
        Fragment fragmentRmkwqpsb = getParentFragmentManager().rmkwqpsb(R.id.mSRFloatFragment);
        if (fragmentRmkwqpsb == null || (view = fragmentRmkwqpsb.getView()) == null) {
            return;
        }
        ConstraintLayout.vmkneqpo layoutParams = view.getLayoutParams();
        ConstraintLayout.vmkneqpo vmkneqpoVar = layoutParams instanceof ConstraintLayout.vmkneqpo ? layoutParams : null;
        if (vmkneqpoVar == null) {
            return;
        }
        int dimensionPixelSize = z ? getResources().getDimensionPixelSize(R.dimen.sw_36dp) : 0;
        if (((ViewGroup.MarginLayoutParams) vmkneqpoVar).topMargin != dimensionPixelSize) {
            ((ViewGroup.MarginLayoutParams) vmkneqpoVar).topMargin = dimensionPixelSize;
            view.setLayoutParams(vmkneqpoVar);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_chat_host, (ViewGroup) null, false);
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.showRoomFlChatContent, frameLayoutInflate) != null) {
            return new ivmyhnfx(frameLayoutInflate);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(R.id.showRoomFlChatContent)));
    }

    public final void iamdjlxu(int i, boolean z) {
        dyhsfjxt(false);
        ChatContentType chatContentType = this.vryhnwqf;
        ChatContentType chatContentType2 = ChatContentType.rayksgxt;
        if (chatContentType == chatContentType2 && cdhnwfbx.vmkneqpo(this.cdhnwfbx, Boolean.valueOf(z))) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = acdywgoj.rayksgxt.ivramyku(childFragmentManager, childFragmentManager);
        SRChatFragment.cdhnwfbx.getClass();
        SRChatFragment sRChatFragment = new SRChatFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("can_collapse", z);
        bundle.putInt("default_tab", i);
        sRChatFragment.setArguments(bundle);
        vmkneqpoVarIvramyku.ikhwpfjl(R.id.showRoomFlChatContent, sRChatFragment, "SRFullChatFragment");
        vmkneqpoVarIvramyku.vrdkhpbx();
        this.vryhnwqf = chatContentType2;
        this.cdhnwfbx = Boolean.valueOf(z);
    }

    @Override // acnwqgtu.vmkneqpo
    public final void iamhqsgx(int i) {
        if (!cdhnwfbx.vmkneqpo(this.cmdkheqj, Boolean.TRUE) || this.rmdnweqx) {
            return;
        }
        this.rmdnweqx = true;
        iamdjlxu(i, true);
        mykqpfbt(getResources().getDimensionPixelSize(R.dimen.sw_262dp), new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SRChatContainerFragment$expandChat$1
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                int i2 = SRChatContainerFragment.rachnptu;
                final SRChatContainerFragment sRChatContainerFragment = this.rayksgxt;
                if (sRChatContainerFragment.isAdded() && sRChatContainerFragment.getView() != null && sRChatContainerFragment.rmdnweqx) {
                    rayksgxt rayksgxtVar = sRChatContainerFragment.vrmdykex;
                    if (rayksgxtVar == null) {
                        cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
                        throw null;
                    }
                    rayksgxtVar.vmkneqpo();
                    rayksgxt rayksgxtVar2 = sRChatContainerFragment.vrmdykex;
                    if (rayksgxtVar2 == null) {
                        cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
                        throw null;
                    }
                    irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SRChatContainerFragment$addOutsideTouchMask$1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            sRChatContainerFragment.cmkwpsfu();
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    };
                    rayksgxtVar2.vmkneqpo();
                    ViewGroup viewGroupInvoke = rayksgxtVar2.cmnpsoju.invoke();
                    if (viewGroupInvoke != null) {
                        rayksgxtVar2.vmkneqpo.post(new vrdkhpbx(rayksgxtVar2, 22, viewGroupInvoke, vmkneqpoVar));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<SRChatViewModel> irmysgfb() {
        return SRChatViewModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void mykqpfbt(int i, irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        int height = ((ivmyhnfx) vrahqpbl()).vmkneqpo.getHeight();
        Integer numValueOf = Integer.valueOf(height);
        if (height <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : i;
        int i2 = this.ihpsofjb + 1;
        this.ihpsofjb = i2;
        if (iIntValue == i) {
            amkpfblt(i);
            if (vmkneqpoVar != null) {
                vmkneqpoVar.invoke();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.rmykpgbt;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(new int[]{iIntValue, i});
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.showroom.ui.fragment.chat.vmkneqpo
            public final void onAnimationUpdate(ValueAnimator animator) {
                int i3 = SRChatContainerFragment.rachnptu;
                SRChatContainerFragment this$0 = this.vmkneqpo;
                cdhnwfbx.adhwqgfj(this$0, "this$0");
                cdhnwfbx.adhwqgfj(animator, "animator");
                Object animatedValue = animator.getAnimatedValue();
                cdhnwfbx.rayksgxt(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                this$0.amkpfblt(((Integer) animatedValue).intValue());
            }
        });
        valueAnimatorOfInt.addListener(new ameqpsol(i2, this, vmkneqpoVar));
        valueAnimatorOfInt.start();
        this.rmykpgbt = valueAnimatorOfInt;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        this.ihpsofjb++;
        ValueAnimator valueAnimator = this.rmykpgbt;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.rmykpgbt = null;
        rayksgxt rayksgxtVar = this.vrmdykex;
        if (rayksgxtVar == null) {
            cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
            throw null;
        }
        rayksgxtVar.vmkneqpo();
        dyhsfjxt(false);
        super.onDestroyView();
    }

    public final void rdheqgof(MicMode micMode) {
        boolean zVmkneqpo = micMode.vmkneqpo();
        if (cdhnwfbx.vmkneqpo(this.cmdkheqj, Boolean.valueOf(zVmkneqpo))) {
            return;
        }
        this.cmdkheqj = Boolean.valueOf(zVmkneqpo);
        rayksgxt rayksgxtVar = this.vrmdykex;
        if (rayksgxtVar == null) {
            cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
            throw null;
        }
        rayksgxtVar.vmkneqpo();
        this.rmdnweqx = false;
        if (zVmkneqpo) {
            vradeblt();
            mykqpfbt(getResources().getDimensionPixelSize(R.dimen.sw_110dp), null);
        } else {
            iamdjlxu(0, false);
            mykqpfbt(getResources().getDimensionPixelSize(R.dimen.sw_262dp), null);
        }
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ((com.showroom.ui.viewmodel.vrmdykex) this.irdyhqob.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<MicMode, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.chat.SRChatContainerFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicMode micMode) {
                MicMode micMode2 = micMode;
                if (micMode2 != null) {
                    int i = SRChatContainerFragment.rachnptu;
                    SRChatContainerFragment.this.rdheqgof(micMode2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vakesoft(SREnterRoomBean sREnterRoomBean) {
        SRCommonRoomInfoBean sRCommonRoomInfoBeanVmkneqpo;
        SRCommonRoomInfoBean sRCommonRoomInfoBeanVmkneqpo2;
        MicMode micModeVrdkhpbx = (sREnterRoomBean == null || (sRCommonRoomInfoBeanVmkneqpo2 = sREnterRoomBean.vmkneqpo()) == null) ? MicMode.adhwqgfj : sRCommonRoomInfoBeanVmkneqpo2.vrdkhpbx();
        MicMode.vmkneqpo vmkneqpoVar = MicMode.ivramyku;
        String strVrmdykex = (sREnterRoomBean == null || (sRCommonRoomInfoBeanVmkneqpo = sREnterRoomBean.vmkneqpo()) == null) ? null : sRCommonRoomInfoBeanVmkneqpo.vrmdykex();
        vmkneqpoVar.getClass();
        MicMode micModeVmkneqpo = MicMode.vmkneqpo.vmkneqpo(strVrmdykex);
        if (micModeVmkneqpo.vmkneqpo()) {
            micModeVrdkhpbx = micModeVmkneqpo;
        }
        rdheqgof(micModeVrdkhpbx);
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        rayksgxt rayksgxtVar = this.vrmdykex;
        if (rayksgxtVar == null) {
            cdhnwfbx.vrdkhpbx("mOutsideTouchHelper");
            throw null;
        }
        rayksgxtVar.vmkneqpo();
        dyhsfjxt(false);
        this.cmdkheqj = null;
        this.rmdnweqx = false;
        this.vryhnwqf = null;
        this.cdhnwfbx = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        FrameLayout frameLayout = ((ivmyhnfx) vrahqpbl()).vmkneqpo;
        cdhnwfbx.ivramyku(frameLayout, "mBinding.root");
        this.vrmdykex = new rayksgxt(frameLayout, new irckwqgf.vmkneqpo<ViewGroup>() { // from class: com.showroom.ui.fragment.chat.SRChatContainerFragment$initView$1
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ViewGroup invoke() {
                Window window;
                View decorView;
                FragmentActivity activity = this.rayksgxt.getActivity();
                if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                    return null;
                }
                return decorView.findViewById(R.id.content);
            }
        });
    }

    public final void vradeblt() {
        dyhsfjxt(true);
        ChatContentType chatContentType = this.vryhnwqf;
        ChatContentType chatContentType2 = ChatContentType.ivramyku;
        if (chatContentType == chatContentType2) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
        vmkneqpoVar.vrmdykex("SROneTextChatFragment", R.id.showRoomFlChatContent, SROneTextChatFragment.class);
        vmkneqpoVar.vrdkhpbx();
        this.vryhnwqf = chatContentType2;
        this.cdhnwfbx = null;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}