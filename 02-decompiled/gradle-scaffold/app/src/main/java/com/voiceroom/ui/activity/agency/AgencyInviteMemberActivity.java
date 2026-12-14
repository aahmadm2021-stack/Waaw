package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.dialog.agency.AgencySendInviteDialog;
import com.voiceroom.ui.viewmodel.SearchVoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyMemberInviteViewModel;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.cmywepol;
import rcmqpgjt.imynwpfb;
import rykwsojt.ivhgbltu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyInviteMemberActivity extends BaseActivity<ivhgbltu> {
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public AgencyInviteMemberActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(AgencyMemberInviteViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$special$$inlined$viewModels$default$3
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
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(SearchVoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$special$$inlined$viewModels$default$6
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

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((AgencyMemberInviteViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                AgencyInviteMemberActivity agencyInviteMemberActivity = this.rayksgxt;
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(agencyInviteMemberActivity, 1);
                vrmdykexVar.ivramyku();
                vrmdykexVar.adhwqgfj(agencyInviteMemberActivity.getString(R.string.voiceroom_text_invite_success));
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.irdyhqob = new ameqpsol();
                vrmdykexVar.show();
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ((AgencyMemberInviteViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<imynwpfb, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this.rayksgxt, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_invite_member, (ViewGroup) null, false);
        int i = R.id.search;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.search, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.titleBar;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.uid, constraintLayoutInflate);
                if (editTextIcdkqoxt != null) {
                    return new ivhgbltu(constraintLayoutInflate, textViewIcdkqoxt, cmnpsojuVarVmkneqpo, editTextIcdkqoxt);
                }
                i = R.id.uid;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        akeqsjxt.cmnpsoju cmnpsojuVar = adynwesg().ameqpsol;
        cmnpsojuVar.cmnpsoju.setText(getString(R.string.voiceroom_text_invite));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(cmnpsojuVar.adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$initView$1$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                AgencyInviteMemberActivity agencyInviteMemberActivity = this.rayksgxt;
                String string = agencyInviteMemberActivity.adynwesg().rayksgxt.getText().toString();
                if (string.length() != 0) {
                    ((SearchVoiceRoomViewModel) agencyInviteMemberActivity.irdyhqob.getValue()).adhwqgfj(string);
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
        ((SearchVoiceRoomViewModel) this.irdyhqob.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends cmywepol>, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(List<? extends cmywepol> list) {
                cmywepol cmywepolVar;
                List<? extends cmywepol> list2 = list;
                if (list2 != null && (cmywepolVar = (cmywepol) kotlin.collections.neqsfblt.rmkwqpsb(list2)) != null) {
                    AgencySendInviteDialog agencySendInviteDialog = new AgencySendInviteDialog();
                    final AgencyInviteMemberActivity agencyInviteMemberActivity = this.rayksgxt;
                    FragmentManager supportFragmentManager = agencyInviteMemberActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                    agencySendInviteDialog.vrahqpbl(supportFragmentManager, cmywepolVar, new irckwqgf.rmykpgbt<String, cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyInviteMemberActivity$initListener$2$1$1
                        {
                            super(1);
                        }

                        @Override // irckwqgf.rmykpgbt
                        public final cdhnwfbx invoke(String str) {
                            String it = str;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                            ((AgencyMemberInviteViewModel) agencyInviteMemberActivity.vrmdykex.getValue()).ivramyku(it);
                            return cdhnwfbx.vmkneqpo;
                        }
                    });
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }
}