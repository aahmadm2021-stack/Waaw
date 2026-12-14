package com.showroom.ui.activity.setting;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.irdyhqob;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.showroom.ui.adapter.setting.SRRoomBlackListAdapter;
import com.showroom.ui.viewmodel.setting.SRRoomBlackListViewModel;
import com.voiceroom.base.BaseActivity;
import dykhpgtu.adhwqgfj;
import dykhpgtu.ivknsgbu;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dnwesjlx;
import ryheqgbt.vrmdykex;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: voiceroom
 */

public final class ShowRoomBlackListActivity extends BaseActivity<adhwqgfj> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public final ViewModelLazy cmdkheqj;
    public String vrmdykex = "";
    public final SRRoomBlackListAdapter irdyhqob = new SRRoomBlackListAdapter();

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public ShowRoomBlackListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.cmdkheqj = new ViewModelLazy(ircmdwst.vmkneqpo(SRRoomBlackListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.setting.ShowRoomBlackListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.setting.ShowRoomBlackListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.setting.ShowRoomBlackListActivity$special$$inlined$viewModels$default$3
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

    public final SRRoomBlackListViewModel dkqsgfxu() {
        return (SRRoomBlackListViewModel) this.cmdkheqj.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() throws NullPointerException {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        if (this.vrmdykex == null) {
            finish();
            return;
        }
        SRRoomBlackListViewModel sRRoomBlackListViewModelDkqsgfxu = dkqsgfxu();
        String str = this.vrmdykex;
        cdhnwfbx.ameqpsol(str);
        sRRoomBlackListViewModelDkqsgfxu.ivramyku = str;
        SRRoomBlackListViewModel sRRoomBlackListViewModelDkqsgfxu2 = dkqsgfxu();
        sRRoomBlackListViewModelDkqsgfxu2.adhwqgfj(sRRoomBlackListViewModelDkqsgfxu2.vrmdykex);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.activity_sr_black_list, (ViewGroup) null, false);
        int i = R.id.ivBack;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivBack, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.rvBlackList;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvBlackList, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.slBlackList;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.slBlackList, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    i = R.id.tvBlackList;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBlackList, constraintLayoutInflate) != null) {
                        i = R.id.tvBlackListCount;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBlackListCount, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.viewEmpty;
                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewEmpty, constraintLayoutInflate);
                            if (viewIcdkqoxt != null) {
                                return new adhwqgfj(constraintLayoutInflate, imageViewIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt, ivknsgbu.vmkneqpo(viewIcdkqoxt));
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
        RecyclerView recyclerView = adynwesg().ameqpsol;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.irdyhqob);
        int color = Color.parseColor("#0DFFFFFF");
        irdyhqob.vmkneqpo vmkneqpoVar = irdyhqob.vmkneqpo;
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        adkhejbu.vmkneqpo vmkneqpoVarVmkneqpo = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo();
        vmkneqpoVar.getClass();
        recyclerView.addItemDecoration(new irayqsjb.vmkneqpo(color, irdyhqob.vmkneqpo.vmkneqpo(vmkneqpoVarVmkneqpo, 8.0f), irdyhqob.vmkneqpo.vmkneqpo(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), 1.0f), Color.parseColor("#1AFFFFFF"), irdyhqob.vmkneqpo.vmkneqpo(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), 16.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        hnqsgjbt.ameqpsol(adynwesg().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomBlackListActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        adynwesg().rayksgxt.idwesgbx = new ameqpsol(this);
        adhwqgfj adhwqgfjVarAdynwesg = adynwesg();
        adhwqgfjVarAdynwesg.rayksgxt.rmkwqpsb(new ameqpsol(this));
        ((com.chad.library.adapter.base.vmkneqpo) this.irdyhqob).rmdnweqx = new ameqpsol(this);
        SRRoomBlackListViewModel sRRoomBlackListViewModelDkqsgfxu = dkqsgfxu();
        sRRoomBlackListViewModelDkqsgfxu.adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomBlackListActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<dnwesjlx<vrmdykex.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomBlackListActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<vrmdykex.vmkneqpo> dnwesjlxVar) {
                dnwesjlx<vrmdykex.vmkneqpo> dnwesjlxVar2 = dnwesjlxVar;
                ShowRoomBlackListActivity showRoomBlackListActivity = this.rayksgxt;
                if (dnwesjlxVar2 != null) {
                    if (dnwesjlxVar2.ameqpsol) {
                        showRoomBlackListActivity.irdyhqob.vmnepjlt(dnwesjlxVar2.cmnpsoju);
                    } else {
                        showRoomBlackListActivity.irdyhqob.ameqpsol(dnwesjlxVar2.cmnpsoju);
                    }
                    adhwqgfj adhwqgfjVarAdynwesg2 = showRoomBlackListActivity.adynwesg();
                    ArrayList arrayList = dnwesjlxVar2.vmkneqpo;
                    adhwqgfjVarAdynwesg2.ivramyku.setText(ivdykwfb.cmnpsoju.adhwqgfj(arrayList.size(), "(", ")"));
                    hnqsgjbt.adhwqgfj(showRoomBlackListActivity.adynwesg().adhwqgfj.cmnpsoju, arrayList.isEmpty());
                }
                showRoomBlackListActivity.adynwesg().rayksgxt.ihpsofjb(true);
                showRoomBlackListActivity.adynwesg().rayksgxt.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}