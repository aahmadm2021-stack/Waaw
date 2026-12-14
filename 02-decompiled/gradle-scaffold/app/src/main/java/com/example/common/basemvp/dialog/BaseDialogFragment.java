package com.example.common.basemvp.dialog;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ircmdwst;
import icdyhqxu.vmkneqpo;

public abstract class BaseDialogFragment<V extends icdyhqxu.vmkneqpo> extends DialogFragment {
    private BaseLoadingDialog loadingDialog = null;
    protected V mBinding;
    protected io.reactivex.disposables.vmkneqpo mCompositeDisposable;
    protected Dialog mDialog;

    private void init() {
        this.mCompositeDisposable = new io.reactivex.disposables.vmkneqpo();
    }

    public void add(io.reactivex.disposables.cmnpsoju cmnpsojuVar) {
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.mCompositeDisposable;
        if (vmkneqpoVar != null) {
            vmkneqpoVar.cmnpsoju(cmnpsojuVar);
        }
    }

    public abstract void bindData();

    public int getBackgroundDrawableRes() {
        return R.color.transparent;
    }

    public int getDialogAnimations() {
        return useBottom().booleanValue() ? R.style.BottomShowDialogStyle : R.style.CenterShowDialogStyle;
    }

    public int getDialogStyle() {
        return R.style.style_default_dialog;
    }

    public float getDimAmount() {
        return 0.3f;
    }

    public int getGravity() {
        return 17;
    }

    public float getHorizontalMovement() {
        return 0.0f;
    }

    public int getScreenHeightProportion() {
        return -2;
    }

    public float getScreenWidthProportion() {
        return 1.0f;
    }

    public float getVerticalMovement() {
        return 0.0f;
    }

    public abstract V getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup);

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        this.mDialog = dialog;
        if (dialog != null) {
            Window window = dialog.getWindow();
            window.setWindowAnimations(getDialogAnimations());
            window.setBackgroundDrawableResource(getBackgroundDrawableRes());
            window.setDimAmount(getDimAmount());
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            window.setLayout((int) (getScreenWidthProportion() * displayMetrics.widthPixels), getScreenHeightProportion());
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = getGravity();
            attributes.flags = getWindowManagerFlags(attributes.flags);
            attributes.x = -com.example.common.utils.ikhwpfjl.vmkneqpo(getHorizontalMovement());
            attributes.y = com.example.common.utils.ikhwpfjl.vmkneqpo(getVerticalMovement());
            window.setAttributes(attributes);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (useEventBus().booleanValue()) {
            rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        }
        setStyle(1, getDialogStyle());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mBinding = (V) getViewBinding(layoutInflater, viewGroup);
        init();
        bindData();
        return this.mBinding.cmnpsoju();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.mCompositeDisposable;
        if (vmkneqpoVar != null) {
            vmkneqpoVar.dispose();
        }
        if (useEventBus().booleanValue()) {
            rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        BaseLoadingDialog baseLoadingDialog = this.loadingDialog;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismissAllowingStateLoss();
            this.loadingDialog = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        setLiveDataObserve(getViewLifecycleOwner());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        fragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(fragmentManager);
        vmkneqpoVar.cmnpsoju(this, str);
        vmkneqpoVar.rmykpgbt(true);
    }

    public void showLoading(Boolean bool) {
        if (!isAdded() || isDetached() || getActivity() == null || getView() == null) {
            return;
        }
        if (!bool.booleanValue()) {
            try {
                BaseLoadingDialog baseLoadingDialog = this.loadingDialog;
                if (baseLoadingDialog != null) {
                    baseLoadingDialog.dismissAllowingStateLoss();
                    this.loadingDialog = null;
                    return;
                }
                return;
            } catch (Exception unused) {
                this.loadingDialog = null;
                return;
            }
        }
        try {
            BaseLoadingDialog baseLoadingDialog2 = this.loadingDialog;
            if (baseLoadingDialog2 != null) {
                baseLoadingDialog2.dismissAllowingStateLoss();
                this.loadingDialog = null;
            }
            if (getActivity().isFinishing()) {
                return;
            }
            BaseLoadingDialog baseLoadingDialog3 = new BaseLoadingDialog();
            this.loadingDialog = baseLoadingDialog3;
            baseLoadingDialog3.iadhwegf(getParentFragmentManager());
        } catch (IllegalStateException unused2) {
            this.loadingDialog = null;
        }
    }

    public Boolean useBottom() {
        return Boolean.FALSE;
    }

    public Boolean useEventBus() {
        return Boolean.FALSE;
    }

    public int getWindowManagerFlags(int i) {
        return i;
    }

    public void setLiveDataObserve(ircmdwst ircmdwstVar) {
    }
}