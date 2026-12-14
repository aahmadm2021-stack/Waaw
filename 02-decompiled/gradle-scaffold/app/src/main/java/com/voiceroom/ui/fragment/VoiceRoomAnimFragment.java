package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.IconNumberTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.anim.RoomFullScreenAnimView;
import com.example.common.widget.combo_hit_gift.ComboHitSendGiftView;
import com.example.common.widget.playresource.AnimTypeEnum;
import com.example.common.widget.playresource.PlayAnimType;
import com.example.common.widget.trajectory_anim.SendGiftTrajectoryGLTextureView;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.CpCarBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.msgattachments.CelebrationFullScreenAnimAttachment;
import com.voiceroom.bean.msgattachments.SendGiftAllRoomAttachment;
import com.voiceroom.bean.msgattachments.SendGiftAttachment;
import com.voiceroom.bean.msgattachments.SendGiftRoomAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.GiftBannerController;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.gift.VoiceRoomAnimViewModel;
import com.voiceroom.widgets.CelebrationFullScreenAnimFetchResource;
import com.voiceroom.widgets.HitGiftGoldBalanceView;
import dykhpgtu.ivcdeofx;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.greenrobot.eventbus.ThreadMode;
import rcmqpgjt.cykqpgfx;
import rcmqpgjt.iamhqsgx;
import rcmqpgjt.rweobxtu;
import rykwsojt.achqslxu;
import rykwsojt.mkhqofbl;
import rykwsojt.vrhesgjx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Other-User / Visitor Signals: SendGiftTrajectoryGLTextureView, SendGiftAllRoomAttachment, SendGiftAttachment, SendGiftRoomAttachment, sendGiftTrajectoryGLTextureViewIcdkqoxt, sendGiftAttachment
 * Domain Role Signals: voiceroom
 * Key Role Branches:
 *   - L270 [Audio vs Video Room]: if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strCmdkheqj, "YES") && (rmykpgbtVar = (com.voiceroom.b
 */

public final class VoiceRoomAnimFragment extends BaseFragment<mkhqofbl> implements irmyhnqs.cmnpsoju {
    public GiftBannerController ikhwpfjl;
    public io.reactivex.disposables.cmnpsoju ircmdwst;
    public String rachnptu;
    public int vrmdykex = -1;
    public final int irdyhqob = 1;
    public final ArrayList<vrhesgjx> cmdkheqj = new ArrayList<>();
    public final ArrayList<vrhesgjx> rmdnweqx = new ArrayList<>();
    public final int rmykpgbt = R.id.voiceroom_key_tag_by_disposable;
    public final int ihpsofjb = R.id.voiceroom_key_tag_by_user_id;
    public final ViewModelLazy vrdkhpbx = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final rayksgxt vryhnwqf = new rayksgxt(this);
    public final ivramyku cdhnwfbx = new ivramyku(this);

    public static final class ameqpsol implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class cmnpsoju implements com.example.common.widget.combo_hit_gift.vmkneqpo {
        public cmnpsoju() {
        }

        public final void cmnpsoju() {
            VoiceRoomAnimFragment.this.vrahqpbl().cmnpsoju.ameqpsol();
        }

        public final void vmkneqpo(String hitSessionId) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(hitSessionId, "hitSessionId");
            VoiceRoomAnimFragment voiceRoomAnimFragment = VoiceRoomAnimFragment.this;
            cykqpgfx cykqpgfxVar = (cykqpgfx) voiceRoomAnimFragment.vayhefxu().vrdkhpbx.rayksgxt();
            if (cykqpgfxVar == null || kotlin.jvm.internal.cdhnwfbx.vmkneqpo(cykqpgfxVar.cmnpsoju(), "BACKPACK") || kotlin.jvm.internal.cdhnwfbx.vmkneqpo(cykqpgfxVar.cmnpsoju(), "TIMEBACKPACK")) {
                return;
            }
            mkhqofbl mkhqofblVarVrahqpbl = voiceRoomAnimFragment.vrahqpbl();
            mkhqofblVarVrahqpbl.cmnpsoju.post(new ikhwpfjl(voiceRoomAnimFragment, 3));
            voiceRoomAnimFragment.vrahqpbl().cmnpsoju.vrmdykex();
        }
    }

    public static final class ivramyku implements kotlin.rayksgxt<VoiceRoomAnimViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomAnimViewModel rayksgxt;

        public ivramyku(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.gift.VoiceRoomAnimViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomAnimViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomAnimViewModel voiceRoomAnimViewModel = this.rayksgxt;
            if (voiceRoomAnimViewModel != null) {
                return voiceRoomAnimViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomAnimViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$special$$inlined$voiceRoomActivityViewModels$2$1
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

    public static final class rayksgxt implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public rayksgxt(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final class vmkneqpo implements com.example.common.widget.combo_hit_gift.vmkneqpo {
        public vmkneqpo() {
        }

        public final void cmnpsoju() {
            VoiceRoomAnimFragment.this.vayhefxu().vrdkhpbx.ihpsofjb((Object) null);
        }

        public final void vmkneqpo(String hitSessionId) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(hitSessionId, "hitSessionId");
            VoiceRoomAnimFragment.this.vayhefxu().ihpsofjb(hitSessionId);
        }
    }

    public static final void ircdkpjt(VoiceRoomAnimFragment voiceRoomAnimFragment, com.voiceroom.bean.myweqsfj myweqsfjVar) {
        com.voiceroom.bean.rmykpgbt rmykpgbtVar;
        String strCmdkheqj = myweqsfjVar.cmdkheqj();
        kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strCmdkheqj, "YES") && (rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomAnimFragment.vayhefxu().cdhnwfbx.rayksgxt()) != null && rmykpgbtVar.rmykpgbt && !rmykpgbtVar.rayksgxt()) {
            Iterable iterableRmdnweqx = myweqsfjVar.rmdnweqx();
            ArrayList arrayListMyweqsfj = iterableRmdnweqx != null ? kotlin.collections.neqsfblt.myweqsfj(iterableRmdnweqx) : null;
            String strIrcmdwst = myweqsfjVar.ircmdwst();
            HashMap map = (HashMap) ((VoiceRoomMicViewModel) voiceRoomAnimFragment.vryhnwqf.getValue()).ikhwpfjl.rayksgxt();
            iamhqsgx iamhqsgxVar = ((rweobxtu) myweqsfjVar).vmkneqpo;
            String strAmeqpsol = iamhqsgxVar != null ? iamhqsgxVar.ameqpsol() : null;
            if (arrayListMyweqsfj != null && !arrayListMyweqsfj.isEmpty() && strIrcmdwst != null && strIrcmdwst.length() != 0 && map != null && !map.isEmpty() && strAmeqpsol != null && strAmeqpsol.length() != 0) {
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (!strIrcmdwst.equals(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                    int[] iArr = ivrhweqo.vmkneqpo.vmkneqpo;
                    ivrhweqo.vmkneqpo.vmkneqpo(arrayListMyweqsfj, strIrcmdwst, map, strAmeqpsol, voiceRoomAnimFragment.vrahqpbl().adhwqgfj);
                }
            }
        }
        com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = (com.voiceroom.bean.rmykpgbt) voiceRoomAnimFragment.vayhefxu().cdhnwfbx.rayksgxt();
        if (rmykpgbtVar2 == null || !rmykpgbtVar2.cmnpsoju()) {
            return;
        }
        AnimTypeEnum.vmkneqpo vmkneqpoVar = AnimTypeEnum.adhwqgfj;
        iamhqsgx iamhqsgxVar2 = ((rweobxtu) myweqsfjVar).vmkneqpo;
        Integer numCmnpsoju = iamhqsgxVar2 != null ? iamhqsgxVar2.cmnpsoju() : null;
        vmkneqpoVar.getClass();
        if (!AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju).ivramyku.equals("svga")) {
            iamhqsgx iamhqsgxVar3 = ((rweobxtu) myweqsfjVar).vmkneqpo;
            if (!AnimTypeEnum.vmkneqpo.cmnpsoju(iamhqsgxVar3 != null ? iamhqsgxVar3.cmnpsoju() : null).ivramyku.equals("mp4")) {
                return;
            }
        }
        iamhqsgx iamhqsgxVar4 = ((rweobxtu) myweqsfjVar).vmkneqpo;
        String strVmkneqpo = iamhqsgxVar4 != null ? iamhqsgxVar4.vmkneqpo() : null;
        iamhqsgx iamhqsgxVar5 = ((rweobxtu) myweqsfjVar).vmkneqpo;
        Integer numCmnpsoju2 = iamhqsgxVar5 != null ? iamhqsgxVar5.cmnpsoju() : null;
        if (strVmkneqpo == null || numCmnpsoju2 == null) {
            return;
        }
        voiceRoomAnimFragment.vrahqpbl().ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strVmkneqpo, AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju2), PlayAnimType.ivramyku, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    public static final void irmysgfb(VoiceRoomAnimFragment voiceRoomAnimFragment, com.voiceroom.bean.myweqsfj myweqsfjVar) {
        String strRayksgxt;
        boolean z;
        String strRayksgxt2;
        Integer numIrdyhqob = myweqsfjVar.irdyhqob();
        int i = 0;
        String string = "";
        if ((numIrdyhqob != null ? numIrdyhqob.intValue() : 0) <= 1) {
            Iterable iterableRmdnweqx = myweqsfjVar.rmdnweqx();
            Collection collection = (Collection) iterableRmdnweqx;
            if (collection != null && !collection.isEmpty()) {
                String strRayksgxt3 = StringExtKt.rayksgxt(R.string.text_send_to);
                String strRayksgxt4 = StringExtKt.rayksgxt(R.string.text_and_format);
                StringBuilder sb = new StringBuilder();
                for (Object obj : iterableRmdnweqx) {
                    int i2 = i + 1;
                    if (i < 0) {
                        kotlin.collections.rachnptu.irdyhqob();
                        throw null;
                    }
                    com.voiceroom.bean.myweqsfj.vmkneqpo vmkneqpoVar = (com.voiceroom.bean.myweqsfj.vmkneqpo) obj;
                    if (vmkneqpoVar == null || (strRayksgxt = vmkneqpoVar.rayksgxt()) == null) {
                        strRayksgxt = "";
                    }
                    if (i == 0) {
                        ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{strRayksgxt}, 1, strRayksgxt3, sb);
                    } else {
                        String string2 = sb.toString();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "toString()");
                        kotlin.text.ihpsofjb.rayksgxt(sb);
                        ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{string2, strRayksgxt}, 2, strRayksgxt4, sb);
                    }
                    i = i2;
                }
                string = sb.toString();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "StringBuilder().apply(builderAction).toString()");
            }
            String str = string;
            String strIhpsofjb = (myweqsfjVar.rmykpgbt() == null || !myweqsfjVar.ivhgbltu() || kotlin.jvm.internal.cdhnwfbx.vmkneqpo(myweqsfjVar.rmykpgbt(), "0")) ? null : myweqsfjVar.ihpsofjb();
            Integer numIrdyhqob2 = myweqsfjVar.irdyhqob();
            String strVryhnwqf = myweqsfjVar.vryhnwqf();
            String strCdhnwfbx = myweqsfjVar.cdhnwfbx();
            String strRcmdsgjl = myweqsfjVar.rcmdsgjl();
            String strIcdkqoxt = myweqsfjVar.icdkqoxt();
            iamhqsgx iamhqsgxVar = ((rweobxtu) myweqsfjVar).vmkneqpo;
            voiceRoomAnimFragment.vakesoft(new com.voiceroom.bean.rcmdsgjl(numIrdyhqob2, strVryhnwqf, strCdhnwfbx, strRcmdsgjl, strIcdkqoxt, str, iamhqsgxVar != null ? iamhqsgxVar.ameqpsol() : null, myweqsfjVar.ircmdwst(), myweqsfjVar.vrmdykex(), myweqsfjVar.adhwqgfj(), strIhpsofjb));
            return;
        }
        GiftBannerController giftBannerController = voiceRoomAnimFragment.ikhwpfjl;
        if (giftBannerController == null) {
            giftBannerController = new GiftBannerController();
            voiceRoomAnimFragment.ikhwpfjl = giftBannerController;
        }
        for (vrhesgjx vrhesgjxVar : voiceRoomAnimFragment.cmdkheqj) {
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(myweqsfjVar.ircmdwst(), vrhesgjxVar.vmkneqpo.getTag(voiceRoomAnimFragment.ihpsofjb))) {
                LinearLayout linearLayout = vrhesgjxVar.vmkneqpo;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(linearLayout, "it.root");
                hnqsgjbt.adhwqgfj(linearLayout, false);
            }
        }
        LinearLayout linearLayout2 = voiceRoomAnimFragment.vrahqpbl().rayksgxt;
        String strCmdkheqj = myweqsfjVar.cmdkheqj();
        kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strCmdkheqj, "YES")) {
            z = true;
        } else {
            Integer numIrdyhqob3 = myweqsfjVar.irdyhqob();
            if ((numIrdyhqob3 != null ? numIrdyhqob3.intValue() : 0) > 1) {
                z = true;
            } else {
                z = false;
            }
        }
        Integer numIrdyhqob4 = myweqsfjVar.irdyhqob();
        String strVryhnwqf2 = myweqsfjVar.vryhnwqf();
        String strCdhnwfbx2 = myweqsfjVar.cdhnwfbx();
        String strRcmdsgjl2 = myweqsfjVar.rcmdsgjl();
        String strIcdkqoxt2 = myweqsfjVar.icdkqoxt();
        Iterable iterableRmdnweqx2 = myweqsfjVar.rmdnweqx();
        Collection collection2 = (Collection) iterableRmdnweqx2;
        if (collection2 != null && !collection2.isEmpty()) {
            String strRayksgxt5 = z ? StringExtKt.rayksgxt(R.string.text_send_to_gift_repeat) : StringExtKt.rayksgxt(R.string.text_send_to);
            String strRayksgxt6 = StringExtKt.rayksgxt(R.string.text_and_format);
            StringBuilder sb2 = new StringBuilder();
            for (Object obj2 : iterableRmdnweqx2) {
                int i3 = i + 1;
                if (i < 0) {
                    kotlin.collections.rachnptu.irdyhqob();
                    throw null;
                }
                com.voiceroom.bean.myweqsfj.vmkneqpo vmkneqpoVar2 = (com.voiceroom.bean.myweqsfj.vmkneqpo) obj2;
                if (vmkneqpoVar2 == null || (strRayksgxt2 = vmkneqpoVar2.rayksgxt()) == null) {
                    strRayksgxt2 = "";
                }
                if (i == 0) {
                    ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{strRayksgxt2}, 1, strRayksgxt5, sb2);
                } else {
                    String string3 = sb2.toString();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(string3, "toString()");
                    kotlin.text.ihpsofjb.rayksgxt(sb2);
                    ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{string3, strRayksgxt2}, 2, strRayksgxt6, sb2);
                }
                i = i3;
            }
            string = sb2.toString();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "StringBuilder().apply(builderAction).toString()");
        }
        Spanned spannedFromHtml = Html.fromHtml(string);
        iamhqsgx iamhqsgxVar2 = ((rweobxtu) myweqsfjVar).vmkneqpo;
        giftBannerController.rayksgxt(linearLayout2, new GiftBannerController.ameqpsol(z, numIrdyhqob4, strVryhnwqf2, strCdhnwfbx2, strRcmdsgjl2, strIcdkqoxt2, spannedFromHtml, iamhqsgxVar2 != null ? iamhqsgxVar2.ameqpsol() : null, myweqsfjVar.ircmdwst(), myweqsfjVar.vrmdykex(), myweqsfjVar.adhwqgfj(), myweqsfjVar.rachnptu()));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_anim, (ViewGroup) null, false);
        int i = R.id.gl_fragment_anim_for_in_room;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.gl_fragment_anim_for_in_room, constraintLayoutInflate) != null) {
            i = R.id.hit_gift_gold_balance_view;
            HitGiftGoldBalanceView hitGiftGoldBalanceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.hit_gift_gold_balance_view, constraintLayoutInflate);
            if (hitGiftGoldBalanceViewIcdkqoxt != null) {
                i = R.id.ll_fragment_anim_for_gift;
                LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_fragment_anim_for_gift, constraintLayoutInflate);
                if (linearLayoutIcdkqoxt != null) {
                    i = R.id.ll_fragment_anim_for_gift_repeat;
                    LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_fragment_anim_for_gift_repeat, constraintLayoutInflate);
                    if (linearLayoutIcdkqoxt2 != null) {
                        i = R.id.resource_play_view;
                        RoomFullScreenAnimView roomFullScreenAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.resource_play_view, constraintLayoutInflate);
                        if (roomFullScreenAnimViewIcdkqoxt != null) {
                            i = R.id.sbv_title_bar;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate) != null) {
                                i = R.id.send_gift_from_one_to_one_view;
                                SendGiftTrajectoryGLTextureView sendGiftTrajectoryGLTextureViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.send_gift_from_one_to_one_view, constraintLayoutInflate);
                                if (sendGiftTrajectoryGLTextureViewIcdkqoxt != null) {
                                    i = R.id.voice_room_fl_bottom_bar_gift;
                                    ComboHitSendGiftView comboHitSendGiftViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_fl_bottom_bar_gift, constraintLayoutInflate);
                                    if (comboHitSendGiftViewIcdkqoxt != null) {
                                        i = R.id.voice_room_twenty_chat_msg;
                                        FragmentContainerView fragmentContainerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_twenty_chat_msg, constraintLayoutInflate);
                                        if (fragmentContainerViewIcdkqoxt != null) {
                                            return new mkhqofbl(constraintLayoutInflate, hitGiftGoldBalanceViewIcdkqoxt, linearLayoutIcdkqoxt, linearLayoutIcdkqoxt2, roomFullScreenAnimViewIcdkqoxt, sendGiftTrajectoryGLTextureViewIcdkqoxt, comboHitSendGiftViewIcdkqoxt, fragmentContainerViewIcdkqoxt);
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

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void meSendHitGiftEvent(com.example.common.event.vmkneqpo<cykqpgfx> vmkneqpoVar) {
        boolean z;
        boolean z2 = true;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar != null ? vmkneqpoVar.vmkneqpo : null, "room/me/send/hit/gift")) {
            cykqpgfx cykqpgfxVar = (cykqpgfx) vmkneqpoVar.cmnpsoju;
            if (cykqpgfxVar != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(cykqpgfxVar.ameqpsol(), Boolean.TRUE) : false) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) vayhefxu().cdhnwfbx.rayksgxt();
                if (rmykpgbtVar == null) {
                    z = false;
                } else if (rmykpgbtVar.rmykpgbt && !rmykpgbtVar.rayksgxt()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : cykqpgfxVar.rayksgxt()) {
                        arrayList.add(new com.voiceroom.bean.myweqsfj.vmkneqpo(Integer.valueOf(Integer.parseInt(str)), "", "", "", "", 0, "", ""));
                    }
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
                    HashMap map = (HashMap) ((VoiceRoomMicViewModel) this.vryhnwqf.getValue()).ikhwpfjl.rayksgxt();
                    String strVmkneqpo = cykqpgfxVar.vmkneqpo();
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    if (id == null || id.length() == 0) {
                        return;
                    }
                    if (map == null || map.isEmpty()) {
                        return;
                    }
                    if (strVmkneqpo != null && strVmkneqpo.length() != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        return;
                    }
                    int[] iArr = ivrhweqo.vmkneqpo.vmkneqpo;
                    ivrhweqo.vmkneqpo.vmkneqpo(arrayList, id, map, strVmkneqpo, vrahqpbl().adhwqgfj);
                }
            }
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.ircmdwst;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
        this.ircmdwst = null;
        GiftBannerController giftBannerController = this.ikhwpfjl;
        if (giftBannerController != null) {
            giftBannerController.vmkneqpo = true;
            ArrayList<GiftBannerController.vmkneqpo> arrayList = giftBannerController.cmnpsoju;
            for (GiftBannerController.vmkneqpo vmkneqpoVar : arrayList) {
                GiftBannerController.vmkneqpo(vmkneqpoVar);
                achqslxu achqslxuVar = vmkneqpoVar.vmkneqpo;
                achqslxuVar.cmnpsoju.setAnimListener((rdyhnpjl.vmkneqpo) null);
                achqslxuVar.cmnpsoju.irdyhqob();
                achqslxuVar.rmdnweqx.irdyhqob();
            }
            arrayList.clear();
            giftBannerController.ameqpsol = -1;
        }
        this.ikhwpfjl = null;
        super.onDestroyView();
        for (vrhesgjx vrhesgjxVar : this.cmdkheqj) {
            com.example.common.utils.myweqsfj.cmnpsoju(vrhesgjxVar.cmnpsoju);
            com.example.common.utils.myweqsfj.cmnpsoju(vrhesgjxVar.rayksgxt);
        }
        for (vrhesgjx vrhesgjxVar2 : this.rmdnweqx) {
            com.example.common.utils.myweqsfj.cmnpsoju(vrhesgjxVar2.cmnpsoju);
            com.example.common.utils.myweqsfj.cmnpsoju(vrhesgjxVar2.rayksgxt);
        }
    }

    @Override // irmyhnqs.cmnpsoju
    public final int vahqsobl() {
        return vrahqpbl().vrmdykex.getId();
    }

    public final void vakesoft(com.voiceroom.bean.rcmdsgjl rcmdsgjlVar) {
        String str;
        int i;
        io.reactivex.disposables.cmnpsoju cmnpsojuVar;
        String str2;
        String str3;
        int i2 = 1;
        this.vrmdykex = (this.vrmdykex + 1) % this.irdyhqob;
        ArrayList<vrhesgjx> arrayList = this.cmdkheqj;
        int i3 = 0;
        if (arrayList.size() <= this.vrmdykex) {
            LinearLayout linearLayoutInflate = getLayoutInflater().inflate(R.layout.voiceroom_view_gift_repeat, (ViewGroup) null, false);
            int i4 = R.id.bar_gift_view_repeat;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bar_gift_view_repeat, linearLayoutInflate) != null) {
                i4 = R.id.clGiftNumber;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clGiftNumber, linearLayoutInflate) != null) {
                    i4 = R.id.cl_gift_view_repeat;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_gift_view_repeat, linearLayoutInflate) != null) {
                        i4 = R.id.iv_avatar;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar, linearLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i4 = R.id.iv_bg;
                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bg, linearLayoutInflate);
                            if (imageViewIcdkqoxt2 != null) {
                                i4 = R.id.iv_gift_view_repeat_icon;
                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gift_view_repeat_icon, linearLayoutInflate);
                                if (imageViewIcdkqoxt3 != null) {
                                    i4 = R.id.ivGoldIcon;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivGoldIcon, linearLayoutInflate) != null) {
                                        i4 = R.id.ivNumberIcon;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivNumberIcon, linearLayoutInflate) != null) {
                                            i4 = R.id.llReward;
                                            LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llReward, linearLayoutInflate);
                                            if (linearLayoutIcdkqoxt != null) {
                                                i4 = R.id.tv_gift_view_repeat_count;
                                                GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_view_repeat_count, linearLayoutInflate);
                                                if (gradientTextViewIcdkqoxt != null) {
                                                    i4 = R.id.tv_gift_view_repeat_name;
                                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_view_repeat_name, linearLayoutInflate);
                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                        i4 = R.id.tv_gift_view_repeat_nickname;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_view_repeat_nickname, linearLayoutInflate);
                                                        if (textViewIcdkqoxt != null) {
                                                            i4 = R.id.tv_gift_week_star;
                                                            MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_week_star, linearLayoutInflate);
                                                            if (marqueeTextViewIcdkqoxt2 != null) {
                                                                i4 = R.id.tvRewardType;
                                                                IconNumberTextView iconNumberTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvRewardType, linearLayoutInflate);
                                                                if (iconNumberTextViewIcdkqoxt != null) {
                                                                    LinearLayout linearLayout = linearLayoutInflate;
                                                                    arrayList.add(new vrhesgjx(linearLayout, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, linearLayoutIcdkqoxt, gradientTextViewIcdkqoxt, marqueeTextViewIcdkqoxt, textViewIcdkqoxt, marqueeTextViewIcdkqoxt2, iconNumberTextViewIcdkqoxt));
                                                                    vrahqpbl().ameqpsol.addView(linearLayout);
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
            throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i4)));
        }
        Object obj = arrayList.get(this.vrmdykex);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(obj, "giftCommonAnimForViewList[currencyGiftAnim]");
        final vrhesgjx vrhesgjxVar = (vrhesgjx) obj;
        Integer num = rcmdsgjlVar.vmkneqpo;
        vrhesgjxVar.ameqpsol.setImageLevel(Math.max(num != null ? num.intValue() : 0, 1));
        float f = 32;
        com.example.common.utils.myweqsfj.cmdkheqj(vrhesgjxVar.cmnpsoju, StringExtKt.vrmdykex(rcmdsgjlVar.cmnpsoju), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        vrhesgjxVar.vrmdykex.setText(rcmdsgjlVar.ameqpsol);
        MarqueeTextView marqueeTextView = vrhesgjxVar.irdyhqob;
        boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(rcmdsgjlVar.rayksgxt, "YES");
        String str4 = rcmdsgjlVar.irdyhqob;
        String str5 = rcmdsgjlVar.cmdkheqj;
        hnqsgjbt.adhwqgfj(marqueeTextView, (zVmkneqpo && (str3 = rcmdsgjlVar.ivramyku) != null && str3.length() > 0) || (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str4, "CUSTOMIZED") && str5 != null && str5.length() > 0));
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(rcmdsgjlVar.rayksgxt, "YES") && (str2 = rcmdsgjlVar.ivramyku) != null && str2.length() > 0) {
            marqueeTextView.setText(rcmdsgjlVar.ivramyku);
        } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str4, "CUSTOMIZED") && str5 != null && str5.length() > 0) {
            marqueeTextView.setText(str5);
        }
        LinearLayout linearLayout2 = vrhesgjxVar.ivramyku;
        String str6 = rcmdsgjlVar.rmdnweqx;
        if (str6 != null) {
            hnqsgjbt.adhwqgfj(linearLayout2, true);
            vrhesgjxVar.cmdkheqj.setIconText(str6);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(linearLayout2, "scaleX", new float[]{1.0f, 1.3f, 1.0f}), ObjectAnimator.ofFloat(linearLayout2, "scaleY", new float[]{1.0f, 1.3f, 1.0f})});
            animatorSet.setDuration(400L);
            animatorSet.start();
        } else {
            hnqsgjbt.adhwqgfj(linearLayout2, false);
        }
        vrhesgjxVar.ikhwpfjl.setText(rcmdsgjlVar.adhwqgfj);
        Object obj2 = rcmdsgjlVar.ikhwpfjl;
        boolean z = obj2 instanceof String;
        ImageView imageView = vrhesgjxVar.rayksgxt;
        if (z) {
            com.example.common.utils.myweqsfj.rmykpgbt(imageView, StringExtKt.vrmdykex((String) obj2), iramdesf.vmkneqpo(25), iramdesf.vmkneqpo(36), 0);
        } else if (obj2 instanceof Integer) {
            com.example.common.utils.myweqsfj.ikhwpfjl(imageView, (Integer) obj2);
        } else {
            com.example.common.utils.myweqsfj.ikhwpfjl(imageView, 0);
        }
        vrhesgjxVar.adhwqgfj.setText(String.format(StringExtKt.rayksgxt(R.string.text_x_format), Arrays.copyOf(new Object[]{num}, 1)));
        LinearLayout linearLayout3 = vrhesgjxVar.vmkneqpo;
        if (linearLayout3.getParent() instanceof ViewGroup) {
            hnqsgjbt.adhwqgfj(linearLayout3, false);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str = rcmdsgjlVar.vrmdykex;
            i = this.ihpsofjb;
            if (!zHasNext) {
                break;
            } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, ((vrhesgjx) it.next()).vmkneqpo.getTag(i))) {
                hnqsgjbt.adhwqgfj(linearLayout3, true);
            }
        }
        linearLayout3.setTag(i, str);
        hnqsgjbt.adhwqgfj(linearLayout3, true);
        Object tag = linearLayout3.getTag(this.rmykpgbt);
        if ((tag == null ? true : tag instanceof io.reactivex.disposables.cmnpsoju) && (cmnpsojuVar = (io.reactivex.disposables.cmnpsoju) tag) != null) {
            cmnpsojuVar.dispose();
        }
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = ivrknqgj.rmdnweqx.timer(2L, TimeUnit.SECONDS).observeOn(ivrcdeqf.vmkneqpo.vmkneqpo()).doOnSubscribe(new vrmdykex(i3, new irckwqgf.rmykpgbt<io.reactivex.disposables.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$playGiftByIn$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(io.reactivex.disposables.cmnpsoju cmnpsojuVar2) {
                vrhesgjx vrhesgjxVar2 = vrhesgjxVar;
                int i5 = this.rmykpgbt;
                vrhesgjxVar2.vmkneqpo.setTag(i5, cmnpsojuVar2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        })).subscribe(new vrmdykex(i2, new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$playGiftByIn$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                LinearLayout linearLayout4 = vrhesgjxVar.vmkneqpo;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(linearLayout4, "giftBinding.root");
                hnqsgjbt.adhwqgfj(linearLayout4, false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        kotlin.jvm.internal.cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "private fun playGiftByIn…ompositeDisposable)\n    }");
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, vayhefxu().rayksgxt);
    }

    public final VoiceRoomViewModel vayhefxu() {
        return (VoiceRoomViewModel) this.vrdkhpbx.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((VoiceRoomAnimViewModel) this.cdhnwfbx.getValue()).ikhwpfjl.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<vhwegflt.cmnpsoju.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vhwegflt.cmnpsoju.vmkneqpo vmkneqpoVar) {
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                vhwegflt.cmnpsoju.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                VoiceRoomAnimFragment voiceRoomAnimFragment = this.rayksgxt;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomAnimFragment.vayhefxu().cdhnwfbx.rayksgxt();
                if (rmykpgbtVar != null && rmykpgbtVar.cmnpsoju() && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar2.irdyhqob(), "AGREE")) {
                    String strVrmdykex = vmkneqpoVar2.vrmdykex();
                    VoiceRoomService.cmnpsoju cmnpsojuVar = ((VoiceRoomAnimViewModel) voiceRoomAnimFragment.cdhnwfbx.getValue()).ivramyku;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVrmdykex, (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) == null) ? null : voiceRoomInfoBeanAmeqpsol.vmnepjlt())) {
                        String strRayksgxt = vmkneqpoVar2.rayksgxt();
                        String strAmeqpsol = vmkneqpoVar2.ameqpsol();
                        if (strRayksgxt != null && strRayksgxt.length() > 0 && strAmeqpsol != null && strAmeqpsol.length() > 0) {
                            mkhqofbl mkhqofblVarVrahqpbl = voiceRoomAnimFragment.vrahqpbl();
                            AnimTypeEnum.adhwqgfj.getClass();
                            mkhqofblVarVrahqpbl.ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strRayksgxt, AnimTypeEnum.vmkneqpo.vmkneqpo(strAmeqpsol), PlayAnimType.adhwqgfj, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomViewModel voiceRoomViewModelVayhefxu = vayhefxu();
        voiceRoomViewModelVayhefxu.rcmdsgjl.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<CelebrationFullScreenAnimAttachment.Data, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CelebrationFullScreenAnimAttachment.Data data) {
                CelebrationFullScreenAnimAttachment.Data data2 = data;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(data2, "data");
                String effectUrl = data2.getEffectUrl();
                if (effectUrl != null && !kotlin.text.rachnptu.rmykpgbt(effectUrl)) {
                    mkhqofbl mkhqofblVarVrahqpbl = this.rayksgxt.vrahqpbl();
                    mkhqofblVarVrahqpbl.ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(effectUrl, AnimTypeEnum.irdyhqob, (PlayAnimType) null, new CelebrationFullScreenAnimFetchResource(data2), 4, (kotlin.jvm.internal.rmykpgbt) null));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().ircmdwst.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<com.voiceroom.bean.ivramyku, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.ivramyku ivramykuVar) {
                com.voiceroom.bean.ivramyku ivramykuVar2 = ivramykuVar;
                VoiceRoomAnimFragment voiceRoomAnimFragment = this.rayksgxt;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomAnimFragment.vayhefxu().cdhnwfbx.rayksgxt();
                if (rmykpgbtVar != null && rmykpgbtVar.ameqpsol()) {
                    CpCarBean cpCarBeanIvramyku = ivramykuVar2.ivramyku();
                    String strCmnpsoju = cpCarBeanIvramyku != null ? cpCarBeanIvramyku.cmnpsoju() : null;
                    PlayAnimType playAnimType = PlayAnimType.ikhwpfjl;
                    if (strCmnpsoju != null) {
                        mkhqofbl mkhqofblVarVrahqpbl = voiceRoomAnimFragment.vrahqpbl();
                        AnimTypeEnum animTypeEnum = AnimTypeEnum.irdyhqob;
                        VoiceRoomActivity voiceRoomActivityRequireActivity = voiceRoomAnimFragment.requireActivity();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
                        mkhqofblVarVrahqpbl.ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strCmnpsoju, animTypeEnum, playAnimType, new acweqojl.cmnpsoju(cpCarBeanIvramyku, voiceRoomActivityRequireActivity)));
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(ivramykuVar2.cmnpsoju(), Boolean.TRUE)) {
                        String strRayksgxt = ivramykuVar2.rayksgxt();
                        String strAmeqpsol = ivramykuVar2.ameqpsol();
                        if (strRayksgxt != null && strRayksgxt.length() > 0 && strAmeqpsol != null && strAmeqpsol.length() > 0) {
                            mkhqofbl mkhqofblVarVrahqpbl2 = voiceRoomAnimFragment.vrahqpbl();
                            AnimTypeEnum.adhwqgfj.getClass();
                            AnimTypeEnum animTypeEnumVmkneqpo = AnimTypeEnum.vmkneqpo.vmkneqpo(strAmeqpsol);
                            String strVmkneqpo = ivramykuVar2.vmkneqpo();
                            String strIrdyhqob = ivramykuVar2.irdyhqob();
                            VoiceRoomActivity voiceRoomActivityRequireActivity2 = voiceRoomAnimFragment.requireActivity();
                            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity2, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
                            mkhqofblVarVrahqpbl2.ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strRayksgxt, animTypeEnumVmkneqpo, playAnimType, new acweqojl.ameqpsol(strVmkneqpo, strIrdyhqob, voiceRoomActivityRequireActivity2)));
                        }
                    } else {
                        String strRayksgxt2 = ivramykuVar2.rayksgxt();
                        String strAmeqpsol2 = ivramykuVar2.ameqpsol();
                        if (strRayksgxt2 != null && strRayksgxt2.length() > 0 && strAmeqpsol2 != null && strAmeqpsol2.length() > 0) {
                            mkhqofbl mkhqofblVarVrahqpbl3 = voiceRoomAnimFragment.vrahqpbl();
                            AnimTypeEnum.adhwqgfj.getClass();
                            mkhqofblVarVrahqpbl3.ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strRayksgxt2, AnimTypeEnum.vmkneqpo.vmkneqpo(strAmeqpsol2), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().rmykpgbt.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<vhwegflt.vmkneqpo<?>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vhwegflt.vmkneqpo<?> vmkneqpoVar) {
                com.voiceroom.bean.myweqsfj data;
                Integer numIrdyhqob;
                iamhqsgx iamhqsgxVar;
                iamhqsgx iamhqsgxVar2;
                vhwegflt.vmkneqpo<?> vmkneqpoVar2 = vmkneqpoVar;
                boolean z = vmkneqpoVar2 instanceof SendGiftAttachment;
                VoiceRoomAnimFragment voiceRoomAnimFragment = this.rayksgxt;
                if (z) {
                    SendGiftAttachment sendGiftAttachment = (SendGiftAttachment) vmkneqpoVar2;
                    com.voiceroom.bean.myweqsfj data2 = sendGiftAttachment.getData();
                    if (data2 != null) {
                        VoiceRoomAnimFragment.ircdkpjt(voiceRoomAnimFragment, data2);
                    }
                    com.voiceroom.bean.myweqsfj data3 = sendGiftAttachment.getData();
                    if (data3 != null) {
                        VoiceRoomAnimFragment.irmysgfb(voiceRoomAnimFragment, data3);
                    }
                } else if (vmkneqpoVar2 instanceof SendGiftRoomAttachment) {
                    SendGiftRoomAttachment sendGiftRoomAttachment = (SendGiftRoomAttachment) vmkneqpoVar2;
                    com.voiceroom.bean.myweqsfj data4 = sendGiftRoomAttachment.getData();
                    if (data4 != null) {
                        VoiceRoomAnimFragment.ircdkpjt(voiceRoomAnimFragment, data4);
                    }
                    com.voiceroom.bean.myweqsfj data5 = sendGiftRoomAttachment.getData();
                    if (data5 != null) {
                        VoiceRoomAnimFragment.irmysgfb(voiceRoomAnimFragment, data5);
                    }
                } else if (vmkneqpoVar2 instanceof SendGiftAllRoomAttachment) {
                    com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomAnimFragment.vayhefxu().cdhnwfbx.rayksgxt();
                    if (rmykpgbtVar != null && rmykpgbtVar.cmnpsoju()) {
                        SendGiftAllRoomAttachment sendGiftAllRoomAttachment = (SendGiftAllRoomAttachment) vmkneqpoVar2;
                        com.voiceroom.bean.myweqsfj data6 = sendGiftAllRoomAttachment.getData();
                        String strVrdkhpbx = data6 != null ? data6.vrdkhpbx() : null;
                        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) voiceRoomAnimFragment.vayhefxu().adhwqgfj.rayksgxt();
                        int iIntValue = 0;
                        if (kotlin.text.rachnptu.rmdnweqx(strVrdkhpbx, voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null, false)) {
                            com.voiceroom.bean.myweqsfj data7 = sendGiftAllRoomAttachment.getData();
                            String strVmkneqpo = (data7 == null || (iamhqsgxVar2 = ((rweobxtu) data7).vmkneqpo) == null) ? null : iamhqsgxVar2.vmkneqpo();
                            com.voiceroom.bean.myweqsfj data8 = sendGiftAllRoomAttachment.getData();
                            Integer numCmnpsoju = (data8 == null || (iamhqsgxVar = ((rweobxtu) data8).vmkneqpo) == null) ? null : iamhqsgxVar.cmnpsoju();
                            if (strVmkneqpo != null && numCmnpsoju != null) {
                                AnimTypeEnum.adhwqgfj.getClass();
                                boolean zEquals = AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju).ivramyku.equals("svga");
                                PlayAnimType playAnimType = PlayAnimType.ivramyku;
                                if (zEquals) {
                                    com.voiceroom.bean.myweqsfj data9 = sendGiftAllRoomAttachment.getData();
                                    if (data9 != null && (numIrdyhqob = data9.irdyhqob()) != null) {
                                        iIntValue = numIrdyhqob.intValue();
                                    }
                                    if (iIntValue == 1) {
                                        voiceRoomAnimFragment.vrahqpbl().ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strVmkneqpo, AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                                    }
                                } else if (AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju).ivramyku.equals("mp4")) {
                                    voiceRoomAnimFragment.vrahqpbl().ivramyku.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strVmkneqpo, AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                                }
                            }
                        }
                    }
                    SendGiftAllRoomAttachment sendGiftAllRoomAttachment2 = (SendGiftAllRoomAttachment) vmkneqpoVar2;
                    com.voiceroom.bean.myweqsfj data10 = sendGiftAllRoomAttachment2.getData();
                    if ((data10 != null ? data10.vrdkhpbx() : null) != null) {
                        com.voiceroom.bean.myweqsfj data11 = sendGiftAllRoomAttachment2.getData();
                        String strVrdkhpbx2 = data11 != null ? data11.vrdkhpbx() : null;
                        VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) voiceRoomAnimFragment.vayhefxu().adhwqgfj.rayksgxt();
                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVrdkhpbx2, voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.vmnepjlt() : null) && (data = sendGiftAllRoomAttachment2.getData()) != null) {
                            VoiceRoomAnimFragment.irmysgfb(voiceRoomAnimFragment, data);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().cdhnwfbx.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = rmykpgbtVar;
                VoiceRoomAnimFragment voiceRoomAnimFragment = this.rayksgxt;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = (com.voiceroom.bean.rmykpgbt) voiceRoomAnimFragment.vayhefxu().cdhnwfbx.rayksgxt();
                Boolean boolValueOf = rmykpgbtVar3 != null ? Boolean.valueOf(rmykpgbtVar3.cmnpsoju()) : null;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar4 = (com.voiceroom.bean.rmykpgbt) voiceRoomAnimFragment.vayhefxu().cdhnwfbx.rayksgxt();
                Boolean boolValueOf2 = rmykpgbtVar4 != null ? Boolean.valueOf(rmykpgbtVar4.ameqpsol()) : null;
                if (!rmykpgbtVar2.cmnpsoju()) {
                    voiceRoomAnimFragment.vrahqpbl().ivramyku.cdhnwfbx.adhwqgfj(PlayAnimType.ivramyku);
                }
                if (!rmykpgbtVar2.ameqpsol()) {
                    voiceRoomAnimFragment.vrahqpbl().ivramyku.cdhnwfbx.adhwqgfj(PlayAnimType.ikhwpfjl);
                }
                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(boolValueOf, Boolean.valueOf(rmykpgbtVar2.cmnpsoju())) && !rmykpgbtVar2.cmnpsoju()) {
                    voiceRoomAnimFragment.vrahqpbl().ivramyku.cdhnwfbx.vmkneqpo();
                }
                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(boolValueOf2, Boolean.valueOf(rmykpgbtVar2.ameqpsol())) && !rmykpgbtVar2.ameqpsol()) {
                    voiceRoomAnimFragment.vrahqpbl().ivramyku.cdhnwfbx.vmkneqpo();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mkhqofbl mkhqofblVarVrahqpbl = vrahqpbl();
        mkhqofblVarVrahqpbl.ikhwpfjl.setListener(new vmkneqpo());
        androidx.lifecycle.irdyhqob.ameqpsol(this).ameqpsol(new VoiceRoomAnimFragment$initListener$7(this, null));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.ircmdwst;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
        this.ircmdwst = vayhefxu().rmdnweqx.cmnpsoju(new adhwqgfj(this, 0));
        vayhefxu().adhwqgfj.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                String strVmnepjlt;
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                    VoiceRoomAnimFragment voiceRoomAnimFragment = this.rayksgxt;
                    String str = voiceRoomAnimFragment.rachnptu;
                    if (str == null || !str.equals(strVmnepjlt)) {
                        voiceRoomAnimFragment.vrahqpbl();
                        mdhnqpfx.ameqpsol.ikhwpfjl("hit_gift_gold_balance_position_x");
                        mdhnqpfx.ameqpsol.ikhwpfjl("hit_gift_gold_balance_position_y");
                        if (voiceRoomAnimFragment.vrahqpbl().cmnpsoju.getVisibility() == 0) {
                            voiceRoomAnimFragment.vrahqpbl().cmnpsoju.post(new ikhwpfjl(voiceRoomAnimFragment, 1));
                        }
                    }
                    voiceRoomAnimFragment.rachnptu = strVmnepjlt;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mkhqofbl mkhqofblVarVrahqpbl = vrahqpbl();
        mkhqofblVarVrahqpbl.ikhwpfjl.post(new ikhwpfjl(this, 0));
        vayhefxu().vrdkhpbx.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<cykqpgfx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cykqpgfx cykqpgfxVar) {
                com.example.common.widget.combo_hit_gift.vmkneqpo vmkneqpoVar;
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                cykqpgfx cykqpgfxVar2 = cykqpgfxVar;
                VoiceRoomAnimFragment voiceRoomAnimFragment = this.rayksgxt;
                if (cykqpgfxVar2 == null) {
                    voiceRoomAnimFragment.vrahqpbl().cmnpsoju.ameqpsol();
                } else {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = ((VoiceRoomAnimViewModel) voiceRoomAnimFragment.cdhnwfbx.getValue()).ivramyku;
                    if (cmnpsojuVar2 == null || (rmykpgbtVarVmkneqpo = cmnpsojuVar2.vmkneqpo()) == null || !rmykpgbtVarVmkneqpo.rayksgxt()) {
                        ComboHitSendGiftView comboHitSendGiftView = voiceRoomAnimFragment.vrahqpbl().ikhwpfjl;
                        UserBean.rayksgxt.getClass();
                        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                        String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
                        comboHitSendGiftView.vrmdykex = id + System.currentTimeMillis();
                        SVGAImageView2 sVGAImageView2 = comboHitSendGiftView.adhwqgfj;
                        if (sVGAImageView2 != null) {
                            hnqsgjbt.adhwqgfj(sVGAImageView2, true);
                        }
                        View view = comboHitSendGiftView.ikhwpfjl;
                        if (view != null) {
                            hnqsgjbt.adhwqgfj(view, true);
                        }
                        comboHitSendGiftView.ivramyku = 1;
                        SVGAImageView2 sVGAImageView3 = comboHitSendGiftView.adhwqgfj;
                        if (sVGAImageView3 != null) {
                            sVGAImageView3.adhwqgfj(24);
                        }
                        ComboHitSendGiftView.vmkneqpo vmkneqpoVar2 = comboHitSendGiftView.irdyhqob;
                        vmkneqpoVar2.removeCallbacksAndMessages((Object) null);
                        vmkneqpoVar2.sendEmptyMessageDelayed(vmkneqpoVar2.vmkneqpo, vmkneqpoVar2.cmnpsoju - 1000);
                        String str = comboHitSendGiftView.vrmdykex;
                        if (str != null && (vmkneqpoVar = comboHitSendGiftView.rayksgxt) != null) {
                            vmkneqpoVar.vmkneqpo(str);
                        }
                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(cykqpgfxVar2.cmnpsoju(), "BACKPACK") || kotlin.jvm.internal.cdhnwfbx.vmkneqpo(cykqpgfxVar2.cmnpsoju(), "TIMEBACKPACK")) {
                            voiceRoomAnimFragment.vrahqpbl().cmnpsoju.ameqpsol();
                        } else {
                            voiceRoomAnimFragment.vrahqpbl().cmnpsoju.post(new ikhwpfjl(voiceRoomAnimFragment, 2));
                            voiceRoomAnimFragment.vrahqpbl().cmnpsoju.vrmdykex();
                        }
                    } else {
                        UserBean.rayksgxt.getClass();
                        UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                        String id2 = userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getId() : null;
                        voiceRoomAnimFragment.vayhefxu().ihpsofjb(id2 + System.currentTimeMillis());
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mkhqofbl mkhqofblVarVrahqpbl2 = vrahqpbl();
        mkhqofblVarVrahqpbl2.ikhwpfjl.setListener(new cmnpsoju());
        vayhefxu().vryhnwqf.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initView$6
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v14 */
            /* JADX WARN: Type inference failed for: r5v17 */
            /* JADX WARN: Type inference failed for: r5v7, types: [T, java.lang.String] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.$r8$lambda$3Jn-YhBaujEHu2U7RtYHYfrstds(FixTypesVisitor.java:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor$$ExternalSyntheticLambda9.apply(D8$$SyntheticClass:0)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                ?? r5;
                String str2 = str;
                if (str2 != null) {
                    HitGiftGoldBalanceView hitGiftGoldBalanceView = this.rayksgxt.vrahqpbl().cmnpsoju;
                    Long lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(kotlin.text.rachnptu.cdhnwfbx(str2, ",", ""));
                    NumberFormat numberFormat = hitGiftGoldBalanceView.rmkwqpsb;
                    String str3 = lIrdyhqob != null ? numberFormat.format(lIrdyhqob.longValue()) : null;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    if (!str2.equals(hitGiftGoldBalanceView.ivramyku) || hitGiftGoldBalanceView.rmdnweqx < 0) {
                        String str4 = hitGiftGoldBalanceView.ivramyku;
                        hitGiftGoldBalanceView.ivramyku = str2;
                        int visibility = hitGiftGoldBalanceView.getVisibility();
                        ivcdeofx ivcdeofxVar = hitGiftGoldBalanceView.rayksgxt;
                        if (visibility != 0 || hitGiftGoldBalanceView.vrmdykex || kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str4, "0") || str4.length() <= 0) {
                            AnimatorSet animatorSet = hitGiftGoldBalanceView.adhwqgfj;
                            if (animatorSet != null) {
                                animatorSet.removeAllListeners();
                            }
                            AnimatorSet animatorSet2 = hitGiftGoldBalanceView.adhwqgfj;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                            }
                            hitGiftGoldBalanceView.cmdkheqj(str2, false);
                            ivcdeofxVar.adhwqgfj.setText(str2);
                            hitGiftGoldBalanceView.rayksgxt(str2);
                        } else {
                            String string = ivcdeofxVar.adhwqgfj.getText().toString();
                            if (string.length() != 0) {
                                r5 = str4;
                                r5 = string;
                            }
                            r5 = str4;
                            float scaleX = ivcdeofxVar.rayksgxt.getScaleX();
                            AnimatorSet animatorSet3 = hitGiftGoldBalanceView.adhwqgfj;
                            if (animatorSet3 != null) {
                                animatorSet3.removeAllListeners();
                            }
                            AnimatorSet animatorSet4 = hitGiftGoldBalanceView.adhwqgfj;
                            if (animatorSet4 != null) {
                                animatorSet4.cancel();
                            }
                            Long lIrdyhqob2 = kotlin.text.cdhnwfbx.irdyhqob(kotlin.text.rachnptu.cdhnwfbx(r5, ",", ""));
                            long jLongValue = lIrdyhqob2 != null ? lIrdyhqob2.longValue() : 0L;
                            Long lIrdyhqob3 = kotlin.text.cdhnwfbx.irdyhqob(kotlin.text.rachnptu.cdhnwfbx(str2, ",", ""));
                            long jLongValue2 = lIrdyhqob3 != null ? lIrdyhqob3.longValue() : 0L;
                            long j = jLongValue2 - jLongValue;
                            String str5 = numberFormat.format(jLongValue);
                            String str6 = numberFormat.format(jLongValue2);
                            hitGiftGoldBalanceView.cmdkheqj(str5.length() > str6.length() ? str5 : str6, false);
                            hitGiftGoldBalanceView.rayksgxt(r5);
                            Ref$LongRef ref$LongRef = new Ref$LongRef();
                            ref$LongRef.rayksgxt = jLongValue;
                            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            ref$ObjectRef.rayksgxt = r5;
                            Animator animatorOfFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                            animatorOfFloat.setDuration(300L);
                            animatorOfFloat.addUpdateListener(new com.showroom.widgets.ivramyku(scaleX, hitGiftGoldBalanceView, jLongValue, j, ref$BooleanRef, ref$LongRef, str5, jLongValue2, str6, ref$ObjectRef, 1));
                            AnimatorSet animatorSet5 = new AnimatorSet();
                            animatorSet5.playTogether(new Animator[]{animatorOfFloat});
                            animatorSet5.setInterpolator(new AccelerateDecelerateInterpolator());
                            animatorSet5.addListener(new com.voiceroom.widgets.irdyhqob(hitGiftGoldBalanceView, ref$ObjectRef, str6));
                            animatorSet5.start();
                            hitGiftGoldBalanceView.adhwqgfj = animatorSet5;
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().icdkqoxt.adhwqgfj(this, new ameqpsol(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomAnimFragment$initView$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar2) {
                com.voiceroom.bean.rmykpgbt rmykpgbtVarVmkneqpo;
                VoiceRoomService.cmnpsoju cmnpsojuVar3 = cmnpsojuVar2;
                mkhqofbl mkhqofblVarVrahqpbl3 = this.rayksgxt.vrahqpbl();
                boolean z = false;
                if (cmnpsojuVar3 != null && (rmykpgbtVarVmkneqpo = cmnpsojuVar3.vmkneqpo()) != null && rmykpgbtVarVmkneqpo.ikhwpfjl) {
                    z = true;
                }
                irdyhqob irdyhqobVar = new irdyhqob(cmnpsojuVar3);
                RoomFullScreenAnimView roomFullScreenAnimView = mkhqofblVarVrahqpbl3.ivramyku;
                roomFullScreenAnimView.rmkwqpsb = irdyhqobVar;
                if (z) {
                    roomFullScreenAnimView.rayksgxt(roomFullScreenAnimView);
                } else {
                    roomFullScreenAnimView.ameqpsol(roomFullScreenAnimView);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}