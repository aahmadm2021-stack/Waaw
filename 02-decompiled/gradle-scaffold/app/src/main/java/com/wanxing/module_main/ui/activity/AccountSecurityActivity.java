package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.android.arouter.facade.Postcard;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.module_net.response.UserBean;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.internal.CallbackManagerImpl;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.netease.nimlib.sdk.event.model.NimOnlineStateEvent;
import com.wanxing.module_main.present.AccountSecurityPresent;
import com.wanxing.module_main.ui.dialog.EditPhoneDialog;
import com.wanxing.module_main.ui.dialog.LogOutDialog;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: signOut
 * Domain Role Signals: voiceroom
 */

public final class AccountSecurityActivity extends BaseUIActivity<AccountSecurityPresent, radynpso.ivramyku> implements irmdqstu.vmkneqpo, View.OnClickListener {
    public static final /* synthetic */ int ircmdwst = 0;
    public com.wanxing.module_main.ui.dialog.ikhwpfjl cdhnwfbx;
    public CallbackManagerImpl ihpsofjb;
    public EditPhoneDialog rachnptu;
    public final int vrdkhpbx = NimOnlineStateEvent.MODIFY_EVENT_CONFIG;
    public iamdkhob.ameqpsol vryhnwqf;

    public static final class cmnpsoju {
        public cmnpsoju() {
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo() {
        }
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new AccountSecurityPresent(this);
    }

    @Override // irmdqstu.vmkneqpo
    public final void cdhnwfbx(iamdkhob.ameqpsol ameqpsolVar) {
        String strVmkneqpo;
        this.vryhnwqf = ameqpsolVar;
        radynpso.ivramyku ivramykuVar = (radynpso.ivramyku) mdkepoxu();
        String strVmkneqpo2 = ameqpsolVar != null ? ameqpsolVar.vmkneqpo() : null;
        if (strVmkneqpo2 == null || strVmkneqpo2.length() == 0) {
            strVmkneqpo = ameqpsolVar != null ? ameqpsolVar.vmkneqpo() : null;
        } else {
            strVmkneqpo = getString(R.string.text_unbound);
        }
        ivramykuVar.vrmdykex.setHint(strVmkneqpo);
        ((radynpso.ivramyku) mdkepoxu()).vrmdykex.setText(ameqpsolVar != null ? ameqpsolVar.vmkneqpo() : null);
        ((radynpso.ivramyku) mdkepoxu()).vrmdykex.setHint(ameqpsolVar != null ? ameqpsolVar.vmkneqpo() : null);
    }

    @Override // irmdqstu.vmkneqpo
    public final void cmykqsjt(String str) {
        radynpso.ivramyku ivramykuVar = (radynpso.ivramyku) mdkepoxu();
        if (str == null) {
            str = "";
        }
        ivramykuVar.rmdnweqx.setText(str);
    }

    @Override // irmdqstu.vmkneqpo
    public final void imynwpfb(String str) {
        radynpso.ivramyku ivramykuVar = (radynpso.ivramyku) mdkepoxu();
        if (str == null) {
            str = "";
        }
        ivramykuVar.adhwqgfj.setText(str);
    }

