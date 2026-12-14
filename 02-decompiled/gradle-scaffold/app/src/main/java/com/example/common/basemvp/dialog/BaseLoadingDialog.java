package com.example.common.basemvp.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.irdyhqob;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.example.common.utils.myweqsfj;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.concurrent.CancellationException;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.vakesoft;

public final class BaseLoadingDialog extends DialogFragment {

    public final String f٦٨١٤adhwqgfj;

    public vakesoft f٦٨١٥ikhwpfjl;

    public irckwqgf.vmkneqpo<cdhnwfbx> f٦٨١٦irdyhqob;

    public irdyhqob f٦٨١٧ivramyku;

    public final boolean f٦٨١٨rayksgxt;

    public final long f٦٨١٩vrmdykex;

    public BaseLoadingDialog() {
        this(false, 1, null);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        try {
            if (!isAdded() || isDetached() || isRemoving()) {
                return;
            }
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void iadhwegf(FragmentManager fragmentManager) {
        String str = this.f٦٨١٤adhwqgfj;
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(fragmentManager, "manager");
        try {
            Fragment fragmentIvhgbltu = fragmentManager.ivhgbltu(str);
            if ((fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) && !isAdded()) {
                vrahqpbl("mDismissed", false);
                vrahqpbl("mShownByMe", true);
                androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(fragmentManager);
                vmkneqpoVar.cmnpsoju(this, str);
                vmkneqpoVar.rmykpgbt(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.style_default_dialog);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "inflater");
        irdyhqob irdyhqobVarAmeqpsol = irdyhqob.ameqpsol(getLayoutInflater(), viewGroup);
        this.f٦٨١٧ivramyku = irdyhqobVarAmeqpsol;
        return (ConstraintLayout) irdyhqobVarAmeqpsol.cmnpsoju;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        vakesoft vakesoftVar = this.f٦٨١٥ikhwpfjl;
        if (vakesoftVar != null) {
            vakesoftVar.ameqpsol((CancellationException) null);
        }
        this.f٦٨١٥ikhwpfjl = null;
        this.f٦٨١٧ivramyku = null;
        irckwqgf.vmkneqpo<cdhnwfbx> vmkneqpoVar = this.f٦٨١٦irdyhqob;
        if (vmkneqpoVar != null) {
            vmkneqpoVar.invoke();
        }
        this.f٦٨١٦irdyhqob = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        irdyhqob irdyhqobVar = this.f٦٨١٧ivramyku;
        if (irdyhqobVar != null) {
            try {
                com.bumptech.glide.ameqpsol.cmnpsoju(getContext()).rayksgxt(this).ihpsofjb((ImageView) irdyhqobVar.ameqpsol);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        vakesoft vakesoftVar = this.f٦٨١٥ikhwpfjl;
        if (vakesoftVar != null) {
            vakesoftVar.ameqpsol((CancellationException) null);
        }
        this.f٦٨١٥ikhwpfjl = null;
        this.f٦٨١٧ivramyku = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bundle, "outState");
        super.onSaveInstanceState(bundle);
        vrahqpbl("mShownByMe", false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(this.f٦٨١٨rayksgxt);
        }
        final WeakReference weakReference = new WeakReference(getDialog());
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.example.common.basemvp.dialog.adhwqgfj
                public final void onShow(DialogInterface dialogInterface) {
                    Window window;
                    WeakReference weakReference2 = weakReference;
                    BaseLoadingDialog baseLoadingDialog = this;
                    Dialog dialog3 = (Dialog) weakReference2.get();
                    if (dialog3 != null && (window = dialog3.getWindow()) != null) {
                        window.setLayout(-1, -1);
                    }
                    vakesoft vakesoftVar = baseLoadingDialog.f٦٨١٥ikhwpfjl;
                    if (vakesoftVar != null) {
                        vakesoftVar.ameqpsol((CancellationException) null);
                    }
                    baseLoadingDialog.f٦٨١٥ikhwpfjl = null;
                    baseLoadingDialog.f٦٨١٥ikhwpfjl = iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(baseLoadingDialog), (kotlin.coroutines.ivramyku) null, (CoroutineStart) null, new BaseLoadingDialog$startAutoHideTimer$1(baseLoadingDialog, new WeakReference(baseLoadingDialog), null), 3);
                }
            });
        }
        irdyhqob irdyhqobVar = this.f٦٨١٧ivramyku;
        if (irdyhqobVar != null) {
            myweqsfj.ikhwpfjl(irdyhqobVar.ameqpsol, R.mipmap.icon_loading_main_tail);
        }
        irdyhqob irdyhqobVar2 = this.f٦٨١٧ivramyku;
        if (irdyhqobVar2 != null) {
            ImageView imageView = irdyhqobVar2.ameqpsol;
            if (!isAdded() || isDetached()) {
                return;
            }
            com.bumptech.glide.ameqpsol.cmnpsoju(getContext()).rayksgxt(this).rmykpgbt().iykwgfbx(R.mipmap.loading_tail).vmkneqpo(new com.bumptech.glide.request.ikhwpfjl()).irneqjbt(true).acyesfbt(imageView);
        }
    }

    public final void vrahqpbl(String str, boolean z) {
        try {
            Field declaredField = DialogFragment.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.valueOf(z));
        } catch (IllegalStateException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    public BaseLoadingDialog(boolean z) {
        this.f٦٨١٨rayksgxt = z;
        this.f٦٨١٤adhwqgfj = "BaseLoadingDialog";
        this.f٦٨١٩vrmdykex = 5000L;
    }

    public /* synthetic */ BaseLoadingDialog(boolean z, int i, rmykpgbt rmykpgbtVar) {
        this((i & 1) != 0 ? false : z);
    }
}