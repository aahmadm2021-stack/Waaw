package com.wanxing.module_main.ui.activity;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.gyf.immersionbar.BarHide;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.contract.ResourceGoodsType;
import com.wanxing.module_main.ui.fragment.resourcePreview.PreviewAvatarFrameFragment;
import com.wanxing.module_main.ui.fragment.resourcePreview.PreviewBubbleFragment;
import com.wanxing.module_main.ui.fragment.resourcePreview.PreviewEntryBannerFragment;
import com.wanxing.module_main.ui.fragment.resourcePreview.PreviewIdCardFragment;
import com.wanxing.module_main.ui.fragment.resourcePreview.PreviewMicWaveFragment;
import com.wanxing.module_main.ui.fragment.resourcePreview.PreviewProfileCardFragment;
import com.wanxing.module_main.ui.fragment.resourcePreview.PreviewRidesFragment;
import eightbitlab.com.blurview.BlurView;
import java.io.Serializable;
import java.util.Stack;
import kotlin.Pair;
import kotlin.collections.cmykqsjt;

public final class ResourcePreviewActivity extends BaseActivity<radynpso.rmdnweqx> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final Object irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public ResourcePreviewActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(com.wanxing.module_main.ui.viewmodel.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.ResourcePreviewActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.ResourcePreviewActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.ResourcePreviewActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        ResourceGoodsType.vmkneqpo vmkneqpoVar2 = ResourceGoodsType.ikhwpfjl;
        this.irdyhqob = cmykqsjt.adhwqgfj(new Pair("AVATAR_FRAME", PreviewAvatarFrameFragment.class), new Pair("RIDE", PreviewRidesFragment.class), new Pair("SLOT_EFFECT", PreviewEntryBannerFragment.class), new Pair("BUBBLE", PreviewBubbleFragment.class), new Pair("CUTE_ID_CARD", PreviewIdCardFragment.class), new Pair("MIC_WAVE", PreviewMicWaveFragment.class), new Pair("ROOM_CARD", PreviewProfileCardFragment.class), new Pair("CUTE_ID", PreviewIdCardFragment.class));
    }

    public final void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.ikhwpfjl(BarHide.ikhwpfjl);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.color_black);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.ResourcePreviewActivity$initData$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    int i = ResourcePreviewActivity.cmdkheqj;
                    ResourcePreviewActivity resourcePreviewActivity = this.rayksgxt;
                    resourcePreviewActivity.getClass();
                    String strRayksgxt = mallBean2.rayksgxt();
                    if (strRayksgxt != null) {
                        Class cls = (Class) cmykqsjt.rayksgxt(strRayksgxt, resourcePreviewActivity.irdyhqob);
                        Fragment fragmentRmkwqpsb = resourcePreviewActivity.getSupportFragmentManager().rmkwqpsb(R.id.fl_resource_preview);
                        if (fragmentRmkwqpsb != null) {
                            FragmentManager supportFragmentManager = resourcePreviewActivity.getSupportFragmentManager();
                            supportFragmentManager.getClass();
                            androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                            vmkneqpoVar.rachnptu(fragmentRmkwqpsb);
                            vmkneqpoVar.rmykpgbt(true);
                        }
                        FragmentManager supportFragmentManager2 = resourcePreviewActivity.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(supportFragmentManager2);
                        vmkneqpoVar2.vrmdykex((String) null, R.id.fl_resource_preview, cls);
                        vmkneqpoVar2.rmykpgbt(true);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_activity_resour_previre, (ViewGroup) null, false);
        int i = R.id.blur_view;
        BlurView blurViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.blur_view, constraintLayoutInflate);
        if (blurViewIcdkqoxt != null) {
            ConstraintLayout constraintLayout = constraintLayoutInflate;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_resource_preview, constraintLayoutInflate) != null) {
                return new radynpso.rmdnweqx(constraintLayout, blurViewIcdkqoxt);
            }
            i = R.id.fl_resource_preview;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        Window window;
        View decorView;
        ViewGroup viewGroupFindViewById;
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.ameqpsol.getClass();
        Stack stack = com.example.common.utils.vmkneqpo.cmnpsoju;
        Activity activity = stack.size() >= 2 ? (Activity) stack.get(stack.size() - 2) : null;
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewGroupFindViewById = decorView.findViewById(R.id.content)) != null) {
            Drawable background = viewGroupFindViewById.getBackground();
            if (Build.VERSION.SDK_INT >= 31) {
                aywqojlx.ivramyku ivramykuVarAmeqpsol = adynwesg().cmnpsoju.ameqpsol(viewGroupFindViewById, new aywqojlx.ikhwpfjl());
                ivramykuVarAmeqpsol.rmykpgbt = background;
                ivramykuVarAmeqpsol.vmkneqpo = 20.0f;
            } else {
                radynpso.rmdnweqx rmdnweqxVarAdynwesg = adynwesg();
                adkhejbu.vmkneqpo.rayksgxt.getClass();
                aywqojlx.ivramyku ivramykuVarAmeqpsol2 = rmdnweqxVarAdynwesg.cmnpsoju.ameqpsol(viewGroupFindViewById, new aywqojlx.vrmdykex(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo()));
                ivramykuVarAmeqpsol2.rmykpgbt = background;
                ivramykuVarAmeqpsol2.vmkneqpo = 20.0f;
            }
        }
        androidx.lifecycle.rweobxtu<MallBean> rweobxtuVar = ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) this.vrmdykex.getValue()).ivramyku;
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("mallBean") : null;
        rweobxtuVar.ihpsofjb(serializableExtra instanceof MallBean ? (MallBean) serializableExtra : null);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
    }
}