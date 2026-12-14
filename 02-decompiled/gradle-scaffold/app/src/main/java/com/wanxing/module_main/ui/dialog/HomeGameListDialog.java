package com.wanxing.module_main.ui.dialog;

import android.R;
import android.app.Dialog;
import android.os.Bundle;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.BlurView2;
import com.net.retrofit.bean.HomeGame;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameViewModel;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;

public final class HomeGameListDialog extends BaseDialogFragment<vadyqpsf.vmkneqpo> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.dialog.HomeGameListDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.dialog.HomeGameListDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt ivramyku = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<HotGameListAdapter>() { // from class: com.wanxing.module_main.ui.dialog.HomeGameListDialog$hotGameAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final HomeGameListDialog.HotGameListAdapter invoke() {
            return new HomeGameListDialog.HotGameListAdapter();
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
            myweqsfj.vrdkhpbx(ameqpsolVar.rayksgxt, homeGame != null ? homeGame.rayksgxt() : null, 14.0f, iramdesf.vmkneqpo(109), iramdesf.vmkneqpo(127), 48);
            ameqpsolVar.ivramyku.setText(homeGame != null ? homeGame.cmnpsoju() : null);
        }
    }

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public final void bindData() {
        Window window;
        View decorView;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            ViewGroup viewGroupFindViewById = decorView.findViewById(R.id.content);
            cdhnwfbx.ivramyku(viewGroupFindViewById, "decorView.findViewById(android.R.id.content)");
            com.example.common.utils.ameqpsol.vmkneqpo(((vadyqpsf.vmkneqpo) ((BaseDialogFragment) this).mBinding).cmnpsoju, viewGroupFindViewById);
        }
        ((vadyqpsf.vmkneqpo) ((BaseDialogFragment) this).mBinding).ameqpsol.setLayoutManager(new LinearLayoutManager(requireContext(), 1, false));
        RecyclerView recyclerView = ((vadyqpsf.vmkneqpo) ((BaseDialogFragment) this).mBinding).ameqpsol;
        kotlin.rayksgxt rayksgxtVar = this.ivramyku;
        recyclerView.setAdapter((HotGameListAdapter) rayksgxtVar.getValue());
        ((HomeGameViewModel) this.rayksgxt.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends HomeGame>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.HomeGameListDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends HomeGame> list) {
                ((HotGameListAdapter) HomeGameListDialog.this.ivramyku.getValue()).vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.chad.library.adapter.base.vmkneqpo) ((HotGameListAdapter) rayksgxtVar.getValue())).irdyhqob = new cmnpsoju(this, 1);
        ConstraintLayout constraintLayout = ((vadyqpsf.vmkneqpo) ((BaseDialogFragment) this).mBinding).vmkneqpo;
        cdhnwfbx.ivramyku(constraintLayout, "mBinding.root");
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(constraintLayout, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.HomeGameListDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                HomeGameListDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_home_game_list, viewGroup, false);
        int i = R.id.bv_game_list;
        BlurView2 blurView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_game_list, constraintLayoutInflate);
        if (blurView2Icdkqoxt != null) {
            i = R.id.rv_game_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_game_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.tv_hot_game_list;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_hot_game_list, constraintLayoutInflate) != null) {
                    return new vadyqpsf.vmkneqpo(constraintLayoutInflate, blurView2Icdkqoxt, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
    }
}