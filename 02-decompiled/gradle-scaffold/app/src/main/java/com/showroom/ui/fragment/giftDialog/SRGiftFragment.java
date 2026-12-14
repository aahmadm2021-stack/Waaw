package com.showroom.ui.fragment.giftDialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.adapter.giftDialog.BaseVoiceRoomGiftViewHolder;
import com.showroom.ui.adapter.giftDialog.rayksgxt;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.acyesfbt;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRGiftFragment extends BaseFragment<acyesfbt> {
    public static final vmkneqpo cmdkheqj = new vmkneqpo(null);
    public final rayksgxt ikhwpfjl = new rayksgxt();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public int irdyhqob = -1;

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
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return acyesfbt.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        rayksgxt rayksgxtVar = this.ikhwpfjl;
        super.onDestroyView();
        try {
            vrahqpbl().ameqpsol.setAdapter((RecyclerView.Adapter) null);
            rayksgxtVar.vmkneqpo();
            rayksgxtVar.rayksgxt = new ArrayList<>();
            rayksgxtVar.notifyDataSetChanged();
        } catch (Exception unused) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ((SRGiftViewModel) this.vrmdykex.getValue()).vrdkhpbx.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Map<Integer, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem> map) {
                ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList;
                SRGiftFragment sRGiftFragment = SRGiftFragment.this;
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem) map.get(Integer.valueOf(sRGiftFragment.irdyhqob));
                if (voiceRoomGiftBeanItem == null || (arrayList = voiceRoomGiftBeanItem.cmnpsoju()) == null) {
                    arrayList = new ArrayList<>();
                }
                rayksgxt rayksgxtVar = sRGiftFragment.ikhwpfjl;
                rayksgxtVar.rayksgxt = arrayList;
                rayksgxtVar.notifyDataSetChanged();
                if (arrayList.isEmpty()) {
                    sRGiftFragment.vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(0);
                } else {
                    sRGiftFragment.vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.showroom.ui.fragment.giftDialog.SRGiftFragment$initView$2, kotlin.jvm.internal.Lambda] */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Bundle arguments = getArguments();
        this.irdyhqob = arguments != null ? arguments.getInt("name_string_id") : this.irdyhqob;
        RecyclerView recyclerView = vrahqpbl().ameqpsol;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        rayksgxt rayksgxtVar = this.ikhwpfjl;
        recyclerView.setAdapter(rayksgxtVar);
        rayksgxtVar.adhwqgfj = new irckwqgf.cdhnwfbx<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO, Integer, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftFragment$initView$2
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final kotlin.cdhnwfbx invoke(VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO, Integer num) {
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO2 = giftDisplayVO;
                ((Number) num).intValue();
                if (giftDisplayVO2 == null || giftDisplayVO2.ihpsofjb() != 1) {
                    SRGiftFragment sRGiftFragment = this.rayksgxt;
                    rayksgxt rayksgxtVar2 = sRGiftFragment.ikhwpfjl;
                    ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList = rayksgxtVar2.rayksgxt;
                    int iIndexOf = arrayList != null ? arrayList.indexOf(giftDisplayVO2) : 0;
                    Iterator it = rayksgxtVar2.ivramyku.iterator();
                    while (it.hasNext()) {
                        BaseVoiceRoomGiftViewHolder baseVoiceRoomGiftViewHolder = (BaseVoiceRoomGiftViewHolder) it.next();
                        baseVoiceRoomGiftViewHolder.rayksgxt = iIndexOf;
                        baseVoiceRoomGiftViewHolder.ivramyku(true);
                        baseVoiceRoomGiftViewHolder.ivramyku(false);
                    }
                    ((SRGiftViewModel) sRGiftFragment.vrmdykex.getValue()).ivramyku(giftDisplayVO2, Integer.valueOf(sRGiftFragment.irdyhqob));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}