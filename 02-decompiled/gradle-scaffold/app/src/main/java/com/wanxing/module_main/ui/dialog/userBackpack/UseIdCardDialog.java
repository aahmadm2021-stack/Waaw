package com.wanxing.module_main.ui.dialog.userBackpack;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.MallBean;
import com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardFragment;
import com.wanxing.module_main.ui.fragment.useIdCard.UseIdCardSuccessFragment;
import com.wanxing.module_main.ui.viewmodel.UseIdCardViewModel;
import dykhpgtu.ivknsgbu;
import irckwqgf.rmykpgbt;
import java.io.Serializable;
import kotlin.cdhnwfbx;
import kotlin.cmnpsoju;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class UseIdCardDialog extends BaseDialogFragment<ivknsgbu> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UseIdCardViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.dialog.userBackpack.UseIdCardDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.dialog.userBackpack.UseIdCardDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt ivramyku = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<UseIdCardFragment>() { // from class: com.wanxing.module_main.ui.dialog.userBackpack.UseIdCardDialog$userIdCardFragment$2
        @Override // irckwqgf.vmkneqpo
        public final UseIdCardFragment invoke() {
            return new UseIdCardFragment();
        }
    });
    public final kotlin.rayksgxt adhwqgfj = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<UseIdCardSuccessFragment>() { // from class: com.wanxing.module_main.ui.dialog.userBackpack.UseIdCardDialog$userIdCardSuccessFragment$2
        @Override // irckwqgf.vmkneqpo
        public final UseIdCardSuccessFragment invoke() {
            return new UseIdCardSuccessFragment();
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("mallBean") : null;
        iadhwegf().ivramyku.ihpsofjb(serializable instanceof MallBean ? (MallBean) serializable : null);
        iadhwegf().adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.userBackpack.UseIdCardDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    UseIdCardDialog useIdCardDialog = UseIdCardDialog.this;
                    useIdCardDialog.dismissAllowingStateLoss();
                    useIdCardDialog.iadhwegf().adhwqgfj.ihpsofjb(Boolean.FALSE);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.userBackpack.UseIdCardDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    UseIdCardDialog useIdCardDialog = UseIdCardDialog.this;
                    useIdCardDialog.iadhwegf().ikhwpfjl.ihpsofjb(Boolean.FALSE);
                    useIdCardDialog.vrahqpbl(1);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        vrahqpbl(0);
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_use_id_card, viewGroup, false);
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_use_id_card, constraintLayoutInflate) != null) {
            return new ivknsgbu(constraintLayoutInflate, 4);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.fl_use_id_card)));
    }

    public final UseIdCardViewModel iadhwegf() {
        return (UseIdCardViewModel) this.rayksgxt.getValue();
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-2, getScreenHeightProportion());
    }

    public final void vrahqpbl(int i) {
        Fragment fragment = i == 0 ? (UseIdCardFragment) this.ivramyku.getValue() : (UseIdCardSuccessFragment) this.adhwqgfj.getValue();
        Fragment fragmentRmkwqpsb = getChildFragmentManager().rmkwqpsb(R.id.fl_use_id_card);
        if (fragmentRmkwqpsb != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager);
            vmkneqpoVar.rachnptu(fragmentRmkwqpsb);
            vmkneqpoVar.rmykpgbt(true);
        }
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = rayksgxt.ivramyku(childFragmentManager2, childFragmentManager2);
        vmkneqpoVarIvramyku.ikhwpfjl(R.id.fl_use_id_card, fragment, fragment.getClass().getName());
        vmkneqpoVarIvramyku.rmykpgbt(true);
    }
}