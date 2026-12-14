package com.wanxing.module_main.ui.fragment.useIdCard;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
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
import com.example.common.utils.iramdesf;
import com.example.common.utils.ivramyku;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.UserIdView;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.UseIdCardViewModel;
import irckwqgf.rmykpgbt;
import java.util.Locale;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import kotlin.text.rcmdsgjl;
import radynpso.ivhgbltu;
import rcmqpgjt.ivaynext;

public final class UseIdCardSuccessFragment extends BaseFragment<ivhgbltu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UseIdCardViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardSuccessFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardSuccessFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_fragment_user_id_card_success, (ViewGroup) null, false);
        int i = R.id.iv_use_id_success_logo;
        ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_use_id_success_logo, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.tv_use_id_card_success_expiration_time;
            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_success_expiration_time, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_use_id_card_success_ok;
                TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_success_ok, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.tv_use_id_card_time;
                    if (cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_time, constraintLayoutInflate) != null) {
                        i = R.id.tv_use_id_success_title;
                        if (cdhnwfbx.icdkqoxt(R.id.tv_use_id_success_title, constraintLayoutInflate) != null) {
                            i = R.id.uiv_use_id_card_success;
                            UserIdView userIdViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.uiv_use_id_card_success, constraintLayoutInflate);
                            if (userIdViewIcdkqoxt != null) {
                                i = R.id.view_use_id;
                                View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.view_use_id, constraintLayoutInflate);
                                if (viewIcdkqoxt != null) {
                                    i = R.id.view_use_id_success_id;
                                    View viewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.view_use_id_success_id, constraintLayoutInflate);
                                    if (viewIcdkqoxt2 != null) {
                                        return new ivhgbltu(constraintLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, userIdViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2);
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
        ((UseIdCardViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ivaynext, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardSuccessFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivaynext ivaynextVar) {
                ivaynext ivaynextVar2 = ivaynextVar;
                if (ivaynextVar2 != null) {
                    UseIdCardSuccessFragment useIdCardSuccessFragment = this.rayksgxt;
                    ivhgbltu ivhgbltuVarVrahqpbl = useIdCardSuccessFragment.vrahqpbl();
                    ivhgbltuVarVrahqpbl.ivramyku.setUserId(new UserIdView.vmkneqpo("YES", ivaynextVar2.rayksgxt(), ivaynextVar2.vmkneqpo(), ivaynextVar2.ameqpsol()));
                    String time = ivramyku.ivramyku().vmkneqpo(ivaynextVar2.cmnpsoju());
                    int i = mdhnqpfx.ivramyku.vmkneqpo;
                    String str = String.format(Locale.CHINA, useIdCardSuccessFragment.getString(R.string.text_acquisition_time_format), new Object[]{time});
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(time, "time");
                    int iRweobxtu = rcmdsgjl.rweobxtu(str, time, 0, false, 6);
                    int length = time.length() + iRweobxtu;
                    Context contextRequireContext = useIdCardSuccessFragment.requireContext();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_9b1cff, contextRequireContext)), iRweobxtu, length, 33);
                    useIdCardSuccessFragment.vrahqpbl().ameqpsol.setText(spannableStringBuilder);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((UseIdCardViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardSuccessFragment$initData$2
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
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ivhgbltu ivhgbltuVarVrahqpbl = vrahqpbl();
        ivhgbltuVarVrahqpbl.rayksgxt.setOnClickListener(new com.wanxing.module_main.ui.fragment.useIdCard.vmkneqpo(this, 2));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}