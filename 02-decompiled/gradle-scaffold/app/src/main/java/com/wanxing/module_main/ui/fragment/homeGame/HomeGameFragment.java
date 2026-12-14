package com.wanxing.module_main.ui.fragment.homeGame;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import vadyqpsf.akwqpsfx;

public final class HomeGameFragment extends BaseFragment<akwqpsfx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameFragment$special$$inlined$activityViewModels$default$2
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_home_game, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = constraintLayoutInflate;
        int i = R.id.game_main_activities_refresh;
        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.game_main_activities_refresh, constraintLayoutInflate);
        if (smartRefreshLayoutIcdkqoxt != null) {
            i = R.id.nsvScroll;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsvScroll, constraintLayoutInflate) != null) {
                i = R.id.status_main_game;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.status_main_game, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.tv_game_title;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_game_title, constraintLayoutInflate) != null) {
                        i = R.id.v_game_line;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_game_line, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            return new akwqpsfx(constraintLayout, smartRefreshLayoutIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final HomeGameViewModel ircdkpjt() {
        return (HomeGameViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().vrmdykex(0);
        ircdkpjt().ikhwpfjl();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().cmnpsoju.idwesgbx = new cmnpsoju(this);
        akwqpsfx akwqpsfxVarVrahqpbl = vrahqpbl();
        akwqpsfxVarVrahqpbl.cmnpsoju.rmkwqpsb(new cmnpsoju(this));
        ircdkpjt().rmykpgbt.adhwqgfj(this, new vmkneqpo(new rmykpgbt<vyksgjbu.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vyksgjbu.vmkneqpo vmkneqpoVar) {
                vyksgjbu.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                HomeGameFragment homeGameFragment = this.rayksgxt;
                if (homeGameFragment.vrahqpbl().cmnpsoju.mykqpfbt == RefreshState.Refreshing) {
                    homeGameFragment.vrahqpbl().cmnpsoju.ihpsofjb(true);
                }
                if (homeGameFragment.vrahqpbl().cmnpsoju.mykqpfbt == RefreshState.Loading) {
                    homeGameFragment.vrahqpbl().cmnpsoju.irdyhqob();
                }
                homeGameFragment.vrahqpbl().cmnpsoju.myweqsfj(vmkneqpoVar2 != null ? vmkneqpoVar2.cmnpsoju : false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}