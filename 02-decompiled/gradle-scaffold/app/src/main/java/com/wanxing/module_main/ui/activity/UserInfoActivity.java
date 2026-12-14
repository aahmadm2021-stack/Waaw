package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.gradientView.GradientView;
import com.example.module_net.response.UserBean;
import com.gyf.immersionbar.BarHide;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.ui.activity.UserInfoActivity.vmkneqpo;
import com.wanxing.module_main.ui.dialog.UserInfoMoreDialog;
import com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoHonorFragment;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.ivmyhnfx;
import vadyqpsf.idwesgbx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Dual-Mode (Self/Owner vs Other-User/Visitor)
 * Detected Roles: Self vs Other User (Owner vs Visitor)
 * Self / Owner View Signals: editProfile
 * Domain Role Signals: voiceroom
 */

public final class UserInfoActivity extends BaseActivity<idwesgbx> {
    public static final /* synthetic */ int rmykpgbt = 0;
    public UserInfoMoreDialog cmdkheqj;
    public int irdyhqob;
    public final String rmdnweqx = "UserInfoHonorFragment";
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public static final class vmkneqpo implements UserInfoMoreDialog.vmkneqpo {
        public vmkneqpo() {
        }

        @Override // com.wanxing.module_main.ui.dialog.UserInfoMoreDialog.vmkneqpo
        public final void vmkneqpo() {
            int i = UserInfoActivity.rmykpgbt;
            UserInfoActivity userInfoActivity = UserInfoActivity.this;
            iamdkhob.ivhgbltu ivhgbltuVar = (iamdkhob.ivhgbltu) userInfoActivity.dkqsgfxu().adhwqgfj.rayksgxt();
            if (ivhgbltuVar == null) {
                return;
            }
            iamdkhob.ivhgbltu ivhgbltuVar2 = (iamdkhob.ivhgbltu) userInfoActivity.dkqsgfxu().adhwqgfj.rayksgxt();
            boolean z = false;
            if (ivhgbltuVar2 != null && ivhgbltuVar2.ivramyku()) {
                z = true;
            }
            ivhgbltuVar.ikhwpfjl(!z);
        }
    }

    public UserInfoActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$special$$inlined$viewModels$default$3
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

