package com.showroom.ui.fragment.giftDialog;

import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.hnqsgjbt;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.showroom.ui.adapter.giftDialog.BaseVoiceRoomGiftViewHolder;
import com.showroom.ui.adapter.giftDialog.rayksgxt;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.acyesfbt;
import imdkhjlx.vmkneqpo;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRGiftBackpackFragment extends BaseFragment<acyesfbt> {
    public final rayksgxt ikhwpfjl = new rayksgxt();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftBackpackFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftBackpackFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return acyesfbt.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((SRGiftViewModel) this.vrmdykex.getValue()).adhwqgfj();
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
        ((SRGiftViewModel) this.vrmdykex.getValue()).rachnptu.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftBackpackFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList) {
                ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList2 = arrayList;
                SRGiftBackpackFragment sRGiftBackpackFragment = SRGiftBackpackFragment.this;
                ConstraintLayout constraintLayout = sRGiftBackpackFragment.vrahqpbl().cmnpsoju.cmnpsoju;
                cdhnwfbx.ivramyku(constraintLayout, "mBinding.emptyview.root");
                hnqsgjbt.adhwqgfj(constraintLayout, arrayList2 == null || arrayList2.isEmpty());
                if (arrayList2 != null) {
                    rayksgxt rayksgxtVar = sRGiftBackpackFragment.ikhwpfjl;
                    rayksgxtVar.rayksgxt = arrayList2;
                    rayksgxtVar.notifyDataSetChanged();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.showroom.ui.fragment.giftDialog.SRGiftBackpackFragment$initView$2, kotlin.jvm.internal.Lambda] */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().ameqpsol;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        rayksgxt rayksgxtVar = this.ikhwpfjl;
        recyclerView.setAdapter(rayksgxtVar);
        rayksgxtVar.adhwqgfj = new irckwqgf.cdhnwfbx<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO, Integer, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.giftDialog.SRGiftBackpackFragment$initView$2
            {
                super(2);
            }

            @Override // irckwqgf.cdhnwfbx
            public final kotlin.cdhnwfbx invoke(VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO, Integer num) {
                VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO2 = giftDisplayVO;
                ((Number) num).intValue();
                SRGiftBackpackFragment sRGiftBackpackFragment = this.rayksgxt;
                if (giftDisplayVO2 == null || giftDisplayVO2.ihpsofjb() != 1) {
                    rayksgxt rayksgxtVar2 = sRGiftBackpackFragment.ikhwpfjl;
                    ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList = rayksgxtVar2.rayksgxt;
                    int iIndexOf = arrayList != null ? arrayList.indexOf(giftDisplayVO2) : 0;
                    Iterator it = rayksgxtVar2.ivramyku.iterator();
                    while (it.hasNext()) {
                        BaseVoiceRoomGiftViewHolder baseVoiceRoomGiftViewHolder = (BaseVoiceRoomGiftViewHolder) it.next();
                        baseVoiceRoomGiftViewHolder.rayksgxt = iIndexOf;
                        baseVoiceRoomGiftViewHolder.ivramyku(true);
                        baseVoiceRoomGiftViewHolder.ivramyku(false);
                    }
                    ((SRGiftViewModel) sRGiftBackpackFragment.vrmdykex.getValue()).ivramyku(giftDisplayVO2, null);
                } else {
                    FragmentManager parentFragmentManager = sRGiftBackpackFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = vmkneqpo.vmkneqpo("/module_voiceroom/dialog/send_lucky_bag").navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(parentFragmentManager, "SendLuckyBagDialog");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}