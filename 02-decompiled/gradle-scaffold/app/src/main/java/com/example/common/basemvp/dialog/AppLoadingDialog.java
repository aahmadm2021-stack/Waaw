package com.example.common.basemvp.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.irdyhqob;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.cdhnwfbx;
import androidx.activity.ircmdwst;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.rmykpgbt;

public final class AppLoadingDialog extends DialogFragment {

    public irdyhqob f٦٨١٢rayksgxt;

    public static final vmkneqpo f٦٨١١ivramyku = new vmkneqpo(null);

    public static final WeakHashMap<FragmentManager, WeakReference<AppLoadingDialog>> f٦٨١٠adhwqgfj = new WeakHashMap<>();

    public static final class cmnpsoju extends cdhnwfbx {
        public cmnpsoju() {
            super(true);
        }

        @Override // androidx.activity.cdhnwfbx
        public final void vmkneqpo() {
            AppLoadingDialog.this.requireActivity().getOnBackPressedDispatcher().ameqpsol();
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.style_default_dialog);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        ircmdwst ircmdwstVarOnCreateDialog = super.onCreateDialog(bundle);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(ircmdwstVarOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        ircmdwst ircmdwstVar = ircmdwstVarOnCreateDialog instanceof ircmdwst ? ircmdwstVarOnCreateDialog : null;
        if (ircmdwstVar == null) {
            ircmdwstVarOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.example.common.basemvp.dialog.vmkneqpo
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    AppLoadingDialog.vmkneqpo vmkneqpoVar = AppLoadingDialog.f٦٨١١ivramyku;
                    AppLoadingDialog appLoadingDialog = this.f٦٨٣٤rayksgxt;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(appLoadingDialog, "this$0");
                    if (i != 4) {
                        return false;
                    }
                    if (keyEvent.getAction() == 1 && !keyEvent.isCanceled()) {
                        appLoadingDialog.requireActivity().getOnBackPressedDispatcher().ameqpsol();
                    }
                    return true;
                }
            });
            return ircmdwstVarOnCreateDialog;
        }
        OnBackPressedDispatcher onBackPressedDispatcher = ircmdwstVar.getOnBackPressedDispatcher();
        cmnpsoju cmnpsojuVar = new cmnpsoju();
        onBackPressedDispatcher.getClass();
        onBackPressedDispatcher.cmnpsoju(cmnpsojuVar);
        return ircmdwstVarOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "inflater");
        irdyhqob irdyhqobVarAmeqpsol = irdyhqob.ameqpsol(layoutInflater, viewGroup);
        this.f٦٨١٢rayksgxt = irdyhqobVarAmeqpsol;
        ConstraintLayout constraintLayout = (ConstraintLayout) irdyhqobVarAmeqpsol.cmnpsoju;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(constraintLayout, "inflate(inflater, contai…lso { binding = it }.root");
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() throws IllegalStateException {
        FragmentManager parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
        WeakHashMap<FragmentManager, WeakReference<AppLoadingDialog>> weakHashMap = f٦٨١٠adhwqgfj;
        WeakReference weakReference = (WeakReference) weakHashMap.get(parentFragmentManager);
        if ((weakReference != null ? (AppLoadingDialog) weakReference.get() : null) == this) {
            weakHashMap.remove(parentFragmentManager);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view;
        irdyhqob irdyhqobVar = this.f٦٨١٢rayksgxt;
        if (irdyhqobVar != null && (view = (ImageView) irdyhqobVar.ameqpsol) != null) {
            com.bumptech.glide.ameqpsol.cmnpsoju(getContext()).rayksgxt(this).ihpsofjb(view);
        }
        this.f٦٨١٢rayksgxt = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, -1);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        irdyhqob irdyhqobVar = this.f٦٨١٢rayksgxt;
        if (irdyhqobVar != null) {
            com.bumptech.glide.ameqpsol.cmnpsoju(getContext()).rayksgxt(this).rmykpgbt().iykwgfbx(R.mipmap.loading_tail).irneqjbt(true).acyesfbt(irdyhqobVar.ameqpsol);
        }
    }
}