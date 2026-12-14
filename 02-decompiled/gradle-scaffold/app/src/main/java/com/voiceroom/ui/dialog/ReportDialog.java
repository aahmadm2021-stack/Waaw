package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.vmnepjlt;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.http.RetrofitManager2;
import java.util.List;
import java.util.WeakHashMap;
import rcmqpgjt.akwqpsfx;
import rykwsojt.cyhsoblu;
import rykwsojt.ivrhnwfl;

public final class ReportDialog extends BaseDialogFragment<cyhsoblu> {
    public String adhwqgfj;
    public String ikhwpfjl;
    public String ivramyku;
    public final List<Integer> rayksgxt = kotlin.collections.rachnptu.adhwqgfj(R.string.text_room_report_1, R.string.text_room_report_2, R.string.text_room_report_3, R.string.text_room_report_4, R.string.text_report_child_abuse);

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

    public final void bindData() {
        int i = 1;
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ConstraintLayout constraintLayout = ((cyhsoblu) ((BaseDialogFragment) this).mBinding).vmkneqpo;
        cmnpsoju cmnpsojuVar = new cmnpsoju(i);
        WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
        vmnepjlt.vrmdykex.icdkqoxt(constraintLayout, cmnpsojuVar);
        ((cyhsoblu) ((BaseDialogFragment) this).mBinding).ivramyku.setLayoutManager(new LinearLayoutManager(getContext()));
        final vmkneqpo vmkneqpoVar = new vmkneqpo();
        ((cyhsoblu) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter(vmkneqpoVar);
        vmkneqpoVar.vmnepjlt(this.rayksgxt);
        ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj() { // from class: com.voiceroom.ui.dialog.irdyhqob
            /* JADX WARN: Code duplicated, block: B:13:0x006f  */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar2, View view, int i2) {
                ReportDialog reportDialog = this.rayksgxt;
                ReportDialog.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                String str = reportDialog.ikhwpfjl;
                if (str != null) {
                    FragmentManager parentFragmentManager = reportDialog.getParentFragmentManager();
                    Bundle bundle = new Bundle();
                    Object obj = ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar3).neqsfblt.get(i2);
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(obj, "adapter.data[position]");
                    bundle.putInt("typeRes", ((Number) obj).intValue());
                    kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
                    parentFragmentManager.irmneolu(bundle, str);
                    reportDialog.dismissAllowingStateLoss();
                    return;
                }
                String str2 = reportDialog.ivramyku;
                if (str2 != null) {
                    String str3 = reportDialog.adhwqgfj;
                    if (str3 != null) {
                        kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                        if (str3.equals("YES")) {
                            Object obj2 = ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar3).neqsfblt.get(i2);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(obj2, "adapter.data[position]");
                            String string = reportDialog.getString(((Number) obj2).intValue());
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(adapter.data[position])");
                            kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().icmypjxt(str2, string), new irckwqgf.rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ReportDialog$reportRoom$1
                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_report_success);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, null, null, true, null, 54);
                        } else {
                            Object obj3 = ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar3).neqsfblt.get(i2);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(obj3, "adapter.data[position]");
                            String string2 = reportDialog.getString(((Number) obj3).intValue());
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(adapter.data[position])");
                            kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().acmynblt(str2, string2), new irckwqgf.rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ReportDialog$reportUser$1
                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_report_success);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, null, null, true, null, 54);
                        }
                    } else {
                        Object obj4 = ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar3).neqsfblt.get(i2);
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(obj4, "adapter.data[position]");
                        String string3 = reportDialog.getString(((Number) obj4).intValue());
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(string3, "getString(adapter.data[position])");
                        kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().acmynblt(str2, string3), new irckwqgf.rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ReportDialog$reportUser$1
                            @Override // irckwqgf.rmykpgbt
                            public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_report_success);
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        }, null, null, true, null, 54);
                    }
                }
                reportDialog.dismissAllowingStateLoss();
            }
        };
        ((cyhsoblu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new vrmdykex(this, i));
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
}