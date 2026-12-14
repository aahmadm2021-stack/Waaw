package com.wanxing.module_login.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.activity.cdhnwfbx;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ivmyhnfx;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.pictureSelector.cmdkheqj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.vap.VapAnimView;
import com.example.module_net.http.RetrofitManager;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.SelectCountryBean;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_login.ui.activity.SelectSexActivity.cmnpsoju;
import com.wanxing.module_login.ui.viewmodel.SelectSexViewMode;
import irckwqgf.rmykpgbt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;

public final class SelectSexActivity extends BaseActivity<iacyqpot.irdyhqob> {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public com.example.common.view.dialog.cmnpsoju cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public boolean rmdnweqx;
    public final String vrmdykex = "login_start_waaw.mp4";
    public String rmykpgbt = "";
    public String ihpsofjb = "";

    public static final class ameqpsol extends cdhnwfbx {
        public ameqpsol() {
            super(true);
        }

        public final void vmkneqpo() {
            mdhnqpfx.ameqpsol.ikhwpfjl("login_user_im_token");
            mdhnqpfx.ameqpsol.ikhwpfjl("login_user_im_name");
            mdhnqpfx.ameqpsol.ikhwpfjl("login_user_token");
            UserBean.rayksgxt.getClass();
            UserBean.vmkneqpo.vmkneqpo();
            RetrofitManager.vmkneqpo = "";
            SelectSexActivity.this.finish();
        }
    }

    public static final class cmnpsoju implements com.example.common.view.dialog.cmnpsoju.vmkneqpo {
        public cmnpsoju() {
        }

        public final void vmkneqpo(int i, int i2, int i3) {
            int i4 = SelectSexActivity.vrdkhpbx;
            SelectSexViewMode selectSexViewModeDkqsgfxu = SelectSexActivity.this.dkqsgfxu();
            selectSexViewModeDkqsgfxu.ivramyku = i;
            selectSexViewModeDkqsgfxu.adhwqgfj = i2;
            selectSexViewModeDkqsgfxu.ikhwpfjl = i3;
            selectSexViewModeDkqsgfxu.irdyhqob.ihpsofjb(selectSexViewModeDkqsgfxu.ivramyku(i, i2, i3));
        }
    }

    public static final class ivramyku implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ivramyku(rmykpgbt rmykpgbtVar) {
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

