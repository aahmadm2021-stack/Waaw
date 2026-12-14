package com.wanxing.module_main.ui.fragment.useIdCard;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.GiveIdCardViewModel;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import radynpso.icdkqoxt;
import rcmqpgjt.cmywepol;

public final class GiveIdCardSuccessFragment extends BaseFragment<icdkqoxt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GiveIdCardViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardSuccessFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardSuccessFragment$special$$inlined$activityViewModels$default$2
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
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_fragment_give_id_card_success, (ViewGroup) null, false);
        int i = R.id.cl_give_id_card_success_info;
        if (cdhnwfbx.icdkqoxt(R.id.cl_give_id_card_success_info, constraintLayoutInflate) != null) {
            i = R.id.iv_give_id_card_logo_success;
            ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_logo_success, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_give_id_card_user_success_avatar;
                ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_user_success_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.iv_give_id_card_user_success_id;
                    MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_user_success_id, constraintLayoutInflate);
                    if (marqueeTextViewIcdkqoxt != null) {
                        i = R.id.iv_give_id_card_user_success_name;
                        MarqueeTextView marqueeTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_user_success_name, constraintLayoutInflate);
                        if (marqueeTextViewIcdkqoxt2 != null) {
                            i = R.id.tv_give_id_card_success_ok;
                            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_give_id_card_success_ok, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_give_id_card_success_tip;
                                if (cdhnwfbx.icdkqoxt(R.id.tv_give_id_card_success_tip, constraintLayoutInflate) != null) {
                                    i = R.id.tv_give_id_card_success_title;
                                    if (cdhnwfbx.icdkqoxt(R.id.tv_give_id_card_success_title, constraintLayoutInflate) != null) {
                                        i = R.id.view_give_id_card_success;
                                        View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.view_give_id_card_success, constraintLayoutInflate);
                                        if (viewIcdkqoxt != null) {
                                            return new icdkqoxt(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, textViewIcdkqoxt, viewIcdkqoxt);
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

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((GiveIdCardViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardSuccessFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    float f = 141;
                    myweqsfj.rmykpgbt(this.rayksgxt.vrahqpbl().cmnpsoju, mallBean2.rachnptu(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((GiveIdCardViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<cmywepol, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardSuccessFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmywepol cmywepolVar) {
                cmywepol cmywepolVar2 = cmywepolVar;
                GiveIdCardSuccessFragment giveIdCardSuccessFragment = this.rayksgxt;
                if (cmywepolVar2 != null) {
                    ImageView imageView = giveIdCardSuccessFragment.vrahqpbl().ameqpsol;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivGiveIdCardUserSuccessAvatar");
                    float f = 56;
                    myweqsfj.cmdkheqj(imageView, cmywepolVar2.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    giveIdCardSuccessFragment.vrahqpbl().ivramyku.setText(cmywepolVar2.ikhwpfjl());
                    giveIdCardSuccessFragment.vrahqpbl().rayksgxt.setText(String.format(StringExtKt.rayksgxt(R.string.text_id_format), Arrays.copyOf(new Object[]{cmywepolVar2.irdyhqob()}, 1)));
                } else {
                    ImageView imageView2 = giveIdCardSuccessFragment.vrahqpbl().ameqpsol;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView2, "mBinding.ivGiveIdCardUserSuccessAvatar");
                    myweqsfj.ikhwpfjl(imageView2, R.mipmap.icon_give_id_card_default);
                    giveIdCardSuccessFragment.vrahqpbl().ivramyku.setText("xxxxx");
                    giveIdCardSuccessFragment.vrahqpbl().rayksgxt.setText(String.format(StringExtKt.rayksgxt(R.string.text_id_format), Arrays.copyOf(new Object[]{"xxxxxx"}, 1)));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardSuccessFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ((GiveIdCardViewModel) this.rayksgxt.ikhwpfjl.getValue()).adhwqgfj.ihpsofjb(Boolean.TRUE);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}