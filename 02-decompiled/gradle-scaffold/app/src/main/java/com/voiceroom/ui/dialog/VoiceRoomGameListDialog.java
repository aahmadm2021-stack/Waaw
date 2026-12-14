package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.ui.adapter.VoiceGameItemAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomGameListViewModel;
import com.youth.banner.Banner;
import com.youth.banner.indicator.RectangleIndicator;
import com.youth.banner.listener.OnBannerListener;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.ivhgbltu;
import rykwsojt.chnesblu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGameListDialog extends BaseDialogFragment<chnesblu> {
    public final vrakwqgo.cmnpsoju adhwqgfj;
    public final VoiceGameItemAdapter ivramyku;
    public final ViewModelLazy rayksgxt;

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo implements OnBannerListener<ivhgbltu> {
        public vmkneqpo() {
        }

        @Override // com.youth.banner.listener.OnBannerListener
        public final void OnBannerClick(ivhgbltu ivhgbltuVar, int i) {
            ivhgbltu ivhgbltuVar2 = ivhgbltuVar;
            if (ivhgbltuVar2 != null) {
                FragmentActivity fragmentActivityRequireActivity = VoiceRoomGameListDialog.this.requireActivity();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                com.example.common.utils.rcmdsgjl.cmdkheqj(ivhgbltuVar2, fragmentActivityRequireActivity, false);
            }
        }
    }

    public VoiceRoomGameListDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomGameListDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomGameListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomGameListDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.ivramyku = new VoiceGameItemAdapter();
        this.adhwqgfj = new vrakwqgo.cmnpsoju();
    }

    public final void bindData() throws NullPointerException {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        RecyclerView recyclerView = ((chnesblu) ((BaseDialogFragment) this).mBinding).ivramyku;
        recyclerView.setLayoutManager(new GridLayoutManager(requireActivity(), 4));
        VoiceGameItemAdapter voiceGameItemAdapter = this.ivramyku;
        recyclerView.setAdapter(voiceGameItemAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) voiceGameItemAdapter).irdyhqob = new vrdkhpbx(this);
        ((com.chad.library.adapter.base.vmkneqpo) voiceGameItemAdapter).rmdnweqx = new vrdkhpbx(this);
        ((chnesblu) ((BaseDialogFragment) this).mBinding).adhwqgfj.myweqsfj(false);
        chnesblu chnesbluVar = (chnesblu) ((BaseDialogFragment) this).mBinding;
        chnesbluVar.adhwqgfj.idwesgbx = new vrdkhpbx(this);
        chnesbluVar.ameqpsol.setAdapter(this.adhwqgfj);
        chnesblu chnesbluVar2 = (chnesblu) ((BaseDialogFragment) this).mBinding;
        chnesbluVar2.ameqpsol.setIndicator(chnesbluVar2.rayksgxt, false);
        ((chnesblu) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnBannerListener(new vmkneqpo());
        ((chnesblu) ((BaseDialogFragment) this).mBinding).adhwqgfj.vrmdykex();
        ((VoiceRoomGameListViewModel) this.rayksgxt.getValue()).ivramyku();
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_game_list, viewGroup, false);
        int i = R.id.bv_voice_room_game_list;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_voice_room_game_list, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.bvpGameBanner;
            Banner bannerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvpGameBanner, constraintLayoutInflate);
            if (bannerIcdkqoxt != null) {
                i = R.id.indicatorGameBanner;
                RectangleIndicator rectangleIndicator = (RectangleIndicator) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.indicatorGameBanner, constraintLayoutInflate);
                if (rectangleIndicator != null) {
                    i = R.id.rv_voice_room_game_list;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_game_list, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.srl_voice_room_game_list;
                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_game_list, constraintLayoutInflate);
                        if (smartRefreshLayoutIcdkqoxt != null) {
                            return new chnesblu(constraintLayoutInflate, viewIcdkqoxt, bannerIcdkqoxt, rectangleIndicator, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((chnesblu) ((BaseDialogFragment) this).mBinding).ameqpsol.addBannerLifecycleObserver(viewLifecycleOwner);
        ViewModelLazy viewModelLazy = this.rayksgxt;
        ((VoiceRoomGameListViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends VoiceRoomGameListViewModel.GameListItem>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomGameListDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomGameListViewModel.GameListItem> list) {
                VoiceRoomGameListDialog voiceRoomGameListDialog = VoiceRoomGameListDialog.this;
                ((chnesblu) ((BaseDialogFragment) voiceRoomGameListDialog).mBinding).adhwqgfj.ihpsofjb(true);
                voiceRoomGameListDialog.ivramyku.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomGameListViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends ivhgbltu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomGameListDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ivhgbltu> list) {
                List<? extends ivhgbltu> list2 = list;
                if (list2 == null) {
                    list2 = EmptyList.rayksgxt;
                }
                boolean zIsEmpty = list2.isEmpty();
                VoiceRoomGameListDialog voiceRoomGameListDialog = VoiceRoomGameListDialog.this;
                ((chnesblu) ((BaseDialogFragment) voiceRoomGameListDialog).mBinding).ameqpsol.setVisibility(!zIsEmpty ? 0 : 4);
                ((chnesblu) ((BaseDialogFragment) voiceRoomGameListDialog).mBinding).rayksgxt.setVisibility(zIsEmpty ? 4 : 0);
                ((chnesblu) ((BaseDialogFragment) voiceRoomGameListDialog).mBinding).ameqpsol.setDatas(list2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}