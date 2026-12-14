package com.voiceroom.ui.dialog.pk;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.racdwgtu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPkReadDialog extends BaseDialogFragment<racdwgtu> {
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPkReadDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPkReadDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public SeatsType rayksgxt;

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
        ((racdwgtu) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(5));
        final int i = 0;
        ((racdwgtu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.pk.ivramyku
            public final /* synthetic */ VoiceRoomPkReadDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        VoiceRoomPkReadDialog voiceRoomPkReadDialog = this.ivramyku;
                        ((VoiceRoomViewModel) voiceRoomPkReadDialog.ivramyku.getValue()).cmdkheqj("OPEN");
                        voiceRoomPkReadDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((racdwgtu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.pk.ivramyku
            public final /* synthetic */ VoiceRoomPkReadDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        VoiceRoomPkReadDialog voiceRoomPkReadDialog = this.ivramyku;
                        ((VoiceRoomViewModel) voiceRoomPkReadDialog.ivramyku.getValue()).cmdkheqj("OPEN");
                        voiceRoomPkReadDialog.dismissAllowingStateLoss();
                        break;
                }
            }
        });
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_locale_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        NestedScrollView nestedScrollViewInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_pk_read, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, nestedScrollViewInflate) != null) {
            i = R.id.ivPkBg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivPkBg, nestedScrollViewInflate) != null) {
                i = R.id.ivVoiceRoomPkReadDel;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceRoomPkReadDel, nestedScrollViewInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.iv_voice_room_pk_read_more;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_pk_read_more, nestedScrollViewInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.tvPkTitle;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvPkTitle, nestedScrollViewInflate) != null) {
                            i = R.id.tvVoiceRoomPkRead;
                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomPkRead, nestedScrollViewInflate);
                            if (textViewIcdkqoxt2 != null) {
                                return new racdwgtu(nestedScrollViewInflate, textViewIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(nestedScrollViewInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((VoiceRoomViewModel) this.ivramyku.getValue()).vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPkReadDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r3) {
                SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                String strIvramyku = r3.ivramyku();
                if (strIvramyku == null) {
                    strIvramyku = "";
                }
                vmkneqpoVar.getClass();
                SeatsType seatsTypeVmkneqpo = SeatsType.vmkneqpo.vmkneqpo(strIvramyku);
                if (seatsTypeVmkneqpo != null) {
                    VoiceRoomPkReadDialog voiceRoomPkReadDialog = VoiceRoomPkReadDialog.this;
                    SeatsType seatsType = voiceRoomPkReadDialog.rayksgxt;
                    if (seatsType == null) {
                        voiceRoomPkReadDialog.rayksgxt = seatsTypeVmkneqpo;
                    } else if (seatsType != seatsTypeVmkneqpo) {
                        voiceRoomPkReadDialog.dismissAllowingStateLoss();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}