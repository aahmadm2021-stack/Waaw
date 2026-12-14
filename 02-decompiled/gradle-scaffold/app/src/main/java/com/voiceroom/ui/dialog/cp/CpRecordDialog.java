package com.voiceroom.ui.dialog.cp;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.irdyhqob;
import com.net.retrofit.http.RetrofitManager2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.ui.adapter.CpRecordAdapter;
import java.util.Collection;
import java.util.List;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rcmqpgjt.akwqpsfx;
import rcmqpgjt.cmhnepox;
import rykwsojt.dyhsfjxt;

public final class CpRecordDialog extends BaseDialogFragment<dyhsfjxt> {
    public int adhwqgfj;
    public cmnpsoju ivramyku;
    public final rayksgxt rayksgxt = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<CpRecordAdapter>() { // from class: com.voiceroom.ui.dialog.cp.CpRecordDialog$cpRecordAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final CpRecordAdapter invoke() {
            return new CpRecordAdapter();
        }
    });

    public static final void vrahqpbl(CpRecordDialog cpRecordDialog, cmhnepox cmhnepoxVar) {
        Collection collectionCmnpsoju;
        List listCmnpsoju;
        ((dyhsfjxt) ((BaseDialogFragment) cpRecordDialog).mBinding).rayksgxt.ihpsofjb(true);
        if (cpRecordDialog.adhwqgfj == 0) {
            if (cmhnepoxVar != null && cmhnepoxVar.cmnpsoju() != null) {
                cpRecordDialog.iadhwegf().vmnepjlt(cmhnepoxVar.cmnpsoju());
            }
            if (cmhnepoxVar != null && (listCmnpsoju = cmhnepoxVar.cmnpsoju()) != null && listCmnpsoju.isEmpty()) {
                cpRecordDialog.iadhwegf().rweobxtu(((dyhsfjxt) ((BaseDialogFragment) cpRecordDialog).mBinding).ameqpsol, R.layout.view_empty);
            }
        } else if (cmhnepoxVar != null && (collectionCmnpsoju = cmhnepoxVar.cmnpsoju()) != null) {
            cpRecordDialog.iadhwegf().ameqpsol(collectionCmnpsoju);
        }
        if (cmhnepoxVar != null ? cdhnwfbx.vmkneqpo(cmhnepoxVar.vmkneqpo(), Boolean.TRUE) : false) {
            cpRecordDialog.iadhwegf().rachnptu();
        } else {
            cpRecordDialog.iadhwegf().ircmdwst(true);
        }
    }

    public final void bindData() {
        RecyclerView recyclerView = ((dyhsfjxt) ((BaseDialogFragment) this).mBinding).ameqpsol;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(iadhwegf());
        int color = Color.parseColor("#631030");
        irdyhqob.vmkneqpo vmkneqpoVar = irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        int iVmkneqpo = irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 8.0f);
        Context contextRequireContext2 = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
        int iVmkneqpo2 = irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext2, 1.0f);
        int color2 = Color.parseColor("#EEEEEE");
        Context contextRequireContext3 = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext3, "requireContext()");
        recyclerView.addItemDecoration(new irayqsjb.vmkneqpo(color, iVmkneqpo, iVmkneqpo2, color2, irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext3, 12.0f), false, 32, (rmykpgbt) null));
        ((dyhsfjxt) ((BaseDialogFragment) this).mBinding).rayksgxt.idwesgbx = new cmnpsoju(this);
        this.ivramyku = new cmnpsoju(this);
        iadhwegf().iramdesf(this.ivramyku, ((dyhsfjxt) ((BaseDialogFragment) this).mBinding).ameqpsol);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dyhsfjxt) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.CpRecordDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                CpRecordDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((dyhsfjxt) ((BaseDialogFragment) this).mBinding).rayksgxt.vrmdykex();
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_cp_record, (ViewGroup) null, false);
        int i = R.id.iv_cp_record;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_cp_record, constraintLayoutInflate) != null) {
            i = R.id.iv_cp_rule_dismiss;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_cp_rule_dismiss, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.rv_cp_record_list;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_cp_record_list, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.sml_cp_record_list;
                    SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sml_cp_record_list, constraintLayoutInflate);
                    if (smartRefreshLayoutIcdkqoxt != null) {
                        i = R.id.tv_cp_record;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_record, constraintLayoutInflate) != null) {
                            return new dyhsfjxt(constraintLayoutInflate, imageViewIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final CpRecordAdapter iadhwegf() {
        return (CpRecordAdapter) this.rayksgxt.getValue();
    }

    public final void mdkepoxu() {
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().rcmobxtu(this.adhwqgfj), new irckwqgf.rmykpgbt<akwqpsfx<cmhnepox>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.CpRecordDialog$getCpRecordList$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<cmhnepox> akwqpsfxVar) {
                akwqpsfx<cmhnepox> akwqpsfxVar2 = akwqpsfxVar;
                CpRecordDialog.vrahqpbl(this.rayksgxt, akwqpsfxVar2 != null ? (cmhnepox) akwqpsfxVar2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.CpRecordDialog$getCpRecordList$2
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                ((Number) num).intValue();
                cdhnwfbx.adhwqgfj(str, "<anonymous parameter 1>");
                CpRecordDialog.vrahqpbl(this.rayksgxt, null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, true, null, 52), ((BaseDialogFragment) this).mCompositeDisposable);
    }
}