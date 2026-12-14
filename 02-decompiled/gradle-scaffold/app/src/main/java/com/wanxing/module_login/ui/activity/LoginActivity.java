package com.wanxing.module_login.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ivmyhnfx;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.android.arouter.facade.Postcard;
import com.check.log.SniffingLog;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.domain.SwitchDomainAssign;
import com.example.common.utils.domain.SwitchDomainAuto;
import com.example.common.utils.domain.SwitchDomainUtil;
import com.example.common.utils.ivknsgbu;
import com.example.common.utils.rcwepsjb;
import com.example.common.view.web.WebActivity;
import com.example.common.widget.vap.VapAnimView;
import com.example.module_net.http.RetrofitManager;
import com.example.module_net.response.UserBean;
import com.facebook.internal.CallbackManagerImpl;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.auth.AuthService;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.event.model.NimOnlineStateEvent;
import com.wanxing.module_login.present.LoginPresent;
import iamdkhob.cdhnwfbx;
import iamdkhob.ihpsofjb;
import iamdkhob.irneqjbt;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.iramdesf;
import org.greenrobot.eventbus.ThreadMode;

public final class LoginActivity extends BaseUIActivity<LoginPresent, iacyqpot.adhwqgfj> implements mnwgfjbu.vmkneqpo {
    public static final /* synthetic */ int rcmdsgjl = 0;
    public cdhnwfbx cdhnwfbx;
    public int rachnptu;
    public CallbackManagerImpl vrdkhpbx;
    public final String ihpsofjb = "login_start_waaw.mp4";
    public final int vryhnwqf = NimOnlineStateEvent.MODIFY_EVENT_CONFIG;
    public final int ircmdwst = 3;

    public static final class vmkneqpo implements RequestCallback<LoginInfo> {
        public final /* synthetic */ cdhnwfbx ivramyku;

        public vmkneqpo(cdhnwfbx cdhnwfbxVar) {
            this.ivramyku = cdhnwfbxVar;
        }

        @Override // com.netease.nimlib.sdk.RequestCallback
        public final void onException(Throwable th) {
            LoginActivity loginActivity = LoginActivity.this;
            int i = loginActivity.rachnptu;
            if (i < loginActivity.ircmdwst) {
                loginActivity.rachnptu = i + 1;
                loginActivity.ircdkpjt(this.ivramyku);
            } else {
                loginActivity.rmykpgbt(false);
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_login_fail);
            }
        }

        @Override // com.netease.nimlib.sdk.RequestCallback
        public final void onFailed(int i) {
            LoginActivity loginActivity = LoginActivity.this;
            int i2 = loginActivity.rachnptu;
            if (i2 < loginActivity.ircmdwst) {
                loginActivity.rachnptu = i2 + 1;
                loginActivity.ircdkpjt(this.ivramyku);
                return;
            }
            loginActivity.rmykpgbt(false);
            mdhnqpfx.ikhwpfjl.cmnpsoju(loginActivity.getString(R.string.text_login_fail) + ":" + i);
        }

