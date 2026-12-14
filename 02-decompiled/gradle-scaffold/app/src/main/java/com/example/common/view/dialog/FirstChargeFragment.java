package com.example.common.view.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.Purchase;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.log.L;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.FirstRechargeResponse;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.base.BaseFragment;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.akwqpsfx;
import rcmqpgjt.imynpbxt;

public final class FirstChargeFragment extends BaseFragment<akeqsjxt.ivhgbltu> {

    public final ViewModelLazy f٧٣٨٠ikhwpfjl;

    public FirstChargeGiftAdapter f٧٣٨١irdyhqob;

    public FirstChargePriceAdapter f٧٣٨٢vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {

        public final /* synthetic */ Lambda f٧٣٨٩vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.f٧٣٨٩vmkneqpo = (Lambda) rmykpgbtVar;
        }

        @Override // androidx.lifecycle.neqsfblt
        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.f٧٣٨٩vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.f٧٣٨٩vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.f٧٣٨٩vmkneqpo.hashCode();
        }

        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.f٧٣٨٩vmkneqpo;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FirstChargeFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.example.common.view.dialog.FirstChargeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            public final Object invoke() {
                return this;
            }
        };
        this.f٧٣٨٠ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(FirstChargeViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.example.common.view.dialog.FirstChargeFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, null);
    }

    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_first_charge, (ViewGroup) null, false);
        int i = R.id.goldSellerGroup;
        Group group = (Group) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.goldSellerGroup, constraintLayoutInflate);
        if (group != null) {
            i = R.id.img_first_recharge_bottom_btn;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_first_recharge_bottom_btn, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.iv_dialog_bg;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_dialog_bg, constraintLayoutInflate) != null) {
                    i = R.id.rv_first_recharge_gift;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_first_recharge_gift, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.rv_first_recharge_price;
                        RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_first_recharge_price, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt2 != null) {
                            return new akeqsjxt.ivhgbltu(constraintLayoutInflate, group, textViewIcdkqoxt, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final FirstChargeViewModel ircdkpjt() {
        return (FirstChargeViewModel) this.f٧٣٨٠ikhwpfjl.getValue();
    }

    public final void mdkepoxu() {
        final FirstChargeViewModel firstChargeViewModelIrcdkpjt = ircdkpjt();
        firstChargeViewModelIrcdkpjt.rayksgxt(true);
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().rmkhwesl(), new irckwqgf.rmykpgbt<akwqpsfx<FirstRechargeResponse>, kotlin.cdhnwfbx>() { // from class: com.example.common.view.dialog.FirstChargeViewModel$getFirstRechargeInfo$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                imynpbxt imynpbxtVar;
                akwqpsfx akwqpsfxVar = (akwqpsfx) obj;
                List<rcmqpgjt.icdkqoxt> listVmkneqpo = null;
                FirstRechargeResponse firstRechargeResponse = akwqpsfxVar != null ? (FirstRechargeResponse) akwqpsfxVar.cmnpsoju() : null;
                FirstChargeViewModel firstChargeViewModel = firstChargeViewModelIrcdkpjt;
                firstChargeViewModel.f٧٣٩٤irdyhqob = firstRechargeResponse;
                firstChargeViewModel.f٧٣٩٢cmdkheqj = 0;
                imynpbxt imynpbxtVar2 = firstRechargeResponse != null ? (imynpbxt) kotlin.collections.neqsfblt.rmkwqpsb(firstRechargeResponse) : null;
                if (imynpbxtVar2 != null) {
                    imynpbxtVar2.ivramyku(Boolean.TRUE);
                }
                firstChargeViewModel.f٧٣٩٥ivramyku.ihpsofjb(firstChargeViewModel.f٧٣٩٤irdyhqob);
                androidx.lifecycle.rweobxtu<List<rcmqpgjt.icdkqoxt>> rweobxtuVar = firstChargeViewModel.f٧٣٩١adhwqgfj;
                FirstRechargeResponse firstRechargeResponse2 = firstChargeViewModel.f٧٣٩٤irdyhqob;
                if (firstRechargeResponse2 != null && (imynpbxtVar = (imynpbxt) kotlin.collections.neqsfblt.ivhgbltu(firstRechargeResponse2, firstChargeViewModel.f٧٣٩٢cmdkheqj)) != null) {
                    listVmkneqpo = imynpbxtVar.vmkneqpo();
                }
                rweobxtuVar.ihpsofjb(listVmkneqpo);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, (irckwqgf.cdhnwfbx) null, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.view.dialog.FirstChargeViewModel$getFirstRechargeInfo$2
            {
                super(0);
            }

            public final Object invoke() {
                firstChargeViewModelIrcdkpjt.rayksgxt(false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, true, (Long) null, 50), firstChargeViewModelIrcdkpjt.f٦٨٥٢rayksgxt);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) throws IllegalStateException, IllegalArgumentException {
        FirstChargeViewModel firstChargeViewModelIrcdkpjt = ircdkpjt();
        firstChargeViewModelIrcdkpjt.f٧٣٩٨vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.example.common.view.dialog.FirstChargeFragment.setLiveDataObserve.1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                FirstChargeFragment.this.rmykpgbt(((Boolean) obj).booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().f٧٣٩٥ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<FirstRechargeResponse, kotlin.cdhnwfbx>() { // from class: com.example.common.view.dialog.FirstChargeFragment.setLiveDataObserve.2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                FirstRechargeResponse firstRechargeResponse = (FirstRechargeResponse) obj;
                FirstChargePriceAdapter firstChargePriceAdapter = FirstChargeFragment.this.f٧٣٨٢vrmdykex;
                if (firstChargePriceAdapter != null) {
                    firstChargePriceAdapter.vmnepjlt(firstRechargeResponse);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().f٧٣٩١adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rcmqpgjt.icdkqoxt>, kotlin.cdhnwfbx>() { // from class: com.example.common.view.dialog.FirstChargeFragment.setLiveDataObserve.3
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                List list = (List) obj;
                FirstChargeGiftAdapter firstChargeGiftAdapter = FirstChargeFragment.this.f٧٣٨١irdyhqob;
                if (firstChargeGiftAdapter != null) {
                    firstChargeGiftAdapter.vmnepjlt(list);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        FirstChargeViewModel firstChargeViewModelIrcdkpjt2 = ircdkpjt();
        firstChargeViewModelIrcdkpjt2.f٧٣٩٣ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Purchase, kotlin.cdhnwfbx>() { // from class: com.example.common.view.dialog.FirstChargeFragment.setLiveDataObserve.4
            {
                super(1);
            }

            public final Object invoke(Object obj) throws IllegalStateException {
                Purchase purchase = (Purchase) obj;
                if (purchase != null) {
                    L.adhwqgfj("首充", "检查支付状态:" + purchase.rayksgxt());
                    if (purchase.rayksgxt() == 1) {
                        BaseFragment baseFragment = FirstChargeFragment.this;
                        if (baseFragment.isAdded() && baseFragment.getActivity() != null) {
                            L.adhwqgfj("首充", "开始派币");
                            FragmentManager parentFragmentManager = baseFragment.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            String strCmnpsoju = purchase.cmnpsoju();
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("PayOrderStatusDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/pay_order_state", "orderId", strCmnpsoju, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "PayOrderStatusDialog");
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vcdkgjlt() {
        FirstChargePriceAdapter firstChargePriceAdapter = this.f٧٣٨٢vrmdykex;
        if (firstChargePriceAdapter != null) {
            firstChargePriceAdapter.f٦٧٥٣irdyhqob = new ihpsofjb(this);
        }
        akeqsjxt.ivhgbltu ivhgbltuVarVrahqpbl = vrahqpbl();
        ivhgbltuVarVrahqpbl.ameqpsol.setOnClickListener(new vrdkhpbx(0, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vknwsglu() throws IllegalStateException, IllegalArgumentException {
        UserBean.f٨٢٩٦rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol != null && userBeanAmeqpsol.rkepsjbu()) {
            hnqsgjbt.adhwqgfj(vrahqpbl().cmnpsoju, false);
        }
        this.f٧٣٨٢vrmdykex = new FirstChargePriceAdapter(((com.example.common.utils.ikhwpfjl.ameqpsol() * 245) / 375) / 3);
        this.f٧٣٨١irdyhqob = new FirstChargeGiftAdapter();
        akeqsjxt.ivhgbltu ivhgbltuVarVrahqpbl = vrahqpbl();
        ivhgbltuVarVrahqpbl.ivramyku.setLayoutManager(new LinearLayoutManager(requireActivity(), 0, false));
        vrahqpbl().ivramyku.setAdapter(this.f٧٣٨٢vrmdykex);
        akeqsjxt.ivhgbltu ivhgbltuVarVrahqpbl2 = vrahqpbl();
        ivhgbltuVarVrahqpbl2.rayksgxt.setLayoutManager(new GridLayoutManager(requireActivity(), 3));
        vrahqpbl().rayksgxt.setAdapter(this.f٧٣٨١irdyhqob);
        akeqsjxt.ivhgbltu ivhgbltuVarVrahqpbl3 = vrahqpbl();
        ivhgbltuVarVrahqpbl3.rayksgxt.addItemDecoration(new com.example.common.utils.ircmdwst(3, com.example.common.utils.ikhwpfjl.vmkneqpo(6.0f), true));
    }
}