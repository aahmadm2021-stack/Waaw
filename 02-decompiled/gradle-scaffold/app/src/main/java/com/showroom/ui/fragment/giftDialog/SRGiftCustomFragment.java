package com.showroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.SpanUtil;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.ivknsgbu;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.showroom.utils.ameqpsol;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.ivcywqou;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRGiftCustomFragment extends BaseFragment<ivcywqou> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftCustomFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftCustomFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_gift_custom, (ViewGroup) null, false);
        int i = R.id.iv_gift_cover;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gift_cover, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.svga_gift_cover_board;
            SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_gift_cover_board, constraintLayoutInflate);
            if (sVGAImageView2Icdkqoxt != null) {
                i = R.id.tv_gift_desc;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_desc, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tv_gift_user_name;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_user_name, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.view_bg;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_bg, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            return new ivcywqou(constraintLayoutInflate, imageViewIcdkqoxt, sVGAImageView2Icdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRGiftViewModel) this.ikhwpfjl.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftCustomFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem> map) {
                ArrayList arrayListCmnpsoju;
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO;
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem) map.get(R.string.text_gift_tab_custom);
                if (voiceRoomGiftBeanItem != null && (arrayListCmnpsoju = voiceRoomGiftBeanItem.cmnpsoju()) != null && (giftDisplayVO = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) kotlin.collections.neqsfblt.rmkwqpsb(arrayListCmnpsoju)) != null) {
                    SRGiftCustomFragment sRGiftCustomFragment = SRGiftCustomFragment.this;
                    ameqpsol.vmkneqpo(sRGiftCustomFragment.vrahqpbl().ameqpsol, "gift_custom_frame1.svga");
                    float f = 54;
                    myweqsfj.rmykpgbt(sRGiftCustomFragment.vrahqpbl().cmnpsoju, StringExtKt.vrmdykex(giftDisplayVO.rayksgxt()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                    String strAdhwqgfj = giftDisplayVO.adhwqgfj();
                    if (strAdhwqgfj == null) {
                        strAdhwqgfj = "";
                    }
                    CharSequence charSequenceVmkneqpo = giftDisplayVO.vmkneqpo();
                    CharSequence charSequence = charSequenceVmkneqpo != null ? charSequenceVmkneqpo : "";
                    sRGiftCustomFragment.vrahqpbl().ivramyku.setText(charSequence);
                    ivknsgbu ivknsgbuVar = new ivknsgbu();
                    ivknsgbuVar.vmkneqpo.append(String.format(StringExtKt.rayksgxt(R.string.text_gift_custom_title), Arrays.copyOf(new Object[]{charSequence, strAdhwqgfj}, 2)));
                    FragmentActivity fragmentActivityRequireActivity = sRGiftCustomFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                    int iVmkneqpo = com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_fa45ff, fragmentActivityRequireActivity);
                    SpanUtil.Which which = SpanUtil.Which.rayksgxt;
                    ivknsgbuVar.ivramyku(charSequence, iVmkneqpo, false, which);
                    FragmentActivity fragmentActivityRequireActivity2 = sRGiftCustomFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
                    ivknsgbuVar.ivramyku(strAdhwqgfj, com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_fa45ff, fragmentActivityRequireActivity2), false, which);
                    ivknsgbuVar.adhwqgfj(sRGiftCustomFragment.vrahqpbl().rayksgxt);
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