package com.showroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.vahqsobl;
import irckwqgf.rmykpgbt;
import kotlin.Pair;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRRoomGiftWeekFirstPeriodFragment extends BaseFragment<vahqsobl> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRRoomGiftWeekFirstPeriodFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRRoomGiftWeekFirstPeriodFragment$special$$inlined$activityViewModels$default$2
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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_gift_week_first_period, (ViewGroup) null, false);
        int i = R.id.cl_week_star_first_period_banner;
        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_week_star_first_period_banner, linearLayoutInflate);
        if (linearLayoutIcdkqoxt != null) {
            i = R.id.tv_week_star_first_period_text;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_week_star_first_period_text, linearLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.voiceroomImageview;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceroomImageview, linearLayoutInflate) != null) {
                    return new vahqsobl(linearLayoutInflate, linearLayoutIcdkqoxt, textViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRGiftViewModel) this.ikhwpfjl.getValue()).rmdnweqx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRRoomGiftWeekFirstPeriodFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair) {
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO;
                Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair2 = pair;
                if (pair2 != null && (giftDisplayVO = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) pair2.ivramyku) != null && giftDisplayVO.cmnpsoju() != null) {
                    SRRoomGiftWeekFirstPeriodFragment sRRoomGiftWeekFirstPeriodFragment = SRRoomGiftWeekFirstPeriodFragment.this;
                    sRRoomGiftWeekFirstPeriodFragment.vrahqpbl().ameqpsol.setText(sRRoomGiftWeekFirstPeriodFragment.getString(R.string.text_week_star_first_period_desc));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vahqsobl vahqsoblVarVrahqpbl = vrahqpbl();
        vahqsoblVarVrahqpbl.cmnpsoju.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 13));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}