    public SelectSexActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(SelectSexViewMode.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$special$$inlined$viewModels$default$3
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

    public final SelectSexViewMode dkqsgfxu() {
        return (SelectSexViewMode) this.irdyhqob.getValue();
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
        dkqsgfxu().adhwqgfj(this.ihpsofjb);
        dkqsgfxu().rayksgxt();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 34) {
            com.google.android.gms.common.api.vmkneqpo.ameqpsol(this);
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        super.onDestroy();
        adynwesg().rmykpgbt.ikhwpfjl();
        if (this.rmdnweqx) {
            return;
        }
        mdhnqpfx.ameqpsol.ikhwpfjl("login_user_im_token");
        mdhnqpfx.ameqpsol.ikhwpfjl("login_user_im_name");
        mdhnqpfx.ameqpsol.ikhwpfjl("login_user_token");
        UserBean.rayksgxt.getClass();
        UserBean.vmkneqpo.vmkneqpo();
        RetrofitManager.vmkneqpo = "";
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_login_activity_selec_sex, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.btNext;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btNext, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.bvBirth;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvBirth, constraintLayoutInflate) != null) {
                    i = R.id.bvRegion;
                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvRegion, constraintLayoutInflate);
                    if (constraintLayoutIcdkqoxt != null) {
                        i = R.id.edNike;
                        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edNike, constraintLayoutInflate);
                        if (editTextIcdkqoxt != null) {
                            i = R.id.imgAvatar;
                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgAvatar, constraintLayoutInflate);
                            if (imageViewIcdkqoxt != null) {
                                i = R.id.iv_password_back;
                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_password_back, constraintLayoutInflate);
                                if (imageViewIcdkqoxt2 != null) {
                                    i = R.id.leftRegion;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.leftRegion, constraintLayoutInflate) != null) {
                                        i = R.id.rbMan;
                                        RadioButton radioButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbMan, constraintLayoutInflate);
                                        if (radioButtonIcdkqoxt != null) {
                                            i = R.id.rbWoman;
                                            RadioButton radioButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbWoman, constraintLayoutInflate);
                                            if (radioButtonIcdkqoxt2 != null) {
                                                i = R.id.rgSelectSex;
                                                RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rgSelectSex, constraintLayoutInflate);
                                                if (radioGroupIcdkqoxt != null) {
                                                    i = R.id.rightRegion;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rightRegion, constraintLayoutInflate) != null) {
                                                        i = R.id.tvBirth;
                                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBirth, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt2 != null) {
                                                            i = R.id.tv_complete_information_title;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_complete_information_title, constraintLayoutInflate) != null) {
                                                                i = R.id.tvRegion;
                                                                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvRegion, constraintLayoutInflate);
                                                                if (marqueeTextViewIcdkqoxt != null) {
                                                                    i = R.id.vapSetSex;
                                                                    VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vapSetSex, constraintLayoutInflate);
                                                                    if (vapAnimViewIcdkqoxt != null) {
                                                                        return new iacyqpot.irdyhqob(constraintLayoutInflate, textViewIcdkqoxt, constraintLayoutIcdkqoxt, editTextIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, radioButtonIcdkqoxt, radioButtonIcdkqoxt2, radioGroupIcdkqoxt, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt, vapAnimViewIcdkqoxt);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        mdkepoxu(true);
        adynwesg().rmykpgbt.setLoop(Integer.MAX_VALUE);
        adynwesg().rmykpgbt.rmdnweqx(this.vrmdykex);
        dkqsgfxu().vrmdykex(this.rmykpgbt);
        iacyqpot.irdyhqob irdyhqobVarAdynwesg = adynwesg();
        irdyhqobVarAdynwesg.rayksgxt.setHint(dkqsgfxu().vrdkhpbx);
        adynwesg().ikhwpfjl.setSelected(false);
        adynwesg().vrmdykex.setSelected(true);
        dkqsgfxu().cmdkheqj.adhwqgfj(this, new ivramyku(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                ImageView imageView = this.rayksgxt.adynwesg().ivramyku;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.imgAvatar");
                float f = 90;
                myweqsfj.cmdkheqj(imageView, str, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().vrmdykex.adhwqgfj(this, new ivramyku(new rmykpgbt<Pair<? extends List<? extends SelectCountryBean>, ? extends Integer>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends List<? extends SelectCountryBean>, ? extends Integer> pair) {
                Integer num;
                int iIntValue;
                Pair<? extends List<? extends SelectCountryBean>, ? extends Integer> pair2 = pair;
                List list = (List) pair2.rayksgxt;
                if (list != null && (num = (Integer) pair2.ivramyku) != null && (iIntValue = num.intValue()) >= 0 && iIntValue < list.size()) {
                    iacyqpot.irdyhqob irdyhqobVarAdynwesg2 = this.rayksgxt.adynwesg();
                    String strVmkneqpo = ((SelectCountryBean) list.get(iIntValue)).vmkneqpo();
                    if (strVmkneqpo == null) {
                        strVmkneqpo = "";
                    }
                    irdyhqobVarAdynwesg2.rmdnweqx.setText(strVmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().irdyhqob.adhwqgfj(this, new ivramyku(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                this.rayksgxt.adynwesg().cmdkheqj.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SelectSexViewMode selectSexViewModeDkqsgfxu = dkqsgfxu();
        selectSexViewModeDkqsgfxu.ihpsofjb.adhwqgfj(this, new ivramyku(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SelectSexViewMode selectSexViewModeDkqsgfxu2 = dkqsgfxu();
        selectSexViewModeDkqsgfxu2.rmykpgbt.adhwqgfj(this, new ivramyku(new rmykpgbt<SelectSexViewMode.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.SelectSexActivity$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SelectSexViewMode.vmkneqpo vmkneqpoVar) {
                SelectSexViewMode.vmkneqpo it = vmkneqpoVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof SelectSexViewMode.vmkneqpo.cmnpsoju;
                SelectSexActivity selectSexActivity = this.rayksgxt;
                if (z) {
                    com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(selectSexActivity, 1);
                    vrmdykexVar.adhwqgfj(((SelectSexViewMode.vmkneqpo.cmnpsoju) it).vmkneqpo);
                    vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                    vrmdykexVar.show();
                } else if (it instanceof SelectSexViewMode.vmkneqpo.C٠٠٧٨vmkneqpo) {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(((SelectSexViewMode.vmkneqpo.C٠٠٧٨vmkneqpo) it).vmkneqpo);
                } else if (it instanceof SelectSexViewMode.vmkneqpo.ameqpsol) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/login").navigation();
                    selectSexActivity.finish();
                } else if (it instanceof SelectSexViewMode.vmkneqpo.rayksgxt) {
                    selectSexActivity.rmdnweqx = true;
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/main").navigation();
                    selectSexActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        iacyqpot.irdyhqob irdyhqobVarAdynwesg = adynwesg();
        final int i = 0;
        irdyhqobVarAdynwesg.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.irdyhqob
            public final /* synthetic */ SelectSexActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws NullPointerException {
                SelectSexActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = SelectSexActivity.vrdkhpbx;
                        SelectSexActivity this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        cmdkheqj.cmnpsoju(this$1, 1, true, 1, (ArrayList) null, true, false, 1.0f, 1.0f, 400, 400, new SelectSexActivity.vmkneqpo(this$1.dkqsgfxu()), 24704);
                        break;
                    case 1:
                        int i3 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.cmdkheqj == null) {
                            com.example.common.view.dialog.cmnpsoju cmnpsojuVar = new com.example.common.view.dialog.cmnpsoju(this$0);
                            this$0.cmdkheqj = cmnpsojuVar;
                            cmnpsojuVar.ihpsofjb = this$0.new cmnpsoju();
                        }
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar2 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar2);
                        int i4 = this$0.dkqsgfxu().ivramyku;
                        int i5 = this$0.dkqsgfxu().adhwqgfj;
                        int i6 = this$0.dkqsgfxu().ikhwpfjl;
                        cmnpsojuVar2.cmdkheqj = i4;
                        cmnpsojuVar2.rmdnweqx = i5;
                        cmnpsojuVar2.rmykpgbt = i6;
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar3 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar3);
                        cmnpsojuVar3.show();
                        break;
                    case 2:
                        int i7 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_login/dialog/select_country_dialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_login/dialog/select_country_dialog", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "/module_login/dialog/select_country_dialog");
                        }
                        break;
                    case 3:
                        int i8 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().irdyhqob();
                        break;
                    default:
                        int i9 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        iacyqpot.irdyhqob irdyhqobVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        irdyhqobVarAdynwesg2.cmdkheqj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.irdyhqob
            public final /* synthetic */ SelectSexActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws NullPointerException {
                SelectSexActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = SelectSexActivity.vrdkhpbx;
                        SelectSexActivity this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        cmdkheqj.cmnpsoju(this$1, 1, true, 1, (ArrayList) null, true, false, 1.0f, 1.0f, 400, 400, new SelectSexActivity.vmkneqpo(this$1.dkqsgfxu()), 24704);
                        break;
                    case 1:
                        int i4 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.cmdkheqj == null) {
                            com.example.common.view.dialog.cmnpsoju cmnpsojuVar = new com.example.common.view.dialog.cmnpsoju(this$0);
                            this$0.cmdkheqj = cmnpsojuVar;
                            cmnpsojuVar.ihpsofjb = this$0.new cmnpsoju();
                        }
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar2 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar2);
                        int i5 = this$0.dkqsgfxu().ivramyku;
                        int i6 = this$0.dkqsgfxu().adhwqgfj;
                        int i7 = this$0.dkqsgfxu().ikhwpfjl;
                        cmnpsojuVar2.cmdkheqj = i5;
                        cmnpsojuVar2.rmdnweqx = i6;
                        cmnpsojuVar2.rmykpgbt = i7;
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar3 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar3);
                        cmnpsojuVar3.show();
                        break;
                    case 2:
                        int i8 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_login/dialog/select_country_dialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_login/dialog/select_country_dialog", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "/module_login/dialog/select_country_dialog");
                        }
                        break;
                    case 3:
                        int i9 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().irdyhqob();
                        break;
                    default:
                        int i10 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        iacyqpot.irdyhqob irdyhqobVarAdynwesg3 = adynwesg();
        final int i3 = 2;
        irdyhqobVarAdynwesg3.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.irdyhqob
            public final /* synthetic */ SelectSexActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws NullPointerException {
                SelectSexActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = SelectSexActivity.vrdkhpbx;
                        SelectSexActivity this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        cmdkheqj.cmnpsoju(this$1, 1, true, 1, (ArrayList) null, true, false, 1.0f, 1.0f, 400, 400, new SelectSexActivity.vmkneqpo(this$1.dkqsgfxu()), 24704);
                        break;
                    case 1:
                        int i5 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.cmdkheqj == null) {
                            com.example.common.view.dialog.cmnpsoju cmnpsojuVar = new com.example.common.view.dialog.cmnpsoju(this$0);
                            this$0.cmdkheqj = cmnpsojuVar;
                            cmnpsojuVar.ihpsofjb = this$0.new cmnpsoju();
                        }
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar2 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar2);
                        int i6 = this$0.dkqsgfxu().ivramyku;
                        int i7 = this$0.dkqsgfxu().adhwqgfj;
                        int i8 = this$0.dkqsgfxu().ikhwpfjl;
                        cmnpsojuVar2.cmdkheqj = i6;
                        cmnpsojuVar2.rmdnweqx = i7;
                        cmnpsojuVar2.rmykpgbt = i8;
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar3 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar3);
                        cmnpsojuVar3.show();
                        break;
                    case 2:
                        int i9 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_login/dialog/select_country_dialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_login/dialog/select_country_dialog", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "/module_login/dialog/select_country_dialog");
                        }
                        break;
                    case 3:
                        int i10 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().irdyhqob();
                        break;
                    default:
                        int i11 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        iacyqpot.irdyhqob irdyhqobVarAdynwesg4 = adynwesg();
        final int i4 = 3;
        irdyhqobVarAdynwesg4.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.irdyhqob
            public final /* synthetic */ SelectSexActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws NullPointerException {
                SelectSexActivity this$0 = this.ivramyku;
                switch (i4) {
                    case 0:
                        int i5 = SelectSexActivity.vrdkhpbx;
                        SelectSexActivity this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        cmdkheqj.cmnpsoju(this$1, 1, true, 1, (ArrayList) null, true, false, 1.0f, 1.0f, 400, 400, new SelectSexActivity.vmkneqpo(this$1.dkqsgfxu()), 24704);
                        break;
                    case 1:
                        int i6 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.cmdkheqj == null) {
                            com.example.common.view.dialog.cmnpsoju cmnpsojuVar = new com.example.common.view.dialog.cmnpsoju(this$0);
                            this$0.cmdkheqj = cmnpsojuVar;
                            cmnpsojuVar.ihpsofjb = this$0.new cmnpsoju();
                        }
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar2 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar2);
                        int i7 = this$0.dkqsgfxu().ivramyku;
                        int i8 = this$0.dkqsgfxu().adhwqgfj;
                        int i9 = this$0.dkqsgfxu().ikhwpfjl;
                        cmnpsojuVar2.cmdkheqj = i7;
                        cmnpsojuVar2.rmdnweqx = i8;
                        cmnpsojuVar2.rmykpgbt = i9;
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar3 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar3);
                        cmnpsojuVar3.show();
                        break;
                    case 2:
                        int i10 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_login/dialog/select_country_dialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_login/dialog/select_country_dialog", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "/module_login/dialog/select_country_dialog");
                        }
                        break;
                    case 3:
                        int i11 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().irdyhqob();
                        break;
                    default:
                        int i12 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        iacyqpot.irdyhqob irdyhqobVarAdynwesg5 = adynwesg();
        final int i5 = 4;
        irdyhqobVarAdynwesg5.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.irdyhqob
            public final /* synthetic */ SelectSexActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws NullPointerException {
                SelectSexActivity this$0 = this.ivramyku;
                switch (i5) {
                    case 0:
                        int i6 = SelectSexActivity.vrdkhpbx;
                        SelectSexActivity this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        cmdkheqj.cmnpsoju(this$1, 1, true, 1, (ArrayList) null, true, false, 1.0f, 1.0f, 400, 400, new SelectSexActivity.vmkneqpo(this$1.dkqsgfxu()), 24704);
                        break;
                    case 1:
                        int i7 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.cmdkheqj == null) {
                            com.example.common.view.dialog.cmnpsoju cmnpsojuVar = new com.example.common.view.dialog.cmnpsoju(this$0);
                            this$0.cmdkheqj = cmnpsojuVar;
                            cmnpsojuVar.ihpsofjb = this$0.new cmnpsoju();
                        }
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar2 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar2);
                        int i8 = this$0.dkqsgfxu().ivramyku;
                        int i9 = this$0.dkqsgfxu().adhwqgfj;
                        int i10 = this$0.dkqsgfxu().ikhwpfjl;
                        cmnpsojuVar2.cmdkheqj = i8;
                        cmnpsojuVar2.rmdnweqx = i9;
                        cmnpsojuVar2.rmykpgbt = i10;
                        com.example.common.view.dialog.cmnpsoju cmnpsojuVar3 = this$0.cmdkheqj;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar3);
                        cmnpsojuVar3.show();
                        break;
                    case 2:
                        int i11 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_login/dialog/select_country_dialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_login/dialog/select_country_dialog", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, "/module_login/dialog/select_country_dialog");
                        }
                        break;
                    case 3:
                        int i12 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().irdyhqob();
                        break;
                    default:
                        int i13 = SelectSexActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                }
            }
        });
        iacyqpot.irdyhqob irdyhqobVarAdynwesg6 = adynwesg();
        irdyhqobVarAdynwesg6.irdyhqob.setOnCheckedChangeListener(new com.showroom.ui.dialog.ameqpsol(this, i5));
        getOnBackPressedDispatcher().vmkneqpo(this, new ameqpsol());
        iacyqpot.irdyhqob irdyhqobVarAdynwesg7 = adynwesg();
        irdyhqobVarAdynwesg7.rayksgxt.addTextChangedListener(new rayksgxt());
    }

    public static final class vmkneqpo implements com.example.common.utils.pictureSelector.irdyhqob<com.example.common.utils.pictureSelector.ivramyku> {
        public final WeakReference<SelectSexViewMode> rayksgxt;

        public vmkneqpo(SelectSexViewMode viewMode) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewMode, "viewMode");
            this.rayksgxt = new WeakReference<>(viewMode);
        }

        public final void ameqpsol(ArrayList<com.example.common.utils.pictureSelector.ivramyku> arrayList) {
            com.example.common.utils.pictureSelector.ivramyku ivramykuVar;
            SelectSexViewMode selectSexViewMode = (SelectSexViewMode) this.rayksgxt.get();
            if (selectSexViewMode == null || (ivramykuVar = (com.example.common.utils.pictureSelector.ivramyku) kotlin.collections.neqsfblt.rmkwqpsb(arrayList)) == null) {
                return;
            }
            selectSexViewMode.rmdnweqx = ivramykuVar;
            String str = (!ivramykuVar.cdhnwfbx || rachnptu.rmdnweqx(ivramykuVar.ikhwpfjl, "image/gif", true)) ? ivramykuVar.cmnpsoju : ivramykuVar.rayksgxt;
            selectSexViewMode.adhwqgfj(str);
        }

        public final void vmkneqpo() {
        }
    }

    public static final class rayksgxt implements TextWatcher {
        public rayksgxt() {
        }

        public final void afterTextChanged(Editable editable) {
            SelectSexActivity selectSexActivity = SelectSexActivity.this;
            if (editable == null || editable.length() <= 0) {
                int i = SelectSexActivity.vrdkhpbx;
                selectSexActivity.dkqsgfxu().vrmdykex(selectSexActivity.adynwesg().rayksgxt.getHint().toString());
            } else {
                int i2 = SelectSexActivity.vrdkhpbx;
                selectSexActivity.dkqsgfxu().vrmdykex(editable.toString());
            }
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}