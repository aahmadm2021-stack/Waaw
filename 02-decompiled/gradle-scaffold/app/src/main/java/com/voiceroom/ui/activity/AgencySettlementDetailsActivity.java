package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.AgencySettlementDetailsAdapter;
import java.util.Collection;
import java.util.List;
import rykwsojt.idynwqps;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencySettlementDetailsActivity extends BaseActivity<idynwqps> {
    public static final /* synthetic */ int rachnptu = 0;
    public String cdhnwfbx;
    public String cmdkheqj;
    public Boolean ihpsofjb;
    public AgencySettlementDetailsAdapter irdyhqob;
    public String rmdnweqx;
    public String rmykpgbt;
    public Boolean vrdkhpbx;
    public final ViewModelLazy vrmdykex;
    public Integer vryhnwqf = 0;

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

    public AgencySettlementDetailsActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.ivramyku.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.AgencySettlementDetailsActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.AgencySettlementDetailsActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.AgencySettlementDetailsActivity$special$$inlined$viewModels$default$3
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
        ((com.voiceroom.ui.viewmodel.ivramyku) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rcmqpgjt.vrmdykex>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.AgencySettlementDetailsActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rcmqpgjt.vrmdykex> list) {
                AgencySettlementDetailsAdapter agencySettlementDetailsAdapter;
                List list2;
                List<? extends rcmqpgjt.vrmdykex> list3 = list;
                AgencySettlementDetailsActivity agencySettlementDetailsActivity = this.rayksgxt;
                agencySettlementDetailsActivity.adynwesg().adhwqgfj.ihpsofjb(true);
                Integer num = agencySettlementDetailsActivity.vryhnwqf;
                if (num != null && num.intValue() == 0) {
                    AgencySettlementDetailsAdapter agencySettlementDetailsAdapter2 = agencySettlementDetailsActivity.irdyhqob;
                    if (agencySettlementDetailsAdapter2 != null) {
                        agencySettlementDetailsAdapter2.vmnepjlt(list3);
                    }
                } else if (list3 != null && (agencySettlementDetailsAdapter = agencySettlementDetailsActivity.irdyhqob) != null) {
                    agencySettlementDetailsAdapter.ameqpsol((Collection) list3);
                }
                AgencySettlementDetailsAdapter agencySettlementDetailsAdapter3 = agencySettlementDetailsActivity.irdyhqob;
                Integer numValueOf = null;
                if ((agencySettlementDetailsAdapter3 != null ? ((com.chad.library.adapter.base.vmkneqpo) agencySettlementDetailsAdapter3).myweqsfj : null) == null) {
                    akeqsjxt.adhwqgfj adhwqgfjVarVmkneqpo = akeqsjxt.adhwqgfj.vmkneqpo(agencySettlementDetailsActivity.getLayoutInflater(), agencySettlementDetailsActivity.adynwesg().ivramyku);
                    adhwqgfjVarVmkneqpo.ameqpsol.setImageResource(R.mipmap.icon_empty);
                    AgencySettlementDetailsAdapter agencySettlementDetailsAdapter4 = agencySettlementDetailsActivity.irdyhqob;
                    if (agencySettlementDetailsAdapter4 != null) {
                        agencySettlementDetailsAdapter4.rkepsjbu(adhwqgfjVarVmkneqpo.cmnpsoju);
                    }
                }
                AgencySettlementDetailsAdapter agencySettlementDetailsAdapter5 = agencySettlementDetailsActivity.irdyhqob;
                if (agencySettlementDetailsAdapter5 != null && (list2 = ((com.chad.library.adapter.base.vmkneqpo) agencySettlementDetailsAdapter5).neqsfblt) != null) {
                    numValueOf = Integer.valueOf(list2.size());
                }
                agencySettlementDetailsActivity.vryhnwqf = numValueOf;
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().adhwqgfj.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_settlement_details, (ViewGroup) null, false);
        int i = R.id.ibBack;
        ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ibBack, constraintLayoutInflate);
        if (imageButtonIcdkqoxt != null) {
            i = R.id.include_agency_settlement_details_title;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_agency_settlement_details_title, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                i = R.id.iv_voice_room_agency_settlement_search;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_agency_settlement_search, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.rv_voice_room_agency_settlement_details_list;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_settlement_details_list, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.srl_voice_room_agency_settlement_record;
                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_agency_settlement_record, constraintLayoutInflate);
                        if (smartRefreshLayoutIcdkqoxt != null) {
                            i = R.id.tv_voice_title;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_title, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                return new idynwqps(constraintLayoutInflate, imageButtonIcdkqoxt, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        String str;
        Boolean boolValueOf;
        mdkepoxu(true);
        this.cmdkheqj = getIntent().getStringExtra("settlement");
        this.rmdnweqx = getIntent().getStringExtra("agencyId");
        this.cdhnwfbx = getIntent().getStringExtra("role");
        this.vrdkhpbx = Boolean.valueOf(getIntent().getBooleanExtra("fromWallet", false));
        String str2 = this.cmdkheqj;
        if ((str2 == null || str2.length() == 0) && ((str = this.rmdnweqx) == null || str.length() == 0)) {
            finish();
        }
        this.irdyhqob = new AgencySettlementDetailsAdapter(this.cdhnwfbx);
        String str3 = this.cmdkheqj;
        if (str3 != null) {
            boolValueOf = Boolean.valueOf(str3.length() > 0);
        } else {
            boolValueOf = null;
        }
        this.ihpsofjb = boolValueOf;
        String str4 = this.rmdnweqx;
        this.rmykpgbt = (str4 == null || str4.length() == 0) ? this.cmdkheqj : this.rmdnweqx;
        adynwesg().ikhwpfjl.setText(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.ihpsofjb, Boolean.TRUE) ? getString(R.string.voiceroom_text_settlement_details) : getString(R.string.voiceroom_text_member_details));
        adynwesg().ikhwpfjl.setTextColor(getResources().getColor(R.color.color_voice_333333));
        adynwesg().ameqpsol.setBackgroundColor(getResources().getColor(R.color.color_white));
        adynwesg().cmnpsoju.setColorFilter(getResources().getColor(R.color.color_voice_black));
        adynwesg().cmnpsoju.setOnClickListener(new ikhwpfjl(this, 1));
        adynwesg().ivramyku.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().ivramyku.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        idynwqps idynwqpsVarAdynwesg = adynwesg();
        idynwqpsVarAdynwesg.rayksgxt.setOnClickListener(new ikhwpfjl(this, 0));
        AgencySettlementDetailsAdapter agencySettlementDetailsAdapter = this.irdyhqob;
        if (agencySettlementDetailsAdapter != null) {
            agencySettlementDetailsAdapter.iramdesf(new vrmdykex(this), adynwesg().ivramyku);
        }
        AgencySettlementDetailsAdapter agencySettlementDetailsAdapter2 = this.irdyhqob;
        if (agencySettlementDetailsAdapter2 != null) {
            ((com.chad.library.adapter.base.vmkneqpo) agencySettlementDetailsAdapter2).rmdnweqx = new vrmdykex(this);
        }
        adynwesg().adhwqgfj.idwesgbx = new vrmdykex(this);
    }
}