package com.wanxing.module_main.ui.fragment.resourcePreview;

import acdywgoj.rayksgxt;
import android.R;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import aywqojlx.ikhwpfjl;
import aywqojlx.ivramyku;
import aywqojlx.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.ExtendResources;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import eightbitlab.com.blurview.BlurView;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.irayejlu;

public final class PreviewProfileCardFragment extends BaseFragment<irayejlu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.wanxing.module_main.ui.viewmodel.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewProfileCardFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewProfileCardFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_preview_profile_card, (ViewGroup) null, false);
        int i = R.id.bv_voice_room_game_list;
        BlurView blurViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_voice_room_game_list, constraintLayoutInflate);
        if (blurViewIcdkqoxt != null) {
            i = R.id.preview_profile_card_bg;
            SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_profile_card_bg, constraintLayoutInflate);
            if (sVGAImageView2Icdkqoxt != null) {
                i = R.id.preview_profile_card_head;
                SVGAImageView2 sVGAImageView2Icdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_profile_card_head, constraintLayoutInflate);
                if (sVGAImageView2Icdkqoxt2 != null) {
                    return new irayejlu(constraintLayoutInflate, blurViewIcdkqoxt, sVGAImageView2Icdkqoxt, sVGAImageView2Icdkqoxt2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewProfileCardFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                ExtendResources extendResourcesVrmdykex;
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null && (extendResourcesVrmdykex = mallBean2.vrmdykex()) != null) {
                    String strCmnpsoju = extendResourcesVrmdykex.cmnpsoju();
                    PreviewProfileCardFragment previewProfileCardFragment = this.rayksgxt;
                    if (strCmnpsoju != null) {
                        previewProfileCardFragment.vrahqpbl().cmnpsoju.cmnpsoju(Color.parseColor(strCmnpsoju));
                    }
                    String strVmkneqpo = extendResourcesVrmdykex.vmkneqpo();
                    if (strVmkneqpo != null) {
                        previewProfileCardFragment.vrahqpbl().ameqpsol.rmykpgbt(iramdesf.vmkneqpo(238), iramdesf.vmkneqpo(133), strVmkneqpo);
                    }
                    if (StringExtKt.adhwqgfj(extendResourcesVrmdykex.ameqpsol())) {
                        previewProfileCardFragment.vrahqpbl().rayksgxt.rmykpgbt(0, 0, StringExtKt.vrmdykex(extendResourcesVrmdykex.rayksgxt()));
                    } else {
                        myweqsfj.rmykpgbt(previewProfileCardFragment.vrahqpbl().rayksgxt, StringExtKt.vrmdykex(extendResourcesVrmdykex.rayksgxt()), iramdesf.vmkneqpo(213), iramdesf.vmkneqpo(48), 0);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        irayejlu irayejluVarVrahqpbl = vrahqpbl();
        irayejluVarVrahqpbl.vmkneqpo.setOnClickListener(new com.wanxing.module_main.ui.fragment.resourcePreview.vmkneqpo(this, 0));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Window window;
        View decorView;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        ViewGroup viewGroupFindViewById = decorView.findViewById(R.id.content);
        cdhnwfbx.ivramyku(viewGroupFindViewById, "decorView.findViewById(android.R.id.content)");
        ViewGroup viewGroup = viewGroupFindViewById;
        vrahqpbl().cmnpsoju.cmnpsoju(Color.parseColor("#99000000"));
        BlurView blurView = vrahqpbl().cmnpsoju;
        Drawable background = viewGroup.getBackground();
        if (Build.VERSION.SDK_INT >= 31) {
            ivramyku ivramykuVarAmeqpsol = blurView.ameqpsol(viewGroup, new ikhwpfjl());
            ivramykuVarAmeqpsol.rmykpgbt = background;
            ivramykuVarAmeqpsol.vmkneqpo = 20.0f;
        } else {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            ivramyku ivramykuVarAmeqpsol2 = blurView.ameqpsol(viewGroup, new vrmdykex(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo()));
            ivramykuVarAmeqpsol2.rmykpgbt = background;
            ivramykuVarAmeqpsol2.vmkneqpo = 20.0f;
        }
    }
}