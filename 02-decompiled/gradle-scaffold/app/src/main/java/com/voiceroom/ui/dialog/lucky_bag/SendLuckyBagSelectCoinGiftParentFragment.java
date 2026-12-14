package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.showroom.ui.dialog.ameqpsol;
import com.voiceroom.base.BaseFragment;
import icdyhqxu.vmkneqpo;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.ikhwqplt;

public final class SendLuckyBagSelectCoinGiftParentFragment extends BaseFragment<ikhwqplt> {
    public Boolean irdyhqob;
    public final SendLuckyBagCoinFragment ikhwpfjl = new SendLuckyBagCoinFragment();
    public final SendLuckyBagGiftFragment vrmdykex = new SendLuckyBagGiftFragment();

    @Override // com.voiceroom.base.BaseFragment
    public final vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_send_lucky_bag_select_coin_gift_parent, (ViewGroup) null, false);
        int i = R.id.fl_fragment;
        if (cdhnwfbx.icdkqoxt(R.id.fl_fragment, constraintLayoutInflate) != null) {
            i = R.id.rg_tab;
            RadioGroup radioGroupIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.rg_tab, constraintLayoutInflate);
            if (radioGroupIcdkqoxt != null) {
                i = R.id.tv_tab_coin;
                RadioButton radioButtonIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_tab_coin, constraintLayoutInflate);
                if (radioButtonIcdkqoxt != null) {
                    i = R.id.tv_tab_gift;
                    RadioButton radioButtonIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_tab_gift, constraintLayoutInflate);
                    if (radioButtonIcdkqoxt2 != null) {
                        return new ikhwqplt(constraintLayoutInflate, radioGroupIcdkqoxt, radioButtonIcdkqoxt, radioButtonIcdkqoxt2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ikhwqplt ikhwqpltVarVrahqpbl = vrahqpbl();
        ikhwqpltVarVrahqpbl.cmnpsoju.setOnCheckedChangeListener(new ameqpsol(this, 3));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vrahqpbl().ameqpsol.setSelected(true);
        FragmentManager childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
        vmkneqpoVar.adhwqgfj(R.id.fl_fragment, this.ikhwpfjl, (String) null, 1);
        SendLuckyBagGiftFragment sendLuckyBagGiftFragment = this.vrmdykex;
        vmkneqpoVar.adhwqgfj(R.id.fl_fragment, sendLuckyBagGiftFragment, (String) null, 1);
        vmkneqpoVar.cdhnwfbx(sendLuckyBagGiftFragment);
        vmkneqpoVar.vrdkhpbx();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}