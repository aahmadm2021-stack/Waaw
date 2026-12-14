package com.showroom.ui.dialog;

import android.R;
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
import androidx.fragment.app.FragmentActivity;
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
import com.net.retrofit.bean.VoiceRoomUserInfoResponse;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.opensource.svgaplayer.SVGAImageView;
import com.showroom.services.ServiceManager;
import com.showroom.ui.viewmodel.SRMoreUserViewModel;
import com.showroom.ui.viewmodel.SRRoomUserInfoViewModel;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import com.showroom.widgets.ShowRoomBaseMsgAvatar;
import dykhpgtu.acmdqlxu;
import dykhpgtu.ircdkpjt;
import dykhpgtu.irneqjbt;
import dykhpgtu.raynpgjl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.EmptyList;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rcmqpgjt.idwesgbx;

public final class ShowRoomCardDialog extends BaseDialogFragment<irneqjbt> {
    public boolean rachnptu;
    public final cmnpsoju rayksgxt = new cmnpsoju(this);
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ameqpsol adhwqgfj = new ameqpsol(this);
    public final UserOperateListAdapter ikhwpfjl = new UserOperateListAdapter();
    public final UserOperateRoomListAdapter vrmdykex = new UserOperateRoomListAdapter();
    public final kotlin.rayksgxt irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<CardMedalsAdapter>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog$cardMedalsAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final ShowRoomCardDialog.CardMedalsAdapter invoke() {
            return new ShowRoomCardDialog.CardMedalsAdapter();
        }
    });
    public final UserRoomOperateListBean cmdkheqj = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_CLOSE_WHEAT, R.mipmap.icon_sr_dialog_user_mute);
    public final UserRoomOperateListBean rmdnweqx = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_OPEN_WHEAT, R.mipmap.icon_sr_dialog_user_unmute);
    public final UserRoomOperateListBean rmykpgbt = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_SET_ADMIN, R.mipmap.icon_sr_dialog_user_set_admin);
    public final UserRoomOperateListBean ihpsofjb = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_DELETE_ADMIN, R.mipmap.icon_sr_dialog_user_delete_admin);
    public final UserRoomOperateListBean vrdkhpbx = new UserRoomOperateListBean(UserRoomOperateListBean.UserCardRoomOperateEnum.USER_CARD_ROOM_OPERATE_MIC_EXIT, R.mipmap.icon_sr_dialog_user_info_exit);
    public final ArrayList<UserRoomOperateListBean> vryhnwqf = new ArrayList<>();
    public final List<UserOperateListBean> cdhnwfbx = rachnptu.adhwqgfj(new UserOperateListBean(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_LIKE, R.mipmap.showroom_icon_dialog_user_info_followed, StringExtKt.rayksgxt(R.string.text_follow), null, 8, null), new UserOperateListBean(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_CHAT, R.mipmap.showroom_icon_dialog_user_info_chat, StringExtKt.rayksgxt(R.string.text_chat), null, 8, null), new UserOperateListBean(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_AT, R.mipmap.showroom_icon_dialog_user_info_at, StringExtKt.rayksgxt(R.string.text_at), null, 8, null));

    public static final class CardMedalsAdapter extends BaseBindingAdapter<String, ircdkpjt> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.item_show_room_card_medals, viewGroup, false);
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_card_medals_icon, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                return new ircdkpjt(constraintLayoutInflate, imageViewIcdkqoxt);
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.iv_card_medals_icon)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            String str = (String) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            icdyhqxu.vmkneqpo vmkneqpoVar = helper.ivramyku;
            if (str != null && str.length() > 0) {
                float f = 30;
                myweqsfj.rmykpgbt(((ircdkpjt) vmkneqpoVar).cmnpsoju, str, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            } else {
                ircdkpjt ircdkpjtVar = (ircdkpjt) vmkneqpoVar;
                myweqsfj.cmnpsoju(ircdkpjtVar.cmnpsoju);
                ircdkpjtVar.cmnpsoju.setImageDrawable((Drawable) null);
            }
        }
    }

    public static final class UserOperateListAdapter extends BaseBindingAdapter<UserOperateListBean, raynpgjl> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.item_sr_user_card_operater, viewGroup, false);
            int i2 = R.id.iv_voice_room_user_card_operate;
            SVGAImageView sVGAImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_user_card_operate, constraintLayoutInflate);
            if (sVGAImageViewIcdkqoxt != null) {
                i2 = R.id.voice_room_tv_dialog_user_info_follow_tip;
                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_follow_tip, constraintLayoutInflate);
                if (marqueeTextViewIcdkqoxt != null) {
                    return new raynpgjl(constraintLayoutInflate, sVGAImageViewIcdkqoxt, marqueeTextViewIcdkqoxt);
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
                ((raynpgjl) vmkneqpoVar).cmnpsoju.setImageResource(userOperateListBean.vmkneqpo());
            }
            ((raynpgjl) vmkneqpoVar).ameqpsol.setText(userOperateListBean != null ? userOperateListBean.cmnpsoju() : null);
        }
    }

    public static final class UserOperateRoomListAdapter extends BaseBindingAdapter<UserRoomOperateListBean, acmdqlxu> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.item_sr_user_room_card_operate, viewGroup, false);
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_item_user_room_card_operate, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                return new acmdqlxu(constraintLayoutInflate, imageViewIcdkqoxt);
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.iv_voice_room_item_user_room_card_operate)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            UserRoomOperateListBean userRoomOperateListBean = (UserRoomOperateListBean) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            if (userRoomOperateListBean != null) {
                ((acmdqlxu) helper.ivramyku).cmnpsoju.setImageResource(userRoomOperateListBean.vmkneqpo());
            }
        }
    }

    public static final class UserRoomOperateListBean {

        @SerializedName("src")
        private final int src;

        @SerializedName("typeEnum")
        private final UserCardRoomOperateEnum typeEnum;

        public enum UserCardRoomOperateEnum {
            USER_CARD_ROOM_OPERATE_CLOSE_WHEAT(1),
            USER_CARD_ROOM_OPERATE_OPEN_WHEAT(2),
            USER_CARD_ROOM_OPERATE_SET_ADMIN(3),
            USER_CARD_ROOM_OPERATE_DELETE_ADMIN(4),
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

    public static final class ameqpsol implements kotlin.rayksgxt<SRMoreUserViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SRMoreUserViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [com.showroom.ui.viewmodel.SRMoreUserViewModel, com.showroom.ui.viewmodel.showroom.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SRMoreUserViewModel getValue() {
            SRMoreUserViewModel sRMoreUserViewModel = this.rayksgxt;
            if (sRMoreUserViewModel != null) {
                return sRMoreUserViewModel;
            }
            Fragment fragment = this.ivramyku;
            cmhnepox viewModelStore = fragment.getViewModelStore();
            ?? r0 = (com.showroom.ui.viewmodel.showroom.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SRMoreUserViewModel.class);
            r0.ivramyku();
            this.rayksgxt = r0;
            return r0;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class cmnpsoju implements kotlin.rayksgxt<SRRoomUserInfoViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SRRoomUserInfoViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [com.showroom.ui.viewmodel.SRRoomUserInfoViewModel, com.showroom.ui.viewmodel.showroom.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SRRoomUserInfoViewModel getValue() {
            SRRoomUserInfoViewModel sRRoomUserInfoViewModel = this.rayksgxt;
            if (sRRoomUserInfoViewModel != null) {
                return sRRoomUserInfoViewModel;
            }
            Fragment fragment = this.ivramyku;
            cmhnepox viewModelStore = fragment.getViewModelStore();
            ?? r0 = (com.showroom.ui.viewmodel.showroom.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SRRoomUserInfoViewModel.class);
            r0.ivramyku();
            this.rayksgxt = r0;
            return r0;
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

    public static final void vrahqpbl(ShowRoomCardDialog showRoomCardDialog, VoiceRoomUserInfoResponse voiceRoomUserInfoResponse, ryheqgbt.cmdkheqj cmdkheqjVar) {
        Boolean boolAmeqpsol;
        Boolean boolAmeqpsol2;
        Boolean boolRayksgxt;
        ArrayList<UserRoomOperateListBean> arrayList = showRoomCardDialog.vryhnwqf;
        arrayList.clear();
        if (!showRoomCardDialog.rachnptu) {
            SRCommonRoomInfoBean sRCommonRoomInfoBean = (SRCommonRoomInfoBean) showRoomCardDialog.mdkepoxu().ikhwpfjl.rayksgxt();
            boolean z = sRCommonRoomInfoBean != null && sRCommonRoomInfoBean.icdkqoxt();
            SRCommonRoomInfoBean sRCommonRoomInfoBean2 = (SRCommonRoomInfoBean) showRoomCardDialog.mdkepoxu().ikhwpfjl.rayksgxt();
            boolean z2 = sRCommonRoomInfoBean2 != null && sRCommonRoomInfoBean2.ivhgbltu();
            if (z || z2) {
                if ((cmdkheqjVar == null || (boolRayksgxt = cmdkheqjVar.rayksgxt()) == null) ? cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse.rweobxtu(), "YES") : boolRayksgxt.booleanValue()) {
                    arrayList.add(showRoomCardDialog.rmdnweqx);
                } else {
                    arrayList.add(showRoomCardDialog.cmdkheqj);
                }
                if (z && !voiceRoomUserInfoResponse.rcwepsjb()) {
                    if ((cmdkheqjVar == null || (boolAmeqpsol2 = cmdkheqjVar.ameqpsol()) == null) ? voiceRoomUserInfoResponse.irayejlu() : boolAmeqpsol2.booleanValue()) {
                        arrayList.add(showRoomCardDialog.ihpsofjb);
                    } else {
                        arrayList.add(showRoomCardDialog.rmykpgbt);
                    }
                }
                UserRoomOperateListBean userRoomOperateListBean = showRoomCardDialog.vrdkhpbx;
                if (z) {
                    arrayList.add(userRoomOperateListBean);
                } else if (z2 && !voiceRoomUserInfoResponse.rcwepsjb()) {
                    if (!((cmdkheqjVar == null || (boolAmeqpsol = cmdkheqjVar.ameqpsol()) == null) ? voiceRoomUserInfoResponse.irayejlu() : boolAmeqpsol.booleanValue())) {
                        arrayList.add(userRoomOperateListBean);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrmdykex.setVisibility(8);
            return;
        }
        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrmdykex.setVisibility(0);
        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrmdykex.setLayoutManager(new GridLayoutManager(showRoomCardDialog.requireContext(), arrayList.size()));
        while (((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrmdykex.getItemDecorationCount() > 0) {
            ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrmdykex.removeItemDecorationAt(0);
        }
        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrmdykex.addItemDecoration(new rdynqpgu.ivramyku(arrayList.size(), 16, 16, 1, 872415231));
        RecyclerView recyclerView = ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrmdykex;
        UserOperateRoomListAdapter userOperateRoomListAdapter = showRoomCardDialog.vrmdykex;
        recyclerView.setAdapter(userOperateRoomListAdapter);
        userOperateRoomListAdapter.vmnepjlt(new ArrayList(arrayList));
        userOperateRoomListAdapter.notifyDataSetChanged();
    }

    public final void bindData() {
        Window window;
        View decorView;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            cdhnwfbx.ivramyku(decorView.findViewById(R.id.content), "decorView.findViewById(android.R.id.content)");
        }
        Bundle arguments = getArguments();
        final String string = arguments != null ? arguments.getString("userId") : null;
        if (string != null && string.length() == 0) {
            dismissAllowingStateLoss();
        }
        vknwsglu().rmykpgbt.ihpsofjb((Object) null);
        vknwsglu().ivramyku.ihpsofjb((Object) null);
        vcdkgjlt().ivramyku.ihpsofjb((Object) null);
        vknwsglu().rmdnweqx.ihpsofjb(string);
        vknwsglu().cmdkheqj.ihpsofjb(ServiceManager.vmkneqpo.vmkneqpo());
        vknwsglu().cmdkheqj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                if (str != null) {
                    ShowRoomCardDialog.this.vknwsglu().vrmdykex();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((irneqjbt) ((BaseDialogFragment) this).mBinding).cmdkheqj.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        ((irneqjbt) ((BaseDialogFragment) this).mBinding).cmdkheqj.setAdapter((CardMedalsAdapter) this.irdyhqob.getValue());
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        boolean zVmkneqpo = cdhnwfbx.vmkneqpo(string, userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null);
        this.rachnptu = zVmkneqpo;
        if (zVmkneqpo) {
            ((irneqjbt) ((BaseDialogFragment) this).mBinding).irdyhqob.setVisibility(8);
            ((irneqjbt) ((BaseDialogFragment) this).mBinding).rcmdsgjl.setVisibility(4);
        } else {
            ((irneqjbt) ((BaseDialogFragment) this).mBinding).irdyhqob.setVisibility(0);
            ((irneqjbt) ((BaseDialogFragment) this).mBinding).rcmdsgjl.setVisibility(0);
            ((irneqjbt) ((BaseDialogFragment) this).mBinding).irdyhqob.setLayoutManager(new GridLayoutManager(requireContext(), 3));
            ((irneqjbt) ((BaseDialogFragment) this).mBinding).irdyhqob.setAdapter(this.ikhwpfjl);
        }
        dkqsgfxu();
        mdkepoxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRCommonRoomInfoBean;
                boolean zIcdkqoxt = sRCommonRoomInfoBean2.icdkqoxt();
                ShowRoomCardDialog showRoomCardDialog = ShowRoomCardDialog.this;
                if (zIcdkqoxt || sRCommonRoomInfoBean2.ivhgbltu()) {
                    ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rcmdsgjl.setImageResource(R.mipmap.showroom_icon_dialog_user_info_more);
                } else {
                    ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rcmdsgjl.setImageResource(R.mipmap.showroom_icon_room_info_report);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<idwesgbx, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(idwesgbx idwesgbxVar) {
                String str;
                idwesgbx idwesgbxVar2 = idwesgbxVar;
                if (idwesgbxVar2 != null && idwesgbxVar2.cmnpsoju() && (str = string) != null) {
                    ShowRoomCardDialog showRoomCardDialog = this;
                    FragmentManager parentFragmentManager = showRoomCardDialog.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                    String avatar = userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getAvatar() : null;
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) showRoomCardDialog.vknwsglu().ivramyku.rayksgxt();
                    String strVrmdykex = StringExtKt.vrmdykex(voiceRoomUserInfoResponse != null ? voiceRoomUserInfoResponse.getAvatar() : null);
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) showRoomCardDialog.vknwsglu().ivramyku.rayksgxt();
                    String strAkwqpsfx = voiceRoomUserInfoResponse2 != null ? voiceRoomUserInfoResponse2.akwqpsfx() : null;
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/dialog/mutualFollow").withString("otherUserId", str).withString("myAvatar", avatar).withString("otherAvatar", strVrmdykex).withString("otherUserName", strAkwqpsfx).navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                cdhnwfbx.ivramyku(it, "it");
                if (it.booleanValue()) {
                    ShowRoomCardDialog showRoomCardDialog = ShowRoomCardDialog.this;
                    int i = ((UserOperateListBean) showRoomCardDialog.cdhnwfbx.get(0)).ameqpsol().rayksgxt;
                    List<UserOperateListBean> list = showRoomCardDialog.cdhnwfbx;
                    if (i == 2) {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.showroom_icon_dialog_user_info_follow);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.text_followed));
                    } else {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_UN_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.showroom_icon_dialog_user_info_followed);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.text_follow));
                    }
                    showRoomCardDialog.ikhwpfjl.notifyItemChanged(0);
                    showRoomCardDialog.vknwsglu().adhwqgfj.ihpsofjb(Boolean.FALSE);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                ShowRoomCardDialog showRoomCardDialog = ShowRoomCardDialog.this;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) showRoomCardDialog.vknwsglu().ivramyku.rayksgxt();
                if (voiceRoomUserInfoResponse != null) {
                    ShowRoomCardDialog.vrahqpbl(showRoomCardDialog, voiceRoomUserInfoResponse, (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu().rmykpgbt.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<ryheqgbt.cmdkheqj, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ryheqgbt.cmdkheqj cmdkheqjVar) {
                ryheqgbt.cmdkheqj cmdkheqjVar2 = cmdkheqjVar;
                ShowRoomCardDialog showRoomCardDialog = ShowRoomCardDialog.this;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) showRoomCardDialog.vknwsglu().ivramyku.rayksgxt();
                if (voiceRoomUserInfoResponse != null) {
                    ShowRoomCardDialog.vrahqpbl(showRoomCardDialog, voiceRoomUserInfoResponse, cmdkheqjVar2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomUserInfoResponse, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomUserInfoResponse voiceRoomUserInfoResponse) {
                String upperCase;
                String str;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = voiceRoomUserInfoResponse;
                if (voiceRoomUserInfoResponse2 != null) {
                    ShowRoomCardDialog showRoomCardDialog = ShowRoomCardDialog.this;
                    ShowRoomCardDialog.vrahqpbl(showRoomCardDialog, voiceRoomUserInfoResponse2, null);
                    String strVmkneqpo = ServiceManager.vmkneqpo.vmkneqpo();
                    String id = voiceRoomUserInfoResponse2.getId();
                    if (strVmkneqpo.length() != 0 && id != null && id.length() != 0) {
                        showRoomCardDialog.vknwsglu().irdyhqob(strVmkneqpo, id);
                    }
                    showRoomCardDialog.vknwsglu().ikhwpfjl(voiceRoomUserInfoResponse2.rkepsjbu());
                    boolean zVmkneqpo2 = cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse2.vrdkhpbx(), Boolean.TRUE);
                    List<UserOperateListBean> list = showRoomCardDialog.cdhnwfbx;
                    if (zVmkneqpo2) {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.showroom_icon_dialog_user_info_follow);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.text_followed));
                    } else {
                        ((UserOperateListBean) list.get(0)).adhwqgfj(UserOperateListBean.UserCardOperateEnum.USER_CARD_OPERATE_UN_LIKE);
                        ((UserOperateListBean) list.get(0)).rayksgxt(R.mipmap.showroom_icon_dialog_user_info_followed);
                        ((UserOperateListBean) list.get(0)).ivramyku(StringExtKt.rayksgxt(R.string.text_follow));
                    }
                    showRoomCardDialog.ikhwpfjl.vmnepjlt(list);
                    ShowRoomBaseMsgAvatar.rayksgxt(((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vryhnwqf, voiceRoomUserInfoResponse2.getAvatar(), voiceRoomUserInfoResponse2.rcmdsgjl(), voiceRoomUserInfoResponse2.myweqsfj(), voiceRoomUserInfoResponse2.akwqpsfx(), 16);
                    String strAdhwqgfj = voiceRoomUserInfoResponse2.adhwqgfj();
                    if (strAdhwqgfj != null) {
                        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).cmnpsoju.setBackgroundColor(Color.parseColor(strAdhwqgfj));
                    }
                    String strIvramyku = voiceRoomUserInfoResponse2.ivramyku();
                    if (strIvramyku != null) {
                        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rmdnweqx.rmykpgbt(0, 0, strIvramyku);
                    }
                    String strVrmdykex = voiceRoomUserInfoResponse2.vrmdykex();
                    if (strVrmdykex != null) {
                        if (StringExtKt.adhwqgfj(voiceRoomUserInfoResponse2.ikhwpfjl())) {
                            ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rmykpgbt.rmykpgbt(0, 0, strVrmdykex);
                        } else {
                            myweqsfj.rmykpgbt(((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rmykpgbt, strVrmdykex, iramdesf.vmkneqpo(250), iramdesf.vmkneqpo(56), 0);
                        }
                    }
                    ImageView imageView = ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).ivramyku;
                    String strIrcmdwst = voiceRoomUserInfoResponse2.ircmdwst();
                    hnqsgjbt.adhwqgfj(imageView, !(strIrcmdwst == null || strIrcmdwst.length() == 0));
                    String strIrcmdwst2 = voiceRoomUserInfoResponse2.ircmdwst();
                    if (strIrcmdwst2 != null && strIrcmdwst2.length() != 0) {
                        myweqsfj.vrmdykex(imageView, voiceRoomUserInfoResponse2.ircmdwst(), false, false, (Float) null);
                    }
                    MarqueeTextView marqueeTextView = ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).ivhgbltu;
                    String strIrcmdwst3 = voiceRoomUserInfoResponse2.ircmdwst();
                    hnqsgjbt.adhwqgfj(marqueeTextView, !(strIrcmdwst3 == null || strIrcmdwst3.length() == 0));
                    String strIrcmdwst4 = voiceRoomUserInfoResponse2.ircmdwst();
                    if (strIrcmdwst4 != null && strIrcmdwst4.length() != 0) {
                        marqueeTextView.setText(voiceRoomUserInfoResponse2.rachnptu());
                    }
                    ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rweobxtu.setText(voiceRoomUserInfoResponse2.akwqpsfx());
                    hnqsgjbt.rayksgxt(((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rweobxtu, voiceRoomUserInfoResponse2.imykhjxu(), R.color.color_white);
                    ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rkepsjbu.setUserId(new UserIdView.vmkneqpo(voiceRoomUserInfoResponse2.keqpflxu(), voiceRoomUserInfoResponse2.getId(), voiceRoomUserInfoResponse2.rmdnweqx(), voiceRoomUserInfoResponse2.ivhgbltu()));
                    myweqsfj.ivramyku(((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).icdkqoxt, rmwflxtu.ameqpsol.vmkneqpo(showRoomCardDialog.getActivity(), voiceRoomUserInfoResponse2.imynwpfb()), 4.0f);
                    TextView textView = ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).neqsfblt;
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
                    ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rmkwqpsb.cmnpsoju(voiceRoomUserInfoResponse2.cmnpsoju(), voiceRoomUserInfoResponse2.cdhnwfbx());
                    ArrayList arrayList = new ArrayList();
                    String strIrneqjbt = voiceRoomUserInfoResponse2.irneqjbt();
                    if (strIrneqjbt != null) {
                        arrayList.add(new VoiceRoomUserMedalView.cmnpsoju(strIrneqjbt, (View) null));
                    }
                    Iterable iterableRmkwqpsb = voiceRoomUserInfoResponse2.rmkwqpsb();
                    if (iterableRmkwqpsb != null) {
                        Iterator it = iterableRmkwqpsb.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new VoiceRoomUserMedalView.cmnpsoju((String) it.next(), (View) null));
                        }
                    }
                    List listNeqsfblt = voiceRoomUserInfoResponse2.neqsfblt();
                    if (listNeqsfblt != null && (str = (String) kotlin.collections.neqsfblt.rmkwqpsb(listNeqsfblt)) != null) {
                        arrayList.add(new VoiceRoomUserMedalView.cmnpsoju(str, (View) null));
                    }
                    ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).myweqsfj.rayksgxt(arrayList, (LinkedHashMap) null);
                    VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj();
                    if (vmkneqpoVarCmdkheqj != null) {
                        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).adhwqgfj.vmkneqpo();
                        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).ihpsofjb.setImageDrawable((Drawable) null);
                        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rayksgxt.setImageDrawable((Drawable) null);
                        ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).ikhwpfjl.vmkneqpo();
                        ShowRoomBaseMsgAvatar.rayksgxt(((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).adhwqgfj, vmkneqpoVarCmdkheqj.rmykpgbt(), vmkneqpoVarCmdkheqj.irdyhqob(), vmkneqpoVarCmdkheqj.cmdkheqj(), vmkneqpoVarCmdkheqj.ihpsofjb(), 16);
                        String strRmdnweqx = vmkneqpoVarCmdkheqj.rmdnweqx();
                        if (strRmdnweqx != null) {
                            ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).ihpsofjb.rmykpgbt(0, 0, strRmdnweqx);
                        }
                        String strVmkneqpo2 = vmkneqpoVarCmdkheqj.vmkneqpo();
                        if (strVmkneqpo2 != null) {
                            myweqsfj.rmykpgbt(((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).rayksgxt, strVmkneqpo2, iramdesf.vmkneqpo(237), iramdesf.vmkneqpo(75), 0);
                        }
                        String strIvramyku2 = vmkneqpoVarCmdkheqj.ivramyku();
                        kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                        if (cdhnwfbx.vmkneqpo(strIvramyku2, "YES")) {
                            TextView textView2 = ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrdkhpbx;
                            String string2 = showRoomCardDialog.getString(R.string.text_fall_in_love);
                            cdhnwfbx.ivramyku(string2, "getString(com.wanxing.mo…string.text_fall_in_love)");
                            textView2.setText(" " + String.format(string2, Arrays.copyOf(new Object[]{vmkneqpoVarCmdkheqj.cmnpsoju()}, 1)) + " ");
                            ShowRoomBaseMsgAvatar.rayksgxt(((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).ikhwpfjl, vmkneqpoVarCmdkheqj.adhwqgfj(), vmkneqpoVarCmdkheqj.ameqpsol(), vmkneqpoVarCmdkheqj.rayksgxt(), vmkneqpoVarCmdkheqj.vrmdykex(), 16);
                        } else {
                            ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).vrdkhpbx.setText(" " + showRoomCardDialog.getString(R.string.text_waiting_for_love) + " ");
                            ((irneqjbt) ((BaseDialogFragment) showRoomCardDialog).mBinding).ikhwpfjl.setAvatarRes(R.mipmap.icon_user_info_cp_avatar);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends String>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.bindData.9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends String> list) {
                List<? extends String> list2 = list;
                CardMedalsAdapter cardMedalsAdapter = (CardMedalsAdapter) ShowRoomCardDialog.this.irdyhqob.getValue();
                if (list2 == null) {
                    list2 = EmptyList.rayksgxt;
                }
                cardMedalsAdapter.vmnepjlt(list2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void dkqsgfxu() {
        final int i = 0;
        ((com.chad.library.adapter.base.vmkneqpo) ((CardMedalsAdapter) this.irdyhqob.getValue())).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.showroom.ui.dialog.vrmdykex
            public final /* synthetic */ ShowRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i2) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2;
                String strAkwqpsfx;
                switch (i) {
                    case 0:
                        ShowRoomCardDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        ShowRoomCardDialog this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        String strVmkneqpo = ServiceManager.vmkneqpo.vmkneqpo();
                        String str2 = (String) this$1.vknwsglu().rmdnweqx.rayksgxt();
                        int i3 = ((ShowRoomCardDialog.UserRoomOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$1.vrmdykex).neqsfblt.get(i2)).cmnpsoju().rayksgxt;
                        if (i3 == 1) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().irdyhqob(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i3 == 2) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().rmykpgbt(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i3 == 3) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().rmdnweqx(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i3 == 4) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().cmdkheqj(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i3 == 5 && str2 != null) {
                            this$1.vcdkgjlt().vrmdykex(strVmkneqpo, str2);
                            this$1.dismissAllowingStateLoss();
                            break;
                        }
                        break;
                    default:
                        ShowRoomCardDialog this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        int i4 = ((ShowRoomCardDialog.UserOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$2.ikhwpfjl).neqsfblt.get(i2)).ameqpsol().rayksgxt;
                        if (i4 == 1) {
                            this$2.vknwsglu().cmdkheqj();
                        } else if (i4 == 2) {
                            this$2.vknwsglu().cmdkheqj();
                        } else if (i4 == 3) {
                            Object objRayksgxt = this$2.vknwsglu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt, String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) && (voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$2.vknwsglu().ivramyku.rayksgxt()) != null && (strAkwqpsfx = voiceRoomUserInfoResponse2.akwqpsfx()) != null) {
                                ShowRoomChatInputDialog showRoomChatInputDialog = new ShowRoomChatInputDialog(String.format("@%s", Arrays.copyOf(new Object[]{strAkwqpsfx}, 1)), true);
                                FragmentManager parentFragmentManager = this$2.getParentFragmentManager();
                                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                showRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                                this$2.dismissAllowingStateLoss();
                            }
                        } else if (i4 == 4) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_chat/dialog/bottom_sheet_chat_p2p", "chat_account", String.format("%s%s", Arrays.copyOf(new Object[]{"waaw", this$2.vknwsglu().rmdnweqx.rayksgxt()}, 2)), "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$2.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, parentFragmentManager2, "bottomSheetChatP2p");
                            this$2.dismissAllowingStateLoss();
                        }
                        break;
                }
            }
        };
        final int i2 = 0;
        ((irneqjbt) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.irdyhqob
            public final /* synthetic */ ShowRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                ShowRoomCardDialog this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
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
                        String str4 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.showroom.ui.dialog.vrmdykex
            public final /* synthetic */ ShowRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i4) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2;
                String strAkwqpsfx;
                switch (i3) {
                    case 0:
                        ShowRoomCardDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        ShowRoomCardDialog this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        String strVmkneqpo = ServiceManager.vmkneqpo.vmkneqpo();
                        String str2 = (String) this$1.vknwsglu().rmdnweqx.rayksgxt();
                        int i5 = ((ShowRoomCardDialog.UserRoomOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$1.vrmdykex).neqsfblt.get(i4)).cmnpsoju().rayksgxt;
                        if (i5 == 1) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().irdyhqob(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i5 == 2) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().rmykpgbt(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i5 == 3) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().rmdnweqx(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i5 == 4) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().cmdkheqj(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i5 == 5 && str2 != null) {
                            this$1.vcdkgjlt().vrmdykex(strVmkneqpo, str2);
                            this$1.dismissAllowingStateLoss();
                            break;
                        }
                        break;
                    default:
                        ShowRoomCardDialog this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        int i6 = ((ShowRoomCardDialog.UserOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$2.ikhwpfjl).neqsfblt.get(i4)).ameqpsol().rayksgxt;
                        if (i6 == 1) {
                            this$2.vknwsglu().cmdkheqj();
                        } else if (i6 == 2) {
                            this$2.vknwsglu().cmdkheqj();
                        } else if (i6 == 3) {
                            Object objRayksgxt = this$2.vknwsglu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt, String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) && (voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$2.vknwsglu().ivramyku.rayksgxt()) != null && (strAkwqpsfx = voiceRoomUserInfoResponse2.akwqpsfx()) != null) {
                                ShowRoomChatInputDialog showRoomChatInputDialog = new ShowRoomChatInputDialog(String.format("@%s", Arrays.copyOf(new Object[]{strAkwqpsfx}, 1)), true);
                                FragmentManager parentFragmentManager = this$2.getParentFragmentManager();
                                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                showRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                                this$2.dismissAllowingStateLoss();
                            }
                        } else if (i6 == 4) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_chat/dialog/bottom_sheet_chat_p2p", "chat_account", String.format("%s%s", Arrays.copyOf(new Object[]{"waaw", this$2.vknwsglu().rmdnweqx.rayksgxt()}, 2)), "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$2.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, parentFragmentManager2, "bottomSheetChatP2p");
                            this$2.dismissAllowingStateLoss();
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        ((com.chad.library.adapter.base.vmkneqpo) this.ikhwpfjl).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.showroom.ui.dialog.vrmdykex
            public final /* synthetic */ ShowRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i5) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2;
                String strAkwqpsfx;
                switch (i4) {
                    case 0:
                        ShowRoomCardDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        ShowRoomCardDialog this$1 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$1, "this$0");
                        String strVmkneqpo = ServiceManager.vmkneqpo.vmkneqpo();
                        String str2 = (String) this$1.vknwsglu().rmdnweqx.rayksgxt();
                        int i6 = ((ShowRoomCardDialog.UserRoomOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$1.vrmdykex).neqsfblt.get(i5)).cmnpsoju().rayksgxt;
                        if (i6 == 1) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().irdyhqob(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i6 == 2) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().rmykpgbt(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i6 == 3) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().rmdnweqx(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i6 == 4) {
                            if (str2 != null) {
                                this$1.vcdkgjlt().cmdkheqj(strVmkneqpo, str2);
                            }
                            break;
                        } else if (i6 == 5 && str2 != null) {
                            this$1.vcdkgjlt().vrmdykex(strVmkneqpo, str2);
                            this$1.dismissAllowingStateLoss();
                            break;
                        }
                        break;
                    default:
                        ShowRoomCardDialog this$2 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$2, "this$0");
                        int i7 = ((ShowRoomCardDialog.UserOperateListBean) ((com.chad.library.adapter.base.vmkneqpo) this$2.ikhwpfjl).neqsfblt.get(i5)).ameqpsol().rayksgxt;
                        if (i7 == 1) {
                            this$2.vknwsglu().cmdkheqj();
                        } else if (i7 == 2) {
                            this$2.vknwsglu().cmdkheqj();
                        } else if (i7 == 3) {
                            Object objRayksgxt = this$2.vknwsglu().rmdnweqx.rayksgxt();
                            UserBean.rayksgxt.getClass();
                            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                            if (!cdhnwfbx.vmkneqpo(objRayksgxt, String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null)) && (voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$2.vknwsglu().ivramyku.rayksgxt()) != null && (strAkwqpsfx = voiceRoomUserInfoResponse2.akwqpsfx()) != null) {
                                ShowRoomChatInputDialog showRoomChatInputDialog = new ShowRoomChatInputDialog(String.format("@%s", Arrays.copyOf(new Object[]{strAkwqpsfx}, 1)), true);
                                FragmentManager parentFragmentManager = this$2.getParentFragmentManager();
                                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                                showRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                                this$2.dismissAllowingStateLoss();
                            }
                        } else if (i7 == 4) {
                            DialogFragment dialogFragment = (DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_chat/dialog/bottom_sheet_chat_p2p", "chat_account", String.format("%s%s", Arrays.copyOf(new Object[]{"waaw", this$2.vknwsglu().rmdnweqx.rayksgxt()}, 2)), "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager2 = this$2.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx(dialogFragment, parentFragmentManager2, "bottomSheetChatP2p");
                            this$2.dismissAllowingStateLoss();
                        }
                        break;
                }
            }
        };
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((irneqjbt) ((BaseDialogFragment) this).mBinding).ircmdwst, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog$setViewClickListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomCardDialog showRoomCardDialog = this.rayksgxt;
                String str = (String) showRoomCardDialog.vknwsglu().rmdnweqx.rayksgxt();
                if (str != null) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/cp_detail").withString("userId", str).navigation();
                    showRoomCardDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        final int i5 = 1;
        ((irneqjbt) ((BaseDialogFragment) this).mBinding).vryhnwqf.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.irdyhqob
            public final /* synthetic */ ShowRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                ShowRoomCardDialog this$0 = this.ivramyku;
                switch (i5) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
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
                        String str4 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((irneqjbt) ((BaseDialogFragment) this).mBinding).rcmdsgjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog$setViewClickListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                SRCommonRoomInfoBean sRCommonRoomInfoBean;
                String id;
                String str;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomCardDialog showRoomCardDialog = this.rayksgxt;
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = (SRCommonRoomInfoBean) showRoomCardDialog.mdkepoxu().ikhwpfjl.rayksgxt();
                if ((sRCommonRoomInfoBean2 == null || !sRCommonRoomInfoBean2.icdkqoxt()) && ((sRCommonRoomInfoBean = (SRCommonRoomInfoBean) showRoomCardDialog.mdkepoxu().ikhwpfjl.rayksgxt()) == null || !sRCommonRoomInfoBean.ivhgbltu())) {
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) showRoomCardDialog.vknwsglu().ivramyku.rayksgxt();
                    if (voiceRoomUserInfoResponse != null && (id = voiceRoomUserInfoResponse.getId()) != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(R.string.text_room_report_1);
                        arrayList.add(R.string.text_room_report_2);
                        arrayList.add(R.string.text_room_report_3);
                        arrayList.add(R.string.text_room_report_4);
                        FragmentManager parentFragmentManager = showRoomCardDialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", id).withString("isRoom", "NO").navigation();
                        cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                        showRoomCardDialog.dismissAllowingStateLoss();
                    }
                } else {
                    VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) showRoomCardDialog.vknwsglu().ivramyku.rayksgxt();
                    if (voiceRoomUserInfoResponse2 != null) {
                        ryheqgbt.cmdkheqj cmdkheqjVar = (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt();
                        String str2 = cmdkheqjVar != null ? cdhnwfbx.vmkneqpo(cmdkheqjVar.rayksgxt(), Boolean.TRUE) : false ? "YES" : "NO";
                        if (voiceRoomUserInfoResponse2.rcwepsjb()) {
                            str = "OWNER";
                        } else {
                            str = cmdkheqjVar != null ? cdhnwfbx.vmkneqpo(cmdkheqjVar.ameqpsol(), Boolean.TRUE) : false ? "MANAGER" : "MEMBER";
                        }
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponseVmkneqpo = VoiceRoomUserInfoResponse.vmkneqpo(voiceRoomUserInfoResponse2, str, str2, cmdkheqjVar != null ? cdhnwfbx.vmkneqpo(cmdkheqjVar.cmnpsoju(), Boolean.TRUE) : false ? "YES" : "NO");
                        FragmentManager parentFragmentManager2 = showRoomCardDialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                        Fragment fragmentIvhgbltu = parentFragmentManager2.ivhgbltu("SRMoreUserDialog");
                        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation2 = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/moreUser").withSerializable("voiceRoomUserInfoResponse", voiceRoomUserInfoResponseVmkneqpo).navigation();
                            cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation2).show(parentFragmentManager2, "SRMoreUserDialog");
                        }
                        showRoomCardDialog.dismissAllowingStateLoss();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        final int i6 = 2;
        ((irneqjbt) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.irdyhqob
            public final /* synthetic */ ShowRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                ShowRoomCardDialog this$0 = this.ivramyku;
                switch (i6) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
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
                        String str4 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
        final int i7 = 3;
        ((irneqjbt) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.irdyhqob
            public final /* synthetic */ ShowRoomCardDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse;
                VoiceRoomUserInfoResponse.vmkneqpo vmkneqpoVarCmdkheqj;
                ShowRoomCardDialog this$0 = this.ivramyku;
                switch (i7) {
                    case 0:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str != null && (voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt()) != null && voiceRoomUserInfoResponse.icmykgfx()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/medalsList", "userId", str, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(this$0.getChildFragmentManager(), "VoiceRoomMedalsDialog");
                            break;
                        }
                        break;
                    case 1:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        String str2 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str2 != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", str2).navigation();
                            this$0.dismissAllowingStateLoss();
                        }
                        break;
                    case 2:
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = (VoiceRoomUserInfoResponse) this$0.vknwsglu().ivramyku.rayksgxt();
                        if (voiceRoomUserInfoResponse2 != null && (vmkneqpoVarCmdkheqj = voiceRoomUserInfoResponse2.cmdkheqj()) != null) {
                            String strIvramyku = vmkneqpoVarCmdkheqj.ivramyku();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (!cdhnwfbx.vmkneqpo(strIvramyku, "YES")) {
                                String str3 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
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
                        String str4 = (String) this$0.vknwsglu().rmdnweqx.rayksgxt();
                        if (str4 != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/cp_detail", "userId", str4);
                        }
                        break;
                }
            }
        });
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_user_card, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.bvVoiceRoomGameList;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvVoiceRoomGameList, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.frVoiceRoomCardCp;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.frVoiceRoomCardCp, constraintLayoutInflate) != null) {
                    i = R.id.frVoiceRoomCardMedals;
                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.frVoiceRoomCardMedals, constraintLayoutInflate);
                    if (constraintLayoutIcdkqoxt != null) {
                        i = R.id.imgVoiceRoomCardCpBg;
                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgVoiceRoomCardCpBg, constraintLayoutInflate);
                        if (imageViewIcdkqoxt != null) {
                            i = R.id.ivVoiceRoomCardMedalsTip;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceRoomCardMedalsTip, constraintLayoutInflate) != null) {
                                i = R.id.ivVoiceRoomTvDialogUserInfoAgency;
                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceRoomTvDialogUserInfoAgency, constraintLayoutInflate);
                                if (imageViewIcdkqoxt2 != null) {
                                    i = R.id.myAvatar;
                                    ShowRoomBaseMsgAvatar showRoomBaseMsgAvatarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.myAvatar, constraintLayoutInflate);
                                    if (showRoomBaseMsgAvatarIcdkqoxt != null) {
                                        i = R.id.otherAvatar;
                                        ShowRoomBaseMsgAvatar showRoomBaseMsgAvatarIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.otherAvatar, constraintLayoutInflate);
                                        if (showRoomBaseMsgAvatarIcdkqoxt2 != null) {
                                            i = R.id.rvUserMicOperateList;
                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvUserMicOperateList, constraintLayoutInflate);
                                            if (recyclerViewIcdkqoxt != null) {
                                                i = R.id.rvUserOperateList;
                                                RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvUserOperateList, constraintLayoutInflate);
                                                if (recyclerViewIcdkqoxt2 != null) {
                                                    i = R.id.rvVoiceRoomCarMedalsList;
                                                    RecyclerView recyclerViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvVoiceRoomCarMedalsList, constraintLayoutInflate);
                                                    if (recyclerViewIcdkqoxt3 != null) {
                                                        i = R.id.svgVoiceRoomCardBg;
                                                        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svgVoiceRoomCardBg, constraintLayoutInflate);
                                                        if (sVGAImageView2Icdkqoxt != null) {
                                                            i = R.id.svgaDialogCardUserInfo;
                                                            SVGAImageView2 sVGAImageView2Icdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svgaDialogCardUserInfo, constraintLayoutInflate);
                                                            if (sVGAImageView2Icdkqoxt2 != null) {
                                                                i = R.id.svgaVoiceRoomCardCpAnim;
                                                                SVGAImageView2 sVGAImageView2Icdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svgaVoiceRoomCardCpAnim, constraintLayoutInflate);
                                                                if (sVGAImageView2Icdkqoxt3 != null) {
                                                                    i = R.id.tvOtherUserInfoLevel;
                                                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvOtherUserInfoLevel, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt != null) {
                                                                        i = R.id.tvVoiceRoomCardMedalsTip;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomCardMedalsTip, constraintLayoutInflate) != null) {
                                                                            i = R.id.userAvatar;
                                                                            ShowRoomBaseMsgAvatar showRoomBaseMsgAvatarIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.userAvatar, constraintLayoutInflate);
                                                                            if (showRoomBaseMsgAvatarIcdkqoxt3 != null) {
                                                                                i = R.id.view;
                                                                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view, constraintLayoutInflate);
                                                                                if (viewIcdkqoxt2 != null) {
                                                                                    i = R.id.viewVoiceRoomCardCpTop;
                                                                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewVoiceRoomCardCpTop, constraintLayoutInflate);
                                                                                    if (viewIcdkqoxt3 != null) {
                                                                                        i = R.id.voiceRoomIvDialogRoomInfoCp;
                                                                                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomIvDialogRoomInfoCp, constraintLayoutInflate);
                                                                                        if (imageViewIcdkqoxt3 != null) {
                                                                                            i = R.id.voiceRoomIvDialogRoomInfoMore;
                                                                                            ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomIvDialogRoomInfoMore, constraintLayoutInflate);
                                                                                            if (imageViewIcdkqoxt4 != null) {
                                                                                                i = R.id.voiceRoomIvDialogUserInfoMedal;
                                                                                                VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomIvDialogUserInfoMedal, constraintLayoutInflate);
                                                                                                if (voiceRoomUserMedalViewIcdkqoxt != null) {
                                                                                                    i = R.id.voiceRoomIvDialogUserInfoRegion;
                                                                                                    ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomIvDialogUserInfoRegion, constraintLayoutInflate);
                                                                                                    if (imageViewIcdkqoxt5 != null) {
                                                                                                        i = R.id.voiceRoomTvDialogUserInfoAge;
                                                                                                        AgeGenderView ageGenderViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomTvDialogUserInfoAge, constraintLayoutInflate);
                                                                                                        if (ageGenderViewIcdkqoxt != null) {
                                                                                                            i = R.id.voiceRoomTvDialogUserInfoAgency;
                                                                                                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomTvDialogUserInfoAgency, constraintLayoutInflate);
                                                                                                            if (marqueeTextViewIcdkqoxt != null) {
                                                                                                                i = R.id.voiceRoomTvDialogUserInfoCuteId;
                                                                                                                UserIdView userIdViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomTvDialogUserInfoCuteId, constraintLayoutInflate);
                                                                                                                if (userIdViewIcdkqoxt != null) {
                                                                                                                    i = R.id.voiceRoomTvDialogUserInfoNickname;
                                                                                                                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomTvDialogUserInfoNickname, constraintLayoutInflate);
                                                                                                                    if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                                                                                        i = R.id.voiceRoomTvDialogUserInfoRegion;
                                                                                                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voiceRoomTvDialogUserInfoRegion, constraintLayoutInflate);
                                                                                                                        if (textViewIcdkqoxt2 != null) {
                                                                                                                            return new irneqjbt(constraintLayoutInflate, viewIcdkqoxt, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, showRoomBaseMsgAvatarIcdkqoxt, showRoomBaseMsgAvatarIcdkqoxt2, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, recyclerViewIcdkqoxt3, sVGAImageView2Icdkqoxt, sVGAImageView2Icdkqoxt2, sVGAImageView2Icdkqoxt3, textViewIcdkqoxt, showRoomBaseMsgAvatarIcdkqoxt3, viewIcdkqoxt2, viewIcdkqoxt3, imageViewIcdkqoxt3, imageViewIcdkqoxt4, voiceRoomUserMedalViewIcdkqoxt, imageViewIcdkqoxt5, ageGenderViewIcdkqoxt, marqueeTextViewIcdkqoxt, userIdViewIcdkqoxt, gradientMarqueeTextViewIcdkqoxt, textViewIcdkqoxt2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final ShowRoomViewModel mdkepoxu() {
        return (ShowRoomViewModel) this.ivramyku.getValue();
    }

    public final void onDestroyView() {
        try {
            irneqjbt irneqjbtVar = (irneqjbt) ((BaseDialogFragment) this).mBinding;
            ShowRoomBaseMsgAvatar showRoomBaseMsgAvatar = irneqjbtVar.vryhnwqf;
            VoiceRoomUserMedalView voiceRoomUserMedalView = irneqjbtVar.myweqsfj;
            showRoomBaseMsgAvatar.vmkneqpo();
            irneqjbtVar.adhwqgfj.vmkneqpo();
            irneqjbtVar.ikhwpfjl.vmkneqpo();
            ImageView voiceRoomIvDialogUserInfoRegion = irneqjbtVar.icdkqoxt;
            cdhnwfbx.ivramyku(voiceRoomIvDialogUserInfoRegion, "voiceRoomIvDialogUserInfoRegion");
            myweqsfj.cmnpsoju(voiceRoomIvDialogUserInfoRegion);
            ImageView voiceRoomIvDialogRoomInfoMore = irneqjbtVar.rcmdsgjl;
            cdhnwfbx.ivramyku(voiceRoomIvDialogRoomInfoMore, "voiceRoomIvDialogRoomInfoMore");
            myweqsfj.cmnpsoju(voiceRoomIvDialogRoomInfoMore);
            ImageView imgVoiceRoomCardCpBg = irneqjbtVar.rayksgxt;
            cdhnwfbx.ivramyku(imgVoiceRoomCardCpBg, "imgVoiceRoomCardCpBg");
            myweqsfj.cmnpsoju(imgVoiceRoomCardCpBg);
            ImageView ivVoiceRoomTvDialogUserInfoAgency = irneqjbtVar.ivramyku;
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
            irneqjbtVar.rmdnweqx.setImageDrawable((Drawable) null);
            irneqjbtVar.rmykpgbt.setImageDrawable((Drawable) null);
            irneqjbtVar.ihpsofjb.setImageDrawable((Drawable) null);
            try {
                RecyclerView recyclerView = ((irneqjbt) ((BaseDialogFragment) this).mBinding).cmdkheqj;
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

    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        vcdkgjlt().ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new irckwqgf.rmykpgbt<com.showroom.ui.viewmodel.rmdnweqx, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.ShowRoomCardDialog.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.showroom.ui.viewmodel.rmdnweqx rmdnweqxVar) {
                com.showroom.ui.viewmodel.rmdnweqx rmdnweqxVar2 = rmdnweqxVar;
                boolean z = rmdnweqxVar2 instanceof com.showroom.ui.viewmodel.rmdnweqx.adhwqgfj;
                ShowRoomCardDialog showRoomCardDialog = ShowRoomCardDialog.this;
                if (z) {
                    ryheqgbt.cmdkheqj cmdkheqjVar = (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt();
                    showRoomCardDialog.vknwsglu().rmykpgbt.ihpsofjb(cmdkheqjVar != null ? ryheqgbt.cmdkheqj.vmkneqpo(cmdkheqjVar, Boolean.FALSE, (Boolean) null, 6) : new ryheqgbt.cmdkheqj(Boolean.FALSE, (Boolean) null, (Boolean) null, 4, (rmykpgbt) null));
                } else if (rmdnweqxVar2 instanceof com.showroom.ui.viewmodel.rmdnweqx.cmnpsoju) {
                    ryheqgbt.cmdkheqj cmdkheqjVar2 = (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt();
                    showRoomCardDialog.vknwsglu().rmykpgbt.ihpsofjb(cmdkheqjVar2 != null ? ryheqgbt.cmdkheqj.vmkneqpo(cmdkheqjVar2, Boolean.TRUE, (Boolean) null, 6) : new ryheqgbt.cmdkheqj(Boolean.TRUE, (Boolean) null, (Boolean) null, 4, (rmykpgbt) null));
                } else if (rmdnweqxVar2 instanceof com.showroom.ui.viewmodel.rmdnweqx.ivramyku) {
                    ryheqgbt.cmdkheqj cmdkheqjVar3 = (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt();
                    showRoomCardDialog.vknwsglu().rmykpgbt.ihpsofjb(cmdkheqjVar3 != null ? ryheqgbt.cmdkheqj.vmkneqpo(cmdkheqjVar3, (Boolean) null, Boolean.TRUE, 5) : new ryheqgbt.cmdkheqj((Boolean) null, Boolean.TRUE, (Boolean) null, 4, (rmykpgbt) null));
                } else if (rmdnweqxVar2 instanceof com.showroom.ui.viewmodel.rmdnweqx.ameqpsol) {
                    ryheqgbt.cmdkheqj cmdkheqjVar4 = (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt();
                    showRoomCardDialog.vknwsglu().rmykpgbt.ihpsofjb(cmdkheqjVar4 != null ? ryheqgbt.cmdkheqj.vmkneqpo(cmdkheqjVar4, (Boolean) null, Boolean.FALSE, 5) : new ryheqgbt.cmdkheqj((Boolean) null, Boolean.FALSE, (Boolean) null, 4, (rmykpgbt) null));
                } else if (rmdnweqxVar2 instanceof com.showroom.ui.viewmodel.rmdnweqx.vmkneqpo) {
                    ryheqgbt.cmdkheqj cmdkheqjVar5 = (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt();
                    showRoomCardDialog.vknwsglu().rmykpgbt.ihpsofjb(cmdkheqjVar5 != null ? ryheqgbt.cmdkheqj.vmkneqpo(cmdkheqjVar5, (Boolean) null, Boolean.FALSE, 5) : new ryheqgbt.cmdkheqj((Boolean) null, Boolean.TRUE, (Boolean) null, 4, (rmykpgbt) null));
                } else if (rmdnweqxVar2 instanceof com.showroom.ui.viewmodel.rmdnweqx.rayksgxt) {
                    ryheqgbt.cmdkheqj cmdkheqjVar6 = (ryheqgbt.cmdkheqj) showRoomCardDialog.vknwsglu().rmykpgbt.rayksgxt();
                    showRoomCardDialog.vknwsglu().rmykpgbt.ihpsofjb(cmdkheqjVar6 != null ? ryheqgbt.cmdkheqj.vmkneqpo(cmdkheqjVar6, (Boolean) null, Boolean.FALSE, 5) : new ryheqgbt.cmdkheqj((Boolean) null, Boolean.FALSE, (Boolean) null, 4, (rmykpgbt) null));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final SRMoreUserViewModel vcdkgjlt() {
        return (SRMoreUserViewModel) this.adhwqgfj.getValue();
    }

    public final SRRoomUserInfoViewModel vknwsglu() {
        return (SRRoomUserInfoViewModel) this.rayksgxt.getValue();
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