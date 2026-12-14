package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.imynwpfb;
import com.example.common.utils.iramdesf;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.VoiceRoomUserMedalView;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.bean.VoiceRoomUserInfoResponse;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.services.RTCService;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog;
import com.voiceroom.ui.viewmodel.RoomUserInfoViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Lambda;
import rykwsojt.vmdynsjx;

public final class UserInfoDialog extends BaseDialogFragment<vmdynsjx> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public VoiceRoomInfoBean adhwqgfj;
    public final String cmdkheqj;
    public VoiceRoomInfoBean.User ikhwpfjl;
    public VoiceRoomInfoBean.MicInfo vrmdykex;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ameqpsol ivramyku = new ameqpsol(this);
    public int irdyhqob = -1;

    public static final class ameqpsol implements kotlin.rayksgxt<RoomUserInfoViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public RoomUserInfoViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.RoomUserInfoViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final RoomUserInfoViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            RoomUserInfoViewModel roomUserInfoViewModel = this.rayksgxt;
            if (roomUserInfoViewModel != null) {
                return roomUserInfoViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(RoomUserInfoViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public UserInfoDialog() {
        String id;
        String string;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        this.cmdkheqj = (userBeanAmeqpsol == null || (id = userBeanAmeqpsol.getId()) == null || (string = id.toString()) == null) ? "" : string;
    }

    public static final void iadhwegf(UserInfoDialog userInfoDialog) {
        VoiceRoomUserInfoResponse voiceRoomUserInfoResponse = (VoiceRoomUserInfoResponse) userInfoDialog.vcdkgjlt().adhwqgfj.rayksgxt();
        if (voiceRoomUserInfoResponse != null) {
            FragmentManager parentFragmentManager = userInfoDialog.getParentFragmentManager();
            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("VoiceRoomMoreUserDialog");
            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/moreUser").withSerializable("voiceRoomUserInfoResponse", voiceRoomUserInfoResponse).navigation();
                kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((DialogFragment) objNavigation).show(parentFragmentManager, "VoiceRoomMoreUserDialog");
            }
            userInfoDialog.dismissAllowingStateLoss();
        }
    }

    public final void bindData() throws NullPointerException {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("KEY_MIC") : null;
        VoiceRoomInfoBean.MicInfo micInfo = serializable instanceof VoiceRoomInfoBean.MicInfo ? (VoiceRoomInfoBean.MicInfo) serializable : null;
        Bundle arguments2 = getArguments();
        Integer numValueOf = arguments2 != null ? Integer.valueOf(arguments2.getInt("KEY_MIC_NUM")) : null;
        Bundle arguments3 = getArguments();
        Serializable serializable2 = arguments3 != null ? arguments3.getSerializable("KEY_USER") : null;
        VoiceRoomInfoBean.User user = serializable2 instanceof VoiceRoomInfoBean.User ? (VoiceRoomInfoBean.User) serializable2 : null;
        if (((micInfo != null ? micInfo.ivramyku() : null) == null || numValueOf == null) && user == null) {
            dismissAllowingStateLoss();
            return;
        }
        this.vrmdykex = micInfo;
        if ((micInfo != null ? micInfo.ivramyku() : null) != null) {
            VoiceRoomInfoBean.MicInfo micInfo2 = this.vrmdykex;
            VoiceRoomInfoBean.User userIvramyku = micInfo2 != null ? micInfo2.ivramyku() : null;
            kotlin.jvm.internal.cdhnwfbx.ameqpsol(userIvramyku);
            this.ikhwpfjl = userIvramyku;
        } else if (user != null) {
            this.ikhwpfjl = user;
        }
        this.irdyhqob = numValueOf != null ? numValueOf.intValue() : -1;
        RoomUserInfoViewModel roomUserInfoViewModelVcdkgjlt = vcdkgjlt();
        VoiceRoomInfoBean.User user2 = this.ikhwpfjl;
        if (user2 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
            throw null;
        }
        String strValueOf = String.valueOf(user2.getId());
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) mdkepoxu().adhwqgfj.rayksgxt();
        roomUserInfoViewModelVcdkgjlt.cmdkheqj(strValueOf, voiceRoomInfoBean != null ? voiceRoomInfoBean.vmnepjlt() : null);
        ImageView imageView = ((vmdynsjx) ((BaseDialogFragment) this).mBinding).ivramyku;
        VoiceRoomInfoBean.User user3 = this.ikhwpfjl;
        if (user3 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
            throw null;
        }
        float f = 75;
        com.example.common.utils.myweqsfj.cmdkheqj(imageView, StringExtKt.vrmdykex(user3.getAvatar()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        TextView textView = ((vmdynsjx) ((BaseDialogFragment) this).mBinding).rweobxtu;
        VoiceRoomInfoBean.User user4 = this.ikhwpfjl;
        if (user4 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
            throw null;
        }
        Integer numIhpsofjb = user4.ihpsofjb();
        hnqsgjbt.ivramyku(textView, numIhpsofjb != null ? numIhpsofjb.toString() : null);
        TextView textView2 = ((vmdynsjx) ((BaseDialogFragment) this).mBinding).rweobxtu;
        VoiceRoomInfoBean.User user5 = this.ikhwpfjl;
        if (user5 == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
            throw null;
        }
        textView2.setText(user5.irdyhqob());
        mdkepoxu().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean2) {
                VoiceRoomInfoBean voiceRoomInfoBean3 = voiceRoomInfoBean2;
                UserInfoDialog userInfoDialog = UserInfoDialog.this;
                userInfoDialog.adhwqgfj = voiceRoomInfoBean3;
                VoiceRoomInfoBean.User user6 = userInfoDialog.ikhwpfjl;
                if (user6 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                String id = user6.getId();
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null))) {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rayksgxt.setVisibility(0);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmdkheqj.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cdhnwfbx.setVisibility(4);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrdkhpbx.setVisibility(4);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vryhnwqf.setVisibility(4);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rachnptu.setVisibility(4);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).adhwqgfj.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(8);
                    if (userInfoDialog.vrmdykex != null) {
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(0);
                    } else {
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(8);
                    }
                    if (userInfoDialog.vrmdykex == null || !(voiceRoomInfoBean3.ivmyhnfx() || voiceRoomInfoBean3.cmhnepox())) {
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ikhwpfjl.setVisibility(8);
                    } else {
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ikhwpfjl.setVisibility(0);
                    }
                } else {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rayksgxt.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmdkheqj.setVisibility(0);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cdhnwfbx.setVisibility(0);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrdkhpbx.setVisibility(0);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vryhnwqf.setVisibility(0);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rachnptu.setVisibility(0);
                    if (userInfoDialog.vrmdykex == null || !(voiceRoomInfoBean3.ivmyhnfx() || voiceRoomInfoBean3.cmhnepox())) {
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(8);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ikhwpfjl.setVisibility(8);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).adhwqgfj.setVisibility(8);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(8);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmdkheqj.setImageResource(R.mipmap.voiceroom_icon_dialog_user_info_report);
                    } else {
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(0);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ikhwpfjl.setVisibility(0);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).adhwqgfj.setVisibility(0);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(0);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmdkheqj.setImageResource(R.mipmap.voiceroom_icon_dialog_user_info_more);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomUserInfoResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomUserInfoResponse voiceRoomUserInfoResponse) {
                MarqueeTextView marqueeTextView;
                VoiceRoomInfoBean voiceRoomInfoBean2;
                VoiceRoomUserInfoResponse voiceRoomUserInfoResponse2 = voiceRoomUserInfoResponse;
                UserInfoDialog userInfoDialog = UserInfoDialog.this;
                float f2 = 75;
                com.example.common.utils.myweqsfj.cmdkheqj(((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ivramyku, StringExtKt.vrmdykex(voiceRoomUserInfoResponse2.getAvatar()), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
                TextView textView3 = ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rweobxtu;
                VoiceRoomInfoBean.User user6 = userInfoDialog.ikhwpfjl;
                if (user6 == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                Integer numIhpsofjb2 = user6.ihpsofjb();
                hnqsgjbt.ivramyku(textView3, numIhpsofjb2 != null ? numIhpsofjb2.toString() : null);
                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rweobxtu.setText(voiceRoomUserInfoResponse2.akwqpsfx());
                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ihpsofjb.setImageResource(rmwflxtu.ameqpsol.vmkneqpo(userInfoDialog.getActivity(), voiceRoomUserInfoResponse2.imynwpfb()));
                if (voiceRoomUserInfoResponse2.keqpflxu().equals("YES")) {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rkepsjbu.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rcmdsgjl.setVisibility(0);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rcmdsgjl.setText(voiceRoomUserInfoResponse2.rmdnweqx());
                } else {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rkepsjbu.setVisibility(0);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rcmdsgjl.setVisibility(8);
                    acdywgoj.rayksgxt.neqsfblt(new Object[]{voiceRoomUserInfoResponse2.getId()}, 1, StringExtKt.rayksgxt(R.string.text_id_format), ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rkepsjbu);
                }
                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ivhgbltu.setText(voiceRoomUserInfoResponse2.vryhnwqf());
                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rmkwqpsb.setText(voiceRoomUserInfoResponse2.ihpsofjb());
                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).myweqsfj.setText(voiceRoomUserInfoResponse2.rmykpgbt());
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse2.vrdkhpbx(), Boolean.TRUE)) {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cdhnwfbx.setSelected(true);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).icdkqoxt.setText(R.string.voiceroom_text_followed);
                } else {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cdhnwfbx.setSelected(false);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).icdkqoxt.setText(R.string.text_follow);
                }
                String strVmnepjlt = voiceRoomUserInfoResponse2.vmnepjlt();
                if (strVmnepjlt == null || strVmnepjlt.length() == 0) {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmnpsoju.setVisibility(8);
                } else {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmnpsoju.setVisibility(0);
                }
                ArrayList arrayList = new ArrayList();
                Iterable iterableRmkwqpsb = voiceRoomUserInfoResponse2.rmkwqpsb();
                if (iterableRmkwqpsb != null) {
                    Iterator it = iterableRmkwqpsb.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new VoiceRoomUserMedalView.cmnpsoju((String) it.next(), (View) null));
                    }
                }
                String strIrneqjbt = voiceRoomUserInfoResponse2.irneqjbt();
                if (strIrneqjbt != null) {
                    arrayList.add(new VoiceRoomUserMedalView.cmnpsoju(strIrneqjbt, (View) null));
                }
                if (voiceRoomUserInfoResponse2.ircmdwst() != null) {
                    String strRayksgxt = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomUserInfoResponse2.ivknsgbu(), "YES") ? StringExtKt.rayksgxt(R.string.text_owner) : voiceRoomUserInfoResponse2.rachnptu();
                    Context contextRequireContext = userInfoDialog.requireContext();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    marqueeTextView = new MarqueeTextView(contextRequireContext);
                    marqueeTextView.setMaxEms(8);
                    marqueeTextView.setTextSize(1, 8.0f);
                    marqueeTextView.setGravity(16);
                    marqueeTextView.setTextColor(-1);
                    marqueeTextView.setText(strRayksgxt);
                    arrayList.add(new VoiceRoomUserMedalView.cmnpsoju("", marqueeTextView));
                } else {
                    marqueeTextView = null;
                }
                String strAmeqpsol = voiceRoomUserInfoResponse2.ameqpsol();
                if (strAmeqpsol != null) {
                    arrayList.add(new VoiceRoomUserMedalView.cmnpsoju(strAmeqpsol, (View) null));
                }
                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rmdnweqx.rayksgxt(arrayList, (LinkedHashMap) null);
                if (marqueeTextView != null) {
                    com.example.common.utils.myweqsfj.vrmdykex(marqueeTextView, voiceRoomUserInfoResponse2.ircmdwst(), false, false, (Float) null);
                }
                VoiceRoomUserMedalView voiceRoomUserMedalView = ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rmykpgbt;
                Iterable iterableRkepsjbu = voiceRoomUserInfoResponse2.rkepsjbu();
                voiceRoomUserMedalView.cmnpsoju(iterableRkepsjbu != null ? kotlin.collections.neqsfblt.myweqsfj(iterableRkepsjbu) : null, 20.0f);
                String strRcmdsgjl = voiceRoomUserInfoResponse2.rcmdsgjl();
                if (strRcmdsgjl == null || strRcmdsgjl.length() <= 0) {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ircmdwst.setVisibility(8);
                } else {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ircmdwst.setVisibility(0);
                    imynwpfb.ameqpsol(((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ircmdwst, voiceRoomUserInfoResponse2.rcmdsgjl(), voiceRoomUserInfoResponse2.icdkqoxt(), 0, 0, 12);
                }
                imynwpfb.ameqpsol(((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ameqpsol, voiceRoomUserInfoResponse2.iramdesf(), voiceRoomUserInfoResponse2.idynwqps(), 0, 0, 12);
                String id = voiceRoomUserInfoResponse2.getId();
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null))) {
                    if (voiceRoomUserInfoResponse2.rcwepsjb()) {
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(8);
                        ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(8);
                    } else if (voiceRoomUserInfoResponse2.irayejlu()) {
                        VoiceRoomInfoBean voiceRoomInfoBean3 = (VoiceRoomInfoBean) userInfoDialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean3 == null || !voiceRoomInfoBean3.ivmyhnfx()) {
                            VoiceRoomInfoBean voiceRoomInfoBean4 = (VoiceRoomInfoBean) userInfoDialog.mdkepoxu().adhwqgfj.rayksgxt();
                            if ((voiceRoomInfoBean4 != null && voiceRoomInfoBean4.cmhnepox()) || userInfoDialog.vrmdykex != null) {
                                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(8);
                                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(8);
                            }
                        } else {
                            if (userInfoDialog.vrmdykex != null) {
                                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(0);
                            }
                            ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(0);
                        }
                    } else {
                        VoiceRoomInfoBean voiceRoomInfoBean5 = (VoiceRoomInfoBean) userInfoDialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if ((voiceRoomInfoBean5 != null && voiceRoomInfoBean5.ivmyhnfx()) || ((voiceRoomInfoBean2 = (VoiceRoomInfoBean) userInfoDialog.mdkepoxu().adhwqgfj.rayksgxt()) != null && voiceRoomInfoBean2.cmhnepox())) {
                            if (userInfoDialog.vrmdykex != null) {
                                ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(0);
                            }
                            ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(0);
                        }
                    }
                }
                if (voiceRoomUserInfoResponse2.cmykqsjt()) {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmdkheqj.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cmnpsoju.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cdhnwfbx.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrdkhpbx.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vryhnwqf.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rachnptu.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).rayksgxt.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).vrmdykex.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).irdyhqob.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).ikhwpfjl.setVisibility(8);
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).adhwqgfj.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                UserInfoDialog userInfoDialog = UserInfoDialog.this;
                LinearLayout linearLayout = ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cdhnwfbx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                linearLayout.setSelected(it.booleanValue());
                if (it.booleanValue()) {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).icdkqoxt.setText(R.string.voiceroom_text_followed);
                } else {
                    ((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).icdkqoxt.setText(R.string.text_follow);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((vmdynsjx) ((BaseDialogFragment) this).mBinding).neqsfblt.setOnClickListener(new rmdnweqx(this, 1));
        ImageButton imageButton = ((vmdynsjx) ((BaseDialogFragment) this).mBinding).ikhwpfjl;
        VoiceRoomInfoBean.MicInfo micInfo3 = this.vrmdykex;
        boolean z = false;
        if (micInfo3 != null && !micInfo3.ikhwpfjl()) {
            z = true;
        }
        imageButton.setSelected(z);
        vknwsglu();
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_user_info, viewGroup, false);
        int i = R.id.cl_dialog_user_info_avatar;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog_user_info_avatar, constraintLayoutInflate) != null) {
            i = R.id.cl_dialog_user_info_top;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog_user_info_top, constraintLayoutInflate) != null) {
                i = R.id.ibtn_dialog_user_info_room_follow;
                ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ibtn_dialog_user_info_room_follow, constraintLayoutInflate);
                if (imageButtonIcdkqoxt != null) {
                    i = R.id.svga_dialog_user_info;
                    SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_dialog_user_info, constraintLayoutInflate);
                    if (sVGAImageView2Icdkqoxt != null) {
                        i = R.id.voice_room_btn_user_info_profile;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_user_info_profile, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.voice_room_civ_dialog_user_info_avatar;
                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_civ_dialog_user_info_avatar, constraintLayoutInflate);
                            if (imageViewIcdkqoxt != null) {
                                i = R.id.voice_room_ibtn_dialog_user_info_clear_diamonds;
                                ImageButton imageButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ibtn_dialog_user_info_clear_diamonds, constraintLayoutInflate);
                                if (imageButtonIcdkqoxt2 != null) {
                                    i = R.id.voice_room_ibtn_dialog_user_info_close_wheat;
                                    ImageButton imageButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ibtn_dialog_user_info_close_wheat, constraintLayoutInflate);
                                    if (imageButtonIcdkqoxt3 != null) {
                                        i = R.id.voice_room_ibtn_dialog_user_info_mic_exit;
                                        ImageButton imageButtonIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ibtn_dialog_user_info_mic_exit, constraintLayoutInflate);
                                        if (imageButtonIcdkqoxt4 != null) {
                                            i = R.id.voice_room_ibtn_dialog_user_info_mic_out;
                                            ImageButton imageButtonIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ibtn_dialog_user_info_mic_out, constraintLayoutInflate);
                                            if (imageButtonIcdkqoxt5 != null) {
                                                i = R.id.voice_room_iv_dialog_room_info_more;
                                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_room_info_more, constraintLayoutInflate);
                                                if (imageViewIcdkqoxt2 != null) {
                                                    i = R.id.voice_room_iv_dialog_user_info_medal;
                                                    VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_user_info_medal, constraintLayoutInflate);
                                                    if (voiceRoomUserMedalViewIcdkqoxt != null) {
                                                        i = R.id.voice_room_iv_dialog_user_info_medal2;
                                                        VoiceRoomUserMedalView voiceRoomUserMedalViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_user_info_medal2, constraintLayoutInflate);
                                                        if (voiceRoomUserMedalViewIcdkqoxt2 != null) {
                                                            i = R.id.voice_room_iv_dialog_user_info_region;
                                                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_iv_dialog_user_info_region, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt3 != null) {
                                                                i = R.id.voice_room_ll_dialog_user_info_at;
                                                                LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ll_dialog_user_info_at, constraintLayoutInflate);
                                                                if (linearLayoutIcdkqoxt != null) {
                                                                    i = R.id.voice_room_ll_dialog_user_info_chat;
                                                                    LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ll_dialog_user_info_chat, constraintLayoutInflate);
                                                                    if (linearLayoutIcdkqoxt2 != null) {
                                                                        i = R.id.voice_room_ll_dialog_user_info_follow;
                                                                        LinearLayout linearLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ll_dialog_user_info_follow, constraintLayoutInflate);
                                                                        if (linearLayoutIcdkqoxt3 != null) {
                                                                            i = R.id.voice_room_ll_dialog_user_info_gift;
                                                                            LinearLayout linearLayoutIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_ll_dialog_user_info_gift, constraintLayoutInflate);
                                                                            if (linearLayoutIcdkqoxt4 != null) {
                                                                                i = R.id.voice_room_svg_dialog_user_info_avatar;
                                                                                SVGAImageView2 sVGAImageView2Icdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_svg_dialog_user_info_avatar, constraintLayoutInflate);
                                                                                if (sVGAImageView2Icdkqoxt2 != null) {
                                                                                    i = R.id.voice_room_tv_dialog_user_info_cute_id;
                                                                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_cute_id, constraintLayoutInflate);
                                                                                    if (textViewIcdkqoxt2 != null) {
                                                                                        i = R.id.voice_room_tv_dialog_user_info_diamonds;
                                                                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_diamonds, constraintLayoutInflate);
                                                                                        if (textViewIcdkqoxt3 != null) {
                                                                                            i = R.id.voice_room_tv_dialog_user_info_diamonds_tip;
                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_diamonds_tip, constraintLayoutInflate) != null) {
                                                                                                i = R.id.voice_room_tv_dialog_user_info_follow_tip;
                                                                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_follow_tip, constraintLayoutInflate);
                                                                                                if (textViewIcdkqoxt4 != null) {
                                                                                                    i = R.id.voice_room_tv_dialog_user_info_following;
                                                                                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_following, constraintLayoutInflate);
                                                                                                    if (textViewIcdkqoxt5 != null) {
                                                                                                        i = R.id.voice_room_tv_dialog_user_info_following_tip;
                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_following_tip, constraintLayoutInflate) != null) {
                                                                                                            i = R.id.voice_room_tv_dialog_user_info_friends;
                                                                                                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_friends, constraintLayoutInflate);
                                                                                                            if (textViewIcdkqoxt6 != null) {
                                                                                                                i = R.id.voice_room_tv_dialog_user_info_friends_tip;
                                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_friends_tip, constraintLayoutInflate) != null) {
                                                                                                                    i = R.id.voice_room_tv_dialog_user_info_id;
                                                                                                                    TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_id, constraintLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt7 != null) {
                                                                                                                        i = R.id.voice_room_tv_dialog_user_info_nickname;
                                                                                                                        TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_dialog_user_info_nickname, constraintLayoutInflate);
                                                                                                                        if (textViewIcdkqoxt8 != null) {
                                                                                                                            i = R.id.voice_room_view_dialog_user_info_dismiss;
                                                                                                                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_view_dialog_user_info_dismiss, constraintLayoutInflate);
                                                                                                                            if (viewIcdkqoxt != null) {
                                                                                                                                return new vmdynsjx(constraintLayoutInflate, imageButtonIcdkqoxt, sVGAImageView2Icdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt, imageButtonIcdkqoxt2, imageButtonIcdkqoxt3, imageButtonIcdkqoxt4, imageButtonIcdkqoxt5, imageViewIcdkqoxt2, voiceRoomUserMedalViewIcdkqoxt, voiceRoomUserMedalViewIcdkqoxt2, imageViewIcdkqoxt3, linearLayoutIcdkqoxt, linearLayoutIcdkqoxt2, linearLayoutIcdkqoxt3, linearLayoutIcdkqoxt4, sVGAImageView2Icdkqoxt2, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, textViewIcdkqoxt8, viewIcdkqoxt);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final VoiceRoomViewModel mdkepoxu() {
        return (VoiceRoomViewModel) this.rayksgxt.getValue();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final RoomUserInfoViewModel vcdkgjlt() {
        return (RoomUserInfoViewModel) this.ivramyku.getValue();
    }

    public final void vknwsglu() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserInfoDialog userInfoDialog = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = userInfoDialog.adhwqgfj;
                if (voiceRoomInfoBean == null || !voiceRoomInfoBean.ivmyhnfx()) {
                    VoiceRoomInfoBean voiceRoomInfoBean2 = userInfoDialog.adhwqgfj;
                    if (voiceRoomInfoBean2 == null || !voiceRoomInfoBean2.cmhnepox()) {
                        VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                        if (user == null) {
                            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                            throw null;
                        }
                        String id = user.getId();
                        if (id != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(R.string.voiceroom_text_room_report_1);
                            arrayList.add(R.string.voiceroom_text_room_report_2);
                            arrayList.add(R.string.voiceroom_text_room_report_3);
                            arrayList.add(R.string.voiceroom_text_room_report_4);
                            FragmentManager parentFragmentManager = userInfoDialog.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", id).withString("isRoom", "NO").navigation();
                            kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                            userInfoDialog.dismissAllowingStateLoss();
                        }
                    } else {
                        UserInfoDialog.iadhwegf(userInfoDialog);
                    }
                } else {
                    UserInfoDialog.iadhwegf(userInfoDialog);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).irdyhqob, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmnepjlt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserInfoDialog userInfoDialog = this.rayksgxt;
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(user.getId(), userInfoDialog.cmdkheqj)) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar = userInfoDialog.mdkepoxu().iramdesf;
                    if (cmnpsojuVar != null) {
                        ((RTCService) cmnpsojuVar.rayksgxt(RTCService.class)).adhwqgfj();
                    }
                } else {
                    RoomUserInfoViewModel roomUserInfoViewModelVcdkgjlt = userInfoDialog.vcdkgjlt();
                    VoiceRoomInfoBean voiceRoomInfoBean = userInfoDialog.adhwqgfj;
                    if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null) {
                        strVmnepjlt = "";
                    }
                    VoiceRoomInfoBean.User user2 = userInfoDialog.ikhwpfjl;
                    if (user2 == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                        throw null;
                    }
                    String id = user2.getId();
                    rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().vmnepjlt(strVmnepjlt, id != null ? id : ""), null, null, null, true, null, 55), roomUserInfoViewModelVcdkgjlt.rayksgxt);
                }
                userInfoDialog.dismiss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).ikhwpfjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmnepjlt;
                String strVmnepjlt2;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                boolean zIsSelected = it.isSelected();
                String str = "";
                UserInfoDialog userInfoDialog = this.rayksgxt;
                if (zIsSelected) {
                    int i = UserInfoDialog.rmdnweqx;
                    RoomUserInfoViewModel roomUserInfoViewModelVcdkgjlt = userInfoDialog.vcdkgjlt();
                    int i2 = userInfoDialog.irdyhqob;
                    VoiceRoomInfoBean voiceRoomInfoBean = userInfoDialog.adhwqgfj;
                    if (voiceRoomInfoBean != null && (strVmnepjlt2 = voiceRoomInfoBean.vmnepjlt()) != null) {
                        str = strVmnepjlt2;
                    }
                    roomUserInfoViewModelVcdkgjlt.vrdkhpbx(i2, str);
                } else {
                    int i3 = UserInfoDialog.rmdnweqx;
                    RoomUserInfoViewModel roomUserInfoViewModelVcdkgjlt2 = userInfoDialog.vcdkgjlt();
                    int i4 = userInfoDialog.irdyhqob;
                    VoiceRoomInfoBean voiceRoomInfoBean2 = userInfoDialog.adhwqgfj;
                    if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                        str = strVmnepjlt;
                    }
                    roomUserInfoViewModelVcdkgjlt2.ihpsofjb(i4, str);
                }
                userInfoDialog.dismiss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmnepjlt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = UserInfoDialog.rmdnweqx;
                UserInfoDialog userInfoDialog = this.rayksgxt;
                RoomUserInfoViewModel roomUserInfoViewModelVcdkgjlt = userInfoDialog.vcdkgjlt();
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                String id = user.getId();
                String str = "";
                if (id == null) {
                    id = "";
                }
                VoiceRoomInfoBean voiceRoomInfoBean = userInfoDialog.adhwqgfj;
                if (voiceRoomInfoBean != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                    str = strVmnepjlt;
                }
                roomUserInfoViewModelVcdkgjlt.irdyhqob(id, str);
                userInfoDialog.dismiss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmnepjlt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = UserInfoDialog.rmdnweqx;
                UserInfoDialog userInfoDialog = this.rayksgxt;
                RoomUserInfoViewModel roomUserInfoViewModelVcdkgjlt = userInfoDialog.vcdkgjlt();
                VoiceRoomInfoBean voiceRoomInfoBean = userInfoDialog.adhwqgfj;
                if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null) {
                    strVmnepjlt = "";
                }
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                String id = user.getId();
                roomUserInfoViewModelVcdkgjlt.rmdnweqx(strVmnepjlt, id != null ? id : "");
                userInfoDialog.dismiss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).cdhnwfbx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = UserInfoDialog.rmdnweqx;
                UserInfoDialog userInfoDialog = this.rayksgxt;
                RoomUserInfoViewModel roomUserInfoViewModelVcdkgjlt = userInfoDialog.vcdkgjlt();
                boolean z = !((vmdynsjx) ((BaseDialogFragment) userInfoDialog).mBinding).cdhnwfbx.isSelected();
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user != null) {
                    roomUserInfoViewModelVcdkgjlt.rmykpgbt(String.valueOf(user.getId()), z);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                throw null;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).vryhnwqf, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserInfoDialog userInfoDialog = this.rayksgxt;
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                DialogFragment dialogFragment = (DialogFragment) cmnpsoju.cmdkheqj("/module_chat/dialog/bottom_sheet_chat_p2p", "chat_account", String.format("%s%s", Arrays.copyOf(new Object[]{"waaw", user.getId()}, 2)), "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                FragmentManager parentFragmentManager = userInfoDialog.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                com.example.common.utils.rcmdsgjl.rmdnweqx(dialogFragment, parentFragmentManager, "bottomSheetChatP2p");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((vmdynsjx) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new rmdnweqx(this, 0));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).rachnptu, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserInfoDialog userInfoDialog = this.rayksgxt;
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                String id = user.getId();
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null))) {
                    VoiceRoomInfoBean.User user2 = userInfoDialog.ikhwpfjl;
                    if (user2 == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                        throw null;
                    }
                    VoiceRoomGiftDialog voiceRoomGiftDialog = new VoiceRoomGiftDialog(user2.getId());
                    FragmentManager parentFragmentManager = userInfoDialog.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    voiceRoomGiftDialog.ryqsgofu(parentFragmentManager);
                    userInfoDialog.dismiss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserInfoDialog userInfoDialog = this.rayksgxt;
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                String id = user.getId();
                if (id != null) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/otherUserIfo").withString("userId", id).navigation();
                    userInfoDialog.dismiss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).vrdkhpbx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$11
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserInfoDialog userInfoDialog = this.rayksgxt;
                VoiceRoomInfoBean.User user = userInfoDialog.ikhwpfjl;
                if (user == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                    throw null;
                }
                String id = user.getId();
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id, String.valueOf(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null))) {
                    VoiceRoomInfoBean.User user2 = userInfoDialog.ikhwpfjl;
                    if (user2 == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("user");
                        throw null;
                    }
                    VoiceRoomChatInputDialog voiceRoomChatInputDialog = new VoiceRoomChatInputDialog(String.format("@%s", Arrays.copyOf(new Object[]{user2.irdyhqob()}, 1)), true);
                    FragmentManager parentFragmentManager = userInfoDialog.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    voiceRoomChatInputDialog.vcdkgjlt(parentFragmentManager);
                    userInfoDialog.dismiss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vmdynsjx) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.UserInfoDialog$initListener$12
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ((vmdynsjx) ((BaseDialogFragment) this.rayksgxt).mBinding).rayksgxt.performClick();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}