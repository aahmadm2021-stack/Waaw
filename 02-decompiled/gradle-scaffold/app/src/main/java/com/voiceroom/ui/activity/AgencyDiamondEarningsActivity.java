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
import com.voiceroom.ui.adapter.AgencyDiamondEarningsAdapter;
import com.voiceroom.ui.viewmodel.AgencyDiamondEarningsViewModel;
import dykhpgtu.acmynblt;
import java.util.Collection;
import java.util.List;
import rykwsojt.icmdnblx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyDiamondEarningsActivity extends BaseActivity<icmdnblx> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public int cmdkheqj;
    public final AgencyDiamondEarningsAdapter irdyhqob = new AgencyDiamondEarningsAdapter();
    public String rmdnweqx;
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

    public AgencyDiamondEarningsActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(AgencyDiamondEarningsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.AgencyDiamondEarningsActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.AgencyDiamondEarningsActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.AgencyDiamondEarningsActivity$special$$inlined$viewModels$default$3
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
        ((AgencyDiamondEarningsViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rcmqpgjt.cmnpsoju>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.AgencyDiamondEarningsActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rcmqpgjt.cmnpsoju> list) {
                List<? extends rcmqpgjt.cmnpsoju> list2 = list;
                AgencyDiamondEarningsActivity agencyDiamondEarningsActivity = this.rayksgxt;
                agencyDiamondEarningsActivity.adynwesg().rayksgxt.ihpsofjb(true);
                int i = agencyDiamondEarningsActivity.cmdkheqj;
                AgencyDiamondEarningsAdapter agencyDiamondEarningsAdapter = agencyDiamondEarningsActivity.irdyhqob;
                if (i == 0) {
                    agencyDiamondEarningsAdapter.vmnepjlt(list2);
                } else if (list2 != null) {
                    agencyDiamondEarningsAdapter.ameqpsol((Collection) list2);
                }
                if (((com.chad.library.adapter.base.vmkneqpo) agencyDiamondEarningsAdapter).myweqsfj == null) {
                    agencyDiamondEarningsAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(agencyDiamondEarningsActivity.getLayoutInflater(), agencyDiamondEarningsActivity.adynwesg().ameqpsol).cmnpsoju);
                }
                agencyDiamondEarningsActivity.cmdkheqj = ((com.chad.library.adapter.base.vmkneqpo) agencyDiamondEarningsAdapter).neqsfblt.size();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().rayksgxt.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_diamond_earnings, (ViewGroup) null, false);
        int i = R.id.include_agency_diamond_earnings_title;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_agency_diamond_earnings_title, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            acmynblt acmynbltVarVmkneqpo = acmynblt.vmkneqpo(viewIcdkqoxt);
            int i2 = R.id.rv_voice_room_agency_diamond_earnings_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_diamond_earnings_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i2 = R.id.srl_voice_room_agency_diamond_earnings;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_agency_diamond_earnings, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    return new icmdnblx(constraintLayoutInflate, acmynbltVarVmkneqpo, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        String stringExtra = getIntent().getStringExtra("agencyId");
        this.rmdnweqx = stringExtra;
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
        }
        adynwesg().cmnpsoju.rayksgxt.setText(getString(R.string.voiceroom_text_diamond_earnings));
        acmynblt acmynbltVar = adynwesg().cmnpsoju;
        acmynbltVar.rayksgxt.setTextColor(getResources().getColor(R.color.color_voice_333333));
        acmynbltVar.ameqpsol.setColorFilter(getResources().getColor(R.color.color_voice_black));
        icmdnblx icmdnblxVarAdynwesg = adynwesg();
        icmdnblxVarAdynwesg.ameqpsol.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().ameqpsol.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().rayksgxt.idwesgbx = new com.voiceroom.ui.activity.vmkneqpo(this);
        this.irdyhqob.iramdesf(new com.voiceroom.ui.activity.vmkneqpo(this), adynwesg().ameqpsol);
    }
}