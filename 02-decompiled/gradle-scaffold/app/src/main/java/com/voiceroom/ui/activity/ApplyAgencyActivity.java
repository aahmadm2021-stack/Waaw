package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.ApplyAgencyListBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.ApplyAgencyListAdapter;
import com.voiceroom.ui.viewmodel.ApplyAgencyViewModel;
import dykhpgtu.vdwqojbx;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.mdkepoxu;
import rykwsojt.rcwepsjb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class ApplyAgencyActivity extends BaseActivity<rcwepsjb> implements View.OnClickListener {
    public static final /* synthetic */ int rmykpgbt = 0;
    public com.example.common.basemvp.dialog.vrmdykex cmdkheqj;
    public final ApplyAgencyListAdapter irdyhqob = new ApplyAgencyListAdapter();
    public int rmdnweqx;
    public final ViewModelLazy vrmdykex;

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

    public ApplyAgencyActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(ApplyAgencyViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$special$$inlined$viewModels$default$3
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

    public final ApplyAgencyViewModel dkqsgfxu() {
        return (ApplyAgencyViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        super.iamhqsgx();
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.vrdkhpbx.rayksgxt = rykwepso.vmkneqpo.getColor(adhwqgfjVarRachnptu.rayksgxt, R.color.color_FFFFFF);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends ApplyAgencyListBean>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ApplyAgencyListBean> list) {
                List<? extends ApplyAgencyListBean> list2 = list;
                ApplyAgencyActivity applyAgencyActivity = this.rayksgxt;
                applyAgencyActivity.adynwesg().adhwqgfj.ihpsofjb(true);
                int i = applyAgencyActivity.rmdnweqx;
                ApplyAgencyListAdapter applyAgencyListAdapter = applyAgencyActivity.irdyhqob;
                if (i == 0) {
                    applyAgencyListAdapter.vmnepjlt(list2);
                } else if (list2 != null) {
                    applyAgencyListAdapter.ameqpsol((Collection) list2);
                }
                if (((com.chad.library.adapter.base.vmkneqpo) applyAgencyListAdapter).myweqsfj == null) {
                    applyAgencyListAdapter.rkepsjbu(akeqsjxt.adhwqgfj.vmkneqpo(applyAgencyActivity.getLayoutInflater(), applyAgencyActivity.adynwesg().ivramyku).cmnpsoju);
                }
                applyAgencyActivity.rmdnweqx = ((com.chad.library.adapter.base.vmkneqpo) applyAgencyListAdapter).neqsfblt.size();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<ApplyAgencyListBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ApplyAgencyListBean applyAgencyListBean) {
                ApplyAgencyListBean applyAgencyListBean2 = applyAgencyListBean;
                ApplyAgencyActivity applyAgencyActivity = this.rayksgxt;
                applyAgencyActivity.rmykpgbt(false);
                com.voiceroom.utils.cmnpsoju.cmnpsoju(applyAgencyActivity.adynwesg().ameqpsol);
                if (applyAgencyListBean2 != null) {
                    applyAgencyActivity.adynwesg().ameqpsol.setText("");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/join_agency").withSerializable("applyAgencyListBean", applyAgencyListBean2).navigation();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<mdkepoxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(mdkepoxu mdkepoxuVar) {
                mdkepoxu mdkepoxuVar2 = mdkepoxuVar;
                ApplyAgencyActivity applyAgencyActivity = this.rayksgxt;
                applyAgencyActivity.rmykpgbt(false);
                if (mdkepoxuVar2 != null) {
                    if (applyAgencyActivity.cmdkheqj == null) {
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(applyAgencyActivity, -1);
                        applyAgencyActivity.cmdkheqj = vrmdykexVar;
                        vrmdykexVar.adhwqgfj(applyAgencyActivity.getString(R.string.voiceroom_text_agency_go_what_app));
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = applyAgencyActivity.cmdkheqj;
                        if (vrmdykexVar2 != null) {
                            vrmdykexVar2.irdyhqob = new rmdnweqx(applyAgencyActivity, mdkepoxuVar2);
                        }
                    }
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar3 = applyAgencyActivity.cmdkheqj;
                    if (vrmdykexVar3 != null) {
                        vrmdykexVar3.show();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(false);
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    cmpsfbxt.vrmdykex.ihpsofjb("/module_voiceroom/activity/agency_create_applying");
                } else {
                    cmpsfbxt.vrmdykex.ihpsofjb("/module_voiceroom/activity/agency_create");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rcmqpgjt.imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.ApplyAgencyActivity$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmqpgjt.imynwpfb imynwpfbVar) {
                rcmqpgjt.imynwpfb imynwpfbVar2 = imynwpfbVar;
                ApplyAgencyActivity applyAgencyActivity = this.rayksgxt;
                applyAgencyActivity.rmykpgbt(false);
                int iVmkneqpo = imynwpfbVar2.vmkneqpo();
                if (iVmkneqpo == 100065) {
                    String strCmnpsoju = imynwpfbVar2.cmnpsoju();
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(applyAgencyActivity, 1);
                    vrmdykexVar.adhwqgfj(strCmnpsoju);
                    vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Cancel));
                    vrmdykexVar.show();
                } else if (iVmkneqpo == 100064) {
                    String strCmnpsoju2 = imynwpfbVar2.cmnpsoju();
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = new com.example.common.basemvp.dialog.vrmdykex(applyAgencyActivity, 1);
                    vrmdykexVar2.adhwqgfj(strCmnpsoju2);
                    vrmdykexVar2.vrmdykex(StringExtKt.rayksgxt(R.string.text_Cancel));
                    vrmdykexVar2.show();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().adhwqgfj.vrmdykex();
    }

    public void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        int id = v.getId();
        if (id == R.id.tv_voice_room_apply_agency_search) {
            rmykpgbt(true);
            dkqsgfxu().vrmdykex(adynwesg().ameqpsol.getText().toString());
        } else if (id == R.id.ibBack) {
            finish();
        } else if (id == R.id.tv_voice_room_apply_agency_create) {
            rmykpgbt(true);
            dkqsgfxu().adhwqgfj();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_apply_agency, (ViewGroup) null, false);
        int i = R.id.bg_input_content;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_input_content, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.bottom_line;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                i = R.id.ed_voice_room_apply_agency_search;
                EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_voice_room_apply_agency_search, constraintLayoutInflate);
                if (editTextIcdkqoxt != null) {
                    i = R.id.include_apply_agency_title;
                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_apply_agency_title, constraintLayoutInflate);
                    if (viewIcdkqoxt2 != null) {
                        vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt2);
                        i = R.id.rv_voice_room_apply_agency_list;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_apply_agency_list, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.srl_voice_room_apply_agency;
                            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_apply_agency, constraintLayoutInflate);
                            if (smartRefreshLayoutIcdkqoxt != null) {
                                i = R.id.tv_voice_room_apply_agency_create;
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_apply_agency_create, constraintLayoutInflate);
                                if (textViewIcdkqoxt != null) {
                                    i = R.id.tv_voice_room_apply_agency_recommend;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_apply_agency_recommend, constraintLayoutInflate) != null) {
                                        i = R.id.tv_voice_room_apply_agency_search;
                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_apply_agency_search, constraintLayoutInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            return new rcwepsjb(constraintLayoutInflate, viewIcdkqoxt, editTextIcdkqoxt, vdwqojbxVarVmkneqpo, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2);
                                        }
                                    }
                                }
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
        mdkepoxu(true);
        adynwesg().rayksgxt.ivramyku.setBackgroundColor(getResources().getColor(R.color.color_white));
        adynwesg();
        adynwesg().rayksgxt.ameqpsol.setTextColor(getResources().getColor(R.color.color_333333));
        adynwesg().rayksgxt.ameqpsol.setText(getString(R.string.voiceroom_text_agency));
        adynwesg().rayksgxt.cmnpsoju.setColorFilter(getResources().getColor(R.color.color_voice_black));
        rcwepsjb rcwepsjbVarAdynwesg = adynwesg();
        rcwepsjbVarAdynwesg.ivramyku.setLayoutManager(new GridLayoutManager(this, 3));
        adynwesg().ivramyku.setAdapter(this.irdyhqob);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().vrmdykex.setOnClickListener(this);
        adynwesg().rayksgxt.cmnpsoju.setOnClickListener(this);
        adynwesg().ikhwpfjl.setOnClickListener(this);
        adynwesg().adhwqgfj.idwesgbx = new cmdkheqj(this);
        cmdkheqj cmdkheqjVar = new cmdkheqj(this);
        RecyclerView recyclerView = adynwesg().ivramyku;
        ApplyAgencyListAdapter applyAgencyListAdapter = this.irdyhqob;
        applyAgencyListAdapter.iramdesf(cmdkheqjVar, recyclerView);
        com.voiceroom.utils.cmnpsoju.vmkneqpo(adynwesg().ameqpsol, adynwesg().vrmdykex, R.color.color_voice_b1b1b1, R.color.theme_color);
        ((com.chad.library.adapter.base.vmkneqpo) applyAgencyListAdapter).irdyhqob = new cmdkheqj(this);
    }
}