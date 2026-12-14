package com.wanxing.module_login.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.RoundImageView;
import iacyqpot.ameqpsol;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.ivhgbltu;

public final class PosterDialogFragment extends AbstractBannerFragment<ivhgbltu, ameqpsol> {
    public ivhgbltu irdyhqob;

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_login_poster, (ViewGroup) null, false);
        int i = R.id.close_myself;
        ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.close_myself, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.img;
            RoundImageView roundImageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.img, constraintLayoutInflate);
            if (roundImageViewIcdkqoxt != null) {
                return new ameqpsol(constraintLayoutInflate, imageViewIcdkqoxt, roundImageViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment
    public final void vakesoft(ivhgbltu ivhgbltuVar) {
        ivhgbltu data = ivhgbltuVar;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(data, "data");
        this.irdyhqob = data;
        ameqpsol ameqpsolVar = (ameqpsol) vrahqpbl();
        ivhgbltu ivhgbltuVar2 = this.irdyhqob;
        String strAdhwqgfj = ivhgbltuVar2 != null ? ivhgbltuVar2.adhwqgfj() : null;
        int iVmkneqpo = iramdesf.vmkneqpo(327);
        int iVmkneqpo2 = iramdesf.vmkneqpo(214);
        RoundImageView img = ameqpsolVar.ameqpsol;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(img, "img");
        myweqsfj.rmykpgbt(img, strAdhwqgfj, iVmkneqpo2, iVmkneqpo, R.drawable.bg_default_banner_dialog);
    }

    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment
    public final Class<ivhgbltu> vayhefxu() {
        return ivhgbltu.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment, com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ameqpsol ameqpsolVar = (ameqpsol) vrahqpbl();
        final int i = 0;
        ameqpsolVar.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.fragment.vmkneqpo
            public final /* synthetic */ PosterDialogFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        PosterDialogFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ivhgbltu ivhgbltuVar = this$0.irdyhqob;
                        if (ivhgbltuVar != null) {
                            FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                            rcmdsgjl.cmdkheqj(ivhgbltuVar, fragmentActivityRequireActivity, false);
                            break;
                        }
                        break;
                    default:
                        PosterDialogFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt();
                        break;
                }
            }
        });
        ameqpsol ameqpsolVar2 = (ameqpsol) vrahqpbl();
        final int i2 = 1;
        ameqpsolVar2.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.fragment.vmkneqpo
            public final /* synthetic */ PosterDialogFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        PosterDialogFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ivhgbltu ivhgbltuVar = this$0.irdyhqob;
                        if (ivhgbltuVar != null) {
                            FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                            rcmdsgjl.cmdkheqj(ivhgbltuVar, fragmentActivityRequireActivity, false);
                            break;
                        }
                        break;
                    default:
                        PosterDialogFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt();
                        break;
                }
            }
        });
    }
}