package com.voiceroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.providers.IModuleMainShowRoomProvider;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientShadowTextView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.MainVoiceViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.vrknwepf;

public final class MainVoiceFragment extends BaseFragment<vrknwepf> {
    public final ArrayList<Integer> ikhwpfjl = new ArrayList<>();
    public final ArrayList<Fragment> vrmdykex = new ArrayList<>();
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MainVoiceViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final IModuleMainShowRoomProvider cmdkheqj = (IModuleMainShowRoomProvider) com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_showroom/providers/showroom");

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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static void ircdkpjt(GradientShadowTextView gradientShadowTextView, boolean z, String str) {
        if (gradientShadowTextView != null) {
            if (str != null) {
                gradientShadowTextView.setText(str);
            }
            if (z) {
                gradientShadowTextView.setTextSize(20.0f);
                gradientShadowTextView.setTextColor(Color.parseColor("#FFE6AA"));
                gradientShadowTextView.setShowGradient(true);
                gradientShadowTextView.setShowShadow(true);
            } else {
                gradientShadowTextView.setTextSize(14.0f);
                gradientShadowTextView.setTextColor(rykwepso.vmkneqpo.getColor(gradientShadowTextView.getContext(), R.color.color_white));
                gradientShadowTextView.setShowGradient(false);
                gradientShadowTextView.setShowShadow(false);
            }
            gradientShadowTextView.setTypeface(Typeface.defaultFromStyle(1));
            gradientShadowTextView.invalidate();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_main_voice, (ViewGroup) null, false);
        int i = R.id.img_create_voice_room;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_create_voice_room, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.img_create_voice_search;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_create_voice_search, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.signTask;
                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.signTask, constraintLayoutInflate);
                if (imageViewIcdkqoxt3 != null) {
                    i = R.id.status_main_voice;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.status_main_voice, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.tb_main_voice_room;
                        TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tb_main_voice_room, constraintLayoutInflate);
                        if (tabLayoutIcdkqoxt != null) {
                            i = R.id.vp_main_voice_room;
                            ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_main_voice_room, constraintLayoutInflate);
                            if (viewPager2Icdkqoxt != null) {
                                return new vrknwepf(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, viewIcdkqoxt, tabLayoutIcdkqoxt, viewPager2Icdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() throws RuntimeException {
        ((MainVoiceViewModel) this.irdyhqob.getValue()).ivramyku();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/select_type").navigation();
                cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                DialogFragment dialogFragment = (DialogFragment) objNavigation;
                Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/select_type");
                if (!parentFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                    dialogFragment.show(parentFragmentManager, "/module_showroom/dialog/select_type");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        vrknwepf vrknwepfVarVrahqpbl = vrahqpbl();
        vrknwepfVarVrahqpbl.ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(8));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_login/dialog/banner_dialog").withString("source", "ON_CLICK").navigation();
                cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_login/dialog/banner_dialog");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((MainVoiceViewModel) this.irdyhqob.getValue()).ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(bool2, Boolean.TRUE);
                MainVoiceFragment mainVoiceFragment = this.rayksgxt;
                if (zVmkneqpo) {
                    ImageView imageView = mainVoiceFragment.vrahqpbl().rayksgxt;
                    cdhnwfbx.ivramyku(imageView, "mBinding.signTask");
                    hnqsgjbt.adhwqgfj(imageView, true);
                    ImageView imageView2 = mainVoiceFragment.vrahqpbl().rayksgxt;
                    cdhnwfbx.ivramyku(imageView2, "mBinding.signTask");
                    myweqsfj.rayksgxt(imageView2, R.mipmap.ic_sign_task_switch_sel);
                } else if (cdhnwfbx.vmkneqpo(bool2, Boolean.FALSE)) {
                    ImageView imageView3 = mainVoiceFragment.vrahqpbl().rayksgxt;
                    cdhnwfbx.ivramyku(imageView3, "mBinding.signTask");
                    hnqsgjbt.adhwqgfj(imageView3, true);
                    ImageView imageView4 = mainVoiceFragment.vrahqpbl().rayksgxt;
                    cdhnwfbx.ivramyku(imageView4, "mBinding.signTask");
                    myweqsfj.rayksgxt(imageView4, R.mipmap.ic_sign_task_switch_nor);
                } else {
                    ImageView imageView5 = mainVoiceFragment.vrahqpbl().rayksgxt;
                    cdhnwfbx.ivramyku(imageView5, "mBinding.signTask");
                    hnqsgjbt.adhwqgfj(imageView5, false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ArrayList<Integer> arrayList = this.ikhwpfjl;
        arrayList.clear();
        ArrayList<Fragment> arrayList2 = this.vrmdykex;
        arrayList2.clear();
        arrayList.add(R.string.text_party);
        arrayList2.add(new MainVoiceRecommendFragment());
        IModuleMainShowRoomProvider iModuleMainShowRoomProvider = this.cmdkheqj;
        if (iModuleMainShowRoomProvider != null) {
            arrayList.add(R.string.text_live);
            arrayList2.add(iModuleMainShowRoomProvider.irdyhqob());
        }
        arrayList.add(R.string.text_mine);
        arrayList2.add(new MainVoiceFollowFragment());
        vrahqpbl().adhwqgfj.setSelectedTabIndicatorColor(0);
        FragmentManager childFragmentManager = getChildFragmentManager();
        cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
        Lifecycle lifecycle = getLifecycle();
        cdhnwfbx.ivramyku(lifecycle, "lifecycle");
        vrahqpbl().ikhwpfjl.setAdapter(new rdynqpgu.cmnpsoju(childFragmentManager, lifecycle, arrayList2));
        vrknwepf vrknwepfVarVrahqpbl = vrahqpbl();
        vrknwepf vrknwepfVarVrahqpbl2 = vrahqpbl();
        new TabLayoutMediator(vrknwepfVarVrahqpbl.adhwqgfj, vrknwepfVarVrahqpbl2.ikhwpfjl, new ikhwpfjl(this, 22)).attach();
        vrknwepf vrknwepfVarVrahqpbl3 = vrahqpbl();
        vrknwepfVarVrahqpbl3.adhwqgfj.addOnTabSelectedListener(new ameqpsol());
    }
}