    public final void onActivityResult(int i, int i2, Intent intent) throws FacebookException, NullPointerException {
        if (this.ihpsofjb == null) {
            this.ihpsofjb = new CallbackManagerImpl();
            com.facebook.login.vrdkhpbx.vmkneqpo vmkneqpoVar = com.facebook.login.vrdkhpbx.cmnpsoju;
            vmkneqpoVar.getClass();
            if (com.facebook.login.vrdkhpbx.rayksgxt == null) {
                synchronized (vmkneqpoVar) {
                    com.facebook.login.vrdkhpbx.rayksgxt = new com.facebook.login.vrdkhpbx();
                    kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
                }
            }
            com.facebook.login.vrdkhpbx vrdkhpbxVar = com.facebook.login.vrdkhpbx.rayksgxt;
            if (vrdkhpbxVar == null) {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("instance");
                throw null;
            }
            CallbackManagerImpl callbackManagerImpl = this.ihpsofjb;
            com.wanxing.module_main.ui.activity.vmkneqpo vmkneqpoVar2 = new com.wanxing.module_main.ui.activity.vmkneqpo(this);
            if (callbackManagerImpl == null) {
                throw new FacebookException("Unexpected CallbackManager, please use the provided Factory.");
            }
            int callbackRequestCodeOffset = FacebookSdk.getCallbackRequestCodeOffset();
            callbackManagerImpl.vmkneqpo.put(Integer.valueOf(callbackRequestCodeOffset), new com.facebook.login.ihpsofjb(vrdkhpbxVar, vmkneqpoVar2));
        }
        CallbackManagerImpl callbackManagerImpl2 = this.ihpsofjb;
        if (callbackManagerImpl2 != null) {
            callbackManagerImpl2.vmkneqpo(i, i2, intent);
        }
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == this.vrdkhpbx) {
            Task signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(signedInAccountFromIntent, "getSignedInAccountFromIntent(data)");
            try {
                Object result = signedInAccountFromIntent.getResult(ApiException.class);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(result, "completedTask.getResult(ApiException::class.java)");
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) result;
                AccountSecurityPresent accountSecurityPresent = (AccountSecurityPresent) rcdeqgof();
                String idToken = googleSignInAccount.getIdToken();
                kotlin.jvm.internal.cdhnwfbx.ameqpsol(idToken);
                String serverAuthCode = googleSignInAccount.getServerAuthCode();
                if (serverAuthCode == null) {
                    serverAuthCode = "";
                }
                accountSecurityPresent.ameqpsol(idToken, serverAuthCode);
            } catch (ApiException unused) {
                rmykpgbt(false);
                mdhnqpfx.ikhwpfjl.cmnpsoju(getResources().getString(R.string.text_account_bind_error));
            }
        }
    }

    public void onClick(View view) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        int id = view.getId();
        if (id == R.id.tv_tel_tip) {
            if (this.rachnptu == null) {
                EditPhoneDialog editPhoneDialog = new EditPhoneDialog(this);
                this.rachnptu = editPhoneDialog;
                editPhoneDialog.vrmdykex = new vmkneqpo();
            }
            EditPhoneDialog editPhoneDialog2 = this.rachnptu;
            if (editPhoneDialog2 != null) {
                editPhoneDialog2.show();
                return;
            }
            return;
        }
        if (id == R.id.tv_email_tip) {
            if (this.cdhnwfbx == null) {
                com.wanxing.module_main.ui.dialog.ikhwpfjl ikhwpfjlVar = new com.wanxing.module_main.ui.dialog.ikhwpfjl(this);
                this.cdhnwfbx = ikhwpfjlVar;
                ikhwpfjlVar.ikhwpfjl = new cmnpsoju();
            }
            com.wanxing.module_main.ui.dialog.ikhwpfjl ikhwpfjlVar2 = this.cdhnwfbx;
            if (ikhwpfjlVar2 != null) {
                ikhwpfjlVar2.show();
                return;
            }
            return;
        }
        boolean z = false;
        if (id != R.id.tvGoogleTip) {
            if (id != R.id.tvAccountTip) {
                if (id == R.id.tvLogOutTip) {
                    new LogOutDialog().show(getSupportFragmentManager(), "LogOutDialog");
                    return;
                }
                return;
            }
            Postcard postcardIvramyku = cmpsfbxt.vrmdykex.ivramyku("/module_mine/activity/set_password");
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            if (userBeanAmeqpsol != null && userBeanAmeqpsol.rweobxtu()) {
                z = true;
            }
            postcardIvramyku.withBoolean("passwordExists", z).navigation();
            return;
        }
        iamdkhob.ameqpsol ameqpsolVar = this.vryhnwqf;
        if (ameqpsolVar != null && TextUtils.isEmpty(ameqpsolVar.vmkneqpo())) {
            rmykpgbt(true);
            GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestEmail().requestServerAuthCode("447029924979-nobjkbcrnp05rthmais2gu94pjbcccls.apps.googleusercontent.com", false).requestIdToken("447029924979-nobjkbcrnp05rthmais2gu94pjbcccls.apps.googleusercontent.com").build();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(googleSignInOptionsBuild, "Builder(GoogleSignInOpti…                 .build()");
            GoogleSignInClient client = GoogleSignIn.getClient(this, googleSignInOptionsBuild);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(client, "getClient(activity, gso)");
            client.signOut();
            Intent signInIntent = client.getSignInIntent();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(signInIntent, "mGoogleSignInClient.signInIntent");
            startActivityForResult(signInIntent, this.vrdkhpbx);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        super/*com.trello.rxlifecycle3.components.support.RxAppCompatActivity*/.onResume();
        radynpso.ivramyku ivramykuVar = (radynpso.ivramyku) mdkepoxu();
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        ivramykuVar.rayksgxt.setText((userBeanAmeqpsol == null || !userBeanAmeqpsol.rweobxtu()) ? "" : getString(R.string.text_change_password));
        radynpso.ivramyku ivramykuVar2 = (radynpso.ivramyku) mdkepoxu();
        UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
        ivramykuVar2.rayksgxt.setHint((userBeanAmeqpsol2 == null || !userBeanAmeqpsol2.rweobxtu()) ? getString(R.string.text_password_no_set) : getString(R.string.text_change_password));
        ((AccountSecurityPresent) rcdeqgof()).ivramyku();
        ((AccountSecurityPresent) rcdeqgof()).adhwqgfj();
    }

    @Override // irmdqstu.vmkneqpo
    public final void rcmdsgjl() {
        rmykpgbt(false);
        mdhnqpfx.ikhwpfjl.cmnpsoju(getResources().getString(R.string.text_account_bind_success));
        ((AccountSecurityPresent) rcdeqgof()).ivramyku();
    }

    public final void rkepsjbu() {
        String strIvramyku;
        CharSequence charSequenceCmnpsoju;
        vrahqpbl(true);
        ((radynpso.ivramyku) mdkepoxu()).cmnpsoju.ameqpsol.setImageResource(R.mipmap.icon_back_black);
        ((radynpso.ivramyku) mdkepoxu()).cmnpsoju.adhwqgfj.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.ivramyku) mdkepoxu()).cmnpsoju.ivramyku.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        ((radynpso.ivramyku) mdkepoxu()).cmnpsoju.vrmdykex.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.ivramyku) mdkepoxu()).cmnpsoju.ivramyku.setText(getResources().getString(R.string.text_app_name));
        ((radynpso.ivramyku) mdkepoxu()).cmnpsoju.ikhwpfjl.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 10));
        radynpso.ivramyku ivramykuVar = (radynpso.ivramyku) mdkepoxu();
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        ivramykuVar.rayksgxt.setHint((userBeanAmeqpsol == null || !userBeanAmeqpsol.rweobxtu()) ? getString(R.string.text_password_no_set) : getString(R.string.text_change_password));
        radynpso.ivramyku ivramykuVar2 = (radynpso.ivramyku) mdkepoxu();
        UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
        CharSequence charSequence = "";
        ivramykuVar2.rayksgxt.setText((userBeanAmeqpsol2 == null || !userBeanAmeqpsol2.rweobxtu()) ? "" : getString(R.string.text_change_password));
        radynpso.ivramyku ivramykuVar3 = (radynpso.ivramyku) mdkepoxu();
        iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
        if (ihpsofjbVarRayksgxt == null || (strIvramyku = ihpsofjbVarRayksgxt.ivramyku()) == null) {
            strIvramyku = "";
        }
        ivramykuVar3.rmdnweqx.setText(strIvramyku);
        radynpso.ivramyku ivramykuVar4 = (radynpso.ivramyku) mdkepoxu();
        iamdkhob.ihpsofjb ihpsofjbVarRayksgxt2 = UserBean.vmkneqpo.rayksgxt();
        if (ihpsofjbVarRayksgxt2 != null && (charSequenceCmnpsoju = ihpsofjbVarRayksgxt2.cmnpsoju()) != null) {
            charSequence = charSequenceCmnpsoju;
        }
        ivramykuVar4.adhwqgfj.setText(charSequence);
        ((radynpso.ivramyku) mdkepoxu()).irdyhqob.setOnClickListener(this);
        ((radynpso.ivramyku) mdkepoxu()).ivramyku.setOnClickListener(this);
        ((radynpso.ivramyku) mdkepoxu()).cmdkheqj.setOnClickListener(this);
        ((radynpso.ivramyku) mdkepoxu()).rmykpgbt.setOnClickListener(this);
        ((radynpso.ivramyku) mdkepoxu()).ikhwpfjl.setOnClickListener(this);
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_mine_activity_account_security, (ViewGroup) null, false);
        int i = R.id.imgAccountTip;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgAccountTip, constraintLayoutInflate) != null) {
            i = R.id.img_email_tip;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_email_tip, constraintLayoutInflate) != null) {
                i = R.id.imgGoogleTip;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgGoogleTip, constraintLayoutInflate) != null) {
                    i = R.id.imgLogOutTip;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgLogOutTip, constraintLayoutInflate) != null) {
                        i = R.id.img_tel_tip;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_tel_tip, constraintLayoutInflate) != null) {
                            i = R.id.includedAccountSecurityTitle;
                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includedAccountSecurityTitle, constraintLayoutInflate);
                            if (viewIcdkqoxt != null) {
                                akeqsjxt.ivramyku ivramykuVarVmkneqpo = akeqsjxt.ivramyku.vmkneqpo(viewIcdkqoxt);
                                i = R.id.line1;
                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line1, constraintLayoutInflate);
                                if (viewIcdkqoxt2 != null) {
                                    i = R.id.tvAccountName;
                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvAccountName, constraintLayoutInflate);
                                    if (textViewIcdkqoxt != null) {
                                        i = R.id.tvAccountTip;
                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvAccountTip, constraintLayoutInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            i = R.id.tv_email;
                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_email, constraintLayoutInflate);
                                            if (textViewIcdkqoxt3 != null) {
                                                i = R.id.tv_email_tip;
                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_email_tip, constraintLayoutInflate);
                                                if (textViewIcdkqoxt4 != null) {
                                                    i = R.id.tvGoogleName;
                                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvGoogleName, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt5 != null) {
                                                        i = R.id.tvGoogleTip;
                                                        TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvGoogleTip, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt6 != null) {
                                                            i = R.id.tvLogOutName;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvLogOutName, constraintLayoutInflate) != null) {
                                                                i = R.id.tvLogOutTip;
                                                                TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvLogOutTip, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt7 != null) {
                                                                    i = R.id.tv_tel_phone;
                                                                    TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_tel_phone, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt8 != null) {
                                                                        i = R.id.tv_tel_tip;
                                                                        TextView textViewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_tel_tip, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt9 != null) {
                                                                            i = R.id.v_bg;
                                                                            View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_bg, constraintLayoutInflate);
                                                                            if (viewIcdkqoxt3 != null) {
                                                                                return new radynpso.ivramyku(constraintLayoutInflate, ivramykuVarVmkneqpo, viewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, textViewIcdkqoxt8, textViewIcdkqoxt9, viewIcdkqoxt3);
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}