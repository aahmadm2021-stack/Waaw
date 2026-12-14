package com.wanxing.module_main.ui.fragment.otherUserInfo;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.bumptech.glide.load.resource.bitmap.cmdkheqj;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.ikhwpfjl;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.AgeGenderView;
import com.example.common.widget.AvatarView;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.UserIdView;
import com.example.common.widget.VoiceRoomUserMedalView;
import com.example.common.widget.cpView.CpAvatarView;
import com.example.module_net.response.CarInfoResponse;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.otherUserInfo.UserInfoViewModel;
import iamdkhob.ivhgbltu;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.ivmyhnfx;
import rmwflxtu.ameqpsol;
import vadyqpsf.cmhnepox;

public final class UserInfoMessageFragment extends BaseFragment<cmhnepox> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(UserInfoViewModel.class), new irckwqgf.vmkneqpo<androidx.lifecycle.cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMessageFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final androidx.lifecycle.cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMessageFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public int vrmdykex;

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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_user_info_top_message, (ViewGroup) null, false);
        int i = R.id.agv_user_info_age;
        AgeGenderView ageGenderViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.agv_user_info_age, constraintLayoutInflate);
        if (ageGenderViewIcdkqoxt != null) {
            i = R.id.cp_info_avatar;
            CpAvatarView cpAvatarViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.cp_info_avatar, constraintLayoutInflate);
            if (cpAvatarViewIcdkqoxt != null) {
                i = R.id.iv_user_info_agency;
                ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_user_info_agency, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_user_info_region;
                    ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_user_info_region, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.mv_user_level;
                        VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.mv_user_level, constraintLayoutInflate);
                        if (voiceRoomUserMedalViewIcdkqoxt != null) {
                            i = R.id.mv_user_medal;
                            VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.mv_user_medal, constraintLayoutInflate);
                            if (voiceRoomUserMedalViewIcdkqoxt2 != null) {
                                i = R.id.mv_user_vehicles;
                                VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.mv_user_vehicles, constraintLayoutInflate);
                                if (voiceRoomUserMedalViewIcdkqoxt3 != null) {
                                    i = R.id.space;
                                    View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.space, constraintLayoutInflate);
                                    if (viewIcdkqoxt != null) {
                                        i = R.id.tvTrack;
                                        AppCompatTextView appCompatTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tvTrack, constraintLayoutInflate);
                                        if (appCompatTextViewIcdkqoxt != null) {
                                            i = R.id.tv_user_cute_id;
                                            UserIdView userIdViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_user_cute_id, constraintLayoutInflate);
                                            if (userIdViewIcdkqoxt != null) {
                                                i = R.id.tv_user_info_agency;
                                                MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_user_info_agency, constraintLayoutInflate);
                                                if (marqueeTextViewIcdkqoxt != null) {
                                                    i = R.id.tv_user_info_des;
                                                    TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_user_info_des, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt != null) {
                                                        i = R.id.tv_user_info_nike;
                                                        GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_user_info_nike, constraintLayoutInflate);
                                                        if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                            return new cmhnepox(constraintLayoutInflate, ageGenderViewIcdkqoxt, cpAvatarViewIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, voiceRoomUserMedalViewIcdkqoxt, voiceRoomUserMedalViewIcdkqoxt2, voiceRoomUserMedalViewIcdkqoxt3, viewIcdkqoxt, appCompatTextViewIcdkqoxt, userIdViewIcdkqoxt, marqueeTextViewIcdkqoxt, textViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt);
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

    public final UserInfoViewModel ircdkpjt() {
        return (UserInfoViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().rachnptu.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMessageFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                boolean zBooleanValue = it.booleanValue();
                UserInfoMessageFragment userInfoMessageFragment = this.rayksgxt;
                int i = userInfoMessageFragment.vrmdykex + 1;
                userInfoMessageFragment.vrmdykex = i;
                userInfoMessageFragment.vrahqpbl().cmdkheqj.animate().cancel();
                if (!zBooleanValue) {
                    userInfoMessageFragment.vrahqpbl().cmdkheqj.setAlpha(1.0f);
                    userInfoMessageFragment.vrahqpbl().cmdkheqj.setTranslationX(0.0f);
                    hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().cmdkheqj, false);
                } else if (userInfoMessageFragment.vrahqpbl().cmdkheqj.getVisibility() == 0) {
                    userInfoMessageFragment.vrahqpbl().cmdkheqj.setAlpha(1.0f);
                    userInfoMessageFragment.vrahqpbl().cmdkheqj.setTranslationX(0.0f);
                } else {
                    userInfoMessageFragment.vrahqpbl().cmdkheqj.setAlpha(0.0f);
                    hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().cmdkheqj, true);
                    cmhnepox cmhnepoxVarVrahqpbl = userInfoMessageFragment.vrahqpbl();
                    cmhnepoxVarVrahqpbl.cmdkheqj.post(new achfjbtu.cdhnwfbx(i, userInfoMessageFragment));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ivhgbltu, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMessageFragment$initData$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:58:0x00df  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivhgbltu ivhgbltuVar) {
                CharSequence charSequence;
                UserBean userBeanAmeqpsol;
                CharSequence charSequenceVrdkhpbx;
                UserBean userBeanAmeqpsol2;
                UserBean userBeanAmeqpsol3;
                UserBean userBeanAmeqpsol4;
                UserBean userBeanAmeqpsol5;
                UserBean userBeanAmeqpsol6;
                UserBean userBeanAmeqpsol7;
                UserBean userBeanAmeqpsol8;
                UserBean userBeanAmeqpsol9;
                ivhgbltu ivhgbltuVar2 = ivhgbltuVar;
                UserInfoMessageFragment userInfoMessageFragment = this.rayksgxt;
                ImageView imageView = userInfoMessageFragment.vrahqpbl().ivramyku;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivUserInfoRegion");
                myweqsfj.adhwqgfj(imageView, ameqpsol.vmkneqpo(userInfoMessageFragment.getActivity(), (ivhgbltuVar2 == null || (userBeanAmeqpsol9 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol9.rcmdsgjl()), 4.0f, new cmdkheqj());
                userInfoMessageFragment.vrahqpbl().cmnpsoju.vmkneqpo(R.drawable.bg_main_gender_2, String.valueOf((ivhgbltuVar2 == null || (userBeanAmeqpsol8 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol8.cmnpsoju()), (ivhgbltuVar2 == null || (userBeanAmeqpsol7 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol7.vrmdykex());
                userInfoMessageFragment.vrahqpbl().rmdnweqx.setUserId(new UserIdView.vmkneqpo((ivhgbltuVar2 == null || (userBeanAmeqpsol6 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol6.ivhgbltu(), (ivhgbltuVar2 == null || (userBeanAmeqpsol5 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol5.getId(), (ivhgbltuVar2 == null || (userBeanAmeqpsol4 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol4.ivramyku(), (ivhgbltuVar2 == null || (userBeanAmeqpsol3 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol3.vryhnwqf()));
                userInfoMessageFragment.vrahqpbl().vrdkhpbx.setText((ivhgbltuVar2 == null || (userBeanAmeqpsol2 = ivhgbltuVar2.ameqpsol()) == null) ? null : userBeanAmeqpsol2.rachnptu());
                cmhnepox cmhnepoxVarVrahqpbl = userInfoMessageFragment.vrahqpbl();
                if (ivhgbltuVar2 == null || (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) == null || (charSequenceVrdkhpbx = userBeanAmeqpsol.vrdkhpbx()) == null) {
                    charSequence = "Have fun in Waaw！";
                } else {
                    charSequence = charSequenceVrdkhpbx.length() > 0 ? charSequenceVrdkhpbx : null;
                    if (charSequence == null) {
                        charSequence = "Have fun in Waaw！";
                    }
                }
                cmhnepoxVarVrahqpbl.ihpsofjb.setText(charSequence);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ivmyhnfx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMessageFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivmyhnfx ivmyhnfxVar) {
                ivmyhnfx ivmyhnfxVar2 = ivmyhnfxVar;
                cmhnepox cmhnepoxVarVrahqpbl = this.rayksgxt.vrahqpbl();
                String strCmdkheqj = ivmyhnfxVar2 != null ? ivmyhnfxVar2.cmdkheqj() : null;
                AvatarView.vmkneqpo vmkneqpoVar = new AvatarView.vmkneqpo(ivmyhnfxVar2 != null ? ivmyhnfxVar2.rcmdsgjl() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.vryhnwqf() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.cdhnwfbx() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.icdkqoxt() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.myweqsfj() : null);
                AvatarView.vmkneqpo vmkneqpoVar2 = new AvatarView.vmkneqpo(ivmyhnfxVar2 != null ? ivmyhnfxVar2.rmdnweqx() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.rayksgxt() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.ivramyku() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.ihpsofjb() : null, ivmyhnfxVar2 != null ? ivmyhnfxVar2.rmykpgbt() : null);
                CpAvatarView cpInfoAvatar = cmhnepoxVarVrahqpbl.ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(cpInfoAvatar, "cpInfoAvatar");
                int i = CpAvatarView.rayksgxt;
                cpInfoAvatar.removeAllViews();
                int iVmkneqpo = ikhwpfjl.vmkneqpo(110.0f);
                kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strCmdkheqj, "YES")) {
                    int iVmkneqpo2 = ikhwpfjl.vmkneqpo(60.0f);
                    Context context = cpInfoAvatar.getContext();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(context, "context");
                    AvatarView avatarView = new AvatarView(context, (AttributeSet) null, 0, 6, (kotlin.jvm.internal.rmykpgbt) null);
                    ConstraintLayout.vmkneqpo vmkneqpoVar3 = new ConstraintLayout.vmkneqpo(iVmkneqpo, iVmkneqpo);
                    vmkneqpoVar3.myweqsfj = 0;
                    vmkneqpoVar3.irdyhqob = 0;
                    vmkneqpoVar3.setMarginStart(iVmkneqpo - iVmkneqpo2);
                    avatarView.setLayoutParams(vmkneqpoVar3);
                    avatarView.cmnpsoju(vmkneqpoVar2, true);
                    cpInfoAvatar.addView(avatarView);
                }
                Context context2 = cpInfoAvatar.getContext();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(context2, "context");
                AvatarView avatarView2 = new AvatarView(context2, (AttributeSet) null, 0, 6, (kotlin.jvm.internal.rmykpgbt) null);
                ConstraintLayout.vmkneqpo vmkneqpoVar4 = new ConstraintLayout.vmkneqpo(iVmkneqpo, iVmkneqpo);
                vmkneqpoVar4.irdyhqob = 0;
                vmkneqpoVar4.myweqsfj = 0;
                kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strCmdkheqj, "NO");
                avatarView2.setLayoutParams(vmkneqpoVar4);
                avatarView2.cmnpsoju(vmkneqpoVar, true);
                cpInfoAvatar.addView(avatarView2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<CarInfoResponse, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMessageFragment$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(CarInfoResponse carInfoResponse) {
                Integer numIhpsofjb;
                Iterable iterableAdhwqgfj;
                String strVrdkhpbx;
                CarInfoResponse carInfoResponse2 = carInfoResponse;
                UserInfoMessageFragment userInfoMessageFragment = this.rayksgxt;
                cmhnepox cmhnepoxVarVrahqpbl = userInfoMessageFragment.vrahqpbl();
                String string = null;
                String strAmeqpsol = carInfoResponse2 != null ? carInfoResponse2.ameqpsol() : null;
                boolean z = strAmeqpsol == null || strAmeqpsol.length() == 0;
                boolean z2 = !z;
                hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().rmykpgbt, z2);
                hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().irdyhqob, z2);
                ImageView imageView = cmhnepoxVarVrahqpbl.rayksgxt;
                hnqsgjbt.adhwqgfj(imageView, z2);
                if (!z) {
                    myweqsfj.vrmdykex(imageView, carInfoResponse2 != null ? carInfoResponse2.ameqpsol() : null, false, false, (Float) null);
                    userInfoMessageFragment.vrahqpbl().rmykpgbt.setText(carInfoResponse2 != null ? carInfoResponse2.cmnpsoju() : null);
                }
                ArrayList arrayList = new ArrayList();
                if (carInfoResponse2 != null && (strVrdkhpbx = carInfoResponse2.vrdkhpbx()) != null) {
                    arrayList.add(new VoiceRoomUserMedalView.cmnpsoju(strVrdkhpbx, (View) null));
                }
                if (carInfoResponse2 != null && (iterableAdhwqgfj = carInfoResponse2.adhwqgfj()) != null) {
                    Iterator it = iterableAdhwqgfj.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new VoiceRoomUserMedalView.cmnpsoju((String) it.next(), (View) null));
                    }
                }
                userInfoMessageFragment.vrahqpbl().adhwqgfj.rayksgxt(arrayList, (LinkedHashMap) null);
                Collection collection = (Collection) (carInfoResponse2 != null ? carInfoResponse2.ikhwpfjl() : null);
                if (collection == null || collection.isEmpty()) {
                    hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().vrmdykex, false);
                } else {
                    hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().vrmdykex, true);
                    userInfoMessageFragment.vrahqpbl().vrmdykex.cmnpsoju(carInfoResponse2 != null ? carInfoResponse2.ikhwpfjl() : null, 24.0f);
                }
                Collection collection2 = (Collection) (carInfoResponse2 != null ? carInfoResponse2.vrmdykex() : null);
                if (collection2 == null || collection2.isEmpty()) {
                    hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().ikhwpfjl, false);
                } else {
                    hnqsgjbt.adhwqgfj(userInfoMessageFragment.vrahqpbl().ikhwpfjl, true);
                    userInfoMessageFragment.vrahqpbl().ikhwpfjl.cmnpsoju(carInfoResponse2 != null ? carInfoResponse2.vrmdykex() : null, 20.0f);
                }
                GradientMarqueeTextView gradientMarqueeTextView = userInfoMessageFragment.vrahqpbl().vrdkhpbx;
                if (carInfoResponse2 != null && (numIhpsofjb = carInfoResponse2.ihpsofjb()) != null) {
                    string = numIhpsofjb.toString();
                }
                hnqsgjbt.rayksgxt(gradientMarqueeTextView, string, R.color.color_white);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        this.vrmdykex++;
        vrahqpbl().cmdkheqj.animate().cancel();
        super.onDestroyView();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmdkheqj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.otherUserInfo.UserInfoMessageFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserInfoMessageFragment userInfoMessageFragment = this.rayksgxt;
                CarInfoResponse carInfoResponse = (CarInfoResponse) userInfoMessageFragment.ircdkpjt().ikhwpfjl.rayksgxt();
                boolean zVmkneqpo = carInfoResponse != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(carInfoResponse.ivramyku(), Boolean.TRUE) : false;
                CarInfoResponse carInfoResponse2 = (CarInfoResponse) userInfoMessageFragment.ircdkpjt().ikhwpfjl.rayksgxt();
                String strCmdkheqj = carInfoResponse2 != null ? carInfoResponse2.cmdkheqj() : null;
                if (zVmkneqpo && strCmdkheqj != null) {
                    FragmentManager parentFragmentManager = userInfoMessageFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, strCmdkheqj, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}