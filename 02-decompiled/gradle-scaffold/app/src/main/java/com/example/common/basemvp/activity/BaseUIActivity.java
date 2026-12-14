package com.example.common.basemvp.activity;

import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.irdyhqob;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.icdkqoxt;
import icdyhqxu.vmkneqpo;
import ivrchsgj.vmkneqpo;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;

public abstract class BaseUIActivity<P extends ivrchsgj.vmkneqpo<?>, T extends icdyhqxu.vmkneqpo> extends BaseActivity<P> implements vmkneqpo, aneqpofl.vmkneqpo, ViewTreeObserver.OnGlobalLayoutListener {

    public View f٦٨٠٦cmdkheqj;

    public T f٦٨٠٧rmdnweqx;

    public BaseLoadingDialog f٦٨٠٨rmykpgbt;

    /* JADX WARN: Multi-variable type inference failed */
    public void dkqsgfxu() {
        irdyhqob.vmkneqpo(this);
        vrahqpbl(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.common.basemvp.activity.BaseActivity
    public final void init() {
        this.f٦٨٠٧rmdnweqx = (T) vcdkgjlt();
        dkqsgfxu();
        View viewCmnpsoju = mdkepoxu().cmnpsoju();
        cdhnwfbx.ivramyku(viewCmnpsoju, "mBinding.root");
        viewCmnpsoju.setOnTouchListener(new icdkqoxt(this, viewCmnpsoju));
        setContentView(mdkepoxu().cmnpsoju());
        getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this);
        rkepsjbu();
        vknwsglu();
    }

    public final T mdkepoxu() {
        T t = this.f٦٨٠٧rmdnweqx;
        if (t != null) {
            return t;
        }
        cdhnwfbx.vrdkhpbx("mBinding");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.example.common.basemvp.activity.BaseActivity
    public void onDestroy() {
        BaseLoadingDialog baseLoadingDialog = this.f٦٨٠٨rmykpgbt;
        if (baseLoadingDialog != null) {
            try {
                try {
                    if (baseLoadingDialog.isAdded()) {
                        BaseLoadingDialog baseLoadingDialog2 = this.f٦٨٠٨rmykpgbt;
                        cdhnwfbx.ameqpsol(baseLoadingDialog2);
                        baseLoadingDialog2.dismissAllowingStateLoss();
                    }
                    Fragment fragmentIvhgbltu = getSupportFragmentManager().ivhgbltu("BaseLoadingDialog");
                    if (fragmentIvhgbltu != null && fragmentIvhgbltu.isAdded()) {
                        FragmentManager supportFragmentManager = getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                        vmkneqpoVar.rachnptu(fragmentIvhgbltu);
                        vmkneqpoVar.rmykpgbt(true);
                        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                        supportFragmentManager2.rcmdsgjl(true);
                        supportFragmentManager2.rkepsjbu();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.f٦٨٠٨rmykpgbt = null;
            } catch (Throwable th) {
                this.f٦٨٠٨rmykpgbt = null;
                throw th;
            }
        }
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aneqpofl.vmkneqpo
    public final void rmykpgbt(boolean z) {
        Dialog dialog;
        BaseLoadingDialog baseLoadingDialog;
        Dialog dialog2;
        if (isFinishing() || isDestroyed()) {
            return;
        }
        int i = 1;
        if (!z) {
            BaseLoadingDialog baseLoadingDialog2 = this.f٦٨٠٨rmykpgbt;
            if (baseLoadingDialog2 == null || (dialog = baseLoadingDialog2.getDialog()) == null || !dialog.isShowing()) {
                return;
            }
            baseLoadingDialog2.dismissAllowingStateLoss();
            return;
        }
        rmykpgbt rmykpgbtVarIvhgbltu = getSupportFragmentManager().ivhgbltu("BaseLoadingDialog");
        BaseLoadingDialog baseLoadingDialog3 = null;
        if (rmykpgbtVarIvhgbltu != null && rmykpgbtVarIvhgbltu.isAdded()) {
            baseLoadingDialog3 = rmykpgbtVarIvhgbltu instanceof BaseLoadingDialog ? (BaseLoadingDialog) rmykpgbtVarIvhgbltu : null;
            if (baseLoadingDialog3 == null || (dialog2 = baseLoadingDialog3.getDialog()) == null) {
                return;
            }
            dialog2.show();
            return;
        }
        Fragment fragmentIvhgbltu = getSupportFragmentManager().ivhgbltu("BaseLoadingDialog");
        if (fragmentIvhgbltu instanceof BaseLoadingDialog) {
            baseLoadingDialog = (BaseLoadingDialog) fragmentIvhgbltu;
            this.f٦٨٠٨rmykpgbt = baseLoadingDialog;
        } else {
            if (this.f٦٨٠٨rmykpgbt == null) {
                BaseLoadingDialog baseLoadingDialog4 = new BaseLoadingDialog(false, i, baseLoadingDialog3);
                this.f٦٨٠٨rmykpgbt = baseLoadingDialog4;
                baseLoadingDialog4.f٦٨١٦irdyhqob = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>(this) { // from class: com.example.common.basemvp.activity.BaseUIActivity$loadingDialog$1

                    public final /* synthetic */ BaseUIActivity<ivrchsgj.vmkneqpo<?>, icdyhqxu.vmkneqpo> f٦٨٠٩rayksgxt;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.f٦٨٠٩rayksgxt = this;
                    }

                    public final Object invoke() {
                        this.f٦٨٠٩rayksgxt.f٦٨٠٨rmykpgbt = null;
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                };
            }
            baseLoadingDialog = this.f٦٨٠٨rmykpgbt;
            cdhnwfbx.ameqpsol(baseLoadingDialog);
        }
        if (baseLoadingDialog.isAdded()) {
            return;
        }
        Dialog dialog3 = baseLoadingDialog.getDialog();
        if (dialog3 == null || !dialog3.isShowing()) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
            baseLoadingDialog.iadhwegf(supportFragmentManager);
        }
    }

    public final void setRootView(View view) {
        this.f٦٨٠٦cmdkheqj = view;
    }

    public abstract T vcdkgjlt();

    public final void onGlobalLayout() {
    }

    public void vknwsglu() {
    }
}