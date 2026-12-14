package com.wanxing.module_main.ui.fragment.homeGame;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.irdyhqob;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.HomeGame;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameMatchViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import kotlinx.coroutines.vmnepjlt;
import rcmqpgjt.cmpsfbxt;
import vadyqpsf.ivhgbltu;

public final class HomeGameMatchingFragment extends BaseFragment<ivhgbltu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameMatchViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchingFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchingFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_game_match_ing, (ViewGroup) null, false);
        int i = R.id.iv_match_game_cover;
        ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_match_game_cover, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.tv_game_match_cancel;
            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_game_match_cancel, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_match_time;
                TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_match_time, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.vap_match_anim;
                    SVGAImageView2 sVGAImageView2Icdkqoxt = cdhnwfbx.icdkqoxt(R.id.vap_match_anim, constraintLayoutInflate);
                    if (sVGAImageView2Icdkqoxt != null) {
                        return new ivhgbltu(constraintLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, sVGAImageView2Icdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt(int i) {
        String str;
        String strValueOf = String.valueOf(i);
        ivhgbltu ivhgbltuVarVrahqpbl = vrahqpbl();
        String strRayksgxt = StringExtKt.rayksgxt(R.string.text_matching_time_format);
        switch (i) {
            case 1:
            case 4:
            case 7:
            case 10:
            case 13:
                str = "...";
                break;
            case 2:
            case 5:
            case 8:
            case 11:
            case 14:
                str = "..";
                break;
            case 3:
            case 6:
            case 9:
            case 12:
            default:
                str = ".";
                break;
        }
        ivhgbltuVarVrahqpbl.rayksgxt.setText(String.format(strRayksgxt, Arrays.copyOf(new Object[]{str, strValueOf}, 2)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((HomeGameMatchViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<HomeGame, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchingFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HomeGame homeGame) {
                HomeGame homeGame2 = homeGame;
                ImageView imageView = this.rayksgxt.vrahqpbl().cmnpsoju;
                String strRayksgxt = homeGame2 != null ? homeGame2.rayksgxt() : null;
                float f = 80;
                myweqsfj.vrdkhpbx(imageView, strRayksgxt, 8.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 32);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((HomeGameMatchViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<cmpsfbxt, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchingFragment$initData$2

            @cwepslxu.ameqpsol(c = "com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchingFragment$initData$2$2", f = "HomeGameMatchingFragment.kt", l = {86}, m = "invokeSuspend")
            final class AnonymousClass2 extends SuspendLambda implements irckwqgf.cdhnwfbx<vmnepjlt, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx>, Object> {
                public final /* synthetic */ HomeGameMatchingFragment adhwqgfj;
                public int ivramyku;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(HomeGameMatchingFragment homeGameMatchingFragment, kotlin.coroutines.ameqpsol<? super AnonymousClass2> ameqpsolVar) {
                    super(2, ameqpsolVar);
                    this.adhwqgfj = homeGameMatchingFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.ameqpsol<kotlin.cdhnwfbx> create(Object obj, kotlin.coroutines.ameqpsol<?> ameqpsolVar) {
                    return new AnonymousClass2(this.adhwqgfj, ameqpsolVar);
                }

                @Override // irckwqgf.cdhnwfbx
                public final Object invoke(vmnepjlt vmnepjltVar, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx> ameqpsolVar) {
                    return ((AnonymousClass2) create(vmnepjltVar, ameqpsolVar)).invokeSuspend(kotlin.cdhnwfbx.vmkneqpo);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws IllegalStateException {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.rayksgxt;
                    int i = this.ivramyku;
                    if (i == 0) {
                        kotlin.ihpsofjb.cmnpsoju(obj);
                        this.ivramyku = 1;
                        if (kotlinx.coroutines.iramdesf.ikhwpfjl(1000L, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ihpsofjb.cmnpsoju(obj);
                    }
                    ((HomeGameMatchViewModel) this.adhwqgfj.ikhwpfjl.getValue()).adhwqgfj();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }

            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmpsfbxt cmpsfbxtVar) {
                cmpsfbxt cmpsfbxtVar2 = cmpsfbxtVar;
                final HomeGameMatchingFragment homeGameMatchingFragment = this.rayksgxt;
                if (cmpsfbxtVar2 == null || !cmpsfbxtVar2.cmnpsoju()) {
                    kotlinx.coroutines.iramdesf.cdhnwfbx(irdyhqob.ameqpsol(homeGameMatchingFragment), null, null, new AnonymousClass2(homeGameMatchingFragment, null), 3);
                } else {
                    String strVmkneqpo = cmpsfbxtVar2.vmkneqpo();
                    if (strVmkneqpo != null) {
                        FragmentManager parentFragmentManager = homeGameMatchingFragment.getParentFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, strVmkneqpo, "", new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchingFragment$initData$2$1$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                ArrayList arrayList = ivhnwsfx.cmnpsoju.vmkneqpo;
                                ivhnwsfx.cmnpsoju.vmkneqpo.add(new ivhnwsfx.vmkneqpo.vmkneqpo());
                                FragmentActivity activity = homeGameMatchingFragment.getActivity();
                                if (activity != null) {
                                    activity.finish();
                                }
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        }, (irckwqgf.vmkneqpo) null, 16);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ivhgbltu ivhgbltuVarVrahqpbl = vrahqpbl();
        ivhgbltuVarVrahqpbl.ameqpsol.setOnClickListener(new rayksgxt(this, 2));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().ivramyku.rmdnweqx("home_game_match_ing.svga");
        ircdkpjt(15);
        kotlinx.coroutines.iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this), null, null, new HomeGameMatchingFragment$startCountdown$1(this, null), 3);
    }
}