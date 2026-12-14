package com.wanxing.module_main.ui.fragment.homeGame;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.adapter.MainActivitiesAdapter;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameViewModel;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import vadyqpsf.neqsfblt;

public final class HomeGameActivitiesFragment extends BaseFragment<neqsfblt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameActivitiesFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameActivitiesFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt vrmdykex = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<MainActivitiesAdapter>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameActivitiesFragment$mainActivitiesAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final MainActivitiesAdapter invoke() {
            return new MainActivitiesAdapter();
        }
    });

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof ihpsofjb)) {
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_home_game_activities, (ViewGroup) null, false);
        int i = R.id.game_main_activities;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.game_main_activities, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.icon_activities;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.icon_activities, constraintLayoutInflate) != null) {
                return new neqsfblt(constraintLayoutInflate, recyclerViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final MainActivitiesAdapter ircdkpjt() {
        return (MainActivitiesAdapter) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((com.chad.library.adapter.base.vmkneqpo) ircdkpjt()).irdyhqob = new com.wanxing.module_main.ui.fragment.homeGame.vmkneqpo(this, 1);
        ((HomeGameViewModel) this.ikhwpfjl.getValue()).rmykpgbt.adhwqgfj(this, new vmkneqpo(new rmykpgbt<vyksgjbu.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameActivitiesFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vyksgjbu.vmkneqpo vmkneqpoVar) {
                vyksgjbu.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                HomeGameActivitiesFragment homeGameActivitiesFragment = this.rayksgxt;
                if (vmkneqpoVar2 == null) {
                    homeGameActivitiesFragment.ircdkpjt().rcmdsgjl();
                } else {
                    boolean z = vmkneqpoVar2.ameqpsol;
                    Collection collection = vmkneqpoVar2.vmkneqpo;
                    if (z) {
                        homeGameActivitiesFragment.ircdkpjt().vmnepjlt(collection);
                    } else if (collection != null) {
                        homeGameActivitiesFragment.ircdkpjt().ameqpsol(collection);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(ircdkpjt());
        ircdkpjt().rweobxtu(vrahqpbl().cmnpsoju, R.layout.view_empty);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}