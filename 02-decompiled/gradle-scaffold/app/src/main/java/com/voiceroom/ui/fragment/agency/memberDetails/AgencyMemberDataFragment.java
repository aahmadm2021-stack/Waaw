package com.voiceroom.ui.fragment.agency.memberDetails;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.adhwqgfj;
import com.example.common.view.dialog.vrmdykex;
import com.example.common.widget.DateView;
import com.net.retrofit.bean.AgencyMemberDataInfoResponse;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.agency.memberDetails.AgencyMemberDataAdapter;
import com.voiceroom.ui.viewmodel.agency.AgencyMasterAndMemberDetailsViewModel;
import irckwqgf.rmykpgbt;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.rayksgxt;
import rykwsojt.rknegojl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyMemberDataFragment extends BaseFragment<rknegojl> {
    public static final vmkneqpo ihpsofjb = new vmkneqpo(null);
    public String cmdkheqj;
    public final ViewModelLazy ikhwpfjl;
    public String irdyhqob;
    public final rayksgxt rmdnweqx;
    public vrmdykex rmykpgbt;
    public String vrmdykex;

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

        public static AgencyMemberDataFragment vmkneqpo(String str, String str2, String str3) {
            AgencyMemberDataFragment agencyMemberDataFragment = new AgencyMemberDataFragment();
            Bundle bundle = new Bundle();
            bundle.putString("userId", str);
            bundle.putString("startShowDate", str2);
            bundle.putString("endShowDate", str3);
            agencyMemberDataFragment.setArguments(bundle);
            return agencyMemberDataFragment;
        }
    }

    public AgencyMemberDataFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberDataFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyMasterAndMemberDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberDataFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.rmdnweqx = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyMemberDataAdapter>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberDataFragment$mAdapter$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final AgencyMemberDataAdapter invoke() {
                AgencyMemberDataAdapter agencyMemberDataAdapter = new AgencyMemberDataAdapter();
                agencyMemberDataAdapter.rweobxtu(this.rayksgxt.vrahqpbl().ivramyku, R.layout.voiceroom_base_empty_view);
                return agencyMemberDataAdapter;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_member_data, (ViewGroup) null, false);
        int i = R.id.activeDays;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.activeDays, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.dateTv;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.dateTv, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.line;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.recyclerView;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerView, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.targetLl;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.targetLl, constraintLayoutInflate) != null) {
                            i = R.id.totalDiamond;
                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.totalDiamond, constraintLayoutInflate);
                            if (textViewIcdkqoxt3 != null) {
                                return new rknegojl(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        String str = this.vrmdykex;
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        if (str == null || str.length() == 0) {
            AgencyMasterAndMemberDetailsViewModel agencyMasterAndMemberDetailsViewModel = (AgencyMasterAndMemberDetailsViewModel) viewModelLazy.getValue();
            adhwqgfj.vmkneqpo.getClass();
            agencyMasterAndMemberDetailsViewModel.ikhwpfjl(adhwqgfj.vmkneqpo.adhwqgfj(), adhwqgfj.vmkneqpo.cmnpsoju(), this.vrmdykex);
        } else {
            AgencyMasterAndMemberDetailsViewModel agencyMasterAndMemberDetailsViewModel2 = (AgencyMasterAndMemberDetailsViewModel) viewModelLazy.getValue();
            String str2 = this.irdyhqob;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = this.cmdkheqj;
            agencyMasterAndMemberDetailsViewModel2.ikhwpfjl(str2, str3 != null ? str3 : "", this.vrmdykex);
        }
        ((AgencyMasterAndMemberDetailsViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyMemberDataInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberDataFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyMemberDataInfoResponse agencyMemberDataInfoResponse) {
                AgencyMemberDataInfoResponse agencyMemberDataInfoResponse2 = agencyMemberDataInfoResponse;
                AgencyMemberDataFragment agencyMemberDataFragment = this.rayksgxt;
                agencyMemberDataFragment.vrahqpbl().adhwqgfj.setText(agencyMemberDataInfoResponse2 != null ? agencyMemberDataInfoResponse2.ameqpsol() : null);
                agencyMemberDataFragment.vrahqpbl().cmnpsoju.setText(agencyMemberDataInfoResponse2 != null ? agencyMemberDataInfoResponse2.vmkneqpo() : null);
                ((AgencyMemberDataAdapter) agencyMemberDataFragment.rmdnweqx.getValue()).vmnepjlt(agencyMemberDataInfoResponse2 != null ? agencyMemberDataInfoResponse2.cmnpsoju() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberDataFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyMemberDataFragment agencyMemberDataFragment = this.rayksgxt;
                if (agencyMemberDataFragment.rmykpgbt == null) {
                    Context contextRequireContext = agencyMemberDataFragment.requireContext();
                    cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    vrmdykex vrmdykexVar = new vrmdykex(contextRequireContext, DateView.Type.ivramyku);
                    agencyMemberDataFragment.rmykpgbt = vrmdykexVar;
                    vrmdykexVar.rmykpgbt = new vmkneqpo(agencyMemberDataFragment);
                }
                vrmdykex vrmdykexVar2 = agencyMemberDataFragment.rmykpgbt;
                cdhnwfbx.ameqpsol(vrmdykexVar2);
                vrmdykexVar2.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Bundle arguments = getArguments();
        this.vrmdykex = arguments != null ? arguments.getString("userId") : null;
        Bundle arguments2 = getArguments();
        this.irdyhqob = arguments2 != null ? arguments2.getString("startShowDate") : null;
        Bundle arguments3 = getArguments();
        this.cmdkheqj = arguments3 != null ? arguments3.getString("endShowDate") : null;
        rknegojl rknegojlVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = rknegojlVarVrahqpbl.ivramyku;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter((AgencyMemberDataAdapter) this.rmdnweqx.getValue());
        String str = this.vrmdykex;
        if (str == null || str.length() == 0) {
            rknegojl rknegojlVarVrahqpbl2 = vrahqpbl();
            adhwqgfj.vmkneqpo.getClass();
            rknegojlVarVrahqpbl2.ameqpsol.setText(cmpsfbxt.vrmdykex.cmdkheqj(adhwqgfj.vmkneqpo.adhwqgfj(), "-", adhwqgfj.vmkneqpo.cmnpsoju()));
            vrahqpbl().ameqpsol.setEnabled(true);
            return;
        }
        vrahqpbl().ameqpsol.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        vrahqpbl().ameqpsol.setText(cmpsfbxt.vrmdykex.cmdkheqj(this.irdyhqob, "-", this.cmdkheqj));
        vrahqpbl().ameqpsol.setEnabled(false);
    }
}