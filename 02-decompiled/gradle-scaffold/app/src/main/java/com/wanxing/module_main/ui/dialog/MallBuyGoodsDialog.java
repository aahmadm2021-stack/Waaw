package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.AvatarView;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.BuyBaseResponse;
import com.net.retrofit.bean.MallBean;
import com.net.retrofit.bean.Price;
import com.wanxing.module_main.contract.ResourceGoodsType;
import com.wanxing.module_main.ui.adapter.MallBuyGoodsSkuAdapter;
import com.wanxing.module_main.ui.viewmodel.MallBuyViewModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import radynpso.rweobxtu;
import rcmqpgjt.cdykhepx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Self / Owner View Signals: wallet, wallet_click_view
 * Domain Role Signals: voiceroom
 */

public final class MallBuyGoodsDialog extends BaseDialogFragment<rweobxtu> {
    public final ViewModelLazy adhwqgfj;
    public final kotlin.rayksgxt ikhwpfjl;
    public final MallBuyGoodsSkuAdapter ivramyku = new MallBuyGoodsSkuAdapter();
    public MallBean rayksgxt;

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

    public MallBuyGoodsDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MallBuyViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog$special$$inlined$viewModels$default$2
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
        this.ikhwpfjl = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<BaseLoadingDialog>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog$loadingDialog$2
            @Override // irckwqgf.vmkneqpo
            public final BaseLoadingDialog invoke() {
                return new BaseLoadingDialog(false, 1, (kotlin.jvm.internal.rmykpgbt) null);
            }
        });
    }

    public static void vrahqpbl(MallBuyGoodsDialog mallBuyGoodsDialog, int i) {
        List listRmykpgbt;
        MallBean mallBean = mallBuyGoodsDialog.rayksgxt;
        Price price = (mallBean == null || (listRmykpgbt = mallBean.rmykpgbt()) == null) ? null : (Price) kotlin.collections.neqsfblt.ivhgbltu(listRmykpgbt, i);
        MallBuyGoodsSkuAdapter mallBuyGoodsSkuAdapter = mallBuyGoodsDialog.ivramyku;
        mallBuyGoodsSkuAdapter.iramdesf = price;
        mallBuyGoodsSkuAdapter.notifyDataSetChanged();
        TextView textView = ((rweobxtu) ((BaseDialogFragment) mallBuyGoodsDialog).mBinding).cmdkheqj;
        Price price2 = mallBuyGoodsSkuAdapter.iramdesf;
        textView.setText(price2 != null ? price2.cmnpsoju() : null);
    }

    public final void bindData() {
        List listRmykpgbt;
        List listRmykpgbt2;
        Price price;
        Bundle arguments = getArguments();
        Price price2 = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("mallBean") : null;
        MallBean mallBean = serializable instanceof MallBean ? (MallBean) serializable : null;
        this.rayksgxt = mallBean;
        String strRayksgxt = mallBean != null ? mallBean.rayksgxt() : null;
        ResourceGoodsType.vmkneqpo vmkneqpoVar = ResourceGoodsType.ikhwpfjl;
        if (cdhnwfbx.vmkneqpo(strRayksgxt, "AVATAR_FRAME")) {
            float f = 162;
            myweqsfj.rmykpgbt(((rweobxtu) ((BaseDialogFragment) this).mBinding).adhwqgfj, (String) null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            AvatarView avatarView = ((rweobxtu) ((BaseDialogFragment) this).mBinding).cmnpsoju;
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            String avatar = userBeanAmeqpsol != null ? userBeanAmeqpsol.getAvatar() : null;
            MallBean mallBean2 = this.rayksgxt;
            String strVryhnwqf = mallBean2 != null ? mallBean2.vryhnwqf() : null;
            MallBean mallBean3 = this.rayksgxt;
            Boolean boolCmnpsoju = mallBean3 != null ? mallBean3.cmnpsoju() : null;
            UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
            AvatarView.rayksgxt(avatarView, avatar, strVryhnwqf, boolCmnpsoju, userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.rachnptu() : null, 48);
            hnqsgjbt.adhwqgfj(((rweobxtu) ((BaseDialogFragment) this).mBinding).ivramyku, false);
        } else {
            ImageView imageView = ((rweobxtu) ((BaseDialogFragment) this).mBinding).adhwqgfj;
            MallBean mallBean4 = this.rayksgxt;
            float f2 = 162;
            myweqsfj.rmykpgbt(imageView, mallBean4 != null ? mallBean4.rachnptu() : null, iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2), 0);
            ((rweobxtu) ((BaseDialogFragment) this).mBinding).cmnpsoju.vmkneqpo();
            hnqsgjbt.adhwqgfj(((rweobxtu) ((BaseDialogFragment) this).mBinding).ivramyku, true);
        }
        TextView textView = ((rweobxtu) ((BaseDialogFragment) this).mBinding).irdyhqob;
        MallBean mallBean5 = this.rayksgxt;
        textView.setText(mallBean5 != null ? mallBean5.cmdkheqj() : null);
        TextView textView2 = ((rweobxtu) ((BaseDialogFragment) this).mBinding).cmdkheqj;
        MallBean mallBean6 = this.rayksgxt;
        textView2.setText((mallBean6 == null || (listRmykpgbt2 = mallBean6.rmykpgbt()) == null || (price = (Price) kotlin.collections.neqsfblt.rmkwqpsb(listRmykpgbt2)) == null) ? null : price.cmnpsoju());
        ((rweobxtu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setLayoutManager(new GridLayoutManager(getContext(), 3));
        RecyclerView recyclerView = ((rweobxtu) ((BaseDialogFragment) this).mBinding).ikhwpfjl;
        MallBuyGoodsSkuAdapter mallBuyGoodsSkuAdapter = this.ivramyku;
        recyclerView.setAdapter(mallBuyGoodsSkuAdapter);
        MallBean mallBean7 = this.rayksgxt;
        mallBuyGoodsSkuAdapter.vmnepjlt(mallBean7 != null ? mallBean7.rmykpgbt() : null);
        MallBean mallBean8 = this.rayksgxt;
        if (mallBean8 != null && (listRmykpgbt = mallBean8.rmykpgbt()) != null) {
            price2 = (Price) kotlin.collections.neqsfblt.rmkwqpsb(listRmykpgbt);
        }
        mallBuyGoodsSkuAdapter.iramdesf = price2;
        mallBuyGoodsSkuAdapter.notifyDataSetChanged();
        ((com.chad.library.adapter.base.vmkneqpo) mallBuyGoodsSkuAdapter).irdyhqob = new cmnpsoju(this, 2);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rweobxtu) ((BaseDialogFragment) this).mBinding).vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String id;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                MallBuyGoodsDialog mallBuyGoodsDialog = MallBuyGoodsDialog.this;
                Price price3 = mallBuyGoodsDialog.ivramyku.iramdesf;
                if (price3 != null && (id = price3.getId()) != null) {
                    mallBuyGoodsDialog.mdkepoxu().rayksgxt(id);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rweobxtu) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                MallBean mallBean9 = MallBuyGoodsDialog.this.rayksgxt;
                if (mallBean9 != null) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/activity/resourcePreview").withSerializable("mallBean", mallBean9).navigation();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rweobxtu) ((BaseDialogFragment) this).mBinding).rmykpgbt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 0).navigation();
                MallBuyGoodsDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        mdkepoxu().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                ((rweobxtu) ((BaseDialogFragment) MallBuyGoodsDialog.this).mBinding).rmdnweqx.setText(cdykhepxVar.ameqpsol());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                cdhnwfbx.ivramyku(it, "it");
                boolean zBooleanValue = it.booleanValue();
                MallBuyGoodsDialog mallBuyGoodsDialog = MallBuyGoodsDialog.this;
                if (mallBuyGoodsDialog.isAdded()) {
                    kotlin.rayksgxt rayksgxtVar = mallBuyGoodsDialog.ikhwpfjl;
                    if (zBooleanValue) {
                        Dialog dialog = ((BaseLoadingDialog) rayksgxtVar.getValue()).getDialog();
                        if (dialog == null || !dialog.isShowing()) {
                            BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) rayksgxtVar.getValue();
                            FragmentManager childFragmentManager = mallBuyGoodsDialog.getChildFragmentManager();
                            cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                            baseLoadingDialog.iadhwegf(childFragmentManager);
                        }
                    } else {
                        Dialog dialog2 = ((BaseLoadingDialog) rayksgxtVar.getValue()).getDialog();
                        if (dialog2 != null && dialog2.isShowing()) {
                            ((BaseLoadingDialog) rayksgxtVar.getValue()).dismissAllowingStateLoss();
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol3 = UserBean.vmkneqpo.ameqpsol();
                    MallBuyGoodsDialog mallBuyGoodsDialog = MallBuyGoodsDialog.this;
                    if (userBeanAmeqpsol3 == null || !userBeanAmeqpsol3.irdyhqob()) {
                        FragmentManager parentFragmentManager = mallBuyGoodsDialog.getParentFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(parentFragmentManager, "parentFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager parentFragmentManager2 = mallBuyGoodsDialog.getParentFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(parentFragmentManager2, "parentFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(parentFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<BuyBaseResponse, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(BuyBaseResponse buyBaseResponse) {
                BuyBaseResponse buyBaseResponse2 = buyBaseResponse;
                if (buyBaseResponse2 != null) {
                    MallBean mallBean9 = MallBuyGoodsDialog.this.rayksgxt;
                    buyBaseResponse2.ivramyku(mallBean9 != null ? mallBean9.rayksgxt() : null);
                    rmkpgoxt.cmnpsoju.cmnpsoju().adhwqgfj(buyBaseResponse2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MallBuyGoodsDialog.bindData.9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                cdhnwfbx.ivramyku(it, "it");
                if (it.booleanValue()) {
                    MallBuyGoodsDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().ivramyku();
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_mall_buy_goods, viewGroup, false);
        int i = R.id.avatarView;
        AvatarView avatarViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.avatarView, constraintLayoutInflate);
        if (avatarViewIcdkqoxt != null) {
            i = R.id.bg_bottom;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_bottom, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.bg_buy_bottom;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_buy_bottom, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    i = R.id.iv_play_effect;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_play_effect, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.iv_thumb;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_thumb, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.iv_wallet_icon;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_wallet_icon, constraintLayoutInflate) != null) {
                                i = R.id.rv_sku;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_sku, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.tv_buy;
                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_buy, constraintLayoutInflate);
                                    if (textViewIcdkqoxt2 != null) {
                                        i = R.id.tv_name;
                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_name, constraintLayoutInflate);
                                        if (textViewIcdkqoxt3 != null) {
                                            i = R.id.tv_prices;
                                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_prices, constraintLayoutInflate);
                                            if (textViewIcdkqoxt4 != null) {
                                                i = R.id.tv_wallet;
                                                TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_wallet, constraintLayoutInflate);
                                                if (textViewIcdkqoxt5 != null) {
                                                    i = R.id.wallet_click_view;
                                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wallet_click_view, constraintLayoutInflate);
                                                    if (viewIcdkqoxt3 != null) {
                                                        return new rweobxtu(constraintLayoutInflate, avatarViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, viewIcdkqoxt3);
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

    public final MallBuyViewModel mdkepoxu() {
        return (MallBuyViewModel) this.adhwqgfj.getValue();
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.getDecorView().setSystemUiVisibility(4098);
    }

    public final void onStop() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStop();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.clearFlags(512);
        window.getDecorView().setSystemUiVisibility(0);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}