package com.example.common.view.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.event.eventData.PayStateEven;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.log.L;
import org.greenrobot.eventbus.ThreadMode;

public final class FirstChargeDialog extends BaseDialogFragment<akeqsjxt.ihpsofjb> {

    public final String f٧٣٧٩rayksgxt = "首充";

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() throws IllegalStateException {
        Fragment fragment = (Fragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/fragment/first_charge", "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        FragmentManager childFragmentManager = getChildFragmentManager();
        androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = acdywgoj.rayksgxt.ivramyku(childFragmentManager, childFragmentManager);
        vmkneqpoVarIvramyku.adhwqgfj(R.id.mFrameLayout, fragment, null, 1);
        vmkneqpoVarIvramyku.rmykpgbt(true);
        this.mBinding.cmnpsoju.setOnClickListener(new vrdkhpbx(1, this));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_first_charge, viewGroup, false);
        int i = R.id.img_first_recharge_dismiss;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_first_recharge_dismiss, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.mFrameLayout;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mFrameLayout, constraintLayoutInflate) != null) {
                return new akeqsjxt.ihpsofjb(constraintLayoutInflate, imageViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol() - com.example.common.utils.ikhwpfjl.vmkneqpo(28.0f), getScreenHeightProportion());
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven payStateEven) {
        vaynjbxu.vmkneqpo vmkneqpoVar;
        L.adhwqgfj(this.f٧٣٧٩rayksgxt, "派币成功,刷新余额");
        if (payStateEven == null || (vmkneqpoVar = payStateEven.f٦٨٨٨rayksgxt) == null || !vmkneqpoVar.cmnpsoju()) {
            return;
        }
        mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_pay_success));
        dismissAllowingStateLoss();
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final Boolean useEventBus() {
        return Boolean.TRUE;
    }
}