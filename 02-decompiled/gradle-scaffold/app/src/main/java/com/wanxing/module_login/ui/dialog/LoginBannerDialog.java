package com.wanxing.module_login.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.lifecycle.rweobxtu;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.wanxing.module_login.ui.adapter.BannerIndicatorAdapter;
import com.wanxing.module_login.ui.fragment.AbstractBannerFragment;
import com.wanxing.module_login.ui.viewmodel.LoginBannerViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.rmwqpsgb;

public final class LoginBannerDialog extends BaseDialogFragment<iacyqpot.vmkneqpo> {
    public iadywqsf.vmkneqpo adhwqgfj;
    public boolean vrmdykex;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(LoginBannerViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_login.ui.dialog.LoginBannerDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_login.ui.dialog.LoginBannerDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt ivramyku = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<BannerIndicatorAdapter>() { // from class: com.wanxing.module_login.ui.dialog.LoginBannerDialog$mAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final BannerIndicatorAdapter invoke() {
            return new BannerIndicatorAdapter();
        }
    });
    public int ikhwpfjl = -1;
    public String irdyhqob = "";
    public final vmkneqpo cmdkheqj = new vmkneqpo();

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

    /* JADX WARN: Type inference failed for: r1v11, types: [icdyhqxu.vmkneqpo] */
    public static final void vrahqpbl(LoginBannerDialog loginBannerDialog, int i) {
        int i2;
        iadywqsf.vmkneqpo vmkneqpoVar = loginBannerDialog.adhwqgfj;
        if (vmkneqpoVar != null && i >= 0 && i < vmkneqpoVar.rayksgxt.size() && (i2 = loginBannerDialog.ikhwpfjl) != i) {
            LinkedHashMap linkedHashMap = vmkneqpoVar.ivramyku;
            Fragment fragment = (Fragment) linkedHashMap.get(Integer.valueOf(i2));
            AbstractBannerFragment abstractBannerFragment = fragment instanceof AbstractBannerFragment ? (AbstractBannerFragment) fragment : null;
            if (abstractBannerFragment != null && abstractBannerFragment.vrmdykex) {
                abstractBannerFragment.vrmdykex = false;
            }
            Fragment fragment2 = (Fragment) linkedHashMap.get(Integer.valueOf(i));
            AbstractBannerFragment abstractBannerFragment2 = fragment2 instanceof AbstractBannerFragment ? (AbstractBannerFragment) fragment2 : null;
            if (abstractBannerFragment2 != null && !abstractBannerFragment2.vrmdykex) {
                abstractBannerFragment2.vrmdykex = true;
                abstractBannerFragment2.vrahqpbl().cmnpsoju().post(new cmdkheqj(abstractBannerFragment2, 13));
            }
            loginBannerDialog.ikhwpfjl = i;
            if (loginBannerDialog.vrmdykex) {
                return;
            }
            loginBannerDialog.vrmdykex = true;
            ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).rayksgxt.setVisibility(0);
            ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).cmnpsoju.setVisibility(0);
        }
    }

    public final void bindData() throws NullPointerException {
        setCancelable(false);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ((iacyqpot.vmkneqpo) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 8));
        ((iacyqpot.vmkneqpo) ((BaseDialogFragment) this).mBinding).rayksgxt.setVisibility(4);
        ((iacyqpot.vmkneqpo) ((BaseDialogFragment) this).mBinding).cmnpsoju.setVisibility(4);
        ((iacyqpot.vmkneqpo) ((BaseDialogFragment) this).mBinding).cmnpsoju.setAdapter((BannerIndicatorAdapter) this.ivramyku.getValue());
        ((iacyqpot.vmkneqpo) ((BaseDialogFragment) this).mBinding).cmnpsoju.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((iacyqpot.vmkneqpo) ((BaseDialogFragment) this).mBinding).rayksgxt.registerOnPageChangeCallback(this.cmdkheqj);
        LoginBannerViewModel loginBannerViewModelMdkepoxu = mdkepoxu();
        String source = this.irdyhqob;
        cdhnwfbx.adhwqgfj(source, "source");
        loginBannerViewModelMdkepoxu.vrmdykex.ihpsofjb(source);
        mdkepoxu().ivramyku();
    }

    public final float getDimAmount() {
        return 0.5f;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_login_banner, viewGroup, false);
        int i = R.id.indicator;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.indicator, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.remove_banner_tab;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.remove_banner_tab, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.view_pager2;
                ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_pager2, constraintLayoutInflate);
                if (viewPager2Icdkqoxt != null) {
                    return new iacyqpot.vmkneqpo(constraintLayoutInflate, recyclerViewIcdkqoxt, imageViewIcdkqoxt, viewPager2Icdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final LoginBannerViewModel mdkepoxu() {
        return (LoginBannerViewModel) this.rayksgxt.getValue();
    }

    public final void onDestroyView() throws RuntimeException {
        super.onDestroyView();
        mdkepoxu().rayksgxt.rayksgxt();
        ((iacyqpot.vmkneqpo) ((BaseDialogFragment) this).mBinding).rayksgxt.unregisterOnPageChangeCallback(this.cmdkheqj);
        this.adhwqgfj = null;
        this.ikhwpfjl = -1;
        this.vrmdykex = false;
    }

    public final void onStart() {
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        mdkepoxu().adhwqgfj.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new rmykpgbt<List<? extends rmwqpsgb>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.dialog.LoginBannerDialog.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rmwqpsgb> list) {
                List<? extends rmwqpsgb> list2 = list;
                if (list2 != null) {
                    LoginBannerDialog loginBannerDialog = LoginBannerDialog.this;
                    loginBannerDialog.ikhwpfjl = -1;
                    loginBannerDialog.vrmdykex = false;
                    ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).rayksgxt.setVisibility(4);
                    ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).cmnpsoju.setVisibility(4);
                    FragmentManager childFragmentManager = loginBannerDialog.getChildFragmentManager();
                    cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                    Lifecycle lifecycle = loginBannerDialog.getLifecycle();
                    cdhnwfbx.ivramyku(lifecycle, "lifecycle");
                    loginBannerDialog.adhwqgfj = new iadywqsf.vmkneqpo(list2, childFragmentManager, lifecycle);
                    ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).rayksgxt.setAdapter(loginBannerDialog.adhwqgfj);
                    ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).rayksgxt.post(new com.wanxing.module_login.ui.dialog.cmnpsoju(loginBannerDialog, 0));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().ikhwpfjl.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new rmykpgbt<List<? extends Boolean>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.dialog.LoginBannerDialog.onViewCreated.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends Boolean> list) {
                List<? extends Boolean> list2 = list;
                LoginBannerDialog loginBannerDialog = LoginBannerDialog.this;
                if (list2 != null) {
                    ((BannerIndicatorAdapter) loginBannerDialog.ivramyku.getValue()).vmnepjlt(list2);
                }
                ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).cmnpsoju.post(new com.wanxing.module_login.ui.dialog.cmnpsoju(loginBannerDialog, 1));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        LoginBannerViewModel loginBannerViewModelMdkepoxu = mdkepoxu();
        androidx.lifecycle.ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        loginBannerViewModelMdkepoxu.irdyhqob.adhwqgfj(viewLifecycleOwner, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.dialog.LoginBannerDialog.onViewCreated.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    LoginBannerDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public static final class vmkneqpo extends ViewPager2.OnPageChangeCallback {
        public vmkneqpo() {
        }

        public final void onPageScrollStateChanged(int i) {
            if (i == 0) {
                LoginBannerDialog loginBannerDialog = LoginBannerDialog.this;
                LoginBannerDialog.vrahqpbl(loginBannerDialog, ((iacyqpot.vmkneqpo) ((BaseDialogFragment) loginBannerDialog).mBinding).rayksgxt.getCurrentItem());
            }
        }

        public final void onPageSelected(int i) {
            LoginBannerViewModel loginBannerViewModelMdkepoxu = LoginBannerDialog.this.mdkepoxu();
            loginBannerViewModelMdkepoxu.cmdkheqj = Integer.valueOf(i);
            rweobxtu<List<Boolean>> rweobxtuVar = loginBannerViewModelMdkepoxu.ikhwpfjl;
            List list = (List) rweobxtuVar.rayksgxt();
            if (list == null || i >= list.size()) {
                return;
            }
            Iterable iterable = (List) rweobxtuVar.rayksgxt();
            ArrayList arrayList = null;
            if (iterable != null) {
                Iterable iterable2 = iterable;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable2, 10));
                int i2 = 0;
                for (Object obj : iterable2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        rachnptu.irdyhqob();
                        throw null;
                    }
                    ((Boolean) obj).getClass();
                    arrayList2.add(Boolean.valueOf(i2 == i));
                    i2 = i3;
                }
                arrayList = arrayList2;
            }
            rweobxtuVar.ihpsofjb(arrayList);
        }

        public final void onPageScrolled(int i, float f, int i2) {
        }
    }
}