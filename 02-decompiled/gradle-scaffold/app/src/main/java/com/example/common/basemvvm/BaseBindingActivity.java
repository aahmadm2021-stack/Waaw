package com.example.common.basemvvm;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.irdyhqob;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.hnqsgjbt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.icdkqoxt;
import icdyhqxu.vmkneqpo;
import irckwqgf.rmykpgbt;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.rayksgxt;

public abstract class BaseBindingActivity<T extends icdyhqxu.vmkneqpo> extends AppCompatActivity {

    public final rayksgxt f٦٨٤٣adhwqgfj = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<BaseLoadingDialog>() { // from class: com.example.common.basemvvm.BaseBindingActivity$loadingDialog$2
        public final Object invoke() {
            return new BaseLoadingDialog(false, 1, null);
        }
    });

    public T f٦٨٤٤ivramyku;

    public final T adynwesg() {
        T t = this.f٦٨٤٤ivramyku;
        if (t != null) {
            return t;
        }
        cdhnwfbx.vrdkhpbx("mBinding");
        throw null;
    }

    public abstract void iamhqsgx();

    public abstract void idywqpfx();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        cdhnwfbx.ivramyku(layoutInflater, "layoutInflater");
        this.f٦٨٤٤ivramyku = (T) rcdeqgof(layoutInflater);
        setContentView(adynwesg().cmnpsoju());
        com.example.common.utils.vmkneqpo.f٧٣٦٠vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٨ameqpsol.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٩cmnpsoju.add(this);
        irdyhqob.vmkneqpo(this);
        vrahqpbl(false);
        rkepsjbu();
        iamhqsgx();
        idywqpfx();
        View viewFindViewById = findViewById(R.id.flTitleBack);
        if (viewFindViewById != null) {
            com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(viewFindViewById, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>(this) { // from class: com.example.common.basemvvm.BaseBindingActivity$initCommon$1

                public final /* synthetic */ BaseBindingActivity<icdyhqxu.vmkneqpo> f٦٨٤٥rayksgxt;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.f٦٨٤٥rayksgxt = this;
                }

                public final Object invoke(Object obj) {
                    cdhnwfbx.adhwqgfj((View) obj, "it");
                    this.f٦٨٤٥rayksgxt.finish();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
        View viewCmnpsoju = adynwesg().cmnpsoju();
        cdhnwfbx.ivramyku(viewCmnpsoju, "mBinding.root");
        viewCmnpsoju.setOnTouchListener(new icdkqoxt(this, viewCmnpsoju));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public final void onDestroy() {
        super.onDestroy();
        com.example.common.utils.vmkneqpo.f٧٣٦٠vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٨ameqpsol.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٩cmnpsoju.remove(this);
    }

    public abstract T rcdeqgof(LayoutInflater layoutInflater);

    public abstract void rkepsjbu();

    public final void rmykpgbt(boolean z) {
        Dialog dialog;
        if (isFinishing()) {
            return;
        }
        rayksgxt rayksgxtVar = this.f٦٨٤٣adhwqgfj;
        if (!z) {
            Dialog dialog2 = ((BaseLoadingDialog) rayksgxtVar.getValue()).getDialog();
            if (dialog2 == null || !dialog2.isShowing()) {
                return;
            }
            ((BaseLoadingDialog) rayksgxtVar.getValue()).dismissAllowingStateLoss();
            return;
        }
        Fragment fragmentIvhgbltu = getSupportFragmentManager().ivhgbltu("BaseLoadingDialog");
        if (fragmentIvhgbltu != null && fragmentIvhgbltu.isAdded()) {
            BaseLoadingDialog baseLoadingDialog = fragmentIvhgbltu instanceof BaseLoadingDialog ? (BaseLoadingDialog) fragmentIvhgbltu : null;
            if (baseLoadingDialog == null || (dialog = baseLoadingDialog.getDialog()) == null) {
                return;
            }
            dialog.show();
            return;
        }
        if (((BaseLoadingDialog) rayksgxtVar.getValue()).isAdded()) {
            return;
        }
        Dialog dialog3 = ((BaseLoadingDialog) rayksgxtVar.getValue()).getDialog();
        if (dialog3 == null || !dialog3.isShowing()) {
            BaseLoadingDialog baseLoadingDialog2 = (BaseLoadingDialog) rayksgxtVar.getValue();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
            baseLoadingDialog2.iadhwegf(supportFragmentManager);
        }
    }

    public final void vrahqpbl(boolean z) {
        hnqsgjbt hnqsgjbtVar = new hnqsgjbt(getWindow(), getWindow().getDecorView());
        hnqsgjbtVar.cmnpsoju(z);
        hnqsgjbtVar.vmkneqpo(z);
    }
}