package com.wanxing.module_main.ui.fragment.userBackpack;

import com.bufallobill.pikatburungributmerdu.R;

import android.widget.TextView;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import icdyhqxu.vmkneqpo;
import kotlin.text.rachnptu;

public abstract class BaseBackFragment<T extends icdyhqxu.vmkneqpo> extends BaseFragment<T> {
    public boolean ikhwpfjl = true;

    public abstract void ircdkpjt();

    public final void irmysgfb(TextView textView, MallBean mallBean) {
        if (rachnptu.rmdnweqx(mallBean != null ? mallBean.ikhwpfjl() : null, "FOREVER", false)) {
            textView.setText(getString(R.string.text_permanent));
            textView.setTextDirection(getResources().getConfiguration().getLayoutDirection() == 1 ? 4 : 3);
        } else {
            textView.setText(com.example.common.utils.ivramyku.ivramyku().vmkneqpo(mallBean != null ? mallBean.adhwqgfj() : null));
            textView.setTextDirection(3);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.ikhwpfjl) {
            this.ikhwpfjl = false;
            ircdkpjt();
        }
    }
}