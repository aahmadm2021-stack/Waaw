package com.showroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.SpanUtil;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.ivknsgbu;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.vhneqgbt;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import java.util.Map;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRGiftDefaultFragment extends BaseFragment<vhneqgbt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftDefaultFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftDefaultFragment$special$$inlined$activityViewModels$default$2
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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_gift_default, (ViewGroup) null, false);
        int i = R.id.iv_gift;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gift, linearLayoutInflate) != null) {
            i = R.id.tv_gift_default;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_default, linearLayoutInflate);
            if (textViewIcdkqoxt != null) {
                return new vhneqgbt(linearLayoutInflate, textViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRGiftViewModel) this.ikhwpfjl.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftDefaultFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem> map) {
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem) map.get(R.string.text_gift_tab_normal);
                if (voiceRoomGiftBeanItem != null) {
                    ivknsgbu ivknsgbuVar = new ivknsgbu();
                    ivknsgbuVar.vmkneqpo.append(String.format(StringExtKt.rayksgxt(R.string.text_gift_banner_threshold), Arrays.copyOf(new Object[]{voiceRoomGiftBeanItem.vmkneqpo()}, 1)));
                    String strValueOf = String.valueOf(voiceRoomGiftBeanItem.vmkneqpo());
                    SRGiftDefaultFragment sRGiftDefaultFragment = SRGiftDefaultFragment.this;
                    Context context = sRGiftDefaultFragment.vrahqpbl().cmnpsoju.getContext();
                    cdhnwfbx.ivramyku(context, "mBinding.tvGiftDefault.context");
                    ivknsgbuVar.ivramyku(strValueOf, com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_fdcb0a, context), true, SpanUtil.Which.rayksgxt);
                    ivknsgbuVar.adhwqgfj(sRGiftDefaultFragment.vrahqpbl().cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}