    public final UserInfoViewModel dkqsgfxu() {
        return (UserInfoViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.color_user_info_bg_default);
        adhwqgfjVarRachnptu.ikhwpfjl(BarHide.ikhwpfjl);
        adhwqgfjVarRachnptu.cmdkheqj(R.color.color_user_info_bg_default);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<rcmqpgjt.idwesgbx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmqpgjt.idwesgbx idwesgbxVar) {
                UserBean userBeanAmeqpsol;
                UserBean userBeanAmeqpsol2;
                rcmqpgjt.idwesgbx idwesgbxVar2 = idwesgbxVar;
                UserInfoActivity userInfoActivity = this.rayksgxt;
                if (idwesgbxVar2 != null && idwesgbxVar2.cmnpsoju()) {
                    int i = UserInfoActivity.rmykpgbt;
                    String str = (String) userInfoActivity.dkqsgfxu().irdyhqob.rayksgxt();
                    if (str != null) {
                        FragmentManager supportFragmentManager = userInfoActivity.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        UserBean.rayksgxt.getClass();
                        UserBean userBeanAmeqpsol3 = UserBean.vmkneqpo.ameqpsol();
                        String avatar = userBeanAmeqpsol3 != null ? userBeanAmeqpsol3.getAvatar() : null;
                        iamdkhob.ivhgbltu ivhgbltuVar = (iamdkhob.ivhgbltu) userInfoActivity.dkqsgfxu().adhwqgfj.rayksgxt();
                        String avatar2 = (ivhgbltuVar == null || (userBeanAmeqpsol2 = ivhgbltuVar.ameqpsol()) == null) ? null : userBeanAmeqpsol2.getAvatar();
                        iamdkhob.ivhgbltu ivhgbltuVar2 = (iamdkhob.ivhgbltu) userInfoActivity.dkqsgfxu().adhwqgfj.rayksgxt();
                        String strRachnptu = (ivhgbltuVar2 == null || (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol.rachnptu();
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/dialog/mutualFollow").withString("otherUserId", str).withString("myAvatar", avatar).withString("otherAvatar", avatar2).withString("otherUserName", strRachnptu).navigation();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(supportFragmentManager, (String) null);
                    }
                }
                userInfoActivity.adynwesg().vrmdykex.setSelected(true ^ userInfoActivity.adynwesg().vrmdykex.isSelected());
                if (userInfoActivity.adynwesg().vrmdykex.isSelected()) {
                    userInfoActivity.adynwesg().rmykpgbt.setText(StringExtKt.rayksgxt(R.string.text_user_info_follow));
                    mdhnqpfx.ikhwpfjl.cmnpsoju(userInfoActivity.getResources().getString(R.string.text_unfocus_success));
                } else {
                    userInfoActivity.adynwesg().rmykpgbt.setText(StringExtKt.rayksgxt(R.string.text_user_info_followed));
                    mdhnqpfx.ikhwpfjl.cmnpsoju(userInfoActivity.getResources().getString(R.string.text_focus_success));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().ivramyku.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<vyksgjbu.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vyksgjbu.cmnpsoju cmnpsojuVar) throws IllegalStateException {
                vyksgjbu.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                UserInfoActivity userInfoActivity = this.rayksgxt;
                rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(userInfoActivity);
                kotlin.jvm.internal.cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
                adhwqgfjVarRachnptu.vrdkhpbx.ivramyku = cmnpsojuVar2.ameqpsol;
                adhwqgfjVarRachnptu.vrmdykex();
                GradientView gradientView = userInfoActivity.adynwesg().vrdkhpbx;
                gradientView.rayksgxt.setShader(gradientView.vmkneqpo(gradientView.getHeight(), cmnpsojuVar2.ameqpsol));
                gradientView.invalidate();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().cmdkheqj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<ivmyhnfx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivmyhnfx ivmyhnfxVar) {
                String strRcmdsgjl;
                ivmyhnfx ivmyhnfxVar2 = ivmyhnfxVar;
                if (ivmyhnfxVar2 != null && (strRcmdsgjl = ivmyhnfxVar2.rcmdsgjl()) != null) {
                    int i = UserInfoActivity.rmykpgbt;
                    UserInfoActivity userInfoActivity = this.rayksgxt;
                    userInfoActivity.dkqsgfxu();
                    com.bumptech.glide.cmdkheqj cmdkheqjVarCmkwpsfu = com.bumptech.glide.ameqpsol.cmnpsoju(userInfoActivity).ameqpsol(userInfoActivity).irdyhqob().cmkwpsfu(strRcmdsgjl);
                    cmdkheqjVarCmkwpsfu.ivcywqou(new com.wanxing.module_main.ui.viewmodel.otherUserInfo.vmkneqpo(), (com.bumptech.glide.request.ivramyku) null, cmdkheqjVarCmkwpsfu, rcdywqpf.ivramyku.vmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().cdhnwfbx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, "YES")) {
                    UserInfoActivity userInfoActivity = this.rayksgxt;
                    FragmentManager supportFragmentManager = userInfoActivity.getSupportFragmentManager();
                    String str2 = userInfoActivity.rmdnweqx;
                    Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu(str2);
                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(fragmentIvhgbltu != null ? fragmentIvhgbltu.getClass() : null, UserInfoHonorFragment.class)) {
                        FragmentManager supportFragmentManager2 = userInfoActivity.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager2);
                        vmkneqpoVar.vrmdykex(str2, R.id.fl_user_info_honor, UserInfoHonorFragment.class);
                        vmkneqpoVar.vrdkhpbx();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<iamdkhob.ivhgbltu, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.ivhgbltu ivhgbltuVar) {
                UserBean userBeanAmeqpsol;
                iamdkhob.ivhgbltu ivhgbltuVar2 = ivhgbltuVar;
                UserInfoActivity userInfoActivity = this.rayksgxt;
                hnqsgjbt.adhwqgfj(userInfoActivity.adynwesg().cmdkheqj, true);
                userInfoActivity.adynwesg().ihpsofjb.setText((ivhgbltuVar2 == null || (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol.rachnptu());
                userInfoActivity.adynwesg().vrmdykex.setSelected((ivhgbltuVar2 == null || ivhgbltuVar2.adhwqgfj()) ? false : true);
                if (userInfoActivity.adynwesg().vrmdykex.isSelected()) {
                    userInfoActivity.adynwesg().rmykpgbt.setText(StringExtKt.rayksgxt(R.string.text_user_info_follow));
                } else {
                    userInfoActivity.adynwesg().rmykpgbt.setText(StringExtKt.rayksgxt(R.string.text_user_info_followed));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        dkqsgfxu().irdyhqob.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserInfoActivity.onResume.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                int i = UserInfoActivity.rmykpgbt;
                UserInfoActivity.this.dkqsgfxu().adhwqgfj();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_user_info, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            ConstraintLayout constraintLayout = constraintLayoutInflate;
            i = R.id.cl_user_info_bottom;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_info_bottom, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                i = R.id.cl_user_info_chat;
                LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_info_chat, constraintLayoutInflate);
                if (linearLayoutIcdkqoxt != null) {
                    i = R.id.cl_user_info_follow;
                    LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_info_follow, constraintLayoutInflate);
                    if (linearLayoutIcdkqoxt2 != null) {
                        i = R.id.cl_user_info_gift;
                        LinearLayout linearLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_info_gift, constraintLayoutInflate);
                        if (linearLayoutIcdkqoxt3 != null) {
                            i = R.id.cl_user_info_top;
                            ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_user_info_top, constraintLayoutInflate);
                            if (constraintLayoutIcdkqoxt2 != null) {
                                i = R.id.fl_user_info_back;
                                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_user_info_back, constraintLayoutInflate);
                                if (imageViewIcdkqoxt != null) {
                                    i = R.id.fl_user_info_honor;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_user_info_honor, constraintLayoutInflate) != null) {
                                        i = R.id.guideline_end;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.guideline_end, constraintLayoutInflate) != null) {
                                            i = R.id.guideline_start;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.guideline_start, constraintLayoutInflate) != null) {
                                                i = R.id.iv_user_info_chat;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_chat, constraintLayoutInflate) != null) {
                                                    i = R.id.iv_user_info_follow;
                                                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_follow, constraintLayoutInflate);
                                                    if (imageViewIcdkqoxt2 != null) {
                                                        i = R.id.iv_user_info_gift;
                                                        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_gift, constraintLayoutInflate);
                                                        if (sVGAImageView2Icdkqoxt != null) {
                                                            i = R.id.iv_user_info_more;
                                                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_info_more, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt3 != null) {
                                                                i = R.id.nsvScroll;
                                                                NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsvScroll, constraintLayoutInflate);
                                                                if (nestedScrollViewIcdkqoxt != null) {
                                                                    i = R.id.sbv_user_info;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_user_info, constraintLayoutInflate) != null) {
                                                                        i = R.id.tv_user_info_chat;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_chat, constraintLayoutInflate) != null) {
                                                                            i = R.id.tv_user_info_follow;
                                                                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_follow, constraintLayoutInflate);
                                                                            if (marqueeTextViewIcdkqoxt != null) {
                                                                                i = R.id.tv_user_info_gift;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_gift, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_user_info_top_nike;
                                                                                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_info_top_nike, constraintLayoutInflate);
                                                                                    if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                                                        i = R.id.user_info_gradient_background;
                                                                                        GradientView gradientViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.user_info_gradient_background, constraintLayoutInflate);
                                                                                        if (gradientViewIcdkqoxt != null) {
                                                                                            return new idwesgbx(constraintLayout, constraintLayoutIcdkqoxt, linearLayoutIcdkqoxt, linearLayoutIcdkqoxt2, linearLayoutIcdkqoxt3, constraintLayoutIcdkqoxt2, imageViewIcdkqoxt, imageViewIcdkqoxt2, sVGAImageView2Icdkqoxt, imageViewIcdkqoxt3, nestedScrollViewIcdkqoxt, marqueeTextViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt, gradientViewIcdkqoxt);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        this.irdyhqob = com.example.common.utils.ikhwpfjl.vmkneqpo(44.0f) + new rdywejbl.vmkneqpo(this).vmkneqpo;
        dkqsgfxu().irdyhqob.ihpsofjb(getIntent().getStringExtra("userId"));
        if (dkqsgfxu().irdyhqob.rayksgxt() == null) {
            return;
        }
        Object objRayksgxt = dkqsgfxu().irdyhqob.rayksgxt();
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(objRayksgxt, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
            adynwesg().cmdkheqj.setSelected(false);
            adynwesg().cmnpsoju.setVisibility(8);
        } else {
            adynwesg().cmdkheqj.setSelected(true);
            adynwesg().cmnpsoju.setVisibility(0);
        }
        adynwesg().rmdnweqx.setOnScrollChangeListener(new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 10));
        adynwesg().irdyhqob.rmdnweqx("icon_send_gift.svga");
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        idwesgbx idwesgbxVarAdynwesg = adynwesg();
        final int i = 0;
        idwesgbxVarAdynwesg.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.rkepsjbu
            public final /* synthetic */ UserInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                String strRmykpgbt;
                UserInfoActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i3 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!this$0.adynwesg().cmdkheqj.isSelected()) {
                            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/editProfile");
                        } else {
                            iamdkhob.ivhgbltu ivhgbltuVar = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                            if (ivhgbltuVar != null) {
                                if (this$0.cmdkheqj == null) {
                                    this$0.cmdkheqj = new UserInfoMoreDialog(this$0, ivhgbltuVar, this$0.new vmkneqpo());
                                }
                                UserInfoMoreDialog userInfoMoreDialog = this$0.cmdkheqj;
                                if (userInfoMoreDialog != null) {
                                    userInfoMoreDialog.show();
                                }
                            }
                        }
                        break;
                    case 2:
                        int i4 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().rmykpgbt(this$0.adynwesg().vrmdykex.isSelected());
                        break;
                    case 3:
                        int i5 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String strValueOf = String.valueOf(this$0.dkqsgfxu().irdyhqob.rayksgxt());
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/send_gift").withString("receiveUser", strValueOf).navigation();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_showroom/dialog/send_gift");
                        break;
                    default:
                        int i6 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        iamdkhob.ivhgbltu ivhgbltuVar2 = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) != null && (strRmykpgbt = userBeanAmeqpsol.rmykpgbt()) != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_chat/activity/chatp2p", "chat_account", strRmykpgbt);
                            break;
                        }
                        break;
                }
            }
        });
        idwesgbx idwesgbxVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        idwesgbxVarAdynwesg2.cmdkheqj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.rkepsjbu
            public final /* synthetic */ UserInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                String strRmykpgbt;
                UserInfoActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i4 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!this$0.adynwesg().cmdkheqj.isSelected()) {
                            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/editProfile");
                        } else {
                            iamdkhob.ivhgbltu ivhgbltuVar = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                            if (ivhgbltuVar != null) {
                                if (this$0.cmdkheqj == null) {
                                    this$0.cmdkheqj = new UserInfoMoreDialog(this$0, ivhgbltuVar, this$0.new vmkneqpo());
                                }
                                UserInfoMoreDialog userInfoMoreDialog = this$0.cmdkheqj;
                                if (userInfoMoreDialog != null) {
                                    userInfoMoreDialog.show();
                                }
                            }
                        }
                        break;
                    case 2:
                        int i5 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().rmykpgbt(this$0.adynwesg().vrmdykex.isSelected());
                        break;
                    case 3:
                        int i6 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String strValueOf = String.valueOf(this$0.dkqsgfxu().irdyhqob.rayksgxt());
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/send_gift").withString("receiveUser", strValueOf).navigation();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_showroom/dialog/send_gift");
                        break;
                    default:
                        int i7 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        iamdkhob.ivhgbltu ivhgbltuVar2 = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) != null && (strRmykpgbt = userBeanAmeqpsol.rmykpgbt()) != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_chat/activity/chatp2p", "chat_account", strRmykpgbt);
                            break;
                        }
                        break;
                }
            }
        });
        idwesgbx idwesgbxVarAdynwesg3 = adynwesg();
        final int i3 = 2;
        idwesgbxVarAdynwesg3.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.rkepsjbu
            public final /* synthetic */ UserInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                String strRmykpgbt;
                UserInfoActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i5 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!this$0.adynwesg().cmdkheqj.isSelected()) {
                            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/editProfile");
                        } else {
                            iamdkhob.ivhgbltu ivhgbltuVar = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                            if (ivhgbltuVar != null) {
                                if (this$0.cmdkheqj == null) {
                                    this$0.cmdkheqj = new UserInfoMoreDialog(this$0, ivhgbltuVar, this$0.new vmkneqpo());
                                }
                                UserInfoMoreDialog userInfoMoreDialog = this$0.cmdkheqj;
                                if (userInfoMoreDialog != null) {
                                    userInfoMoreDialog.show();
                                }
                            }
                        }
                        break;
                    case 2:
                        int i6 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().rmykpgbt(this$0.adynwesg().vrmdykex.isSelected());
                        break;
                    case 3:
                        int i7 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String strValueOf = String.valueOf(this$0.dkqsgfxu().irdyhqob.rayksgxt());
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/send_gift").withString("receiveUser", strValueOf).navigation();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_showroom/dialog/send_gift");
                        break;
                    default:
                        int i8 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        iamdkhob.ivhgbltu ivhgbltuVar2 = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) != null && (strRmykpgbt = userBeanAmeqpsol.rmykpgbt()) != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_chat/activity/chatp2p", "chat_account", strRmykpgbt);
                            break;
                        }
                        break;
                }
            }
        });
        idwesgbx idwesgbxVarAdynwesg4 = adynwesg();
        final int i4 = 3;
        idwesgbxVarAdynwesg4.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.rkepsjbu
            public final /* synthetic */ UserInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                String strRmykpgbt;
                UserInfoActivity this$0 = this.ivramyku;
                switch (i4) {
                    case 0:
                        int i5 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i6 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!this$0.adynwesg().cmdkheqj.isSelected()) {
                            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/editProfile");
                        } else {
                            iamdkhob.ivhgbltu ivhgbltuVar = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                            if (ivhgbltuVar != null) {
                                if (this$0.cmdkheqj == null) {
                                    this$0.cmdkheqj = new UserInfoMoreDialog(this$0, ivhgbltuVar, this$0.new vmkneqpo());
                                }
                                UserInfoMoreDialog userInfoMoreDialog = this$0.cmdkheqj;
                                if (userInfoMoreDialog != null) {
                                    userInfoMoreDialog.show();
                                }
                            }
                        }
                        break;
                    case 2:
                        int i7 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().rmykpgbt(this$0.adynwesg().vrmdykex.isSelected());
                        break;
                    case 3:
                        int i8 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String strValueOf = String.valueOf(this$0.dkqsgfxu().irdyhqob.rayksgxt());
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/send_gift").withString("receiveUser", strValueOf).navigation();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_showroom/dialog/send_gift");
                        break;
                    default:
                        int i9 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        iamdkhob.ivhgbltu ivhgbltuVar2 = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) != null && (strRmykpgbt = userBeanAmeqpsol.rmykpgbt()) != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_chat/activity/chatp2p", "chat_account", strRmykpgbt);
                            break;
                        }
                        break;
                }
            }
        });
        idwesgbx idwesgbxVarAdynwesg5 = adynwesg();
        final int i5 = 4;
        idwesgbxVarAdynwesg5.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.rkepsjbu
            public final /* synthetic */ UserInfoActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                String strRmykpgbt;
                UserInfoActivity this$0 = this.ivramyku;
                switch (i5) {
                    case 0:
                        int i6 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i7 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!this$0.adynwesg().cmdkheqj.isSelected()) {
                            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/editProfile");
                        } else {
                            iamdkhob.ivhgbltu ivhgbltuVar = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                            if (ivhgbltuVar != null) {
                                if (this$0.cmdkheqj == null) {
                                    this$0.cmdkheqj = new UserInfoMoreDialog(this$0, ivhgbltuVar, this$0.new vmkneqpo());
                                }
                                UserInfoMoreDialog userInfoMoreDialog = this$0.cmdkheqj;
                                if (userInfoMoreDialog != null) {
                                    userInfoMoreDialog.show();
                                }
                            }
                        }
                        break;
                    case 2:
                        int i8 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dkqsgfxu().rmykpgbt(this$0.adynwesg().vrmdykex.isSelected());
                        break;
                    case 3:
                        int i9 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String strValueOf = String.valueOf(this$0.dkqsgfxu().irdyhqob.rayksgxt());
                        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/send_gift").withString("receiveUser", strValueOf).navigation();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_showroom/dialog/send_gift");
                        break;
                    default:
                        int i10 = UserInfoActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        iamdkhob.ivhgbltu ivhgbltuVar2 = (iamdkhob.ivhgbltu) this$0.dkqsgfxu().adhwqgfj.rayksgxt();
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) != null && (strRmykpgbt = userBeanAmeqpsol.rmykpgbt()) != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_chat/activity/chatp2p", "chat_account", strRmykpgbt);
                            break;
                        }
                        break;
                }
            }
        });
    }
}