package com.wanxing.module_login.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ivmyhnfx;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.check.log.SniffingLog;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.domain.SwitchDomainUtil;
import com.example.common.widget.vap.VapAnimView;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_login.ui.viewmodel.PasswordLoginViewModel;
import irckwqgf.cdhnwfbx;
import irckwqgf.rmykpgbt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.irayejlu;
import kotlinx.coroutines.vmnepjlt;

public final class PasswordLoginActivity extends BaseActivity<iacyqpot.vrmdykex> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final ViewModelLazy irdyhqob;
    public final String vrmdykex = "login_start_waaw.mp4";

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @cwepslxu.ameqpsol(c = "com.wanxing.module_login.ui.activity.PasswordLoginActivity$onResume$1", f = "PasswordLoginActivity.kt", l = {131}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements cdhnwfbx<vmnepjlt, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx>, Object> {
        public int ivramyku;

        public AnonymousClass1() {
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.ameqpsol<kotlin.cdhnwfbx> create(Object obj, kotlin.coroutines.ameqpsol<?> ameqpsolVar) {
            return new AnonymousClass1(2, ameqpsolVar);
        }

        @Override // irckwqgf.cdhnwfbx
        public final Object invoke(vmnepjlt vmnepjltVar, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx> ameqpsolVar) {
            return ((AnonymousClass1) create(vmnepjltVar, ameqpsolVar)).invokeSuspend(kotlin.cdhnwfbx.vmkneqpo);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IllegalStateException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.rayksgxt;
            int i = this.ivramyku;
            if (i == 0) {
                kotlin.ihpsofjb.cmnpsoju(obj);
                SwitchDomainUtil switchDomainUtil = SwitchDomainUtil.vmkneqpo;
                this.ivramyku = 1;
                if (switchDomainUtil.rayksgxt(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ihpsofjb.cmnpsoju(obj);
            }
            return kotlin.cdhnwfbx.vmkneqpo;
        }
    }

    public PasswordLoginActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(PasswordLoginViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_login.ui.activity.PasswordLoginActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_login.ui.activity.PasswordLoginActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_login.ui.activity.PasswordLoginActivity$special$$inlined$viewModels$default$3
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

    public static final void dkqsgfxu(PasswordLoginActivity passwordLoginActivity) {
        passwordLoginActivity.adynwesg().adhwqgfj.setEnabled(passwordLoginActivity.adynwesg().cmnpsoju.getText().toString().length() > 0 && passwordLoginActivity.adynwesg().ameqpsol.getText().toString().length() > 0);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() {
        super.iamhqsgx();
        ivmyhnfx.vmkneqpo(getWindow());
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        SniffingLog sniffingLog = com.net.retrofit.utils.cmnpsoju.vmkneqpo;
        sniffingLog.getClass();
        sniffingLog.adhwqgfj = IntegrityManagerFactory.create(getApplicationContext());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        super.onDestroy();
        adynwesg().ikhwpfjl.ikhwpfjl();
        com.net.retrofit.utils.cmnpsoju.cmnpsoju();
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(this), irayejlu.cmnpsoju, null, new AnonymousClass1(2, null), 2);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_login_activity_password_login, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.ed_login_password_id;
            EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_login_password_id, constraintLayoutInflate);
            if (editTextIcdkqoxt != null) {
                i = R.id.ed_login_password_password;
                EditText editTextIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_login_password_password, constraintLayoutInflate);
                if (editTextIcdkqoxt2 != null) {
                    i = R.id.frame_login_password_id;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.frame_login_password_id, constraintLayoutInflate) != null) {
                        i = R.id.frame_login_password_password;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.frame_login_password_password, constraintLayoutInflate) != null) {
                            i = R.id.icon;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.icon, constraintLayoutInflate) != null) {
                                i = R.id.img_login_password;
                                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_login_password, constraintLayoutInflate);
                                if (imageViewIcdkqoxt != null) {
                                    i = R.id.iv_password_back;
                                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_password_back, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt2 != null) {
                                        i = R.id.tv_login_password_commit;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_login_password_commit, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.vapPassword;
                                            VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vapPassword, constraintLayoutInflate);
                                            if (vapAnimViewIcdkqoxt != null) {
                                                return new iacyqpot.vrmdykex(constraintLayoutInflate, editTextIcdkqoxt, editTextIcdkqoxt2, imageViewIcdkqoxt, imageViewIcdkqoxt2, textViewIcdkqoxt, vapAnimViewIcdkqoxt);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        adynwesg().ikhwpfjl.setLoop(Integer.MAX_VALUE);
        adynwesg().ikhwpfjl.rmdnweqx(this.vrmdykex);
        com.example.common.utils.ihpsofjb.cmnpsoju(adynwesg().ameqpsol, adynwesg().rayksgxt);
        com.example.common.utils.ihpsofjb.vmkneqpo(adynwesg().cmnpsoju);
        com.example.common.utils.ihpsofjb.vmkneqpo(adynwesg().ameqpsol);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        iacyqpot.vrmdykex vrmdykexVarAdynwesg = adynwesg();
        final int i = 0;
        vrmdykexVarAdynwesg.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.ikhwpfjl
            public final /* synthetic */ PasswordLoginActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                PasswordLoginActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = PasswordLoginActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i3 = PasswordLoginActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((PasswordLoginViewModel) this$0.irdyhqob.getValue()).ikhwpfjl(this$0.adynwesg().cmnpsoju.getText().toString(), this$0.adynwesg().ameqpsol.getText().toString());
                        break;
                }
            }
        });
        adynwesg().cmnpsoju.addTextChangedListener(new vmkneqpo());
        adynwesg().ameqpsol.addTextChangedListener(new cmnpsoju());
        iacyqpot.vrmdykex vrmdykexVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        vrmdykexVarAdynwesg2.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.ikhwpfjl
            public final /* synthetic */ PasswordLoginActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                PasswordLoginActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = PasswordLoginActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i4 = PasswordLoginActivity.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((PasswordLoginViewModel) this$0.irdyhqob.getValue()).ikhwpfjl(this$0.adynwesg().cmnpsoju.getText().toString(), this$0.adynwesg().ameqpsol.getText().toString());
                        break;
                }
            }
        });
        ViewModelLazy viewModelLazy = this.irdyhqob;
        PasswordLoginViewModel passwordLoginViewModel = (PasswordLoginViewModel) viewModelLazy.getValue();
        passwordLoginViewModel.ikhwpfjl.adhwqgfj(this, new ameqpsol(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.PasswordLoginActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        PasswordLoginViewModel passwordLoginViewModel2 = (PasswordLoginViewModel) viewModelLazy.getValue();
        passwordLoginViewModel2.vrmdykex.adhwqgfj(this, new ameqpsol(new rmykpgbt<PasswordLoginViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.PasswordLoginActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(PasswordLoginViewModel.vmkneqpo vmkneqpoVar) {
                PasswordLoginViewModel.vmkneqpo it = vmkneqpoVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                if (it instanceof PasswordLoginViewModel.vmkneqpo.rayksgxt) {
                    PasswordLoginViewModel.vmkneqpo.rayksgxt rayksgxtVar = (PasswordLoginViewModel.vmkneqpo.rayksgxt) it;
                    cmpsfbxt.vrmdykex.ivramyku("/module_login/activity/selectSex").withString("hitName", rayksgxtVar.vmkneqpo).withString("avatar", rayksgxtVar.cmnpsoju).navigation();
                } else if (it instanceof PasswordLoginViewModel.vmkneqpo.ameqpsol) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/main").withFlags(268468224).navigation();
                } else {
                    boolean z = it instanceof PasswordLoginViewModel.vmkneqpo.cmnpsoju;
                    PasswordLoginActivity passwordLoginActivity = this.rayksgxt;
                    if (z) {
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(passwordLoginActivity, 1);
                        vrmdykexVar.adhwqgfj(((PasswordLoginViewModel.vmkneqpo.cmnpsoju) it).vmkneqpo);
                        vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                        vrmdykexVar.show();
                    } else if (it instanceof PasswordLoginViewModel.vmkneqpo.C٠٠٧٧vmkneqpo) {
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = new com.example.common.basemvp.dialog.vrmdykex(passwordLoginActivity, -1);
                        vrmdykexVar2.adhwqgfj(StringExtKt.rayksgxt(R.string.text_ive_up_deleting_tip));
                        vrmdykexVar2.ikhwpfjl(StringExtKt.rayksgxt(R.string.text_reject_login));
                        vrmdykexVar2.vrmdykex(StringExtKt.rayksgxt(R.string.text_give_up_deleting));
                        vrmdykexVar2.irdyhqob(StringExtKt.rayksgxt(R.string.text_note));
                        vrmdykexVar2.irdyhqob = new vrmdykex(passwordLoginActivity, vrmdykexVar2);
                        vrmdykexVar2.show();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public static final class cmnpsoju implements TextWatcher {
        public cmnpsoju() {
        }

        public final void afterTextChanged(Editable editable) {
            PasswordLoginActivity.dkqsgfxu(PasswordLoginActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            PasswordLoginActivity.dkqsgfxu(PasswordLoginActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}