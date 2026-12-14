package com.voiceroom.ui.fragment.agencysign;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmyqfblx.cmdkheqj;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.StringExtKt;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.AgencySignCeremonyViewModel;
import ivykpsjb.cmnpsoju;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.rmykpgbt;
import rykwsojt.dkhnqsfb;
import rykwsojt.wegfjblx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencySignTimeFragment extends BaseFragment<dkhnqsfb> {
    public final TimeAdapter ikhwpfjl;
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencySignCeremonyViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencySignTimeFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencySignTimeFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class TimeAdapter extends BaseBindingAdapter<rmykpgbt, wegfjblx> {
        public rmykpgbt iramdesf;

        /* JADX WARN: Illegal instructions before constructor call */
        public TimeAdapter() {
            rmykpgbt rmykpgbtVar = null;
            this(rmykpgbtVar, 1, rmykpgbtVar);
        }

        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_item_agency_sign_time, viewGroup, false);
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_time, frameLayoutInflate);
            if (textViewIcdkqoxt != null) {
                return new wegfjblx(frameLayoutInflate, textViewIcdkqoxt);
            }
            throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(R.id.tv_time)));
        }

        public final void vrmdykex(cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            rmykpgbt rmykpgbtVar = (rmykpgbt) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            TextView textView = ((wegfjblx) helper.ivramyku).cmnpsoju;
            String strCmnpsoju = rmykpgbtVar != null ? rmykpgbtVar.cmnpsoju() : null;
            if (strCmnpsoju == null) {
                strCmnpsoju = "";
            }
            cmdkheqj cmdkheqjVar = new cmdkheqj(1, 12);
            Integer numVrmdykex = kotlin.text.cdhnwfbx.vrmdykex(strCmnpsoju);
            if (numVrmdykex != null && cmdkheqjVar.adhwqgfj(numVrmdykex.intValue())) {
                strCmnpsoju = String.format(StringExtKt.rayksgxt(R.string.voiceroom_text_month_count), Arrays.copyOf(new Object[]{strCmnpsoju}, 1));
            } else if (strCmnpsoju.equalsIgnoreCase("forever")) {
                strCmnpsoju = StringExtKt.rayksgxt(R.string.voiceroom_forever);
            }
            textView.setText(strCmnpsoju);
            textView.setSelected(cdhnwfbx.vmkneqpo(this.iramdesf, rmykpgbtVar));
        }

        public TimeAdapter(rmykpgbt rmykpgbtVar) {
            this.iramdesf = rmykpgbtVar;
        }

        public /* synthetic */ TimeAdapter(rmykpgbt rmykpgbtVar, int i, kotlin.jvm.internal.rmykpgbt rmykpgbtVar2) {
            this((i & 1) != 0 ? null : rmykpgbtVar);
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public AgencySignTimeFragment() {
        rmykpgbt rmykpgbtVar = null;
        this.ikhwpfjl = new TimeAdapter(rmykpgbtVar, 1, rmykpgbtVar);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_sign_time, (ViewGroup) null, false);
        int i = R.id.rv_times;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_times, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.tv_enter;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_enter, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                return new dkhnqsfb(textViewIcdkqoxt, constraintLayoutInflate, recyclerViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((AgencySignCeremonyViewModel) this.vrmdykex.getValue()).adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((AgencySignCeremonyViewModel) this.vrmdykex.getValue()).adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends rmykpgbt>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencySignTimeFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rmykpgbt> list) {
                AgencySignTimeFragment.this.ikhwpfjl.vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((com.chad.library.adapter.base.vmkneqpo) this.ikhwpfjl).irdyhqob = new ikhwpfjl(this, 20);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agencysign.AgencySignTimeFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencySignTimeFragment agencySignTimeFragment = this.rayksgxt;
                rmykpgbt rmykpgbtVar = agencySignTimeFragment.ikhwpfjl.iramdesf;
                if (rmykpgbtVar != null) {
                    AgencySignCeremonyViewModel agencySignCeremonyViewModel = (AgencySignCeremonyViewModel) agencySignTimeFragment.vrmdykex.getValue();
                    agencySignCeremonyViewModel.rmdnweqx = rmykpgbtVar;
                    agencySignCeremonyViewModel.ivramyku.ihpsofjb(1);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().cmnpsoju;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.ikhwpfjl);
    }
}