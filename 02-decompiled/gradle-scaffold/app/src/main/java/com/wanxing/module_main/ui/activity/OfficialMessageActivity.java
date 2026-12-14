package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.http.RetrofitManager2;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.ui.adapter.OfficialMessageAdapter;
import com.wanxing.module_main.viewModel.OfficialMessageViewModel;
import java.util.Collection;
import java.util.List;
import rcmqpgjt.rdwepgjb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class OfficialMessageActivity extends BaseActivity<vradygfx.ameqpsol> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public final kotlin.rayksgxt cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<OfficialMessageAdapter>() { // from class: com.wanxing.module_main.ui.activity.OfficialMessageActivity$officialMessageAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final OfficialMessageAdapter invoke() {
            return new OfficialMessageAdapter();
        }
    });
    public int irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public OfficialMessageActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(OfficialMessageViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.OfficialMessageActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.OfficialMessageActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.OfficialMessageActivity$special$$inlined$viewModels$default$3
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

    public final OfficialMessageAdapter dkqsgfxu() {
        return (OfficialMessageAdapter) this.cmdkheqj.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((OfficialMessageViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rdwepgjb, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.OfficialMessageActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rdwepgjb rdwepgjbVar) {
                Collection collection;
                rdwepgjb rdwepgjbVar2 = rdwepgjbVar;
                OfficialMessageActivity officialMessageActivity = this.rayksgxt;
                officialMessageActivity.adynwesg().ameqpsol.ihpsofjb(true);
                List listCmnpsoju = rdwepgjbVar2 != null ? rdwepgjbVar2.cmnpsoju() : null;
                if (officialMessageActivity.irdyhqob == 0) {
                    officialMessageActivity.dkqsgfxu().vmnepjlt(listCmnpsoju);
                } else {
                    Collection collection2 = (Collection) listCmnpsoju;
                    if (collection2 != null && !collection2.isEmpty()) {
                        officialMessageActivity.dkqsgfxu().ameqpsol(collection2);
                    }
                }
                String strVmkneqpo = rdwepgjbVar2 != null ? rdwepgjbVar2.vmkneqpo() : null;
                kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "NO") || (collection = (Collection) listCmnpsoju) == null || collection.isEmpty()) {
                    officialMessageActivity.dkqsgfxu().ircmdwst(true);
                } else {
                    officialMessageActivity.dkqsgfxu().rachnptu();
                }
                if (((com.chad.library.adapter.base.vmkneqpo) officialMessageActivity.dkqsgfxu()).myweqsfj == null) {
                    officialMessageActivity.dkqsgfxu().rweobxtu(officialMessageActivity.adynwesg().cmnpsoju, R.layout.view_empty);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.chat_activity_official_message, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.imgEmpty;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgEmpty, constraintLayoutInflate) != null) {
                i = R.id.include_empty;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_empty, constraintLayoutInflate) != null) {
                    i = R.id.rv_official_message;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_official_message, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.srl_official_message;
                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_official_message, constraintLayoutInflate);
                        if (smartRefreshLayoutIcdkqoxt != null) {
                            i = R.id.tb;
                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tb, constraintLayoutInflate);
                            if (viewIcdkqoxt != null) {
                                return new vradygfx.ameqpsol(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, akeqsjxt.ameqpsol.vmkneqpo(viewIcdkqoxt));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        adynwesg().rayksgxt.rayksgxt.setText(getText(R.string.chat_notification_official_message));
        RecyclerView recyclerView = adynwesg().cmnpsoju;
        recyclerView.setLayoutManager(new LinearLayoutManager(com.example.common.view.videoPhotoView.vmkneqpo.vmkneqpo(recyclerView.getContext())));
        recyclerView.setAdapter(dkqsgfxu());
        SimpleItemAnimator itemAnimator = recyclerView.getItemAnimator();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        itemAnimator.setSupportsChangeAnimations(false);
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().mdkepoxu("tab4"), null, null, null, false, null, 63), ((OfficialMessageViewModel) this.vrmdykex.getValue()).rayksgxt);
        adynwesg().ameqpsol.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().rayksgxt.ameqpsol.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 15));
        adynwesg().ameqpsol.idwesgbx = new rcmdsgjl(this);
        dkqsgfxu().iramdesf(new rcmdsgjl(this), adynwesg().cmnpsoju);
        ((com.chad.library.adapter.base.vmkneqpo) dkqsgfxu()).irdyhqob = new rcmdsgjl(this);
    }
}