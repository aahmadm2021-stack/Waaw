package com.wanxing.module_login.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import dykhpgtu.rhneqgoj;

public final class UnknownDialogFragment extends AbstractBannerFragment<Object, rhneqgoj> {
    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.fragment_login_unknown, (ViewGroup) null, false);
        if (linearLayoutInflate != null) {
            return new rhneqgoj((ViewGroup) linearLayoutInflate, 1);
        }
        throw new NullPointerException("rootView");
    }

    @Override // com.wanxing.module_login.ui.fragment.AbstractBannerFragment
    public final Class<Object> vayhefxu() {
        return null;
    }
}