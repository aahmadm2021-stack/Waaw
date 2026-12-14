package com.wanxing.module_login.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.rachnptu;
import com.example.module_net.response.CheckAppUpdateBean;
import iacyqpot.cmdkheqj;
import java.io.Serializable;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;

public final class AppUpdateDialog extends BaseDialogFragment<cmdkheqj> {
    public static final vmkneqpo ivramyku = new vmkneqpo(null);
    public CheckAppUpdateBean rayksgxt;

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    public final void bindData() {
        TextView textView = ((cmdkheqj) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        CheckAppUpdateBean checkAppUpdateBean = this.rayksgxt;
        textView.setText(checkAppUpdateBean != null ? checkAppUpdateBean.rayksgxt() : null);
        final int i = 0;
        ((cmdkheqj) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.dialog.vmkneqpo
            public final /* synthetic */ AppUpdateDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                AppUpdateDialog appUpdateDialog = this.ivramyku;
                switch (i) {
                    case 0:
                        AppUpdateDialog.vmkneqpo vmkneqpoVar = AppUpdateDialog.ivramyku;
                        CheckAppUpdateBean checkAppUpdateBean2 = appUpdateDialog.rayksgxt;
                        if (!(checkAppUpdateBean2 != null ? cdhnwfbx.vmkneqpo(checkAppUpdateBean2.cmnpsoju(), Boolean.TRUE) : false)) {
                            appUpdateDialog.dismiss();
                        }
                        FragmentActivity activity = appUpdateDialog.getActivity();
                        if (activity != null) {
                            CheckAppUpdateBean checkAppUpdateBean3 = appUpdateDialog.rayksgxt;
                            rachnptu.vmkneqpo(activity, checkAppUpdateBean3 != null ? checkAppUpdateBean3.ivramyku() : null);
                        }
                        break;
                    default:
                        AppUpdateDialog.vmkneqpo vmkneqpoVar2 = AppUpdateDialog.ivramyku;
                        appUpdateDialog.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((cmdkheqj) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.dialog.vmkneqpo
            public final /* synthetic */ AppUpdateDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                AppUpdateDialog appUpdateDialog = this.ivramyku;
                switch (i2) {
                    case 0:
                        AppUpdateDialog.vmkneqpo vmkneqpoVar = AppUpdateDialog.ivramyku;
                        CheckAppUpdateBean checkAppUpdateBean2 = appUpdateDialog.rayksgxt;
                        if (!(checkAppUpdateBean2 != null ? cdhnwfbx.vmkneqpo(checkAppUpdateBean2.cmnpsoju(), Boolean.TRUE) : false)) {
                            appUpdateDialog.dismiss();
                        }
                        FragmentActivity activity = appUpdateDialog.getActivity();
                        if (activity != null) {
                            CheckAppUpdateBean checkAppUpdateBean3 = appUpdateDialog.rayksgxt;
                            rachnptu.vmkneqpo(activity, checkAppUpdateBean3 != null ? checkAppUpdateBean3.ivramyku() : null);
                        }
                        break;
                    default:
                        AppUpdateDialog.vmkneqpo vmkneqpoVar2 = AppUpdateDialog.ivramyku;
                        appUpdateDialog.dismiss();
                        break;
                }
            }
        });
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.module_login_dialog_app_update, (ViewGroup) null, false);
        int i = R.id.cl;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl, linearLayoutInflate) != null) {
            i = R.id.iv_top_bg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_top_bg, linearLayoutInflate) != null) {
                i = R.id.nsv_desc;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsv_desc, linearLayoutInflate) != null) {
                    i = R.id.tv_desc;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_desc, linearLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.tv_goto;
                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_goto, linearLayoutInflate);
                        if (textViewIcdkqoxt2 != null) {
                            i = R.id.tv_skip;
                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_skip, linearLayoutInflate);
                            if (textViewIcdkqoxt3 != null) {
                                i = R.id.tv_title;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, linearLayoutInflate) != null) {
                                    return new cmdkheqj(linearLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("KEY_UPGRADE_DATA") : null;
        this.rayksgxt = serializable instanceof CheckAppUpdateBean ? (CheckAppUpdateBean) serializable : null;
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        CheckAppUpdateBean checkAppUpdateBean = this.rayksgxt;
        if (checkAppUpdateBean != null ? cdhnwfbx.vmkneqpo(checkAppUpdateBean.cmnpsoju(), Boolean.TRUE) : false) {
            setCancelable(false);
            ((cmdkheqj) ((BaseDialogFragment) this).mBinding).rayksgxt.setVisibility(8);
        } else {
            setCancelable(true);
            ((cmdkheqj) ((BaseDialogFragment) this).mBinding).rayksgxt.setVisibility(0);
        }
    }
}