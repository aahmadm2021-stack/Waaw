package com.wanxing.module_main.ui.fragment.userBackpack;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.MallBean;
import com.wanxing.module_main.contract.ResourceGoodsType;
import com.wanxing.module_main.ui.viewmodel.userBackpack.UserBackpackViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import org.greenrobot.eventbus.ThreadMode;
import radynpso.cmhnepox;
import rmkpgoxt.irdyhqob;

public final class UserBackpackIdCardFragment extends BaseBackFragment<cmhnepox> {
    public MallBean irdyhqob;
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserBackpackViewModel.class), new irckwqgf.vmkneqpo<androidx.lifecycle.cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackIdCardFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final androidx.lifecycle.cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackIdCardFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackIdCardFragment$adapter$2
        @Override // irckwqgf.vmkneqpo
        public final com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol invoke() {
            return new com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol();
        }
    });

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo implements com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo {
        public vmkneqpo() {
        }

        @Override // com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo
        public final void ameqpsol(MallBean mallBean) {
            if (mallBean != null ? cdhnwfbx.vmkneqpo(mallBean.ircmdwst(), Boolean.TRUE) : false) {
                cdhnwfbx.adhwqgfj(mallBean, "mallBean");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/activity/resourcePreview").withSerializable("mallBean", mallBean).navigation();
            }
        }

        @Override // com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo
        public final void cmnpsoju(MallBean mallBean) {
            UserBackpackIdCardFragment userBackpackIdCardFragment = UserBackpackIdCardFragment.this;
            if (mallBean != null && mallBean.rcmdsgjl()) {
                ((UserBackpackViewModel) userBackpackIdCardFragment.vrmdykex.getValue()).ihpsofjb(mallBean, "CUTE_ID_CARD");
            }
            if (mallBean != null ? cdhnwfbx.vmkneqpo(mallBean.ircmdwst(), Boolean.TRUE) : false) {
                return;
            }
            for (MallBean mallBean2 : userBackpackIdCardFragment.vayhefxu().rayksgxt) {
                if (mallBean2 != null) {
                    mallBean2.icdkqoxt(Boolean.FALSE);
                }
            }
            if (mallBean != null) {
                mallBean.icdkqoxt(Boolean.TRUE);
            }
            userBackpackIdCardFragment.irdyhqob = mallBean;
            userBackpackIdCardFragment.vakesoft();
            userBackpackIdCardFragment.vayhefxu().notifyDataSetChanged();
        }

        @Override // com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo
        public final void vmkneqpo() {
            UserBackpackIdCardFragment userBackpackIdCardFragment = UserBackpackIdCardFragment.this;
            for (MallBean mallBean : userBackpackIdCardFragment.vayhefxu().rayksgxt) {
                if (mallBean != null) {
                    mallBean.icdkqoxt(Boolean.FALSE);
                }
            }
            userBackpackIdCardFragment.irdyhqob = null;
            userBackpackIdCardFragment.vakesoft();
            userBackpackIdCardFragment.vayhefxu().notifyDataSetChanged();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_user_backpack_id_card, (ViewGroup) null, false);
        int i = R.id.cl_user_backpack_fragment_buy;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_backpack_fragment_buy, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.cl_user_backpack_fragment_empty;
            ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_backpack_fragment_empty, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt2 != null) {
                i = R.id.iv_user_backpack_fragment_empty;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_backpack_fragment_empty, constraintLayoutInflate) != null) {
                    i = R.id.rv_user_backpack_fragment_list;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_backpack_fragment_list, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.tv_user_backpack_expiration_time;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_backpack_expiration_time, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_user_backpack_give;
                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_backpack_give, constraintLayoutInflate);
                            if (textViewIcdkqoxt2 != null) {
                                i = R.id.tv_user_backpack_use;
                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_backpack_use, constraintLayoutInflate);
                                if (textViewIcdkqoxt3 != null) {
                                    return new cmhnepox(constraintLayoutInflate, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.wanxing.module_main.ui.fragment.userBackpack.BaseBackFragment
    public final void ircdkpjt() {
        ((UserBackpackViewModel) this.vrmdykex.getValue()).vrmdykex();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((UserBackpackViewModel) viewModelLazy.getValue()).ihpsofjb.adhwqgfj(this, new cmnpsoju(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackIdCardFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    String strRayksgxt = mallBean2.rayksgxt();
                    ResourceGoodsType.vmkneqpo vmkneqpoVar = ResourceGoodsType.ikhwpfjl;
                    if (cdhnwfbx.vmkneqpo(strRayksgxt, "CUTE_ID_CARD")) {
                        UserBackpackIdCardFragment userBackpackIdCardFragment = this.rayksgxt;
                        int i = 0;
                        int i2 = -1;
                        for (Object obj : userBackpackIdCardFragment.vayhefxu().rayksgxt) {
                            int i3 = i + 1;
                            if (i < 0) {
                                rachnptu.irdyhqob();
                                throw null;
                            }
                            MallBean mallBean3 = (MallBean) obj;
                            if (cdhnwfbx.vmkneqpo(mallBean3 != null ? mallBean3.getId() : null, mallBean2.getId())) {
                                if (mallBean3 != null) {
                                    mallBean3.rweobxtu();
                                }
                                i2 = i;
                            }
                            i = i3;
                        }
                        if (i2 != -1) {
                            userBackpackIdCardFragment.vayhefxu().notifyDataSetChanged();
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((UserBackpackViewModel) viewModelLazy.getValue()).rmdnweqx.adhwqgfj(this, new cmnpsoju(new rmykpgbt<ArrayList<MallBean>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackIdCardFragment$initData$2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ArrayList<MallBean> arrayList) {
                ArrayList<MallBean> arrayList2 = arrayList;
                UserBackpackIdCardFragment userBackpackIdCardFragment = this.rayksgxt;
                if (arrayList2 != null && (!arrayList2.isEmpty())) {
                    userBackpackIdCardFragment.vayhefxu().vmkneqpo(arrayList2);
                }
                ((cmhnepox) userBackpackIdCardFragment.vrahqpbl()).rayksgxt.setItemViewCacheSize(userBackpackIdCardFragment.vayhefxu().rayksgxt.size());
                if (userBackpackIdCardFragment.vayhefxu().rayksgxt.isEmpty()) {
                    ((cmhnepox) userBackpackIdCardFragment.vrahqpbl()).ameqpsol.setVisibility(0);
                } else {
                    ((cmhnepox) userBackpackIdCardFragment.vrahqpbl()).ameqpsol.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(MallBean event) {
        cdhnwfbx.adhwqgfj(event, "event");
        String strRayksgxt = event.rayksgxt();
        ResourceGoodsType.vmkneqpo vmkneqpoVar = ResourceGoodsType.ikhwpfjl;
        if (cdhnwfbx.vmkneqpo(strRayksgxt, "CUTE_ID_CARD")) {
            int iIndexOf = -1;
            for (MallBean mallBean : vayhefxu().rayksgxt) {
                if (cdhnwfbx.vmkneqpo(event.getId(), mallBean != null ? mallBean.getId() : null)) {
                    iIndexOf = vayhefxu().rayksgxt.indexOf(mallBean);
                    String id = mallBean != null ? mallBean.getId() : null;
                    MallBean mallBean2 = this.irdyhqob;
                    if (cdhnwfbx.vmkneqpo(id, mallBean2 != null ? mallBean2.getId() : null)) {
                        this.irdyhqob = null;
                        vakesoft();
                    }
                    vayhefxu().rayksgxt.remove(iIndexOf);
                }
            }
            if (iIndexOf != -1) {
                vayhefxu().notifyDataSetChanged();
            }
            if (vayhefxu().rayksgxt.isEmpty()) {
                ((cmhnepox) vrahqpbl()).ameqpsol.setVisibility(0);
            } else {
                ((cmhnepox) vrahqpbl()).ameqpsol.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vakesoft() {
        if (this.irdyhqob == null) {
            ((cmhnepox) vrahqpbl()).cmnpsoju.setVisibility(8);
            return;
        }
        cmhnepox cmhnepoxVar = (cmhnepox) vrahqpbl();
        MallBean mallBean = this.irdyhqob;
        cmhnepoxVar.adhwqgfj.setEnabled((mallBean == null || mallBean.myweqsfj()) ? false : true);
        ((cmhnepox) vrahqpbl()).cmnpsoju.setVisibility(0);
        irmysgfb(((cmhnepox) vrahqpbl()).ivramyku, this.irdyhqob);
    }

    public final com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol vayhefxu() {
        return (com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol) this.cmdkheqj.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol ameqpsolVarVayhefxu = vayhefxu();
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        ameqpsolVarVayhefxu.getClass();
        ameqpsolVarVayhefxu.ivramyku = vmkneqpoVar;
        cmhnepox cmhnepoxVar = (cmhnepox) vrahqpbl();
        final int i = 0;
        cmhnepoxVar.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.userBackpack.rayksgxt
            public final /* synthetic */ UserBackpackIdCardFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        UserBackpackIdCardFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        MallBean mallBean = this$0.irdyhqob;
                        if (mallBean != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/dialog/useIdCard").withSerializable("mallBean", mallBean).navigation();
                            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager, "UseIdCardDialog");
                        }
                        break;
                    default:
                        UserBackpackIdCardFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        MallBean mallBean2 = this$1.irdyhqob;
                        if (mallBean2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation2 = imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/dialog/giveIdCard").withSerializable("mallBean", mallBean2).navigation();
                            cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$1.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx((DialogFragment) objNavigation2, parentFragmentManager2, "UserGiveIdCardDialog");
                        }
                        break;
                }
            }
        });
        cmhnepox cmhnepoxVar2 = (cmhnepox) vrahqpbl();
        final int i2 = 1;
        cmhnepoxVar2.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.userBackpack.rayksgxt
            public final /* synthetic */ UserBackpackIdCardFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        UserBackpackIdCardFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        MallBean mallBean = this$0.irdyhqob;
                        if (mallBean != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/dialog/useIdCard").withSerializable("mallBean", mallBean).navigation();
                            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager, "UseIdCardDialog");
                        }
                        break;
                    default:
                        UserBackpackIdCardFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        MallBean mallBean2 = this$1.irdyhqob;
                        if (mallBean2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation2 = imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/dialog/giveIdCard").withSerializable("mallBean", mallBean2).navigation();
                            cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$1.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx((DialogFragment) objNavigation2, parentFragmentManager2, "UserGiveIdCardDialog");
                        }
                        break;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        cmhnepox cmhnepoxVar = (cmhnepox) vrahqpbl();
        cmhnepoxVar.rayksgxt.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        cmhnepox cmhnepoxVar2 = (cmhnepox) vrahqpbl();
        cmhnepoxVar2.rayksgxt.addItemDecoration(new com.wanxing.module_main.ui.adapter.vmkneqpo(vayhefxu()));
        ((cmhnepox) vrahqpbl()).rayksgxt.setAdapter(vayhefxu());
    }
}