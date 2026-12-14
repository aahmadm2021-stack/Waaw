package com.showroom.ui.fragment.settlement;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.showroom.ui.adapter.settlement.ShowRoomTop10Adapter;
import com.showroom.ui.viewmodel.settlement.ShowRoomSettlementViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.vrahqpbl;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRTop10Fragment extends BaseFragment<vrahqpbl> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomSettlementViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.settlement.SRTop10Fragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.settlement.SRTop10Fragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ShowRoomTop10Adapter vrmdykex = new ShowRoomTop10Adapter();

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_settlement_top10, (ViewGroup) null, false);
        int i = R.id.bg;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.top_list;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.top_list, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.top_title;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.top_title, constraintLayoutInflate) != null) {
                    return new vrahqpbl(constraintLayoutInflate, viewIcdkqoxt, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        ((ShowRoomSettlementViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<ryheqgbt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.settlement.SRTop10Fragment.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ryheqgbt.cmnpsoju cmnpsojuVar) {
                List listAmeqpsol;
                ryheqgbt.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                if (cmnpsojuVar2 != null && (listAmeqpsol = cmnpsojuVar2.ameqpsol()) != null) {
                    SRTop10Fragment.this.vrmdykex.vmnepjlt(listAmeqpsol);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().ameqpsol;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        ShowRoomTop10Adapter showRoomTop10Adapter = this.vrmdykex;
        showRoomTop10Adapter.rweobxtu(recyclerView, R.layout.view_empty);
        recyclerView.setAdapter(showRoomTop10Adapter);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}