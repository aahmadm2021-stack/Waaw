package com.voiceroom.ui.fragment.voiceRoomGiftDialog;

import android.view.LayoutInflater;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.voiceroomGift.ivramyku;
import com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftBackpackViewModel;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel;
import dkwegfbl.vmkneqpo;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.vcykeqfx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGiftBackpackFragment extends BaseFragment<vcykeqfx> implements com.voiceroom.ui.dialog.giftDialog.cmnpsoju {
    public final ameqpsol cmdkheqj;
    public ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> ikhwpfjl;
    public final ViewModelLazy irdyhqob;
    public final ivramyku vrmdykex = new ivramyku();

    public static final class ameqpsol implements rayksgxt<VoiceRoomGiftViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomGiftViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomGiftViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomGiftViewModel voiceRoomGiftViewModel = this.rayksgxt;
            if (voiceRoomGiftViewModel != null) {
                return voiceRoomGiftViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomGiftViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftBackpackFragment$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo implements com.voiceroom.ui.adapter.voiceroomGift.vmkneqpo {
        public vmkneqpo() {
        }

        @Override // com.voiceroom.ui.adapter.voiceroomGift.vmkneqpo
        public final void vmkneqpo(VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO) {
            VoiceRoomGiftBackpackFragment voiceRoomGiftBackpackFragment = VoiceRoomGiftBackpackFragment.this;
            if (giftDisplayVO != null && giftDisplayVO.ihpsofjb() == 1) {
                FragmentManager parentFragmentManager = voiceRoomGiftBackpackFragment.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/send_lucky_bag").navigation();
                cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((DialogFragment) objNavigation).show(parentFragmentManager, "SendLuckyBagDialog");
                return;
            }
            ivramyku ivramykuVar = voiceRoomGiftBackpackFragment.vrmdykex;
            ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList = ivramykuVar.rayksgxt;
            ivramykuVar.cmnpsoju(arrayList != null ? arrayList.indexOf(giftDisplayVO) : 0);
            ((VoiceRoomGiftViewModel) voiceRoomGiftBackpackFragment.cmdkheqj.getValue()).cmdkheqj.ihpsofjb(giftDisplayVO);
            if (giftDisplayVO != null) {
                VoiceRoomGiftDialog parentFragment = voiceRoomGiftBackpackFragment.getParentFragment();
                VoiceRoomGiftDialog voiceRoomGiftDialog = parentFragment instanceof VoiceRoomGiftDialog ? parentFragment : null;
                if (voiceRoomGiftDialog != null) {
                    voiceRoomGiftDialog.vakesoft(giftDisplayVO);
                }
            }
        }
    }

    public VoiceRoomGiftBackpackFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftBackpackFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomGiftBackpackViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftBackpackFragment$special$$inlined$viewModels$default$2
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
        this.cmdkheqj = new ameqpsol(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return vcykeqfx.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.ui.dialog.giftDialog.cmnpsoju
    public final VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO imykhjxu() {
        ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList;
        ivramyku ivramykuVar = this.vrmdykex;
        int i = ivramykuVar.ikhwpfjl;
        if (i == -1 || (arrayList = ivramykuVar.rayksgxt) == null) {
            return null;
        }
        return (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) arrayList.get(i);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.irdyhqob;
        ((VoiceRoomGiftBackpackViewModel) viewModelLazy.getValue()).irdyhqob();
        ((VoiceRoomGiftBackpackViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftBackpackFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList) {
                ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList2 = arrayList;
                VoiceRoomGiftBackpackFragment voiceRoomGiftBackpackFragment = this.rayksgxt;
                voiceRoomGiftBackpackFragment.ikhwpfjl = arrayList2;
                if (arrayList2 != null) {
                    for (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO : arrayList2) {
                        if (giftDisplayVO != null) {
                            giftDisplayVO.rmkwqpsb(2);
                        }
                    }
                }
                ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList3 = voiceRoomGiftBackpackFragment.ikhwpfjl;
                if ((arrayList3 == null || arrayList3.size() != 0) && voiceRoomGiftBackpackFragment.ikhwpfjl != null) {
                    voiceRoomGiftBackpackFragment.vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(8);
                } else {
                    voiceRoomGiftBackpackFragment.vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(0);
                }
                ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList4 = voiceRoomGiftBackpackFragment.ikhwpfjl;
                ivramyku ivramykuVar = voiceRoomGiftBackpackFragment.vrmdykex;
                ivramykuVar.rayksgxt = arrayList4;
                ivramykuVar.notifyDataSetChanged();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        ivramyku ivramykuVar = this.vrmdykex;
        super.onDestroyView();
        try {
            vrahqpbl().ameqpsol.setAdapter((RecyclerView.Adapter) null);
            ivramykuVar.vmkneqpo();
            ivramykuVar.rayksgxt = new ArrayList<>();
            ivramykuVar.notifyDataSetChanged();
        } catch (Exception unused) {
        }
        ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList = this.ikhwpfjl;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.ikhwpfjl = null;
        try {
            ((VoiceRoomGiftBackpackViewModel) this.irdyhqob.getValue()).adhwqgfj.rmykpgbt(this);
        } catch (Exception unused2) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        RecyclerView recyclerView = vrahqpbl().ameqpsol;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        ivramyku ivramykuVar = this.vrmdykex;
        recyclerView.setAdapter(ivramykuVar);
        vmkneqpo vmkneqpoVar = new vmkneqpo();
        ivramykuVar.getClass();
        ivramykuVar.adhwqgfj = vmkneqpoVar;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}