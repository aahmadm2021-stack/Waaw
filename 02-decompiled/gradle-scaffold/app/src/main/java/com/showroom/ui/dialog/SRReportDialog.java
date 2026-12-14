package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.vmnepjlt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.http.RetrofitManager2;
import dykhpgtu.neqsfblt;
import dykhpgtu.rdheqgof;
import irckwqgf.rmykpgbt;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import rcmqpgjt.akwqpsfx;

public final class SRReportDialog extends BaseDialogFragment<neqsfblt> {
    public String adhwqgfj;
    public String ivramyku;
    public final List<Integer> rayksgxt = rachnptu.adhwqgfj(R.string.text_room_report_1, R.string.text_room_report_2, R.string.text_room_report_3, R.string.text_room_report_4, R.string.text_report_child_abuse);

    public static final class vmkneqpo extends BaseBindingAdapter<Integer, rdheqgof> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            TextView textViewInflate = ((com.chad.library.adapter.base.vmkneqpo) this).rweobxtu.inflate(R.layout.item_sr_dialog_report, viewGroup, false);
            if (textViewInflate == null) {
                throw new NullPointerException("rootView");
            }
            TextView textView = textViewInflate;
            return new rdheqgof(textView, textView);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            int iIntValue = ((Number) obj).intValue();
            cdhnwfbx.adhwqgfj(helper, "helper");
            ((rdheqgof) helper.ivramyku).cmnpsoju.setText(iIntValue);
        }
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ConstraintLayout constraintLayout = ((neqsfblt) ((BaseDialogFragment) this).mBinding).vmkneqpo;
        com.netease.nimlib.j.vmkneqpo vmkneqpoVar = new com.netease.nimlib.j.vmkneqpo(18);
        WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
        vmnepjlt.vrmdykex.icdkqoxt(constraintLayout, vmkneqpoVar);
        ((neqsfblt) ((BaseDialogFragment) this).mBinding).ivramyku.setLayoutManager(new LinearLayoutManager(getContext()));
        vmkneqpo vmkneqpoVar2 = new vmkneqpo();
        ((neqsfblt) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter(vmkneqpoVar2);
        vmkneqpoVar2.vmnepjlt(this.rayksgxt);
        ((com.chad.library.adapter.base.vmkneqpo) vmkneqpoVar2).irdyhqob = new cnwepblu.rayksgxt(20, this, vmkneqpoVar2);
        ((neqsfblt) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 4));
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_room_report, viewGroup, false);
        int i = R.id.bvVoiceRoomGift;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvVoiceRoomGift, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.view;
            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
            if (viewIcdkqoxt2 != null) {
                i = R.id.voice_room_btn_dialog_mic_base_rig;
                Button buttonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_dialog_mic_base_rig, constraintLayoutInflate);
                if (buttonIcdkqoxt != null) {
                    i = R.id.voice_room_rv_dialog_mic_base_rig;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rv_dialog_mic_base_rig, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        return new neqsfblt(constraintLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, buttonIcdkqoxt, recyclerViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final void iadhwegf(String str, String str2) {
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().acmynblt(str, str2), new rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRReportDialog$reportUser$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_report_success);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, true, null, 54), ((BaseDialogFragment) this).mCompositeDisposable);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vrahqpbl(String str, String str2) {
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().icmypjxt(str, str2), new rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRReportDialog$reportRoom$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_report_success);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, true, null, 54), ((BaseDialogFragment) this).mCompositeDisposable);
    }
}