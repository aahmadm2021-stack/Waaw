package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.iramdesf;
import com.net.retrofit.bean.RoomBackgroundItemBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.VoiceRoomBackgroundAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomBackgroundViewModel;
import dykhpgtu.acmynblt;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.rakeqpfl;
import rykwsojt.vayhefxu;
import rykwsojt.vhneqgbt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomBackgroundActivity extends BaseActivity<vhneqgbt> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public final VoiceRoomBackgroundAdapter cmdkheqj = new VoiceRoomBackgroundAdapter();
    public int irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class VoiceRoomBackgroundPreviewDialog extends BaseDialogFragment<vayhefxu> {
        public final io.reactivex.disposables.vmkneqpo rayksgxt = new io.reactivex.disposables.vmkneqpo();
        public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomBackgroundViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomBackgroundActivity$VoiceRoomBackgroundPreviewDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomBackgroundActivity$VoiceRoomBackgroundPreviewDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });

        public final void bindData() {
            Bundle arguments = getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("roomBackgroundItemBean") : null;
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(serializable, "null cannot be cast to non-null type com.net.retrofit.bean.RoomBackgroundItemBean");
            RoomBackgroundItemBean roomBackgroundItemBean = (RoomBackgroundItemBean) serializable;
            String strAmeqpsol = roomBackgroundItemBean.ameqpsol();
            if (kotlin.text.rachnptu.rmdnweqx(roomBackgroundItemBean.ivramyku(), "PAG", false)) {
                com.example.common.utils.myweqsfj.ivramyku(((vayhefxu) ((BaseDialogFragment) this).mBinding).cmnpsoju, R.mipmap.voiceroom_bg_room_background_normber, 8.0f);
            } else {
                com.example.common.utils.myweqsfj.vrdkhpbx(((vayhefxu) ((BaseDialogFragment) this).mBinding).cmnpsoju, strAmeqpsol, 8.0f, iramdesf.vmkneqpo(160), iramdesf.vmkneqpo(213), 48);
            }
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean.rayksgxt(), "YES")) {
                ((vayhefxu) ((BaseDialogFragment) this).mBinding).ameqpsol.setEnabled(false);
                ((vayhefxu) ((BaseDialogFragment) this).mBinding).ameqpsol.setText(R.string.voiceroom_text_used);
            } else {
                ((vayhefxu) ((BaseDialogFragment) this).mBinding).ameqpsol.setEnabled(true);
                ((vayhefxu) ((BaseDialogFragment) this).mBinding).ameqpsol.setText(R.string.voiceroom_text_background_confirm);
            }
            ((vayhefxu) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new amdnobxt.rayksgxt(11, roomBackgroundItemBean, this));
        }

        public final int getGravity() {
            return 17;
        }

        public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_background_preview, viewGroup, false);
            int i = R.id.voice_room_iv_dialog_background_preview;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_background_preview, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.voice_room_tv_dialog_background_preview_name;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_background_preview_name, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    return new vayhefxu(constraintLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
        }

        public final void onDestroyView() {
            super.onDestroyView();
            this.rayksgxt.dispose();
        }

        public final void vrahqpbl(FragmentManager fragmentManager) {
            super.show(fragmentManager, VoiceRoomBackgroundPreviewDialog.class.getSimpleName());
        }
    }

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public VoiceRoomBackgroundActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomBackgroundViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomBackgroundActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomBackgroundActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomBackgroundActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public final VoiceRoomBackgroundViewModel dkqsgfxu() {
        return (VoiceRoomBackgroundViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_room_background, (ViewGroup) null, false);
        int i = R.id.voice_room_ic_room_background;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ic_room_background, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            acmynblt acmynbltVarVmkneqpo = acmynblt.vmkneqpo(viewIcdkqoxt);
            int i2 = R.id.voice_room_rv_room_background;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rv_room_background, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i2 = R.id.voice_room_sl_room_background;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_sl_room_background, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    return new vhneqgbt(constraintLayoutInflate, acmynbltVarVmkneqpo, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        String stringExtra = getIntent().getStringExtra("roomId");
        if (stringExtra == null) {
            finish();
            return;
        }
        dkqsgfxu().ivramyku = stringExtra;
        adynwesg().cmnpsoju.rayksgxt.setText(R.string.voiceroom_text_background_title);
        vhneqgbt vhneqgbtVarAdynwesg = adynwesg();
        vhneqgbtVarAdynwesg.ameqpsol.setLayoutManager(new GridLayoutManager(this, 3));
        RecyclerView recyclerView = adynwesg().ameqpsol;
        VoiceRoomBackgroundAdapter voiceRoomBackgroundAdapter = this.cmdkheqj;
        recyclerView.setAdapter(voiceRoomBackgroundAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomBackgroundAdapter).irdyhqob = new rcmdsgjl(this);
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomBackgroundAdapter).rmdnweqx = new rcmdsgjl(this);
        voiceRoomBackgroundAdapter.iramdesf(new rcmdsgjl(this), adynwesg().ameqpsol);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        dkqsgfxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rakeqpfl, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomBackgroundActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rakeqpfl rakeqpflVar) {
                rakeqpfl rakeqpflVar2 = rakeqpflVar;
                VoiceRoomBackgroundActivity voiceRoomBackgroundActivity = this.rayksgxt;
                voiceRoomBackgroundActivity.adynwesg().rayksgxt.ihpsofjb(true);
                VoiceRoomBackgroundAdapter voiceRoomBackgroundAdapter = voiceRoomBackgroundActivity.cmdkheqj;
                if (rakeqpflVar2 == null) {
                    voiceRoomBackgroundAdapter.rcmdsgjl();
                } else {
                    if (voiceRoomBackgroundActivity.irdyhqob == 0) {
                        List listCmnpsoju = rakeqpflVar2.cmnpsoju();
                        if (listCmnpsoju == null || listCmnpsoju.size() != 0) {
                            voiceRoomBackgroundAdapter.vmnepjlt(rakeqpflVar2.cmnpsoju());
                        } else {
                            ((com.chad.library.adapter.base.vmkneqpo) voiceRoomBackgroundAdapter).neqsfblt.size();
                        }
                    } else {
                        Collection collectionCmnpsoju = rakeqpflVar2.cmnpsoju();
                        if (collectionCmnpsoju != null) {
                            voiceRoomBackgroundAdapter.ameqpsol(collectionCmnpsoju);
                        }
                    }
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(rakeqpflVar2.vmkneqpo(), Boolean.TRUE)) {
                        voiceRoomBackgroundAdapter.rachnptu();
                    } else {
                        voiceRoomBackgroundAdapter.ircmdwst(true);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        adynwesg().rayksgxt.idwesgbx = new rcmdsgjl(this);
        dkqsgfxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomBackgroundActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                VoiceRoomBackgroundActivity voiceRoomBackgroundActivity = this.rayksgxt;
                Iterable<RoomBackgroundItemBean> iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomBackgroundActivity.cmdkheqj).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomBackgroundAdapter.data");
                for (RoomBackgroundItemBean roomBackgroundItemBean : iterable) {
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean.getId(), str2)) {
                        roomBackgroundItemBean.rmdnweqx("YES");
                    } else {
                        roomBackgroundItemBean.rmdnweqx("NO");
                    }
                }
                voiceRoomBackgroundActivity.cmdkheqj.notifyDataSetChanged();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}