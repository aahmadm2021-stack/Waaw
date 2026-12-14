package com.voiceroom.ui.fragment.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel;
import dkwegfbl.vmkneqpo;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.ircdyhwx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGiftWeekFirstPeriodFragment extends BaseFragment<ircdyhwx> {
    public final cmnpsoju ikhwpfjl = new cmnpsoju(this);

    public static final class cmnpsoju implements rayksgxt<VoiceRoomGiftViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomGiftViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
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
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.VoiceRoomGiftWeekFirstPeriodFragment$special$$inlined$voiceRoomActivityViewModels$1$1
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_gift_week_first_period, (ViewGroup) null, false);
        int i = R.id.cl_week_star_first_period_banner;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_week_star_first_period_banner, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.tv_week_star_first_period_text;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_week_star_first_period_text, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.voiceroomImageview;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceroomImageview, constraintLayoutInflate) != null) {
                    return new ircdyhwx(constraintLayoutInflate, constraintLayoutIcdkqoxt, textViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        try {
            ((VoiceRoomGiftViewModel) this.ikhwpfjl.getValue()).cmdkheqj.rmykpgbt(this);
        } catch (Exception unused) {
        }
        try {
            vrahqpbl().cmnpsoju.setOnClickListener((View.OnClickListener) null);
        } catch (Exception unused2) {
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        ((VoiceRoomGiftViewModel) this.ikhwpfjl.getValue()).cmdkheqj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.giftDialog.VoiceRoomGiftWeekFirstPeriodFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO) {
                if (giftDisplayVO != null) {
                    VoiceRoomGiftWeekFirstPeriodFragment voiceRoomGiftWeekFirstPeriodFragment = VoiceRoomGiftWeekFirstPeriodFragment.this;
                    ircdyhwx ircdyhwxVarVrahqpbl = voiceRoomGiftWeekFirstPeriodFragment.vrahqpbl();
                    ircdyhwxVarVrahqpbl.ameqpsol.setText(voiceRoomGiftWeekFirstPeriodFragment.getString(R.string.text_week_star_first_period_desc));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        ircdyhwx ircdyhwxVarVrahqpbl = vrahqpbl();
        ircdyhwxVarVrahqpbl.cmnpsoju.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 4));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}