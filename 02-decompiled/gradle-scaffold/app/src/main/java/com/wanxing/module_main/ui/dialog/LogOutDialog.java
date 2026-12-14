package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.mdeqsofl;
import com.net.retrofit.http.RetrofitManager2;
import kotlin.jvm.internal.cdhnwfbx;
import radynpso.rkepsjbu;
import rcmqpgjt.akwqpsfx;

public final class LogOutDialog extends BaseDialogFragment<rkepsjbu> {
    public BaseLoadingDialog rayksgxt;

    public final void bindData() {
        final int i = 0;
        ((rkepsjbu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.rmykpgbt
            public final /* synthetic */ LogOutDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        this.ivramyku.vrahqpbl();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((rkepsjbu) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.rmykpgbt
            public final /* synthetic */ LogOutDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        this.ivramyku.vrahqpbl();
                        break;
                }
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_log_out, viewGroup, false);
        int i = R.id.tvCancel;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tvConfirm;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvConfirm, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tvMessage;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvMessage, constraintLayoutInflate) != null) {
                    i = R.id.tvTips;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, constraintLayoutInflate) != null) {
                        return new rkepsjbu(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol() - com.example.common.utils.ikhwpfjl.vmkneqpo(80.0f), getScreenHeightProportion());
    }

    public final void vrahqpbl() {
        if (this.rayksgxt == null) {
            this.rayksgxt = new BaseLoadingDialog(false, 1, (kotlin.jvm.internal.rmykpgbt) null);
        }
        BaseLoadingDialog baseLoadingDialog = this.rayksgxt;
        if (baseLoadingDialog != null) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
            baseLoadingDialog.iadhwegf(parentFragmentManager);
        }
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().rmweqojx(), new irckwqgf.rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.LogOutDialog$cancelAccount$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_delete_account_success);
                mdeqsofl.vmkneqpo();
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.LogOutDialog$cancelAccount$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                BaseLoadingDialog baseLoadingDialog2 = this.rayksgxt.rayksgxt;
                if (baseLoadingDialog2 != null) {
                    baseLoadingDialog2.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, true, null, 50), ((BaseDialogFragment) this).mCompositeDisposable);
    }
}