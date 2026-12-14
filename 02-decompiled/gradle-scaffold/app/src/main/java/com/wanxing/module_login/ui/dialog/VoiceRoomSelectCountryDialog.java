package com.wanxing.module_login.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.SelectCountryBean;
import com.wanxing.module_login.ui.adapter.SelectCountryAdapter;
import com.wanxing.module_login.ui.viewmodel.SelectSexViewMode;
import iacyqpot.vrdkhpbx;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomSelectCountryDialog extends BaseDialogFragment<vrdkhpbx> {
    public final SelectCountryAdapter rayksgxt = new SelectCountryAdapter();
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SelectSexViewMode.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_login.ui.dialog.VoiceRoomSelectCountryDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_login.ui.dialog.VoiceRoomSelectCountryDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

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

    public final void bindData() {
        ((vrdkhpbx) ((BaseDialogFragment) this).mBinding).cmnpsoju.setLayoutManager(new LinearLayoutManager(requireActivity()));
        RecyclerView recyclerView = ((vrdkhpbx) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        SelectCountryAdapter selectCountryAdapter = this.rayksgxt;
        recyclerView.setAdapter(selectCountryAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) selectCountryAdapter).irdyhqob = new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 4);
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dioalog_select_country, viewGroup, false);
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_country_list, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            return new vrdkhpbx(constraintLayoutInflate, recyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_country_list)));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((SelectSexViewMode) this.ivramyku.getValue()).vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<Pair<? extends List<? extends SelectCountryBean>, ? extends Integer>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.dialog.VoiceRoomSelectCountryDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends List<? extends SelectCountryBean>, ? extends Integer> pair) {
                Pair<? extends List<? extends SelectCountryBean>, ? extends Integer> pair2 = pair;
                List list = (List) pair2.rayksgxt;
                VoiceRoomSelectCountryDialog voiceRoomSelectCountryDialog = VoiceRoomSelectCountryDialog.this;
                if (list != null) {
                    voiceRoomSelectCountryDialog.rayksgxt.vmnepjlt(list);
                }
                Integer num = (Integer) pair2.ivramyku;
                if (num != null) {
                    int iIntValue = num.intValue();
                    SelectCountryAdapter selectCountryAdapter = voiceRoomSelectCountryDialog.rayksgxt;
                    selectCountryAdapter.iramdesf = iIntValue;
                    selectCountryAdapter.notifyDataSetChanged();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}