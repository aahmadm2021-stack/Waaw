package com.voiceroom.ui.fragment.gift;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.constraintLayout.AspectRatioConstraintLayout;
import com.example.common.widget.room_effect_one_by_one.RoomEffectPlayer;
import com.example.common.widget.vap.VapAnimView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.cmnpsoju;
import com.voiceroom.bean.msgattachments.SendGiftAllRoomAttachment;
import com.voiceroom.bean.msgattachments.SendGiftLuckyGiftAttachment;
import com.voiceroom.bean.msgattachments.VoiceRoomActLevelUpGradeAttachment;
import com.voiceroom.bean.myweqsfj;
import com.voiceroom.bean.rachnptu;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.ivhgbltu;
import com.voiceroom.widgets.room_effect_one_by_one.system_banner.AllRoomGiftEffect;
import com.voiceroom.widgets.room_effect_one_by_one.system_banner.CpBuildSuccessEffect;
import com.voiceroom.widgets.room_effect_one_by_one.system_banner.CpSendGiftBannerEffect;
import com.voiceroom.widgets.room_effect_one_by_one.system_banner.LuckyBagBannerEffect;
import com.voiceroom.widgets.room_effect_one_by_one.system_banner.LuckyGiftBannerEffect;
import com.voiceroom.widgets.room_effect_one_by_one.system_banner.ameqpsol;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rcmqpgjt.iamhqsgx;
import rcmqpgjt.rweobxtu;
import rykwsojt.vaynjbxu;
import vhwegflt.cmdkheqj;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Other-User / Visitor Signals: SendGiftAllRoomAttachment, SendGiftLuckyGiftAttachment, sendGiftAllRoomAttachment
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomSystemAnimFragment extends BaseFragment<vaynjbxu> {
    public boolean cmdkheqj;
    public GestureDetector irdyhqob;
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt rmdnweqx = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<RoomEffectPlayer>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$mEffectPlayer$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final RoomEffectPlayer invoke() {
            VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = this.rayksgxt;
            VapAnimView vapAnimView = voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol;
            cdhnwfbx.ivramyku(vapAnimView, "mBinding.vapVoiceRoomSystemAnim");
            return new RoomEffectPlayer(voiceRoomSystemAnimFragment, vapAnimView, voiceRoomSystemAnimFragment.vrahqpbl().cmnpsoju, (LinkedList) null, 8, (rmykpgbt) null);
        }
    });

    public static final class ameqpsol implements kotlin.rayksgxt<ivhgbltu> {
        public final /* synthetic */ Fragment ivramyku;
        public ivhgbltu rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.ivhgbltu, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final ivhgbltu getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            ivhgbltu ivhgbltuVar = this.rayksgxt;
            if (ivhgbltuVar != null) {
                return ivhgbltuVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(ivhgbltu.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$special$$inlined$voiceRoomViewModels$1$1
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
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo extends GestureDetector.SimpleOnGestureListener {
        public vmkneqpo() {
        }

        public final boolean onDown(MotionEvent e) {
            cdhnwfbx.adhwqgfj(e, "e");
            return true;
        }

        public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
            int i = 0;
            cdhnwfbx.adhwqgfj(e2, "e2");
            if (motionEvent != null) {
                float x = e2.getX() - motionEvent.getX();
                float fAbs = Math.abs(e2.getY() - motionEvent.getY());
                if (Math.abs(x) >= 120.0f && Math.abs(f) >= 200.0f && Math.abs(x) > fAbs) {
                    SwipeDirection swipeDirection = SwipeDirection.ivramyku;
                    SwipeDirection swipeDirection2 = x > 0.0f ? swipeDirection : SwipeDirection.rayksgxt;
                    VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = VoiceRoomSystemAnimFragment.this;
                    float width = voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol.getWidth();
                    Float fValueOf = Float.valueOf(width);
                    if (width <= 0.0f) {
                        fValueOf = null;
                    }
                    if (fValueOf != null) {
                        float fFloatValue = fValueOf.floatValue();
                        if (swipeDirection2 != swipeDirection) {
                            fFloatValue = -fFloatValue;
                        }
                        Animator animatorOfFloat = ObjectAnimator.ofFloat(voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol, "translationX", new float[]{voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol.getTranslationX(), fFloatValue});
                        animatorOfFloat.setDuration(300L);
                        Animator animatorOfFloat2 = ObjectAnimator.ofFloat(voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol, "alpha", new float[]{voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol.getAlpha(), 0.0f});
                        animatorOfFloat2.setDuration(300L);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(new Animator[]{animatorOfFloat, animatorOfFloat2});
                        animatorSet.addListener(new com.voiceroom.ui.fragment.gift.vmkneqpo(voiceRoomSystemAnimFragment, i));
                        animatorSet.start();
                    }
                    return true;
                }
            }
            return false;
        }
    }

    public static final void ircdkpjt(VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment, com.example.common.widget.room_effect_one_by_one.vmkneqpo vmkneqpoVar) {
        if (voiceRoomSystemAnimFragment.cmdkheqj) {
            voiceRoomSystemAnimFragment.cmdkheqj = false;
            voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol.setTranslationX(0.0f);
            voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol.setAlpha(1.0f);
            voiceRoomSystemAnimFragment.vrahqpbl().ameqpsol.setVisibility(0);
        }
        ((RoomEffectPlayer) voiceRoomSystemAnimFragment.rmdnweqx.getValue()).cmnpsoju(vmkneqpoVar);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        AspectRatioConstraintLayout aspectRatioConstraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_system_anim, (ViewGroup) null, false);
        int i = R.id.click_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.click_view, aspectRatioConstraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.vap_voice_room_system_anim;
            VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_voice_room_system_anim, aspectRatioConstraintLayoutInflate);
            if (vapAnimViewIcdkqoxt != null) {
                return new vaynjbxu(aspectRatioConstraintLayoutInflate, viewIcdkqoxt, vapAnimViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(aspectRatioConstraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final ivhgbltu irmysgfb() {
        return (ivhgbltu) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            ((RoomEffectPlayer) this.rmdnweqx.getValue()).vmkneqpo();
        } catch (Exception unused) {
        }
        try {
            vrahqpbl().ameqpsol.irdyhqob();
        } catch (Exception unused2) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        this.irdyhqob = new GestureDetector(requireActivity(), new vmkneqpo());
        com.showroom.ui.dialog.music.vmkneqpo vmkneqpoVar = new com.showroom.ui.dialog.music.vmkneqpo(this, 2);
        vrahqpbl().ameqpsol.setOnTouchListener(vmkneqpoVar);
        vrahqpbl().cmnpsoju.setOnTouchListener(vmkneqpoVar);
        ((VoiceRoomViewModel) this.vrmdykex.getValue()).cdhnwfbx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                if (!rmykpgbtVar.vmkneqpo()) {
                    ((RoomEffectPlayer) this.rayksgxt.rmdnweqx.getValue()).vmkneqpo();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg voiceRoomActLevelUpGradeMsg) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                String avatar;
                VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg voiceRoomActLevelUpGradeMsg2 = voiceRoomActLevelUpGradeMsg;
                VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = this.rayksgxt;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                if (cmnpsojuVar != null && (rmykpgbtVarVmkneqpo = cmnpsojuVar.vmkneqpo()) != null && rmykpgbtVarVmkneqpo.vmkneqpo()) {
                    VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeBean voiceRoomActLevelUpGradeBeanRayksgxt = voiceRoomActLevelUpGradeMsg2.rayksgxt();
                    String str = (voiceRoomActLevelUpGradeBeanRayksgxt == null || (avatar = voiceRoomActLevelUpGradeBeanRayksgxt.getAvatar()) == null) ? "" : avatar;
                    String strRayksgxt = StringExtKt.rayksgxt(R.string.text_rocket_takes_off);
                    String strVmkneqpo = voiceRoomActLevelUpGradeMsg2.vmkneqpo();
                    String str2 = strVmkneqpo == null ? "" : strVmkneqpo;
                    String strCmnpsoju = voiceRoomActLevelUpGradeMsg2.cmnpsoju();
                    String str3 = strCmnpsoju == null ? "" : strCmnpsoju;
                    String strAmeqpsol = voiceRoomActLevelUpGradeMsg2.ameqpsol();
                    VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new ameqpsol(new rachnptu(str, strRayksgxt, str2, str3, strAmeqpsol == null ? "" : strAmeqpsol)));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<vhwegflt.vmkneqpo<?>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vhwegflt.vmkneqpo<?> vmkneqpoVar2) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                SendGiftLuckyGiftAttachment.vmkneqpo data;
                Iterable<vhwegflt.ihpsofjb> iterableVrmdykex;
                String strVmnepjlt;
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                Iterable<myweqsfj.vmkneqpo> iterableRmdnweqx;
                String strRayksgxt;
                String strVmnepjlt2;
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol2;
                String strVmnepjlt3;
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol3;
                iamhqsgx iamhqsgxVar;
                vhwegflt.vmkneqpo<?> vmkneqpoVar3 = vmkneqpoVar2;
                VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = this.rayksgxt;
                VoiceRoomActivity activity = voiceRoomSystemAnimFragment.getActivity();
                VoiceRoomActivity voiceRoomActivity = activity instanceof VoiceRoomActivity ? activity : null;
                if (voiceRoomActivity != null) {
                    WeakReference weakReference = new WeakReference(voiceRoomActivity);
                    VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                    if (cmnpsojuVar != null && (rmykpgbtVarVmkneqpo = cmnpsojuVar.vmkneqpo()) != null && rmykpgbtVarVmkneqpo.vmkneqpo()) {
                        if (vmkneqpoVar3 instanceof SendGiftAllRoomAttachment) {
                            SendGiftAllRoomAttachment sendGiftAllRoomAttachment = (SendGiftAllRoomAttachment) vmkneqpoVar3;
                            myweqsfj data2 = sendGiftAllRoomAttachment.getData();
                            if (data2 != null && (iterableRmdnweqx = data2.rmdnweqx()) != null) {
                                for (myweqsfj.vmkneqpo vmkneqpoVar4 : iterableRmdnweqx) {
                                    myweqsfj data3 = sendGiftAllRoomAttachment.getData();
                                    String strRcmdsgjl = data3 != null ? data3.rcmdsgjl() : null;
                                    myweqsfj data4 = sendGiftAllRoomAttachment.getData();
                                    String strIcdkqoxt = data4 != null ? data4.icdkqoxt() : null;
                                    myweqsfj data5 = sendGiftAllRoomAttachment.getData();
                                    String strAmeqpsol = data5 != null ? data5.ameqpsol() : null;
                                    myweqsfj data6 = sendGiftAllRoomAttachment.getData();
                                    String strVryhnwqf = data6 != null ? data6.vryhnwqf() : null;
                                    myweqsfj data7 = sendGiftAllRoomAttachment.getData();
                                    String strCdhnwfbx = data7 != null ? data7.cdhnwfbx() : null;
                                    myweqsfj data8 = sendGiftAllRoomAttachment.getData();
                                    String strAmeqpsol2 = (data8 == null || (iamhqsgxVar = ((rweobxtu) data8).vmkneqpo) == null) ? null : iamhqsgxVar.ameqpsol();
                                    myweqsfj data9 = sendGiftAllRoomAttachment.getData();
                                    String strValueOf = String.valueOf(data9 != null ? data9.ikhwpfjl() : null);
                                    String strVmkneqpo = vmkneqpoVar4 != null ? vmkneqpoVar4.vmkneqpo() : null;
                                    String strRayksgxt2 = vmkneqpoVar4 != null ? vmkneqpoVar4.rayksgxt() : null;
                                    myweqsfj data10 = sendGiftAllRoomAttachment.getData();
                                    String strMyweqsfj = data10 != null ? data10.myweqsfj() : null;
                                    myweqsfj data11 = sendGiftAllRoomAttachment.getData();
                                    String strVrdkhpbx = data11 != null ? data11.vrdkhpbx() : null;
                                    myweqsfj data12 = sendGiftAllRoomAttachment.getData();
                                    String strVrmdykex = data12 != null ? data12.vrmdykex() : null;
                                    myweqsfj data13 = sendGiftAllRoomAttachment.getData();
                                    String strAdhwqgfj = data13 != null ? data13.adhwqgfj() : null;
                                    myweqsfj data14 = sendGiftAllRoomAttachment.getData();
                                    cmnpsoju cmnpsojuVar2 = new cmnpsoju(strRcmdsgjl, strIcdkqoxt, strAmeqpsol, strVryhnwqf, strCdhnwfbx, strAmeqpsol2, strValueOf, strVmkneqpo, strRayksgxt2, strMyweqsfj, strVrdkhpbx, strVrmdykex, strAdhwqgfj, data14 != null ? data14.ivramyku() : null);
                                    String strCmnpsoju = vmkneqpoVar4 != null ? vmkneqpoVar4.cmnpsoju() : null;
                                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                                        myweqsfj data15 = sendGiftAllRoomAttachment.getData();
                                        if (data15 == null || (strRayksgxt = data15.rayksgxt()) == null) {
                                            strRayksgxt = "";
                                        }
                                        VoiceRoomService.cmnpsoju cmnpsojuVar3 = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                                        if (cmnpsojuVar3 == null || (voiceRoomInfoBeanAmeqpsol2 = cmnpsojuVar3.ameqpsol()) == null || (strVmnepjlt2 = voiceRoomInfoBeanAmeqpsol2.vmnepjlt()) == null) {
                                            strVmnepjlt2 = "";
                                        }
                                        VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new CpSendGiftBannerEffect(weakReference, strRayksgxt, strVmnepjlt2, cmnpsojuVar2));
                                    } else {
                                        VoiceRoomService.cmnpsoju cmnpsojuVar4 = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                                        if (cmnpsojuVar4 == null || (voiceRoomInfoBeanAmeqpsol3 = cmnpsojuVar4.ameqpsol()) == null || (strVmnepjlt3 = voiceRoomInfoBeanAmeqpsol3.vmnepjlt()) == null) {
                                            strVmnepjlt3 = "";
                                        }
                                        VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new AllRoomGiftEffect(weakReference, strVmnepjlt3, cmnpsojuVar2));
                                    }
                                }
                            }
                        } else if ((vmkneqpoVar3 instanceof SendGiftLuckyGiftAttachment) && (data = ((SendGiftLuckyGiftAttachment) vmkneqpoVar3).getData()) != null && (iterableVrmdykex = data.vrmdykex()) != null) {
                            for (vhwegflt.ihpsofjb ihpsofjbVar : iterableVrmdykex) {
                                VoiceRoomService.cmnpsoju cmnpsojuVar5 = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                                if (cmnpsojuVar5 == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar5.ameqpsol()) == null || (strVmnepjlt = voiceRoomInfoBeanAmeqpsol.vmnepjlt()) == null) {
                                    strVmnepjlt = "";
                                }
                                VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new LuckyGiftBannerEffect(weakReference, strVmnepjlt, data, ihpsofjbVar));
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<vhwegflt.cmnpsoju.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vhwegflt.cmnpsoju.vmkneqpo vmkneqpoVar2) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                String strRmdnweqx;
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                String strVmnepjlt;
                vhwegflt.cmnpsoju.vmkneqpo vmkneqpoVar3 = vmkneqpoVar2;
                VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = this.rayksgxt;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                if (cmnpsojuVar != null && (rmykpgbtVarVmkneqpo = cmnpsojuVar.vmkneqpo()) != null && rmykpgbtVarVmkneqpo.vmkneqpo() && (strRmdnweqx = vmkneqpoVar3.rmdnweqx()) != null) {
                    String strVmkneqpo = vmkneqpoVar3.vmkneqpo();
                    String str = "";
                    String str2 = strVmkneqpo == null ? "" : strVmkneqpo;
                    String strAdhwqgfj = vmkneqpoVar3.adhwqgfj();
                    String str3 = strAdhwqgfj == null ? "" : strAdhwqgfj;
                    String strIkhwpfjl = vmkneqpoVar3.ikhwpfjl();
                    String str4 = strIkhwpfjl == null ? "" : strIkhwpfjl;
                    String strCmnpsoju = vmkneqpoVar3.cmnpsoju();
                    String str5 = strCmnpsoju == null ? "" : strCmnpsoju;
                    String strVrmdykex = vmkneqpoVar3.vrmdykex();
                    CpBuildSuccessEffect.vmkneqpo vmkneqpoVar4 = new CpBuildSuccessEffect.vmkneqpo(strRmdnweqx, str2, str3, str4, str5, strVrmdykex == null ? "" : strVrmdykex);
                    VoiceRoomActivity activity = voiceRoomSystemAnimFragment.getActivity();
                    VoiceRoomActivity voiceRoomActivity = activity instanceof VoiceRoomActivity ? activity : null;
                    if (voiceRoomActivity != null) {
                        WeakReference weakReference = new WeakReference(voiceRoomActivity);
                        VoiceRoomService.cmnpsoju cmnpsojuVar2 = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                        if (cmnpsojuVar2 != null && (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar2.ameqpsol()) != null && (strVmnepjlt = voiceRoomInfoBeanAmeqpsol.vmnepjlt()) != null) {
                            str = strVmnepjlt;
                        }
                        VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new CpBuildSuccessEffect(weakReference, str, vmkneqpoVar4));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<vhwegflt.ameqpsol.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vhwegflt.ameqpsol.vmkneqpo vmkneqpoVar2) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                String strAmeqpsol;
                vhwegflt.ameqpsol.vmkneqpo vmkneqpoVar3 = vmkneqpoVar2;
                VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = this.rayksgxt;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                if (cmnpsojuVar != null && (rmykpgbtVarVmkneqpo = cmnpsojuVar.vmkneqpo()) != null && rmykpgbtVarVmkneqpo.vmkneqpo() && (strAmeqpsol = vmkneqpoVar3.ameqpsol()) != null) {
                    String strRayksgxt = vmkneqpoVar3.rayksgxt();
                    String str = strRayksgxt == null ? "" : strRayksgxt;
                    String strVmkneqpo = vmkneqpoVar3.vmkneqpo();
                    String str2 = strVmkneqpo == null ? "" : strVmkneqpo;
                    String strCmnpsoju = vmkneqpoVar3.cmnpsoju();
                    String str3 = strCmnpsoju == null ? "" : strCmnpsoju;
                    String strIvramyku = vmkneqpoVar3.ivramyku();
                    VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new com.voiceroom.widgets.room_effect_one_by_one.system_banner.vmkneqpo(new com.voiceroom.widgets.room_effect_one_by_one.system_banner.vmkneqpo.C٠٠٧٣vmkneqpo(strAmeqpsol, str, str2, str3, strIvramyku == null ? "" : strIvramyku)));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().cmdkheqj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<cmdkheqj.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmdkheqj.vmkneqpo vmkneqpoVar2) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                String strVmnepjlt;
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                cmdkheqj.vmkneqpo it = vmkneqpoVar2;
                VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = this.rayksgxt;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                if (cmnpsojuVar != null && (rmykpgbtVarVmkneqpo = cmnpsojuVar.vmkneqpo()) != null && rmykpgbtVarVmkneqpo.vmkneqpo()) {
                    VoiceRoomActivity activity = voiceRoomSystemAnimFragment.getActivity();
                    VoiceRoomActivity voiceRoomActivity = activity instanceof VoiceRoomActivity ? activity : null;
                    if (voiceRoomActivity != null) {
                        WeakReference weakReference = new WeakReference(voiceRoomActivity);
                        VoiceRoomService.cmnpsoju cmnpsojuVar2 = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                        if (cmnpsojuVar2 == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar2.ameqpsol()) == null || (strVmnepjlt = voiceRoomInfoBeanAmeqpsol.vmnepjlt()) == null) {
                            strVmnepjlt = "";
                        }
                        cdhnwfbx.ivramyku(it, "it");
                        VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new LuckyBagBannerEffect(weakReference, strVmnepjlt, it));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().rmdnweqx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<vhwegflt.ivramyku.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.gift.VoiceRoomSystemAnimFragment$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vhwegflt.ivramyku.vmkneqpo vmkneqpoVar2) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                vhwegflt.ivramyku.vmkneqpo vmkneqpoVar3 = vmkneqpoVar2;
                VoiceRoomSystemAnimFragment voiceRoomSystemAnimFragment = this.rayksgxt;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomSystemAnimFragment.irmysgfb().ivramyku;
                if (cmnpsojuVar != null && (rmykpgbtVarVmkneqpo = cmnpsojuVar.vmkneqpo()) != null && rmykpgbtVarVmkneqpo.vmkneqpo()) {
                    VoiceRoomSystemAnimFragment.ircdkpjt(voiceRoomSystemAnimFragment, new com.voiceroom.widgets.room_effect_one_by_one.system_banner.cmnpsoju(Integer.valueOf(voiceRoomSystemAnimFragment.vrahqpbl().vmkneqpo.getLayoutDirection()), vmkneqpoVar3));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}