package com.voiceroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.widget.GradientMarqueeTextView;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel;
import dkwegfbl.vmkneqpo;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import kotlin.text.vryhnwqf;
import rykwsojt.myqpsjbl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGiftLuckFragment extends BaseFragment<myqpsjbl> {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);

    public static final class cmnpsoju implements rayksgxt<VoiceRoomGiftViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomGiftViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomGiftViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomGiftViewModel voiceRoomGiftViewModel = this.rayksgxt;
            if (voiceRoomGiftViewModel != null) {
                return voiceRoomGiftViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomGiftViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.VoiceRoomGiftLuckFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_gift_luck, (ViewGroup) null, false);
        int i = R.id.cl_lucky_amount;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_lucky_amount, linearLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.iv_coin;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_coin, linearLayoutInflate) != null) {
                i = R.id.tv_amount;
                GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_amount, linearLayoutInflate);
                if (gradientMarqueeTextViewIcdkqoxt != null) {
                    i = R.id.tv_gift_luck;
                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_luck, linearLayoutInflate);
                    if (gradientMarqueeTextViewIcdkqoxt2 != null) {
                        return new myqpsjbl(linearLayoutInflate, constraintLayoutIcdkqoxt, gradientMarqueeTextViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            ((VoiceRoomGiftViewModel) this.ikhwpfjl.getValue()).vrdkhpbx.rmykpgbt(this);
        } catch (Exception unused) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        ((VoiceRoomGiftViewModel) this.ikhwpfjl.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomGiftBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.VoiceRoomGiftLuckFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomGiftBean voiceRoomGiftBean) {
                Object next;
                BigInteger bigIntegerAdhwqgfj;
                Pair pair;
                String strRayksgxt;
                VoiceRoomGiftBean voiceRoomGiftBean2 = voiceRoomGiftBean;
                if (voiceRoomGiftBean2 != null) {
                    Iterator it = voiceRoomGiftBean2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!cdhnwfbx.vmkneqpo(((VoiceRoomGiftBean.VoiceRoomGiftBeanItem) next).ameqpsol(), "3"));
                    VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem) next;
                    if (voiceRoomGiftBeanItem == null || (strRayksgxt = voiceRoomGiftBeanItem.rayksgxt()) == null || (bigIntegerAdhwqgfj = vryhnwqf.adhwqgfj(strRayksgxt)) == null) {
                        bigIntegerAdhwqgfj = BigInteger.ZERO;
                    }
                    if (bigIntegerAdhwqgfj.compareTo(new BigInteger("2500000")) < 0) {
                        pair = new Pair(R.mipmap.bg_gift_lucky_amount_1, rachnptu.adhwqgfj("#762D00", "#A16D45"));
                    } else {
                        pair = bigIntegerAdhwqgfj.compareTo(new BigInteger("25000000")) < 0 ? new Pair(R.mipmap.bg_gift_lucky_amount_2, rachnptu.adhwqgfj("#002776", "#397EBA")) : new Pair(R.mipmap.bg_gift_lucky_amount_3, rachnptu.adhwqgfj("#602600", "#BA6039"));
                    }
                    int iIntValue = ((Number) pair.rayksgxt).intValue();
                    List list = (List) pair.ivramyku;
                    VoiceRoomGiftLuckFragment voiceRoomGiftLuckFragment = VoiceRoomGiftLuckFragment.this;
                    voiceRoomGiftLuckFragment.vrahqpbl().cmnpsoju.setBackgroundResource(iIntValue);
                    voiceRoomGiftLuckFragment.vrahqpbl().ameqpsol.setText(NumberFormat.getIntegerInstance(Locale.US).format(bigIntegerAdhwqgfj));
                    voiceRoomGiftLuckFragment.vrahqpbl().rayksgxt.setGradientColor(list);
                    voiceRoomGiftLuckFragment.vrahqpbl().rayksgxt.setShowGradient(true);
                    voiceRoomGiftLuckFragment.vrahqpbl().rayksgxt.invalidate();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        myqpsjbl myqpsjblVarVrahqpbl = vrahqpbl();
        myqpsjblVarVrahqpbl.cmnpsoju.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 2));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().ameqpsol.setShowGradient(false);
        float dimension = getResources().getDimension(R.dimen.sw_2dp);
        myqpsjbl myqpsjblVarVrahqpbl = vrahqpbl();
        myqpsjblVarVrahqpbl.ameqpsol.setShadowLayer(dimension, 0.0f, dimension, Color.parseColor("#80602600"));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}