package com.wanxing.module_main.ui.dialog.wall;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.akwqpsfx;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.vmkneqpo;
import androidx.viewpager.widget.ViewPager;
import aywqojlx.ikhwpfjl;
import aywqojlx.ivramyku;
import aywqojlx.vrmdykex;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity;
import eightbitlab.com.blurview.BlurView;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import rcmqpgjt.irmysgfb;
import vadyqpsf.ircmdwst;
import vadyqpsf.rmdnweqx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: HeadWearWallActivity, headWearWallActivityRequireActivity, voiceroom
 */

public final class PreviewHeadWearDialog extends BaseFragment<ircmdwst> {
    public final ArrayList ikhwpfjl = new ArrayList();
    public String irdyhqob;
    public int vrmdykex;

    public static final class ameqpsol extends iamdwpsu.vmkneqpo {
        public ameqpsol() {
        }

        public final int ameqpsol() {
            return PreviewHeadWearDialog.this.ikhwpfjl.size();
        }

        public final boolean ivramyku(View view, Object view2) {
            cdhnwfbx.adhwqgfj(view, "view");
            cdhnwfbx.adhwqgfj(view2, "view2");
            return view == view2;
        }

        public final Object rayksgxt(ViewPager viewPager, int i) throws NullPointerException {
            PreviewHeadWearDialog previewHeadWearDialog = PreviewHeadWearDialog.this;
            View viewInflate = LayoutInflater.from(previewHeadWearDialog.requireActivity()).inflate(R.layout.module_main_item_preview_head_wear, viewPager, false);
            viewPager.addView(viewInflate);
            akwqpsfx akwqpsfxVarVmkneqpo = akwqpsfx.vmkneqpo(viewInflate);
            ArrayList arrayList = previewHeadWearDialog.ikhwpfjl;
            float f = 160;
            akwqpsfxVarVmkneqpo.rayksgxt.rmykpgbt(iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), ((irmysgfb.vmkneqpo) arrayList.get(i)).rayksgxt());
            float f2 = 109;
            myweqsfj.cmdkheqj(akwqpsfxVarVmkneqpo.ameqpsol, previewHeadWearDialog.irdyhqob, iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
            akwqpsfxVarVmkneqpo.ivramyku.setText(((irmysgfb.vmkneqpo) arrayList.get(i)).ameqpsol());
            ConstraintLayout constraintLayout = akwqpsfxVarVmkneqpo.cmnpsoju;
            cdhnwfbx.ivramyku(constraintLayout, "binding.root");
            return constraintLayout;
        }

        public final void vmkneqpo(ViewPager viewPager, Object rootView) {
            cdhnwfbx.adhwqgfj(rootView, "rootView");
            viewPager.removeView(akwqpsfx.vmkneqpo((View) rootView).cmnpsoju);
        }
    }

    public static final class cmnpsoju extends androidx.activity.cdhnwfbx {
        public cmnpsoju() {
            super(true);
        }

