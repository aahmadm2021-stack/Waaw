package com.showroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.widget.GradientMarqueeTextView;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.iykwgfbx;
import irckwqgf.rmykpgbt;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.cmnpsoju;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.vryhnwqf;

public final class SRGiftLuckFragment extends BaseFragment<iykwgfbx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftLuckFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftLuckFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_gift_luck, (ViewGroup) null, false);
        int i = R.id.bgLucky;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bgLucky, linearLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.iv_coin;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_coin, linearLayoutInflate) != null) {
                i = R.id.tv_amount;
                GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_amount, linearLayoutInflate);
                if (gradientMarqueeTextViewIcdkqoxt != null) {
                    i = R.id.tv_gift_luck;
                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_luck, linearLayoutInflate);
                    if (gradientMarqueeTextViewIcdkqoxt2 != null) {
                        return new iykwgfbx(linearLayoutInflate, constraintLayoutIcdkqoxt, gradientMarqueeTextViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRGiftViewModel) this.ikhwpfjl.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftLuckFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem> map) {
                BigInteger bigIntegerAdhwqgfj;
                Pair pair;
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem) map.get(R.string.text_gift_tab_lucky);
                if (voiceRoomGiftBeanItem != null) {
                    String strRayksgxt = voiceRoomGiftBeanItem.rayksgxt();
                    if (strRayksgxt == null || (bigIntegerAdhwqgfj = vryhnwqf.adhwqgfj(strRayksgxt)) == null) {
                        bigIntegerAdhwqgfj = BigInteger.ZERO;
                    }
                    if (bigIntegerAdhwqgfj.compareTo(new BigInteger("2500000")) < 0) {
                        pair = new Pair(R.mipmap.bg_gift_lucky_amount_1, rachnptu.adhwqgfj("#762D00", "#A16D45"));
                    } else {
                        pair = bigIntegerAdhwqgfj.compareTo(new BigInteger("25000000")) < 0 ? new Pair(R.mipmap.bg_gift_lucky_amount_2, rachnptu.adhwqgfj("#002776", "#397EBA")) : new Pair(R.mipmap.bg_gift_lucky_amount_3, rachnptu.adhwqgfj("#602600", "#BA6039"));
                    }
                    int iIntValue = ((Number) pair.rayksgxt).intValue();
                    List list = (List) pair.ivramyku;
                    SRGiftLuckFragment sRGiftLuckFragment = SRGiftLuckFragment.this;
                    sRGiftLuckFragment.vrahqpbl().cmnpsoju.setBackgroundResource(iIntValue);
                    sRGiftLuckFragment.vrahqpbl().ameqpsol.setText(NumberFormat.getIntegerInstance(Locale.US).format(bigIntegerAdhwqgfj));
                    sRGiftLuckFragment.vrahqpbl().rayksgxt.setGradientColor(list);
                    sRGiftLuckFragment.vrahqpbl().rayksgxt.setShowGradient(true);
                    sRGiftLuckFragment.vrahqpbl().rayksgxt.invalidate();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        iykwgfbx iykwgfbxVarVrahqpbl = vrahqpbl();
        iykwgfbxVarVrahqpbl.vmkneqpo.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 10));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().ameqpsol.setShowGradient(false);
        float dimension = getResources().getDimension(R.dimen.sw_2dp);
        iykwgfbx iykwgfbxVarVrahqpbl = vrahqpbl();
        iykwgfbxVarVrahqpbl.ameqpsol.setShadowLayer(dimension, 0.0f, dimension, Color.parseColor("#80602600"));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}