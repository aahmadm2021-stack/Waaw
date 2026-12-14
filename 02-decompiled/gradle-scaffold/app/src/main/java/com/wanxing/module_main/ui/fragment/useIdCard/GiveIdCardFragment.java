package com.wanxing.module_main.ui.fragment.useIdCard;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import radynpso.myweqsfj;
import rcmqpgjt.cmywepol;

public final class GiveIdCardFragment extends BaseFragment<myweqsfj> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(GiveIdCardViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_fragment_give_id_card, (ViewGroup) null, false);
        int i = R.id.cl_give_id_card_info;
        if (cdhnwfbx.icdkqoxt(R.id.cl_give_id_card_info, constraintLayoutInflate) != null) {
            i = R.id.ed_give_id_card;
            EditText editTextIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.ed_give_id_card, constraintLayoutInflate);
            if (editTextIcdkqoxt != null) {
                i = R.id.iv_give_id_card_logo;
                ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_logo, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_give_id_card_user_avatar;
                    ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_user_avatar, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.iv_give_id_card_user_id;
                        MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_user_id, constraintLayoutInflate);
                        if (marqueeTextViewIcdkqoxt != null) {
                            i = R.id.iv_give_id_card_user_name;
                            MarqueeTextView marqueeTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_give_id_card_user_name, constraintLayoutInflate);
                            if (marqueeTextViewIcdkqoxt2 != null) {
                                i = R.id.tv_give_id_card_tip_1;
                                if (cdhnwfbx.icdkqoxt(R.id.tv_give_id_card_tip_1, constraintLayoutInflate) != null) {
                                    i = R.id.tv_give_id_card_tip_2;
                                    if (cdhnwfbx.icdkqoxt(R.id.tv_give_id_card_tip_2, constraintLayoutInflate) != null) {
                                        i = R.id.tv_give_id_card_tip_search;
                                        TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_give_id_card_tip_search, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.tv_give_id_card_title;
                                            if (cdhnwfbx.icdkqoxt(R.id.tv_give_id_card_title, constraintLayoutInflate) != null) {
                                                i = R.id.tv_use_id_card_cancel;
                                                TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_cancel, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_use_id_card_commit;
                                                    TextView textViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_commit, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        i = R.id.view_give_id_card;
                                                        View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.view_give_id_card, constraintLayoutInflate);
                                                        if (viewIcdkqoxt != null) {
                                                            return new myweqsfj(constraintLayoutInflate, editTextIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt);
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
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final GiveIdCardViewModel ircdkpjt() {
        return (GiveIdCardViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    float f = 141;
                    com.example.common.utils.myweqsfj.rmykpgbt(this.rayksgxt.vrahqpbl().ameqpsol, mallBean2.rachnptu(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<cmywepol, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmywepol cmywepolVar) {
                cmywepol cmywepolVar2 = cmywepolVar;
                GiveIdCardFragment giveIdCardFragment = this.rayksgxt;
                giveIdCardFragment.vrahqpbl().irdyhqob.setEnabled(cmywepolVar2 != null);
                if (cmywepolVar2 != null) {
                    ImageView imageView = giveIdCardFragment.vrahqpbl().rayksgxt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivGiveIdCardUserAvatar");
                    float f = 56;
                    com.example.common.utils.myweqsfj.cmdkheqj(imageView, cmywepolVar2.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    giveIdCardFragment.vrahqpbl().adhwqgfj.setText(cmywepolVar2.ikhwpfjl());
                    giveIdCardFragment.vrahqpbl().ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_id_format), Arrays.copyOf(new Object[]{cmywepolVar2.irdyhqob()}, 1)));
                } else {
                    ImageView imageView2 = giveIdCardFragment.vrahqpbl().rayksgxt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView2, "mBinding.ivGiveIdCardUserAvatar");
                    com.example.common.utils.myweqsfj.ikhwpfjl(imageView2, R.mipmap.icon_give_id_card_default);
                    giveIdCardFragment.vrahqpbl().adhwqgfj.setText("xxxxx");
                    giveIdCardFragment.vrahqpbl().ivramyku.setText(String.format(StringExtKt.rayksgxt(R.string.text_id_format), Arrays.copyOf(new Object[]{"xxxxxx"}, 1)));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vrmdykex, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.ircdkpjt().adhwqgfj.ihpsofjb(Boolean.TRUE);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final GiveIdCardFragment giveIdCardFragment = this.rayksgxt;
                Editable text = giveIdCardFragment.vrahqpbl().cmnpsoju.getText();
                if (text != null) {
                    giveIdCardFragment.rmykpgbt(true);
                    giveIdCardFragment.ircdkpjt().adhwqgfj(text.toString(), new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$initListener$2$1$1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            giveIdCardFragment.rmykpgbt(false);
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().irdyhqob, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String id;
                cmywepol cmywepolVar;
                String strIrdyhqob;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final GiveIdCardFragment giveIdCardFragment = this.rayksgxt;
                MallBean mallBean = (MallBean) giveIdCardFragment.ircdkpjt().ivramyku.rayksgxt();
                if (mallBean != null && (id = mallBean.getId()) != null && (cmywepolVar = (cmywepol) giveIdCardFragment.ircdkpjt().ikhwpfjl.rayksgxt()) != null && (strIrdyhqob = cmywepolVar.irdyhqob()) != null) {
                    giveIdCardFragment.rmykpgbt(true);
                    giveIdCardFragment.ircdkpjt().ivramyku(strIrdyhqob, id, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.GiveIdCardFragment$initListener$3$1$1$1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            giveIdCardFragment.rmykpgbt(false);
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}