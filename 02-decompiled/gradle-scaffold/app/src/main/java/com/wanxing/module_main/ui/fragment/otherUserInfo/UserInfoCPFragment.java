package com.wanxing.module_main.ui.fragment.otherUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.event.eventData.CpRelationChangeEvent;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.AvatarView;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.SVGAImageView2;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import org.greenrobot.eventbus.ThreadMode;
import rcmqpgjt.ivmyhnfx;
import rmkpgoxt.irdyhqob;
import rweobxtu.ameqpsol;
import vadyqpsf.vmnepjlt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: voiceroom, CpRelationChangeEvent
 */

public final class UserInfoCPFragment extends BaseFragment<vmnepjlt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoCPFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoCPFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_other_user_cp, (ViewGroup) null, false);
        int i = R.id.img_other_user_info_cp_bg;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_other_user_info_cp_bg, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.iv_other_user_info_cp_rule;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_other_user_info_cp_rule, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.myAvatar;
                AvatarView avatarViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.myAvatar, constraintLayoutInflate);
                if (avatarViewIcdkqoxt != null) {
                    i = R.id.otherAvatar;
                    AvatarView avatarViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.otherAvatar, constraintLayoutInflate);
                    if (avatarViewIcdkqoxt2 != null) {
                        i = R.id.svga_other_user_info_cp_anim;
                        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_other_user_info_cp_anim, constraintLayoutInflate);
                        if (sVGAImageView2Icdkqoxt != null) {
                            i = R.id.tv_other_user_info_level;
                            GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_other_user_info_level, constraintLayoutInflate);
                            if (gradientTextViewIcdkqoxt != null) {
                                i = R.id.tv_other_user_info_tip;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_other_user_info_tip, constraintLayoutInflate) != null) {
                                    return new vmnepjlt(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, avatarViewIcdkqoxt, avatarViewIcdkqoxt2, sVGAImageView2Icdkqoxt, gradientTextViewIcdkqoxt);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final UserInfoViewModel ircdkpjt() {
        return (UserInfoViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ivmyhnfx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoCPFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivmyhnfx ivmyhnfxVar) {
                ivmyhnfx ivmyhnfxVar2 = ivmyhnfxVar;
                if (ivmyhnfxVar2 != null) {
                    UserInfoCPFragment userInfoCPFragment = this.rayksgxt;
                    userInfoCPFragment.vrahqpbl().rayksgxt.vmkneqpo();
                    userInfoCPFragment.vrahqpbl().ivramyku.vmkneqpo();
                    userInfoCPFragment.vrahqpbl().adhwqgfj.setImageDrawable((Drawable) null);
                    userInfoCPFragment.vrahqpbl().cmnpsoju.setImageDrawable((Drawable) null);
                    AvatarView.rayksgxt(userInfoCPFragment.vrahqpbl().rayksgxt, ivmyhnfxVar2.rcmdsgjl(), ivmyhnfxVar2.vryhnwqf(), ivmyhnfxVar2.cdhnwfbx(), ivmyhnfxVar2.icdkqoxt(), 16);
                    String strIrcmdwst = ivmyhnfxVar2.ircmdwst();
                    if (strIrcmdwst != null) {
                        userInfoCPFragment.vrahqpbl().adhwqgfj.rmykpgbt(iramdesf.vmkneqpo(137), iramdesf.vmkneqpo(75), strIrcmdwst);
                    }
                    String strVmkneqpo = ivmyhnfxVar2.vmkneqpo();
                    if (strVmkneqpo != null) {
                        myweqsfj.rmykpgbt(userInfoCPFragment.vrahqpbl().cmnpsoju, strVmkneqpo, iramdesf.vmkneqpo(230), iramdesf.vmkneqpo(80), R.drawable.bg_user_cp_bg);
                    }
                    String strCmdkheqj = ivmyhnfxVar2.cmdkheqj();
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (cdhnwfbx.vmkneqpo(strCmdkheqj, "YES")) {
                        vmnepjlt vmnepjltVarVrahqpbl = userInfoCPFragment.vrahqpbl();
                        String string = userInfoCPFragment.getString(R.string.text_fall_in_love);
                        cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo…string.text_fall_in_love)");
                        vmnepjltVarVrahqpbl.ikhwpfjl.setText(ameqpsol.irdyhqob(" ", String.format(string, Arrays.copyOf(new Object[]{ivmyhnfxVar2.cmnpsoju()}, 1)), " "));
                        AvatarView.rayksgxt(userInfoCPFragment.vrahqpbl().ivramyku, ivmyhnfxVar2.rmdnweqx(), ivmyhnfxVar2.rayksgxt(), ivmyhnfxVar2.ivramyku(), ivmyhnfxVar2.ihpsofjb(), 16);
                    } else {
                        userInfoCPFragment.vrahqpbl().ikhwpfjl.setText(ameqpsol.irdyhqob(" ", userInfoCPFragment.getString(R.string.text_waiting_for_love), " "));
                        userInfoCPFragment.vrahqpbl().ivramyku.setAvatarRes(R.mipmap.icon_user_info_cp_default_avatar);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(CpRelationChangeEvent event) {
        ivmyhnfx ivmyhnfxVar;
        String strCmdkheqj;
        cdhnwfbx.adhwqgfj(event, "event");
        String str = (String) ircdkpjt().irdyhqob.rayksgxt();
        if (str == null || !event.ivramyku.contains(str) || (ivmyhnfxVar = (ivmyhnfx) ircdkpjt().cmdkheqj.rayksgxt()) == null || (strCmdkheqj = ivmyhnfxVar.cmdkheqj()) == null) {
            return;
        }
        kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
        boolean zEquals = strCmdkheqj.equals("NO");
        boolean z = event.rayksgxt;
        if (!(zEquals && z) && (!strCmdkheqj.equals("YES") || z)) {
            return;
        }
        ircdkpjt().ivramyku();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vmnepjlt vmnepjltVarVrahqpbl = vrahqpbl();
        final int i = 0;
        vmnepjltVarVrahqpbl.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.vmkneqpo
            public final /* synthetic */ UserInfoCPFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserInfoCPFragment this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ivmyhnfx ivmyhnfxVar = (ivmyhnfx) this$0.ircdkpjt().cmdkheqj.rayksgxt();
                        if (ivmyhnfxVar != null) {
                            String strCmdkheqj = ivmyhnfxVar.cmdkheqj();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strCmdkheqj, "YES")) {
                                String str = (String) this$0.ircdkpjt().irdyhqob.rayksgxt();
                                if (str != null) {
                                    vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str);
                                }
                            } else {
                                String strRmykpgbt = ivmyhnfxVar.rmykpgbt();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", strRmykpgbt).navigation();
                                this$0.requireActivity().finish();
                            }
                        }
                        break;
                    default:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.ircdkpjt().irdyhqob.rayksgxt();
                        if (str2 != null) {
                            vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str2);
                        }
                        break;
                }
            }
        });
        vmnepjlt vmnepjltVarVrahqpbl2 = vrahqpbl();
        vmnepjltVarVrahqpbl2.ameqpsol.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(17));
        vmnepjlt vmnepjltVarVrahqpbl3 = vrahqpbl();
        final int i2 = 1;
        vmnepjltVarVrahqpbl3.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.vmkneqpo
            public final /* synthetic */ UserInfoCPFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserInfoCPFragment this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ivmyhnfx ivmyhnfxVar = (ivmyhnfx) this$0.ircdkpjt().cmdkheqj.rayksgxt();
                        if (ivmyhnfxVar != null) {
                            String strCmdkheqj = ivmyhnfxVar.cmdkheqj();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strCmdkheqj, "YES")) {
                                String str = (String) this$0.ircdkpjt().irdyhqob.rayksgxt();
                                if (str != null) {
                                    vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str);
                                }
                            } else {
                                String strRmykpgbt = ivmyhnfxVar.rmykpgbt();
                                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", strRmykpgbt).navigation();
                                this$0.requireActivity().finish();
                            }
                        }
                        break;
                    default:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.ircdkpjt().irdyhqob.rayksgxt();
                        if (str2 != null) {
                            vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str2);
                        }
                        break;
                }
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
    }
}