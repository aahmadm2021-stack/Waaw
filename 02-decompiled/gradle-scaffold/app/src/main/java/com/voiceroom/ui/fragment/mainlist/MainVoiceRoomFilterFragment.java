package com.voiceroom.ui.fragment.mainlist;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.vrdkhpbx;
import com.voiceroom.ui.adapter.RoomFilterAdapter;
import com.voiceroom.ui.viewmodel.MainVoiceRecommendViewModel;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.List;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.ivrmdqbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class MainVoiceRoomFilterFragment extends BaseFragment<ivrmdqbx> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MainVoiceRecommendViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomFilterFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomFilterFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final RoomFilterAdapter vrmdykex = new RoomFilterAdapter();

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
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_main_filter, (ViewGroup) null, false);
        int i = R.id.button_filter;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.button_filter, linearLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.button_layout;
            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.button_layout, linearLayoutInflate);
            if (viewIcdkqoxt2 != null) {
                i = R.id.recycler;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recycler, linearLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    return new ivrmdqbx(linearLayoutInflate, viewIcdkqoxt, viewIcdkqoxt2, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((MainVoiceRecommendViewModel) this.ikhwpfjl.getValue()).cdhnwfbx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends vrdkhpbx>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomFilterFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vrdkhpbx> list) {
                List<? extends vrdkhpbx> list2 = list;
                if (list2 != null) {
                    MainVoiceRoomFilterFragment mainVoiceRoomFilterFragment = MainVoiceRoomFilterFragment.this;
                    mainVoiceRoomFilterFragment.vrmdykex.vmnepjlt(list2);
                    Collection collection = ((com.chad.library.adapter.base.vmkneqpo) mainVoiceRoomFilterFragment.vrmdykex).neqsfblt;
                    cdhnwfbx.ivramyku(collection, "mAdapter.data");
                    if (!collection.isEmpty()) {
                        mainVoiceRoomFilterFragment.vrahqpbl().rayksgxt.scrollToPosition(0);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ivrmdqbx ivrmdqbxVarVrahqpbl = vrahqpbl();
        final int i = 0;
        ivrmdqbxVarVrahqpbl.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.fragment.mainlist.vmkneqpo
            public final /* synthetic */ MainVoiceRoomFilterFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        MainVoiceRoomFilterFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        com.example.common.basemvvm.cmnpsoju<Integer> cmnpsojuVar = ((MainVoiceRecommendViewModel) this$0.ikhwpfjl.getValue()).myweqsfj;
                        Integer num = (Integer) cmnpsojuVar.rayksgxt();
                        int iIntValue = num == null ? 1 : num.intValue();
                        Integer num2 = (Integer) cmnpsojuVar.rayksgxt();
                        if (num2 == null || iIntValue != num2.intValue()) {
                            cmnpsojuVar.ihpsofjb(Integer.valueOf(iIntValue));
                        } else {
                            Integer num3 = (Integer) cmnpsojuVar.rayksgxt();
                            cmnpsojuVar.ihpsofjb((num3 != null && num3.intValue() == 1) ? 2 : 1);
                        }
                        break;
                    default:
                        MainVoiceRoomFilterFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        FragmentManager parentFragmentManager = this$1.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        DialogFragment dialogFragment = (DialogFragment) vrmdykex.ikhwpfjl("/module_voiceroom/dialog/filter", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/filter");
                        if (!parentFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                            dialogFragment.show(parentFragmentManager, "/module_voiceroom/dialog/filter");
                            break;
                        }
                        break;
                }
            }
        });
        ivrmdqbx ivrmdqbxVarVrahqpbl2 = vrahqpbl();
        final int i2 = 1;
        ivrmdqbxVarVrahqpbl2.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.fragment.mainlist.vmkneqpo
            public final /* synthetic */ MainVoiceRoomFilterFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        MainVoiceRoomFilterFragment this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        com.example.common.basemvvm.cmnpsoju<Integer> cmnpsojuVar = ((MainVoiceRecommendViewModel) this$0.ikhwpfjl.getValue()).myweqsfj;
                        Integer num = (Integer) cmnpsojuVar.rayksgxt();
                        int iIntValue = num == null ? 1 : num.intValue();
                        Integer num2 = (Integer) cmnpsojuVar.rayksgxt();
                        if (num2 == null || iIntValue != num2.intValue()) {
                            cmnpsojuVar.ihpsofjb(Integer.valueOf(iIntValue));
                        } else {
                            Integer num3 = (Integer) cmnpsojuVar.rayksgxt();
                            cmnpsojuVar.ihpsofjb((num3 != null && num3.intValue() == 1) ? 2 : 1);
                        }
                        break;
                    default:
                        MainVoiceRoomFilterFragment this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        FragmentManager parentFragmentManager = this$1.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        DialogFragment dialogFragment = (DialogFragment) vrmdykex.ikhwpfjl("/module_voiceroom/dialog/filter", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/filter");
                        if (!parentFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                            dialogFragment.show(parentFragmentManager, "/module_voiceroom/dialog/filter");
                            break;
                        }
                        break;
                }
            }
        });
        this.vrmdykex.iramdesf = new rmykpgbt<vrdkhpbx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.mainlist.MainVoiceRoomFilterFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrdkhpbx vrdkhpbxVar) {
                ((MainVoiceRecommendViewModel) this.rayksgxt.ikhwpfjl.getValue()).vrdkhpbx(vrdkhpbxVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().rayksgxt;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(this.vrmdykex);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}