        @Override // com.netease.nimlib.sdk.RequestCallback
        public final void onSuccess(LoginInfo loginInfo) {
            LoginActivity loginActivity = LoginActivity.this;
            loginActivity.rmykpgbt(false);
            LoginActivity.vayhefxu(this.ivramyku);
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/main").navigation();
            loginActivity.finish();
        }
    }

    public static void vayhefxu(cdhnwfbx cdhnwfbxVar) {
        String str = RetrofitManager.vmkneqpo;
        String strAmeqpsol = cdhnwfbxVar.ameqpsol();
        if (strAmeqpsol == null) {
            strAmeqpsol = "";
        }
        RetrofitManager.vmkneqpo = strAmeqpsol;
        UserBean.vmkneqpo vmkneqpoVar = UserBean.rayksgxt;
        UserBean userBeanRayksgxt = cdhnwfbxVar.rayksgxt();
        vmkneqpoVar.getClass();
        UserBean.vmkneqpo.ivramyku(userBeanRayksgxt);
        UserBean.vmkneqpo.adhwqgfj(cdhnwfbxVar.vmkneqpo());
        mdhnqpfx.ameqpsol.adhwqgfj("login_user_token", cdhnwfbxVar.ameqpsol());
        ihpsofjb ihpsofjbVarVmkneqpo = cdhnwfbxVar.vmkneqpo();
        mdhnqpfx.ameqpsol.adhwqgfj("login_user_im_token", ihpsofjbVarVmkneqpo != null ? ihpsofjbVarVmkneqpo.ameqpsol() : null);
        UserBean userBeanRayksgxt2 = cdhnwfbxVar.rayksgxt();
        mdhnqpfx.ameqpsol.adhwqgfj("login_user_im_name", userBeanRayksgxt2 != null ? userBeanRayksgxt2.rmykpgbt() : null);
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new LoginPresent(this);
    }

    public final void dkqsgfxu() {
        super.dkqsgfxu();
        ivmyhnfx.vmkneqpo(getWindow());
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
    }

    @Override // mnwgfjbu.vmkneqpo
    public final void idwesgbx(int i, String msg) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
        if (i == 2003) {
            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this, 1);
            vrmdykexVar.adhwqgfj(msg);
            vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
            vrmdykexVar.show();
        }
    }

    public final void ircdkpjt(cdhnwfbx cdhnwfbxVar) {
        UserBean userBeanRayksgxt = cdhnwfbxVar.rayksgxt();
        String strRmykpgbt = userBeanRayksgxt != null ? userBeanRayksgxt.rmykpgbt() : null;
        ihpsofjb ihpsofjbVarVmkneqpo = cdhnwfbxVar.vmkneqpo();
        ((AuthService) NIMClient.getService(AuthService.class)).login(new LoginInfo(strRmykpgbt, ihpsofjbVarVmkneqpo != null ? ihpsofjbVarVmkneqpo.ameqpsol() : null)).setCallback(new vmkneqpo(cdhnwfbxVar));
    }

    public final void irmysgfb() {
        cdhnwfbx cdhnwfbxVar = this.cdhnwfbx;
        if (cdhnwfbxVar != null) {
            UserBean userBeanRayksgxt = cdhnwfbxVar.rayksgxt();
            if (userBeanRayksgxt != null && !userBeanRayksgxt.vmnepjlt()) {
                this.rachnptu = 0;
                ircdkpjt(cdhnwfbxVar);
                return;
            }
            rmykpgbt(false);
            vayhefxu(cdhnwfbxVar);
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            Postcard postcardVmkneqpo = imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/selectSex");
            cdhnwfbx.vmkneqpo vmkneqpoVarCmnpsoju = cdhnwfbxVar.cmnpsoju();
            Postcard postcardWithString = postcardVmkneqpo.withString("hitName", vmkneqpoVarCmnpsoju != null ? vmkneqpoVarCmnpsoju.cmnpsoju() : null);
            cdhnwfbx.vmkneqpo vmkneqpoVarCmnpsoju2 = cdhnwfbxVar.cmnpsoju();
            postcardWithString.withString("avatar", vmkneqpoVarCmnpsoju2 != null ? vmkneqpoVarCmnpsoju2.vmkneqpo() : null).navigation();
        }
    }

    @Override // mnwgfjbu.vmkneqpo
    public final void ivknsgbu(boolean z, cdhnwfbx cdhnwfbxVar, String str) throws NullPointerException {
        UserBean userBeanRayksgxt;
        String strAmeqpsol;
        if (!z) {
            rmykpgbt(false);
            if (str == null || str.length() != 0) {
                kotlin.jvm.internal.cdhnwfbx.ameqpsol(str);
            } else {
                str = StringExtKt.rayksgxt(R.string.text_login_fail);
            }
            mdhnqpfx.ikhwpfjl.cmnpsoju("api:".concat(str));
            return;
        }
        this.cdhnwfbx = cdhnwfbxVar;
        if (cdhnwfbxVar == null || (userBeanRayksgxt = cdhnwfbxVar.rayksgxt()) == null || !userBeanRayksgxt.akwqpsfx()) {
            irmysgfb();
            return;
        }
        cdhnwfbx cdhnwfbxVar2 = this.cdhnwfbx;
        if (cdhnwfbxVar2 == null || (strAmeqpsol = cdhnwfbxVar2.ameqpsol()) == null) {
            return;
        }
        RetrofitManager.vmkneqpo = strAmeqpsol;
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this, -1);
        vrmdykexVar.adhwqgfj(StringExtKt.rayksgxt(R.string.text_ive_up_deleting_tip));
        vrmdykexVar.ikhwpfjl(StringExtKt.rayksgxt(R.string.text_reject_login));
        vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_give_up_deleting));
        vrmdykexVar.irdyhqob(StringExtKt.rayksgxt(R.string.text_note));
        vrmdykexVar.irdyhqob = new ivramyku(this, vrmdykexVar);
        vrmdykexVar.show();
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        CallbackManagerImpl callbackManagerImpl = this.vrdkhpbx;
        if (callbackManagerImpl != null) {
            callbackManagerImpl.vmkneqpo(i, i2, intent);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == this.vryhnwqf) {
            Task<GoogleSignInAccount> signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(signedInAccountFromIntent, "getSignedInAccountFromIntent(data)");
            ((LoginPresent) rcdeqgof()).ivramyku(signedInAccountFromIntent);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*com.example.common.basemvp.activity.BaseActivity*/.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 34) {
            com.google.android.gms.common.api.vmkneqpo.cmnpsoju(this);
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        ((iacyqpot.adhwqgfj) mdkepoxu()).vrmdykex.ikhwpfjl();
    }

    @Override // mnwgfjbu.vmkneqpo
    public final void rachnptu(int i) {
        String[] strArr = iahnplxt.vmkneqpo.vmkneqpo;
        if (i == 1) {
            WebActivity.vmkneqpo vmkneqpoVar = WebActivity.ihpsofjb;
            String str = com.example.module_net.http.vmkneqpo.vmkneqpo;
            if (str == null) {
                String str2 = String.format("https://www.%s/", Arrays.copyOf(new Object[]{strArr[0]}, 1));
                Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
                if (context == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                    throw null;
                }
                SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
                String string = sharedPreferences.getString("Base_H5_WWW_Url", str2);
                str = string == null ? str2 : string;
                com.example.module_net.http.vmkneqpo.vmkneqpo = str;
            }
            WebActivity.vmkneqpo.vmkneqpo(vmkneqpoVar, this, str.concat("terms.html"), StringExtKt.rayksgxt(R.string.text_user_agreement), 24);
            return;
        }
        WebActivity.vmkneqpo vmkneqpoVar2 = WebActivity.ihpsofjb;
        String str3 = com.example.module_net.http.vmkneqpo.vmkneqpo;
        if (str3 == null) {
            String str4 = String.format("https://www.%s/", Arrays.copyOf(new Object[]{strArr[0]}, 1));
            Context context2 = mdhnqpfx.adhwqgfj.vmkneqpo;
            if (context2 == null) {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                throw null;
            }
            SharedPreferences sharedPreferences2 = context2.getSharedPreferences("domain_config", 0);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences2, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
            String string2 = sharedPreferences2.getString("Base_H5_WWW_Url", str4);
            str3 = string2 == null ? str4 : string2;
            com.example.module_net.http.vmkneqpo.vmkneqpo = str3;
        }
        WebActivity.vmkneqpo.vmkneqpo(vmkneqpoVar2, this, str3.concat("privacy.html"), StringExtKt.rayksgxt(R.string.text_privacy_and_policy), 24);
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(irneqjbt event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        SwitchDomainUtil.ivramyku(SwitchDomainUtil.vmkneqpo, (String) null, (SwitchDomainAuto) null, (SwitchDomainAssign) null, (String) null, 31);
    }

    public final void rkepsjbu() {
        int i = 8;
        final int i2 = 1;
        vrahqpbl(true);
        ((iacyqpot.adhwqgfj) mdkepoxu()).vrmdykex.setLoop(Integer.MAX_VALUE);
        ((iacyqpot.adhwqgfj) mdkepoxu()).vrmdykex.rmdnweqx(this.ihpsofjb);
        this.vrdkhpbx = new CallbackManagerImpl();
        iacyqpot.adhwqgfj adhwqgfjVar = (iacyqpot.adhwqgfj) mdkepoxu();
        final int i3 = 0;
        adhwqgfjVar.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.rayksgxt
            public final /* synthetic */ LoginActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                LoginActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = LoginActivity.rcmdsgjl;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((iacyqpot.adhwqgfj) this$0.mdkepoxu()).cmnpsoju.isChecked()) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_login_agreement_protocol);
                        } else {
                            this$0.rmykpgbt(true);
                            GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().requestServerAuthCode("447029924979-nobjkbcrnp05rthmais2gu94pjbcccls.apps.googleusercontent.com", false).requestIdToken("447029924979-nobjkbcrnp05rthmais2gu94pjbcccls.apps.googleusercontent.com").build();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(googleSignInOptionsBuild, "Builder(GoogleSignInOpti…                 .build()");
                            GoogleSignInClient client = GoogleSignIn.getClient(this$0, googleSignInOptionsBuild);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(client, "getClient(activity, gso)");
                            client.signOut().addOnCompleteListener(this$0, new cnwepblu.rayksgxt(29, client, this$0));
                        }
                        break;
                    default:
                        int i5 = LoginActivity.rcmdsgjl;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((iacyqpot.adhwqgfj) this$0.mdkepoxu()).cmnpsoju.isChecked()) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_login_agreement_protocol);
                        } else {
                            cmpsfbxt.vrmdykex.ihpsofjb("/module_login/activity/login_password");
                        }
                        break;
                }
            }
        });
        iacyqpot.adhwqgfj adhwqgfjVar2 = (iacyqpot.adhwqgfj) mdkepoxu();
        adhwqgfjVar2.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.rayksgxt
            public final /* synthetic */ LoginActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                LoginActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i4 = LoginActivity.rcmdsgjl;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((iacyqpot.adhwqgfj) this$0.mdkepoxu()).cmnpsoju.isChecked()) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_login_agreement_protocol);
                        } else {
                            this$0.rmykpgbt(true);
                            GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().requestServerAuthCode("447029924979-nobjkbcrnp05rthmais2gu94pjbcccls.apps.googleusercontent.com", false).requestIdToken("447029924979-nobjkbcrnp05rthmais2gu94pjbcccls.apps.googleusercontent.com").build();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(googleSignInOptionsBuild, "Builder(GoogleSignInOpti…                 .build()");
                            GoogleSignInClient client = GoogleSignIn.getClient(this$0, googleSignInOptionsBuild);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(client, "getClient(activity, gso)");
                            client.signOut().addOnCompleteListener(this$0, new cnwepblu.rayksgxt(29, client, this$0));
                        }
                        break;
                    default:
                        int i5 = LoginActivity.rcmdsgjl;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((iacyqpot.adhwqgfj) this$0.mdkepoxu()).cmnpsoju.isChecked()) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_login_agreement_protocol);
                        } else {
                            cmpsfbxt.vrmdykex.ihpsofjb("/module_login/activity/login_password");
                        }
                        break;
                }
            }
        });
        LoginPresent loginPresent = (LoginPresent) rcdeqgof();
        TextView textView = ((iacyqpot.adhwqgfj) mdkepoxu()).ikhwpfjl;
        ivknsgbu ivknsgbuVar = new ivknsgbu();
        ivknsgbuVar.cmnpsoju(getResources().getColor(R.color.color_808080), StringExtKt.rayksgxt(R.string.text_agreement_1).concat("\n"));
        String strRayksgxt = StringExtKt.rayksgxt(R.string.text_agreement_2);
        int color = getResources().getColor(R.color.color_808080);
        com.example.common.utils.irdyhqob.vmkneqpo.getClass();
        ivknsgbuVar.vmkneqpo(strRayksgxt, new rcwepsjb(color, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 1.0f)), loginPresent.rayksgxt);
        ivknsgbuVar.cmnpsoju(getResources().getColor(R.color.color_808080), rweobxtu.ameqpsol.irdyhqob("  ", StringExtKt.rayksgxt(R.string.text_agreement_3), "  "));
        ivknsgbuVar.vmkneqpo(StringExtKt.rayksgxt(R.string.text_agreement_4), new rcwepsjb(getResources().getColor(R.color.color_808080), com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 1.0f)), loginPresent.ivramyku);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        ivknsgbuVar.adhwqgfj(textView);
        textView.setHighlightColor(rykwepso.vmkneqpo.getColor(this, R.color.transparent));
        ((iacyqpot.adhwqgfj) mdkepoxu()).ivramyku.setVisibility(8);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((iacyqpot.adhwqgfj) mdkepoxu()).ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.LoginActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                LoginActivity loginActivity = this.rayksgxt;
                loginActivity.rmykpgbt(true);
                ((LoginPresent) loginActivity.rcdeqgof()).adhwqgfj();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        if (!cykhqpso.cmnpsoju.vmkneqpo(this, "android.permission.READ_PHONE_STATE")) {
            vadkhwpg.ikhwpfjl ikhwpfjlVarCmnpsoju = new cykhqpso.vmkneqpo((FragmentActivity) this).cmnpsoju("android.permission.READ_PHONE_STATE");
            com.voiceroom.ui.dialog.cmnpsoju cmnpsojuVar = new com.voiceroom.ui.dialog.cmnpsoju(i);
            kotlin.rayksgxt rayksgxtVar = PermissionXExtKt.vmkneqpo;
            PermissionXExtKt.ameqpsol(ikhwpfjlVarCmnpsoju, EmptySet.rayksgxt, cmnpsojuVar);
        }
        iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(this), null, null, new LoginActivity$checkHSDomain$1(this, null), 3);
    }

    @Override // mnwgfjbu.vmkneqpo
    public final void rmkwqpsb() {
        irmysgfb();
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_login_activity_login, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.cbLoginCustomService;
            CheckBox checkBoxIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cbLoginCustomService, constraintLayoutInflate);
            if (checkBoxIcdkqoxt != null) {
                i = R.id.clLoginByGoogle;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clLoginByGoogle, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.clLoginByPassword;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clLoginByPassword, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.clQuickLogin;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clQuickLogin, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.imgGoogle;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgGoogle, constraintLayoutInflate) != null) {
                                i = R.id.imgPassword;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgPassword, constraintLayoutInflate) != null) {
                                    i = R.id.placeholders;
                                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.placeholders, constraintLayoutInflate);
                                    if (viewIcdkqoxt != null) {
                                        i = R.id.title_icon;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_icon, constraintLayoutInflate) != null) {
                                            i = R.id.tvLoginCustomService;
                                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvLoginCustomService, constraintLayoutInflate);
                                            if (textViewIcdkqoxt4 != null) {
                                                i = R.id.vapLogin;
                                                VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vapLogin, constraintLayoutInflate);
                                                if (vapAnimViewIcdkqoxt != null) {
                                                    return new iacyqpot.adhwqgfj(constraintLayoutInflate, checkBoxIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt, textViewIcdkqoxt4, vapAnimViewIcdkqoxt);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void vknwsglu() {
        SniffingLog sniffingLog = com.net.retrofit.utils.cmnpsoju.vmkneqpo;
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        adkhejbu.vmkneqpo vmkneqpoVarVmkneqpo = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo();
        SniffingLog sniffingLog2 = com.net.retrofit.utils.cmnpsoju.vmkneqpo;
        sniffingLog2.getClass();
        sniffingLog2.adhwqgfj = IntegrityManagerFactory.create(vmkneqpoVarVmkneqpo.getApplicationContext());
    }
}