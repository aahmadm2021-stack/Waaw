package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.Purchase;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.log.L;
import com.example.module_net.response.PriceListBean;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.RechargePriceAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletFragmentViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.cdykhepx;
import rykwsojt.vchwpfbl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomWalletFragment extends BaseFragment<vchwpfbl> {
    public final RechargePriceAdapter cmdkheqj;
    public final String ikhwpfjl = "充值";
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public VoiceRoomWalletFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomWalletFragmentViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment$special$$inlined$viewModels$default$2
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
        this.irdyhqob = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.cmdkheqj = new RechargePriceAdapter();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final boolean dkqsgfxu() {
        return true;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_wall, (ViewGroup) null, false);
        int i = R.id.bg;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate) != null) {
            i = R.id.bg_top;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_top, constraintLayoutInflate) != null) {
                i = R.id.details;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.details, constraintLayoutInflate) != null) {
                    i = R.id.goldSellerGroup;
                    Group groupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.goldSellerGroup, constraintLayoutInflate);
                    if (groupIcdkqoxt != null) {
                        i = R.id.ic_arrow;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ic_arrow, constraintLayoutInflate) != null) {
                            i = R.id.ic_firstcharge;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ic_firstcharge, constraintLayoutInflate) != null) {
                                i = R.id.img_gold_icon;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_gold_icon, constraintLayoutInflate) != null) {
                                    i = R.id.img_voice_first_recharge;
                                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_first_recharge, constraintLayoutInflate);
                                    if (constraintLayoutIcdkqoxt != null) {
                                        i = R.id.img_voice_room_wallet_gold_coin_transfer;
                                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_wallet_gold_coin_transfer, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt != null) {
                                            i = R.id.iv_coin;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_coin, constraintLayoutInflate) != null) {
                                                i = R.id.rv_voice_room_wallet_top_up_list;
                                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_wallet_top_up_list, constraintLayoutInflate);
                                                if (recyclerViewIcdkqoxt != null) {
                                                    i = R.id.sbv_voice_room_wallet_bar;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_voice_room_wallet_bar, constraintLayoutInflate) != null) {
                                                        i = R.id.tv_voice_room_recharge_tip;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_recharge_tip, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_voice_room_wallet_gold;
                                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_wallet_gold, constraintLayoutInflate);
                                                            if (textViewIcdkqoxt != null) {
                                                                i = R.id.tv_voice_room_wallet_tip;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_wallet_tip, constraintLayoutInflate) != null) {
                                                                    return new vchwpfbl(constraintLayoutInflate, groupIcdkqoxt, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final VoiceRoomWalletFragmentViewModel ircdkpjt() {
        return (VoiceRoomWalletFragmentViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        vayknqxu.vmkneqpo vmkneqpoVarCmnpsoju;
        ircdkpjt();
        com.example.common.view.dialog.myweqsfj.vmkneqpo.getClass();
        mdhnqpfx.cmnpsoju.vmkneqpo.getClass();
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mdhnqpfx.cmnpsoju.vmkneqpo.cmnpsoju(), "android_google") && (vmkneqpoVarCmnpsoju = com.example.common.view.dialog.myweqsfj.vmkneqpo.cmnpsoju(false)) != null) {
            vmkneqpoVarCmnpsoju.rayksgxt(new com.example.common.view.dialog.ircmdwst());
        }
        ircdkpjt().ivramyku();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((VoiceRoomWalletViewModel) this.irdyhqob.getValue()).ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                VoiceRoomWalletFragment.this.vrahqpbl().adhwqgfj.setText(cdykhepxVar2 != null ? cdykhepxVar2.ameqpsol() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends PriceListBean>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends PriceListBean> list) {
                VoiceRoomWalletFragment.this.cmdkheqj.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomWalletFragmentViewModel voiceRoomWalletFragmentViewModelIrcdkpjt = ircdkpjt();
        voiceRoomWalletFragmentViewModelIrcdkpjt.adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                VoiceRoomWalletFragment.this.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomWalletFragmentViewModel voiceRoomWalletFragmentViewModelIrcdkpjt2 = ircdkpjt();
        voiceRoomWalletFragmentViewModelIrcdkpjt2.vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                bool.booleanValue();
                ConstraintLayout constraintLayout = VoiceRoomWalletFragment.this.vrahqpbl().ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "mBinding.imgVoiceFirstRecharge");
                hnqsgjbt.adhwqgfj(constraintLayout, false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomWalletFragmentViewModel voiceRoomWalletFragmentViewModelIrcdkpjt3 = ircdkpjt();
        voiceRoomWalletFragmentViewModelIrcdkpjt3.ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Purchase, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomWalletFragment.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Purchase purchase) {
                Purchase purchase2 = purchase;
                if (purchase2 != null) {
                    VoiceRoomWalletFragment voiceRoomWalletFragment = VoiceRoomWalletFragment.this;
                    String strAdhwqgfj = rweobxtu.ameqpsol.adhwqgfj(purchase2.rayksgxt(), "检查支付状态:");
                    String str = voiceRoomWalletFragment.ikhwpfjl;
                    L.adhwqgfj(str, strAdhwqgfj);
                    if (purchase2.rayksgxt() == 1 && voiceRoomWalletFragment.isAdded() && voiceRoomWalletFragment.getActivity() != null) {
                        L.adhwqgfj(str, "开始派币");
                        FragmentManager parentFragmentManager = voiceRoomWalletFragment.getParentFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        String strCmnpsoju = purchase2.cmnpsoju();
                        Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("PayOrderStatusDialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/pay_order_state", "orderId", strCmnpsoju, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "PayOrderStatusDialog");
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vchwpfbl vchwpfblVarVrahqpbl = vrahqpbl();
        vchwpfblVarVrahqpbl.rayksgxt.setOnClickListener(new myweqsfj(this, 0));
        ((com.chad.library.adapter.base.vmkneqpo) this.cmdkheqj).irdyhqob = new adhwqgfj(this, 4);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vchwpfbl vchwpfblVarVrahqpbl = vrahqpbl();
        vchwpfblVarVrahqpbl.ivramyku.setLayoutManager(new GridLayoutManager(requireActivity(), 3));
        vchwpfbl vchwpfblVarVrahqpbl2 = vrahqpbl();
        vchwpfblVarVrahqpbl2.ivramyku.addItemDecoration(new com.voiceroom.widgets.ikhwpfjl(3, com.example.common.utils.ikhwpfjl.vmkneqpo(12.0f), true));
        vrahqpbl().ivramyku.setAdapter(this.cmdkheqj);
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol == null || !userBeanAmeqpsol.rkepsjbu()) {
            hnqsgjbt.adhwqgfj(vrahqpbl().rayksgxt, false);
            hnqsgjbt.adhwqgfj(vrahqpbl().cmnpsoju, true);
        } else {
            hnqsgjbt.adhwqgfj(vrahqpbl().rayksgxt, true);
            hnqsgjbt.adhwqgfj(vrahqpbl().cmnpsoju, false);
        }
        UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol2 == null || !userBeanAmeqpsol2.irdyhqob()) {
            hnqsgjbt.adhwqgfj(vrahqpbl().ameqpsol, false);
        } else {
            hnqsgjbt.adhwqgfj(vrahqpbl().ameqpsol, true);
        }
        vchwpfbl vchwpfblVarVrahqpbl3 = vrahqpbl();
        vchwpfblVarVrahqpbl3.ameqpsol.setOnClickListener(new myweqsfj(this, 1));
    }
}