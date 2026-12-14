package com.showroom.ui.fragment;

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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.net.retrofit.bean.EmojiListVO;
import com.showroom.ui.adapter.ShowRoomEmoticonsItemAdapter;
import com.showroom.ui.dialog.ikhwpfjl;
import com.showroom.ui.viewmodel.ShowRoomEmoticonsViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.imdhwpsu;
import irckwqgf.rmykpgbt;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class ShowRoomEmoticonsFragment extends BaseFragment<imdhwpsu> {
    public static final vmkneqpo cmdkheqj = new vmkneqpo(null);
    public final ShowRoomEmoticonsItemAdapter ikhwpfjl = new ShowRoomEmoticonsItemAdapter();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomEmoticonsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.ShowRoomEmoticonsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.ShowRoomEmoticonsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public String irdyhqob = "";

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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.showroom_fragment_emoticons, (ViewGroup) null, false);
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_emoticons_list, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            return new imdhwpsu(constraintLayoutInflate, recyclerViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_emoticons_list)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("string_id") : null;
        if (string == null) {
            string = this.irdyhqob;
        }
        this.irdyhqob = string;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        vrahqpbl().cmnpsoju.setAdapter((RecyclerView.Adapter) null);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        ((ShowRoomEmoticonsViewModel) this.vrmdykex.getValue()).ikhwpfjl.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new rmykpgbt<HashMap<String, List<? extends EmojiListVO>>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.ShowRoomEmoticonsFragment.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HashMap<String, List<? extends EmojiListVO>> map) {
                HashMap<String, List<? extends EmojiListVO>> map2 = map;
                if (map2 != null) {
                    ShowRoomEmoticonsFragment showRoomEmoticonsFragment = ShowRoomEmoticonsFragment.this;
                    showRoomEmoticonsFragment.ikhwpfjl.vmnepjlt((List) map2.get(showRoomEmoticonsFragment.irdyhqob));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ((com.chad.library.adapter.base.vmkneqpo) this.ikhwpfjl).irdyhqob = new ikhwpfjl(this, 4);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        imdhwpsu imdhwpsuVarVrahqpbl = vrahqpbl();
        imdhwpsuVarVrahqpbl.cmnpsoju.setLayoutManager(new GridLayoutManager(requireContext(), 4));
        vrahqpbl().cmnpsoju.setAdapter(this.ikhwpfjl);
    }
}