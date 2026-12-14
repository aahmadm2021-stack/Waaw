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
import com.example.common.basemvvm.BaseBindingActivity;
import com.net.retrofit.bean.HomeGame;
import com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchErrorFragment;
import com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchingFragment;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameMatchViewModel;
import eightbitlab.com.blurview.BlurView;
import java.io.Serializable;
import java.util.Stack;

public final class HomeGameMatchActivity extends BaseBindingActivity<vadyqpsf.ikhwpfjl> {
    public static final /* synthetic */ int vrmdykex = 0;
    public final ViewModelLazy ikhwpfjl;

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

    public HomeGameMatchActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.ikhwpfjl = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(HomeGameMatchViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.HomeGameMatchActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.HomeGameMatchActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.HomeGameMatchActivity$special$$inlined$viewModels$default$3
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
    }

    public final void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    public final void idywqpfx() {
        ((HomeGameMatchViewModel) this.ikhwpfjl.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<HomeGameMatchViewModel.MatchState, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.HomeGameMatchActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HomeGameMatchViewModel.MatchState matchState) {
                HomeGameMatchViewModel.MatchState matchState2 = matchState;
                if (matchState2 != null) {
                    int i = HomeGameMatchActivity.vrmdykex;
                    HomeGameMatchActivity homeGameMatchActivity = this.rayksgxt;
                    homeGameMatchActivity.getClass();
                    Class cls = matchState2.rayksgxt.equals("ING") ? HomeGameMatchingFragment.class : HomeGameMatchErrorFragment.class;
                    Fragment fragmentRmkwqpsb = homeGameMatchActivity.getSupportFragmentManager().rmkwqpsb(R.id.fl_game_match);
                    if (fragmentRmkwqpsb != null) {
                        FragmentManager supportFragmentManager = homeGameMatchActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                        vmkneqpoVar.rachnptu(fragmentRmkwqpsb);
                        vmkneqpoVar.rmykpgbt(true);
                    }
                    FragmentManager supportFragmentManager2 = homeGameMatchActivity.getSupportFragmentManager();
                    supportFragmentManager2.getClass();
                    androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(supportFragmentManager2);
                    vmkneqpoVar2.vrmdykex((String) null, R.id.fl_game_match, cls);
                    vmkneqpoVar2.rmykpgbt(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_activity_game_match, (ViewGroup) null, false);
        int i = R.id.blur_view;
        BlurView blurViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.blur_view, constraintLayoutInflate);
        if (blurViewIcdkqoxt != null) {
            i = R.id.fl_game_match;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_game_match, constraintLayoutInflate) != null) {
                return new vadyqpsf.ikhwpfjl(constraintLayoutInflate, blurViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void rkepsjbu() {
        Window window;
        View decorView;
        ViewGroup viewGroupFindViewById;
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        androidx.lifecycle.rweobxtu<HomeGame> rweobxtuVar = ((HomeGameMatchViewModel) viewModelLazy.getValue()).ivramyku;
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("gameInfo") : null;
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(serializableExtra, "null cannot be cast to non-null type com.net.retrofit.bean.HomeGame");
        rweobxtuVar.ihpsofjb((HomeGame) serializableExtra);
        com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.ameqpsol.getClass();
        Stack stack = com.example.common.utils.vmkneqpo.cmnpsoju;
        Activity activity = stack.size() >= 2 ? (Activity) stack.get(stack.size() - 2) : null;
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (viewGroupFindViewById = decorView.findViewById(R.id.content)) != null) {
            Drawable background = viewGroupFindViewById.getBackground();
            if (Build.VERSION.SDK_INT >= 31) {
                aywqojlx.ivramyku ivramykuVarAmeqpsol = ((vadyqpsf.ikhwpfjl) adynwesg()).cmnpsoju.ameqpsol(viewGroupFindViewById, new aywqojlx.ikhwpfjl());
                ivramykuVarAmeqpsol.rmykpgbt = background;
                ivramykuVarAmeqpsol.vmkneqpo = 20.0f;
            } else {
                vadyqpsf.ikhwpfjl ikhwpfjlVar = (vadyqpsf.ikhwpfjl) adynwesg();
                adkhejbu.vmkneqpo.rayksgxt.getClass();
                aywqojlx.ivramyku ivramykuVarAmeqpsol2 = ikhwpfjlVar.cmnpsoju.ameqpsol(viewGroupFindViewById, new aywqojlx.vrmdykex(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo()));
                ivramykuVarAmeqpsol2.rmykpgbt = background;
                ivramykuVarAmeqpsol2.vmkneqpo = 20.0f;
            }
        }
        ((HomeGameMatchViewModel) viewModelLazy.getValue()).adhwqgfj.ihpsofjb(HomeGameMatchViewModel.MatchState.ING);
    }

    public final void iamhqsgx() {
    }
}