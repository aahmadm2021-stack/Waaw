package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.RewardDetailListViewModel;
import dykhpgtu.acmynblt;
import java.util.List;
import rcmqpgjt.cmdkqsjb;
import rykwsojt.irkhwblu;
import rykwsojt.ivcywqou;

public final class RewardDetailListActivity extends BaseActivity<ivcywqou> {
    public final RewardDetailAdapter cmdkheqj = new RewardDetailAdapter();
    public String irdyhqob;
    public final ViewModelLazy vrmdykex;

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
            ImageView imageView = irkhwbluVar.cmnpsoju;
            TextView textView3 = irkhwbluVar.adhwqgfj;
            if (zVmkneqpo) {
                imageView.setImageResource(R.mipmap.icon_gold);
                hnqsgjbt.adhwqgfj(textView3, true);
                textView3.setText(String.valueOf(cmdkqsjbVar.adhwqgfj()));
            } else {
                String strCmnpsoju2 = cmdkqsjbVar != null ? cmdkqsjbVar.cmnpsoju() : null;
                float f = 34;
                com.example.common.utils.myweqsfj.rmykpgbt(imageView, strCmnpsoju2, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                hnqsgjbt.adhwqgfj(textView3, false);
            }
        }
    }

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public RewardDetailListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(RewardDetailListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.RewardDetailListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.RewardDetailListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.RewardDetailListActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        String stringExtra = getIntent().getStringExtra("roomId");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        this.irdyhqob = stringExtra;
        ViewModelLazy viewModelLazy = this.vrmdykex;
        RewardDetailListViewModel rewardDetailListViewModel = (RewardDetailListViewModel) viewModelLazy.getValue();
        String str = this.irdyhqob;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
            throw null;
        }
        rewardDetailListViewModel.ivramyku(str);
        ((RewardDetailListViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends cmdkqsjb>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.RewardDetailListActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends cmdkqsjb> list) {
                List<? extends cmdkqsjb> list2 = list;
                RewardDetailListActivity rewardDetailListActivity = this.rayksgxt;
                if (list2 == null || !list2.isEmpty()) {
                    rewardDetailListActivity.cmdkheqj.vmnepjlt(list2 != null ? kotlin.collections.neqsfblt.ivknsgbu((Iterable) list2, new ihpsofjb()) : null);
                } else if (((com.chad.library.adapter.base.vmkneqpo) rewardDetailListActivity.cmdkheqj).myweqsfj == null) {
                    rewardDetailListActivity.cmdkheqj.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(rewardDetailListActivity.getLayoutInflater(), rewardDetailListActivity.adynwesg().cmnpsoju).cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_reward_detail_list, (ViewGroup) null, false);
        int i = R.id.rv_reward_detail;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_reward_detail, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.title_bar;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                return new ivcywqou(constraintLayoutInflate, recyclerViewIcdkqoxt, acmynblt.vmkneqpo(viewIcdkqoxt));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        adynwesg().ameqpsol.rayksgxt.setText(R.string.voiceroom_text_reward_detail);
        ivcywqou ivcywqouVarAdynwesg = adynwesg();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = ivcywqouVarAdynwesg.cmnpsoju;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.cmdkheqj);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ameqpsol.ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.RewardDetailListActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}