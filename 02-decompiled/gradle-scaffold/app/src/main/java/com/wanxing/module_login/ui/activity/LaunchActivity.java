package com.wanxing.module_login.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.os.Process;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ivmyhnfx;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.vap.VapAnimView;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.wanxing.module_login.ui.viewmodel.LaunchViewModel;
import iacyqpot.rmdnweqx;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.ivhgbltu;
import rcmqpgjt.rmkwqpsb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: celebrityGift1, celebrityGift2, celebrityGift3, voiceroom
 */

public final class LaunchActivity extends BaseActivity<iacyqpot.ivramyku> {
    public static final /* synthetic */ int ihpsofjb = 0;
    public final ViewModelLazy cmdkheqj;
    public akeqsjxt.cmnpsoju rmdnweqx;
    public rmdnweqx rmykpgbt;
    public final String vrmdykex = "launch_start_waaw.mp4";
    public final int irdyhqob = 1001;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public LaunchActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.cmdkheqj = new ViewModelLazy(ircmdwst.vmkneqpo(LaunchViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_login.ui.activity.LaunchActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_login.ui.activity.LaunchActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_login.ui.activity.LaunchActivity$special$$inlined$viewModels$default$3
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

    public final LaunchViewModel dkqsgfxu() {
        return (LaunchViewModel) this.cmdkheqj.getValue();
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
        Log.i("SpInitTrace", "LaunchActivity.initData pid=" + Process.myPid() + " thread=" + Thread.currentThread().getName() + " app=" + System.identityHashCode(getApplication()));
        dkqsgfxu().ivramyku();
        dkqsgfxu().rayksgxt();
    }

    public final void ircdkpjt() {
        akeqsjxt.cmnpsoju cmnpsojuVar = this.rmdnweqx;
        ConstraintLayout constraintLayout = cmnpsojuVar != null ? cmnpsojuVar.ameqpsol : null;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        rmdnweqx rmdnweqxVar = this.rmykpgbt;
        ConstraintLayout constraintLayout2 = rmdnweqxVar != null ? rmdnweqxVar.vmkneqpo : null;
        if (constraintLayout2 == null) {
            return;
        }
        constraintLayout2.setVisibility(8);
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (this.irdyhqob == i && i2 == -1) {
            if (cdhnwfbx.vmkneqpo(intent != null ? Boolean.valueOf(intent.getBooleanExtra("isGoMain", false)) : null, Boolean.TRUE)) {
                dkqsgfxu().adhwqgfj();
            }
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        adynwesg().ikhwpfjl.setAnimListener((rdyhnpjl.vmkneqpo) null);
        adynwesg().ikhwpfjl.ikhwpfjl();
        akeqsjxt.cmnpsoju cmnpsojuVar = this.rmdnweqx;
        if (cmnpsojuVar != null && (imageView3 = cmnpsojuVar.ivramyku) != null) {
            myweqsfj.cmnpsoju(imageView3);
        }
        akeqsjxt.cmnpsoju cmnpsojuVar2 = this.rmdnweqx;
        if (cmnpsojuVar2 != null && (imageView2 = cmnpsojuVar2.rayksgxt) != null) {
            myweqsfj.cmnpsoju(imageView2);
        }
        akeqsjxt.cmnpsoju cmnpsojuVar3 = this.rmdnweqx;
        if (cmnpsojuVar3 != null && (imageView = cmnpsojuVar3.adhwqgfj) != null) {
            myweqsfj.cmnpsoju(imageView);
        }
        super.onDestroy();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_login_activity_launch, (ViewGroup) null, false);
        int i = R.id.cl_jump;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_jump, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.imgLaunch;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgLaunch, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.stubCelebrityGiftTopRank;
                ViewStub viewStubIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.stubCelebrityGiftTopRank, constraintLayoutInflate);
                if (viewStubIcdkqoxt != null) {
                    i = R.id.stubRechargeRank;
                    ViewStub viewStubIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.stubRechargeRank, constraintLayoutInflate);
                    if (viewStubIcdkqoxt2 != null) {
                        i = R.id.tv_jump_time;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_jump_time, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.vapLaunch;
                            VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vapLaunch, constraintLayoutInflate);
                            if (vapAnimViewIcdkqoxt != null) {
                                return new iacyqpot.ivramyku(constraintLayoutInflate, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, viewStubIcdkqoxt, viewStubIcdkqoxt2, textViewIcdkqoxt, vapAnimViewIcdkqoxt);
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
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        iacyqpot.ivramyku ivramykuVarAdynwesg = adynwesg();
        final int i = 0;
        ivramykuVarAdynwesg.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.vmkneqpo
            public final /* synthetic */ LaunchActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String strIrdyhqob;
                LaunchActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = LaunchActivity.ihpsofjb;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        LaunchViewModel launchViewModelDkqsgfxu = this$0.dkqsgfxu();
                        ivhgbltu ivhgbltuVar = launchViewModelDkqsgfxu.adhwqgfj;
                        if (ivhgbltuVar != null && (strIrdyhqob = ivhgbltuVar.irdyhqob()) != null) {
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (strIrdyhqob.equals("YES")) {
                                launchViewModelDkqsgfxu.ikhwpfjl = true;
                                launchViewModelDkqsgfxu.adhwqgfj();
                            }
                            break;
                        }
                        break;
                    default:
                        int i3 = LaunchActivity.ihpsofjb;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().adhwqgfj();
                        break;
                }
            }
        });
        iacyqpot.ivramyku ivramykuVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        ivramykuVarAdynwesg2.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_login.ui.activity.vmkneqpo
            public final /* synthetic */ LaunchActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String strIrdyhqob;
                LaunchActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = LaunchActivity.ihpsofjb;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        LaunchViewModel launchViewModelDkqsgfxu = this$0.dkqsgfxu();
                        ivhgbltu ivhgbltuVar = launchViewModelDkqsgfxu.adhwqgfj;
                        if (ivhgbltuVar != null && (strIrdyhqob = ivhgbltuVar.irdyhqob()) != null) {
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (strIrdyhqob.equals("YES")) {
                                launchViewModelDkqsgfxu.ikhwpfjl = true;
                                launchViewModelDkqsgfxu.adhwqgfj();
                            }
                            break;
                        }
                        break;
                    default:
                        int i4 = LaunchActivity.ihpsofjb;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().adhwqgfj();
                        break;
                }
            }
        });
        LaunchViewModel launchViewModelDkqsgfxu = dkqsgfxu();
        launchViewModelDkqsgfxu.ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<LaunchViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_login.ui.activity.LaunchActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(LaunchViewModel.cmnpsoju cmnpsojuVar) throws NullPointerException {
                rmkwqpsb rmkwqpsbVar;
                rmkwqpsb rmkwqpsbVar2;
                rmkwqpsb rmkwqpsbVar3;
                rmkwqpsb rmkwqpsbVar4;
                LaunchViewModel.cmnpsoju result = cmnpsojuVar;
                cdhnwfbx.adhwqgfj(result, "result");
                boolean z = result instanceof LaunchViewModel.cmnpsoju.ivramyku;
                LaunchActivity launchActivity = this.rayksgxt;
                if (z) {
                    LaunchViewModel.cmnpsoju.ivramyku ivramykuVar = (LaunchViewModel.cmnpsoju.ivramyku) result;
                    int i3 = LaunchActivity.ihpsofjb;
                    launchActivity.ircdkpjt();
                    akeqsjxt.cmnpsoju cmnpsojuVar2 = launchActivity.rmdnweqx;
                    if (cmnpsojuVar2 == null) {
                        ConstraintLayout constraintLayoutInflate = launchActivity.adynwesg().ivramyku.inflate();
                        ConstraintLayout constraintLayout = constraintLayoutInflate;
                        int i4 = R.id.iv_avatar;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i4 = R.id.iv_frame;
                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_frame, constraintLayoutInflate);
                            if (imageViewIcdkqoxt2 != null) {
                                i4 = R.id.iv_user_recharge_picture;
                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_recharge_picture, constraintLayoutInflate);
                                if (imageViewIcdkqoxt3 != null) {
                                    i4 = R.id.tv_customized_str;
                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_customized_str, constraintLayoutInflate);
                                    if (marqueeTextViewIcdkqoxt != null) {
                                        i4 = R.id.tv_user_recharge_name;
                                        MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_recharge_name, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt2 != null) {
                                            akeqsjxt.cmnpsoju cmnpsojuVar3 = new akeqsjxt.cmnpsoju(constraintLayout, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2);
                                            launchActivity.rmdnweqx = cmnpsojuVar3;
                                            cmnpsojuVar2 = cmnpsojuVar3;
                                        }
                                    }
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i4)));
                    }
                    cmnpsojuVar2.ameqpsol.setVisibility(0);
                    launchActivity.adynwesg().ikhwpfjl.setVisibility(8);
                    launchActivity.adynwesg().cmnpsoju.setVisibility(0);
                    launchActivity.adynwesg().ameqpsol.setVisibility(8);
                    ivhgbltu ivhgbltuVar = ivramykuVar.vmkneqpo;
                    String strAdhwqgfj = ivhgbltuVar.adhwqgfj();
                    if (strAdhwqgfj == null) {
                        strAdhwqgfj = "";
                    }
                    if (strAdhwqgfj.length() > 0) {
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        rcmdsgjl.irdyhqob(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), strAdhwqgfj, iramdesf.vmkneqpo(180), iramdesf.vmkneqpo(371));
                    }
                    float f = 180;
                    rcmdsgjl.ikhwpfjl(cmnpsojuVar2.ivramyku, strAdhwqgfj, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(370), 0, (Integer) null, false, 2016);
                    List listRayksgxt = ivhgbltuVar.rayksgxt();
                    if (listRayksgxt != null && (rmkwqpsbVar4 = (rmkwqpsb) kotlin.collections.neqsfblt.rmkwqpsb(listRayksgxt)) != null) {
                        ImageView imageView = cmnpsojuVar2.adhwqgfj;
                        String strVmkneqpo = rmkwqpsbVar4.vmkneqpo();
                        if (strVmkneqpo == null) {
                            strVmkneqpo = "";
                        }
                        float f2 = 110;
                        myweqsfj.cmdkheqj(imageView, strVmkneqpo, iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                        ImageView imageView2 = cmnpsojuVar2.rayksgxt;
                        String strRayksgxt = rmkwqpsbVar4.rayksgxt();
                        if (strRayksgxt == null) {
                            strRayksgxt = "";
                        }
                        myweqsfj.rmykpgbt(imageView2, strRayksgxt, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(153), 0);
                        CharSequence charSequenceIvramyku = rmkwqpsbVar4.ivramyku();
                        cmnpsojuVar2.cmnpsoju.setText(charSequenceIvramyku != null ? charSequenceIvramyku : "");
                    }
                    String strVmkneqpo2 = ivhgbltuVar.vmkneqpo();
                    MarqueeTextView marqueeTextView = cmnpsojuVar2.ikhwpfjl;
                    marqueeTextView.setText(strVmkneqpo2);
                    marqueeTextView.setVisibility(ivhgbltuVar.vmkneqpo() == null ? 8 : 0);
                } else if (result instanceof LaunchViewModel.cmnpsoju.rayksgxt) {
                    LaunchViewModel.cmnpsoju.rayksgxt rayksgxtVar = (LaunchViewModel.cmnpsoju.rayksgxt) result;
                    int i5 = LaunchActivity.ihpsofjb;
                    launchActivity.ircdkpjt();
                    rmdnweqx rmdnweqxVar = launchActivity.rmykpgbt;
                    if (rmdnweqxVar == null) {
                        ConstraintLayout constraintLayoutInflate2 = launchActivity.adynwesg().rayksgxt.inflate();
                        int i6 = R.id.celebrityFrame;
                        ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.celebrityFrame, constraintLayoutInflate2);
                        if (imageViewIcdkqoxt4 != null) {
                            i6 = R.id.celebrityGift1;
                            ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.celebrityGift1, constraintLayoutInflate2);
                            if (imageViewIcdkqoxt5 != null) {
                                i6 = R.id.celebrityGift2;
                                ImageView imageViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.celebrityGift2, constraintLayoutInflate2);
                                if (imageViewIcdkqoxt6 != null) {
                                    i6 = R.id.celebrityGift3;
                                    ImageView imageViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.celebrityGift3, constraintLayoutInflate2);
                                    if (imageViewIcdkqoxt7 != null) {
                                        i6 = R.id.celebrityHead1;
                                        ImageView imageViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.celebrityHead1, constraintLayoutInflate2);
                                        if (imageViewIcdkqoxt8 != null) {
                                            i6 = R.id.celebrityHead2;
                                            ImageView imageViewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.celebrityHead2, constraintLayoutInflate2);
                                            if (imageViewIcdkqoxt9 != null) {
                                                i6 = R.id.celebrityHead3;
                                                ImageView imageViewIcdkqoxt10 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.celebrityHead3, constraintLayoutInflate2);
                                                if (imageViewIcdkqoxt10 != null) {
                                                    ConstraintLayout constraintLayout2 = constraintLayoutInflate2;
                                                    i6 = R.id.ivCelebrityGiftTopRankBg;
                                                    ImageView imageViewIcdkqoxt11 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivCelebrityGiftTopRankBg, constraintLayoutInflate2);
                                                    if (imageViewIcdkqoxt11 != null) {
                                                        rmdnweqx rmdnweqxVar2 = new rmdnweqx(constraintLayout2, imageViewIcdkqoxt4, imageViewIcdkqoxt5, imageViewIcdkqoxt6, imageViewIcdkqoxt7, imageViewIcdkqoxt8, imageViewIcdkqoxt9, imageViewIcdkqoxt10, imageViewIcdkqoxt11);
                                                        launchActivity.rmykpgbt = rmdnweqxVar2;
                                                        rmdnweqxVar = rmdnweqxVar2;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate2.getResources().getResourceName(i6)));
                    }
                    rmdnweqxVar.vmkneqpo.setVisibility(0);
                    launchActivity.adynwesg().ikhwpfjl.setVisibility(8);
                    launchActivity.adynwesg().cmnpsoju.setVisibility(0);
                    launchActivity.adynwesg().ameqpsol.setVisibility(8);
                    ivhgbltu ivhgbltuVar2 = rayksgxtVar.vmkneqpo;
                    String strAdhwqgfj2 = ivhgbltuVar2.adhwqgfj();
                    if (strAdhwqgfj2 == null) {
                        strAdhwqgfj2 = "";
                    }
                    if (strAdhwqgfj2.length() > 0) {
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        rcmdsgjl.irdyhqob(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), strAdhwqgfj2, iramdesf.vmkneqpo(180), iramdesf.vmkneqpo(371));
                    }
                    rcmdsgjl.ikhwpfjl(rmdnweqxVar.irdyhqob, strAdhwqgfj2, iramdesf.vmkneqpo(180), iramdesf.vmkneqpo(370), 0, (Integer) null, false, 2016);
                    List listRayksgxt2 = ivhgbltuVar2.rayksgxt();
                    if (listRayksgxt2 != null && (rmkwqpsbVar3 = (rmkwqpsb) kotlin.collections.neqsfblt.ivhgbltu(listRayksgxt2, 0)) != null) {
                        ImageView imageView3 = rmdnweqxVar.ameqpsol;
                        String strAmeqpsol = rmkwqpsbVar3.ameqpsol();
                        if (strAmeqpsol == null) {
                            strAmeqpsol = "";
                        }
                        float f3 = 92;
                        myweqsfj.rmykpgbt(imageView3, strAmeqpsol, iramdesf.vmkneqpo(f3), iramdesf.vmkneqpo(f3), 0);
                        ImageView imageView4 = rmdnweqxVar.adhwqgfj;
                        String strVmkneqpo3 = rmkwqpsbVar3.vmkneqpo();
                        if (strVmkneqpo3 == null) {
                            strVmkneqpo3 = "";
                        }
                        float f4 = 62;
                        myweqsfj.cmdkheqj(imageView4, strVmkneqpo3, iramdesf.vmkneqpo(f4), iramdesf.vmkneqpo(f4));
                    }
                    List listRayksgxt3 = ivhgbltuVar2.rayksgxt();
                    if (listRayksgxt3 != null && (rmkwqpsbVar2 = (rmkwqpsb) kotlin.collections.neqsfblt.ivhgbltu(listRayksgxt3, 1)) != null) {
                        ImageView imageView5 = rmdnweqxVar.rayksgxt;
                        String strAmeqpsol2 = rmkwqpsbVar2.ameqpsol();
                        if (strAmeqpsol2 == null) {
                            strAmeqpsol2 = "";
                        }
                        myweqsfj.rmykpgbt(imageView5, strAmeqpsol2, iramdesf.vmkneqpo(72), iramdesf.vmkneqpo(67), 0);
                        ImageView imageView6 = rmdnweqxVar.ikhwpfjl;
                        String strVmkneqpo4 = rmkwqpsbVar2.vmkneqpo();
                        if (strVmkneqpo4 == null) {
                            strVmkneqpo4 = "";
                        }
                        float f5 = 48;
                        myweqsfj.cmdkheqj(imageView6, strVmkneqpo4, iramdesf.vmkneqpo(f5), iramdesf.vmkneqpo(f5));
                    }
                    List listRayksgxt4 = ivhgbltuVar2.rayksgxt();
                    if (listRayksgxt4 != null && (rmkwqpsbVar = (rmkwqpsb) kotlin.collections.neqsfblt.ivhgbltu(listRayksgxt4, 2)) != null) {
                        ImageView imageView7 = rmdnweqxVar.ivramyku;
                        String strAmeqpsol3 = rmkwqpsbVar.ameqpsol();
                        if (strAmeqpsol3 == null) {
                            strAmeqpsol3 = "";
                        }
                        myweqsfj.rmykpgbt(imageView7, strAmeqpsol3, iramdesf.vmkneqpo(72), iramdesf.vmkneqpo(67), 0);
                        ImageView imageView8 = rmdnweqxVar.vrmdykex;
                        CharSequence charSequenceVmkneqpo = rmkwqpsbVar.vmkneqpo();
                        CharSequence charSequence = charSequenceVmkneqpo != null ? charSequenceVmkneqpo : "";
                        float f6 = 48;
                        myweqsfj.cmdkheqj(imageView8, charSequence, iramdesf.vmkneqpo(f6), iramdesf.vmkneqpo(f6));
                    }
                    myweqsfj.rmykpgbt(rmdnweqxVar.cmnpsoju, ivhgbltuVar2.cmnpsoju(), iramdesf.vmkneqpo(177), iramdesf.vmkneqpo(155), 0);
                } else if (result instanceof LaunchViewModel.cmnpsoju.ameqpsol) {
                    int i7 = LaunchActivity.ihpsofjb;
                    launchActivity.ircdkpjt();
                    launchActivity.adynwesg().ikhwpfjl.setVisibility(8);
                    launchActivity.adynwesg().cmnpsoju.setVisibility(0);
                    launchActivity.adynwesg().ameqpsol.setVisibility(0);
                    myweqsfj.rmykpgbt(launchActivity.adynwesg().ameqpsol, ((LaunchViewModel.cmnpsoju.ameqpsol) result).vmkneqpo.adhwqgfj(), iramdesf.vmkneqpo(180), iramdesf.vmkneqpo(371), 0);
                } else if (result instanceof LaunchViewModel.cmnpsoju.C٠٠٧٥cmnpsoju) {
                    launchActivity.adynwesg().ikhwpfjl.setVisibility(0);
                    launchActivity.adynwesg().ikhwpfjl.setLoop(1);
                    launchActivity.adynwesg().ikhwpfjl.rmdnweqx(launchActivity.vrmdykex);
                } else if (result instanceof LaunchViewModel.cmnpsoju.irdyhqob) {
                    launchActivity.adynwesg().adhwqgfj.setText(String.valueOf(((LaunchViewModel.cmnpsoju.irdyhqob) result).vmkneqpo));
                } else if (result instanceof LaunchViewModel.cmnpsoju.vmkneqpo) {
                    launchActivity.adynwesg().cmnpsoju.setVisibility(8);
                } else if (result instanceof LaunchViewModel.cmnpsoju.adhwqgfj) {
                    cmpsfbxt.vrmdykex.ivramyku("/module_login/activity/login").navigation(launchActivity, new cmnpsoju(launchActivity));
                    ivhgbltu ivhgbltuVar3 = ((LaunchViewModel.cmnpsoju.adhwqgfj) result).vmkneqpo;
                    if (ivhgbltuVar3 != null) {
                        rcmdsgjl.cmdkheqj(ivhgbltuVar3, launchActivity, true);
                    }
                } else if (result instanceof LaunchViewModel.cmnpsoju.ikhwpfjl) {
                    cmpsfbxt.vrmdykex.ihpsofjb("/module_login/activity/main");
                    ivhgbltu ivhgbltuVar4 = ((LaunchViewModel.cmnpsoju.ikhwpfjl) result).vmkneqpo;
                    if (ivhgbltuVar4 != null) {
                        rcmdsgjl.cmdkheqj(ivhgbltuVar4, launchActivity, true);
                    }
                    launchActivity.finish();
                } else if (result instanceof LaunchViewModel.cmnpsoju.vrmdykex) {
                    cmpsfbxt.vrmdykex.ivramyku("/module_login/activity/selectSex").navigation(launchActivity, new ameqpsol(launchActivity));
                    launchActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iacyqpot.ivramyku ivramykuVarAdynwesg3 = adynwesg();
        ivramykuVarAdynwesg3.ikhwpfjl.setAnimListener(new vmkneqpo());
    }

    public static final class vmkneqpo implements rdyhnpjl.vmkneqpo {
        public vmkneqpo() {
        }

        public final void cmnpsoju() {
            int i = LaunchActivity.ihpsofjb;
            LaunchActivity launchActivity = LaunchActivity.this;
            iacyqpot.ivramyku ivramykuVarAdynwesg = launchActivity.adynwesg();
            ivramykuVarAdynwesg.ikhwpfjl.post(new cmdkheqj(launchActivity, 12));
        }

        public final void onFinish() {
            int i = LaunchActivity.ihpsofjb;
            LaunchActivity launchActivity = LaunchActivity.this;
            iacyqpot.ivramyku ivramykuVarAdynwesg = launchActivity.adynwesg();
            ivramykuVarAdynwesg.ikhwpfjl.post(new cmdkheqj(launchActivity, 12));
        }

        public final void vmkneqpo() {
        }
    }
}