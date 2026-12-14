package com.wanxing.module_main.ui.fragment.mall;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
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
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.wanxing.module_main.contract.ResourceGoodsType;
import com.wanxing.module_main.ui.adapter.MallGoodsAdapter;
import com.wanxing.module_main.ui.adapter.vrmdykex;
import com.wanxing.module_main.ui.viewmodel.MallViewModel;
import irckwqgf.rmykpgbt;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.iramdesf;
import rcmqpgjt.iveqsgju;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: voiceroom
 */

public final class MallGoodsFragment extends BaseFragment<iramdesf> {
    public static final vmkneqpo vrdkhpbx = new vmkneqpo(null);
    public int cmdkheqj;
    public boolean ihpsofjb;
    public ResourceGoodsType ikhwpfjl;
    public final MallGoodsAdapter irdyhqob;
    public int rmdnweqx;
    public View rmykpgbt;
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    public MallGoodsFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.wanxing.module_main.ui.fragment.mall.MallGoodsFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MallViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.mall.MallGoodsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = new MallGoodsAdapter();
        this.rmdnweqx = -1;
        this.ihpsofjb = true;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_mall_goods, (ViewGroup) null, false);
        int i = R.id.recyclerview;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerview, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.refresh_layout;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.refresh_layout, constraintLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                return new iramdesf(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public void onResume() {
        super.onResume();
        if (this.ihpsofjb) {
            this.ihpsofjb = !vrahqpbl().ameqpsol.vrmdykex();
        }
        vrahqpbl().ameqpsol.post(new cmdkheqj(this, 15));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().ameqpsol.ivmyhnfx = false;
        vrahqpbl().ameqpsol.idwesgbx = new com.wanxing.module_main.ui.fragment.mall.vmkneqpo(this);
        com.wanxing.module_main.ui.fragment.mall.vmkneqpo vmkneqpoVar = new com.wanxing.module_main.ui.fragment.mall.vmkneqpo(this);
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        MallGoodsAdapter mallGoodsAdapter = this.irdyhqob;
        mallGoodsAdapter.iramdesf(vmkneqpoVar, recyclerView);
        ((com.chad.library.adapter.base.vmkneqpo) mallGoodsAdapter).irdyhqob = new com.wanxing.module_main.ui.fragment.mall.vmkneqpo(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("type") : null;
        ResourceGoodsType resourceGoodsType = serializable instanceof ResourceGoodsType ? (ResourceGoodsType) serializable : null;
        if (resourceGoodsType == null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        this.ikhwpfjl = resourceGoodsType;
        vrahqpbl().cmnpsoju.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        iramdesf iramdesfVarVrahqpbl = vrahqpbl();
        MallGoodsAdapter mallGoodsAdapter = this.irdyhqob;
        iramdesfVarVrahqpbl.cmnpsoju.addItemDecoration(new vrmdykex(mallGoodsAdapter));
        vrahqpbl().cmnpsoju.setAdapter(mallGoodsAdapter);
        ((MallViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<iveqsgju, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.mall.MallGoodsFragment$initView$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0031  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iveqsgju iveqsgjuVar) {
                boolean z;
                iveqsgju iveqsgjuVar2 = iveqsgjuVar;
                List listCmnpsoju = iveqsgjuVar2 != null ? iveqsgjuVar2.cmnpsoju() : null;
                Collection collection = (Collection) (iveqsgjuVar2 != null ? iveqsgjuVar2.cmnpsoju() : null);
                if (collection == null || collection.isEmpty()) {
                    z = true;
                } else {
                    if (iveqsgjuVar2 != null ? cdhnwfbx.vmkneqpo(iveqsgjuVar2.vmkneqpo(), Boolean.TRUE) : false) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                MallGoodsFragment mallGoodsFragment = this.rayksgxt;
                int i = mallGoodsFragment.cmdkheqj;
                MallGoodsAdapter mallGoodsAdapter2 = mallGoodsFragment.irdyhqob;
                if (i == 0) {
                    Collection collection2 = (Collection) listCmnpsoju;
                    if ((collection2 == null || collection2.isEmpty()) && ((com.chad.library.adapter.base.vmkneqpo) mallGoodsAdapter2).myweqsfj == null) {
                        mallGoodsAdapter2.rweobxtu(mallGoodsFragment.vrahqpbl().cmnpsoju, R.layout.view_empty);
                    }
                    mallGoodsAdapter2.vmnepjlt(listCmnpsoju);
                } else {
                    Collection collection3 = (Collection) listCmnpsoju;
                    if (!(collection3 == null || collection3.isEmpty())) {
                        mallGoodsAdapter2.ameqpsol(collection3);
                    }
                }
                mallGoodsFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                if (z) {
                    mallGoodsAdapter2.ircmdwst(true);
                } else {
                    mallGoodsAdapter2.rachnptu();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}