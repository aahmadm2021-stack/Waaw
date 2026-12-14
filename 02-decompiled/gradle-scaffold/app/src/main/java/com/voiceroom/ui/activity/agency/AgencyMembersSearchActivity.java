package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.adapter.agency.AgencyMemberSearchAdapter;
import com.voiceroom.ui.viewmodel.agency.AgencyMembersViewModel;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.rykwepso;
import rykwsojt.rweobxtu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyMembersSearchActivity extends BaseActivity<rweobxtu> {
    public static final /* synthetic */ int ihpsofjb = 0;
    public final ViewModelLazy vrmdykex;
    public final kotlin.rayksgxt irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyMemberSearchAdapter>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity$mAdapter$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final AgencyMemberSearchAdapter invoke() {
            AgencyMemberSearchAdapter agencyMemberSearchAdapter = new AgencyMemberSearchAdapter();
            agencyMemberSearchAdapter.rweobxtu(this.rayksgxt.adynwesg().rayksgxt, R.layout.voiceroom_base_empty_view);
            return agencyMemberSearchAdapter;
        }
    });
    public String cmdkheqj = "";
    public String rmdnweqx = "";
    public String rmykpgbt = "";

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public AgencyMembersSearchActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyMembersViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity$special$$inlined$viewModels$default$3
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

    public final AgencyMemberSearchAdapter dkqsgfxu() {
        return (AgencyMemberSearchAdapter) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((AgencyMembersViewModel) this.vrmdykex.getValue()).ihpsofjb.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rykwepso, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rykwepso rykwepsoVar) {
                rykwepso rykwepsoVar2 = rykwepsoVar;
                int i = AgencyMembersSearchActivity.ihpsofjb;
                AgencyMembersSearchActivity agencyMembersSearchActivity = this.rayksgxt;
                ((com.chad.library.adapter.base.vmkneqpo) agencyMembersSearchActivity.dkqsgfxu()).neqsfblt.clear();
                if (rykwepsoVar2 != null) {
                    ((com.chad.library.adapter.base.vmkneqpo) agencyMembersSearchActivity.dkqsgfxu()).neqsfblt.add(rykwepsoVar2);
                } else {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(agencyMembersSearchActivity.getString(R.string.voiceroom_text_no_data));
                }
                agencyMembersSearchActivity.dkqsgfxu().notifyDataSetChanged();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void ircdkpjt() {
        String string = adynwesg().cmnpsoju.getText().toString();
        this.rmykpgbt = string;
        if (string == null || string.length() == 0) {
            return;
        }
        ((AgencyMembersViewModel) this.vrmdykex.getValue()).irdyhqob(this.cmdkheqj, this.rmykpgbt);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_member_search, (ViewGroup) null, false);
        int i = R.id.edt_search;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edt_search, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.iv_back;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.mRecyclerView;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mRecyclerView, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.sbv_title_bar;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate) != null) {
                        i = R.id.tv_search;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_search, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            return new rweobxtu(constraintLayoutInflate, editTextIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        String stringExtra = getIntent().getStringExtra("guildId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.cmdkheqj = stringExtra;
        Intent intent = getIntent();
        String stringExtra2 = intent != null ? intent.getStringExtra("role") : null;
        this.rmdnweqx = stringExtra2 != null ? stringExtra2 : "";
        rweobxtu rweobxtuVarAdynwesg = adynwesg();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView = rweobxtuVarAdynwesg.rayksgxt;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(dkqsgfxu());
        AgencyMemberSearchAdapter agencyMemberSearchAdapterDkqsgfxu = dkqsgfxu();
        String str = this.rmdnweqx;
        agencyMemberSearchAdapterDkqsgfxu.getClass();
        cdhnwfbx.adhwqgfj(str, "<set-?>");
        agencyMemberSearchAdapterDkqsgfxu.iramdesf = str;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMembersSearchActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = AgencyMembersSearchActivity.ihpsofjb;
                this.rayksgxt.ircdkpjt();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        rweobxtu rweobxtuVarAdynwesg = adynwesg();
        rweobxtuVarAdynwesg.cmnpsoju.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.voiceroom.ui.activity.agency.ikhwpfjl
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                int i2 = AgencyMembersSearchActivity.ihpsofjb;
                AgencyMembersSearchActivity this$0 = this.rayksgxt;
                cdhnwfbx.adhwqgfj(this$0, "this$0");
                if (i != 3) {
                    return false;
                }
                this$0.ircdkpjt();
                return false;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) dkqsgfxu()).irdyhqob = new rayksgxt(this, 1);
    }
}