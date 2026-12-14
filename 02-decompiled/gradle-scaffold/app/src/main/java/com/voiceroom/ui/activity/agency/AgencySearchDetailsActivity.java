package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.AgencySettlementDetailsAdapter;
import com.voiceroom.ui.viewmodel.agency.AgencySearchDetailsViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencySearchDetailsActivity extends BaseActivity<rykwsojt.rmykpgbt> {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public Boolean cmdkheqj;
    public final ViewModelLazy ihpsofjb;
    public String irdyhqob;
    public Boolean rmdnweqx;
    public AgencySettlementDetailsAdapter rmykpgbt;
    public String vrmdykex;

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
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public AgencySearchDetailsActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.ihpsofjb = new ViewModelLazy(ircmdwst.vmkneqpo(AgencySearchDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencySearchDetailsActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencySearchDetailsActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencySearchDetailsActivity$special$$inlined$viewModels$default$3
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
        ((AgencySearchDetailsViewModel) this.ihpsofjb.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rcmqpgjt.vrmdykex>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencySearchDetailsActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rcmqpgjt.vrmdykex> list) {
                List<? extends rcmqpgjt.vrmdykex> list2 = list;
                AgencySearchDetailsActivity agencySearchDetailsActivity = this.rayksgxt;
                agencySearchDetailsActivity.rmykpgbt(false);
                if (list2 == null || !(!((Collection) list2).isEmpty())) {
                    AgencySettlementDetailsAdapter agencySettlementDetailsAdapter = agencySearchDetailsActivity.rmykpgbt;
                    if (agencySettlementDetailsAdapter != null) {
                        agencySettlementDetailsAdapter.vmnepjlt((List) null);
                    }
                } else {
                    AgencySettlementDetailsAdapter agencySettlementDetailsAdapter2 = agencySearchDetailsActivity.rmykpgbt;
                    if (agencySettlementDetailsAdapter2 != null) {
                        agencySettlementDetailsAdapter2.vmnepjlt(list2);
                    }
                }
                AgencySettlementDetailsAdapter agencySettlementDetailsAdapter3 = agencySearchDetailsActivity.rmykpgbt;
                if ((agencySettlementDetailsAdapter3 != null ? ((com.chad.library.adapter.base.vmkneqpo) agencySettlementDetailsAdapter3).myweqsfj : null) == null) {
                    akeqsjxt.adhwqgfj adhwqgfjVarVmkneqpo = akeqsjxt.adhwqgfj.vmkneqpo(agencySearchDetailsActivity.getLayoutInflater(), agencySearchDetailsActivity.adynwesg().ivramyku);
                    AgencySettlementDetailsAdapter agencySettlementDetailsAdapter4 = agencySearchDetailsActivity.rmykpgbt;
                    if (agencySettlementDetailsAdapter4 != null) {
                        agencySettlementDetailsAdapter4.rkepsjbu(adhwqgfjVarVmkneqpo.cmnpsoju);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voice_room_activity_agency_search_details, (ViewGroup) null, false);
        int i = R.id.cl_search_details_title;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_search_details_title, constraintLayoutInflate) != null) {
            i = R.id.ed_search_details_user_id;
            EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_search_details_user_id, constraintLayoutInflate);
            if (editTextIcdkqoxt != null) {
                i = R.id.fl_search_details_back;
                FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_search_details_back, constraintLayoutInflate);
                if (frameLayoutIcdkqoxt != null) {
                    i = R.id.iv_agency_search_del;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_agency_search_del, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.rv_search_details;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_search_details, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.tv_search_details_search;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_search_details_search, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                return new rykwsojt.rmykpgbt(constraintLayoutInflate, editTextIcdkqoxt, frameLayoutIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt);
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
        this.vrmdykex = getIntent().getStringExtra("postId");
        this.irdyhqob = getIntent().getStringExtra("role");
        this.rmdnweqx = Boolean.valueOf(getIntent().getBooleanExtra("fromWallet", false));
        this.cmdkheqj = Boolean.valueOf(getIntent().getBooleanExtra("isDefault", false));
        String str = this.vrmdykex;
        if (str == null || str.length() == 0) {
            finish();
        }
        this.rmykpgbt = new AgencySettlementDetailsAdapter(this.irdyhqob);
        rykwsojt.rmykpgbt rmykpgbtVarAdynwesg = adynwesg();
        rmykpgbtVarAdynwesg.ivramyku.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().ivramyku.setAdapter(this.rmykpgbt);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        rykwsojt.rmykpgbt rmykpgbtVarAdynwesg = adynwesg();
        final int i = 0;
        rmykpgbtVarAdynwesg.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vrmdykex
            public final /* synthetic */ AgencySearchDetailsActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                AgencySearchDetailsActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String string = this$0.adynwesg().cmnpsoju.getText().toString();
                        com.voiceroom.utils.cmnpsoju.cmnpsoju(this$0.adynwesg().cmnpsoju);
                        this$0.rmykpgbt(true);
                        ((AgencySearchDetailsViewModel) this$0.ihpsofjb.getValue()).ivramyku(this$0.vrmdykex, this$0.cmdkheqj, string, this$0.rmdnweqx);
                        break;
                    case 1:
                        int i3 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i4 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.adynwesg().cmnpsoju.setText("");
                        break;
                }
            }
        });
        rykwsojt.rmykpgbt rmykpgbtVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        rmykpgbtVarAdynwesg2.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vrmdykex
            public final /* synthetic */ AgencySearchDetailsActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                AgencySearchDetailsActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String string = this$0.adynwesg().cmnpsoju.getText().toString();
                        com.voiceroom.utils.cmnpsoju.cmnpsoju(this$0.adynwesg().cmnpsoju);
                        this$0.rmykpgbt(true);
                        ((AgencySearchDetailsViewModel) this$0.ihpsofjb.getValue()).ivramyku(this$0.vrmdykex, this$0.cmdkheqj, string, this$0.rmdnweqx);
                        break;
                    case 1:
                        int i4 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i5 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.adynwesg().cmnpsoju.setText("");
                        break;
                }
            }
        });
        rykwsojt.rmykpgbt rmykpgbtVarAdynwesg3 = adynwesg();
        final int i3 = 2;
        rmykpgbtVarAdynwesg3.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vrmdykex
            public final /* synthetic */ AgencySearchDetailsActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                AgencySearchDetailsActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String string = this$0.adynwesg().cmnpsoju.getText().toString();
                        com.voiceroom.utils.cmnpsoju.cmnpsoju(this$0.adynwesg().cmnpsoju);
                        this$0.rmykpgbt(true);
                        ((AgencySearchDetailsViewModel) this$0.ihpsofjb.getValue()).ivramyku(this$0.vrmdykex, this$0.cmdkheqj, string, this$0.rmdnweqx);
                        break;
                    case 1:
                        int i5 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i6 = AgencySearchDetailsActivity.vrdkhpbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.adynwesg().cmnpsoju.setText("");
                        break;
                }
            }
        });
    }
}