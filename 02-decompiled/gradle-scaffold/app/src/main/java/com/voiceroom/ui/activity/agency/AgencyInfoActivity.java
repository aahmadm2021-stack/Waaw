package com.voiceroom.ui.activity.agency;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.event.UnreadMineEvent;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.net.retrofit.bean.AgencyInfoResponse;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.AgencyInfoRoomItemAdapter;
import com.voiceroom.ui.viewmodel.AgencyInfoViewModel;
import java.util.Collection;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;
import rykwsojt.rmkwqpsb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyInfoActivity extends BaseActivity<rmkwqpsb> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public final AgencyInfoRoomItemAdapter cmdkheqj = new AgencyInfoRoomItemAdapter();
    public final ViewModelLazy irdyhqob;
    public AgencyInfoResponse vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public AgencyInfoActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyInfoActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyInfoActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyInfoActivity$special$$inlined$viewModels$default$3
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

    public final AgencyInfoViewModel dkqsgfxu() {
        return (AgencyInfoViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.white);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        AgencyInfoViewModel agencyInfoViewModelDkqsgfxu = dkqsgfxu();
        AgencyInfoResponse agencyInfoResponse = this.vrmdykex;
        agencyInfoViewModelDkqsgfxu.ikhwpfjl.ihpsofjb(agencyInfoResponse);
        if (agencyInfoResponse == null) {
            agencyInfoViewModelDkqsgfxu.ivramyku(true);
        } else {
            agencyInfoViewModelDkqsgfxu.adhwqgfj(agencyInfoResponse.getId());
        }
        agencyInfoViewModelDkqsgfxu.ikhwpfjl(0);
        dkqsgfxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<AgencyInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInfoActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyInfoResponse agencyInfoResponse2) {
                AgencyInfoResponse agencyInfoResponse3 = agencyInfoResponse2;
                boolean zRmdnweqx = rachnptu.rmdnweqx(agencyInfoResponse3 != null ? agencyInfoResponse3.rmykpgbt() : null, "NORMAL", false);
                boolean zRmdnweqx2 = rachnptu.rmdnweqx(agencyInfoResponse3 != null ? agencyInfoResponse3.rmykpgbt() : null, "MASTER", false);
                String strCmnpsoju = agencyInfoResponse3 != null ? agencyInfoResponse3.cmnpsoju() : null;
                AgencyInfoActivity agencyInfoActivity = this.rayksgxt;
                if (strCmnpsoju != null && strCmnpsoju.length() != 0) {
                    float f = 250;
                    myweqsfj.rmykpgbt(agencyInfoActivity.adynwesg().ihpsofjb, agencyInfoResponse3 != null ? agencyInfoResponse3.cmnpsoju() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                }
                agencyInfoActivity.adynwesg().ameqpsol.setVisibility(zRmdnweqx ? 8 : 0);
                agencyInfoActivity.adynwesg().rayksgxt.setVisibility(zRmdnweqx ? 8 : 0);
                agencyInfoActivity.adynwesg().ivramyku.setVisibility(zRmdnweqx2 ? 8 : 0);
                agencyInfoActivity.adynwesg().rmykpgbt.setText(agencyInfoResponse3 != null ? agencyInfoResponse3.getName() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.ui.viewmodel.rayksgxt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInfoActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.ui.viewmodel.rayksgxt rayksgxtVar) {
                com.voiceroom.ui.viewmodel.rayksgxt rayksgxtVar2 = rayksgxtVar;
                AgencyInfoActivity agencyInfoActivity = this.rayksgxt;
                agencyInfoActivity.adynwesg().cmdkheqj.ihpsofjb(true);
                int i = rayksgxtVar2.vmkneqpo;
                AgencyInfoRoomItemAdapter agencyInfoRoomItemAdapter = agencyInfoActivity.cmdkheqj;
                Collection collection = rayksgxtVar2.cmnpsoju;
                if (i == 0) {
                    agencyInfoRoomItemAdapter.vmnepjlt(collection);
                } else if (collection != null) {
                    agencyInfoRoomItemAdapter.ameqpsol(collection);
                }
                if (cdhnwfbx.vmkneqpo(rayksgxtVar2.ameqpsol, Boolean.TRUE)) {
                    agencyInfoRoomItemAdapter.rachnptu();
                } else {
                    agencyInfoRoomItemAdapter.ircmdwst(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        AgencyInfoViewModel agencyInfoViewModelDkqsgfxu2 = dkqsgfxu();
        agencyInfoViewModelDkqsgfxu2.irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInfoActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    this.rayksgxt.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        rmykpgbt rmykpgbtVar = new rmykpgbt(this, 2);
        UnreadMineEvent.rayksgxt();
        UnreadMineEvent.vrmdykex.adhwqgfj(this, rmykpgbtVar);
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        AgencyInfoViewModel agencyInfoViewModelDkqsgfxu = dkqsgfxu();
        UnreadMineEvent.vmkneqpo();
        if (agencyInfoViewModelDkqsgfxu.rmdnweqx) {
            agencyInfoViewModelDkqsgfxu.rmdnweqx = false;
        } else {
            agencyInfoViewModelDkqsgfxu.ivramyku(true);
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_info, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.cl_voice_room_agency_info_title;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_agency_info_title, constraintLayoutInflate) != null) {
                i = R.id.ib_voice_room_agency_info_back;
                ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_voice_room_agency_info_back, constraintLayoutInflate);
                if (imageButtonIcdkqoxt != null) {
                    i = R.id.ib_voice_room_agency_info_edit;
                    ImageButton imageButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_voice_room_agency_info_edit, constraintLayoutInflate);
                    if (imageButtonIcdkqoxt2 != null) {
                        i = R.id.ib_voice_room_agency_info_notify;
                        ImageButton imageButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_voice_room_agency_info_notify, constraintLayoutInflate);
                        if (imageButtonIcdkqoxt3 != null) {
                            i = R.id.ib_voice_room_agency_info_settings;
                            ImageButton imageButtonIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_voice_room_agency_info_settings, constraintLayoutInflate);
                            if (imageButtonIcdkqoxt4 != null) {
                                i = R.id.img_mine_agency_un_read;
                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_mine_agency_un_read, constraintLayoutInflate);
                                if (viewIcdkqoxt != null) {
                                    i = R.id.img_voice_room_agency_info_title_back;
                                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_agency_info_title_back, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt != null) {
                                        i = R.id.rv_voice_room_agency_info_agency_room_list;
                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_agency_info_agency_room_list, constraintLayoutInflate);
                                        if (recyclerViewIcdkqoxt != null) {
                                            i = R.id.scrollView;
                                            NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.scrollView, constraintLayoutInflate);
                                            if (nestedScrollViewIcdkqoxt != null) {
                                                i = R.id.srl_voice_room_agency_info_agency_room_list;
                                                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_agency_info_agency_room_list, constraintLayoutInflate);
                                                if (smartRefreshLayoutIcdkqoxt != null) {
                                                    i = R.id.topBar;
                                                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.topBar, constraintLayoutInflate);
                                                    if (constraintLayoutIcdkqoxt != null) {
                                                        i = R.id.tv_voice_room_agency_info_title_name;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_info_title_name, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt != null) {
                                                            i = R.id.view_voice_room_agency_info_top;
                                                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_agency_info_top, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt2 != null) {
                                                                return new rmkwqpsb(constraintLayoutInflate, imageButtonIcdkqoxt, imageButtonIcdkqoxt2, imageButtonIcdkqoxt3, imageButtonIcdkqoxt4, viewIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, nestedScrollViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, constraintLayoutIcdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt2);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.rayksgxt = com.example.common.utils.ikhwpfjl.vmkneqpo(44.0f) + new rdywejbl.vmkneqpo(this).vmkneqpo;
        rmkwqpsb rmkwqpsbVarAdynwesg = adynwesg();
        rmkwqpsbVarAdynwesg.irdyhqob.setOnScrollChangeListener(new cnwepblu.rayksgxt(21, ref$IntRef, this));
        RecyclerView recyclerView = adynwesg().vrmdykex;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        AgencyInfoRoomItemAdapter agencyInfoRoomItemAdapter = this.cmdkheqj;
        recyclerView.setAdapter(agencyInfoRoomItemAdapter);
        agencyInfoRoomItemAdapter.ivramyku(adynwesg().vrmdykex);
        ((com.chad.library.adapter.base.vmkneqpo) agencyInfoRoomItemAdapter).rmkwqpsb = true;
        akeqsjxt.adhwqgfj adhwqgfjVarVmkneqpo = akeqsjxt.adhwqgfj.vmkneqpo(getLayoutInflater(), adynwesg().vrmdykex);
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        int i = (int) ((200.0f * adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDisplayMetrics().density) + 0.5f);
        ConstraintLayout constraintLayout = adhwqgfjVarVmkneqpo.cmnpsoju;
        constraintLayout.setMaxHeight(i);
        constraintLayout.setBackgroundColor(-1);
        ViewGroup.MarginLayoutParams layoutParams = constraintLayout.getLayoutParams();
        cdhnwfbx.rayksgxt(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams;
        marginLayoutParams.setMargins((int) ((adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDisplayMetrics().density * 12.0f) + 0.5f), 0, (int) ((12.0f * adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDisplayMetrics().density) + 0.5f), 0);
        constraintLayout.setLayoutParams(marginLayoutParams);
        agencyInfoRoomItemAdapter.rkepsjbu(constraintLayout);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        rmkwqpsb rmkwqpsbVarAdynwesg = adynwesg();
        final int i = 0;
        rmkwqpsbVarAdynwesg.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vmkneqpo
            public final /* synthetic */ AgencyInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                String id2;
                AgencyInfoActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse != null && (id = agencyInfoResponse.getId()) != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_settings").withSerializable("agencyId", id).navigation();
                            break;
                        }
                        break;
                    case 1:
                        int i3 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 2:
                        int i4 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse2 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_edit").withSerializable("agencyInfoResponse", agencyInfoResponse2).navigation();
                        break;
                    case 3:
                        int i5 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse3 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse3 != null && (id2 = agencyInfoResponse3.getId()) != null) {
                            String strRmykpgbt = agencyInfoResponse3.rmykpgbt();
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_review").withString("agencyId", id2).withString("role", strRmykpgbt).withInt("type", 0).navigation();
                            break;
                        }
                        break;
                    default:
                        int i6 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        rmkwqpsb rmkwqpsbVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        rmkwqpsbVarAdynwesg2.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vmkneqpo
            public final /* synthetic */ AgencyInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                String id2;
                AgencyInfoActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse != null && (id = agencyInfoResponse.getId()) != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_settings").withSerializable("agencyId", id).navigation();
                            break;
                        }
                        break;
                    case 1:
                        int i4 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 2:
                        int i5 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse2 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_edit").withSerializable("agencyInfoResponse", agencyInfoResponse2).navigation();
                        break;
                    case 3:
                        int i6 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse3 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse3 != null && (id2 = agencyInfoResponse3.getId()) != null) {
                            String strRmykpgbt = agencyInfoResponse3.rmykpgbt();
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_review").withString("agencyId", id2).withString("role", strRmykpgbt).withInt("type", 0).navigation();
                            break;
                        }
                        break;
                    default:
                        int i7 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        rmkwqpsb rmkwqpsbVarAdynwesg3 = adynwesg();
        final int i3 = 2;
        rmkwqpsbVarAdynwesg3.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vmkneqpo
            public final /* synthetic */ AgencyInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                String id2;
                AgencyInfoActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse != null && (id = agencyInfoResponse.getId()) != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_settings").withSerializable("agencyId", id).navigation();
                            break;
                        }
                        break;
                    case 1:
                        int i5 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 2:
                        int i6 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse2 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_edit").withSerializable("agencyInfoResponse", agencyInfoResponse2).navigation();
                        break;
                    case 3:
                        int i7 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse3 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse3 != null && (id2 = agencyInfoResponse3.getId()) != null) {
                            String strRmykpgbt = agencyInfoResponse3.rmykpgbt();
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_review").withString("agencyId", id2).withString("role", strRmykpgbt).withInt("type", 0).navigation();
                            break;
                        }
                        break;
                    default:
                        int i8 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        rmkwqpsb rmkwqpsbVarAdynwesg4 = adynwesg();
        final int i4 = 3;
        rmkwqpsbVarAdynwesg4.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vmkneqpo
            public final /* synthetic */ AgencyInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                String id2;
                AgencyInfoActivity this$0 = this.ivramyku;
                switch (i4) {
                    case 0:
                        int i5 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse != null && (id = agencyInfoResponse.getId()) != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_settings").withSerializable("agencyId", id).navigation();
                            break;
                        }
                        break;
                    case 1:
                        int i6 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 2:
                        int i7 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse2 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_edit").withSerializable("agencyInfoResponse", agencyInfoResponse2).navigation();
                        break;
                    case 3:
                        int i8 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse3 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse3 != null && (id2 = agencyInfoResponse3.getId()) != null) {
                            String strRmykpgbt = agencyInfoResponse3.rmykpgbt();
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_review").withString("agencyId", id2).withString("role", strRmykpgbt).withInt("type", 0).navigation();
                            break;
                        }
                        break;
                    default:
                        int i9 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        rmkwqpsb rmkwqpsbVarAdynwesg5 = adynwesg();
        final int i5 = 4;
        rmkwqpsbVarAdynwesg5.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.activity.agency.vmkneqpo
            public final /* synthetic */ AgencyInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                String id2;
                AgencyInfoActivity this$0 = this.ivramyku;
                switch (i5) {
                    case 0:
                        int i6 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse != null && (id = agencyInfoResponse.getId()) != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_settings").withSerializable("agencyId", id).navigation();
                            break;
                        }
                        break;
                    case 1:
                        int i7 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 2:
                        int i8 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse2 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_edit").withSerializable("agencyInfoResponse", agencyInfoResponse2).navigation();
                        break;
                    case 3:
                        int i9 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        AgencyInfoResponse agencyInfoResponse3 = (AgencyInfoResponse) this$0.dkqsgfxu().ikhwpfjl.rayksgxt();
                        if (agencyInfoResponse3 != null && (id2 = agencyInfoResponse3.getId()) != null) {
                            String strRmykpgbt = agencyInfoResponse3.rmykpgbt();
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/agency_review").withString("agencyId", id2).withString("role", strRmykpgbt).withInt("type", 0).navigation();
                            break;
                        }
                        break;
                    default:
                        int i10 = AgencyInfoActivity.rmdnweqx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        adynwesg().cmdkheqj.idwesgbx = new cmnpsoju(this);
        cmnpsoju cmnpsojuVar = new cmnpsoju(this);
        AgencyInfoRoomItemAdapter agencyInfoRoomItemAdapter = this.cmdkheqj;
        ((com.chad.library.adapter.base.vmkneqpo) agencyInfoRoomItemAdapter).irdyhqob = cmnpsojuVar;
        agencyInfoRoomItemAdapter.iramdesf(new cmnpsoju(this), adynwesg().vrmdykex);
    }
}