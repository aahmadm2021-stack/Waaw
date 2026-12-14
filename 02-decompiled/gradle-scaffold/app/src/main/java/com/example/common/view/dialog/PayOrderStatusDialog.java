package com.example.common.view.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.event.eventData.PayStateEven;
import com.example.common.utils.StringExtKt;
import org.greenrobot.eventbus.ThreadMode;

public final class PayOrderStatusDialog extends BaseDialogFragment<akeqsjxt.rcmdsgjl> {

    public final long f٧٤١٤adhwqgfj = 6000;

    public CountDownTimer f٧٤١٥ivramyku;

    public String f٧٤١٦rayksgxt;

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() {
        Bundle arguments = getArguments();
        this.f٧٤١٦rayksgxt = arguments != null ? arguments.getString("orderId") : null;
        this.f٧٤١٥ivramyku = new icdkqoxt(this, this.f٧٤١٤adhwqgfj).start();
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        RelativeLayout relativeLayoutInflate = layoutInflater.inflate(R.layout.dialog_pay_order_state, (ViewGroup) null, false);
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivLoading, relativeLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            return new akeqsjxt.rcmdsgjl(relativeLayoutInflate, imageViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(relativeLayoutInflate.getResources().getResourceName(R.id.ivLoading)));
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        CountDownTimer countDownTimer = this.f٧٤١٥ivramyku;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        akeqsjxt.rcmdsgjl rcmdsgjlVar = this.mBinding;
        if (rcmdsgjlVar != null) {
            com.example.common.utils.myweqsfj.ikhwpfjl(rcmdsgjlVar.cmnpsoju, R.mipmap.icon_loading_main_tail);
        }
        akeqsjxt.rcmdsgjl rcmdsgjlVar2 = this.mBinding;
        if (rcmdsgjlVar2 != null) {
            ImageView imageView = rcmdsgjlVar2.cmnpsoju;
            com.bumptech.glide.ameqpsol.ivramyku(imageView).rmykpgbt().iykwgfbx(R.mipmap.loading_tail).vmkneqpo(new com.bumptech.glide.request.ikhwpfjl()).irneqjbt(true).acyesfbt(imageView);
        }
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven payStateEven) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(payStateEven, "event");
        vaynjbxu.vmkneqpo vmkneqpoVar = payStateEven.f٦٨٨٨rayksgxt;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar != null ? vmkneqpoVar.vmkneqpo() : null, this.f٧٤١٦rayksgxt)) {
            mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_pay_success));
            dismissAllowingStateLoss();
        }
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final Boolean useEventBus() {
        return Boolean.TRUE;
    }
}