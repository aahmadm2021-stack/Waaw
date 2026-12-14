package com.wanxing.module_main.ui.fragment.resourcePreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.SVGAImageView2;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.MallBean;
import com.netease.nimlib.sdk.media.record.AudioRecorder;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.cmykqsjt;

public final class PreviewMicWaveFragment extends BaseFragment<cmykqsjt> {
    public final ViewModelLazy ikhwpfjl = androidx.fragment.app.cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.wanxing.module_main.ui.viewmodel.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewMicWaveFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewMicWaveFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_preview_mic_wave, (ViewGroup) null, false);
        int i = R.id.preview_mic_wave;
        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_mic_wave, constraintLayoutInflate);
        if (sVGAImageView2Icdkqoxt != null) {
            i = R.id.preview_mic_wave_avatar;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_mic_wave_avatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                return new cmykqsjt(imageViewIcdkqoxt, constraintLayoutInflate, sVGAImageView2Icdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewMicWaveFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    PreviewMicWaveFragment previewMicWaveFragment = this.rayksgxt;
                    previewMicWaveFragment.vrahqpbl().cmnpsoju.setLoops(Integer.MAX_VALUE);
                    cmykqsjt cmykqsjtVarVrahqpbl = previewMicWaveFragment.vrahqpbl();
                    String strVrmdykex = StringExtKt.vrmdykex(mallBean2.vryhnwqf());
                    float f = AudioRecorder.DEFAULT_MAX_AUDIO_RECORD_TIME_SECOND;
                    cmykqsjtVarVrahqpbl.cmnpsoju.rmykpgbt(iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), strVrmdykex);
                    ImageView imageView = previewMicWaveFragment.vrahqpbl().ameqpsol;
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    float f2 = 82;
                    myweqsfj.cmdkheqj(imageView, StringExtKt.vrmdykex(userBeanAmeqpsol != null ? userBeanAmeqpsol.getAvatar() : null), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        cmykqsjt cmykqsjtVarVrahqpbl = vrahqpbl();
        cmykqsjtVarVrahqpbl.vmkneqpo.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 29));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}