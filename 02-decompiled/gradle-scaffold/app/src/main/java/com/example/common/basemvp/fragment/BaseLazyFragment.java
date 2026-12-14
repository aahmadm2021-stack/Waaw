package com.example.common.basemvp.fragment;

import android.os.Bundle;
import android.view.View;
import icdyhqxu.vmkneqpo;
import ivrchsgj.vmkneqpo;
import kotlin.jvm.internal.cdhnwfbx;

public abstract class BaseLazyFragment<P extends vmkneqpo<?>, T extends icdyhqxu.vmkneqpo> extends BaseFragment<P, T> {

    public boolean f٦٨٤٢vrmdykex;

    public final void onDestroyView() {
        super.onDestroyView();
        this.f٦٨٤٢vrmdykex = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super.onResume();
        if (this.f٦٨٤٢vrmdykex || isHidden()) {
            return;
        }
        vcdkgjlt();
        this.f٦٨٤٢vrmdykex = true;
    }

    @Override // com.example.common.basemvp.fragment.BaseFragment
    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
    }
}