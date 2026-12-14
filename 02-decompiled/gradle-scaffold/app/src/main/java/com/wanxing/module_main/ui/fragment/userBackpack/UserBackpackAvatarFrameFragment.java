package com.wanxing.module_main.ui.fragment.userBackpack;

import android.R;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.rcmdsgjl;
import com.net.retrofit.bean.BuyBaseResponse;
import com.net.retrofit.bean.MallBean;
import com.wanxing.module_main.contract.ResourceGoodsType;
import com.wanxing.module_main.ui.viewmodel.userBackpack.UserBackpackViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.cdhnwfbx;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import org.greenrobot.eventbus.ThreadMode;
import radynpso.icmykgfx;
import rmkpgoxt.irdyhqob;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: voiceroom
 */

public final class UserBackpackAvatarFrameFragment extends BaseBackFragment<icmykgfx> {
    public MallBean irdyhqob;
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserBackpackViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<androidx.lifecycle.icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final androidx.lifecycle.icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$adapter$2
        @Override // irckwqgf.vmkneqpo
        public final com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol invoke() {
            return new com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol();
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return icmykgfx.vmkneqpo(layoutInflater);
    }

    @Override // com.wanxing.module_main.ui.fragment.userBackpack.BaseBackFragment
    public final void ircdkpjt() {
        vakesoft().ivramyku();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        vakesoft().ihpsofjb.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    String strRayksgxt = mallBean2.rayksgxt();
                    ResourceGoodsType.vmkneqpo vmkneqpoVar = ResourceGoodsType.ikhwpfjl;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strRayksgxt, "AVATAR_FRAME")) {
                        UserBackpackAvatarFrameFragment userBackpackAvatarFrameFragment = this.rayksgxt;
                        int i = 0;
                        int i2 = -1;
                        for (Object obj : userBackpackAvatarFrameFragment.vayhefxu().rayksgxt) {
                            int i3 = i + 1;
                            if (i < 0) {
                                rachnptu.irdyhqob();
                                throw null;
                            }
                            MallBean mallBean3 = (MallBean) obj;
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean3 != null ? mallBean3.getId() : null, mallBean2.getId())) {
                                if (mallBean3 != null) {
                                    mallBean3.rweobxtu();
                                }
                                i2 = i;
                            }
                            i = i3;
                        }
                        if (i2 != -1) {
                            userBackpackAvatarFrameFragment.vayhefxu().notifyDataSetChanged();
                        }
                    }
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ArrayList<MallBean>, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initData$2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(ArrayList<MallBean> arrayList) {
                ArrayList<MallBean> arrayList2 = arrayList;
                if (arrayList2 != null && (!arrayList2.isEmpty())) {
                    arrayList2.add(0, (Object) null);
                }
                UserBackpackAvatarFrameFragment userBackpackAvatarFrameFragment = this.rayksgxt;
                com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol ameqpsolVarVayhefxu = userBackpackAvatarFrameFragment.vayhefxu();
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                ameqpsolVarVayhefxu.vmkneqpo(arrayList2);
                ((icmykgfx) userBackpackAvatarFrameFragment.vrahqpbl()).ivramyku.setItemViewCacheSize(userBackpackAvatarFrameFragment.vayhefxu().rayksgxt.size());
                if (userBackpackAvatarFrameFragment.vayhefxu().rayksgxt.isEmpty()) {
                    ((icmykgfx) userBackpackAvatarFrameFragment.vrahqpbl()).rayksgxt.setVisibility(0);
                } else {
                    ((icmykgfx) userBackpackAvatarFrameFragment.vrahqpbl()).rayksgxt.setVisibility(8);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(BuyBaseResponse event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        String strVmkneqpo = event.vmkneqpo();
        ResourceGoodsType.vmkneqpo vmkneqpoVar = ResourceGoodsType.ikhwpfjl;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "AVATAR_FRAME")) {
            int iIndexOf = -1;
            for (MallBean mallBean : vayhefxu().rayksgxt) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(event.ameqpsol(), mallBean != null ? mallBean.getId() : null)) {
                    if (mallBean != null) {
                        mallBean.rkepsjbu(event.rayksgxt());
                    }
                    if (mallBean != null) {
                        mallBean.rmkwqpsb(event.cmnpsoju());
                    }
                    iIndexOf = vayhefxu().rayksgxt.indexOf(mallBean);
                    String id = mallBean != null ? mallBean.getId() : null;
                    MallBean mallBean2 = this.irdyhqob;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, mallBean2 != null ? mallBean2.getId() : null)) {
                        this.irdyhqob = mallBean;
                        ryqsgofu();
                    }
                }
            }
            if (iIndexOf != -1) {
                vayhefxu().notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ryqsgofu() {
        boolean z;
        String string;
        if (this.irdyhqob == null) {
            ((icmykgfx) vrahqpbl()).ameqpsol.setVisibility(8);
            return;
        }
        ((icmykgfx) vrahqpbl()).ameqpsol.setVisibility(0);
        icmykgfx icmykgfxVar = (icmykgfx) vrahqpbl();
        MallBean mallBean = this.irdyhqob;
        icmykgfxVar.vrmdykex.setEnabled(!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean != null ? mallBean.irdyhqob() : null, "YES"));
        icmykgfx icmykgfxVar2 = (icmykgfx) vrahqpbl();
        MallBean mallBean2 = this.irdyhqob;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean2 != null ? mallBean2.ivramyku() : null, "YES")) {
            MallBean mallBean3 = this.irdyhqob;
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean3 != null ? mallBean3.cdhnwfbx() : null, "UP")) {
                MallBean mallBean4 = this.irdyhqob;
                z = kotlin.text.rachnptu.rmdnweqx(mallBean4 != null ? mallBean4.ikhwpfjl() : null, "EXPIRE", false);
            }
        }
        icmykgfxVar2.ikhwpfjl.setEnabled(z);
        icmykgfx icmykgfxVar3 = (icmykgfx) vrahqpbl();
        MallBean mallBean5 = this.irdyhqob;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean5 != null ? mallBean5.ivramyku() : null, "YES")) {
            MallBean mallBean6 = this.irdyhqob;
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean6 != null ? mallBean6.cdhnwfbx() : null, "UP")) {
                MallBean mallBean7 = this.irdyhqob;
                if (kotlin.text.rachnptu.rmdnweqx(mallBean7 != null ? mallBean7.ikhwpfjl() : null, "EXPIRE", false)) {
                    string = getString(R.string.text_renew);
                } else {
                    string = getString(R.string.text_no_renew);
                }
            } else {
                string = getString(R.string.text_no_renew);
            }
        } else {
            string = getString(R.string.text_no_renew);
        }
        icmykgfxVar3.ikhwpfjl.setText(string);
        irmysgfb(((icmykgfx) vrahqpbl()).adhwqgfj, this.irdyhqob);
    }

    public final UserBackpackViewModel vakesoft() {
        return (UserBackpackViewModel) this.vrmdykex.getValue();
    }

    public final com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol vayhefxu() {
        return (com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol) this.cmdkheqj.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.wanxing.module_main.ui.adapter.userBackpack.ameqpsol ameqpsolVarVayhefxu = vayhefxu();
        com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo vmkneqpoVar = new com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initListener$1
            @Override // com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo
            public final void ameqpsol(MallBean mallBean) {
                if (mallBean != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean.ircmdwst(), Boolean.TRUE) : false) {
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(mallBean, "mallBean");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/activity/resourcePreview").withSerializable("mallBean", mallBean).navigation();
                }
            }

            @Override // com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo
            public final void cmnpsoju(MallBean mallBean) {
                UserBackpackAvatarFrameFragment userBackpackAvatarFrameFragment = this.vmkneqpo;
                if (mallBean != null && mallBean.rcmdsgjl()) {
                    userBackpackAvatarFrameFragment.vakesoft().ihpsofjb(mallBean, "AVATAR_FRAME");
                }
                if (mallBean != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mallBean.ircmdwst(), Boolean.TRUE) : false) {
                    return;
                }
                for (MallBean mallBean2 : userBackpackAvatarFrameFragment.vayhefxu().rayksgxt) {
                    if (mallBean2 != null) {
                        mallBean2.icdkqoxt(Boolean.FALSE);
                    }
                }
                if (mallBean != null) {
                    mallBean.icdkqoxt(Boolean.TRUE);
                }
                userBackpackAvatarFrameFragment.irdyhqob = mallBean;
                userBackpackAvatarFrameFragment.ryqsgofu();
                userBackpackAvatarFrameFragment.vayhefxu().notifyDataSetChanged();
            }

            @Override // com.wanxing.module_main.ui.adapter.userBackpack.vmkneqpo
            public final void vmkneqpo() {
                final UserBackpackAvatarFrameFragment userBackpackAvatarFrameFragment = this.vmkneqpo;
                MallBean mallBean = null;
                for (MallBean mallBean2 : userBackpackAvatarFrameFragment.vayhefxu().rayksgxt) {
                    if (mallBean2 != null) {
                        mallBean2.icdkqoxt(Boolean.FALSE);
                    }
                    String strIrdyhqob = mallBean2 != null ? mallBean2.irdyhqob() : null;
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIrdyhqob, "YES")) {
                        mallBean = mallBean2;
                    }
                }
                if (mallBean != null) {
                    userBackpackAvatarFrameFragment.rmykpgbt(true);
                    userBackpackAvatarFrameFragment.vakesoft().vrdkhpbx(mallBean, "AVATAR_FRAME", new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initListener$1$onCancelWearing$2$1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final cdhnwfbx invoke() {
                            userBackpackAvatarFrameFragment.rmykpgbt(false);
                            return cdhnwfbx.vmkneqpo;
                        }
                    }, new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initListener$1$onCancelWearing$2$2
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final cdhnwfbx invoke() {
                            for (MallBean mallBean3 : userBackpackAvatarFrameFragment.vayhefxu().rayksgxt) {
                                if (mallBean3 != null) {
                                    mallBean3.ivhgbltu("NO");
                                }
                            }
                            return cdhnwfbx.vmkneqpo;
                        }
                    });
                }
                userBackpackAvatarFrameFragment.irdyhqob = null;
                userBackpackAvatarFrameFragment.ryqsgofu();
                userBackpackAvatarFrameFragment.vayhefxu().notifyDataSetChanged();
            }
        };
        ameqpsolVarVayhefxu.getClass();
        ameqpsolVarVayhefxu.ivramyku = vmkneqpoVar;
        icmykgfx icmykgfxVar = (icmykgfx) vrahqpbl();
        final int i = 1;
        icmykgfxVar.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.userBackpack.vmkneqpo
            public final /* synthetic */ UserBackpackAvatarFrameFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        final UserBackpackAvatarFrameFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.rmykpgbt(true);
                        this$0.vakesoft().vrdkhpbx(this$0.irdyhqob, "AVATAR_FRAME", new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initListener$3$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                this$0.rmykpgbt(false);
                                return cdhnwfbx.vmkneqpo;
                            }
                        }, new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initListener$3$2
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                UserBackpackAvatarFrameFragment userBackpackAvatarFrameFragment = this$0;
                                for (MallBean mallBean : userBackpackAvatarFrameFragment.vayhefxu().rayksgxt) {
                                    String id = mallBean != null ? mallBean.getId() : null;
                                    MallBean mallBean2 = userBackpackAvatarFrameFragment.irdyhqob;
                                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, mallBean2 != null ? mallBean2.getId() : null)) {
                                        if (mallBean != null) {
                                            mallBean.ivhgbltu("YES");
                                        }
                                        MallBean mallBean3 = userBackpackAvatarFrameFragment.irdyhqob;
                                        if (mallBean3 != null) {
                                            mallBean3.ivhgbltu("YES");
                                        }
                                        userBackpackAvatarFrameFragment.ryqsgofu();
                                    } else if (mallBean != null) {
                                        mallBean.ivhgbltu("NO");
                                    }
                                }
                                return cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        UserBackpackAvatarFrameFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        MallBean mallBean = this$1.irdyhqob;
                        if (mallBean != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/dialog/bugGoods").withSerializable("mallBean", mallBean).navigation();
                            kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager = this$1.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager, "userBackpackBuyGoods");
                        }
                        break;
                }
            }
        });
        icmykgfx icmykgfxVar2 = (icmykgfx) vrahqpbl();
        final int i2 = 0;
        icmykgfxVar2.vrmdykex.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.userBackpack.vmkneqpo
            public final /* synthetic */ UserBackpackAvatarFrameFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        final UserBackpackAvatarFrameFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.rmykpgbt(true);
                        this$0.vakesoft().vrdkhpbx(this$0.irdyhqob, "AVATAR_FRAME", new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initListener$3$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                this$0.rmykpgbt(false);
                                return cdhnwfbx.vmkneqpo;
                            }
                        }, new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment$initListener$3$2
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final cdhnwfbx invoke() {
                                UserBackpackAvatarFrameFragment userBackpackAvatarFrameFragment = this$0;
                                for (MallBean mallBean : userBackpackAvatarFrameFragment.vayhefxu().rayksgxt) {
                                    String id = mallBean != null ? mallBean.getId() : null;
                                    MallBean mallBean2 = userBackpackAvatarFrameFragment.irdyhqob;
                                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, mallBean2 != null ? mallBean2.getId() : null)) {
                                        if (mallBean != null) {
                                            mallBean.ivhgbltu("YES");
                                        }
                                        MallBean mallBean3 = userBackpackAvatarFrameFragment.irdyhqob;
                                        if (mallBean3 != null) {
                                            mallBean3.ivhgbltu("YES");
                                        }
                                        userBackpackAvatarFrameFragment.ryqsgofu();
                                    } else if (mallBean != null) {
                                        mallBean.ivhgbltu("NO");
                                    }
                                }
                                return cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        UserBackpackAvatarFrameFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        MallBean mallBean = this$1.irdyhqob;
                        if (mallBean != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/dialog/bugGoods").withSerializable("mallBean", mallBean).navigation();
                            kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager = this$1.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager, "userBackpackBuyGoods");
                        }
                        break;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Window window;
        View decorView;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            ViewGroup viewGroupFindViewById = decorView.findViewById(R.id.content);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(viewGroupFindViewById, "decorView.findViewById(android.R.id.content)");
            ((icmykgfx) vrahqpbl()).cmnpsoju.cmnpsoju(Color.parseColor("#99141414"));
            com.example.common.utils.ameqpsol.vmkneqpo(((icmykgfx) vrahqpbl()).cmnpsoju, viewGroupFindViewById);
        }
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        ((icmykgfx) vrahqpbl()).ivramyku.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        ((icmykgfx) vrahqpbl()).ivramyku.addItemDecoration(new com.wanxing.module_main.ui.adapter.vmkneqpo(vayhefxu()));
        ((icmykgfx) vrahqpbl()).ivramyku.setAdapter(vayhefxu());
    }
}