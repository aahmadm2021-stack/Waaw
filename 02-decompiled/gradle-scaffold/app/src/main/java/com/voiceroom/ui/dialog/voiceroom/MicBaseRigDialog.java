package com.voiceroom.ui.dialog.voiceroom;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.collections.EmptyList;
import rykwsojt.cyhsoblu;
import rykwsojt.ivrhnwfl;

public final class MicBaseRigDialog extends BaseDialogFragment<cyhsoblu> {
    public final rmykpgbt<? super Integer, cdhnwfbx> ivramyku;
    public final List<Integer> rayksgxt;

    public static final class vmkneqpo extends BaseBindingAdapter<Integer, ivrhnwfl> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            return ivrhnwfl.vmkneqpo(((com.chad.library.adapter.base.vmkneqpo) this).rweobxtu, viewGroup);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            int iIntValue = ((Number) obj).intValue();
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
            ((ivrhnwfl) helper.ivramyku).cmnpsoju.setText(iIntValue);
        }
    }

    public MicBaseRigDialog() {
        this.rayksgxt = EmptyList.rayksgxt;
    }

    public final void bindData() {
        ((cyhsoblu) ((BaseDialogFragment) this).mBinding).ivramyku.setLayoutManager(new LinearLayoutManager(getContext()));
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        ((cyhsoblu) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter(vmkneqpoVar);
        vmkneqpoVar.vmnepjlt(this.rayksgxt);
        ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar).irdyhqob = new irdyhqob(this, 1);
        ((cyhsoblu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new com.voiceroom.ui.dialog.voiceroom.vmkneqpo(this, 0));
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        return cyhsoblu.vmkneqpo(layoutInflater, viewGroup);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vrahqpbl(FragmentManager fragmentManager) {
        super.show(fragmentManager, "MicBaseRigDialog");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MicBaseRigDialog(List<Integer> list, rmykpgbt<? super Integer, cdhnwfbx> block) {
        this();
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(list, "list");
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(block, "block");
        this.rayksgxt = list;
        this.ivramyku = block;
    }
}