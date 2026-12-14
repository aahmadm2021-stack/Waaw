package com.voiceroom.ui.activity.cp;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment;
import com.voiceroom.ui.fragment.cp.CPDetailNoCPFragment;
import com.voiceroom.ui.viewmodel.cp.CpDetailViewModel;
import irckwqgf.rmykpgbt;
import ivdyfjbu.vmkneqpo;
import java.util.Arrays;
import kotlin.cmnpsoju;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.rayksgxt;
import rcmqpgjt.ivmyhnfx;
import rdywejbl.adhwqgfj;
import rykwsojt.cmhnepox;

public final class CPDetailActivity extends BaseActivity<cmhnepox> {
    public final ViewModelLazy cmdkheqj;
    public String rmdnweqx;
    public final rayksgxt vrmdykex = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<CPDetailHadCPFragment>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$cpDetailHadCPFragment$2
        @Override // irckwqgf.vmkneqpo
        public final CPDetailHadCPFragment invoke() {
            return new CPDetailHadCPFragment();
        }
    });
    public final rayksgxt irdyhqob = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<CPDetailNoCPFragment>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$cpDetailNoCPFragment$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final CPDetailNoCPFragment invoke() {
            CPDetailNoCPFragment cPDetailNoCPFragment = new CPDetailNoCPFragment();
            String stringExtra = this.rayksgxt.getIntent().getStringExtra("userId");
            if (stringExtra != null) {
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (!stringExtra.equals(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("enterUserId", stringExtra);
                    cPDetailNoCPFragment.setArguments(bundle);
                }
            }
            return cPDetailNoCPFragment;
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public CPDetailActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.cmdkheqj = new ViewModelLazy(ircmdwst.vmkneqpo(CpDetailViewModel.class), new irckwqgf.vmkneqpo<androidx.lifecycle.cmhnepox>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final androidx.lifecycle.cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final vmkneqpo invoke() {
                vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        adhwqgfj adhwqgfjVarRachnptu = adhwqgfj.rachnptu(this);
        cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vrdkhpbx.rayksgxt = rykwepso.vmkneqpo.getColor(adhwqgfjVarRachnptu.rayksgxt, R.color.transparent);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.voiceroom_cp_detail_bg);
        adhwqgfjVarRachnptu.rmdnweqx(false);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ViewModelLazy viewModelLazy = this.cmdkheqj;
        CpDetailViewModel cpDetailViewModel = (CpDetailViewModel) viewModelLazy.getValue();
        String str = this.rmdnweqx;
        if (str != null) {
            cpDetailViewModel.rmykpgbt = str;
        }
        ((CpDetailViewModel) viewModelLazy.getValue()).ivramyku();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_cp_detail, (ViewGroup) null, false);
        int i = R.id.fl_fragment_content;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_fragment_content, constraintLayoutInflate) != null) {
            i = R.id.iv_back;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_rule;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_rule, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    return new cmhnepox(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        if (this.rmdnweqx == null) {
            finish();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$initListener$1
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$initListener$2
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
                if (str == null) {
                    str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
                    Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
                    if (context == null) {
                        cdhnwfbx.vrdkhpbx("sContext");
                        throw null;
                    }
                    SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                    cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
                    String string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
                    if (string != null) {
                        str = string;
                    }
                    com.example.module_net.http.vmkneqpo.cmnpsoju = str;
                }
                vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", str.concat("rules/cp.html"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ViewModelLazy viewModelLazy = this.cmdkheqj;
        ((CpDetailViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ivmyhnfx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivmyhnfx ivmyhnfxVar) {
                ivmyhnfx ivmyhnfxVar2 = ivmyhnfxVar;
                String strCmdkheqj = ivmyhnfxVar2 != null ? ivmyhnfxVar2.cmdkheqj() : null;
                rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(strCmdkheqj, "YES");
                CPDetailActivity cPDetailActivity = this.rayksgxt;
                Fragment fragment = zVmkneqpo ? (CPDetailHadCPFragment) cPDetailActivity.vrmdykex.getValue() : (CPDetailNoCPFragment) cPDetailActivity.irdyhqob.getValue();
                FragmentManager supportFragmentManager = cPDetailActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                vmkneqpoVar.ikhwpfjl(R.id.fl_fragment_content, fragment, (String) null);
                vmkneqpoVar.vrdkhpbx();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        CpDetailViewModel cpDetailViewModel = (CpDetailViewModel) viewModelLazy.getValue();
        cpDetailViewModel.cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.cp.CPDetailActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}