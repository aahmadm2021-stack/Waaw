package com.voiceroom.ui.fragment.voiceroomFloating;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.keqpflxu;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.RoundProgressBar;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.playresource.AnimTypeEnum;
import com.example.common.widget.playresource.PlayAnimType;
import com.example.common.widget.playresource.RoomPlayResourceView;
import com.example.module_net.response.GameItemBean;
import com.example.module_net.response.GameResponse;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.ikhwpfjl;
import com.voiceroom.bean.msgattachments.VoiceRoomActLevelUpGradeAttachment;
import com.voiceroom.bean.msgattachments.VoiceRoomActProgressAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.VoiceRoomActDialogFragment;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.voiceroom.ui.dialog.lucky_bag.LuckyBagListDialogFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.lucky_bag.LuckyBagListViewModel;
import com.voiceroom.ui.viewmodel.voiceroomAc.VoiceRoomActViewModel;
import com.voiceroom.ui.viewmodel.voiceroomFloating.VoiceRoomFloatingButtonViewModel;
import com.voiceroom.widgets.GameIndicatorView;
import com.youth.banner.Banner;
import com.youth.banner.listener.OnBannerListener;
import irmyhnqs.ivramyku;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.text.vryhnwqf;
import rcmqpgjt.irwesfbx;
import rcmqpgjt.ivhgbltu;
import rykwsojt.ivrmdkwl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomExpandFloatingButtonFragment extends BaseFragment<ivrmdkwl> implements irmyhnqs.ameqpsol, irmyhnqs.rayksgxt {
    public static final /* synthetic */ int cdhnwfbx = 0;
    public String ihpsofjb;
    public boolean rmdnweqx;
    public ObjectAnimator rmykpgbt;
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final rayksgxt vrmdykex = new rayksgxt(this);
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ivramyku cmdkheqj = new ivramyku(this);
    public final kotlin.rayksgxt vrdkhpbx = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.voiceroom.ui.adapter.rayksgxt>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$mGameAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final com.voiceroom.ui.adapter.rayksgxt invoke() {
            return new com.voiceroom.ui.adapter.rayksgxt();
        }
    });
    public final kotlin.rayksgxt vryhnwqf = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.voiceroom.ui.adapter.vmkneqpo>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$mActAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final com.voiceroom.ui.adapter.vmkneqpo invoke() {
            return new com.voiceroom.ui.adapter.vmkneqpo();
        }
    });

    public static final class ameqpsol implements kotlin.rayksgxt<VoiceRoomFloatingButtonViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomFloatingButtonViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceroomFloating.VoiceRoomFloatingButtonViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomFloatingButtonViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomFloatingButtonViewModel voiceRoomFloatingButtonViewModel = this.rayksgxt;
            if (voiceRoomFloatingButtonViewModel != null) {
                return voiceRoomFloatingButtonViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomFloatingButtonViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class ivramyku implements kotlin.rayksgxt<LuckyBagListViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public LuckyBagListViewModel rayksgxt;

        public ivramyku(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.lucky_bag.LuckyBagListViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final LuckyBagListViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            LuckyBagListViewModel luckyBagListViewModel = this.rayksgxt;
            if (luckyBagListViewModel != null) {
                return luckyBagListViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(LuckyBagListViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class rayksgxt implements kotlin.rayksgxt<VoiceRoomActViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomActViewModel rayksgxt;

        public rayksgxt(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceroomAc.VoiceRoomActViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomActViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomActViewModel voiceRoomActViewModel = this.rayksgxt;
            if (voiceRoomActViewModel != null) {
                return voiceRoomActViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomActViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$special$$inlined$voiceRoomActivityViewModels$2$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public static void ircdkpjt(View view) {
        if (view instanceof ImageView) {
            myweqsfj.cmnpsoju((ImageView) view);
        } else {
            if (!(view instanceof ViewGroup)) {
                return;
            }
            keqpflxu it = kotlin.reflect.cdhnwfbx.rmkwqpsb((ViewGroup) view).iterator();
            while (true) {
                keqpflxu keqpflxuVar = it;
                if (!keqpflxuVar.hasNext()) {
                    return;
                } else {
                    ircdkpjt((View) keqpflxuVar.next());
                }
            }
        }
    }

    public final void dyhsfjxt() {
        ObjectAnimator objectAnimator = this.rmykpgbt;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.rmykpgbt = null;
        this.ihpsofjb = null;
        ConstraintLayout constraintLayout = vrahqpbl().ivramyku;
        constraintLayout.setRotation(0.0f);
        constraintLayout.setScaleX(1.0f);
        constraintLayout.setScaleY(1.0f);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_floating_button_twenty, (ViewGroup) null, false);
        int i = R.id.anim_act_rocket;
        RoomPlayResourceView roomPlayResourceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.anim_act_rocket, linearLayoutInflate);
        if (roomPlayResourceViewIcdkqoxt != null) {
            i = R.id.bvp_room_act_banner;
            Banner bannerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvp_room_act_banner, linearLayoutInflate);
            if (bannerIcdkqoxt != null) {
                i = R.id.bvp_voice_room_game_list;
                Banner bannerIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvp_voice_room_game_list, linearLayoutInflate);
                if (bannerIcdkqoxt2 != null) {
                    i = R.id.cl_lucky_bag;
                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_lucky_bag, linearLayoutInflate);
                    if (constraintLayoutIcdkqoxt != null) {
                        i = R.id.cl_out_side_games;
                        ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_out_side_games, linearLayoutInflate);
                        if (constraintLayoutIcdkqoxt2 != null) {
                            i = R.id.cl_room_act_banner;
                            ConstraintLayout constraintLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_room_act_banner, linearLayoutInflate);
                            if (constraintLayoutIcdkqoxt3 != null) {
                                i = R.id.indicator_room_act_banner;
                                GameIndicatorView gameIndicatorView = (GameIndicatorView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.indicator_room_act_banner, linearLayoutInflate);
                                if (gameIndicatorView != null) {
                                    i = R.id.iv_act_rocket;
                                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_act_rocket, linearLayoutInflate);
                                    if (imageViewIcdkqoxt != null) {
                                        i = R.id.iv_game_list;
                                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_game_list, linearLayoutInflate);
                                        if (imageViewIcdkqoxt2 != null) {
                                            i = R.id.iv_homeowner_coin_rebate;
                                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_homeowner_coin_rebate, linearLayoutInflate);
                                            if (imageViewIcdkqoxt3 != null) {
                                                i = R.id.iv_show_more_chat_msg_up;
                                                ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_show_more_chat_msg_up, linearLayoutInflate);
                                                if (imageViewIcdkqoxt4 != null) {
                                                    i = R.id.iv_voice_room_game_list;
                                                    GameIndicatorView gameIndicatorView2 = (GameIndicatorView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_game_list, linearLayoutInflate);
                                                    if (gameIndicatorView2 != null) {
                                                        i = R.id.ll_room_act_rocket;
                                                        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_room_act_rocket, linearLayoutInflate);
                                                        if (linearLayoutIcdkqoxt != null) {
                                                            i = R.id.progress_bar_act_rocket;
                                                            RoundProgressBar roundProgressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.progress_bar_act_rocket, linearLayoutInflate);
                                                            if (roundProgressBarIcdkqoxt != null) {
                                                                i = R.id.scrollview;
                                                                NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.scrollview, linearLayoutInflate);
                                                                if (nestedScrollViewIcdkqoxt != null) {
                                                                    i = R.id.svga_lucky_bag_float;
                                                                    SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_lucky_bag_float, linearLayoutInflate);
                                                                    if (sVGAImageView2Icdkqoxt != null) {
                                                                        i = R.id.tv_lucky_bag_count;
                                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_count, linearLayoutInflate);
                                                                        if (textViewIcdkqoxt != null) {
                                                                            i = R.id.tv_lucky_bag_time_out;
                                                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_time_out, linearLayoutInflate);
                                                                            if (textViewIcdkqoxt2 != null) {
                                                                                return new ivrmdkwl(linearLayoutInflate, roomPlayResourceViewIcdkqoxt, bannerIcdkqoxt, bannerIcdkqoxt2, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, constraintLayoutIcdkqoxt3, gameIndicatorView, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, gameIndicatorView2, linearLayoutIcdkqoxt, roundProgressBarIcdkqoxt, nestedScrollViewIcdkqoxt, sVGAImageView2Icdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2);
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
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iamdjlxu(String str, boolean z) {
        if (!z || !isResumed()) {
            dyhsfjxt();
            return;
        }
        if (!cdhnwfbx.vmkneqpo(this.ihpsofjb, str) || this.rmykpgbt == null) {
            dyhsfjxt();
            this.ihpsofjb = str;
            Log.d("LuckyBagService", "启动福袋提醒动画：id=" + str);
            ConstraintLayout constraintLayout = vrahqpbl().ivramyku;
            ArrayList arrayListIkhwpfjl = rachnptu.ikhwpfjl(Keyframe.ofFloat(0.0f, 0.0f));
            ArrayList arrayListIkhwpfjl2 = rachnptu.ikhwpfjl(Keyframe.ofFloat(0.0f, 1.0f));
            int i = 0;
            while (i < 3) {
                float[] fArr = {-15.0f, 0.0f, 15.0f, 0.0f};
                int i2 = 0;
                int i3 = 0;
                while (i2 < 4) {
                    float f = fArr[i2];
                    int i4 = i3 + 1;
                    int i5 = i;
                    float f2 = ((((long) (((i * 4) + i3) + 1)) * 700) / (3 * 4.0f)) / 1700;
                    arrayListIkhwpfjl.add(Keyframe.ofFloat(f2, f));
                    arrayListIkhwpfjl2.add(Keyframe.ofFloat(f2, f == 0.0f ? 1.0f : 1.2f));
                    i2++;
                    i3 = i4;
                    i = i5;
                }
                i++;
            }
            arrayListIkhwpfjl.add(Keyframe.ofFloat(1.0f, 0.0f));
            arrayListIkhwpfjl2.add(Keyframe.ofFloat(1.0f, 1.0f));
            Property property = View.ROTATION;
            Keyframe[] keyframeArr = (Keyframe[]) arrayListIkhwpfjl.toArray(new Keyframe[0]);
            PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(property, (Keyframe[]) Arrays.copyOf(keyframeArr, keyframeArr.length));
            Property SCALE_X = View.SCALE_X;
            cdhnwfbx.ivramyku(SCALE_X, "SCALE_X");
            Keyframe[] keyframeArr2 = (Keyframe[]) arrayListIkhwpfjl2.toArray(new Keyframe[0]);
            PropertyValuesHolder propertyValuesHolderOfKeyframe2 = PropertyValuesHolder.ofKeyframe(SCALE_X, (Keyframe[]) Arrays.copyOf(keyframeArr2, keyframeArr2.length));
            Property SCALE_Y = View.SCALE_Y;
            cdhnwfbx.ivramyku(SCALE_Y, "SCALE_Y");
            Keyframe[] keyframeArr3 = (Keyframe[]) arrayListIkhwpfjl2.toArray(new Keyframe[0]);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(constraintLayout, new PropertyValuesHolder[]{propertyValuesHolderOfKeyframe, propertyValuesHolderOfKeyframe2, PropertyValuesHolder.ofKeyframe(SCALE_Y, (Keyframe[]) Arrays.copyOf(keyframeArr3, keyframeArr3.length))});
            objectAnimatorOfPropertyValuesHolder.setDuration(1700L);
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
            objectAnimatorOfPropertyValuesHolder.start();
            this.rmykpgbt = objectAnimatorOfPropertyValuesHolder;
        }
    }

    public final VoiceRoomActViewModel irmysgfb() {
        return (VoiceRoomActViewModel) this.vrmdykex.getValue();
    }

    @Override // irmyhnqs.rayksgxt
    public final void myweqsfj() {
        LinearLayout linearLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(linearLayout, "mBinding.root");
        hnqsgjbt.adhwqgfj(linearLayout, true);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        dyhsfjxt();
        ircdkpjt(vrahqpbl().rayksgxt);
        ircdkpjt(vrahqpbl().ameqpsol);
        vrahqpbl().rayksgxt.stop();
        vrahqpbl().ameqpsol.stop();
        vrahqpbl().rayksgxt.setOnBannerListener(null);
        vrahqpbl().ameqpsol.setOnBannerListener(null);
        rdynqpgu.vmkneqpo vmkneqpoVar = (com.voiceroom.ui.adapter.rayksgxt) this.vrdkhpbx.getValue();
        EmptyList emptyList = EmptyList.rayksgxt;
        vmkneqpoVar.setDatas(emptyList);
        ((com.voiceroom.ui.adapter.vmkneqpo) this.vryhnwqf.getValue()).setDatas(emptyList);
        vrahqpbl().rayksgxt.destroy();
        vrahqpbl().ameqpsol.destroy();
        vrahqpbl().cmnpsoju.vmkneqpo();
        myweqsfj.cmnpsoju(vrahqpbl().irdyhqob);
        vrahqpbl().rachnptu.irdyhqob(true);
        vrahqpbl().rachnptu.setImageDrawable((Drawable) null);
        this.rmdnweqx = false;
        super.onDestroyView();
    }

    public void onPause() {
        dyhsfjxt();
        super.onPause();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public void onResume() {
        boolean z;
        super.onResume();
        ikhwpfjl ikhwpfjlVar = (ikhwpfjl) vakesoft().vrmdykex.rayksgxt();
        if (ikhwpfjlVar != null) {
            if (ikhwpfjlVar.vmkneqpo <= 0 || !ikhwpfjlVar.ivramyku) {
                z = false;
            } else {
                long j = ikhwpfjlVar.rayksgxt;
                if (1 > j || j >= 11) {
                    z = false;
                } else {
                    z = true;
                }
            }
            iamdjlxu(ikhwpfjlVar.ameqpsol, z);
        }
    }

    @Override // irmyhnqs.ameqpsol
    public final void rcdeqgof() {
        LinearLayout linearLayout = vrahqpbl().vmkneqpo;
        cdhnwfbx.ivramyku(linearLayout, "mBinding.root");
        hnqsgjbt.cmnpsoju(linearLayout, true);
    }

    public final void ryqsgofu(irwesfbx irwesfbxVar) {
        Double dIkhwpfjl;
        if (irwesfbxVar == null) {
            hnqsgjbt.adhwqgfj(vrahqpbl().vrdkhpbx, false);
            return;
        }
        hnqsgjbt.adhwqgfj(vrahqpbl().vrdkhpbx, true);
        vrahqpbl().cmnpsoju.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        vrahqpbl().cmnpsoju.setPlayLoop(Integer.MAX_VALUE);
        AnimTypeEnum.vmkneqpo vmkneqpoVar = AnimTypeEnum.adhwqgfj;
        String strAmeqpsol = irwesfbxVar.ameqpsol();
        vmkneqpoVar.getClass();
        AnimTypeEnum animTypeEnumVmkneqpo = AnimTypeEnum.vmkneqpo.vmkneqpo(strAmeqpsol);
        if (animTypeEnumVmkneqpo == AnimTypeEnum.vrmdykex || animTypeEnumVmkneqpo == AnimTypeEnum.irdyhqob) {
            ivrmdkwl ivrmdkwlVarVrahqpbl = vrahqpbl();
            String strCmnpsoju = irwesfbxVar.cmnpsoju();
            if (strCmnpsoju == null) {
                strCmnpsoju = "";
            }
            ivrmdkwlVarVrahqpbl.cmnpsoju.ameqpsol(new com.example.common.widget.playresource.cmnpsoju(strCmnpsoju, animTypeEnumVmkneqpo, PlayAnimType.vrmdykex, (rayhgolt.cmnpsoju) null, 8, (rmykpgbt) null));
            hnqsgjbt.adhwqgfj(vrahqpbl().irdyhqob, false);
            hnqsgjbt.adhwqgfj(vrahqpbl().cmnpsoju, true);
        } else {
            vrahqpbl().cmnpsoju.vmkneqpo();
            float f = 48;
            myweqsfj.rmykpgbt(vrahqpbl().irdyhqob, irwesfbxVar.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            hnqsgjbt.adhwqgfj(vrahqpbl().irdyhqob, true);
            hnqsgjbt.adhwqgfj(vrahqpbl().cmnpsoju, false);
        }
        ivrmdkwl ivrmdkwlVarVrahqpbl2 = vrahqpbl();
        String strRayksgxt = irwesfbxVar.rayksgxt();
        ivrmdkwlVarVrahqpbl2.vryhnwqf.setProgress((int) ((strRayksgxt == null || (dIkhwpfjl = vryhnwqf.ikhwpfjl(strRayksgxt)) == null) ? 0.0d : dIkhwpfjl.doubleValue()));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        vrahqpbl().ameqpsol.addBannerLifecycleObserver(ircmdwstVar);
        vrahqpbl().rayksgxt.addBannerLifecycleObserver(ircmdwstVar);
        vakesoft().vrmdykex.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<ikhwpfjl, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0025  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ikhwpfjl ikhwpfjlVar) {
                boolean z;
                ikhwpfjl ikhwpfjlVar2 = ikhwpfjlVar;
                int i = ikhwpfjlVar2.vmkneqpo;
                int i2 = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                long j = ikhwpfjlVar2.cmnpsoju;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = VoiceRoomExpandFloatingButtonFragment.this;
                voiceRoomExpandFloatingButtonFragment.vradeblt(i, j);
                if (ikhwpfjlVar2.vmkneqpo <= 0 || !ikhwpfjlVar2.ivramyku) {
                    z = false;
                } else {
                    long j2 = ikhwpfjlVar2.rayksgxt;
                    if (1 > j2 || j2 >= 11) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                voiceRoomExpandFloatingButtonFragment.iamdjlxu(ikhwpfjlVar2.ameqpsol, z);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().irdyhqob.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<kotlin.cdhnwfbx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(kotlin.cdhnwfbx cdhnwfbxVar) {
                NestedScrollView nestedScrollView = VoiceRoomExpandFloatingButtonFragment.this.vrahqpbl().cdhnwfbx;
                nestedScrollView.vrdkhpbx(0 - nestedScrollView.getScrollX(), 0 - nestedScrollView.getScrollY(), false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().adhwqgfj.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.3
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:8:0x0024  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                boolean z;
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = VoiceRoomExpandFloatingButtonFragment.this;
                ImageView imageView = voiceRoomExpandFloatingButtonFragment.vrahqpbl().rmdnweqx;
                if (voiceRoomInfoBean2.ivmyhnfx()) {
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    z = true;
                    if (userBeanAmeqpsol != null && userBeanAmeqpsol.rkepsjbu()) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                hnqsgjbt.adhwqgfj(imageView, z);
                String strVmnepjlt = voiceRoomInfoBean2.vmnepjlt();
                if (strVmnepjlt != null) {
                    voiceRoomExpandFloatingButtonFragment.irmysgfb().rmdnweqx(strVmnepjlt);
                    voiceRoomExpandFloatingButtonFragment.irmysgfb().cmdkheqj(strVmnepjlt);
                    voiceRoomExpandFloatingButtonFragment.vakesoft().irdyhqob();
                    voiceRoomExpandFloatingButtonFragment.vakesoft().cmdkheqj();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vryhnwqf.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<irwesfbx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irwesfbx irwesfbxVar) {
                int i = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                VoiceRoomExpandFloatingButtonFragment.this.ryqsgofu(irwesfbxVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ihpsofjb.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<irwesfbx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irwesfbx irwesfbxVar) {
                String strVmnepjlt;
                int i = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = VoiceRoomExpandFloatingButtonFragment.this;
                voiceRoomExpandFloatingButtonFragment.ryqsgofu(irwesfbxVar);
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) voiceRoomExpandFloatingButtonFragment.vayhefxu().adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                    voiceRoomExpandFloatingButtonFragment.irmysgfb().cmdkheqj(strVmnepjlt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrdkhpbx.adhwqgfj(ircmdwstVar, new com.voiceroom.ui.fragment.agencysign.vmkneqpo(this, 1));
        irmysgfb().rmdnweqx.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomActLevelUpGradeAttachment.VoiceRoomActLevelUpGradeMsg voiceRoomActLevelUpGradeMsg) {
                String strVmnepjlt;
                int i = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = VoiceRoomExpandFloatingButtonFragment.this;
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) voiceRoomExpandFloatingButtonFragment.vayhefxu().adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                    voiceRoomExpandFloatingButtonFragment.irmysgfb().rmdnweqx(strVmnepjlt);
                    voiceRoomExpandFloatingButtonFragment.irmysgfb().cmdkheqj(strVmnepjlt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().rmykpgbt.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomActProgressAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomActProgressAttachment.vmkneqpo vmkneqpoVar) {
                Double dIkhwpfjl;
                ivrmdkwl ivrmdkwlVarVrahqpbl = VoiceRoomExpandFloatingButtonFragment.this.vrahqpbl();
                String strAmeqpsol = vmkneqpoVar.ameqpsol();
                ivrmdkwlVarVrahqpbl.vryhnwqf.setProgress((int) ((strAmeqpsol == null || (dIkhwpfjl = vryhnwqf.ikhwpfjl(strAmeqpsol)) == null) ? 0.0d : dIkhwpfjl.doubleValue()));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().adhwqgfj.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<GameResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameResponse gameResponse) {
                Collection collectionCmnpsoju;
                Collection collectionVmkneqpo;
                GameResponse gameResponse2 = gameResponse;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = VoiceRoomExpandFloatingButtonFragment.this;
                if (gameResponse2 == null || (collectionVmkneqpo = gameResponse2.vmkneqpo()) == null || !(!collectionVmkneqpo.isEmpty())) {
                    voiceRoomExpandFloatingButtonFragment.vrahqpbl().cmdkheqj.setVisibility(8);
                } else {
                    voiceRoomExpandFloatingButtonFragment.vrahqpbl().cmdkheqj.setVisibility(0);
                }
                if (gameResponse2 == null || (collectionCmnpsoju = gameResponse2.cmnpsoju()) == null || !(!collectionCmnpsoju.isEmpty())) {
                    ConstraintLayout constraintLayout = voiceRoomExpandFloatingButtonFragment.vrahqpbl().adhwqgfj;
                    cdhnwfbx.ivramyku(constraintLayout, "mBinding.clOutSideGames");
                    hnqsgjbt.adhwqgfj(constraintLayout, false);
                } else {
                    ConstraintLayout constraintLayout2 = voiceRoomExpandFloatingButtonFragment.vrahqpbl().adhwqgfj;
                    cdhnwfbx.ivramyku(constraintLayout2, "mBinding.clOutSideGames");
                    hnqsgjbt.adhwqgfj(constraintLayout2, true);
                    voiceRoomExpandFloatingButtonFragment.vrahqpbl().rayksgxt.setDatas(gameResponse2.cmnpsoju());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().ikhwpfjl.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends ivhgbltu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends ivhgbltu> list) {
                List<? extends ivhgbltu> list2 = list;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = VoiceRoomExpandFloatingButtonFragment.this;
                if (list2 == null || !(!((Collection) list2).isEmpty())) {
                    voiceRoomExpandFloatingButtonFragment.vrahqpbl().ikhwpfjl.setVisibility(8);
                } else {
                    voiceRoomExpandFloatingButtonFragment.vrahqpbl().ikhwpfjl.setVisibility(0);
                    voiceRoomExpandFloatingButtonFragment.vrahqpbl().ameqpsol.setDatas(list2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        LuckyBagListViewModel luckyBagListViewModel = (LuckyBagListViewModel) this.cmdkheqj.getValue();
        luckyBagListViewModel.cmdkheqj.adhwqgfj(ircmdwstVar, new cmnpsoju(new irckwqgf.rmykpgbt<LuckyBagListViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment.setLiveDataObserve.11
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(LuckyBagListViewModel.vmkneqpo vmkneqpoVar) {
                LuckyBagListViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof LuckyBagListViewModel.vmkneqpo.C٠٠٧٠vmkneqpo;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = VoiceRoomExpandFloatingButtonFragment.this;
                if (z) {
                    FragmentManager parentFragmentManager = voiceRoomExpandFloatingButtonFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    LuckyBagListViewModel.vmkneqpo.C٠٠٧٠vmkneqpo r8 = (LuckyBagListViewModel.vmkneqpo.C٠٠٧٠vmkneqpo) it;
                    String luckBagId = r8.vmkneqpo;
                    cdhnwfbx.adhwqgfj(luckBagId, "luckBagId");
                    String type = r8.cmnpsoju;
                    cdhnwfbx.adhwqgfj(type, "type");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/lucky_bag_result").withString("luckBagId", luckBagId).withString("type", type).navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_voiceroom/dialog/lucky_bag_result");
                } else if (it instanceof LuckyBagListViewModel.vmkneqpo.cmnpsoju) {
                    FragmentManager parentFragmentManager2 = voiceRoomExpandFloatingButtonFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                    String luckBagId2 = ((LuckyBagListViewModel.vmkneqpo.cmnpsoju) it).vmkneqpo;
                    cdhnwfbx.adhwqgfj(luckBagId2, "luckBagId");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation2 = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/open_lucky_bag").withString("luckBagId", luckBagId2).navigation();
                    cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation2).show(parentFragmentManager2, "/module_voiceroom/dialog/open_lucky_bag");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final VoiceRoomFloatingButtonViewModel vakesoft() {
        return (VoiceRoomFloatingButtonViewModel) this.ikhwpfjl.getValue();
    }

    public final VoiceRoomViewModel vayhefxu() {
        return (VoiceRoomViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rmykpgbt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                List listIvramyku = this.rayksgxt.requireActivity().getSupportFragmentManager().ameqpsol.ivramyku();
                cdhnwfbx.ivramyku(listIvramyku, "requireActivity().supportFragmentManager.fragments");
                ivramyku ivramykuVar = (ivramyku) rcmdsgjl.adhwqgfj(listIvramyku, ivramyku.class);
                if (ivramykuVar != null) {
                    ivramykuVar.vhneqgbt(0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = this.rayksgxt;
                FragmentManager parentFragmentManager = voiceRoomExpandFloatingButtonFragment.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) voiceRoomExpandFloatingButtonFragment.vayhefxu().adhwqgfj.rayksgxt();
                String strVmnepjlt = voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null;
                Serializable serializable = (Serializable) voiceRoomExpandFloatingButtonFragment.vakesoft().adhwqgfj.rayksgxt();
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/game_list").withString("roomId", strVmnepjlt).withSerializable("gameResponse", serializable).navigation();
                cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_voiceroom/dialog/game_list");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rmdnweqx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) voiceRoomExpandFloatingButtonFragment.vayhefxu().adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean != null && voiceRoomInfoBean.ivmyhnfx()) {
                    String strVmnepjlt = voiceRoomInfoBean.vmnepjlt();
                    FragmentManager parentFragmentManager = voiceRoomExpandFloatingButtonFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/homeowner_coin_rebate");
                    if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                        ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/homeowner_coin_rebate", "roomId", strVmnepjlt, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_voiceroom/dialog/homeowner_coin_rebate");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vrdkhpbx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                new VoiceRoomActDialogFragment().show(this.rayksgxt.getParentFragmentManager(), (String) null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rcmdsgjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.vrahqpbl().ivramyku.performClick();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomFloating.VoiceRoomExpandFloatingButtonFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                int i;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i2 = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                VoiceRoomExpandFloatingButtonFragment voiceRoomExpandFloatingButtonFragment = this.rayksgxt;
                ikhwpfjl ikhwpfjlVar = (ikhwpfjl) voiceRoomExpandFloatingButtonFragment.vakesoft().vrmdykex.rayksgxt();
                if (ikhwpfjlVar != null && (i = ikhwpfjlVar.vmkneqpo) > 0) {
                    if (i == 1) {
                        ((LuckyBagListViewModel) voiceRoomExpandFloatingButtonFragment.cmdkheqj.getValue()).irdyhqob(ikhwpfjlVar.ameqpsol);
                    } else {
                        LuckyBagListDialogFragment luckyBagListDialogFragment = new LuckyBagListDialogFragment();
                        FragmentManager parentFragmentManager = voiceRoomExpandFloatingButtonFragment.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        rcmdsgjl.rmdnweqx(luckyBagListDialogFragment, parentFragmentManager, "LuckyBagListDialogFragment");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ivrmdkwl ivrmdkwlVarVrahqpbl = vrahqpbl();
        final int i = 0;
        ivrmdkwlVarVrahqpbl.rayksgxt.setOnBannerListener(new OnBannerListener(this) { // from class: com.voiceroom.ui.fragment.voiceroomFloating.vmkneqpo
            public final /* synthetic */ VoiceRoomExpandFloatingButtonFragment ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // com.youth.banner.listener.OnBannerListener
            public final void OnBannerClick(Object obj, int i2) {
                GameItemBean gameItemBean;
                GameItemBean gameItemBean2;
                ivhgbltu ivhgbltuVar;
                FragmentActivity activity;
                VoiceRoomExpandFloatingButtonFragment this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i3 = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        GameResponse gameResponse = (GameResponse) this$0.vakesoft().adhwqgfj.rayksgxt();
                        if (gameResponse != null) {
                            List listCmnpsoju = gameResponse.cmnpsoju();
                            String strCmnpsoju = null;
                            String id = (listCmnpsoju == null || (gameItemBean2 = (GameItemBean) listCmnpsoju.get(i2)) == null) ? null : gameItemBean2.getId();
                            List listCmnpsoju2 = gameResponse.cmnpsoju();
                            if (listCmnpsoju2 != null && (gameItemBean = (GameItemBean) listCmnpsoju2.get(i2)) != null) {
                                strCmnpsoju = gameItemBean.cmnpsoju();
                            }
                            FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(id, strCmnpsoju, parentFragmentManager);
                        }
                        break;
                    default:
                        int i4 = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        List list = (List) this$0.vakesoft().ikhwpfjl.rayksgxt();
                        if (list != null && (ivhgbltuVar = (ivhgbltu) kotlin.collections.neqsfblt.ivhgbltu(list, i2)) != null && (activity = this$0.getActivity()) != null) {
                            if (!cdhnwfbx.vmkneqpo(rcmdsgjl.ameqpsol, ivhgbltuVar.vrmdykex())) {
                                rcmdsgjl.cmdkheqj(ivhgbltuVar, activity, false);
                            } else {
                                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_follow_room_haved);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        ivrmdkwl ivrmdkwlVarVrahqpbl2 = vrahqpbl();
        final int i2 = 1;
        ivrmdkwlVarVrahqpbl2.ameqpsol.setOnBannerListener(new OnBannerListener(this) { // from class: com.voiceroom.ui.fragment.voiceroomFloating.vmkneqpo
            public final /* synthetic */ VoiceRoomExpandFloatingButtonFragment ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // com.youth.banner.listener.OnBannerListener
            public final void OnBannerClick(Object obj, int i3) {
                GameItemBean gameItemBean;
                GameItemBean gameItemBean2;
                ivhgbltu ivhgbltuVar;
                FragmentActivity activity;
                VoiceRoomExpandFloatingButtonFragment this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i4 = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        GameResponse gameResponse = (GameResponse) this$0.vakesoft().adhwqgfj.rayksgxt();
                        if (gameResponse != null) {
                            List listCmnpsoju = gameResponse.cmnpsoju();
                            String strCmnpsoju = null;
                            String id = (listCmnpsoju == null || (gameItemBean2 = (GameItemBean) listCmnpsoju.get(i3)) == null) ? null : gameItemBean2.getId();
                            List listCmnpsoju2 = gameResponse.cmnpsoju();
                            if (listCmnpsoju2 != null && (gameItemBean = (GameItemBean) listCmnpsoju2.get(i3)) != null) {
                                strCmnpsoju = gameItemBean.cmnpsoju();
                            }
                            FragmentManager parentFragmentManager = this$0.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            ikhwqplt.vmkneqpo.cmnpsoju(id, strCmnpsoju, parentFragmentManager);
                        }
                        break;
                    default:
                        int i5 = VoiceRoomExpandFloatingButtonFragment.cdhnwfbx;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        List list = (List) this$0.vakesoft().ikhwpfjl.rayksgxt();
                        if (list != null && (ivhgbltuVar = (ivhgbltu) kotlin.collections.neqsfblt.ivhgbltu(list, i3)) != null && (activity = this$0.getActivity()) != null) {
                            if (!cdhnwfbx.vmkneqpo(rcmdsgjl.ameqpsol, ivhgbltuVar.vrmdykex())) {
                                rcmdsgjl.cmdkheqj(ivhgbltuVar, activity, false);
                            } else {
                                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_follow_room_haved);
                            }
                            break;
                        }
                        break;
                }
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        vrahqpbl().rachnptu.setLoops(Integer.MAX_VALUE);
        boolean z = false;
        vrahqpbl().rachnptu.setClearsAfterStop(false);
        vrahqpbl().rayksgxt.setAdapter((com.voiceroom.ui.adapter.rayksgxt) this.vrdkhpbx.getValue());
        ivrmdkwl ivrmdkwlVarVrahqpbl = vrahqpbl();
        ivrmdkwlVarVrahqpbl.rayksgxt.setIndicator(vrahqpbl().ihpsofjb, false);
        vrahqpbl().ameqpsol.setAdapter((com.voiceroom.ui.adapter.vmkneqpo) this.vryhnwqf.getValue());
        ivrmdkwl ivrmdkwlVarVrahqpbl2 = vrahqpbl();
        ivrmdkwlVarVrahqpbl2.ameqpsol.setIndicator(vrahqpbl().vrmdykex, false);
        ikhwpfjl ikhwpfjlVar = (ikhwpfjl) vakesoft().vrmdykex.rayksgxt();
        if (ikhwpfjlVar == null) {
            hnqsgjbt.adhwqgfj(vrahqpbl().ivramyku, false);
            hnqsgjbt.adhwqgfj(vrahqpbl().rcmdsgjl, false);
            hnqsgjbt.adhwqgfj(vrahqpbl().rachnptu, false);
            return;
        }
        long j = ikhwpfjlVar.cmnpsoju;
        int i = ikhwpfjlVar.vmkneqpo;
        vradeblt(i, j);
        if (i > 0 && ikhwpfjlVar.ivramyku) {
            long j2 = ikhwpfjlVar.rayksgxt;
            if (1 <= j2 && j2 < 11) {
                z = true;
            }
        }
        iamdjlxu(ikhwpfjlVar.ameqpsol, z);
    }

    public final void vradeblt(int i, long j) {
        boolean z = i > 0 && j > 0;
        hnqsgjbt.adhwqgfj(vrahqpbl().ivramyku, z);
        hnqsgjbt.adhwqgfj(vrahqpbl().rcmdsgjl, z);
        hnqsgjbt.adhwqgfj(vrahqpbl().rachnptu, z);
        if (z) {
            if (!this.rmdnweqx || vrahqpbl().rachnptu.getDrawable() == null) {
                this.rmdnweqx = true;
                vrahqpbl().rachnptu.rmdnweqx("voiceroom_lucky_bag.svga");
            } else if (!vrahqpbl().rachnptu.ivramyku) {
                vrahqpbl().rachnptu.ivramyku();
            }
            vrahqpbl().rachnptu.post(new cmdkheqj(this, 6));
        } else {
            vrahqpbl().rachnptu.irdyhqob(true);
            this.rmdnweqx = false;
        }
        vrahqpbl().rcmdsgjl.setText(com.example.common.utils.cmykqsjt.rayksgxt(Long.valueOf(j)));
        if (i <= 0) {
            hnqsgjbt.adhwqgfj(vrahqpbl().ircmdwst, false);
            return;
        }
        hnqsgjbt.adhwqgfj(vrahqpbl().ircmdwst, true);
        if (i > 99) {
            vrahqpbl().ircmdwst.setText("99+");
            vrahqpbl().ircmdwst.setBackgroundResource(R.mipmap.voiceroom_lucky_bag_red_ponit2);
            return;
        }
        vrahqpbl().ircmdwst.setText(String.valueOf(i));
        if (i < 10) {
            vrahqpbl().ircmdwst.setBackgroundResource(R.mipmap.voiceroom_lucky_bag_red_ponit1);
        } else {
            vrahqpbl().ircmdwst.setBackgroundResource(R.mipmap.voiceroom_lucky_bag_red_ponit2);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}