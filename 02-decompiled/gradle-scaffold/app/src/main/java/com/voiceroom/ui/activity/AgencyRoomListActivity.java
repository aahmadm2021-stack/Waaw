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
import com.voiceroom.ui.adapter.AgencyInfoRoomItemAdapter;
import com.voiceroom.ui.viewmodel.AgencyRoomListViewModel;
import dykhpgtu.vdwqojbx;
import java.util.Collection;
import java.util.List;
import rykwsojt.vmnepjlt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyRoomListActivity extends BaseActivity<vmnepjlt> implements View.OnClickListener {
    public static final /* synthetic */ int rmdnweqx = 0;
    public int cmdkheqj;
    public final AgencyInfoRoomItemAdapter irdyhqob = new AgencyInfoRoomItemAdapter();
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

    public AgencyRoomListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(AgencyRoomListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.AgencyRoomListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.AgencyRoomListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.AgencyRoomListActivity$special$$inlined$viewModels$default$3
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
        ((AgencyRoomListViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rcmqpgjt.vrdkhpbx>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.AgencyRoomListActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rcmqpgjt.vrdkhpbx> list) {
                List<? extends rcmqpgjt.vrdkhpbx> list2 = list;
                AgencyRoomListActivity agencyRoomListActivity = this.rayksgxt;
                agencyRoomListActivity.adynwesg().rayksgxt.ihpsofjb(true);
                int i = agencyRoomListActivity.cmdkheqj;
                AgencyInfoRoomItemAdapter agencyInfoRoomItemAdapter = agencyRoomListActivity.irdyhqob;
                if (i == 0) {
                    agencyInfoRoomItemAdapter.vmnepjlt(list2);
                } else if (list2 != null) {
                    agencyInfoRoomItemAdapter.ameqpsol((Collection) list2);
                }
                if (((com.chad.library.adapter.base.vmkneqpo) agencyInfoRoomItemAdapter).myweqsfj == null) {
                    agencyInfoRoomItemAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(agencyRoomListActivity.getLayoutInflater(), agencyRoomListActivity.adynwesg().ameqpsol).cmnpsoju);
                }
                agencyRoomListActivity.cmdkheqj = ((com.chad.library.adapter.base.vmkneqpo) agencyInfoRoomItemAdapter).neqsfblt.size();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().rayksgxt.vrmdykex();
    }

    public void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        if (v.getId() == R.id.ibBack) {
            finish();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_room_list, (ViewGroup) null, false);
        int i = R.id.include_agency_room_title;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_agency_room_title, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
            int i2 = R.id.rv_voice_room_agency_room_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_room_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i2 = R.id.srl_voice_room_agency_room;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_agency_room, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    return new vmnepjlt(constraintLayoutInflate, vdwqojbxVarVmkneqpo, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        adynwesg().cmnpsoju.ameqpsol.setText(getString(R.string.voiceroom_text_room_list));
        adynwesg().cmnpsoju.ivramyku.setBackgroundColor(getResources().getColor(R.color.color_white));
        adynwesg().cmnpsoju.ameqpsol.setTextColor(getResources().getColor(R.color.color_black));
        adynwesg().cmnpsoju.cmnpsoju.setColorFilter(getResources().getColor(R.color.color_black));
        vmnepjlt vmnepjltVarAdynwesg = adynwesg();
        vmnepjltVarAdynwesg.ameqpsol.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().ameqpsol.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().cmnpsoju.cmnpsoju.setOnClickListener(this);
        adhwqgfj adhwqgfjVar = new adhwqgfj(this);
        RecyclerView recyclerView = adynwesg().ameqpsol;
        AgencyInfoRoomItemAdapter agencyInfoRoomItemAdapter = this.irdyhqob;
        agencyInfoRoomItemAdapter.iramdesf(adhwqgfjVar, recyclerView);
        adynwesg().rayksgxt.idwesgbx = new adhwqgfj(this);
        ((com.chad.library.adapter.base.vmkneqpo) agencyInfoRoomItemAdapter).irdyhqob = new adhwqgfj(this);
    }
}