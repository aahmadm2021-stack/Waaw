package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.voiceroom.ui.viewmodel.RewardDetailListViewModel;
import java.util.List;
import rcmqpgjt.cmdkqsjb;
import rykwsojt.iadyhgfj;
import rykwsojt.irkhwblu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomRewardDetailListDialog extends BaseDialogFragment<iadyhgfj> {
    public final RewardDetailAdapter adhwqgfj;
    public String ivramyku;
    public final ViewModelLazy rayksgxt;

    public static final class RewardDetailAdapter extends BaseBindingAdapter<cmdkqsjb, irkhwblu> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            return irkhwblu.vmkneqpo(layoutInflater, viewGroup);
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            kotlin.cdhnwfbx cdhnwfbxVar;
            Integer numIvramyku;
            String string;
            String strVmkneqpo;
            Integer numVmkneqpo;
            Long lAmeqpsol;
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            cmdkqsjb cmdkqsjbVar = (cmdkqsjb) obj;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
            String str = "";
            icdyhqxu.vmkneqpo vmkneqpoVar = helper.ivramyku;
            if (cmdkqsjbVar == null || (lAmeqpsol = cmdkqsjbVar.ameqpsol()) == null) {
                cdhnwfbxVar = null;
            } else {
                long jLongValue = lAmeqpsol.longValue();
                String strCmnpsoju = com.example.common.utils.ivramyku.ivramyku().cmnpsoju(Long.valueOf(jLongValue));
                String strRayksgxt = com.example.common.utils.ivramyku.ivramyku().rayksgxt(Long.valueOf(jLongValue));
                ((irkhwblu) vmkneqpoVar).ikhwpfjl.setText((strCmnpsoju == null || strCmnpsoju.length() == 0 || strRayksgxt == null || strRayksgxt.length() == 0) ? "" : cmpsfbxt.vrmdykex.cmdkheqj(strCmnpsoju, " ", strRayksgxt));
                cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
            }
            if (cdhnwfbxVar == null) {
                ((irkhwblu) vmkneqpoVar).ikhwpfjl.setText("");
            }
            irkhwblu irkhwbluVar = (irkhwblu) vmkneqpoVar;
            TextView textView = irkhwbluVar.vrmdykex;
            if (cmdkqsjbVar == null || (numIvramyku = cmdkqsjbVar.ivramyku()) == null) {
                numIvramyku = "";
            }
            textView.setText(numIvramyku.toString());
            TextView textView2 = irkhwbluVar.ivramyku;
            if (cmdkqsjbVar == null || (numVmkneqpo = cmdkqsjbVar.vmkneqpo()) == null || numVmkneqpo.intValue() != 0) {
                if (cmdkqsjbVar != null && (strVmkneqpo = cmdkqsjbVar.vmkneqpo()) != null) {
                    str = strVmkneqpo;
                }
                string = str.toString();
            } else {
                string = StringExtKt.rayksgxt(R.string.voiceroom_text_owner);
            }
            textView2.setText(string);
            boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(cmdkqsjbVar != null ? cmdkqsjbVar.rayksgxt() : null, "GOLD");
            ImageView imageView = irkhwbluVar.ameqpsol;
            LinearLayout linearLayout = irkhwbluVar.rayksgxt;
            ImageView imageView2 = irkhwbluVar.cmnpsoju;
            TextView textView3 = irkhwbluVar.adhwqgfj;
            if (zVmkneqpo) {
                imageView2.setImageResource(R.mipmap.icon_gold);
                hnqsgjbt.adhwqgfj(textView3, true);
                hnqsgjbt.adhwqgfj(linearLayout, true);
                hnqsgjbt.adhwqgfj(imageView, true);
                textView3.setText(String.valueOf(cmdkqsjbVar.adhwqgfj()));
                return;
            }
            String strCmnpsoju2 = cmdkqsjbVar != null ? cmdkqsjbVar.cmnpsoju() : null;
            float f = 34;
            com.example.common.utils.myweqsfj.rmykpgbt(imageView2, strCmnpsoju2, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            hnqsgjbt.adhwqgfj(textView3, false);
            hnqsgjbt.adhwqgfj(linearLayout, false);
            hnqsgjbt.adhwqgfj(imageView, true);
        }
    }

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public VoiceRoomRewardDetailListDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRewardDetailListDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(RewardDetailListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRewardDetailListDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.adhwqgfj = new RewardDetailAdapter();
    }

    public final void bindData() {
        RecyclerView recyclerView = ((iadyhgfj) ((BaseDialogFragment) this).mBinding).rayksgxt;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(this.adhwqgfj);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((iadyhgfj) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRewardDetailListDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomRewardDetailListDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("roomId") : null;
        if (string == null || string.length() == 0) {
            dismissAllowingStateLoss();
            return;
        }
        this.ivramyku = string;
        ViewModelLazy viewModelLazy = this.rayksgxt;
        RewardDetailListViewModel rewardDetailListViewModel = (RewardDetailListViewModel) viewModelLazy.getValue();
        String str = this.ivramyku;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
            throw null;
        }
        rewardDetailListViewModel.ivramyku(str);
        ((RewardDetailListViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends cmdkqsjb>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomRewardDetailListDialog$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends cmdkqsjb> list) {
                List<? extends cmdkqsjb> list2 = list;
                VoiceRoomRewardDetailListDialog voiceRoomRewardDetailListDialog = this.rayksgxt;
                VoiceRoomRewardDetailListDialog.RewardDetailAdapter rewardDetailAdapter = voiceRoomRewardDetailListDialog.adhwqgfj;
                if (list2 == null || !list2.isEmpty()) {
                    rewardDetailAdapter.vmnepjlt(list2 != null ? kotlin.collections.neqsfblt.ivknsgbu((Iterable) list2, new myweqsfj()) : null);
                } else if (((com.chad.library.adapter.base.vmkneqpo) rewardDetailAdapter).myweqsfj == null) {
                    rewardDetailAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(voiceRoomRewardDetailListDialog.getLayoutInflater(), ((iadyhgfj) ((BaseDialogFragment) voiceRoomRewardDetailListDialog).mBinding).rayksgxt).cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final float getDimAmount() {
        return 0.5f;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_reward_detail_list, (ViewGroup) null, false);
        int i = R.id.bg;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.close;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.close, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.rv_reward_detail;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_reward_detail, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.title;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title, constraintLayoutInflate) != null) {
                        i = R.id.title_bg;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bg, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            i = R.id.titleLin;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleLin, constraintLayoutInflate) != null) {
                                return new iadyhgfj(constraintLayoutInflate, viewIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, viewIcdkqoxt2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}