package com.showroom.ui.fragment.setting;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.rayksgxt;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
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
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.irdyhqob;
import com.showroom.ui.adapter.setting.ShowRoomAdminSetByAdminAdapter;
import com.showroom.ui.viewmodel.setting.ShowRoomAdminSetViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.irayejlu;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dnwesjlx;
import ryheqgbt.vrmdykex;

public final class ShowRoomAdminSetByAdminFragment extends BaseFragment<irayejlu> {
    public rayksgxt irdyhqob;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomAdminSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.setting.ShowRoomAdminSetByAdminFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.setting.ShowRoomAdminSetByAdminFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ShowRoomAdminSetByAdminAdapter vrmdykex = new ShowRoomAdminSetByAdminAdapter();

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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return irayejlu.vmkneqpo(layoutInflater);
    }

    public final rayksgxt ircdkpjt() throws NullPointerException {
        if (this.irdyhqob == null) {
            ConstraintLayout constraintLayoutInflate = LayoutInflater.from(requireContext()).inflate(R.layout.view_sr_headview_admin_set_by_admin, (ViewGroup) null, false);
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_admin_set_by_member_count, constraintLayoutInflate);
            if (textViewIcdkqoxt == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.tv_voice_admin_set_by_member_count)));
            }
            this.irdyhqob = new rayksgxt(constraintLayoutInflate, textViewIcdkqoxt, 5);
        }
        return this.irdyhqob;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((ShowRoomAdminSetViewModel) this.ikhwpfjl.getValue()).ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<dnwesjlx<vrmdykex.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.setting.ShowRoomAdminSetByAdminFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<vrmdykex.vmkneqpo> dnwesjlxVar) throws NullPointerException {
                String str;
                dnwesjlx<vrmdykex.vmkneqpo> dnwesjlxVar2 = dnwesjlxVar;
                ShowRoomAdminSetByAdminFragment showRoomAdminSetByAdminFragment = ShowRoomAdminSetByAdminFragment.this;
                if (dnwesjlxVar2 != null) {
                    boolean z = dnwesjlxVar2.ameqpsol;
                    ShowRoomAdminSetByAdminAdapter showRoomAdminSetByAdminAdapter = showRoomAdminSetByAdminFragment.vrmdykex;
                    if (z) {
                        showRoomAdminSetByAdminAdapter.vmnepjlt(dnwesjlxVar2.cmnpsoju);
                    } else {
                        showRoomAdminSetByAdminAdapter.ameqpsol(dnwesjlxVar2.cmnpsoju);
                    }
                    ArrayList arrayList = dnwesjlxVar2.vmkneqpo;
                    int size = arrayList.size();
                    if (size > 0) {
                        str = size + "/15";
                    } else {
                        str = "0";
                    }
                    rayksgxt rayksgxtVarIrcdkpjt = showRoomAdminSetByAdminFragment.ircdkpjt();
                    TextView textView = rayksgxtVarIrcdkpjt != null ? rayksgxtVarIrcdkpjt.ameqpsol : null;
                    if (textView != null) {
                        acdywgoj.rayksgxt.neqsfblt(new Object[]{str}, 1, StringExtKt.rayksgxt(R.string.text_admin_set_by_admin_count), textView);
                    }
                    hnqsgjbt.adhwqgfj(showRoomAdminSetByAdminFragment.vrahqpbl().rayksgxt.cmnpsoju, arrayList.isEmpty());
                }
                showRoomAdminSetByAdminFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                showRoomAdminSetByAdminFragment.vrahqpbl().ameqpsol.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).rmdnweqx = new com.showroom.ui.fragment.setting.vmkneqpo(this);
        vrahqpbl().ameqpsol.idwesgbx = new com.showroom.ui.fragment.setting.vmkneqpo(this);
        irayejlu irayejluVarVrahqpbl = vrahqpbl();
        irayejluVarVrahqpbl.ameqpsol.rmkwqpsb(new com.showroom.ui.fragment.setting.vmkneqpo(this));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        rayksgxt rayksgxtVarIrcdkpjt = ircdkpjt();
        ConstraintLayout constraintLayout = rayksgxtVarIrcdkpjt != null ? rayksgxtVarIrcdkpjt.cmnpsoju : null;
        ShowRoomAdminSetByAdminAdapter showRoomAdminSetByAdminAdapter = this.vrmdykex;
        showRoomAdminSetByAdminAdapter.imynwpfb(constraintLayout);
        irayejlu irayejluVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        RecyclerView recyclerView = irayejluVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(linearLayoutManager);
        int color = Color.parseColor("#0DFFFFFF");
        irdyhqob.vmkneqpo vmkneqpoVar = irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        int iVmkneqpo = irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 8.0f);
        Context contextRequireContext2 = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
        int iVmkneqpo2 = irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext2, 1.0f);
        int color2 = Color.parseColor("#1AFFFFFF");
        Context contextRequireContext3 = requireContext();
        cdhnwfbx.ivramyku(contextRequireContext3, "requireContext()");
        recyclerView.addItemDecoration(new irayqsjb.vmkneqpo(color, iVmkneqpo, iVmkneqpo2, color2, irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext3, 16.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        recyclerView.setAdapter(showRoomAdminSetByAdminAdapter);
        vrahqpbl().ameqpsol.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}