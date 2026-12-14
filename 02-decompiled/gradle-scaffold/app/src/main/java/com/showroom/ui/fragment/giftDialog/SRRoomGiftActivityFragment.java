package com.showroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.irmneolu;
import irckwqgf.rmykpgbt;
import kotlin.Pair;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRRoomGiftActivityFragment extends BaseFragment<irmneolu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRRoomGiftActivityFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRRoomGiftActivityFragment$special$$inlined$activityViewModels$default$2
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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_gift_activity, (ViewGroup) null, false);
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_activity_gift_description, linearLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            return new irmneolu(linearLayoutInflate, imageViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(R.id.iv_activity_gift_description)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            ImageView imageView = vrahqpbl().cmnpsoju;
            cdhnwfbx.ivramyku(imageView, "mBinding.ivActivityGiftDescription");
            myweqsfj.cmnpsoju(imageView);
        } catch (Exception unused) {
        }
        try {
            vrahqpbl().cmnpsoju.setOnClickListener((View.OnClickListener) null);
        } catch (Exception unused2) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRGiftViewModel) this.ikhwpfjl.getValue()).rmdnweqx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRRoomGiftActivityFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair) {
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO;
                String strCmnpsoju;
                Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair2 = pair;
                if (pair2 != null && (giftDisplayVO = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) pair2.ivramyku) != null && (strCmnpsoju = giftDisplayVO.cmnpsoju()) != null && strCmnpsoju.length() != 0) {
                    myweqsfj.rmykpgbt(SRRoomGiftActivityFragment.this.vrahqpbl().cmnpsoju, giftDisplayVO.cmnpsoju(), iramdesf.vmkneqpo(210), iramdesf.vmkneqpo(41), 0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        irmneolu irmneoluVarVrahqpbl = vrahqpbl();
        irmneoluVarVrahqpbl.cmnpsoju.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 12));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}