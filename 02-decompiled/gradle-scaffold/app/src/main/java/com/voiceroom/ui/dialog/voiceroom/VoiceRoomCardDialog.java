package com.voiceroom.ui.dialog.voiceroom;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.AgeGenderView;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.UserIdView;
import com.example.common.widget.VoiceRoomUserMedalView;
import com.example.module_net.response.UserBean;
import com.google.gson.annotations.SerializedName;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.bean.VoiceRoomUserInfoResponse;
import com.opensource.svgaplayer.SVGAImageView;
import com.voiceroom.services.RTCService;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.VoiceRoomChatInputDialog;
import com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog;
import com.voiceroom.ui.viewmodel.RoomUserInfoViewModelV2;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.widgets.VoiceRoomBaseMsgAvatar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rcmqpgjt.idwesgbx;
import rykwsojt.ivcdeofx;
import rykwsojt.vchwpgol;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomCardDialog extends BaseDialogFragment<ivcdeofx> {
    public boolean ircmdwst;
    public VoiceRoomInfoBean.MicInfo irdyhqob;
    public final ameqpsol rayksgxt = new ameqpsol(this);
    public final cmnpsoju ivramyku = new cmnpsoju(this);
    public final ViewModelLazy adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final UserOperateListAdapter ikhwpfjl = new UserOperateListAdapter();
    public final UserOperateRoomListAdapter vrmdykex = new UserOperateRoomListAdapter();
    public final kotlin.rayksgxt cmdkheqj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<CardMedalsAdapter>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog$cardMedalsAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final VoiceRoomCardDialog.CardMedalsAdapter invoke() {
            return new VoiceRoomCardDialog.CardMedalsAdapter();
        }
    });
    public final UserRoomOperateListBean rmdnweqx = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_MIC_DOWN, R.mipmap.voiceroom_icon_dialog_user_info_mic_out);
    public final UserRoomOperateListBean rmykpgbt = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_CLOSE_WHEAT, R.mipmap.voiceroom_icon_dialog_user_info_mic_open);
    public final UserRoomOperateListBean ihpsofjb = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_OPEN_WHEAT, R.mipmap.voiceroom_icon_dialog_user_info_hibi);
    public final UserRoomOperateListBean vrdkhpbx = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_CLEAR_DIAMONDS, R.mipmap.voiceroom_icon_dialog_user_info_clear_diamonds);
    public final UserRoomOperateListBean vryhnwqf = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_MIC_EXIT, R.mipmap.voiceroom_icon_dialog_user_info_mic_exit);
    public final ArrayList<UserRoomOperateListBean> cdhnwfbx = new ArrayList<>();
    public final List<UserOperateListBean> rachnptu = rachnptu.adhwqgfj(new UserOperateListBean(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_LIKE, R.mipmap.voiceroom_icon_dialog_user_info_followed, StringExtKt.rayksgxt(R.string.text_follow), null, 8, null), new UserOperateListBean(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_CHAT, R.mipmap.voiceroom_icon_dialog_user_info_chat, StringExtKt.rayksgxt(R.string.voiceroom_text_chat), null, 8, null), new UserOperateListBean(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_AT, R.mipmap.voiceroom_icon_dialog_user_info_at, StringExtKt.rayksgxt(R.string.voiceroom_text_at), null, 8, null), new UserOperateListBean(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_GIFT, R.mipmap.voiceroom_icon_dialog_user_info_gift, StringExtKt.rayksgxt(R.string.voiceroom_text_gift), null, 8, null));

    public static final class CardMedalsAdapter extends BaseBindingAdapter<String, rykwsojt.cmdkheqj> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.item_voice_room_card_medals, viewGroup, false);
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_card_medals_icon, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                return new rykwsojt.cmdkheqj(constraintLayoutInflate, imageViewIcdkqoxt);
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.iv_card_medals_icon)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            String str = (String) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            if (str == null || str.length() <= 0) {
                return;
            }
            float f = 30;
            myweqsfj.rmykpgbt(((rykwsojt.cmdkheqj) helper.ivramyku).cmnpsoju, str, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
        }
    }

    public static final class UserOperateListAdapter extends BaseBindingAdapter<UserOperateListBean, vchwpgol> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_item_user_card_operater, viewGroup, false);
            int i2 = R.id.iv_voice_room_user_card_operate;
            SVGAImageView sVGAImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_user_card_operate, constraintLayoutInflate);
            if (sVGAImageViewIcdkqoxt != null) {
                i2 = R.id.voice_room_tv_dialog_user_info_follow_tip;
                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_follow_tip, constraintLayoutInflate);
                if (marqueeTextViewIcdkqoxt != null) {
                    return new vchwpgol(constraintLayoutInflate, sVGAImageViewIcdkqoxt, marqueeTextViewIcdkqoxt);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            UserOperateListBean userOperateListBean = (UserOperateListBean) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            icdyhqxu.vmkneqpo vmkneqpoVar = helper.ivramyku;
            if (userOperateListBean != null) {
                ((vchwpgol) vmkneqpoVar).cmnpsoju.setImageResource(userOperateListBean.vmkneqpo());
            }
            ((vchwpgol) vmkneqpoVar).ameqpsol.setText(userOperateListBean != null ? userOperateListBean.cmnpsoju() : null);
        }
    }

    public static final class UserOperateRoomListAdapter extends BaseBindingAdapter<UserRoomOperateListBean, rykwsojt.rachnptu> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voice_room_item_user_room_card_operate, viewGroup, false);
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_item_user_room_card_operate, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                return new rykwsojt.rachnptu(constraintLayoutInflate, imageViewIcdkqoxt);
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.iv_voice_room_item_user_room_card_operate)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            UserRoomOperateListBean userRoomOperateListBean = (UserRoomOperateListBean) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            if (userRoomOperateListBean != null) {
                ((rykwsojt.rachnptu) helper.ivramyku).cmnpsoju.setImageResource(userRoomOperateListBean.vmkneqpo());
            }
        }
    }

    public static final class UserRoomOperateListBean {

        @SerializedName("src")
        private final int src;

        @SerializedName("typeEnum")
        private final UserCardRoomOperateEnum typeEnum;

        public enum UserCardRoomOperateEnum {
            USER_CARD_ROOM_OPERATE_MIC_DOWN(1),
            USER_CARD_ROOM_OPERATE_CLOSE_WHEAT(2),
            USER_CARD_ROOM_OPERATE_OPEN_WHEAT(3),
            USER_CARD_ROOM_OPERATE_CLEAR_DIAMONDS(4),
            USER_CARD_ROOM_OPERATE_MIC_EXIT(5);

            public final int rayksgxt;

            UserCardRoomOperateEnum(int i) {
                this.rayksgxt = i;
            }
        }

        public UserRoomOperateListBean(UserCardRoomOperateEnum typeEnum, int i) {
            cdhnwfbx.adhwqgfj(typeEnum, "typeEnum");
            this.typeEnum = typeEnum;
            this.src = i;
        }

        public final UserCardRoomOperateEnum cmnpsoju() {
            return this.typeEnum;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserRoomOperateListBean)) {
                return false;
            }
            UserRoomOperateListBean userRoomOperateListBean = (UserRoomOperateListBean) obj;
            return this.typeEnum == userRoomOperateListBean.typeEnum && this.src == userRoomOperateListBean.src;
        }

        public final int hashCode() {
            return Integer.hashCode(this.src) + (this.typeEnum.hashCode() * 31);
        }

        public final String toString() {
            return "UserRoomOperateListBean(typeEnum=" + this.typeEnum + ", src=" + this.src + ")";
        }

        public final int vmkneqpo() {
            return this.src;
        }
    }

    public static final class ameqpsol implements kotlin.rayksgxt<RoomUserInfoViewModelV2> {
        public final /* synthetic */ Fragment ivramyku;
        public RoomUserInfoViewModelV2 rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.RoomUserInfoViewModelV2, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final RoomUserInfoViewModelV2 getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            RoomUserInfoViewModelV2 roomUserInfoViewModelV2 = this.rayksgxt;
            if (roomUserInfoViewModelV2 != null) {
                return roomUserInfoViewModelV2;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(RoomUserInfoViewModelV2.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final void vrahqpbl(VoiceRoomCardDialog voiceRoomCardDialog, VoiceRoomUserInfoResponse voiceRoomUserInfoResponse) {
        VoiceRoomInfoBean voiceRoomInfoBean;
        VoiceRoomInfoBean voiceRoomInfoBean2;
        VoiceRoomInfoBean voiceRoomInfoBean3;
        VoiceRoomInfoBean voiceRoomInfoBean4;
        ArrayList<UserRoomOperateListBean> arrayList = voiceRoomCardDialog.cdhnwfbx;
        arrayList.clear();
        boolean z = voiceRoomCardDialog.ircmdwst;
        UserRoomOperateListBean userRoomOperateListBean = voiceRoomCardDialog.ihpsofjb;
        UserRoomOperateListBean userRoomOperateListBean2 = voiceRoomCardDialog.rmykpgbt;
        UserRoomOperateListBean userRoomOperateListBean3 = voiceRoomCardDialog.rmdnweqx;
        if (z) {
            if (voiceRoomCardDialog.irdyhqob != null) {
                arrayList.add(userRoomOperateListBean3);
            }
            if (voiceRoomCardDialog.irdyhqob != null && (((voiceRoomInfoBean = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt()) != null && voiceRoomInfoBean.cmhnepox()) || ((voiceRoomInfoBean2 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt()) != null && voiceRoomInfoBean2.ivmyhnfx()))) {
                VoiceRoomInfoBean.MicInfo micInfo = voiceRoomCardDialog.irdyhqob;
                if (micInfo == null || !micInfo.ikhwpfjl()) {
                    arrayList.add(userRoomOperateListBean);
                } else {
                    arrayList.add(userRoomOperateListBean2);
                }
            }
        } else {
            if (voiceRoomCardDialog.irdyhqob != null) {
                VoiceRoomInfoBean voiceRoomInfoBean5 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt();
                if (voiceRoomInfoBean5 == null || !voiceRoomInfoBean5.ivmyhnfx()) {
                    VoiceRoomInfoBean voiceRoomInfoBean6 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt();
                    if (voiceRoomInfoBean6 != null && voiceRoomInfoBean6.cmhnepox() && !voiceRoomUserInfoResponse.rcwepsjb() && !voiceRoomUserInfoResponse.irayejlu()) {
                        arrayList.add(userRoomOperateListBean3);
                    }
                } else {
                    arrayList.add(userRoomOperateListBean3);
                }
                VoiceRoomInfoBean voiceRoomInfoBean7 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt();
                if ((voiceRoomInfoBean7 != null && voiceRoomInfoBean7.ivmyhnfx()) || ((voiceRoomInfoBean4 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt()) != null && voiceRoomInfoBean4.cmhnepox())) {
                    VoiceRoomInfoBean.MicInfo micInfo2 = voiceRoomCardDialog.irdyhqob;
                    if (micInfo2 == null || !micInfo2.ikhwpfjl()) {
                        arrayList.add(userRoomOperateListBean);
                    } else {
                        arrayList.add(userRoomOperateListBean2);
                    }
                }
            }
            VoiceRoomInfoBean voiceRoomInfoBean8 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt();
            if ((voiceRoomInfoBean8 != null && voiceRoomInfoBean8.ivmyhnfx()) || ((voiceRoomInfoBean3 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt()) != null && voiceRoomInfoBean3.cmhnepox())) {
                arrayList.add(voiceRoomCardDialog.vrdkhpbx);
            }
            VoiceRoomInfoBean voiceRoomInfoBean9 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt();
            UserRoomOperateListBean userRoomOperateListBean4 = voiceRoomCardDialog.vryhnwqf;
            if (voiceRoomInfoBean9 == null || !voiceRoomInfoBean9.ivmyhnfx()) {
                VoiceRoomInfoBean voiceRoomInfoBean10 = (VoiceRoomInfoBean) voiceRoomCardDialog.mdkepoxu().vrmdykex.rayksgxt();
                if (voiceRoomInfoBean10 != null && voiceRoomInfoBean10.cmhnepox() && !voiceRoomUserInfoResponse.rcwepsjb() && !voiceRoomUserInfoResponse.irayejlu()) {
                    arrayList.add(userRoomOperateListBean4);
                }
            } else {
                arrayList.add(userRoomOperateListBean4);
            }
        }
        if (arrayList.isEmpty()) {
            ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vrmdykex.setVisibility(8);
            return;
        }
        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vrmdykex.setVisibility(0);
        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vrmdykex.setLayoutManager(new GridLayoutManager(voiceRoomCardDialog.requireContext(), arrayList.size()));
        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vrmdykex.addItemDecoration(new rdynqpgu.ivramyku(arrayList.size(), 16, 16, 1, 872415231));
        RecyclerView recyclerView = ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vrmdykex;
        UserOperateRoomListAdapter userOperateRoomListAdapter = voiceRoomCardDialog.vrmdykex;
        recyclerView.setAdapter(userOperateRoomListAdapter);
        userOperateRoomListAdapter.vmnepjlt(arrayList);
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        final String string = arguments != null ? arguments.getString("userId") : null;
        if (string != null && string.length() == 0) {
            dismissAllowingStateLoss();
        }
        mdkepoxu().rmdnweqx.ihpsofjb(string);
        mdkepoxu().cmdkheqj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                if (str != null) {
                    VoiceRoomCardDialog.this.mdkepoxu().cmdkheqj();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((ivcdeofx) ((BaseDialogFragment) this).mBinding).cmdkheqj.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        ((ivcdeofx) ((BaseDialogFragment) this).mBinding).cmdkheqj.setAdapter((CardMedalsAdapter) this.cmdkheqj.getValue());
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(string, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null);
        this.ircmdwst = zVmkneqpo;
        if (zVmkneqpo) {
            ((ivcdeofx) ((BaseDialogFragment) this).mBinding).irdyhqob.setVisibility(8);
            ((ivcdeofx) ((BaseDialogFragment) this).mBinding).rcmdsgjl.setVisibility(4);
        } else {
            ((ivcdeofx) ((BaseDialogFragment) this).mBinding).irdyhqob.setVisibility(0);
            ((ivcdeofx) ((BaseDialogFragment) this).mBinding).rcmdsgjl.setVisibility(0);
            ((ivcdeofx) ((BaseDialogFragment) this).mBinding).irdyhqob.setLayoutManager(new GridLayoutManager(requireContext(), 4));
            ((ivcdeofx) ((BaseDialogFragment) this).mBinding).irdyhqob.setAdapter(this.ikhwpfjl);
        }
        vcdkgjlt();
        ((VoiceRoomViewModel) this.adhwqgfj.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                boolean zIvmyhnfx = voiceRoomInfoBean2.ivmyhnfx();
                VoiceRoomCardDialog voiceRoomCardDialog = VoiceRoomCardDialog.this;
                if (zIvmyhnfx || voiceRoomInfoBean2.cmhnepox()) {
                    ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rcmdsgjl.setImageResource(R.mipmap.voiceroom_icon_dialog_user_info_more);
                } else {
                    ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rcmdsgjl.setImageResource(R.mipmap.voiceroom_icon_room_info_report);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomMicViewModel) this.ivramyku.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog.bindData.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                Object next;
                VoiceRoomInfoBean.User userIvramyku;
                List<? extends VoiceRoomInfoBean.MicInfo> it = list;
                cdhnwfbx.ivramyku(it, "it");
                Iterator it2 = ((Iterable) it).iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    userIvramyku = ((VoiceRoomInfoBean.MicInfo) next).ivramyku();
                } while (!cdhnwfbx.vmkneqpo(userIvramyku != null ? userIvramyku.getId() : null, string));
                VoiceRoomInfoBean.MicInfo micInfo = (VoiceRoomInfoBean.MicInfo) next;
                VoiceRoomCardDialog.this.irdyhqob = micInfo != null ? VoiceRoomInfoBean.MicInfo.vmkneqpo(micInfo) : null;
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<idwesgbx, kotlin.cdhnwfbx>(this) { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog.bindData.4
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.ivramyku = this;
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(idwesgbx idwesgbxVar) {
                String str;
                idwesgbx idwesgbxVar2 = idwesgbxVar;
                if (idwesgbxVar2 != null && idwesgbxVar2.cmnpsoju() && (str = string) != null) {
                    VoiceRoomCardDialog voiceRoomCardDialog = this.ivramyku;
                    FragmentManager parentFragmentManager = voiceRoomCardDialog.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                    String avatar = userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getAvatar() : null;
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) voiceRoomCardDialog.mdkepoxu().adhwqgfj.rayksgxt();
                    String strVrmdykex = StringExtKt.vrmdykex(voiceRoomUserInfoResponse != null ? voiceRoomUserInfoResponse.getAvatar() : null);
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) voiceRoomCardDialog.mdkepoxu().adhwqgfj.rayksgxt();
                    String strAkwqpsfx = voiceRoomUserInfoResponse2 != null ? voiceRoomUserInfoResponse2.akwqpsfx() : null;
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/dialog/mutualFollow").withString("otherUserId", str).withString("myAvatar", avatar).withString("otherAvatar", strVrmdykex).withString("otherUserName", strAkwqpsfx).navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                cdhnwfbx.ivramyku(it, "it");
                if (it.booleanValue()) {
                    VoiceRoomCardDialog voiceRoomCardDialog = VoiceRoomCardDialog.this;
                    int i = ((UserOperateListBean) voiceRoomCardDialog.rachnptu.get(0)).ameqpsol().rayksgxt;
                    List<UserOperateListBean> list = voiceRoomCardDialog.rachnptu;
                    if (i == 2) {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.voiceroom_icon_dialog_user_info_follow);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.voiceroom_text_followed));
                    } else {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_UN_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.voiceroom_icon_dialog_user_info_followed);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.text_follow));
                    }
                    voiceRoomCardDialog.ikhwpfjl.notifyItemChanged(0);
                    voiceRoomCardDialog.mdkepoxu().ikhwpfjl.ihpsofjb(Boolean.FALSE);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                VoiceRoomCardDialog voiceRoomCardDialog = VoiceRoomCardDialog.this;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) voiceRoomCardDialog.mdkepoxu().adhwqgfj.rayksgxt();
                if (voiceRoomUserInfoResponse != null) {
                    VoiceRoomCardDialog.vrahqpbl(voiceRoomCardDialog, voiceRoomUserInfoResponse);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomUserInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog.bindData.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomUserInfoResponse voiceRoomUserInfoResponse) throws NoSuchElementException, IllegalArgumentException {
                String upperCase;
                String str;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = voiceRoomUserInfoResponse;
                if (voiceRoomUserInfoResponse2 != null) {
                    VoiceRoomCardDialog voiceRoomCardDialog = VoiceRoomCardDialog.this;
                    VoiceRoomCardDialog.vrahqpbl(voiceRoomCardDialog, voiceRoomUserInfoResponse2);
                    Iterable iterableRkepsjbu = voiceRoomUserInfoResponse2.rkepsjbu();
                    if (iterableRkepsjbu == null) {
                        iterableRkepsjbu = EmptyList.rayksgxt;
                    }
                    ArrayList arrayListCmykqsjt = kotlin.collections.neqsfblt.cmykqsjt(iterableRkepsjbu, 4);
                    if (arrayListCmykqsjt.size() < 4) {
                        Collection collection = (Collection) arrayListCmykqsjt;
                        int size = 4 - arrayListCmykqsjt.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i = 0; i < size; i++) {
                            arrayList.add((Object) null);
                        }
                        arrayListCmykqsjt = kotlin.collections.neqsfblt.idynwqps(collection, arrayList);
                    }
                    ((CardMedalsAdapter) voiceRoomCardDialog.cmdkheqj.getValue()).vmnepjlt(arrayListCmykqsjt);
                    boolean zVmkneqpo2 = cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse2.vrdkhpbx(), Boolean.TRUE);
                    List<UserOperateListBean> list = voiceRoomCardDialog.rachnptu;
                    if (zVmkneqpo2) {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.voiceroom_icon_dialog_user_info_follow);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.voiceroom_text_followed));
                    } else {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_UN_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.voiceroom_icon_dialog_user_info_followed);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.text_follow));
                    }
                    voiceRoomCardDialog.ikhwpfjl.vmnepjlt(list);
                    VoiceRoomBaseMsgAvatar.rayksgxt(((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vryhnwqf, voiceRoomUserInfoResponse2.getAvatar(), voiceRoomUserInfoResponse2.rcmdsgjl(), voiceRoomUserInfoResponse2.myweqsfj(), voiceRoomUserInfoResponse2.akwqpsfx(), 16);
                    String strAdhwqgfj = voiceRoomUserInfoResponse2.adhwqgfj();
                    if (strAdhwqgfj != null) {
                        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).cmnpsoju.setBackgroundColor(Color.parseColor(strAdhwqgfj));
                    }
                    String strIvramyku = voiceRoomUserInfoResponse2.ivramyku();
                    if (strIvramyku != null) {
                        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rmdnweqx.rmykpgbt(0, 0, strIvramyku);
                    }
                    String strVrmdykex = voiceRoomUserInfoResponse2.vrmdykex();
                    if (strVrmdykex != null) {
                        if (StringExtKt.adhwqgfj(voiceRoomUserInfoResponse2.ikhwpfjl())) {
                            ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rmykpgbt.rmykpgbt(0, 0, strVrmdykex);
                        } else {
                            myweqsfj.rmykpgbt(((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rmykpgbt, strVrmdykex, iramdesf.vmkneqpo(250), iramdesf.vmkneqpo(56), 0);
                        }
                    }
                    ImageView imageView = ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).ivramyku;
                    String strIrcmdwst = voiceRoomUserInfoResponse2.ircmdwst();
                    hnqsgjbt.adhwqgfj(imageView, !(strIrcmdwst == null || strIrcmdwst.length() == 0));
                    String strIrcmdwst2 = voiceRoomUserInfoResponse2.ircmdwst();
                    if (strIrcmdwst2 != null && strIrcmdwst2.length() != 0) {
                        myweqsfj.vrmdykex(imageView, voiceRoomUserInfoResponse2.ircmdwst(), false, false, (Float) null);
                    }
                    MarqueeTextView marqueeTextView = ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).ivhgbltu;
                    String strIrcmdwst3 = voiceRoomUserInfoResponse2.ircmdwst();
                    hnqsgjbt.adhwqgfj(marqueeTextView, !(strIrcmdwst3 == null || strIrcmdwst3.length() == 0));
                    String strIrcmdwst4 = voiceRoomUserInfoResponse2.ircmdwst();
                    if (strIrcmdwst4 != null && strIrcmdwst4.length() != 0) {
                        marqueeTextView.setText(voiceRoomUserInfoResponse2.rachnptu());
                    }
                    ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rweobxtu.setText(voiceRoomUserInfoResponse2.akwqpsfx());
                    hnqsgjbt.rayksgxt(((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rweobxtu, voiceRoomUserInfoResponse2.imykhjxu(), R.color.color_white);
                    ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rkepsjbu.setUserId(new UserIdView.vmkneqpo(voiceRoomUserInfoResponse2.keqpflxu(), voiceRoomUserInfoResponse2.getId(), voiceRoomUserInfoResponse2.rmdnweqx(), voiceRoomUserInfoResponse2.ivhgbltu()));
                    myweqsfj.ivramyku(((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).icdkqoxt, rmwflxtu.ameqpsol.vmkneqpo(voiceRoomCardDialog.getActivity(), voiceRoomUserInfoResponse2.imynwpfb()), 4.0f);
                    TextView textView = ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).neqsfblt;
                    String strIrdyhqob = voiceRoomUserInfoResponse2.irdyhqob();
                    if (strIrdyhqob == null) {
                        strIrdyhqob = voiceRoomUserInfoResponse2.imynwpfb();
                    }
                    if (strIrdyhqob != null) {
                        upperCase = strIrdyhqob.toUpperCase(Locale.ROOT);
                        cdhnwfbx.ivramyku(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    } else {
                        upperCase = null;
                    }
                    textView.setText(upperCase);
                    ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rmkwqpsb.cmnpsoju(voiceRoomUserInfoResponse2.cmnpsoju(), voiceRoomUserInfoResponse2.cdhnwfbx());
                    ArrayList arrayList2 = new ArrayList();
                    String strIrneqjbt = voiceRoomUserInfoResponse2.irneqjbt();
                    if (strIrneqjbt != null) {
                        arrayList2.add(new VoiceRoomUserMedalView.cmnpsoju(strIrneqjbt, (View) null));
                    }
                    Iterable iterableRmkwqpsb = voiceRoomUserInfoResponse2.rmkwqpsb();
                    if (iterableRmkwqpsb != null) {
                        Iterator it = iterableRmkwqpsb.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new VoiceRoomUserMedalView.cmnpsoju((String) it.next(), (View) null));
                        }
                    }
                    List listNeqsfblt = voiceRoomUserInfoResponse2.neqsfblt();
                    if (listNeqsfblt != null && (str = (String) kotlin.collections.neqsfblt.rmkwqpsb(listNeqsfblt)) != null) {
                        arrayList2.add(new VoiceRoomUserMedalView.cmnpsoju(str, (View) null));
                    }
                    ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).myweqsfj.rayksgxt(arrayList2, (LinkedHashMap) null);
                    VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj();
                    if (vmkneqpoVarCmdkheqj != null) {
                        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).adhwqgfj.vmkneqpo();
                        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).ihpsofjb.setImageDrawable((Drawable) null);
                        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rayksgxt.setImageDrawable((Drawable) null);
                        ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).ikhwpfjl.vmkneqpo();
                        VoiceRoomBaseMsgAvatar.rayksgxt(((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).adhwqgfj, vmkneqpoVarCmdkheqj.rmykpgbt(), vmkneqpoVarCmdkheqj.irdyhqob(), vmkneqpoVarCmdkheqj.cmdkheqj(), vmkneqpoVarCmdkheqj.ihpsofjb(), 16);
                        String strRmdnweqx = vmkneqpoVarCmdkheqj.rmdnweqx();
                        if (strRmdnweqx != null) {
                            ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).ihpsofjb.rmykpgbt(0, 0, strRmdnweqx);
                        }
                        String strVmkneqpo = vmkneqpoVarCmdkheqj.vmkneqpo();
                        if (strVmkneqpo != null) {
                            myweqsfj.rmykpgbt(((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).rayksgxt, strVmkneqpo, iramdesf.vmkneqpo(237), iramdesf.vmkneqpo(75), 0);
                        }
                        String strIvramyku2 = vmkneqpoVarCmdkheqj.ivramyku();
                        kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strIvramyku2, "YES")) {
                            TextView textView2 = ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vrdkhpbx;
                            String string2 = voiceRoomCardDialog.getString(R.string.text_fall_in_love);
                            cdhnwfbx.ivramyku(string2, "getString(com.wanxing.mo…string.text_fall_in_love)");
                            textView2.setText(" " + String.format(string2, Arrays.copyOf(new Object[]{vmkneqpoVarCmdkheqj.cmnpsoju()}, 1)) + " ");
                            VoiceRoomBaseMsgAvatar.rayksgxt(((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).ikhwpfjl, vmkneqpoVarCmdkheqj.adhwqgfj(), vmkneqpoVarCmdkheqj.ameqpsol(), vmkneqpoVarCmdkheqj.rayksgxt(), vmkneqpoVarCmdkheqj.vrmdykex(), 16);
                        } else {
                            ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).vrdkhpbx.setText(" " + voiceRoomCardDialog.getString(R.string.text_waiting_for_love) + " ");
                            ((ivcdeofx) ((BaseDialogFragment) voiceRoomCardDialog).mBinding).ikhwpfjl.setAvatarRes(R.mipmap.icon_user_info_cp_avatar);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_user_card, viewGroup, false);
        int i = R.id.bv_voice_room_game_list;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_voice_room_game_list, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.fr_voice_room_card_cp;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fr_voice_room_card_cp, constraintLayoutInflate) != null) {
                i = R.id.fr_voice_room_card_medals;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fr_voice_room_card_medals, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.img_voice_room_card_cp_bg;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_card_cp_bg, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.iv_voice_room_card_medals_tip;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_card_medals_tip, constraintLayoutInflate) != null) {
                            i = R.id.iv_voice_room_tv_dialog_user_info_agency;
                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_tv_dialog_user_info_agency, constraintLayoutInflate);
                            if (imageViewIcdkqoxt2 != null) {
                                i = R.id.myAvatar;
                                VoiceRoomBaseMsgAvatar voiceRoomBaseMsgAvatarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.myAvatar, constraintLayoutInflate);
                                if (voiceRoomBaseMsgAvatarIcdkqoxt != null) {
                                    i = R.id.otherAvatar;
                                    VoiceRoomBaseMsgAvatar voiceRoomBaseMsgAvatarIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.otherAvatar, constraintLayoutInflate);
                                    if (voiceRoomBaseMsgAvatarIcdkqoxt2 != null) {
                                        i = R.id.rv_user_mic_operate_list;
                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_mic_operate_list, constraintLayoutInflate);
                                        if (recyclerViewIcdkqoxt != null) {
                                            i = R.id.rv_user_operate_list;
                                            RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_user_operate_list, constraintLayoutInflate);
                                            if (recyclerViewIcdkqoxt2 != null) {
                                                i = R.id.rv_voice_room_car_medals_list;
                                                RecyclerView recyclerViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_car_medals_list, constraintLayoutInflate);
                                                if (recyclerViewIcdkqoxt3 != null) {
                                                    i = R.id.svg_voice_room_card_bg;
                                                    SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svg_voice_room_card_bg, constraintLayoutInflate);
                                                    if (sVGAImageView2Icdkqoxt != null) {
                                                        i = R.id.svga_dialog_card_user_info;
                                                        SVGAImageView2 sVGAImageView2Icdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_dialog_card_user_info, constraintLayoutInflate);
                                                        if (sVGAImageView2Icdkqoxt2 != null) {
                                                            i = R.id.svga_voice_room_card_cp_anim;
                                                            SVGAImageView2 sVGAImageView2Icdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_voice_room_card_cp_anim, constraintLayoutInflate);
                                                            if (sVGAImageView2Icdkqoxt3 != null) {
                                                                i = R.id.tv_other_user_info_level;
                                                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_other_user_info_level, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt != null) {
                                                                    i = R.id.tv_voice_room_card_medals_tip;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_card_medals_tip, constraintLayoutInflate) != null) {
                                                                        i = R.id.userAvatar;
                                                                        VoiceRoomBaseMsgAvatar voiceRoomBaseMsgAvatarIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.userAvatar, constraintLayoutInflate);
                                                                        if (voiceRoomBaseMsgAvatarIcdkqoxt3 != null) {
                                                                            i = R.id.view;
                                                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
                                                                            if (viewIcdkqoxt2 != null) {
                                                                                i = R.id.view_voice_room_card_cp_top;
                                                                                View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_card_cp_top, constraintLayoutInflate);
                                                                                if (viewIcdkqoxt3 != null) {
                                                                                    i = R.id.voice_room_iv_dialog_room_info_cp;
                                                                                    ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_room_info_cp, constraintLayoutInflate);
                                                                                    if (imageViewIcdkqoxt3 != null) {
                                                                                        i = R.id.voice_room_iv_dialog_room_info_more;
                                                                                        ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_room_info_more, constraintLayoutInflate);
                                                                                        if (imageViewIcdkqoxt4 != null) {
                                                                                            i = R.id.voice_room_iv_dialog_user_info_medal;
                                                                                            VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_user_info_medal, constraintLayoutInflate);
                                                                                            if (voiceRoomUserMedalViewIcdkqoxt != null) {
                                                                                                i = R.id.voice_room_iv_dialog_user_info_region;
                                                                                                ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_user_info_region, constraintLayoutInflate);
                                                                                                if (imageViewIcdkqoxt5 != null) {
                                                                                                    i = R.id.voice_room_tv_dialog_user_info_age;
                                                                                                    AgeGenderView ageGenderViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_age, constraintLayoutInflate);
                                                                                                    if (ageGenderViewIcdkqoxt != null) {
                                                                                                        i = R.id.voice_room_tv_dialog_user_info_agency;
                                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_agency, constraintLayoutInflate);
                                                                                                        if (marqueeTextViewIcdkqoxt != null) {
                                                                                                            i = R.id.voice_room_tv_dialog_user_info_cute_id;
                                                                                                            UserIdView userIdViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_cute_id, constraintLayoutInflate);
                                                                                                            if (userIdViewIcdkqoxt != null) {
                                                                                                                i = R.id.voice_room_tv_dialog_user_info_nickname;
                                                                                                                GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_nickname, constraintLayoutInflate);
                                                                                                                if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                                                                                    i = R.id.voice_room_tv_dialog_user_info_region;
                                                                                                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_region, constraintLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt2 != null) {
                                                                                                                        return new ivcdeofx(constraintLayoutInflate, viewIcdkqoxt, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, voiceRoomBaseMsgAvatarIcdkqoxt, voiceRoomBaseMsgAvatarIcdkqoxt2, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, recyclerViewIcdkqoxt3, sVGAImageView2Icdkqoxt, sVGAImageView2Icdkqoxt2, sVGAImageView2Icdkqoxt3, textViewIcdkqoxt, voiceRoomBaseMsgAvatarIcdkqoxt3, viewIcdkqoxt2, viewIcdkqoxt3, imageViewIcdkqoxt3, imageViewIcdkqoxt4, voiceRoomUserMedalViewIcdkqoxt, imageViewIcdkqoxt5, ageGenderViewIcdkqoxt, marqueeTextViewIcdkqoxt, userIdViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt, textViewIcdkqoxt2);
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
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final RoomUserInfoViewModelV2 mdkepoxu() {
        return (RoomUserInfoViewModelV2) this.rayksgxt.getValue();
    }

    public final void onDestroyView() {
        try {
            ivcdeofx ivcdeofxVar = (ivcdeofx) ((BaseDialogFragment) this).mBinding;
            VoiceRoomBaseMsgAvatar voiceRoomBaseMsgAvatar = ivcdeofxVar.vryhnwqf;
            VoiceRoomUserMedalView voiceRoomUserMedalView = ivcdeofxVar.myweqsfj;
            voiceRoomBaseMsgAvatar.vmkneqpo();
            ivcdeofxVar.adhwqgfj.vmkneqpo();
            ivcdeofxVar.ikhwpfjl.vmkneqpo();
            ImageView voiceRoomIvDialogUserInfoRegion = ivcdeofxVar.icdkqoxt;
            cdhnwfbx.ivramyku(voiceRoomIvDialogUserInfoRegion, "voiceRoomIvDialogUserInfoRegion");
            myweqsfj.cmnpsoju(voiceRoomIvDialogUserInfoRegion);
            ImageView voiceRoomIvDialogRoomInfoMore = ivcdeofxVar.rcmdsgjl;
            cdhnwfbx.ivramyku(voiceRoomIvDialogRoomInfoMore, "voiceRoomIvDialogRoomInfoMore");
            myweqsfj.cmnpsoju(voiceRoomIvDialogRoomInfoMore);
            ImageView imgVoiceRoomCardCpBg = ivcdeofxVar.rayksgxt;
            cdhnwfbx.ivramyku(imgVoiceRoomCardCpBg, "imgVoiceRoomCardCpBg");
            myweqsfj.cmnpsoju(imgVoiceRoomCardCpBg);
            ImageView ivVoiceRoomTvDialogUserInfoAgency = ivcdeofxVar.ivramyku;
            cdhnwfbx.ivramyku(ivVoiceRoomTvDialogUserInfoAgency, "ivVoiceRoomTvDialogUserInfoAgency");
            myweqsfj.cmnpsoju(ivVoiceRoomTvDialogUserInfoAgency);
            try {
                int childCount = voiceRoomUserMedalView.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    ImageView childAt = voiceRoomUserMedalView.getChildAt(i);
                    if (childAt instanceof ImageView) {
                        myweqsfj.cmnpsoju(childAt);
                    }
                }
            } catch (Exception unused) {
            }
            ivcdeofxVar.rmdnweqx.setImageDrawable((Drawable) null);
            ivcdeofxVar.rmykpgbt.setImageDrawable((Drawable) null);
            ivcdeofxVar.ihpsofjb.setImageDrawable((Drawable) null);
            try {
                RecyclerView recyclerView = ((ivcdeofx) ((BaseDialogFragment) this).mBinding).cmdkheqj;
                cdhnwfbx.ivramyku(recyclerView, "mBinding.rvVoiceRoomCarMedalsList");
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    int childCount2 = layoutManager.getChildCount();
                    for (int i2 = 0; i2 < childCount2; i2++) {
                        View childAt2 = layoutManager.getChildAt(i2);
                        ImageView imageView = childAt2 != null ? (ImageView) childAt2.findViewById(R.id.iv_card_medals_icon) : null;
                        if (imageView != null) {
                            myweqsfj.cmnpsoju(imageView);
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroyView();
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.0f;
        }
        Dialog dialog2 = getDialog();
        Window window2 = dialog2 != null ? dialog2.getWindow() : null;
        if (window2 == null) {
            return;
        }
        window2.setAttributes(attributes);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vcdkgjlt() {
        final int i = 0;
        ((com.chad.library.adapter.base.vmkneqpo) ((CardMedalsAdapter) this.cmdkheqj.getValue())).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.dialog.voiceroom.ikhwpfjl
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i2) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2;
                String strAkwqpsfx;
                switch (i) {
                    case 0:
                        VoiceRoomCardDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        VoiceRoomCardDialog this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        int i3 = ((VoiceRoomCardDialog.UserRoomOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$1.vrmdykex).neqsfblt.get(i2)).cmnpsoju().rayksgxt;
                        if (i3 == 1) {
                            Object objRayksgxt = this$1.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(objRayksgxt, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                VoiceRoomService.cmnpsoju cmnpsojuVar = this$1.mdkepoxu().ivramyku;
                                if (cmnpsojuVar != null) {
                                    ((RTCService) cmnpsojuVar.rayksgxt(RTCService.class)).adhwqgfj();
                                }
                            } else {
                                this$1.mdkepoxu().ihpsofjb();
                            }
                            this$1.dismissAllowingStateLoss();
                        } else if (i3 == 2) {
                            RoomUserInfoViewModelV2 roomUserInfoViewModelV2Mdkepoxu = this$1.mdkepoxu();
                            VoiceRoomInfoBean.MicInfo micInfo = this$1.irdyhqob;
                            roomUserInfoViewModelV2Mdkepoxu.vrdkhpbx(String.valueOf(micInfo != null ? Integer.valueOf(micInfo.rayksgxt) : null));
                            this$1.dismissAllowingStateLoss();
                        } else if (i3 == 3) {
                            RoomUserInfoViewModelV2 roomUserInfoViewModelV2Mdkepoxu2 = this$1.mdkepoxu();
                            VoiceRoomInfoBean.MicInfo micInfo2 = this$1.irdyhqob;
                            roomUserInfoViewModelV2Mdkepoxu2.vryhnwqf(String.valueOf(micInfo2 != null ? Integer.valueOf(micInfo2.rayksgxt) : null));
                            this$1.dismissAllowingStateLoss();
                        } else if (i3 == 4) {
                            this$1.mdkepoxu().irdyhqob();
                            this$1.dismissAllowingStateLoss();
                        } else if (i3 == 5) {
                            this$1.mdkepoxu().rmdnweqx();
                            this$1.dismissAllowingStateLoss();
                        }
                        break;
                    default:
                        VoiceRoomCardDialog this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        int i4 = ((VoiceRoomCardDialog.UserOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$2.ikhwpfjl).neqsfblt.get(i2)).ameqpsol().rayksgxt;
                        if (i4 == 1) {
                            this$2.mdkepoxu().rmykpgbt();
                            break;
                        } else if (i4 == 2) {
                            this$2.mdkepoxu().rmykpgbt();
                            break;
                        } else if (i4 == 3) {
                            Object objRayksgxt2 = this$2.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt2, String.valueOf(userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getId() : null)) && (voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$2.mdkepoxu().adhwqgfj.rayksgxt()) != null && (strAkwqpsfx = voiceRoomUserInfoResponse2.akwqpsfx()) != null) {
                                VoiceRoomChatInputDialog voiceRoomChatInputDialog = new VoiceRoomChatInputDialog(String.format("@%s", Arrays.copyOf(new Object[]{strAkwqpsfx}, 1)), true);
                                FragmentManager parentFragmentManager = this$2.getParentFragmentManager();
                                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                voiceRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                                this$2.dismissAllowingStateLoss();
                            }
                            break;
                        } else if (i4 == 4) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_chat/dialog/bottom_sheet_chat_p2p", "chat_account", String.format("%s%s", Arrays.copyOf(new Object[]{"waaw", this$2.mdkepoxu().rmdnweqx.rayksgxt()}, 2)), "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$2.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, parentFragmentManager2, "bottomSheetChatP2p");
                            this$2.dismissAllowingStateLoss();
                            break;
                        } else if (i4 == 5) {
                            Object objRayksgxt3 = this$2.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol3 = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt3, String.valueOf(userBeanAmeqpsol3 != null ? userBeanAmeqpsol3.getId() : null))) {
                                Fragment fragmentIvhgbltu = this$2.getParentFragmentManager().ivhgbltu("VoiceRoomGiftDialog");
                                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                    VoiceRoomGiftDialog voiceRoomGiftDialog = new VoiceRoomGiftDialog((String) this$2.mdkepoxu().rmdnweqx.rayksgxt());
                                    FragmentManager parentFragmentManager3 = this$2.getParentFragmentManager();
                                    cdhnwfbx.ivramyku(parentFragmentManager3, "parentFragmentManager");
                                    voiceRoomGiftDialog.ryqsgofu(parentFragmentManager3);
                                    this$2.dismissAllowingStateLoss();
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final int i2 = 0;
        ((ivcdeofx) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.vrmdykex
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                VoiceRoomCardDialog this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                                if (str3 != null) {
                                    cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str3);
                                }
                            } else {
                                cmpsfbxt.vrmdykex.vrdkhpbx("/module_main/activity/otherUserIfo", "userId", vmkneqpoVarCmdkheqj.ikhwpfjl());
                            }
                            break;
                        }
                        break;
                    default:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str4 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.dialog.voiceroom.ikhwpfjl
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i4) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2;
                String strAkwqpsfx;
                switch (i3) {
                    case 0:
                        VoiceRoomCardDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        VoiceRoomCardDialog this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        int i5 = ((VoiceRoomCardDialog.UserRoomOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$1.vrmdykex).neqsfblt.get(i4)).cmnpsoju().rayksgxt;
                        if (i5 == 1) {
                            Object objRayksgxt = this$1.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(objRayksgxt, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                VoiceRoomService.cmnpsoju cmnpsojuVar = this$1.mdkepoxu().ivramyku;
                                if (cmnpsojuVar != null) {
                                    ((RTCService) cmnpsojuVar.rayksgxt(RTCService.class)).adhwqgfj();
                                }
                            } else {
                                this$1.mdkepoxu().ihpsofjb();
                            }
                            this$1.dismissAllowingStateLoss();
                        } else if (i5 == 2) {
                            RoomUserInfoViewModelV2 roomUserInfoViewModelV2Mdkepoxu = this$1.mdkepoxu();
                            VoiceRoomInfoBean.MicInfo micInfo = this$1.irdyhqob;
                            roomUserInfoViewModelV2Mdkepoxu.vrdkhpbx(String.valueOf(micInfo != null ? Integer.valueOf(micInfo.rayksgxt) : null));
                            this$1.dismissAllowingStateLoss();
                        } else if (i5 == 3) {
                            RoomUserInfoViewModelV2 roomUserInfoViewModelV2Mdkepoxu2 = this$1.mdkepoxu();
                            VoiceRoomInfoBean.MicInfo micInfo2 = this$1.irdyhqob;
                            roomUserInfoViewModelV2Mdkepoxu2.vryhnwqf(String.valueOf(micInfo2 != null ? Integer.valueOf(micInfo2.rayksgxt) : null));
                            this$1.dismissAllowingStateLoss();
                        } else if (i5 == 4) {
                            this$1.mdkepoxu().irdyhqob();
                            this$1.dismissAllowingStateLoss();
                        } else if (i5 == 5) {
                            this$1.mdkepoxu().rmdnweqx();
                            this$1.dismissAllowingStateLoss();
                        }
                        break;
                    default:
                        VoiceRoomCardDialog this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        int i6 = ((VoiceRoomCardDialog.UserOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$2.ikhwpfjl).neqsfblt.get(i4)).ameqpsol().rayksgxt;
                        if (i6 == 1) {
                            this$2.mdkepoxu().rmykpgbt();
                            break;
                        } else if (i6 == 2) {
                            this$2.mdkepoxu().rmykpgbt();
                            break;
                        } else if (i6 == 3) {
                            Object objRayksgxt2 = this$2.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt2, String.valueOf(userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getId() : null)) && (voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$2.mdkepoxu().adhwqgfj.rayksgxt()) != null && (strAkwqpsfx = voiceRoomUserInfoResponse2.akwqpsfx()) != null) {
                                VoiceRoomChatInputDialog voiceRoomChatInputDialog = new VoiceRoomChatInputDialog(String.format("@%s", Arrays.copyOf(new Object[]{strAkwqpsfx}, 1)), true);
                                FragmentManager parentFragmentManager = this$2.getParentFragmentManager();
                                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                voiceRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                                this$2.dismissAllowingStateLoss();
                            }
                            break;
                        } else if (i6 == 4) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_chat/dialog/bottom_sheet_chat_p2p", "chat_account", String.format("%s%s", Arrays.copyOf(new Object[]{"waaw", this$2.mdkepoxu().rmdnweqx.rayksgxt()}, 2)), "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$2.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, parentFragmentManager2, "bottomSheetChatP2p");
                            this$2.dismissAllowingStateLoss();
                            break;
                        } else if (i6 == 5) {
                            Object objRayksgxt3 = this$2.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol3 = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt3, String.valueOf(userBeanAmeqpsol3 != null ? userBeanAmeqpsol3.getId() : null))) {
                                Fragment fragmentIvhgbltu = this$2.getParentFragmentManager().ivhgbltu("VoiceRoomGiftDialog");
                                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                    VoiceRoomGiftDialog voiceRoomGiftDialog = new VoiceRoomGiftDialog((String) this$2.mdkepoxu().rmdnweqx.rayksgxt());
                                    FragmentManager parentFragmentManager3 = this$2.getParentFragmentManager();
                                    cdhnwfbx.ivramyku(parentFragmentManager3, "parentFragmentManager");
                                    voiceRoomGiftDialog.ryqsgofu(parentFragmentManager3);
                                    this$2.dismissAllowingStateLoss();
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        ((com.chad.library.adapter.base.vmkneqpo) this.ikhwpfjl).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.dialog.voiceroom.ikhwpfjl
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i5) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2;
                String strAkwqpsfx;
                switch (i4) {
                    case 0:
                        VoiceRoomCardDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        VoiceRoomCardDialog this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        int i6 = ((VoiceRoomCardDialog.UserRoomOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$1.vrmdykex).neqsfblt.get(i5)).cmnpsoju().rayksgxt;
                        if (i6 == 1) {
                            Object objRayksgxt = this$1.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (cdhnwfbx.vmkneqpo(objRayksgxt, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) {
                                VoiceRoomService.cmnpsoju cmnpsojuVar = this$1.mdkepoxu().ivramyku;
                                if (cmnpsojuVar != null) {
                                    ((RTCService) cmnpsojuVar.rayksgxt(RTCService.class)).adhwqgfj();
                                }
                            } else {
                                this$1.mdkepoxu().ihpsofjb();
                            }
                            this$1.dismissAllowingStateLoss();
                        } else if (i6 == 2) {
                            RoomUserInfoViewModelV2 roomUserInfoViewModelV2Mdkepoxu = this$1.mdkepoxu();
                            VoiceRoomInfoBean.MicInfo micInfo = this$1.irdyhqob;
                            roomUserInfoViewModelV2Mdkepoxu.vrdkhpbx(String.valueOf(micInfo != null ? Integer.valueOf(micInfo.rayksgxt) : null));
                            this$1.dismissAllowingStateLoss();
                        } else if (i6 == 3) {
                            RoomUserInfoViewModelV2 roomUserInfoViewModelV2Mdkepoxu2 = this$1.mdkepoxu();
                            VoiceRoomInfoBean.MicInfo micInfo2 = this$1.irdyhqob;
                            roomUserInfoViewModelV2Mdkepoxu2.vryhnwqf(String.valueOf(micInfo2 != null ? Integer.valueOf(micInfo2.rayksgxt) : null));
                            this$1.dismissAllowingStateLoss();
                        } else if (i6 == 4) {
                            this$1.mdkepoxu().irdyhqob();
                            this$1.dismissAllowingStateLoss();
                        } else if (i6 == 5) {
                            this$1.mdkepoxu().rmdnweqx();
                            this$1.dismissAllowingStateLoss();
                        }
                        break;
                    default:
                        VoiceRoomCardDialog this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        int i7 = ((VoiceRoomCardDialog.UserOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$2.ikhwpfjl).neqsfblt.get(i5)).ameqpsol().rayksgxt;
                        if (i7 == 1) {
                            this$2.mdkepoxu().rmykpgbt();
                            break;
                        } else if (i7 == 2) {
                            this$2.mdkepoxu().rmykpgbt();
                            break;
                        } else if (i7 == 3) {
                            Object objRayksgxt2 = this$2.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt2, String.valueOf(userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getId() : null)) && (voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$2.mdkepoxu().adhwqgfj.rayksgxt()) != null && (strAkwqpsfx = voiceRoomUserInfoResponse2.akwqpsfx()) != null) {
                                VoiceRoomChatInputDialog voiceRoomChatInputDialog = new VoiceRoomChatInputDialog(String.format("@%s", Arrays.copyOf(new Object[]{strAkwqpsfx}, 1)), true);
                                FragmentManager parentFragmentManager = this$2.getParentFragmentManager();
                                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                voiceRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                                this$2.dismissAllowingStateLoss();
                            }
                            break;
                        } else if (i7 == 4) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_chat/dialog/bottom_sheet_chat_p2p", "chat_account", String.format("%s%s", Arrays.copyOf(new Object[]{"waaw", this$2.mdkepoxu().rmdnweqx.rayksgxt()}, 2)), "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$2.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, parentFragmentManager2, "bottomSheetChatP2p");
                            this$2.dismissAllowingStateLoss();
                            break;
                        } else if (i7 == 5) {
                            Object objRayksgxt3 = this$2.mdkepoxu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol3 = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt3, String.valueOf(userBeanAmeqpsol3 != null ? userBeanAmeqpsol3.getId() : null))) {
                                Fragment fragmentIvhgbltu = this$2.getParentFragmentManager().ivhgbltu("VoiceRoomGiftDialog");
                                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                    VoiceRoomGiftDialog voiceRoomGiftDialog = new VoiceRoomGiftDialog((String) this$2.mdkepoxu().rmdnweqx.rayksgxt());
                                    FragmentManager parentFragmentManager3 = this$2.getParentFragmentManager();
                                    cdhnwfbx.ivramyku(parentFragmentManager3, "parentFragmentManager");
                                    voiceRoomGiftDialog.ryqsgofu(parentFragmentManager3);
                                    this$2.dismissAllowingStateLoss();
                                }
                                break;
                            }
                        }
                        break;
                }
            }
        };
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivcdeofx) ((BaseDialogFragment) this).mBinding).ircmdwst, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog$setViewClickListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomCardDialog voiceRoomCardDialog = this.rayksgxt;
                String str = (String) voiceRoomCardDialog.mdkepoxu().rmdnweqx.rayksgxt();
                if (str != null) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/cp_detail").withString("userId", str).navigation();
                    voiceRoomCardDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        final int i5 = 1;
        ((ivcdeofx) ((BaseDialogFragment) this).mBinding).vryhnwqf.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.vrmdykex
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                VoiceRoomCardDialog this$0 = this.ivramyku;
                switch (i5) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                                if (str3 != null) {
                                    cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str3);
                                }
                            } else {
                                cmpsfbxt.vrmdykex.vrdkhpbx("/module_main/activity/otherUserIfo", "userId", vmkneqpoVarCmdkheqj.ikhwpfjl());
                            }
                            break;
                        }
                        break;
                    default:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str4 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivcdeofx) ((BaseDialogFragment) this).mBinding).rcmdsgjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomCardDialog$setViewClickListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                VoiceRoomInfoBean voiceRoomInfoBean;
                String id;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomCardDialog voiceRoomCardDialog = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) ((VoiceRoomViewModel) voiceRoomCardDialog.adhwqgfj.getValue()).adhwqgfj.rayksgxt();
                if ((voiceRoomInfoBean2 == null || !voiceRoomInfoBean2.ivmyhnfx()) && ((voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) voiceRoomCardDialog.adhwqgfj.getValue()).adhwqgfj.rayksgxt()) == null || !voiceRoomInfoBean.cmhnepox())) {
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) voiceRoomCardDialog.mdkepoxu().adhwqgfj.rayksgxt();
                    if (voiceRoomUserInfoResponse != null && (id = voiceRoomUserInfoResponse.getId()) != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(R.string.voiceroom_text_room_report_1);
                        arrayList.add(R.string.voiceroom_text_room_report_2);
                        arrayList.add(R.string.voiceroom_text_room_report_3);
                        arrayList.add(R.string.voiceroom_text_room_report_4);
                        FragmentManager parentFragmentManager = voiceRoomCardDialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", id).withString("isRoom", "NO").navigation();
                        cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                        voiceRoomCardDialog.dismissAllowingStateLoss();
                    }
                } else {
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) voiceRoomCardDialog.mdkepoxu().adhwqgfj.rayksgxt();
                    if (voiceRoomUserInfoResponse2 != null) {
                        FragmentManager parentFragmentManager2 = voiceRoomCardDialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                        Fragment fragmentIvhgbltu = parentFragmentManager2.ivhgbltu("VoiceRoomMoreUserDialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation2 = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/moreUser").withSerializable("voiceRoomUserInfoResponse", voiceRoomUserInfoResponse2).navigation();
                            cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation2).show(parentFragmentManager2, "VoiceRoomMoreUserDialog");
                        }
                        voiceRoomCardDialog.dismissAllowingStateLoss();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        final int i6 = 2;
        ((ivcdeofx) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.vrmdykex
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                VoiceRoomCardDialog this$0 = this.ivramyku;
                switch (i6) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                                if (str3 != null) {
                                    cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str3);
                                }
                            } else {
                                cmpsfbxt.vrmdykex.vrdkhpbx("/module_main/activity/otherUserIfo", "userId", vmkneqpoVarCmdkheqj.ikhwpfjl());
                            }
                            break;
                        }
                        break;
                    default:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str4 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
        final int i7 = 3;
        ((ivcdeofx) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.vrmdykex
            public final /* synthetic */ VoiceRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                VoiceRoomCardDialog this$0 = this.ivramyku;
                switch (i7) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                                if (str3 != null) {
                                    cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str3);
                                }
                            } else {
                                cmpsfbxt.vrmdykex.vrdkhpbx("/module_main/activity/otherUserIfo", "userId", vmkneqpoVarCmdkheqj.ikhwpfjl());
                            }
                            break;
                        }
                        break;
                    default:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str4 = (String) this$0.mdkepoxu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
    }

    public static final class UserOperateListBean {

        @SerializedName("src")
        private int src;

        @SerializedName("tip")
        private String tip;

        @SerializedName("type")
        private String type;

        @SerializedName("typeEnum")
        private UserCardOperateEnum typeEnum;

        public enum UserCardOperateEnum {
            USER_CARD_OPERATE_LIKE(1),
            USER_CARD_OPERATE_UN_LIKE(2),
            USER_CARD_OPERATE_AT(3),
            USER_CARD_OPERATE_CHAT(4),
            USER_CARD_OPERATE_GIFT(5);

            public final int rayksgxt;

            UserCardOperateEnum(int i) {
                this.rayksgxt = i;
            }
        }

        public UserOperateListBean(UserCardOperateEnum typeEnum, int i, String tip, String type) {
            cdhnwfbx.adhwqgfj(typeEnum, "typeEnum");
            cdhnwfbx.adhwqgfj(tip, "tip");
            cdhnwfbx.adhwqgfj(type, "type");
            this.typeEnum = typeEnum;
            this.src = i;
            this.tip = tip;
            this.type = type;
        }

        public final void adhwqgfj(UserCardOperateEnum userCardOperateEnum) {
            this.typeEnum = userCardOperateEnum;
        }

        public final UserCardOperateEnum ameqpsol() {
            return this.typeEnum;
        }

        public final String cmnpsoju() {
            return this.tip;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserOperateListBean)) {
                return false;
            }
            UserOperateListBean userOperateListBean = (UserOperateListBean) obj;
            return this.typeEnum == userOperateListBean.typeEnum && this.src == userOperateListBean.src && cdhnwfbx.vmkneqpo(this.tip, userOperateListBean.tip) && cdhnwfbx.vmkneqpo(this.type, userOperateListBean.type);
        }

        public final int hashCode() {
            return this.type.hashCode() + com.voiceroom.ui.dialog.cmnpsoju.ikhwpfjl(acdywgoj.rayksgxt.cmnpsoju(this.src, this.typeEnum.hashCode() * 31, 31), 31, this.tip);
        }

        public final void ivramyku(String str) {
            this.tip = str;
        }

        public final void rayksgxt(int i) {
            this.src = i;
        }

        public final String toString() {
            UserCardOperateEnum userCardOperateEnum = this.typeEnum;
            int i = this.src;
            String str = this.tip;
            String str2 = this.type;
            StringBuilder sb = new StringBuilder("UserOperateListBean(typeEnum=");
            sb.append(userCardOperateEnum);
            sb.append(", src=");
            sb.append(i);
            sb.append(", tip=");
            return ivdykwfb.cmnpsoju.rmykpgbt(sb, str, ", type=", str2, ")");
        }

        public final int vmkneqpo() {
            return this.src;
        }

        public /* synthetic */ UserOperateListBean(UserCardOperateEnum userCardOperateEnum, int i, String str, String str2, int i2, rmykpgbt rmykpgbtVar) {
            this(userCardOperateEnum, i, str, (i2 & 8) != 0 ? "PNG" : str2);
        }
    }
}