package com.showroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import amdyhsgb.ikhwpfjl;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.beauty.manager.ameqpsol;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.IconNumberTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.anim.RoomFullScreenAnimView;
import com.example.common.widget.playresource.AnimTypeEnum;
import com.example.common.widget.playresource.PlayAnimType;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.CpCarBean;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonRoomViewer;
import com.showroom.bean.EnterRoomRidesBean;
import com.showroom.bean.HitGiftSendAnimBean;
import com.showroom.bean.MyShowRoomConfigBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.dispatcher.attachment.SRCelebrationFullScreenAnimAttachment;
import com.showroom.services.dispatcher.attachment.SendGiftAllRoomAttachment;
import com.showroom.services.dispatcher.attachment.SendGiftAttachment;
import com.showroom.services.dispatcher.attachment.SendGiftRoomAttachment;
import com.showroom.ui.viewmodel.anim.GiftBannerController;
import com.showroom.ui.viewmodel.anim.SRRoomAnimViewModel;
import com.showroom.widgets.CelebrationFullScreenAnimFetchResource;
import com.showroom.widgets.SRHitGiftGoldBalanceView;
import com.showroom.widgets.adhwqgfj;
import com.showroom.widgets.combo_hit_gift.SRComboHitSendGiftView;
import com.showroom.widgets.trajectory_anim.ShowRoomSendGiftTrajectoryTextureView;
import dykhpgtu.iadpbltu;
import dykhpgtu.icdyhqxu;
import dykhpgtu.ivaynext;
import dykhpgtu.ivcdeofx;
import io.reactivex.disposables.cmnpsoju;
import irckwqgf.rmykpgbt;
import ivrckeoj.ivramyku;
import ivrknqgj.rmdnweqx;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptyList;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.rayksgxt;
import rcmqpgjt.iamhqsgx;
import rcmqpgjt.rweobxtu;

