package com.voiceroom.ui.fragment.voiceRoomGiftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.lifecycle.rweobxtu;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.voiceroomGift.ivramyku;
import com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel;
import dkwegfbl.vmkneqpo;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.vcykeqfx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGiftFragment extends BaseFragment<vcykeqfx> implements com.voiceroom.ui.dialog.giftDialog.cmnpsoju {
    public ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> ikhwpfjl;
    public final ivramyku vrmdykex = new ivramyku();
    public final ameqpsol irdyhqob = new ameqpsol(this);
    public final rweobxtu<Boolean> cmdkheqj = new rweobxtu<>(Boolean.FALSE);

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
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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
            String strRcmdsgjl;
            VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
            VoiceRoomGiftFragment voiceRoomGiftFragment = VoiceRoomGiftFragment.this;
            ameqpsol ameqpsolVar = voiceRoomGiftFragment.irdyhqob;
            if (giftDisplayVO == null || giftDisplayVO.ihpsofjb() != 1) {
                ivramyku ivramykuVar = voiceRoomGiftFragment.vrmdykex;
                ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList = ivramykuVar.rayksgxt;
                ivramykuVar.cmnpsoju(arrayList != null ? arrayList.indexOf(giftDisplayVO) : 0);
                ((VoiceRoomGiftViewModel) ameqpsolVar.getValue()).cmdkheqj.ihpsofjb(giftDisplayVO);
                if (giftDisplayVO != null) {
                    VoiceRoomGiftDialog parentFragment = voiceRoomGiftFragment.getParentFragment();
                    VoiceRoomGiftDialog voiceRoomGiftDialog = parentFragment instanceof VoiceRoomGiftDialog ? parentFragment : null;
                    if (voiceRoomGiftDialog != null) {
                        voiceRoomGiftDialog.vakesoft(giftDisplayVO);
                        return;
                    }
                    return;
                }
                return;
            }
            SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
            VoiceRoomService.cmnpsoju cmnpsojuVar = ((VoiceRoomGiftViewModel) ameqpsolVar.getValue()).ivramyku;
            if (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) == null || (strRcmdsgjl = voiceRoomInfoBeanAmeqpsol.rcmdsgjl()) == null) {
                strRcmdsgjl = "";
            }
            vmkneqpoVar.getClass();
            if (SeatsType.vmkneqpo.rayksgxt(strRcmdsgjl)) {
                ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.voiceroom_text_can_not_send_luck_bag));
                return;
            }
            FragmentManager supportFragmentManager = voiceRoomGiftFragment.requireActivity().getSupportFragmentManager();
            cdhnwfbx.ivramyku(supportFragmentManager, "requireActivity().supportFragmentManager");
            ((DialogFragment) vrmdykex.ikhwpfjl("/module_voiceroom/dialog/send_lucky_bag", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "SendLuckyBagDialog");
            ((VoiceRoomGiftViewModel) ameqpsolVar.getValue()).rmdnweqx.ihpsofjb(Boolean.TRUE);
        }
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

    public final void ircdkpjt(final ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList) {
        this.ikhwpfjl = arrayList;
        ivramyku ivramykuVar = this.vrmdykex;
        ivramykuVar.rayksgxt = arrayList;
        ivramykuVar.notifyDataSetChanged();
        this.cmdkheqj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftFragment$setNewData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    boolean zIsEmpty = arrayList.isEmpty();
                    VoiceRoomGiftFragment voiceRoomGiftFragment = this;
                    if (zIsEmpty) {
                        voiceRoomGiftFragment.vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(0);
                    } else {
                        voiceRoomGiftFragment.vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(8);
                    }
                }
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
        this.cmdkheqj.rmykpgbt(this);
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
        ivramykuVar.rayksgxt = this.ikhwpfjl;
        ivramykuVar.notifyDataSetChanged();
        ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList = this.ikhwpfjl;
        if ((arrayList == null || !arrayList.isEmpty()) && this.ikhwpfjl != null) {
            vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(8);
        } else {
            vrahqpbl().cmnpsoju.cmnpsoju.setVisibility(0);
        }
        this.cmdkheqj.ihpsofjb(Boolean.TRUE);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}