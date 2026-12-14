package com.wanxing.module_main.ui.fragment.resourcePreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.irneqjbt;

public final class PreviewBubbleFragment extends BaseFragment<irneqjbt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.wanxing.module_main.ui.viewmodel.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewBubbleFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewBubbleFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_preview_bubble, (ViewGroup) null, false);
        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_bubble, constraintLayoutInflate);
        if (sVGAImageView2Icdkqoxt != null) {
            return new irneqjbt(constraintLayoutInflate, sVGAImageView2Icdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.preview_bubble)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewBubbleFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    boolean zAdhwqgfj = StringExtKt.adhwqgfj(mallBean2.vrdkhpbx());
                    PreviewBubbleFragment previewBubbleFragment = this.rayksgxt;
                    if (zAdhwqgfj) {
                        irneqjbt irneqjbtVarVrahqpbl = previewBubbleFragment.vrahqpbl();
                        irneqjbtVarVrahqpbl.cmnpsoju.rmykpgbt(iramdesf.vmkneqpo(160), iramdesf.vmkneqpo(113), StringExtKt.vrmdykex(mallBean2.vryhnwqf()));
                    } else {
                        myweqsfj.vrmdykex(previewBubbleFragment.vrahqpbl().cmnpsoju, StringExtKt.vrmdykex(mallBean2.vryhnwqf()), false, true, (Float) null);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        irneqjbt irneqjbtVarVrahqpbl = vrahqpbl();
        irneqjbtVarVrahqpbl.vmkneqpo.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 26));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}