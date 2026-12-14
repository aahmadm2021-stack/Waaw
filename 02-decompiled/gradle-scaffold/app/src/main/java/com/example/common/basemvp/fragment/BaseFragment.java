package com.example.common.basemvp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.icdkqoxt;
import com.trello.rxlifecycle3.components.support.RxFragment;
import com.wanxing.module_main.ui.fragment.BasisChatp2pFragment;
import icdyhqxu.vmkneqpo;
import ivrchsgj.vmkneqpo;
import kotlin.jvm.internal.cdhnwfbx;
import org.greenrobot.eventbus.ThreadMode;
import rmkpgoxt.cmnpsoju;
import rmkpgoxt.irdyhqob;

public abstract class BaseFragment<P extends vmkneqpo<?>, T extends icdyhqxu.vmkneqpo> extends RxFragment implements aneqpofl.vmkneqpo {

    public T f٦٨٣٩adhwqgfj;

    public BaseLoadingDialog f٦٨٤٠ikhwpfjl;

    public P f٦٨٤١ivramyku;

    public abstract T getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public final T iadhwegf() {
        T t = this.f٦٨٣٩adhwqgfj;
        if (t != null) {
            return t;
        }
        cdhnwfbx.vrdkhpbx("mBinding");
        throw null;
    }

    public final P mdkepoxu() {
        P p = this.f٦٨٤١ivramyku;
        if (p != null) {
            return p;
        }
        cdhnwfbx.vrdkhpbx("mPresent");
        throw null;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (vknwsglu()) {
            cmnpsoju.cmnpsoju().cmdkheqj(this);
        }
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        this.f٦٨٤١ivramyku = (P) vrahqpbl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        cdhnwfbx.adhwqgfj(layoutInflater, "inflater");
        this.f٦٨٣٩adhwqgfj = (T) getViewBinding(layoutInflater, viewGroup);
        FragmentActivity activity = getActivity();
        View viewCmnpsoju = iadhwegf().cmnpsoju();
        cdhnwfbx.ivramyku(viewCmnpsoju, "mBinding.root");
        viewCmnpsoju.setOnTouchListener(new icdkqoxt(activity, viewCmnpsoju));
        return iadhwegf().cmnpsoju();
    }

    public void onDestroy() {
        super.onDestroy();
        BaseLoadingDialog baseLoadingDialog = this.f٦٨٤٠ikhwpfjl;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismissAllowingStateLoss();
        }
        this.f٦٨٤٠ikhwpfjl = null;
        mdkepoxu().cmnpsoju();
        if (vknwsglu()) {
            cmnpsoju.cmnpsoju().rmykpgbt(this);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aneqpofl.vmkneqpo
    public final void rmykpgbt(boolean z) {
        if (!isAdded() || isDetached()) {
            return;
        }
        if (!z) {
            try {
                BaseLoadingDialog baseLoadingDialog = this.f٦٨٤٠ikhwpfjl;
                if (baseLoadingDialog != null) {
                    baseLoadingDialog.dismissAllowingStateLoss();
                }
                this.f٦٨٤٠ikhwpfjl = null;
                return;
            } catch (Exception unused) {
                this.f٦٨٤٠ikhwpfjl = null;
                return;
            }
        }
        try {
            BaseLoadingDialog baseLoadingDialog2 = this.f٦٨٤٠ikhwpfjl;
            if (baseLoadingDialog2 != null) {
                baseLoadingDialog2.dismissAllowingStateLoss();
            }
            this.f٦٨٤٠ikhwpfjl = null;
            Activity context = getContext();
            Activity activity = context instanceof Activity ? context : null;
            if (activity == null || !activity.isFinishing()) {
                Activity context2 = getContext();
                Activity activity2 = context2 instanceof Activity ? context2 : null;
                if (activity2 == null || !activity2.isDestroyed()) {
                    BaseLoadingDialog baseLoadingDialog3 = new BaseLoadingDialog(false, 1, null);
                    this.f٦٨٤٠ikhwpfjl = baseLoadingDialog3;
                    FragmentManager parentFragmentManager = getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "this@BaseFragment.parentFragmentManager");
                    baseLoadingDialog3.iadhwegf(parentFragmentManager);
                }
            }
        } catch (IllegalStateException unused2) {
            this.f٦٨٤٠ikhwpfjl = null;
        }
    }

    public abstract void vcdkgjlt();

    public boolean vknwsglu() {
        return this instanceof BasisChatp2pFragment;
    }

    public abstract P vrahqpbl();

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final <T> void onEvent(com.example.common.event.vmkneqpo<T> vmkneqpoVar) {
    }
}