        public final void vmkneqpo() {
            PreviewHeadWearDialog previewHeadWearDialog = PreviewHeadWearDialog.this;
            if (previewHeadWearDialog.isAdded()) {
                FragmentManager parentFragmentManager = previewHeadWearDialog.getParentFragmentManager();
                parentFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(parentFragmentManager);
                vmkneqpoVar.rachnptu(previewHeadWearDialog);
                vmkneqpoVar.rmykpgbt(true);
            }
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_dialog_preview_headwear, (ViewGroup) null, false);
        int i = R.id.blur_view;
        BlurView blurViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.blur_view, constraintLayoutInflate);
        if (blurViewIcdkqoxt != null) {
            i = R.id.iv_left;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_left, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_right;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_right, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.viewpager;
                    ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, constraintLayoutInflate);
                    if (viewPagerIcdkqoxt != null) {
                        return new ircmdwst(constraintLayoutInflate, blurViewIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, viewPagerIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt(int i) {
        this.vrmdykex = i;
        vrahqpbl().ameqpsol.setEnabled(i != 0);
        vrahqpbl().ameqpsol.setAlpha(i == 0 ? 0.3f : 1.0f);
        ircmdwst ircmdwstVarVrahqpbl = vrahqpbl();
        ArrayList arrayList = this.ikhwpfjl;
        ircmdwstVarVrahqpbl.rayksgxt.setEnabled(i != arrayList.size() - 1);
        vrahqpbl().rayksgxt.setAlpha(i == arrayList.size() - 1 ? 0.3f : 1.0f);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ircmdwst ircmdwstVarVrahqpbl = vrahqpbl();
        ircmdwstVarVrahqpbl.ivramyku.cmnpsoju(new vmkneqpo());
        vrahqpbl().ivramyku.setCurrentItem(this.vrmdykex);
        ircdkpjt(this.vrmdykex);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.wall.PreviewHeadWearDialog$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                PreviewHeadWearDialog previewHeadWearDialog = this.rayksgxt;
                int i = previewHeadWearDialog.vrmdykex;
                if (i > 0) {
                    previewHeadWearDialog.vrmdykex = i - 1;
                    previewHeadWearDialog.vrahqpbl().ivramyku.setCurrentItem(previewHeadWearDialog.vrmdykex);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.wall.PreviewHeadWearDialog$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                PreviewHeadWearDialog previewHeadWearDialog = this.rayksgxt;
                if (previewHeadWearDialog.vrmdykex < previewHeadWearDialog.ikhwpfjl.size() - 1) {
                    previewHeadWearDialog.vrmdykex++;
                    previewHeadWearDialog.vrahqpbl().ivramyku.setCurrentItem(previewHeadWearDialog.vrmdykex);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        OnBackPressedDispatcher onBackPressedDispatcher = requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        onBackPressedDispatcher.vmkneqpo(viewLifecycleOwner, new cmnpsoju());
        ConstraintLayout constraintLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(constraintLayout, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.wall.PreviewHeadWearDialog$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                PreviewHeadWearDialog previewHeadWearDialog = this.rayksgxt;
                if (previewHeadWearDialog.isAdded()) {
                    FragmentManager parentFragmentManager = previewHeadWearDialog.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    vmkneqpo vmkneqpoVar = new vmkneqpo(parentFragmentManager);
                    vmkneqpoVar.rachnptu(previewHeadWearDialog);
                    vmkneqpoVar.rmykpgbt(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        HeadWearWallActivity headWearWallActivityRequireActivity = requireActivity();
        cdhnwfbx.rayksgxt(headWearWallActivityRequireActivity, "null cannot be cast to non-null type com.wanxing.module_main.ui.activity.wall.HeadWearWallActivity");
        ViewGroup viewGroup = ((rmdnweqx) headWearWallActivityRequireActivity.adynwesg()).ameqpsol;
        Drawable background = viewGroup.getBackground();
        if (Build.VERSION.SDK_INT >= 31) {
            ircmdwst ircmdwstVarVrahqpbl = vrahqpbl();
            ivramyku ivramykuVarAmeqpsol = ircmdwstVarVrahqpbl.cmnpsoju.ameqpsol(viewGroup, new ikhwpfjl());
            ivramykuVarAmeqpsol.rmykpgbt = background;
            ivramykuVarAmeqpsol.vmkneqpo = 20.0f;
        } else {
            ircmdwst ircmdwstVarVrahqpbl2 = vrahqpbl();
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            ivramyku ivramykuVarAmeqpsol2 = ircmdwstVarVrahqpbl2.cmnpsoju.ameqpsol(viewGroup, new vrmdykex(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo()));
            ivramykuVarAmeqpsol2.rmykpgbt = background;
            ivramykuVarAmeqpsol2.vmkneqpo = 20.0f;
        }
        ircmdwst ircmdwstVarVrahqpbl3 = vrahqpbl();
        ircmdwstVarVrahqpbl3.ivramyku.setAdapter(new ameqpsol());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    public static final class vmkneqpo implements ViewPager.cmdkheqj {
        public vmkneqpo() {
        }

        public final void onPageSelected(int i) {
            PreviewHeadWearDialog.this.ircdkpjt(i);
        }

        public final void onPageScrollStateChanged(int i) {
        }

        public final void onPageScrolled(int i, float f, int i2) {
        }
    }
}