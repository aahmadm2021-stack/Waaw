package com.wanxing.module_main.ui.fragment.useIdCard;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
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
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.UseIdCardViewModel;
import com.wanxing.module_main.ui.viewmodel.userBackpack.UserBackpackViewModel;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rcmdsgjl;
import radynpso.rmkwqpsb;

public final class UseIdCardFragment extends BaseFragment<rmkwqpsb> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UseIdCardViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserBackpackViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardFragment$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardFragment$special$$inlined$activityViewModels$default$4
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_fragment_user_id_card, (ViewGroup) null, false);
        int i = R.id.ed_use_id;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_use_id, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.iv_use_id_logo;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_use_id_logo, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.tv_use_id_card_cancel;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_cancel, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tv_use_id_card_commit;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_commit, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.tv_use_id_card_time;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_use_id_card_time, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.tv_use_id_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_use_id_title, constraintLayoutInflate) != null) {
                                i = R.id.view_use_id;
                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_use_id, constraintLayoutInflate);
                                if (viewIcdkqoxt != null) {
                                    return new rmkwqpsb(constraintLayoutInflate, editTextIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt);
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
        ((UseIdCardViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    UseIdCardFragment useIdCardFragment = this.rayksgxt;
                    float f = 141;
                    myweqsfj.rmykpgbt(useIdCardFragment.vrahqpbl().ameqpsol, mallBean2.rachnptu(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                    String strRmdnweqx = mallBean2.rmdnweqx();
                    if (strRmdnweqx == null) {
                        strRmdnweqx = "0";
                    }
                    String string = useIdCardFragment.getString(R.string.text_change_id_tip);
                    cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo…tring.text_change_id_tip)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{strRmdnweqx}, 1));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    int iRweobxtu = rcmdsgjl.rweobxtu(str, strRmdnweqx, 0, false, 6);
                    int length = strRmdnweqx.length() + iRweobxtu;
                    Context contextRequireContext = useIdCardFragment.requireContext();
                    cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(com.example.common.utils.rayksgxt.vmkneqpo(R.color.voice_room_theme_color, contextRequireContext)), iRweobxtu, length, 33);
                    useIdCardFragment.vrahqpbl().adhwqgfj.setText(spannableStringBuilder);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rmkwqpsb rmkwqpsbVarVrahqpbl = vrahqpbl();
        rmkwqpsbVarVrahqpbl.rayksgxt.setOnClickListener(new com.wanxing.module_main.ui.fragment.useIdCard.vmkneqpo(this, 1));
        rmkwqpsb rmkwqpsbVarVrahqpbl2 = vrahqpbl();
        rmkwqpsbVarVrahqpbl2.ivramyku.setOnClickListener(new com.wanxing.module_main.ui.fragment.useIdCard.vmkneqpo(this, 0));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}