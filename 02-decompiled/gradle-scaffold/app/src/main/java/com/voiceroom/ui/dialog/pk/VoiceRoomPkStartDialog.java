package com.voiceroom.ui.dialog.pk;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.VoiceRoomPkReadTimeAdapter;
import com.voiceroom.ui.viewmodel.pk.VoiceRoomPkStartViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import rcmqpgjt.radkhqsb;
import rykwsojt.rmysgjbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPkStartDialog extends BaseDialogFragment<rmysgjbx> {
    public radkhqsb rayksgxt;
    public final VoiceRoomPkReadTimeAdapter ivramyku = new VoiceRoomPkReadTimeAdapter();
    public final cmnpsoju adhwqgfj = new cmnpsoju(this);

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomPkStartViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomPkStartViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.pk.VoiceRoomPkStartViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomPkStartViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomPkStartViewModel voiceRoomPkStartViewModel = this.rayksgxt;
            if (voiceRoomPkStartViewModel != null) {
                return voiceRoomPkStartViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomPkStartViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPkStartDialog$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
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

    public final void bindData() {
        ((rmysgjbx) ((BaseDialogFragment) this).mBinding).rayksgxt.setLayoutManager(new GridLayoutManager(getContext(), 3));
        RecyclerView recyclerView = ((rmysgjbx) ((BaseDialogFragment) this).mBinding).rayksgxt;
        VoiceRoomPkReadTimeAdapter voiceRoomPkReadTimeAdapter = this.ivramyku;
        recyclerView.setAdapter(voiceRoomPkReadTimeAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkReadTimeAdapter).irdyhqob = new rayksgxt(this, 1);
        final int i = 1;
        ((rmysgjbx) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.pk.adhwqgfj
            public final /* synthetic */ VoiceRoomPkStartDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        final VoiceRoomPkStartDialog voiceRoomPkStartDialog = this.ivramyku;
                        VoiceRoomPkStartViewModel voiceRoomPkStartViewModel = (VoiceRoomPkStartViewModel) voiceRoomPkStartDialog.adhwqgfj.getValue();
                        radkhqsb radkhqsbVar = voiceRoomPkStartDialog.rayksgxt;
                        voiceRoomPkStartViewModel.cmdkheqj(radkhqsbVar != null ? radkhqsbVar.cmnpsoju() : null, new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPkStartDialog$bindData$4$1
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                                voiceRoomPkStartDialog.dismissAllowingStateLoss();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        ((rmysgjbx) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(6));
        final int i2 = 0;
        ((rmysgjbx) ((BaseDialogFragment) this).mBinding).ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.pk.adhwqgfj
            public final /* synthetic */ VoiceRoomPkStartDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        final VoiceRoomPkStartDialog voiceRoomPkStartDialog = this.ivramyku;
                        VoiceRoomPkStartViewModel voiceRoomPkStartViewModel = (VoiceRoomPkStartViewModel) voiceRoomPkStartDialog.adhwqgfj.getValue();
                        radkhqsb radkhqsbVar = voiceRoomPkStartDialog.rayksgxt;
                        voiceRoomPkStartViewModel.cmdkheqj(radkhqsbVar != null ? radkhqsbVar.cmnpsoju() : null, new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPkStartDialog$bindData$4$1
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                                voiceRoomPkStartDialog.dismissAllowingStateLoss();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        });
                        break;
                    default:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        cmnpsoju cmnpsojuVar = this.adhwqgfj;
        ((VoiceRoomPkStartViewModel) cmnpsojuVar.getValue()).irdyhqob();
        ((VoiceRoomPkStartViewModel) cmnpsojuVar.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends radkhqsb>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPkStartDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends radkhqsb> list) {
                List<? extends radkhqsb> list2 = list;
                if (list2 != null) {
                    boolean zIsEmpty = ((Collection) list2).isEmpty();
                    VoiceRoomPkStartDialog voiceRoomPkStartDialog = VoiceRoomPkStartDialog.this;
                    if (!zIsEmpty) {
                        radkhqsb radkhqsbVar = (radkhqsb) list2.get(0);
                        if (radkhqsbVar != null) {
                            radkhqsbVar.rayksgxt(Boolean.TRUE);
                        }
                        voiceRoomPkStartDialog.rayksgxt = (radkhqsb) list2.get(0);
                    }
                    voiceRoomPkStartDialog.ivramyku.vmnepjlt(list2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_pk_start, (ViewGroup) null, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.ivPkBg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivPkBg, constraintLayoutInflate) != null) {
                i = R.id.iv_voice_room_pk_read_del;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_pk_read_del, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_voice_room_pk_read_more;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_pk_read_more, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.rv_voice_room_pk_read_time;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_pk_read_time, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.tvSetTimeTitle;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvSetTimeTitle, constraintLayoutInflate) != null) {
                                i = R.id.tv_voice_room_pk_read;
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_pk_read, constraintLayoutInflate);
                                if (textViewIcdkqoxt != null) {
                                    return new rmysgjbx(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, recyclerViewIcdkqoxt, textViewIcdkqoxt);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}