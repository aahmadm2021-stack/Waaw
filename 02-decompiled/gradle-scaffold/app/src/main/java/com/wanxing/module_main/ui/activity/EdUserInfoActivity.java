package com.wanxing.module_main.ui.activity;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.utils.iramdesf;
import com.example.common.widget.RoundImageView;
import com.example.common.widget.StatusBarView;
import com.example.module_net.response.UserBean;
import com.gyf.immersionbar.BarHide;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.ui.viewmodel.EdUserInfoViewModel;
import java.util.ArrayList;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Other-User / Visitor Perspective
 * Detected Roles: Other User / Visitor View
 * Domain Role Signals: voiceroom
 */

public final class EdUserInfoActivity extends BaseActivity<radynpso.neqsfblt> {
    public static final /* synthetic */ int irdyhqob = 0;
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

    public EdUserInfoActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(EdUserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.EdUserInfoActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.EdUserInfoActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.EdUserInfoActivity$special$$inlined$viewModels$default$3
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
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.rmdnweqx(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.vrdkhpbx.rayksgxt = rykwepso.vmkneqpo.getColor(adhwqgfjVarRachnptu.rayksgxt, R.color.transparent);
        adhwqgfjVarRachnptu.ikhwpfjl(BarHide.ikhwpfjl);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.color_f8f8f8);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((EdUserInfoViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<UserBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.EdUserInfoActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UserBean userBean) {
                UserBean userBean2 = userBean;
                RoundImageView roundImageView = this.rayksgxt.adynwesg().ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView, "mBinding.ivEdUserInfoAvatar");
                float f = 100;
                com.example.common.utils.myweqsfj.cmdkheqj(roundImageView, userBean2 != null ? userBean2.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_ed_user_info, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.fl_ed_user_info_back;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_ed_user_info_back, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_ed_user_info_avatar;
                RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ed_user_info_avatar, constraintLayoutInflate);
                if (roundImageViewIcdkqoxt != null) {
                    i = R.id.sbv_ed_user_info_bar;
                    StatusBarView statusBarViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_ed_user_info_bar, constraintLayoutInflate);
                    if (statusBarViewIcdkqoxt != null) {
                        return new radynpso.neqsfblt(constraintLayoutInflate, imageViewIcdkqoxt, roundImageViewIcdkqoxt, statusBarViewIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        adynwesg().rayksgxt.setBackgroundColor(getResources().getColor(R.color.color_white));
        RoundImageView roundImageView = adynwesg().ameqpsol;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        float f = 100;
        com.example.common.utils.myweqsfj.cmdkheqj(roundImageView, userBeanAmeqpsol != null ? userBeanAmeqpsol.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((EdUserInfoViewModel) viewModelLazy.getValue()).ivramyku.ihpsofjb(UserBean.vmkneqpo.ameqpsol());
        ((EdUserInfoViewModel) viewModelLazy.getValue()).ivramyku(null);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        radynpso.neqsfblt neqsfbltVarAdynwesg = adynwesg();
        final int i = 0;
        neqsfbltVarAdynwesg.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.cdhnwfbx
            public final /* synthetic */ EdUserInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        int i2 = EdUserInfoActivity.irdyhqob;
                        EdUserInfoActivity this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i3 = EdUserInfoActivity.irdyhqob;
                        final EdUserInfoActivity this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(this$1, 1, true, 1, (ArrayList) null, false, false, 0.0f, 0.0f, 400, 400, new com.example.common.utils.pictureSelector.irdyhqob<com.example.common.utils.pictureSelector.ivramyku>() { // from class: com.wanxing.module_main.ui.activity.EdUserInfoActivity$initListener$2$1
                            public final void ameqpsol(ArrayList<com.example.common.utils.pictureSelector.ivramyku> arrayList) {
                                com.example.common.utils.pictureSelector.ivramyku ivramykuVar = (com.example.common.utils.pictureSelector.ivramyku) kotlin.collections.neqsfblt.rmkwqpsb(arrayList);
                                if (ivramykuVar == null) {
                                    return;
                                }
                                EdUserInfoActivity edUserInfoActivity = this$1;
                                edUserInfoActivity.rmykpgbt(true);
                                kotlinx.coroutines.iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(edUserInfoActivity), null, null, new EdUserInfoActivity$initListener$2$1$onResult$1(ivramykuVar, edUserInfoActivity, null), 3);
                            }

                            public final void vmkneqpo() {
                            }
                        }, 29632);
                        break;
                }
            }
        });
        radynpso.neqsfblt neqsfbltVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        neqsfbltVarAdynwesg2.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.cdhnwfbx
            public final /* synthetic */ EdUserInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        int i3 = EdUserInfoActivity.irdyhqob;
                        EdUserInfoActivity this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i4 = EdUserInfoActivity.irdyhqob;
                        final EdUserInfoActivity this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(this$1, 1, true, 1, (ArrayList) null, false, false, 0.0f, 0.0f, 400, 400, new com.example.common.utils.pictureSelector.irdyhqob<com.example.common.utils.pictureSelector.ivramyku>() { // from class: com.wanxing.module_main.ui.activity.EdUserInfoActivity$initListener$2$1
                            public final void ameqpsol(ArrayList<com.example.common.utils.pictureSelector.ivramyku> arrayList) {
                                com.example.common.utils.pictureSelector.ivramyku ivramykuVar = (com.example.common.utils.pictureSelector.ivramyku) kotlin.collections.neqsfblt.rmkwqpsb(arrayList);
                                if (ivramykuVar == null) {
                                    return;
                                }
                                EdUserInfoActivity edUserInfoActivity = this$1;
                                edUserInfoActivity.rmykpgbt(true);
                                kotlinx.coroutines.iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(edUserInfoActivity), null, null, new EdUserInfoActivity$initListener$2$1$onResult$1(ivramykuVar, edUserInfoActivity, null), 3);
                            }

                            public final void vmkneqpo() {
                            }
                        }, 29632);
                        break;
                }
            }
        });
    }
}