public final class SRRoomAnimFragment extends ShowRoomBaseFragment<SRRoomAnimViewModel, iadpbltu> {
    public GiftBannerController irdyhqob;
    public io.reactivex.disposables.cmnpsoju vrmdykex;
    public int cmdkheqj = -1;
    public final int rmdnweqx = 1;
    public final ArrayList<ivaynext> rmykpgbt = new ArrayList<>();
    public final int ihpsofjb = R.id.showroom_key_tag_by_disposable;
    public final int vrdkhpbx = R.id.showroom_key_tag_by_user_id;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt function) {
            cdhnwfbx.adhwqgfj(function, "function");
            this.vmkneqpo = (Lambda) function;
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

    public static final class vmkneqpo implements yhpfjbxt.vmkneqpo {
        public vmkneqpo() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yhpfjbxt.vmkneqpo
        public final void cmnpsoju() {
            SRRoomAnimFragment sRRoomAnimFragment = SRRoomAnimFragment.this;
            ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).ameqpsol.ameqpsol();
            SRRoomAnimViewModel sRRoomAnimViewModelIrcdkpjt = sRRoomAnimFragment.ircdkpjt();
            sRRoomAnimViewModelIrcdkpjt.rachnptu = null;
            sRRoomAnimViewModelIrcdkpjt.cdhnwfbx.ihpsofjb(Boolean.FALSE);
        }

        @Override // yhpfjbxt.vmkneqpo
        public final void vmkneqpo(String hitSessionId) {
            cdhnwfbx.adhwqgfj(hitSessionId, "hitSessionId");
            SRRoomAnimFragment.this.ircdkpjt().vrmdykex(hitSessionId);
        }
    }

    public SRRoomAnimFragment() {
        new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void dyhsfjxt(SRRoomAnimFragment sRRoomAnimFragment, ivramyku ivramykuVar) {
        MyShowRoomConfigBean myShowRoomConfigBean;
        Integer numAmeqpsol;
        String strCmdkheqj = ivramykuVar.cmdkheqj();
        rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
        if (cdhnwfbx.vmkneqpo(strCmdkheqj, "YES") && (myShowRoomConfigBean = (MyShowRoomConfigBean) sRRoomAnimFragment.ircdkpjt().icdkqoxt.rayksgxt()) != null && myShowRoomConfigBean.getCanShowMicSendGiftAnim()) {
            iamhqsgx iamhqsgxVar = ((rweobxtu) ivramykuVar).vmkneqpo;
            String strAmeqpsol = iamhqsgxVar != null ? iamhqsgxVar.ameqpsol() : null;
            if (strAmeqpsol != null && strAmeqpsol.length() != 0) {
                String strIrcmdwst = ivramykuVar.ircmdwst();
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (!cdhnwfbx.vmkneqpo(strIrcmdwst, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                    int[] iArr = com.showroom.utils.vmkneqpo.vmkneqpo;
                    SRRoomAnimViewModel sRRoomAnimViewModelIrcdkpjt = sRRoomAnimFragment.ircdkpjt();
                    Iterable<ivramyku.vmkneqpo> iterableRmdnweqx = ivramykuVar.rmdnweqx();
                    if (iterableRmdnweqx == null) {
                        iterableRmdnweqx = EmptyList.rayksgxt;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (ivramyku.vmkneqpo vmkneqpoVar : iterableRmdnweqx) {
                        String string = (vmkneqpoVar == null || (numAmeqpsol = vmkneqpoVar.ameqpsol()) == null) ? null : numAmeqpsol.toString();
                        if (string != null) {
                            arrayList.add(string);
                        }
                    }
                    com.showroom.utils.vmkneqpo.vmkneqpo(strAmeqpsol, sRRoomAnimViewModelIrcdkpjt.adhwqgfj(arrayList), ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).ikhwpfjl, sRRoomAnimFragment.ircdkpjt().ikhwpfjl(ivramykuVar.ircmdwst()));
                }
            }
        }
        MyShowRoomConfigBean myShowRoomConfigBean2 = (MyShowRoomConfigBean) sRRoomAnimFragment.ircdkpjt().icdkqoxt.rayksgxt();
        if (myShowRoomConfigBean2 == null || !myShowRoomConfigBean2.getCanShowGiftsAnima()) {
            return;
        }
        AnimTypeEnum.vmkneqpo vmkneqpoVar2 = AnimTypeEnum.adhwqgfj;
        iamhqsgx iamhqsgxVar2 = ((rweobxtu) ivramykuVar).vmkneqpo;
        Integer numCmnpsoju = iamhqsgxVar2 != null ? iamhqsgxVar2.cmnpsoju() : null;
        vmkneqpoVar2.getClass();
        if (!AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju).ivramyku.equals("svga")) {
            iamhqsgx iamhqsgxVar3 = ((rweobxtu) ivramykuVar).vmkneqpo;
            if (!AnimTypeEnum.vmkneqpo.cmnpsoju(iamhqsgxVar3 != null ? iamhqsgxVar3.cmnpsoju() : null).ivramyku.equals("mp4")) {
                return;
            }
        }
        iamhqsgx iamhqsgxVar4 = ((rweobxtu) ivramykuVar).vmkneqpo;
        String strVmkneqpo = iamhqsgxVar4 != null ? iamhqsgxVar4.vmkneqpo() : null;
        iamhqsgx iamhqsgxVar5 = ((rweobxtu) ivramykuVar).vmkneqpo;
        Integer numCmnpsoju2 = iamhqsgxVar5 != null ? iamhqsgxVar5.cmnpsoju() : null;
        if (strVmkneqpo == null || numCmnpsoju2 == null) {
            return;
        }
        ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strVmkneqpo, AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju2), PlayAnimType.ivramyku, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void iamdjlxu(final SRRoomAnimFragment sRRoomAnimFragment, ivramyku ivramykuVar) throws NullPointerException {
        int i;
        io.reactivex.disposables.cmnpsoju cmnpsojuVar;
        String strRayksgxt;
        boolean z;
        String strRayksgxt2;
        int i2 = 0;
        int i3 = 1;
        MyShowRoomConfigBean myShowRoomConfigBean = (MyShowRoomConfigBean) sRRoomAnimFragment.ircdkpjt().icdkqoxt.rayksgxt();
        if (myShowRoomConfigBean == null || !myShowRoomConfigBean.getCanShowGiftSendPushAnim()) {
            return;
        }
        Integer numIrdyhqob = ivramykuVar.irdyhqob();
        int iIntValue = numIrdyhqob != null ? numIrdyhqob.intValue() : 0;
        ArrayList<ivaynext> arrayList = sRRoomAnimFragment.rmykpgbt;
        String string = "";
        int i4 = sRRoomAnimFragment.vrdkhpbx;
        if (iIntValue > 1) {
            GiftBannerController giftBannerController = sRRoomAnimFragment.irdyhqob;
            if (giftBannerController == null) {
                giftBannerController = new GiftBannerController();
                sRRoomAnimFragment.irdyhqob = giftBannerController;
            }
            for (ivaynext ivaynextVar : arrayList) {
                if (cdhnwfbx.vmkneqpo(ivramykuVar.ircmdwst(), ivaynextVar.vmkneqpo.getTag(i4))) {
                    LinearLayout linearLayout = ivaynextVar.vmkneqpo;
                    cdhnwfbx.ivramyku(linearLayout, "it.root");
                    hnqsgjbt.adhwqgfj(linearLayout, false);
                }
            }
            LinearLayout linearLayout2 = ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).ivramyku;
            String strCmdkheqj = ivramykuVar.cmdkheqj();
            rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
            if (cdhnwfbx.vmkneqpo(strCmdkheqj, "YES")) {
                z = true;
            } else {
                Integer numIrdyhqob2 = ivramykuVar.irdyhqob();
                if ((numIrdyhqob2 != null ? numIrdyhqob2.intValue() : 0) > 1) {
                    z = true;
                } else {
                    z = false;
                }
            }
            Integer numIrdyhqob3 = ivramykuVar.irdyhqob();
            String strVryhnwqf = ivramykuVar.vryhnwqf();
            String strCdhnwfbx = ivramykuVar.cdhnwfbx();
            String strRcmdsgjl = ivramykuVar.rcmdsgjl();
            String strIcdkqoxt = ivramykuVar.icdkqoxt();
            Iterable iterableRmdnweqx = ivramykuVar.rmdnweqx();
            Collection collection = (Collection) iterableRmdnweqx;
            if (collection != null && !collection.isEmpty()) {
                String strRayksgxt3 = z ? StringExtKt.rayksgxt(R.string.text_send_to_gift_repeat) : StringExtKt.rayksgxt(R.string.text_send_to);
                String strRayksgxt4 = StringExtKt.rayksgxt(R.string.text_and_format);
                StringBuilder sb = new StringBuilder();
                for (Object obj : iterableRmdnweqx) {
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        rachnptu.irdyhqob();
                        throw null;
                    }
                    ivramyku.vmkneqpo vmkneqpoVar = (ivramyku.vmkneqpo) obj;
                    if (vmkneqpoVar == null || (strRayksgxt2 = vmkneqpoVar.rayksgxt()) == null) {
                        strRayksgxt2 = "";
                    }
                    if (i2 == 0) {
                        ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{strRayksgxt2}, 1, strRayksgxt3, sb);
                    } else {
                        String string2 = sb.toString();
                        cdhnwfbx.ivramyku(string2, "toString()");
                        kotlin.text.ihpsofjb.rayksgxt(sb);
                        ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{string2, strRayksgxt2}, 2, strRayksgxt4, sb);
                    }
                    i2 = i5;
                }
                string = sb.toString();
                cdhnwfbx.ivramyku(string, "StringBuilder().apply(builderAction).toString()");
            }
            Spanned spannedFromHtml = Html.fromHtml(string);
            iamhqsgx iamhqsgxVar = ((rweobxtu) ivramykuVar).vmkneqpo;
            giftBannerController.rayksgxt(linearLayout2, new GiftBannerController.ameqpsol(z, numIrdyhqob3, strVryhnwqf, strCdhnwfbx, strRcmdsgjl, strIcdkqoxt, spannedFromHtml, iamhqsgxVar != null ? iamhqsgxVar.ameqpsol() : null, ivramykuVar.ircmdwst(), ivramykuVar.vrmdykex(), ivramykuVar.adhwqgfj(), ivramykuVar.rachnptu()));
            return;
        }
        Iterable iterableRmdnweqx2 = ivramykuVar.rmdnweqx();
        Collection collection2 = (Collection) iterableRmdnweqx2;
        if (collection2 == null || collection2.isEmpty()) {
            i = 1;
        } else {
            String strRayksgxt5 = StringExtKt.rayksgxt(R.string.text_send_to);
            String strRayksgxt6 = StringExtKt.rayksgxt(R.string.text_and_format);
            StringBuilder sb2 = new StringBuilder();
            int i6 = 0;
            for (Object obj2 : iterableRmdnweqx2) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    rachnptu.irdyhqob();
                    throw null;
                }
                ivramyku.vmkneqpo vmkneqpoVar2 = (ivramyku.vmkneqpo) obj2;
                if (vmkneqpoVar2 == null || (strRayksgxt = vmkneqpoVar2.rayksgxt()) == null) {
                    strRayksgxt = "";
                }
                if (i6 == 0) {
                    ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{strRayksgxt}, i3, strRayksgxt5, sb2);
                } else {
                    String string3 = sb2.toString();
                    cdhnwfbx.ivramyku(string3, "toString()");
                    kotlin.text.ihpsofjb.rayksgxt(sb2);
                    ivdykwfb.cmnpsoju.rcmdsgjl(new Object[]{string3, strRayksgxt}, 2, strRayksgxt6, sb2);
                }
                i6 = i7;
                i3 = i3;
            }
            i = i3;
            string = sb2.toString();
            cdhnwfbx.ivramyku(string, "StringBuilder().apply(builderAction).toString()");
        }
        sRRoomAnimFragment.cmdkheqj = (sRRoomAnimFragment.cmdkheqj + 1) % sRRoomAnimFragment.rmdnweqx;
        if (arrayList.size() <= sRRoomAnimFragment.cmdkheqj) {
            LinearLayout linearLayoutInflate = sRRoomAnimFragment.getLayoutInflater().inflate(R.layout.view_sr_gift_repeat, (ViewGroup) null, false);
            int i8 = R.id.bar_gift_view_repeat;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bar_gift_view_repeat, linearLayoutInflate) != null) {
                i8 = R.id.clGiftNumber;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clGiftNumber, linearLayoutInflate) != null) {
                    i8 = R.id.cl_gift_view_repeat;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_gift_view_repeat, linearLayoutInflate) != null) {
                        i8 = R.id.iv_avatar;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar, linearLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i8 = R.id.iv_bg;
                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bg, linearLayoutInflate);
                            if (imageViewIcdkqoxt2 != null) {
                                i8 = R.id.iv_gift_view_repeat_icon;
                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gift_view_repeat_icon, linearLayoutInflate);
                                if (imageViewIcdkqoxt3 != null) {
                                    i8 = R.id.ivGoldIcon;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivGoldIcon, linearLayoutInflate) != null) {
                                        i8 = R.id.ivNumberIcon;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivNumberIcon, linearLayoutInflate) != null) {
                                            i8 = R.id.llReward;
                                            LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llReward, linearLayoutInflate);
                                            if (linearLayoutIcdkqoxt != null) {
                                                i8 = R.id.tv_gift_view_repeat_count;
                                                GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_view_repeat_count, linearLayoutInflate);
                                                if (gradientTextViewIcdkqoxt != null) {
                                                    i8 = R.id.tv_gift_view_repeat_name;
                                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_view_repeat_name, linearLayoutInflate);
                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                        i8 = R.id.tv_gift_view_repeat_nickname;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_view_repeat_nickname, linearLayoutInflate);
                                                        if (textViewIcdkqoxt != null) {
                                                            i8 = R.id.tv_gift_week_star;
                                                            MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_week_star, linearLayoutInflate);
                                                            if (marqueeTextViewIcdkqoxt2 != null) {
                                                                i8 = R.id.tvRewardType;
                                                                IconNumberTextView iconNumberTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvRewardType, linearLayoutInflate);
                                                                if (iconNumberTextViewIcdkqoxt != null) {
                                                                    LinearLayout linearLayout3 = linearLayoutInflate;
                                                                    arrayList.add(new ivaynext(linearLayout3, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, linearLayoutIcdkqoxt, gradientTextViewIcdkqoxt, marqueeTextViewIcdkqoxt, textViewIcdkqoxt, marqueeTextViewIcdkqoxt2, iconNumberTextViewIcdkqoxt));
                                                                    ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).rayksgxt.addView(linearLayout3);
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
            throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i8)));
        }
        Object obj3 = arrayList.get(sRRoomAnimFragment.cmdkheqj);
        cdhnwfbx.ivramyku(obj3, "giftCommonAnimForViewList[currencyGiftAnim]");
        final ivaynext ivaynextVar2 = (ivaynext) obj3;
        Integer numIrdyhqob4 = ivramykuVar.irdyhqob();
        ivaynextVar2.ameqpsol.setImageLevel(Math.max(numIrdyhqob4 != null ? numIrdyhqob4.intValue() : 0, i));
        float f = 32;
        myweqsfj.cmdkheqj(ivaynextVar2.cmnpsoju, StringExtKt.vrmdykex(ivramykuVar.vryhnwqf()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ivaynextVar2.vrmdykex.setText(ivramykuVar.cdhnwfbx());
        MarqueeTextView marqueeTextView = ivaynextVar2.irdyhqob;
        hnqsgjbt.adhwqgfj(marqueeTextView, ivramykuVar.rkepsjbu() || ivramykuVar.rmkwqpsb());
        if (ivramykuVar.rkepsjbu()) {
            marqueeTextView.setText(ivramykuVar.icdkqoxt());
        } else if (ivramykuVar.rmkwqpsb()) {
            marqueeTextView.setText(ivramykuVar.adhwqgfj());
        }
        String strRmykpgbt = ivramykuVar.rmykpgbt();
        LinearLayout linearLayout4 = ivaynextVar2.ivramyku;
        if (strRmykpgbt == null || !ivramykuVar.ivhgbltu() || cdhnwfbx.vmkneqpo(ivramykuVar.rmykpgbt(), "0")) {
            hnqsgjbt.adhwqgfj(linearLayout4, false);
        } else {
            hnqsgjbt.adhwqgfj(linearLayout4, true);
            ivaynextVar2.cmdkheqj.setIconText(ivramykuVar.ihpsofjb());
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(new Animator[]{ObjectAnimator.ofFloat(linearLayout4, "scaleX", new float[]{1.0f, 1.3f, 1.0f}), ObjectAnimator.ofFloat(linearLayout4, "scaleY", new float[]{1.0f, 1.3f, 1.0f})});
            animatorSet.setDuration(400L);
            animatorSet.start();
        }
        ivaynextVar2.ikhwpfjl.setText(string);
        iamhqsgx iamhqsgxVar2 = ((rweobxtu) ivramykuVar).vmkneqpo;
        String strAmeqpsol = iamhqsgxVar2 != null ? iamhqsgxVar2.ameqpsol() : null;
        ImageView imageView = ivaynextVar2.rayksgxt;
        if (strAmeqpsol != null) {
            myweqsfj.rmykpgbt(imageView, StringExtKt.vrmdykex(strAmeqpsol), iramdesf.vmkneqpo(25), iramdesf.vmkneqpo(36), 0);
        } else {
            myweqsfj.ikhwpfjl(imageView, 0);
        }
        ivaynextVar2.adhwqgfj.setText(String.format(StringExtKt.rayksgxt(R.string.text_x_format), Arrays.copyOf(new Object[]{ivramykuVar.irdyhqob()}, 1)));
        LinearLayout linearLayout5 = ivaynextVar2.vmkneqpo;
        if (linearLayout5.getParent() instanceof ViewGroup) {
            hnqsgjbt.adhwqgfj(linearLayout5, false);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (cdhnwfbx.vmkneqpo(ivramykuVar.ircmdwst(), ((ivaynext) it.next()).vmkneqpo.getTag(i4))) {
                hnqsgjbt.adhwqgfj(linearLayout5, true);
            }
        }
        linearLayout5.setTag(i4, ivramykuVar.ircmdwst());
        hnqsgjbt.adhwqgfj(linearLayout5, true);
        Object tag = linearLayout5.getTag(sRRoomAnimFragment.ihpsofjb);
        if ((tag == null ? true : tag instanceof io.reactivex.disposables.cmnpsoju) && (cmnpsojuVar = (io.reactivex.disposables.cmnpsoju) tag) != null) {
            cmnpsojuVar.dispose();
        }
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = rmdnweqx.timer(2L, TimeUnit.SECONDS).observeOn(ivrcdeqf.vmkneqpo.vmkneqpo()).doOnSubscribe(new ameqpsol(7, new rmykpgbt<io.reactivex.disposables.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment$playGiftByIn$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmnpsoju cmnpsojuVar2) {
                ivaynext ivaynextVar3 = ivaynextVar2;
                SRRoomAnimFragment sRRoomAnimFragment2 = sRRoomAnimFragment;
                ivaynextVar3.vmkneqpo.setTag(sRRoomAnimFragment2.ihpsofjb, cmnpsojuVar2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        })).subscribe((ikhwpfjl<? super Long>) new ameqpsol(8, new rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment$playGiftByIn$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                LinearLayout linearLayout6 = ivaynextVar2.vmkneqpo;
                cdhnwfbx.ivramyku(linearLayout6, "giftBinding.root");
                hnqsgjbt.adhwqgfj(linearLayout6, false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "private fun playGiftByIn…ompositeDisposable)\n    }");
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, sRRoomAnimFragment.ircdkpjt().rayksgxt);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_room_anim, (ViewGroup) null, false);
        int i = R.id.flBottomBarGift;
        SRComboHitSendGiftView sRComboHitSendGiftViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flBottomBarGift, constraintLayoutInflate);
        if (sRComboHitSendGiftViewIcdkqoxt != null) {
            i = R.id.glFragmentAnimForInRoom;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.glFragmentAnimForInRoom, constraintLayoutInflate) != null) {
                i = R.id.hitGiftGoldBalanceView;
                SRHitGiftGoldBalanceView sRHitGiftGoldBalanceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.hitGiftGoldBalanceView, constraintLayoutInflate);
                if (sRHitGiftGoldBalanceViewIcdkqoxt != null) {
                    i = R.id.llFragmentAnimForGift;
                    LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llFragmentAnimForGift, constraintLayoutInflate);
                    if (linearLayoutIcdkqoxt != null) {
                        i = R.id.llFragmentAnimForGiftRepeat;
                        LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llFragmentAnimForGiftRepeat, constraintLayoutInflate);
                        if (linearLayoutIcdkqoxt2 != null) {
                            i = R.id.resourcePlayView;
                            RoomFullScreenAnimView roomFullScreenAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.resourcePlayView, constraintLayoutInflate);
                            if (roomFullScreenAnimViewIcdkqoxt != null) {
                                i = R.id.sbvTitleBar;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbvTitleBar, constraintLayoutInflate) != null) {
                                    i = R.id.sendGiftFromOneToOneView;
                                    ShowRoomSendGiftTrajectoryTextureView showRoomSendGiftTrajectoryTextureViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sendGiftFromOneToOneView, constraintLayoutInflate);
                                    if (showRoomSendGiftTrajectoryTextureViewIcdkqoxt != null) {
                                        return new iadpbltu(constraintLayoutInflate, sRComboHitSendGiftViewIcdkqoxt, sRHitGiftGoldBalanceViewIcdkqoxt, linearLayoutIcdkqoxt, linearLayoutIcdkqoxt2, roomFullScreenAnimViewIcdkqoxt, showRoomSendGiftTrajectoryTextureViewIcdkqoxt);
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
    public final Class<SRRoomAnimViewModel> irmysgfb() {
        return SRRoomAnimViewModel.class;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() throws RuntimeException {
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.vrmdykex;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
        this.vrmdykex = null;
        vradeblt();
        super.onDestroyView();
        idynwqps();
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().cdhnwfbx.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                yhpfjbxt.vmkneqpo vmkneqpoVar;
                boolean zBooleanValue = bool.booleanValue();
                SRRoomAnimFragment sRRoomAnimFragment = SRRoomAnimFragment.this;
                if (zBooleanValue) {
                    SRComboHitSendGiftView sRComboHitSendGiftView = ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).cmnpsoju;
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    String id = userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null;
                    sRComboHitSendGiftView.vrmdykex = id + System.currentTimeMillis();
                    SVGAImageView2 sVGAImageView2 = sRComboHitSendGiftView.adhwqgfj;
                    if (sVGAImageView2 != null) {
                        hnqsgjbt.adhwqgfj(sVGAImageView2, true);
                    }
                    View view = sRComboHitSendGiftView.ikhwpfjl;
                    if (view != null) {
                        hnqsgjbt.adhwqgfj(view, true);
                    }
                    sRComboHitSendGiftView.ivramyku = 1;
                    SVGAImageView2 sVGAImageView3 = sRComboHitSendGiftView.adhwqgfj;
                    if (sVGAImageView3 != null) {
                        sVGAImageView3.adhwqgfj(24);
                    }
                    SRComboHitSendGiftView.vmkneqpo vmkneqpoVar2 = sRComboHitSendGiftView.irdyhqob;
                    vmkneqpoVar2.removeCallbacksAndMessages((Object) null);
                    vmkneqpoVar2.sendEmptyMessageDelayed(vmkneqpoVar2.vmkneqpo, vmkneqpoVar2.cmnpsoju - 1000);
                    String str = sRComboHitSendGiftView.vrmdykex;
                    if (str != null && (vmkneqpoVar = sRComboHitSendGiftView.rayksgxt) != null) {
                        vmkneqpoVar.vmkneqpo(str);
                    }
                    ryheqgbt.ikhwpfjl ikhwpfjlVar = sRRoomAnimFragment.ircdkpjt().rachnptu;
                    String strVmkneqpo = ikhwpfjlVar != null ? ikhwpfjlVar.vmkneqpo() : null;
                    if (cdhnwfbx.vmkneqpo(strVmkneqpo, "BACKPACK") || cdhnwfbx.vmkneqpo(strVmkneqpo, "TIMEBACKPACK")) {
                        ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).ameqpsol.ameqpsol();
                    } else {
                        SRHitGiftGoldBalanceView sRHitGiftGoldBalanceView = ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).ameqpsol;
                        sRHitGiftGoldBalanceView.animate().cancel();
                        sRHitGiftGoldBalanceView.vrmdykex = false;
                        if (sRHitGiftGoldBalanceView.getVisibility() != 0) {
                            sRHitGiftGoldBalanceView.setVisibility(0);
                            sRHitGiftGoldBalanceView.post(new com.showroom.widgets.rayksgxt(sRHitGiftGoldBalanceView, 2));
                            ViewGroup parent = sRHitGiftGoldBalanceView.getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? parent : null;
                            if (viewGroup == null || viewGroup.getWidth() <= 0 || sRHitGiftGoldBalanceView.getWidth() <= 0) {
                                ivcdeofx ivcdeofxVar = sRHitGiftGoldBalanceView.rayksgxt;
                                ivcdeofxVar.cmnpsoju.setAlpha(0.0f);
                                ConstraintLayout constraintLayout = ivcdeofxVar.cmnpsoju;
                                constraintLayout.setScaleX(0.8f);
                                constraintLayout.setScaleY(0.8f);
                                constraintLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new OvershootInterpolator()).start();
                            } else {
                                float width = (((float) sRHitGiftGoldBalanceView.getWidth()) / 2.0f) + sRHitGiftGoldBalanceView.getX() < ((float) viewGroup.getWidth()) / 2.0f ? -sRHitGiftGoldBalanceView.getWidth() : viewGroup.getWidth();
                                float x = sRHitGiftGoldBalanceView.getX();
                                sRHitGiftGoldBalanceView.setX(width);
                                sRHitGiftGoldBalanceView.setAlpha(0.0f);
                                sRHitGiftGoldBalanceView.animate().x(x).alpha(1.0f).setDuration(300L).setInterpolator(new OvershootInterpolator(0.8f)).start();
                            }
                        }
                        ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).ameqpsol.post(new com.showroom.ui.fragment.anim.vmkneqpo(sRRoomAnimFragment, 1));
                    }
                } else {
                    ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).ameqpsol.ameqpsol();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.2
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
                    SRHitGiftGoldBalanceView sRHitGiftGoldBalanceView = ((iadpbltu) SRRoomAnimFragment.this.vrahqpbl()).ameqpsol;
                    int i = SRHitGiftGoldBalanceView.imynwpfb;
                    Long lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(kotlin.text.rachnptu.cdhnwfbx(str2, ",", ""));
                    NumberFormat numberFormat = sRHitGiftGoldBalanceView.rmkwqpsb;
                    String str3 = lIrdyhqob != null ? numberFormat.format(lIrdyhqob.longValue()) : null;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    if (!str2.equals(sRHitGiftGoldBalanceView.ivramyku) || sRHitGiftGoldBalanceView.rmdnweqx < 0) {
                        String str4 = sRHitGiftGoldBalanceView.ivramyku;
                        sRHitGiftGoldBalanceView.ivramyku = str2;
                        int visibility = sRHitGiftGoldBalanceView.getVisibility();
                        ivcdeofx ivcdeofxVar = sRHitGiftGoldBalanceView.rayksgxt;
                        if (visibility != 0 || sRHitGiftGoldBalanceView.vrmdykex || cdhnwfbx.vmkneqpo(str4, "0") || str4.length() <= 0) {
                            AnimatorSet animatorSet = sRHitGiftGoldBalanceView.adhwqgfj;
                            if (animatorSet != null) {
                                animatorSet.removeAllListeners();
                            }
                            AnimatorSet animatorSet2 = sRHitGiftGoldBalanceView.adhwqgfj;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                            }
                            sRHitGiftGoldBalanceView.irdyhqob(str2, false);
                            ivcdeofxVar.adhwqgfj.setText(str2);
                            sRHitGiftGoldBalanceView.rayksgxt(str2);
                        } else {
                            String string = ivcdeofxVar.adhwqgfj.getText().toString();
                            if (string.length() != 0) {
                                r5 = str4;
                                r5 = string;
                            }
                            r5 = str4;
                            float scaleX = ivcdeofxVar.rayksgxt.getScaleX();
                            AnimatorSet animatorSet3 = sRHitGiftGoldBalanceView.adhwqgfj;
                            if (animatorSet3 != null) {
                                animatorSet3.removeAllListeners();
                            }
                            AnimatorSet animatorSet4 = sRHitGiftGoldBalanceView.adhwqgfj;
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
                            sRHitGiftGoldBalanceView.irdyhqob(str5.length() > str6.length() ? str5 : str6, false);
                            sRHitGiftGoldBalanceView.rayksgxt(r5);
                            Ref$LongRef ref$LongRef = new Ref$LongRef();
                            ref$LongRef.rayksgxt = jLongValue;
                            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            ref$ObjectRef.rayksgxt = r5;
                            Animator animatorOfFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
                            animatorOfFloat.setDuration(300L);
                            animatorOfFloat.addUpdateListener(new com.showroom.widgets.ivramyku(scaleX, sRHitGiftGoldBalanceView, jLongValue, j, ref$BooleanRef, ref$LongRef, str5, jLongValue2, str6, ref$ObjectRef, 0));
                            AnimatorSet animatorSet5 = new AnimatorSet();
                            animatorSet5.playTogether(new Animator[]{animatorOfFloat});
                            animatorSet5.setInterpolator(new AccelerateDecelerateInterpolator());
                            animatorSet5.addListener(new adhwqgfj(sRHitGiftGoldBalanceView, ref$ObjectRef, str6));
                            animatorSet5.start();
                            sRHitGiftGoldBalanceView.adhwqgfj = animatorSet5;
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    SRRoomAnimFragment sRRoomAnimFragment = SRRoomAnimFragment.this;
                    if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                        FragmentManager childFragmentManager = sRRoomAnimFragment.getChildFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager2 = sRRoomAnimFragment.getChildFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vryhnwqf.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<HitGiftSendAnimBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.4
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HitGiftSendAnimBean hitGiftSendAnimBean) {
                HitGiftSendAnimBean hitGiftSendAnimBean2 = hitGiftSendAnimBean;
                if (hitGiftSendAnimBean2 != null) {
                    int[] iArr = com.showroom.utils.vmkneqpo.vmkneqpo;
                    com.showroom.utils.vmkneqpo.vmkneqpo(hitGiftSendAnimBean2.getGiftUrl(), hitGiftSendAnimBean2.getEndLocations(), ((iadpbltu) SRRoomAnimFragment.this.vrahqpbl()).ikhwpfjl, hitGiftSendAnimBean2.getStartLocation());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmdnweqx.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<com.showroom.services.dispatcher.base.vmkneqpo<?>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.5
            @Override // irckwqgf.rmykpgbt
            public final /* bridge */ /* synthetic */ kotlin.cdhnwfbx invoke(com.showroom.services.dispatcher.base.vmkneqpo<?> vmkneqpoVar) {
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrdkhpbx.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<SRCelebrationFullScreenAnimAttachment.Data, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.6
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCelebrationFullScreenAnimAttachment.Data data) {
                String effectUrl;
                SRCelebrationFullScreenAnimAttachment.Data data2 = data;
                if (data2 != null && (effectUrl = data2.getEffectUrl()) != null && !kotlin.text.rachnptu.rmykpgbt(effectUrl)) {
                    ((iadpbltu) SRRoomAnimFragment.this.vrahqpbl()).adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(effectUrl, AnimTypeEnum.irdyhqob, (PlayAnimType) null, new CelebrationFullScreenAnimFetchResource(data2), 4, (kotlin.jvm.internal.rmykpgbt) null));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ihpsofjb.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<EnterRoomRidesBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.7
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0051  */
            /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
            /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(EnterRoomRidesBean enterRoomRidesBean) throws NullPointerException {
                SRCommonRoomViewer.ViewerCarBean userCar;
                String strAmeqpsol;
                String strCmnpsoju;
                EnterRoomRidesBean enterRoomRidesBean2 = enterRoomRidesBean;
                if (enterRoomRidesBean2 != null) {
                    CpCarBean cpInfo = enterRoomRidesBean2.getCpInfo();
                    PlayAnimType playAnimType = PlayAnimType.ikhwpfjl;
                    SRRoomAnimFragment sRRoomAnimFragment = SRRoomAnimFragment.this;
                    if (cpInfo != null) {
                        CpCarBean cpInfo2 = enterRoomRidesBean2.getCpInfo();
                        if ((cpInfo2 != null ? cpInfo2.cmnpsoju() : null) != null) {
                            CpCarBean cpInfo3 = enterRoomRidesBean2.getCpInfo();
                            if (cpInfo3 != null && (strCmnpsoju = cpInfo3.cmnpsoju()) != null) {
                                iadpbltu iadpbltuVar = (iadpbltu) sRRoomAnimFragment.vrahqpbl();
                                AnimTypeEnum animTypeEnum = AnimTypeEnum.irdyhqob;
                                CpCarBean cpInfo4 = enterRoomRidesBean2.getCpInfo();
                                cdhnwfbx.ameqpsol(cpInfo4);
                                FragmentActivity fragmentActivityRequireActivity = sRRoomAnimFragment.requireActivity();
                                cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                                iadpbltuVar.adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strCmnpsoju, animTypeEnum, playAnimType, new ivradqsx.vmkneqpo(cpInfo4, fragmentActivityRequireActivity)));
                            }
                        } else if (enterRoomRidesBean2.getUserCar() == null) {
                            userCar = enterRoomRidesBean2.getUserCar();
                            if (userCar != null) {
                                iadpbltu iadpbltuVar2 = (iadpbltu) sRRoomAnimFragment.vrahqpbl();
                                AnimTypeEnum.vmkneqpo vmkneqpoVar = AnimTypeEnum.adhwqgfj;
                                String strCmnpsoju2 = enterRoomRidesBean2.getUserCar().cmnpsoju();
                                vmkneqpoVar.getClass();
                                iadpbltuVar2.adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strAmeqpsol, AnimTypeEnum.vmkneqpo.vmkneqpo(strCmnpsoju2), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                            }
                        } else {
                            userCar = enterRoomRidesBean2.getUserCar();
                            if (userCar != null) {
                                iadpbltu iadpbltuVar3 = (iadpbltu) sRRoomAnimFragment.vrahqpbl();
                                AnimTypeEnum.vmkneqpo vmkneqpoVar2 = AnimTypeEnum.adhwqgfj;
                                String strCmnpsoju3 = enterRoomRidesBean2.getUserCar().cmnpsoju();
                                vmkneqpoVar2.getClass();
                                iadpbltuVar3.adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strAmeqpsol, AnimTypeEnum.vmkneqpo.vmkneqpo(strCmnpsoju3), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                            }
                        }
                    } else if (enterRoomRidesBean2.getUserCar() == null && cdhnwfbx.vmkneqpo(enterRoomRidesBean2.getUserCar().vmkneqpo(), Boolean.TRUE)) {
                        String strAmeqpsol2 = enterRoomRidesBean2.getUserCar().ameqpsol();
                        if (strAmeqpsol2 != null) {
                            iadpbltu iadpbltuVar4 = (iadpbltu) sRRoomAnimFragment.vrahqpbl();
                            AnimTypeEnum.vmkneqpo vmkneqpoVar3 = AnimTypeEnum.adhwqgfj;
                            String strCmnpsoju4 = enterRoomRidesBean2.getUserCar().cmnpsoju();
                            vmkneqpoVar3.getClass();
                            AnimTypeEnum animTypeEnumVmkneqpo = AnimTypeEnum.vmkneqpo.vmkneqpo(strCmnpsoju4);
                            String avatar = enterRoomRidesBean2.getAvatar();
                            String nick = enterRoomRidesBean2.getNick();
                            FragmentActivity fragmentActivityRequireActivity2 = sRRoomAnimFragment.requireActivity();
                            cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
                            iadpbltuVar4.adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strAmeqpsol2, animTypeEnumVmkneqpo, playAnimType, new ivradqsx.cmnpsoju(avatar, nick, fragmentActivityRequireActivity2)));
                        }
                    } else {
                        userCar = enterRoomRidesBean2.getUserCar();
                        if (userCar != null && (strAmeqpsol = userCar.ameqpsol()) != null) {
                            iadpbltu iadpbltuVar5 = (iadpbltu) sRRoomAnimFragment.vrahqpbl();
                            AnimTypeEnum.vmkneqpo vmkneqpoVar4 = AnimTypeEnum.adhwqgfj;
                            String strCmnpsoju5 = enterRoomRidesBean2.getUserCar().cmnpsoju();
                            vmkneqpoVar4.getClass();
                            iadpbltuVar5.adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strAmeqpsol, AnimTypeEnum.vmkneqpo.vmkneqpo(strCmnpsoju5), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cmdkheqj.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<com.showroom.services.dispatcher.base.vmkneqpo<?>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.8
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.showroom.services.dispatcher.base.vmkneqpo<?> vmkneqpoVar) throws NullPointerException {
                ivramyku data;
                Integer numIrdyhqob;
                iamhqsgx iamhqsgxVar;
                iamhqsgx iamhqsgxVar2;
                com.showroom.services.dispatcher.base.vmkneqpo<?> vmkneqpoVar2 = vmkneqpoVar;
                if (vmkneqpoVar2 != null) {
                    boolean z = vmkneqpoVar2 instanceof SendGiftAttachment;
                    SRRoomAnimFragment sRRoomAnimFragment = SRRoomAnimFragment.this;
                    if (z) {
                        ivramyku data2 = ((SendGiftAttachment) vmkneqpoVar2).getData();
                        if (data2 != null) {
                            SRRoomAnimFragment.dyhsfjxt(sRRoomAnimFragment, data2);
                            SRRoomAnimFragment.iamdjlxu(sRRoomAnimFragment, data2);
                        }
                    } else if (vmkneqpoVar2 instanceof SendGiftRoomAttachment) {
                        ivramyku data3 = ((SendGiftRoomAttachment) vmkneqpoVar2).getData();
                        if (data3 != null) {
                            SRRoomAnimFragment.dyhsfjxt(sRRoomAnimFragment, data3);
                            SRRoomAnimFragment.iamdjlxu(sRRoomAnimFragment, data3);
                        }
                    } else if (vmkneqpoVar2 instanceof SendGiftAllRoomAttachment) {
                        MyShowRoomConfigBean myShowRoomConfigBean = (MyShowRoomConfigBean) sRRoomAnimFragment.ircdkpjt().icdkqoxt.rayksgxt();
                        int iIntValue = 0;
                        if (myShowRoomConfigBean != null && myShowRoomConfigBean.getCanShowGiftsAnima()) {
                            SendGiftAllRoomAttachment sendGiftAllRoomAttachment = (SendGiftAllRoomAttachment) vmkneqpoVar2;
                            ivramyku data4 = sendGiftAllRoomAttachment.getData();
                            String strVrdkhpbx = data4 != null ? data4.vrdkhpbx() : null;
                            SRCommonRoomInfoBean sRCommonRoomInfoBean = sRRoomAnimFragment.ircdkpjt().vrmdykex;
                            if (kotlin.text.rachnptu.rmdnweqx(strVrdkhpbx, sRCommonRoomInfoBean != null ? sRCommonRoomInfoBean.getId() : null, false)) {
                                ivramyku data5 = sendGiftAllRoomAttachment.getData();
                                String strVmkneqpo = (data5 == null || (iamhqsgxVar2 = ((rweobxtu) data5).vmkneqpo) == null) ? null : iamhqsgxVar2.vmkneqpo();
                                ivramyku data6 = sendGiftAllRoomAttachment.getData();
                                Integer numCmnpsoju = (data6 == null || (iamhqsgxVar = ((rweobxtu) data6).vmkneqpo) == null) ? null : iamhqsgxVar.cmnpsoju();
                                if (strVmkneqpo != null && numCmnpsoju != null) {
                                    AnimTypeEnum.adhwqgfj.getClass();
                                    boolean zEquals = AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju).ivramyku.equals("svga");
                                    PlayAnimType playAnimType = PlayAnimType.ivramyku;
                                    if (zEquals) {
                                        ivramyku data7 = sendGiftAllRoomAttachment.getData();
                                        if (data7 != null && (numIrdyhqob = data7.irdyhqob()) != null) {
                                            iIntValue = numIrdyhqob.intValue();
                                        }
                                        if (iIntValue == 1) {
                                            ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strVmkneqpo, AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                                        }
                                    } else if (AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju).ivramyku.equals("mp4")) {
                                        ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).adhwqgfj.cmnpsoju(new com.example.common.widget.playresource.cmnpsoju(strVmkneqpo, AnimTypeEnum.vmkneqpo.cmnpsoju(numCmnpsoju), playAnimType, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
                                    }
                                }
                            }
                        }
                        SendGiftAllRoomAttachment sendGiftAllRoomAttachment2 = (SendGiftAllRoomAttachment) vmkneqpoVar2;
                        ivramyku data8 = sendGiftAllRoomAttachment2.getData();
                        if ((data8 != null ? data8.vrdkhpbx() : null) != null) {
                            ivramyku data9 = sendGiftAllRoomAttachment2.getData();
                            String strVrdkhpbx2 = data9 != null ? data9.vrdkhpbx() : null;
                            SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRRoomAnimFragment.ircdkpjt().vrmdykex;
                            if (cdhnwfbx.vmkneqpo(strVrdkhpbx2, sRCommonRoomInfoBean2 != null ? sRCommonRoomInfoBean2.getId() : null) && (data = sendGiftAllRoomAttachment2.getData()) != null) {
                                SRRoomAnimFragment.iamdjlxu(sRRoomAnimFragment, data);
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().icdkqoxt.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<MyShowRoomConfigBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRRoomAnimFragment.setLiveDataObserve.9
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MyShowRoomConfigBean myShowRoomConfigBean) {
                MyShowRoomConfigBean myShowRoomConfigBean2 = myShowRoomConfigBean;
                SRRoomAnimFragment sRRoomAnimFragment = SRRoomAnimFragment.this;
                if (myShowRoomConfigBean2 != null && !myShowRoomConfigBean2.getCanShowGiftsAnima()) {
                    iadpbltu iadpbltuVar = (iadpbltu) sRRoomAnimFragment.vrahqpbl();
                    iadpbltuVar.adhwqgfj.cdhnwfbx.adhwqgfj(PlayAnimType.ivramyku);
                    ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).adhwqgfj.cdhnwfbx.vmkneqpo();
                }
                if (myShowRoomConfigBean2 != null && !myShowRoomConfigBean2.getCanShowRidesAnima()) {
                    iadpbltu iadpbltuVar2 = (iadpbltu) sRRoomAnimFragment.vrahqpbl();
                    iadpbltuVar2.adhwqgfj.cdhnwfbx.adhwqgfj(PlayAnimType.ikhwpfjl);
                    ((iadpbltu) sRRoomAnimFragment.vrahqpbl()).adhwqgfj.cdhnwfbx.vmkneqpo();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        SRHitGiftGoldBalanceView sRHitGiftGoldBalanceView = ((iadpbltu) vrahqpbl()).ameqpsol;
        sRHitGiftGoldBalanceView.animate().cancel();
        ivcdeofx ivcdeofxVar = sRHitGiftGoldBalanceView.rayksgxt;
        ivcdeofxVar.cmnpsoju.animate().cancel();
        AnimatorSet animatorSet = sRHitGiftGoldBalanceView.adhwqgfj;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = sRHitGiftGoldBalanceView.adhwqgfj;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        sRHitGiftGoldBalanceView.setVisibility(8);
        sRHitGiftGoldBalanceView.vrmdykex = false;
        sRHitGiftGoldBalanceView.cmnpsoju();
        mdhnqpfx.ameqpsol.ikhwpfjl("sr_hit_gift_gold_balance_position_x");
        mdhnqpfx.ameqpsol.ikhwpfjl("sr_hit_gift_gold_balance_position_y");
        sRHitGiftGoldBalanceView.ivramyku = "0";
        ivcdeofxVar.adhwqgfj.setText("0");
        SRHitGiftGoldBalanceView.EdgeSide edgeSide = SRHitGiftGoldBalanceView.EdgeSide.adhwqgfj;
        sRHitGiftGoldBalanceView.akwqpsfx = edgeSide;
        sRHitGiftGoldBalanceView.vrmdykex(edgeSide);
        sRHitGiftGoldBalanceView.irdyhqob("0", false);
        sRHitGiftGoldBalanceView.rayksgxt("0");
        int childCount = ((iadpbltu) vrahqpbl()).rayksgxt.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ((iadpbltu) vrahqpbl()).rayksgxt.getChildAt(i);
            cdhnwfbx.ivramyku(childAt, "mBinding.llFragmentAnimForGift.getChildAt(index)");
            hnqsgjbt.adhwqgfj(childAt, false);
        }
        vradeblt();
        ((iadpbltu) vrahqpbl()).adhwqgfj.cdhnwfbx.vmkneqpo();
        for (ivaynext ivaynextVar : this.rmykpgbt) {
            myweqsfj.cmnpsoju(ivaynextVar.cmnpsoju);
            myweqsfj.cmnpsoju(ivaynextVar.rayksgxt);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        iadpbltu iadpbltuVar = (iadpbltu) vrahqpbl();
        iadpbltuVar.cmnpsoju.setListener(new vmkneqpo());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        iadpbltu iadpbltuVar = (iadpbltu) vrahqpbl();
        iadpbltuVar.cmnpsoju.post(new com.showroom.ui.fragment.anim.vmkneqpo(this, 0));
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.vrmdykex;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
        this.vrmdykex = ircdkpjt().ikhwpfjl.cmnpsoju(new com.showroom.ui.dialog.ikhwpfjl(this, 5));
        iadpbltu iadpbltuVar2 = (iadpbltu) vrahqpbl();
        ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        final SRComboHitSendGiftView sRComboHitSendGiftView = iadpbltuVar2.cmnpsoju;
        Lifecycle lifecycle = viewLifecycleOwner.getLifecycle();
        sRComboHitSendGiftView.cmdkheqj = lifecycle;
        androidx.lifecycle.rachnptu rachnptuVar = new androidx.lifecycle.cdhnwfbx() { // from class: com.showroom.widgets.combo_hit_gift.SRComboHitSendGiftView$bindLifeCycle$1

            public /* synthetic */ class vmkneqpo {
                public static final /* synthetic */ int[] vmkneqpo;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    vmkneqpo = iArr;
                }
            }

            public final void onStateChanged(ircmdwst ircmdwstVar, Lifecycle.Event event) {
                Lifecycle lifecycle2;
                if (vmkneqpo.vmkneqpo[event.ordinal()] == 1) {
                    SRComboHitSendGiftView sRComboHitSendGiftView2 = sRComboHitSendGiftView;
                    if (sRComboHitSendGiftView2.rmykpgbt) {
                        return;
                    }
                    sRComboHitSendGiftView2.rmykpgbt = true;
                    sRComboHitSendGiftView2.irdyhqob.removeCallbacksAndMessages((Object) null);
                    sRComboHitSendGiftView2.rayksgxt = null;
                    SRComboHitSendGiftView$bindLifeCycle$1 sRComboHitSendGiftView$bindLifeCycle$1 = sRComboHitSendGiftView2.rmdnweqx;
                    if (sRComboHitSendGiftView$bindLifeCycle$1 != null && (lifecycle2 = sRComboHitSendGiftView2.cmdkheqj) != null) {
                        lifecycle2.ameqpsol(sRComboHitSendGiftView$bindLifeCycle$1);
                    }
                    sRComboHitSendGiftView2.rmdnweqx = null;
                    sRComboHitSendGiftView2.cmdkheqj = null;
                }
            }
        };
        sRComboHitSendGiftView.rmdnweqx = rachnptuVar;
        if (lifecycle != null) {
            lifecycle.vmkneqpo(rachnptuVar);
        }
        iadpbltu iadpbltuVar3 = (iadpbltu) vrahqpbl();
        ircmdwst viewLifecycleOwner2 = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner2, "viewLifecycleOwner");
        RoomFullScreenAnimView roomFullScreenAnimView = iadpbltuVar3.adhwqgfj;
        roomFullScreenAnimView.vrdkhpbx = viewLifecycleOwner2;
        roomFullScreenAnimView.vryhnwqf = false;
        viewLifecycleOwner2.getLifecycle().vmkneqpo(new RoomFullScreenAnimView.bindLifeCycle.1(roomFullScreenAnimView));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vradeblt() {
        GiftBannerController giftBannerController = this.irdyhqob;
        if (giftBannerController != null) {
            giftBannerController.vmkneqpo = true;
            ArrayList<GiftBannerController.vmkneqpo> arrayList = giftBannerController.cmnpsoju;
            for (GiftBannerController.vmkneqpo vmkneqpoVar : arrayList) {
                GiftBannerController.vmkneqpo(vmkneqpoVar);
                icdyhqxu icdyhqxuVar = vmkneqpoVar.vmkneqpo;
                icdyhqxuVar.cmnpsoju.setAnimListener((rdyhnpjl.vmkneqpo) null);
                icdyhqxuVar.cmnpsoju.irdyhqob();
                icdyhqxuVar.rmdnweqx.irdyhqob();
            }
            arrayList.clear();
            giftBannerController.ameqpsol = -1;
        }
        this.irdyhqob = null;
        ((iadpbltu) vrahqpbl()).ivramyku.removeAllViews();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}