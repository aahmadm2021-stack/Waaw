package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.VoiceRoomBlackListAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomBlackListViewModel;
import dykhpgtu.ivknsgbu;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.dnwesjlx;
import rcmqpgjt.ivmyhnqb;
import rykwsojt.icmykgfx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), Room Moderator / Banned / Blacklisted
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomBlackListActivity extends BaseActivity<icmykgfx> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final ViewModelLazy irdyhqob;
    public final VoiceRoomBlackListAdapter vrmdykex = new VoiceRoomBlackListAdapter();

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public VoiceRoomBlackListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomBlackListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomBlackListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<androidx.lifecycle.icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomBlackListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final androidx.lifecycle.icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomBlackListActivity$special$$inlined$viewModels$default$3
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

    public final VoiceRoomBlackListViewModel dkqsgfxu() {
        return (VoiceRoomBlackListViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().ivramyku(0, null);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_black_list, (ViewGroup) null, false);
        int i = R.id.iv_back;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate) != null) {
            i = R.id.rv_voice_black_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_black_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.sl_voice_black_list;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sl_voice_black_list, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    i = R.id.tv_voice_black_list;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_black_list, constraintLayoutInflate) != null) {
                        i = R.id.tv_voice_black_list_count;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_black_list_count, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            return new icmykgfx(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("roomId") : null;
        if (stringExtra == null) {
            finish();
            return;
        }
        dkqsgfxu().ivramyku = stringExtra;
        adynwesg().cmnpsoju.setLayoutManager(new LinearLayoutManager(this));
        icmykgfx icmykgfxVarAdynwesg = adynwesg();
        int color = Color.parseColor("#0DFFFFFF");
        com.example.common.utils.irdyhqob.vmkneqpo.getClass();
        icmykgfxVarAdynwesg.cmnpsoju.addItemDecoration(new irayqsjb.vmkneqpo(color, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 8.0f), com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 1.0f), Color.parseColor("#1AFFFFFF"), com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 16.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        RecyclerView recyclerView = adynwesg().cmnpsoju;
        VoiceRoomBlackListAdapter voiceRoomBlackListAdapter = this.vrmdykex;
        recyclerView.setAdapter(voiceRoomBlackListAdapter);
        voiceRoomBlackListAdapter.rkepsjbu(ivknsgbu.ameqpsol(getLayoutInflater(), adynwesg().cmnpsoju).cmnpsoju);
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomBlackListAdapter).rmdnweqx = new myweqsfj(this);
        voiceRoomBlackListAdapter.iramdesf(new myweqsfj(this), adynwesg().cmnpsoju);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().ameqpsol.idwesgbx = new myweqsfj(this);
        VoiceRoomBlackListViewModel voiceRoomBlackListViewModelDkqsgfxu = dkqsgfxu();
        voiceRoomBlackListViewModelDkqsgfxu.ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomBlackListActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<dnwesjlx<ivmyhnqb.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomBlackListActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<ivmyhnqb.vmkneqpo> dnwesjlxVar) {
                dnwesjlx<ivmyhnqb.vmkneqpo> dnwesjlxVar2 = dnwesjlxVar;
                VoiceRoomBlackListActivity voiceRoomBlackListActivity = this.rayksgxt;
                voiceRoomBlackListActivity.vrmdykex.vmnepjlt(dnwesjlxVar2.vmkneqpo);
                icmykgfx icmykgfxVarAdynwesg = voiceRoomBlackListActivity.adynwesg();
                icmykgfxVarAdynwesg.rayksgxt.setText(ivdykwfb.cmnpsoju.adhwqgfj(dnwesjlxVar2.vmkneqpo.size(), "(", ")"));
                voiceRoomBlackListActivity.adynwesg().ameqpsol.ihpsofjb(true);
                boolean z = dnwesjlxVar2.rayksgxt;
                VoiceRoomBlackListAdapter voiceRoomBlackListAdapter = voiceRoomBlackListActivity.vrmdykex;
                if (z) {
                    voiceRoomBlackListAdapter.rachnptu();
                } else {
                    voiceRoomBlackListAdapter.ircmdwst(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}