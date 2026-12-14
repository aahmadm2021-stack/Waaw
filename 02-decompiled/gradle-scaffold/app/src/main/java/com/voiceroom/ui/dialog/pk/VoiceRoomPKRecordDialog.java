package com.voiceroom.ui.dialog.pk;

import com.bufallobill.pikatburungributmerdu.R;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.iramdesf;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.ui.adapter.VoiceRoomPkRecordAdapter;
import com.voiceroom.ui.viewmodel.pk.VoiceRoomPKRecordViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.acmdqlxu;
import rcmqpgjt.dnwesjlx;
import rykwsojt.iraweftu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPKRecordDialog extends BaseDialogFragment<iraweftu> {
    public static final /* synthetic */ int vrmdykex = 0;
    public final ViewModelLazy adhwqgfj;
    public final kotlin.rayksgxt ikhwpfjl;
    public String rayksgxt = "";
    public final VoiceRoomPkRecordAdapter ivramyku = new VoiceRoomPkRecordAdapter();

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public ameqpsol(rmykpgbt rmykpgbtVar) {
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

    public final class cmnpsoju implements ivyqsobu.cmnpsoju {
        public cmnpsoju(VoiceRoomPKRecordDialog voiceRoomPKRecordDialog) {
        }

        public final Animator[] vmkneqpo(View view) {
            cdhnwfbx.adhwqgfj(view, "view");
            Animator animatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.ALPHA, new float[]{0.0f, 1.0f}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{iramdesf.vmkneqpo(16), 0.0f})});
            cdhnwfbx.ivramyku(animatorOfPropertyValuesHolder, "ofPropertyValuesHolder(\n…(), 0f)\n                )");
            return new Animator[]{animatorOfPropertyValuesHolder};
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public VoiceRoomPKRecordDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKRecordDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomPKRecordViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKRecordDialog$special$$inlined$viewModels$default$2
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
        this.ikhwpfjl = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<LinearLayoutManager>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKRecordDialog$mLayoutManager$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final LinearLayoutManager invoke() {
                return new LinearLayoutManager(this.rayksgxt.requireContext());
            }
        });
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ViewModelLazy viewModelLazy = this.adhwqgfj;
        VoiceRoomPKRecordViewModel voiceRoomPKRecordViewModel = (VoiceRoomPKRecordViewModel) viewModelLazy.getValue();
        String str = this.rayksgxt;
        if (str == null) {
            str = "";
        }
        voiceRoomPKRecordViewModel.ikhwpfjl = str;
        ((VoiceRoomPKRecordViewModel) viewModelLazy.getValue()).ivramyku(0);
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_pk_record, viewGroup, false);
        int i = R.id.ivBg;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivBg, constraintLayoutInflate) != null) {
            i = R.id.rvReadList;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvReadList, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.srlPkList;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srlPkList, constraintLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    i = R.id.textBaseline;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.textBaseline, constraintLayoutInflate) != null) {
                        return new iraweftu(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        RecyclerView recyclerView = ((iraweftu) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        recyclerView.setLayoutManager((LinearLayoutManager) this.ikhwpfjl.getValue());
        recyclerView.setAdapter(this.ivramyku);
        SmartRefreshLayout smartRefreshLayout = ((iraweftu) ((BaseDialogFragment) this).mBinding).ameqpsol;
        smartRefreshLayout.idwesgbx = new com.voiceroom.ui.dialog.pk.ameqpsol(this);
        smartRefreshLayout.rmkwqpsb(new com.voiceroom.ui.dialog.pk.ameqpsol(this));
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((VoiceRoomPKRecordViewModel) this.adhwqgfj.getValue()).ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<dnwesjlx<acmdqlxu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKRecordDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<acmdqlxu> dnwesjlxVar) {
                dnwesjlx<acmdqlxu> dnwesjlxVar2 = dnwesjlxVar;
                VoiceRoomPKRecordDialog voiceRoomPKRecordDialog = VoiceRoomPKRecordDialog.this;
                ((iraweftu) ((BaseDialogFragment) voiceRoomPKRecordDialog).mBinding).ameqpsol.ihpsofjb(true);
                ((iraweftu) ((BaseDialogFragment) voiceRoomPKRecordDialog).mBinding).ameqpsol.irdyhqob();
                if (dnwesjlxVar2 != null) {
                    boolean z = dnwesjlxVar2.ameqpsol;
                    VoiceRoomPkRecordAdapter voiceRoomPkRecordAdapter = voiceRoomPKRecordDialog.ivramyku;
                    if (z) {
                        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkRecordAdapter).ihpsofjb = false;
                        voiceRoomPkRecordAdapter.vmnepjlt(dnwesjlxVar2.cmnpsoju);
                    } else {
                        if (!dnwesjlxVar2.cmnpsoju.isEmpty()) {
                            cmnpsoju cmnpsojuVar = new cmnpsoju(voiceRoomPKRecordDialog);
                            ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkRecordAdapter).ihpsofjb = true;
                            ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkRecordAdapter).rachnptu = cmnpsojuVar;
                            ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkRecordAdapter).rmykpgbt = false;
                            ((com.chad.library.adapter.base.vmkneqpo) voiceRoomPkRecordAdapter).vryhnwqf = 300;
                        }
                        voiceRoomPkRecordAdapter.ameqpsol(dnwesjlxVar2.cmnpsoju);
                    }
                    ((iraweftu) ((BaseDialogFragment) voiceRoomPKRecordDialog).mBinding).ameqpsol.myweqsfj(dnwesjlxVar2.rayksgxt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}