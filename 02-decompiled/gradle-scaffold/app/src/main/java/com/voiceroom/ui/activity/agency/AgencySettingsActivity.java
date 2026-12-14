package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.widget.webview.RuleWebView;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.AgencySettingsViewModel;
import dykhpgtu.vdwqojbx;
import java.util.Arrays;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.iramdesf;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencySettingsActivity extends BaseActivity<iramdesf> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public com.example.common.basemvp.dialog.vrmdykex cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public String vrmdykex;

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

    public AgencySettingsActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(AgencySettingsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencySettingsActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencySettingsActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencySettingsActivity$special$$inlined$viewModels$default$3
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

    public final AgencySettingsViewModel dkqsgfxu() {
        return (AgencySettingsViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().irdyhqob = this.vrmdykex;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        RuleWebView ruleWebView = adynwesg().rayksgxt;
        ruleWebView.stopLoading();
        ruleWebView.setWebChromeClient((WebChromeClient) null);
        ruleWebView.loadUrl("about:blank");
        ruleWebView.clearHistory();
        ruleWebView.removeJavascriptInterface("android");
        ruleWebView.removeAllViews();
        ruleWebView.destroy();
        super.onDestroy();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_settings, (ViewGroup) null, false);
        int i = R.id.include_agency_settings_title;
        View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.include_agency_settings_title, linearLayoutInflate);
        if (viewIcdkqoxt != null) {
            vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
            int i2 = R.id.tv_voice_room_agency_settings_exit;
            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_settings_exit, linearLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i2 = R.id.web_rule;
                RuleWebView ruleWebViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.web_rule, linearLayoutInflate);
                if (ruleWebViewIcdkqoxt != null) {
                    return new iramdesf(linearLayoutInflate, vdwqojbxVarVmkneqpo, textViewIcdkqoxt, ruleWebViewIcdkqoxt);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        mdkepoxu(true);
        adynwesg().cmnpsoju.ameqpsol.setText(getString(R.string.voiceroom_text_agency_settings));
        vdwqojbx vdwqojbxVar = adynwesg().cmnpsoju;
        vdwqojbxVar.cmnpsoju.setColorFilter(com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_voice_black, this));
        vdwqojbxVar.ameqpsol.setTextColor(getResources().getColor(R.color.color_voice_333333));
        iramdesf iramdesfVarAdynwesg = adynwesg();
        String string = com.example.module_net.http.vmkneqpo.cmnpsoju;
        if (string == null) {
            String str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
            Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
            if (context == null) {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                throw null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
            string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
            if (string == null) {
                string = str;
            }
            com.example.module_net.http.vmkneqpo.cmnpsoju = string;
        }
        iramdesfVarAdynwesg.rayksgxt.loadUrl(string.concat("rules/leave-agency.html"));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().cmnpsoju.cmnpsoju.setOnClickListener(new irdyhqob(this, 0));
        iramdesf iramdesfVarAdynwesg = adynwesg();
        iramdesfVarAdynwesg.ameqpsol.setOnClickListener(new irdyhqob(this, 1));
        AgencySettingsViewModel agencySettingsViewModelDkqsgfxu = dkqsgfxu();
        agencySettingsViewModelDkqsgfxu.ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencySettingsActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        AgencySettingsViewModel agencySettingsViewModelDkqsgfxu2 = dkqsgfxu();
        agencySettingsViewModelDkqsgfxu2.adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencySettingsActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2 != null) {
                    boolean zBooleanValue = bool2.booleanValue();
                    AgencySettingsActivity agencySettingsActivity = this.rayksgxt;
                    if (zBooleanValue) {
                        if (agencySettingsActivity.cmdkheqj == null) {
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(agencySettingsActivity, -1);
                            agencySettingsActivity.cmdkheqj = vrmdykexVar;
                            vrmdykexVar.irdyhqob(agencySettingsActivity.getString(R.string.voiceroom_text_exit_agency));
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = agencySettingsActivity.cmdkheqj;
                            if (vrmdykexVar2 != null) {
                                vrmdykexVar2.adhwqgfj(agencySettingsActivity.getString(R.string.voiceroom_text_exit_agency_tip));
                            }
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar3 = agencySettingsActivity.cmdkheqj;
                            if (vrmdykexVar3 != null) {
                                vrmdykexVar3.ikhwpfjl(agencySettingsActivity.getString(R.string.voiceroom_text_not_yet));
                            }
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar4 = agencySettingsActivity.cmdkheqj;
                            if (vrmdykexVar4 != null) {
                                vrmdykexVar4.irdyhqob = new cmdkheqj(agencySettingsActivity);
                            }
                        }
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar5 = agencySettingsActivity.cmdkheqj;
                        if (vrmdykexVar5 != null) {
                            vrmdykexVar5.show();
                        }
                    } else {
                        FragmentManager supportFragmentManager = agencySettingsActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_voiceroom/dialog/agency_leave_notice");
                        if (!supportFragmentManager.imykhjxu() && (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded())) {
                            Object objIrdyhqob = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_voiceroom/dialog/agency_leave_notice");
                            DialogFragment dialogFragment = objIrdyhqob instanceof DialogFragment ? (DialogFragment) objIrdyhqob : null;
                            if (dialogFragment != null) {
                                dialogFragment.show(supportFragmentManager, "/module_voiceroom/dialog/agency_leave_notice");
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        AgencySettingsViewModel agencySettingsViewModelDkqsgfxu3 = dkqsgfxu();
        agencySettingsViewModelDkqsgfxu3.vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencySettingsActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    this.rayksgxt.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}