package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.AgencySettlementRecordAdapter;
import com.voiceroom.ui.viewmodel.AgencySettlementRecordViewModel;
import dykhpgtu.vdwqojbx;
import java.util.Collection;
import java.util.List;
import rykwsojt.imykhjxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencySettlementRecordActivity extends BaseActivity<imykhjxu> {
    public static final /* synthetic */ int ihpsofjb = 0;
    public String cmdkheqj;
    public final AgencySettlementRecordAdapter irdyhqob = new AgencySettlementRecordAdapter();
    public String rmdnweqx;
    public int rmykpgbt;
    public final ViewModelLazy vrmdykex;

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

    public AgencySettlementRecordActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(AgencySettlementRecordViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.AgencySettlementRecordActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.AgencySettlementRecordActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.AgencySettlementRecordActivity$special$$inlined$viewModels$default$3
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
        ((AgencySettlementRecordViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rcmqpgjt.cmdkheqj>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.AgencySettlementRecordActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rcmqpgjt.cmdkheqj> list) {
                List<? extends rcmqpgjt.cmdkheqj> list2 = list;
                AgencySettlementRecordActivity agencySettlementRecordActivity = this.rayksgxt;
                agencySettlementRecordActivity.adynwesg().rayksgxt.ihpsofjb(true);
                int i = agencySettlementRecordActivity.rmykpgbt;
                AgencySettlementRecordAdapter agencySettlementRecordAdapter = agencySettlementRecordActivity.irdyhqob;
                if (i == 0) {
                    agencySettlementRecordAdapter.vmnepjlt(list2);
                } else if (list2 != null) {
                    agencySettlementRecordAdapter.ameqpsol((Collection) list2);
                }
                if (((com.chad.library.adapter.base.vmkneqpo) agencySettlementRecordAdapter).myweqsfj == null) {
                    agencySettlementRecordAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(agencySettlementRecordActivity.getLayoutInflater(), agencySettlementRecordActivity.adynwesg().ameqpsol).cmnpsoju);
                }
                agencySettlementRecordActivity.rmykpgbt = ((com.chad.library.adapter.base.vmkneqpo) agencySettlementRecordAdapter).neqsfblt.size();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().rayksgxt.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_settlement_record, (ViewGroup) null, false);
        int i = R.id.include_agency_settlement_record_title;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_agency_settlement_record_title, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
            int i2 = R.id.rv_voice_room_agency_settlement_record_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_settlement_record_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i2 = R.id.srl_voice_room_agency_settlement_record;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_agency_settlement_record, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    return new imykhjxu(constraintLayoutInflate, vdwqojbxVarVmkneqpo, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        this.cmdkheqj = getIntent().getStringExtra("agencyId");
        this.rmdnweqx = getIntent().getStringExtra("role");
        String str = this.cmdkheqj;
        if (str == null || str.length() == 0) {
            finish();
        }
        adynwesg().cmnpsoju.ameqpsol.setText(getString(R.string.voiceroom_text_settlement_record));
        vdwqojbx vdwqojbxVar = adynwesg().cmnpsoju;
        vdwqojbxVar.cmnpsoju.setColorFilter(getResources().getColor(R.color.color_voice_black));
        vdwqojbxVar.ameqpsol.setTextColor(getResources().getColor(R.color.color_voice_333333));
        vdwqojbxVar.ivramyku.setBackgroundColor(getResources().getColor(R.color.color_white));
        imykhjxu imykhjxuVarAdynwesg = adynwesg();
        imykhjxuVarAdynwesg.ameqpsol.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().ameqpsol.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().cmnpsoju.cmnpsoju.setOnClickListener(new ameqpsol(this, 1));
        adynwesg().rayksgxt.idwesgbx = new irdyhqob(this);
        irdyhqob irdyhqobVar = new irdyhqob(this);
        RecyclerView recyclerView = adynwesg().ameqpsol;
        AgencySettlementRecordAdapter agencySettlementRecordAdapter = this.irdyhqob;
        agencySettlementRecordAdapter.iramdesf(irdyhqobVar, recyclerView);
        ((com.chad.library.adapter.base.vmkneqpo) agencySettlementRecordAdapter).irdyhqob = new irdyhqob(this);
    }
}