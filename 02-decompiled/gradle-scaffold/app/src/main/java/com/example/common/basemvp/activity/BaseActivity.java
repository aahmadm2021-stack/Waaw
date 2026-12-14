package com.example.common.basemvp.activity;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowInsetsController;
import androidx.activity.cdhnwfbx;
import androidx.core.view.hnqsgjbt;
import com.example.common.utils.icmdnblx;
import com.trello.rxlifecycle3.components.support.RxAppCompatActivity;
import com.wanxing.module_login.ui.activity.LoginActivity;
import ivrchsgj.vmkneqpo;
import mdhnqpfx.ameqpsol;
import rmkpgoxt.cmnpsoju;

public abstract class BaseActivity<P extends ivrchsgj.vmkneqpo<?>> extends RxAppCompatActivity {

    public static final /* synthetic */ int f٦٨٠٢irdyhqob = 0;

    public final String f٦٨٠٣adhwqgfj = "LANGUAFE";

    public final int f٦٨٠٤ikhwpfjl = -2;

    public P f٦٨٠٥vrmdykex;

    public abstract P adynwesg();

    /* JADX WARN: Multi-variable type inference failed */
    public final Resources getResources() {
        Resources resources = super/*androidx.appcompat.app.AppCompatActivity*/.getResources();
        Configuration configuration = new Configuration();
        configuration.setToDefaults();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return resources;
    }

    public boolean iadhwegf() {
        return this instanceof LoginActivity;
    }

    public final void iamhqsgx(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            if (i2 < 30) {
                getWindow().setNavigationBarColor(getResources().getColor(i));
            }
        } else {
            WindowInsetsController insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(16, 16);
                getWindow().setNavigationBarColor(getResources().getColor(i));
            }
        }
    }

    public cdhnwfbx idywqpfx() {
        return null;
    }

    public abstract void init();

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        String str = this.f٦٨٠٣adhwqgfj;
        int i = this.f٦٨٠٤ikhwpfjl;
        int iIntValue = ameqpsol.vmkneqpo(i, str).intValue();
        if (iIntValue != i) {
            rcmwqgoj.ameqpsol.cmnpsoju(iIntValue, getApplicationContext());
        }
        super.onCreate(bundle);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        this.f٦٨٠٥vrmdykex = (P) adynwesg();
        init();
        com.example.common.utils.vmkneqpo.f٧٣٦٠vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٨ameqpsol.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٩cmnpsoju.add(this);
        if (iadhwegf()) {
            cmnpsoju.cmnpsoju().cmdkheqj(this);
        }
        cdhnwfbx cdhnwfbxVarIdywqpfx = idywqpfx();
        if (cdhnwfbxVarIdywqpfx != null) {
            getOnBackPressedDispatcher().vmkneqpo(this, cdhnwfbxVarIdywqpfx);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        if (iadhwegf()) {
            cmnpsoju.cmnpsoju().rmykpgbt(this);
        }
        rcdeqgof().cmnpsoju();
        com.example.common.utils.vmkneqpo.f٧٣٦٠vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٨ameqpsol.getClass();
        com.example.common.utils.vmkneqpo.f٧٣٥٩cmnpsoju.remove(this);
    }

    public final void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        icmdnblx.cmnpsoju();
    }

    public final P rcdeqgof() {
        P p = this.f٦٨٠٥vrmdykex;
        if (p != null) {
            return p;
        }
        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("mPresent");
        throw null;
    }

    public final void vrahqpbl(boolean z) {
        hnqsgjbt hnqsgjbtVar = new hnqsgjbt(getWindow(), getWindow().getDecorView());
        hnqsgjbtVar.cmnpsoju(z);
        hnqsgjbtVar.vmkneqpo(z);
    }
}