package com.voiceroom.ui.fragment.agency.agentDetails;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.adhwqgfj;
import com.example.common.view.dialog.vrmdykex;
import com.example.common.widget.DateView;
import com.example.common.widget.GradientTextView;
import com.net.retrofit.bean.AgencyMasterDataInfoResponse;
import com.net.retrofit.bean.AgencyMasterDataInfoVO;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.agency.masterDetails.AgencyMasterDataAdapter;
import com.voiceroom.ui.viewmodel.agency.AgencyMasterAndMemberDetailsViewModel;
import irckwqgf.rmykpgbt;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.vryhnwqf;
import rykwsojt.irwesfbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Host / Room Owner vs Audience, Agency / Agent / Celebrity / Official
 * Domain Role Signals: masterDetails, voiceroom
 */

public final class AgencyMasterDataFragment extends BaseFragment<irwesfbx> {
    public static final vmkneqpo ihpsofjb = new vmkneqpo(null);
    public String cmdkheqj;
    public vrmdykex irdyhqob;
    public String rmdnweqx;
    public boolean rmykpgbt;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyMasterAndMemberDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterDataFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterDataFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt vrmdykex = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyMasterDataAdapter>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterDataFragment$mAdapter$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final AgencyMasterDataAdapter invoke() {
            AgencyMasterDataAdapter agencyMasterDataAdapter = new AgencyMasterDataAdapter();
            agencyMasterDataAdapter.rweobxtu(this.rayksgxt.vrahqpbl().ikhwpfjl, R.layout.voiceroom_base_empty_view);
            return agencyMasterDataAdapter;
        }
    });

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_master_data, (ViewGroup) null, false);
        int i = R.id.date_tv_end;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.date_tv_end, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.date_tv_interval;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.date_tv_interval, constraintLayoutInflate) != null) {
                i = R.id.date_tv_start;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.date_tv_start, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.date_v;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.date_v, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.diamondTarget;
                        GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondTarget, constraintLayoutInflate);
                        if (gradientTextViewIcdkqoxt != null) {
                            i = R.id.icon_diamond;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.icon_diamond, constraintLayoutInflate) != null) {
                                i = R.id.on_click_time;
                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.on_click_time, constraintLayoutInflate);
                                if (viewIcdkqoxt2 != null) {
                                    i = R.id.recyclerView;
                                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerView, constraintLayoutInflate);
                                    if (recyclerViewIcdkqoxt != null) {
                                        i = R.id.total_diamond_target;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.total_diamond_target, constraintLayoutInflate) != null) {
                                            i = R.id.tv_title;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                                return new irwesfbx(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt, gradientTextViewIcdkqoxt, viewIcdkqoxt2, recyclerViewIcdkqoxt);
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

    public final void ircdkpjt() {
        String strRayksgxt = this.cmdkheqj;
        if (strRayksgxt == null) {
            adhwqgfj.vmkneqpo.getClass();
            strRayksgxt = adhwqgfj.vmkneqpo.rayksgxt();
        }
        String strAmeqpsol = this.rmdnweqx;
        if (strAmeqpsol == null) {
            adhwqgfj.vmkneqpo.getClass();
            strAmeqpsol = adhwqgfj.vmkneqpo.ameqpsol();
        }
        this.rmykpgbt = true;
        ((AgencyMasterAndMemberDetailsViewModel) this.ikhwpfjl.getValue()).ivramyku(strRayksgxt, strAmeqpsol);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt();
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((AgencyMasterAndMemberDetailsViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new rmykpgbt<AgencyMasterDataInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterDataFragment$initData$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x0042  */
            /* JADX WARN: Code duplicated, block: B:36:0x007d  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyMasterDataInfoResponse agencyMasterDataInfoResponse) {
                Collection collection;
                BigDecimal bigDecimalIvramyku;
                AgencyMasterDataInfoResponse agencyMasterDataInfoResponse2 = agencyMasterDataInfoResponse;
                String plainString = null;
                List listVmkneqpo = agencyMasterDataInfoResponse2 != null ? agencyMasterDataInfoResponse2.vmkneqpo() : null;
                AgencyMasterDataFragment.vmkneqpo vmkneqpoVar = AgencyMasterDataFragment.ihpsofjb;
                AgencyMasterDataFragment agencyMasterDataFragment = this.rayksgxt;
                ((AgencyMasterDataAdapter) agencyMasterDataFragment.vrmdykex.getValue()).vmnepjlt(listVmkneqpo);
                String strCmnpsoju = agencyMasterDataInfoResponse2 != null ? agencyMasterDataInfoResponse2.cmnpsoju() : null;
                if (strCmnpsoju == null || strCmnpsoju.length() == 0) {
                    collection = (Collection) listVmkneqpo;
                    if (collection != null || collection.isEmpty()) {
                        plainString = "0";
                    } else {
                        BigDecimal bigDecimalAdd = BigDecimal.ZERO;
                        Iterator it = ((Iterable) listVmkneqpo).iterator();
                        while (it.hasNext()) {
                            String strAmeqpsol = ((AgencyMasterDataInfoVO) it.next()).ameqpsol();
                            if (strAmeqpsol != null && (bigDecimalIvramyku = vryhnwqf.ivramyku(strAmeqpsol)) != null) {
                                bigDecimalAdd = bigDecimalAdd.add(bigDecimalIvramyku);
                            }
                        }
                        plainString = bigDecimalAdd.toPlainString();
                        cdhnwfbx.ivramyku(plainString, "total.toPlainString()");
                    }
                } else {
                    if (cdhnwfbx.vmkneqpo(agencyMasterDataInfoResponse2 != null ? agencyMasterDataInfoResponse2.cmnpsoju() : null, "0")) {
                        collection = (Collection) listVmkneqpo;
                        if (collection != null) {
                            plainString = "0";
                        } else {
                            plainString = "0";
                        }
                    } else if (agencyMasterDataInfoResponse2 != null) {
                        plainString = agencyMasterDataInfoResponse2.cmnpsoju();
                    }
                }
                agencyMasterDataFragment.vrahqpbl().ivramyku.setText(plainString);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        AgencyMasterAndMemberDetailsViewModel agencyMasterAndMemberDetailsViewModel = (AgencyMasterAndMemberDetailsViewModel) viewModelLazy.getValue();
        adhwqgfj.vmkneqpo.getClass();
        agencyMasterAndMemberDetailsViewModel.ikhwpfjl(adhwqgfj.vmkneqpo.adhwqgfj(), adhwqgfj.vmkneqpo.cmnpsoju(), null);
    }

    public void onResume() {
        super.onResume();
        if (this.rmykpgbt) {
            return;
        }
        if (this.cmdkheqj == null || this.rmdnweqx == null) {
            adhwqgfj.vmkneqpo.getClass();
            this.cmdkheqj = adhwqgfj.vmkneqpo.rayksgxt();
            this.rmdnweqx = adhwqgfj.vmkneqpo.ameqpsol();
            vrahqpbl().ameqpsol.setText(this.cmdkheqj);
            vrahqpbl().cmnpsoju.setText(this.rmdnweqx);
        }
        ircdkpjt();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterDataFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyMasterDataFragment agencyMasterDataFragment = this.rayksgxt;
                if (agencyMasterDataFragment.irdyhqob == null) {
                    Context contextRequireContext = agencyMasterDataFragment.requireContext();
                    cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    vrmdykex vrmdykexVar = new vrmdykex(contextRequireContext, DateView.Type.ivramyku);
                    agencyMasterDataFragment.irdyhqob = vrmdykexVar;
                    vrmdykexVar.rmykpgbt = new vmkneqpo(agencyMasterDataFragment);
                }
                vrmdykex vrmdykexVar2 = agencyMasterDataFragment.irdyhqob;
                cdhnwfbx.ameqpsol(vrmdykexVar2);
                String str = agencyMasterDataFragment.cmdkheqj;
                String str2 = agencyMasterDataFragment.rmdnweqx;
                vrmdykexVar2.ihpsofjb = str;
                vrmdykexVar2.vrdkhpbx = str2;
                if (vrmdykexVar2.vryhnwqf) {
                    vrmdykexVar2.rayksgxt();
                }
                vrmdykex vrmdykexVar3 = agencyMasterDataFragment.irdyhqob;
                cdhnwfbx.ameqpsol(vrmdykexVar3);
                vrmdykexVar3.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) ((AgencyMasterDataAdapter) this.vrmdykex.getValue())).irdyhqob = new ikhwpfjl(this, 17);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        irwesfbx irwesfbxVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = irwesfbxVarVrahqpbl.ikhwpfjl;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter((AgencyMasterDataAdapter) this.vrmdykex.getValue());
        adhwqgfj.vmkneqpo.getClass();
        this.cmdkheqj = adhwqgfj.vmkneqpo.rayksgxt();
        this.rmdnweqx = adhwqgfj.vmkneqpo.ameqpsol();
        vrahqpbl().ameqpsol.setText(this.cmdkheqj);
        vrahqpbl().cmnpsoju.setText(this.rmdnweqx);
    }
}