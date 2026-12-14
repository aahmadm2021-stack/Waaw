package com.wanxing.module_main.ui.fragment.homeGame;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.net.retrofit.bean.HomeGame;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameViewModel;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class GameListTopFragment extends BaseFragment<vadyqpsf.rayksgxt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.GameListTopFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.GameListTopFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt vrmdykex = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<HotGameListAdapter>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.GameListTopFragment$hotGameAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final GameListTopFragment.HotGameListAdapter invoke() {
            return new GameListTopFragment.HotGameListAdapter();
        }
    });

    public static final class HotGameListAdapter extends BaseBindingAdapter<HomeGame, vadyqpsf.ameqpsol> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            return vadyqpsf.ameqpsol.vmkneqpo(layoutInflater, viewGroup);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            HomeGame homeGame = (HomeGame) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            vadyqpsf.ameqpsol ameqpsolVar = (vadyqpsf.ameqpsol) helper.ivramyku;
            ameqpsolVar.cmnpsoju.setText((homeGame != null ? homeGame.ameqpsol() : null) + " ");
            float f = 73;
            myweqsfj.rmykpgbt(ameqpsolVar.ameqpsol, homeGame != null ? homeGame.rayksgxt() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            ameqpsolVar.ivramyku.setText(homeGame != null ? homeGame.cmnpsoju() : null);
        }
    }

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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_fragment_main_top_game_list, (ViewGroup) null, false);
        int i = R.id.icon_game_list_title;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.icon_game_list_title, constraintLayoutInflate) != null) {
            i = R.id.rv_game;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_game, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                return new vadyqpsf.rayksgxt(constraintLayoutInflate, recyclerViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((HomeGameViewModel) this.ikhwpfjl.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<List<? extends HomeGame>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.GameListTopFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends HomeGame> list) {
                ((GameListTopFragment.HotGameListAdapter) this.rayksgxt.vrmdykex.getValue()).vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.chad.library.adapter.base.vmkneqpo) ((HotGameListAdapter) this.vrmdykex.getValue())).irdyhqob = new com.wanxing.module_main.ui.fragment.homeGame.vmkneqpo(this, 0);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vadyqpsf.rayksgxt rayksgxtVarVrahqpbl = vrahqpbl();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 3);
        RecyclerView recyclerView = rayksgxtVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(gridLayoutManager);
        kotlin.rayksgxt rayksgxtVar = this.vrmdykex;
        recyclerView.setAdapter((HotGameListAdapter) rayksgxtVar.getValue());
        recyclerView.addItemDecoration(new com.example.common.utils.ircmdwst(3, com.example.common.utils.ikhwpfjl.vmkneqpo(12.0f), true));
        ((HotGameListAdapter) rayksgxtVar.getValue()).rweobxtu(vrahqpbl().cmnpsoju, R.layout.view_empty);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}