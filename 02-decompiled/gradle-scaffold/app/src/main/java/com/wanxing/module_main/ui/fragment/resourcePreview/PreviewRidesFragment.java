package com.wanxing.module_main.ui.fragment.resourcePreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.playresource.ChatAnimTypeEnum;
import com.example.common.widget.playresource.PlayMp4SvgaResourceView;
import com.net.retrofit.bean.CpCarBean;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import java.util.Locale;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.rcwepsjb;

public final class PreviewRidesFragment extends BaseFragment<rcwepsjb> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.wanxing.module_main.ui.viewmodel.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewRidesFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewRidesFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_preview_rides, (ViewGroup) null, false);
        PlayMp4SvgaResourceView playMp4SvgaResourceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_rides, constraintLayoutInflate);
        if (playMp4SvgaResourceViewIcdkqoxt != null) {
            return new rcwepsjb(constraintLayoutInflate, playMp4SvgaResourceViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.preview_rides)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rcwepsjb rcwepsjbVarVrahqpbl = vrahqpbl();
        rcwepsjbVarVrahqpbl.vmkneqpo.setOnClickListener(new com.wanxing.module_main.ui.fragment.resourcePreview.vmkneqpo(this, 1));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rcwepsjb rcwepsjbVarVrahqpbl = vrahqpbl();
        rcwepsjbVarVrahqpbl.cmnpsoju.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewRidesFragment$initView$1
            public final void onViewAttachedToWindow(View v) {
                cdhnwfbx.adhwqgfj(v, "v");
                final PreviewRidesFragment previewRidesFragment = this.rayksgxt;
                ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) previewRidesFragment.ikhwpfjl.getValue()).ivramyku.adhwqgfj(previewRidesFragment.getViewLifecycleOwner(), new PreviewRidesFragment.vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewRidesFragment$initView$1$onViewAttachedToWindow$1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                        String upperCase;
                        ChatAnimTypeEnum chatAnimTypeEnum;
                        MallBean mallBean2 = mallBean;
                        if (mallBean2 != null) {
                            PreviewRidesFragment previewRidesFragment2 = previewRidesFragment;
                            previewRidesFragment2.vrahqpbl().cmnpsoju.setPlayLoop(Integer.MAX_VALUE);
                            rayhgolt.cmnpsoju cmnpsojuVar = null;
                            if (StringExtKt.adhwqgfj(mallBean2.vrdkhpbx())) {
                                chatAnimTypeEnum = ChatAnimTypeEnum.vrmdykex;
                            } else {
                                String strVrdkhpbx = mallBean2.vrdkhpbx();
                                if (strVrdkhpbx != null) {
                                    upperCase = strVrdkhpbx.toUpperCase(Locale.ROOT);
                                    cdhnwfbx.ivramyku(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                                } else {
                                    upperCase = null;
                                }
                                chatAnimTypeEnum = cdhnwfbx.vmkneqpo(upperCase, "MP4") ? ChatAnimTypeEnum.irdyhqob : ChatAnimTypeEnum.ikhwpfjl;
                            }
                            if (mallBean2.vmkneqpo() != null) {
                                CpCarBean cpCarBeanVmkneqpo = mallBean2.vmkneqpo();
                                if (cpCarBeanVmkneqpo != null) {
                                    FragmentActivity fragmentActivityRequireActivity = previewRidesFragment2.requireActivity();
                                    cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                                    cmnpsojuVar = new cqpsofjl.vmkneqpo(cpCarBeanVmkneqpo, fragmentActivityRequireActivity);
                                }
                            } else if (cdhnwfbx.vmkneqpo(mallBean2.cmnpsoju(), Boolean.TRUE)) {
                                FragmentActivity fragmentActivityRequireActivity2 = previewRidesFragment2.requireActivity();
                                cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
                                cmnpsojuVar = new cqpsofjl.cmnpsoju(fragmentActivityRequireActivity2);
                            }
                            previewRidesFragment2.vrahqpbl().cmnpsoju.rayksgxt(new com.example.common.widget.playresource.vmkneqpo(StringExtKt.vrmdykex(mallBean2.vryhnwqf()), chatAnimTypeEnum, cmnpsojuVar));
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                }));
            }

            public final void onViewDetachedFromWindow(View v) {
                cdhnwfbx.adhwqgfj(v, "v");
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}