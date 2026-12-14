package com.voiceroom.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.vmnepjlt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ircmdwst;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.icdkqoxt;
import com.voiceroom.ui.fragment.RoomListFragment;
import icdyhqxu.vmkneqpo;
import java.util.WeakHashMap;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;

public abstract class BaseFragment<T extends icdyhqxu.vmkneqpo> extends Fragment implements cmnpsoju {
    public BaseLoadingDialog adhwqgfj;
    public final io.reactivex.disposables.vmkneqpo ivramyku = new io.reactivex.disposables.vmkneqpo();
    public T rayksgxt;

    public boolean dkqsgfxu() {
        return this instanceof RoomListFragment;
    }

    public abstract T iadhwegf(LayoutInflater layoutInflater);

    public abstract void mdkepoxu();

    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        cdhnwfbx.adhwqgfj(inflater, "inflater");
        this.rayksgxt = (T) iadhwegf(inflater);
        vknwsglu();
        vcdkgjlt();
        mdkepoxu();
        FragmentActivity activity = getActivity();
        View viewCmnpsoju = vrahqpbl().cmnpsoju();
        cdhnwfbx.ivramyku(viewCmnpsoju, "mBinding.root");
        viewCmnpsoju.setOnTouchListener(new icdkqoxt(activity, viewCmnpsoju));
        return vrahqpbl().cmnpsoju();
    }

    public void onDestroyView() {
        super.onDestroyView();
        ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        BaseLoadingDialog baseLoadingDialog = this.adhwqgfj;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismissAllowingStateLoss();
        }
        this.adhwqgfj = null;
        if (this.ivramyku.ivramyku) {
            return;
        }
        this.ivramyku.dispose();
    }

    public void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        ircmdwst viewLifecycleOwner = getViewLifecycleOwner();
        cdhnwfbx.ivramyku(viewLifecycleOwner, "viewLifecycleOwner");
        setLiveDataObserve(viewLifecycleOwner);
        if (dkqsgfxu()) {
            com.netease.nimlib.j.vmkneqpo vmkneqpoVar = new com.netease.nimlib.j.vmkneqpo(25);
            WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
            vmnepjlt.vrmdykex.icdkqoxt(view, vmkneqpoVar);
            vmnepjlt.ikhwpfjl.ameqpsol(view);
        }
    }

    @Override // com.voiceroom.base.cmnpsoju
    public final void rmykpgbt(boolean z) {
        if (!isAdded() || isDetached() || getActivity() == null || getView() == null) {
            return;
        }
        if (!z) {
            try {
                BaseLoadingDialog baseLoadingDialog = this.adhwqgfj;
                if (baseLoadingDialog != null) {
                    baseLoadingDialog.dismissAllowingStateLoss();
                }
                this.adhwqgfj = null;
                return;
            } catch (Exception unused) {
                this.adhwqgfj = null;
                return;
            }
        }
        try {
            BaseLoadingDialog baseLoadingDialog2 = this.adhwqgfj;
            if (baseLoadingDialog2 != null) {
                baseLoadingDialog2.dismissAllowingStateLoss();
            }
            this.adhwqgfj = null;
            Activity context = getContext();
            Activity activity = context instanceof Activity ? context : null;
            if (activity == null || !activity.isFinishing()) {
                BaseLoadingDialog baseLoadingDialog3 = new BaseLoadingDialog(false, 1, (rmykpgbt) null);
                this.adhwqgfj = baseLoadingDialog3;
                FragmentManager parentFragmentManager = getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "this@BaseFragment.parentFragmentManager");
                baseLoadingDialog3.iadhwegf(parentFragmentManager);
            }
        } catch (IllegalStateException unused2) {
            this.adhwqgfj = null;
        }
    }

    public abstract void vcdkgjlt();

    public abstract void vknwsglu();

    public final T vrahqpbl() {
        T t = this.rayksgxt;
        if (t != null) {
            return t;
        }
        cdhnwfbx.vrdkhpbx("mBinding");
        throw null;
    }

    public void setLiveDataObserve(ircmdwst ircmdwstVar) {
    }
}