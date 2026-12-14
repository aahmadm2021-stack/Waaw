package com.showroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.ivknsgbu;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.http.vmkneqpo;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.imynpbxt;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.adhwqgfj;
import rweobxtu.ameqpsol;

public final class SRGiftWeekFragment extends BaseFragment<imynpbxt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftWeekFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftWeekFragment$special$$inlined$activityViewModels$default$2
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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_gift_week, (ViewGroup) null, false);
        int i = R.id.voice_room_iv_month_avatar;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_month_avatar, linearLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.voice_room_tv_month_gift_context;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_month_gift_context, linearLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.voice_room_tv_month_gift_name;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_month_gift_name, linearLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.voice_room_tv_month_gift_nike;
                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_month_gift_nike, linearLayoutInflate);
                    if (marqueeTextViewIcdkqoxt != null) {
                        return new imynpbxt(linearLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRGiftViewModel) this.ikhwpfjl.getValue()).rmdnweqx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftWeekFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair) {
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO;
                Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair2 = pair;
                if (pair2 != null && (giftDisplayVO = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) pair2.ivramyku) != null) {
                    SRGiftWeekFragment sRGiftWeekFragment = SRGiftWeekFragment.this;
                    float f = 44;
                    myweqsfj.cmdkheqj(sRGiftWeekFragment.vrahqpbl().cmnpsoju, StringExtKt.vrmdykex(giftDisplayVO.vrdkhpbx()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    sRGiftWeekFragment.vrahqpbl().ivramyku.setText(giftDisplayVO.vryhnwqf());
                    String strIrdyhqob = ameqpsol.irdyhqob("【", giftDisplayVO.adhwqgfj(), "】");
                    ivknsgbu ivknsgbuVar = new ivknsgbu();
                    ivknsgbuVar.vmkneqpo.append(String.format(StringExtKt.rayksgxt(R.string.text_room_week_gift_tip), Arrays.copyOf(new Object[]{strIrdyhqob}, 1)));
                    FragmentActivity fragmentActivityRequireActivity = sRGiftWeekFragment.requireActivity();
                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                    ivknsgbuVar.rayksgxt(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_fffc47, fragmentActivityRequireActivity), strIrdyhqob);
                    ivknsgbuVar.adhwqgfj(sRGiftWeekFragment.vrahqpbl().ameqpsol);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        hnqsgjbt.ameqpsol(vrahqpbl().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftWeekFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                Pair pair = (Pair) ((SRGiftViewModel) this.rayksgxt.ikhwpfjl.getValue()).rmdnweqx.rayksgxt();
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO = pair != null ? (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) pair.ivramyku : null;
                String strRmdnweqx = giftDisplayVO != null ? giftDisplayVO.rmdnweqx() : null;
                if (strRmdnweqx == null || strRmdnweqx.length() == 0) {
                    String str = vmkneqpo.cmnpsoju;
                    if (str == null) {
                        str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
                        Context context = adhwqgfj.vmkneqpo;
                        if (context == null) {
                            cdhnwfbx.vrdkhpbx("sContext");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                        cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
                        String string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
                        if (string != null) {
                            str = string;
                        }
                        vmkneqpo.cmnpsoju = str;
                    }
                    vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", str.concat("weeklystar.html"));
                } else {
                    vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", strRmdnweqx);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}