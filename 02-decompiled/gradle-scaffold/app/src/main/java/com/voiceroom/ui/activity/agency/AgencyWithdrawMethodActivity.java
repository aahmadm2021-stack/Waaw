package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.net.retrofit.bean.AgencyWithdrawWayAccountInfoVO;
import com.net.retrofit.bean.AgencyWithdrawWayListResponse;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.agency.withdraw.AgencyWithdrawInfoAdapter;
import com.voiceroom.ui.adapter.agency.withdraw.AgencyWithdrawWayAdapter;
import com.voiceroom.ui.dialog.agency.AgencyCommonEditDialog;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.cmykqsjt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyWithdrawMethodActivity extends BaseActivity<cmykqsjt> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public final ViewModelLazy vrmdykex;
    public final kotlin.rayksgxt irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyWithdrawWayAdapter>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$wayAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final AgencyWithdrawWayAdapter invoke() {
            return new AgencyWithdrawWayAdapter();
        }
    });
    public final kotlin.rayksgxt cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyWithdrawInfoAdapter>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$infoAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final AgencyWithdrawInfoAdapter invoke() {
            return new AgencyWithdrawInfoAdapter();
        }
    });
    public String rmdnweqx = "";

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

    public AgencyWithdrawMethodActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$special$$inlined$viewModels$default$3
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

    public final AgencyWithdrawInfoAdapter dkqsgfxu() {
        return (AgencyWithdrawInfoAdapter) this.cmdkheqj.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).vrmdykex();
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends AgencyWithdrawWayListResponse>, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(List<? extends AgencyWithdrawWayListResponse> list) {
                List<? extends AgencyWithdrawWayListResponse> list2 = list;
                int i = AgencyWithdrawMethodActivity.rmykpgbt;
                AgencyWithdrawMethodActivity agencyWithdrawMethodActivity = this.rayksgxt;
                agencyWithdrawMethodActivity.ircdkpjt().vmnepjlt(list2);
                int iIntValue = 0;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((AgencyWithdrawWayListResponse) it.next()).ameqpsol(), Boolean.TRUE)) {
                            break;
                        }
                        i2++;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    if (i2 == -1) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    }
                }
                agencyWithdrawMethodActivity.irmysgfb(iIntValue);
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new rmykpgbt(this, 3));
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ivhgbltu.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                this.rayksgxt.rmykpgbt(it.booleanValue());
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final AgencyWithdrawWayAdapter ircdkpjt() {
        return (AgencyWithdrawWayAdapter) this.irdyhqob.getValue();
    }

    public final void irmysgfb(int i) {
        ircdkpjt().iramdesf = i;
        ircdkpjt().notifyDataSetChanged();
        dkqsgfxu().vmnepjlt((List) new Gson().fromJson(((AgencyWithdrawWayListResponse) ((com.chad.library.adapter.base.vmkneqpo) ircdkpjt()).neqsfblt.get(i)).vmkneqpo(), new TypeToken<List<? extends AgencyWithdrawWayAccountInfoVO>>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$selWay$infoList$1
        }.getType()));
        SpannableString spannableString = new SpannableString(acdywgoj.rayksgxt.rmykpgbt("  ", ((AgencyWithdrawWayListResponse) ((com.chad.library.adapter.base.vmkneqpo) ircdkpjt()).neqsfblt.get(i)).rayksgxt()));
        spannableString.setSpan(new com.voiceroom.widgets.ameqpsol(this, R.mipmap.voiceroom_icon_withdrawal_method_tips), 0, 1, 17);
        adynwesg().rayksgxt.setText(spannableString);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_withdraw_method, (ViewGroup) null, false);
        int i = R.id.deter;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.deter, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.methodCl;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.methodCl, constraintLayoutInflate) != null) {
                i = R.id.recyclerView;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerView, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.tips;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tips, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.titleBar;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                            i = R.id.tv_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                i = R.id.wayRecyclerView;
                                RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wayRecyclerView, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt2 != null) {
                                    return new cmykqsjt(constraintLayoutInflate, textViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt2, cmnpsojuVarVmkneqpo, recyclerViewIcdkqoxt2);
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
        adynwesg().ivramyku.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_withdrawal_method));
        cmykqsjt cmykqsjtVarAdynwesg = adynwesg();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        cmykqsjtVarAdynwesg.adhwqgfj.setLayoutManager(linearLayoutManager);
        adynwesg().adhwqgfj.setAdapter(ircdkpjt());
        cmykqsjt cmykqsjtVarAdynwesg2 = adynwesg();
        cmykqsjtVarAdynwesg2.ameqpsol.setLayoutManager(new LinearLayoutManager(this));
        adynwesg().ameqpsol.setAdapter(dkqsgfxu());
    }

    public final void vayhefxu() {
        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) dkqsgfxu()).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "infoAdapter.data");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String strCmnpsoju = ((AgencyWithdrawWayAccountInfoVO) it.next()).cmnpsoju();
            if (strCmnpsoju == null || strCmnpsoju.length() == 0) {
                adynwesg().cmnpsoju.setEnabled(false);
                return;
            }
        }
        adynwesg().cmnpsoju.setEnabled(true);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku.ivramyku, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return cdhnwfbx.vmkneqpo;
            }
        });
        final int i = 1;
        ((com.chad.library.adapter.base.vmkneqpo) ircdkpjt()).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.agency.ihpsofjb
            public final /* synthetic */ AgencyWithdrawMethodActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, final int i2) {
                final AgencyWithdrawMethodActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i3 = AgencyWithdrawMethodActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String strValueOf = String.valueOf(((AgencyWithdrawWayAccountInfoVO) ((com.chad.library.adapter.base.vmkneqpo) this$0.dkqsgfxu()).neqsfblt.get(i2)).getName());
                        String strValueOf2 = String.valueOf(((AgencyWithdrawWayAccountInfoVO) ((com.chad.library.adapter.base.vmkneqpo) this$0.dkqsgfxu()).neqsfblt.get(i2)).cmnpsoju());
                        AgencyCommonEditDialog agencyCommonEditDialog = new AgencyCommonEditDialog();
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        agencyCommonEditDialog.iadhwegf(supportFragmentManager, strValueOf, strValueOf2, new irckwqgf.rmykpgbt<String, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$initListener$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final cdhnwfbx invoke(String str) {
                                String it = str;
                                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                                int i4 = AgencyWithdrawMethodActivity.rmykpgbt;
                                AgencyWithdrawMethodActivity agencyWithdrawMethodActivity = this$0;
                                List list = ((com.chad.library.adapter.base.vmkneqpo) agencyWithdrawMethodActivity.dkqsgfxu()).neqsfblt;
                                int i5 = i2;
                                ((AgencyWithdrawWayAccountInfoVO) list.get(i5)).ameqpsol(it);
                                agencyWithdrawMethodActivity.dkqsgfxu().notifyItemChanged(i5);
                                agencyWithdrawMethodActivity.vayhefxu();
                                return cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        int i4 = AgencyWithdrawMethodActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.irmysgfb(i2);
                        this$0.vayhefxu();
                        break;
                }
            }
        };
        final int i2 = 0;
        ((com.chad.library.adapter.base.vmkneqpo) dkqsgfxu()).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.agency.ihpsofjb
            public final /* synthetic */ AgencyWithdrawMethodActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, final int i3) {
                final AgencyWithdrawMethodActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i4 = AgencyWithdrawMethodActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String strValueOf = String.valueOf(((AgencyWithdrawWayAccountInfoVO) ((com.chad.library.adapter.base.vmkneqpo) this$0.dkqsgfxu()).neqsfblt.get(i3)).getName());
                        String strValueOf2 = String.valueOf(((AgencyWithdrawWayAccountInfoVO) ((com.chad.library.adapter.base.vmkneqpo) this$0.dkqsgfxu()).neqsfblt.get(i3)).cmnpsoju());
                        AgencyCommonEditDialog agencyCommonEditDialog = new AgencyCommonEditDialog();
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        agencyCommonEditDialog.iadhwegf(supportFragmentManager, strValueOf, strValueOf2, new irckwqgf.rmykpgbt<String, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$initListener$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final cdhnwfbx invoke(String str) {
                                String it = str;
                                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                                int i5 = AgencyWithdrawMethodActivity.rmykpgbt;
                                AgencyWithdrawMethodActivity agencyWithdrawMethodActivity = this$0;
                                List list = ((com.chad.library.adapter.base.vmkneqpo) agencyWithdrawMethodActivity.dkqsgfxu()).neqsfblt;
                                int i6 = i3;
                                ((AgencyWithdrawWayAccountInfoVO) list.get(i6)).ameqpsol(it);
                                agencyWithdrawMethodActivity.dkqsgfxu().notifyItemChanged(i6);
                                agencyWithdrawMethodActivity.vayhefxu();
                                return cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        int i5 = AgencyWithdrawMethodActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.irmysgfb(i3);
                        this$0.vayhefxu();
                        break;
                }
            }
        };
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyWithdrawMethodActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i3 = AgencyWithdrawMethodActivity.rmykpgbt;
                AgencyWithdrawMethodActivity agencyWithdrawMethodActivity = this.rayksgxt;
                String strIvramyku = ((AgencyWithdrawWayListResponse) ((com.chad.library.adapter.base.vmkneqpo) agencyWithdrawMethodActivity.ircdkpjt()).neqsfblt.get(agencyWithdrawMethodActivity.ircdkpjt().iramdesf)).ivramyku();
                String json = new Gson().toJson(((com.chad.library.adapter.base.vmkneqpo) agencyWithdrawMethodActivity.dkqsgfxu()).neqsfblt);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(json, "Gson().toJson(infoAdapter.data)");
                agencyWithdrawMethodActivity.rmdnweqx = json;
                if (strIvramyku != null) {
                    ((AgencyWithdrawViewModel) agencyWithdrawMethodActivity.vrmdykex.getValue()).vryhnwqf(strIvramyku, agencyWithdrawMethodActivity.rmdnweqx);
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
    }
}