package com.wanxing.module_main.ui.fragment.resourcePreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientTextView;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.ivknsgbu;

public final class PreviewIdCardFragment extends BaseFragment<ivknsgbu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.wanxing.module_main.ui.viewmodel.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewIdCardFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewIdCardFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_preview_id_card, (ViewGroup) null, false);
        int i = R.id.preview_ic_card;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_ic_card, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.tv_preview_user_backpack_wear_cute_id;
            GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_preview_user_backpack_wear_cute_id, constraintLayoutInflate);
            if (gradientTextViewIcdkqoxt != null) {
                return new ivknsgbu(constraintLayoutInflate, imageViewIcdkqoxt, gradientTextViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewIdCardFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    String strAmeqpsol = mallBean2.ameqpsol();
                    PreviewIdCardFragment previewIdCardFragment = this.rayksgxt;
                    if (strAmeqpsol == null || strAmeqpsol.length() != 0) {
                        hnqsgjbt.adhwqgfj(previewIdCardFragment.vrahqpbl().ameqpsol, true);
                        previewIdCardFragment.vrahqpbl().ameqpsol.setText(mallBean2.ameqpsol());
                        previewIdCardFragment.vrahqpbl().ameqpsol.requestFocus();
                        previewIdCardFragment.vrahqpbl().ameqpsol.setSelected(true);
                        myweqsfj.ikhwpfjl(previewIdCardFragment.vrahqpbl().cmnpsoju, R.mipmap.user_backpack_cute_id);
                    } else {
                        hnqsgjbt.adhwqgfj(previewIdCardFragment.vrahqpbl().ameqpsol, false);
                        float f = 160;
                        myweqsfj.rmykpgbt(previewIdCardFragment.vrahqpbl().cmnpsoju, StringExtKt.vrmdykex(mallBean2.vryhnwqf()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ivknsgbu ivknsgbuVarVrahqpbl = vrahqpbl();
        ivknsgbuVarVrahqpbl.vmkneqpo.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 28));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}