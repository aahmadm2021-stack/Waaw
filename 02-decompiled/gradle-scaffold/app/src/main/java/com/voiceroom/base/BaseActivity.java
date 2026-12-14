package com.voiceroom.base;

import android.R;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.irdyhqob;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.hnqsgjbt;
import androidx.core.view.vmnepjlt;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.icdkqoxt;
import com.example.common.utils.icmdnblx;
import com.example.common.view.web.H5WebActivity;
import icdyhqxu.vmkneqpo;
import irckwqgf.rmykpgbt;
import java.util.WeakHashMap;
import kotlin.jvm.internal.cdhnwfbx;

public abstract class BaseActivity<T extends icdyhqxu.vmkneqpo> extends AppCompatActivity implements cmnpsoju {
    public static final /* synthetic */ int ikhwpfjl = 0;
    public BaseLoadingDialog adhwqgfj;
    public T ivramyku;

    public final T adynwesg() {
        T t = this.ivramyku;
        if (t != null) {
            return t;
        }
        cdhnwfbx.vrdkhpbx("mBinding");
        throw null;
    }

    public androidx.activity.cdhnwfbx iadhwegf() {
        return null;
    }

    public void iamhqsgx() {
        irdyhqob.vmkneqpo(this);
        mdkepoxu(false);
    }

    public abstract void idywqpfx();

    public final void mdkepoxu(boolean z) {
        hnqsgjbt hnqsgjbtVar = new hnqsgjbt(getWindow(), getWindow().getDecorView());
        hnqsgjbtVar.cmnpsoju(z);
        hnqsgjbtVar.vmkneqpo(z);
    }

    public void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        iamhqsgx();
        LayoutInflater layoutInflater = getLayoutInflater();
        cdhnwfbx.ivramyku(layoutInflater, "layoutInflater");
        this.ivramyku = (T) rcdeqgof(layoutInflater);
        setContentView(adynwesg().cmnpsoju());
        com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.ameqpsol.getClass();
        com.example.common.utils.vmkneqpo.cmnpsoju.add(this);
        if (vknwsglu()) {
            rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        }
        rkepsjbu();
        vrahqpbl();
        idywqpfx();
        View viewFindViewById = findViewById(R.id.ibBack);
        if (viewFindViewById != null) {
            com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(viewFindViewById, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>(this) { // from class: com.voiceroom.base.BaseActivity$initCommon$1
                public final /* synthetic */ BaseActivity<icdyhqxu.vmkneqpo> rayksgxt;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.rayksgxt = this;
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(View view) {
                    View it = view;
                    cdhnwfbx.adhwqgfj(it, "it");
                    this.rayksgxt.finish();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.iv_back);
        if (viewFindViewById2 != null) {
            com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(viewFindViewById2, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>(this) { // from class: com.voiceroom.base.BaseActivity$initCommon$2
                public final /* synthetic */ BaseActivity<icdyhqxu.vmkneqpo> rayksgxt;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.rayksgxt = this;
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(View view) {
                    View it = view;
                    cdhnwfbx.adhwqgfj(it, "it");
                    this.rayksgxt.finish();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        }
        View viewCmnpsoju = adynwesg().cmnpsoju();
        cdhnwfbx.ivramyku(viewCmnpsoju, "mBinding.root");
        viewCmnpsoju.setOnTouchListener(new icdkqoxt(this, viewCmnpsoju));
        androidx.activity.cdhnwfbx cdhnwfbxVarIadhwegf = iadhwegf();
        if (cdhnwfbxVarIadhwegf != null) {
            getOnBackPressedDispatcher().vmkneqpo(this, cdhnwfbxVarIadhwegf);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        BaseLoadingDialog baseLoadingDialog = this.adhwqgfj;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismissAllowingStateLoss();
        }
        this.adhwqgfj = null;
        if (vknwsglu()) {
            rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
        }
        com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.ameqpsol.getClass();
        com.example.common.utils.vmkneqpo.cmnpsoju.remove(this);
    }

    public final void onUserInteraction() {
        super/*android.app.Activity*/.onUserInteraction();
        Log.e("用户是否活跃", "用户交互了(mvvm)");
        icmdnblx.cmnpsoju();
    }

    public abstract T rcdeqgof(LayoutInflater layoutInflater);

    public abstract void rkepsjbu();

    @Override // com.voiceroom.base.cmnpsoju
    public void rmykpgbt(boolean z) {
        if (isFinishing() || isDestroyed()) {
            BaseLoadingDialog baseLoadingDialog = this.adhwqgfj;
            if (baseLoadingDialog != null) {
                baseLoadingDialog.dismissAllowingStateLoss();
            }
            this.adhwqgfj = null;
            return;
        }
        if (!z) {
            try {
                BaseLoadingDialog baseLoadingDialog2 = this.adhwqgfj;
                if (baseLoadingDialog2 != null) {
                    baseLoadingDialog2.dismissAllowingStateLoss();
                }
                this.adhwqgfj = null;
                return;
            } catch (Exception unused) {
                this.adhwqgfj = null;
                return;
            }
        }
        try {
            BaseLoadingDialog baseLoadingDialog3 = this.adhwqgfj;
            if (baseLoadingDialog3 != null) {
                baseLoadingDialog3.dismissAllowingStateLoss();
            }
            this.adhwqgfj = null;
            BaseLoadingDialog baseLoadingDialog4 = new BaseLoadingDialog(false, 1, (kotlin.jvm.internal.rmykpgbt) null);
            this.adhwqgfj = baseLoadingDialog4;
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
            baseLoadingDialog4.iadhwegf(supportFragmentManager);
        } catch (Exception unused2) {
            this.adhwqgfj = null;
        } catch (IllegalStateException unused3) {
            this.adhwqgfj = null;
        }
    }

    public final void vcdkgjlt() {
        FrameLayout frameLayoutFindViewById = findViewById(R.id.content);
        cdhnwfbx.rayksgxt(frameLayoutFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        View childAt = frameLayoutFindViewById.getChildAt(0);
        if (childAt != null) {
            com.netease.nimlib.j.vmkneqpo vmkneqpoVar = new com.netease.nimlib.j.vmkneqpo(24);
            WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
            vmnepjlt.vrmdykex.icdkqoxt(childAt, vmkneqpoVar);
            vmnepjlt.ikhwpfjl.ameqpsol(childAt);
        }
    }

    public boolean vknwsglu() {
        return this instanceof H5WebActivity;
    }

    public abstract void vrahqpbl();
}