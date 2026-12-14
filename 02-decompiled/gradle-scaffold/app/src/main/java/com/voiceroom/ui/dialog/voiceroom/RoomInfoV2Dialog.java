package com.voiceroom.ui.dialog.voiceroom;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.keqpflxu;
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
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.ui.adapter.voiceRoomInfoV2.VoiceRoomFactory;
import com.voiceroom.ui.dialog.pk.VoiceRoomPkReadDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.akwqpsfx;
import rykwsojt.vmdpfblx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: voiceroom
 */

public final class RoomInfoV2Dialog extends BaseDialogFragment<vmdpfblx> {
    public com.example.common.basemvp.dialog.vrmdykex ikhwpfjl;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt ivramyku = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.voiceroom.ui.adapter.voiceRoomInfoV2.ivramyku>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$voiceRoomAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final com.voiceroom.ui.adapter.voiceRoomInfoV2.ivramyku invoke() {
            return new com.voiceroom.ui.adapter.voiceRoomInfoV2.ivramyku();
        }
    });
    public final kotlin.rayksgxt adhwqgfj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<adhwqgfj>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$voiceRoomSpanSizeLookup$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final adhwqgfj invoke() {
            return new adhwqgfj(this.rayksgxt);
        }
    });

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(rmykpgbt rmykpgbtVar) {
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

    public static final class cmnpsoju {
        public cmnpsoju() {
        }

        public final void vmkneqpo(VoiceRoomFactory.VoiceRoomItemBean voiceRoomItemBean) {
            String strVmnepjlt;
            String strIramdesf;
            String strVrmdykex;
            String strVmnepjlt2;
            VoiceRoomInfoBean voiceRoomInfoBean;
            String strVmnepjlt3;
            String strRcmdsgjl;
            String strVmnepjlt4;
            String strRcmdsgjl2;
            if (voiceRoomItemBean != null) {
                final RoomInfoV2Dialog roomInfoV2Dialog = RoomInfoV2Dialog.this;
                VoiceRoomFactory.VoiceRoomEnum voiceRoomEnumIvramyku = voiceRoomItemBean.ivramyku();
                String str = "";
                switch (voiceRoomEnumIvramyku == null ? -1 : vmkneqpo.vmkneqpo[voiceRoomEnumIvramyku.ordinal()]) {
                    case 1:
                        FragmentManager parentFragmentManager = roomInfoV2Dialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        roomInfoV2Dialog.dkqsgfxu(parentFragmentManager);
                        break;
                    case 2:
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(R.string.voiceroom_text_room_change_password);
                        arrayList.add(R.string.voiceroom_text_room_unlock_room);
                        if (roomInfoV2Dialog.getContext() != null) {
                            final FragmentManager parentFragmentManager2 = roomInfoV2Dialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            MicBaseRigDialog micBaseRigDialog = new MicBaseRigDialog(arrayList, new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$showMicRigDialog$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(Integer num) {
                                    VoiceRoomInfoBean voiceRoomInfoBean2;
                                    int iIntValue = ((Number) num).intValue();
                                    RoomInfoV2Dialog roomInfoV2Dialog2 = roomInfoV2Dialog;
                                    if (iIntValue == 0) {
                                        roomInfoV2Dialog2.dkqsgfxu(parentFragmentManager2);
                                    } else if (iIntValue == 1 && (voiceRoomInfoBean2 = (VoiceRoomInfoBean) roomInfoV2Dialog2.mdkepoxu().adhwqgfj.rayksgxt()) != null) {
                                        roomInfoV2Dialog2.mdkepoxu().ivramyku(String.valueOf(voiceRoomInfoBean2.vmnepjlt()));
                                    }
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            });
                            FragmentManager parentFragmentManager3 = roomInfoV2Dialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager3, "parentFragmentManager");
                            micBaseRigDialog.vrahqpbl(parentFragmentManager3);
                        }
                        break;
                    case 3:
                        VoiceRoomViewModel voiceRoomViewModelMdkepoxu = roomInfoV2Dialog.mdkepoxu();
                        com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) roomInfoV2Dialog.mdkepoxu().cdhnwfbx.rayksgxt();
                        boolean z = false;
                        if (rmykpgbtVar != null && rmykpgbtVar.adhwqgfj) {
                            z = true;
                        }
                        voiceRoomViewModelMdkepoxu.cdhnwfbx(!z);
                        return;
                    case 4:
                        com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = (com.voiceroom.bean.rmykpgbt) roomInfoV2Dialog.mdkepoxu().cdhnwfbx.rayksgxt();
                        if (rmykpgbtVar2 != null) {
                            roomInfoV2Dialog.mdkepoxu().vryhnwqf(!rmykpgbtVar2.cmnpsoju(), rmykpgbtVar2.ameqpsol(), rmykpgbtVar2.vmkneqpo());
                            return;
                        }
                        return;
                    case 5:
                        com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = (com.voiceroom.bean.rmykpgbt) roomInfoV2Dialog.mdkepoxu().cdhnwfbx.rayksgxt();
                        if (rmykpgbtVar3 != null) {
                            roomInfoV2Dialog.mdkepoxu().vryhnwqf(rmykpgbtVar3.cmnpsoju(), !rmykpgbtVar3.ameqpsol(), rmykpgbtVar3.vmkneqpo());
                            return;
                        }
                        return;
                    case 6:
                        FragmentManager parentFragmentManager4 = roomInfoV2Dialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager4, "parentFragmentManager");
                        Fragment fragmentIvhgbltu = parentFragmentManager4.ivhgbltu("/module_voiceroom/dialog/floating_music");
                        if (!parentFragmentManager4.imykhjxu() && (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded())) {
                            Object objIrdyhqob = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_voiceroom/dialog/floating_music");
                            strVmnepjlt = objIrdyhqob instanceof DialogFragment ? (DialogFragment) objIrdyhqob : null;
                            if (strVmnepjlt != null) {
                                strVmnepjlt.show(parentFragmentManager4, "/module_voiceroom/dialog/floating_music");
                            }
                        }
                        break;
                    case 7:
                        com.voiceroom.bean.rmykpgbt rmykpgbtVar4 = (com.voiceroom.bean.rmykpgbt) roomInfoV2Dialog.mdkepoxu().cdhnwfbx.rayksgxt();
                        if (rmykpgbtVar4 != null) {
                            roomInfoV2Dialog.mdkepoxu().vryhnwqf(rmykpgbtVar4.cmnpsoju(), rmykpgbtVar4.ameqpsol(), !rmykpgbtVar4.vmkneqpo());
                            return;
                        }
                        return;
                    case 8:
                        VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        strVmnepjlt = voiceRoomInfoBean2 != null ? voiceRoomInfoBean2.vmnepjlt() : null;
                        if (voiceRoomInfoBean2 == null || (strIramdesf = voiceRoomInfoBean2.iramdesf()) == null) {
                            strIramdesf = "";
                        }
                        if (voiceRoomInfoBean2 != null && (strVrmdykex = voiceRoomInfoBean2.vrmdykex()) != null) {
                            str = strVrmdykex;
                        }
                        if (strVmnepjlt != null) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/dialog/bottom_sheet_share_contact").withString("roomId", strVmnepjlt).withString("roomName", strIramdesf).withString("roomCover", str).navigation();
                            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            FragmentManager parentFragmentManager5 = roomInfoV2Dialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager5, "parentFragmentManager");
                            rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager5, "shareVoiceRoom");
                        }
                        break;
                    case 9:
                        VoiceRoomInfoBean voiceRoomInfoBean3 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean3 != null && (strVmnepjlt2 = voiceRoomInfoBean3.vmnepjlt()) != null && (voiceRoomInfoBean = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt()) != null) {
                            kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().acmysblu(strVmnepjlt2, voiceRoomInfoBean.mdeqsofl() ? "OFF" : "ON"), new rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$updateCharmStatus$1$1
                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_successful_operation);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, null, null, true, null, 54);
                        }
                        break;
                    case 10:
                        VoiceRoomInfoBean voiceRoomInfoBean4 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean4 != null) {
                            String strVmnepjlt5 = voiceRoomInfoBean4.vmnepjlt();
                            str = strVmnepjlt5 != null ? strVmnepjlt5 : "";
                            boolean zIvmyhnfx = voiceRoomInfoBean4.ivmyhnfx();
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set").withString("roomId", str).withBoolean("isOwner", zIvmyhnfx).withString("selectType", (String) null).navigation();
                        }
                        break;
                    case 11:
                        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                        VoiceRoomInfoBean voiceRoomInfoBean5 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean5 != null && (strRcmdsgjl = voiceRoomInfoBean5.rcmdsgjl()) != null) {
                            str = strRcmdsgjl;
                        }
                        vmkneqpoVar.getClass();
                        if (SeatsType.vmkneqpo.ameqpsol(str)) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_cp_not_changing_background);
                        }
                        VoiceRoomInfoBean voiceRoomInfoBean6 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean6 != null && (strVmnepjlt3 = voiceRoomInfoBean6.vmnepjlt()) != null) {
                            cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/background", "roomId", strVmnepjlt3);
                        }
                        break;
                    case 12:
                        VoiceRoomInfoBean voiceRoomInfoBean7 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean7 != null && (strVmnepjlt4 = voiceRoomInfoBean7.vmnepjlt()) != null) {
                            roomInfoV2Dialog.iadhwegf(strVmnepjlt4);
                        }
                        break;
                    case 13:
                        SeatsType.vmkneqpo vmkneqpoVar2 = SeatsType.irdyhqob;
                        VoiceRoomInfoBean voiceRoomInfoBean8 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean8 != null && (strRcmdsgjl2 = voiceRoomInfoBean8.rcmdsgjl()) != null) {
                            str = strRcmdsgjl2;
                        }
                        vmkneqpoVar2.getClass();
                        if (!SeatsType.vmkneqpo.ivramyku(str)) {
                            roomInfoV2Dialog.dismissAllowingStateLoss();
                            new VoiceRoomPkReadDialog().show(roomInfoV2Dialog.getParentFragmentManager(), new PropertyReference1Impl() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$operate$8
                                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.rmdnweqx
                                public final Object get(Object obj) {
                                    return obj.getClass();
                                }
                            }.toString());
                        } else {
                            if (roomInfoV2Dialog.ikhwpfjl == null) {
                                FragmentActivity fragmentActivityRequireActivity = roomInfoV2Dialog.requireActivity();
                                cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(fragmentActivityRequireActivity, -1);
                                roomInfoV2Dialog.ikhwpfjl = vrmdykexVar;
                                vrmdykexVar.adhwqgfj(StringExtKt.rayksgxt(R.string.voiceroom_text_close_pk_tip));
                                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = roomInfoV2Dialog.ikhwpfjl;
                                if (vrmdykexVar2 != null) {
                                    vrmdykexVar2.irdyhqob = new ivramyku(roomInfoV2Dialog);
                                }
                            }
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar3 = roomInfoV2Dialog.ikhwpfjl;
                            if (vrmdykexVar3 != null) {
                                vrmdykexVar3.show();
                            }
                        }
                        break;
                }
                roomInfoV2Dialog.dismissAllowingStateLoss();
            }
        }
    }

    public /* synthetic */ class vmkneqpo {
        public static final /* synthetic */ int[] vmkneqpo;

        static {
            int[] iArr = new int[VoiceRoomFactory.VoiceRoomEnum.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[4] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[5] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[6] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[7] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[8] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[12] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[13] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[9] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[10] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[11] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            vmkneqpo = iArr;
        }
    }

    public final void bindData() {
        boolean z = requireActivity().getWindow().getDecorView().findViewById(R.id.content) instanceof ViewGroup;
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) mdkepoxu().adhwqgfj.rayksgxt();
        if (voiceRoomInfoBean == null || !voiceRoomInfoBean.ivmyhnfx()) {
            hnqsgjbt.adhwqgfj(((vmdpfblx) ((BaseDialogFragment) this).mBinding).ikhwpfjl, true);
        } else {
            hnqsgjbt.adhwqgfj(((vmdpfblx) ((BaseDialogFragment) this).mBinding).ikhwpfjl, false);
        }
        RoomInfoV2Dialog$bindData$manager$1 roomInfoV2Dialog$bindData$manager$1 = new RoomInfoV2Dialog$bindData$manager$1(requireContext(), 4);
        roomInfoV2Dialog$bindData$manager$1.setSpanSizeLookup((adhwqgfj) this.adhwqgfj.getValue());
        ((vmdpfblx) ((BaseDialogFragment) this).mBinding).ivramyku.setLayoutManager(roomInfoV2Dialog$bindData$manager$1);
        ((vmdpfblx) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter(vcdkgjlt());
        VoiceRoomFactory voiceRoomFactory = VoiceRoomFactory.cmnpsoju;
        VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) mdkepoxu().adhwqgfj.rayksgxt();
        voiceRoomFactory.getClass();
        ArrayList<VoiceRoomFactory.VoiceRoomItemBean> arrayList = new ArrayList<>();
        if ((voiceRoomInfoBean2 != null && voiceRoomInfoBean2.ivmyhnfx()) || (voiceRoomInfoBean2 != null && voiceRoomInfoBean2.cmhnepox())) {
            VoiceRoomFactory.VoiceRoomItemBean voiceRoomItemBean = new VoiceRoomFactory.VoiceRoomItemBean(null, null, 0, null, 0, 0, null, 127, null);
            voiceRoomItemBean.ikhwpfjl();
            voiceRoomItemBean.irdyhqob(R.mipmap.voiceroom_icon_func_music);
            voiceRoomItemBean.rmykpgbt();
            voiceRoomItemBean.cmdkheqj(StringExtKt.rayksgxt(R.string.voiceroom_text_voiceroom_func_soud));
            voiceRoomItemBean.vrmdykex();
            voiceRoomItemBean.rmdnweqx(VoiceRoomFactory.VoiceRoomEnum.ikhwpfjl);
            arrayList.add(voiceRoomItemBean);
            VoiceRoomFactory.VoiceRoomItemBean voiceRoomItemBean2 = new VoiceRoomFactory.VoiceRoomItemBean(null, null, 0, null, 0, 0, null, 127, null);
            voiceRoomItemBean2.ikhwpfjl();
            voiceRoomItemBean2.irdyhqob((voiceRoomInfoBean2 == null || !voiceRoomInfoBean2.mdeqsofl()) ? R.mipmap.voiceroom_icon_func_charm_status_off : R.mipmap.voiceroom_icon_func_charm_status_on);
            voiceRoomItemBean2.rmykpgbt();
            voiceRoomItemBean2.cmdkheqj(StringExtKt.rayksgxt(R.string.voiceroom_text_voiceroom_func_gift_data));
            voiceRoomItemBean2.vrmdykex();
            voiceRoomItemBean2.rmdnweqx(VoiceRoomFactory.VoiceRoomEnum.cmdkheqj);
            arrayList.add(voiceRoomItemBean2);
            VoiceRoomFactory.VoiceRoomItemBean voiceRoomItemBean3 = new VoiceRoomFactory.VoiceRoomItemBean(null, null, 0, null, 0, 0, null, 127, null);
            voiceRoomItemBean3.ikhwpfjl();
            voiceRoomItemBean3.irdyhqob(R.mipmap.icon_func_room_set);
            voiceRoomItemBean3.rmykpgbt();
            voiceRoomItemBean3.cmdkheqj(StringExtKt.rayksgxt(R.string.text_settings));
            voiceRoomItemBean3.vrmdykex();
            voiceRoomItemBean3.rmdnweqx(VoiceRoomFactory.VoiceRoomEnum.rmdnweqx);
            arrayList.add(voiceRoomItemBean3);
        }
        com.voiceroom.ui.adapter.voiceRoomInfoV2.ivramyku ivramykuVarVcdkgjlt = vcdkgjlt();
        ivramykuVarVcdkgjlt.getClass();
        ivramykuVarVcdkgjlt.rayksgxt = arrayList;
        ivramykuVarVcdkgjlt.notifyDataSetChanged();
        ((vmdpfblx) ((BaseDialogFragment) this).mBinding).ivramyku.setHasFixedSize(false);
        final RecyclerView recyclerView = ((vmdpfblx) ((BaseDialogFragment) this).mBinding).ivramyku;
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(context) { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$fixGridLayoutSpacing$1
            public final boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
                cdhnwfbx.adhwqgfj(lp, "lp");
                int width = recyclerView.getWidth() / 4;
                if (width < 1) {
                    width = 1;
                }
                ((ViewGroup.MarginLayoutParams) lp).width = width;
                return true;
            }
        });
        recyclerView.addItemDecoration(new rayksgxt());
        recyclerView.post(new Runnable() { // from class: com.voiceroom.ui.dialog.voiceroom.ameqpsol
            public final void run() {
                RecyclerView recyclerView2 = recyclerView;
                keqpflxu it = kotlin.reflect.cdhnwfbx.rmkwqpsb(recyclerView2).iterator();
                while (true) {
                    keqpflxu keqpflxuVar = it;
                    if (!keqpflxuVar.hasNext()) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams = ((View) keqpflxuVar.next()).getLayoutParams();
                    int width = recyclerView2.getWidth() / 4;
                    if (width < 1) {
                        width = 1;
                    }
                    layoutParams.width = width;
                }
            }
        });
        hnqsgjbt.adhwqgfj(((vmdpfblx) ((BaseDialogFragment) this).mBinding).ivramyku, arrayList.size() > 0);
        hnqsgjbt.adhwqgfj(((vmdpfblx) ((BaseDialogFragment) this).mBinding).adhwqgfj, arrayList.size() > 0);
        mdkepoxu().adhwqgfj.adhwqgfj(this, new ameqpsol(new rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean3) {
                VoiceRoomInfoBean voiceRoomInfoBean4 = voiceRoomInfoBean3;
                RoomInfoV2Dialog roomInfoV2Dialog = RoomInfoV2Dialog.this;
                RoundImageView roundImageView = ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).ameqpsol;
                cdhnwfbx.ivramyku(roundImageView, "mBinding.ivRoomInfoCover");
                myweqsfj.rmdnweqx(roundImageView, StringExtKt.vrmdykex(voiceRoomInfoBean4 != null ? voiceRoomInfoBean4.vrmdykex() : null));
                ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).irdyhqob.setText(voiceRoomInfoBean4 != null ? voiceRoomInfoBean4.iramdesf() : null);
                ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).vrmdykex.setText(String.format(StringExtKt.rayksgxt(R.string.text_id_format), Arrays.copyOf(new Object[]{voiceRoomInfoBean4.imynwpfb()}, 1)));
                ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).cmdkheqj.setText(voiceRoomInfoBean4.rweobxtu());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.voiceroom.ui.adapter.voiceRoomInfoV2.ivramyku ivramykuVarVcdkgjlt2 = vcdkgjlt();
        cmnpsoju cmnpsojuVar = new cmnpsoju();
        ivramykuVarVcdkgjlt2.getClass();
        ivramykuVarVcdkgjlt2.ivramyku = cmnpsojuVar;
        mdkepoxu().adhwqgfj.adhwqgfj(this, new ameqpsol(new rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean3) {
                VoiceRoomInfoBean voiceRoomInfoBean4 = voiceRoomInfoBean3;
                RoomInfoV2Dialog roomInfoV2Dialog = RoomInfoV2Dialog.this;
                ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).ikhwpfjl.setSelected(voiceRoomInfoBean4.rcwepsjb());
                SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                String strRcmdsgjl = voiceRoomInfoBean4.rcmdsgjl();
                if (strRcmdsgjl == null) {
                    strRcmdsgjl = "";
                }
                vmkneqpoVar.getClass();
                int i = SeatsType.vmkneqpo.ivramyku(strRcmdsgjl) ? R.mipmap.voiceroom_icon_func_pk_open : R.mipmap.voiceroom_icon_func_pk_close;
                int i2 = 0;
                for (Object obj : roomInfoV2Dialog.vcdkgjlt().rayksgxt) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        rachnptu.irdyhqob();
                        throw null;
                    }
                    VoiceRoomFactory.VoiceRoomItemBean voiceRoomItemBean4 = (VoiceRoomFactory.VoiceRoomItemBean) obj;
                    if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) == VoiceRoomFactory.VoiceRoomEnum.irdyhqob) {
                        if (voiceRoomItemBean4.ameqpsol() != i) {
                            voiceRoomItemBean4.irdyhqob(i);
                            roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i2);
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                    i2 = i3;
                }
                if (voiceRoomInfoBean4.ivmyhnfx() || voiceRoomInfoBean4.cmhnepox()) {
                    ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).rayksgxt.setVisibility(8);
                } else {
                    ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).rayksgxt.setVisibility(0);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().ikhwpfjl.adhwqgfj(this, new ameqpsol(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(str2, "FOLLOW");
                RoomInfoV2Dialog roomInfoV2Dialog = RoomInfoV2Dialog.this;
                if (zVmkneqpo) {
                    ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).ikhwpfjl.setSelected(true);
                } else if (cdhnwfbx.vmkneqpo(str2, "UN_FOLLOW")) {
                    ((vmdpfblx) ((BaseDialogFragment) roomInfoV2Dialog).mBinding).ikhwpfjl.setSelected(false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        final int i = 0;
        ((vmdpfblx) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.cmnpsoju
            public final /* synthetic */ RoomInfoV2Dialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String strVmnepjlt;
                String strVmnepjlt2;
                switch (i) {
                    case 0:
                        RoomInfoV2Dialog roomInfoV2Dialog = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean3 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean3 != null && (strVmnepjlt = voiceRoomInfoBean3.vmnepjlt()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(R.string.voiceroom_text_room_report_1);
                            arrayList2.add(R.string.voiceroom_text_room_report_2);
                            arrayList2.add(R.string.voiceroom_text_room_report_3);
                            arrayList2.add(R.string.voiceroom_text_room_report_4);
                            FragmentManager parentFragmentManager = roomInfoV2Dialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList2).withString("reportId", strVmnepjlt).withString("isRoom", "YES").navigation();
                            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                            roomInfoV2Dialog.dismissAllowingStateLoss();
                            break;
                        }
                        break;
                    default:
                        RoomInfoV2Dialog roomInfoV2Dialog2 = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean4 = (VoiceRoomInfoBean) roomInfoV2Dialog2.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean4 != null && (strVmnepjlt2 = voiceRoomInfoBean4.vmnepjlt()) != null) {
                            if (!view.isSelected()) {
                                roomInfoV2Dialog2.mdkepoxu().rmykpgbt(strVmnepjlt2, true);
                            } else {
                                roomInfoV2Dialog2.mdkepoxu().rmykpgbt(strVmnepjlt2, false);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        ((vmdpfblx) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.voiceroom.cmnpsoju
            public final /* synthetic */ RoomInfoV2Dialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String strVmnepjlt;
                String strVmnepjlt2;
                switch (i2) {
                    case 0:
                        RoomInfoV2Dialog roomInfoV2Dialog = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean3 = (VoiceRoomInfoBean) roomInfoV2Dialog.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean3 != null && (strVmnepjlt = voiceRoomInfoBean3.vmnepjlt()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(R.string.voiceroom_text_room_report_1);
                            arrayList2.add(R.string.voiceroom_text_room_report_2);
                            arrayList2.add(R.string.voiceroom_text_room_report_3);
                            arrayList2.add(R.string.voiceroom_text_room_report_4);
                            FragmentManager parentFragmentManager = roomInfoV2Dialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList2).withString("reportId", strVmnepjlt).withString("isRoom", "YES").navigation();
                            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                            roomInfoV2Dialog.dismissAllowingStateLoss();
                            break;
                        }
                        break;
                    default:
                        RoomInfoV2Dialog roomInfoV2Dialog2 = this.ivramyku;
                        VoiceRoomInfoBean voiceRoomInfoBean4 = (VoiceRoomInfoBean) roomInfoV2Dialog2.mdkepoxu().adhwqgfj.rayksgxt();
                        if (voiceRoomInfoBean4 != null && (strVmnepjlt2 = voiceRoomInfoBean4.vmnepjlt()) != null) {
                            if (!view.isSelected()) {
                                roomInfoV2Dialog2.mdkepoxu().rmykpgbt(strVmnepjlt2, true);
                            } else {
                                roomInfoV2Dialog2.mdkepoxu().rmykpgbt(strVmnepjlt2, false);
                            }
                            break;
                        }
                        break;
                }
            }
        });
        mdkepoxu().cdhnwfbx.adhwqgfj(this, new ameqpsol(new rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog.bindData.8
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0049 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:21:0x004b  */
            /* JADX WARN: Code duplicated, block: B:22:0x0050  */
            /* JADX WARN: Code duplicated, block: B:25:0x0055  */
            /* JADX WARN: Code duplicated, block: B:27:0x005b  */
            /* JADX WARN: Code duplicated, block: B:28:0x005f  */
            /* JADX WARN: Code duplicated, block: B:31:0x0068  */
            /* JADX WARN: Code duplicated, block: B:32:0x0073 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:33:0x0075  */
            /* JADX WARN: Code duplicated, block: B:34:0x007a  */
            /* JADX WARN: Code duplicated, block: B:37:0x007f  */
            /* JADX WARN: Code duplicated, block: B:39:0x0085  */
            /* JADX WARN: Code duplicated, block: B:40:0x0089  */
            /* JADX WARN: Code duplicated, block: B:43:0x0092  */
            /* JADX WARN: Code duplicated, block: B:44:0x009d A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:45:0x009f  */
            /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
            /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:66:0x00c4 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:67:0x00c4 A[SYNTHETIC] */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                VoiceRoomFactory.VoiceRoomEnum voiceRoomEnumIvramyku;
                VoiceRoomFactory.VoiceRoomEnum voiceRoomEnumIvramyku2;
                int i3;
                int i4;
                int i5;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = rmykpgbtVar;
                RoomInfoV2Dialog roomInfoV2Dialog = RoomInfoV2Dialog.this;
                int i6 = 0;
                for (Object obj : roomInfoV2Dialog.vcdkgjlt().rayksgxt) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        rachnptu.irdyhqob();
                        throw null;
                    }
                    VoiceRoomFactory.VoiceRoomItemBean voiceRoomItemBean4 = (VoiceRoomFactory.VoiceRoomItemBean) obj;
                    if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.rayksgxt) {
                        if (voiceRoomItemBean4 != null) {
                            voiceRoomEnumIvramyku = voiceRoomItemBean4.ivramyku();
                        } else {
                            voiceRoomEnumIvramyku = null;
                        }
                        if (voiceRoomEnumIvramyku != VoiceRoomFactory.VoiceRoomEnum.ivramyku) {
                            if (voiceRoomItemBean4 != null) {
                                voiceRoomEnumIvramyku2 = voiceRoomItemBean4.ivramyku();
                            } else {
                                voiceRoomEnumIvramyku2 = null;
                            }
                            if (voiceRoomEnumIvramyku2 != VoiceRoomFactory.VoiceRoomEnum.adhwqgfj) {
                                if (rmykpgbtVar2.ameqpsol()) {
                                    i4 = R.mipmap.icon_func_car_effect_true;
                                } else {
                                    i4 = R.mipmap.icon_func_car_effect_false;
                                }
                                if (voiceRoomItemBean4.ameqpsol() != i4) {
                                    voiceRoomItemBean4.irdyhqob(i4);
                                    roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                    if (rmykpgbtVar2.vmkneqpo()) {
                                        i3 = R.mipmap.icon_func_gift_send_true;
                                    } else {
                                        i3 = R.mipmap.icon_func_gift_send_false;
                                    }
                                    if (voiceRoomItemBean4.ameqpsol() != i3) {
                                        voiceRoomItemBean4.irdyhqob(i3);
                                        roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                    }
                                }
                            } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                if (rmykpgbtVar2.vmkneqpo()) {
                                    i3 = R.mipmap.icon_func_gift_send_true;
                                } else {
                                    i3 = R.mipmap.icon_func_gift_send_false;
                                }
                                if (voiceRoomItemBean4.ameqpsol() != i3) {
                                    voiceRoomItemBean4.irdyhqob(i3);
                                    roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                }
                            }
                        } else {
                            if (rmykpgbtVar2.cmnpsoju()) {
                                i5 = R.mipmap.icon_func_gift_effect_true;
                            } else {
                                i5 = R.mipmap.icon_func_gift_effect_false;
                            }
                            if (voiceRoomItemBean4.ameqpsol() != i5) {
                                voiceRoomItemBean4.irdyhqob(i5);
                                roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                            } else {
                                if (voiceRoomItemBean4 != null) {
                                    voiceRoomEnumIvramyku2 = voiceRoomItemBean4.ivramyku();
                                } else {
                                    voiceRoomEnumIvramyku2 = null;
                                }
                                if (voiceRoomEnumIvramyku2 != VoiceRoomFactory.VoiceRoomEnum.adhwqgfj) {
                                    if (rmykpgbtVar2.ameqpsol()) {
                                        i4 = R.mipmap.icon_func_car_effect_true;
                                    } else {
                                        i4 = R.mipmap.icon_func_car_effect_false;
                                    }
                                    if (voiceRoomItemBean4.ameqpsol() != i4) {
                                        voiceRoomItemBean4.irdyhqob(i4);
                                        roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                    } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                        if (rmykpgbtVar2.vmkneqpo()) {
                                            i3 = R.mipmap.icon_func_gift_send_true;
                                        } else {
                                            i3 = R.mipmap.icon_func_gift_send_false;
                                        }
                                        if (voiceRoomItemBean4.ameqpsol() != i3) {
                                            voiceRoomItemBean4.irdyhqob(i3);
                                            roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                        }
                                    }
                                } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                    if (rmykpgbtVar2.vmkneqpo()) {
                                        i3 = R.mipmap.icon_func_gift_send_true;
                                    } else {
                                        i3 = R.mipmap.icon_func_gift_send_false;
                                    }
                                    if (voiceRoomItemBean4.ameqpsol() != i3) {
                                        voiceRoomItemBean4.irdyhqob(i3);
                                        roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                    }
                                }
                            }
                        }
                    } else {
                        int i8 = rmykpgbtVar2.adhwqgfj ? R.mipmap.voiceroom_icon_func_voice_false : R.mipmap.voiceroom_icon_func_voice_true;
                        if (voiceRoomItemBean4.ameqpsol() != i8) {
                            voiceRoomItemBean4.irdyhqob(i8);
                            roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                        } else {
                            if (voiceRoomItemBean4 != null) {
                                voiceRoomEnumIvramyku = voiceRoomItemBean4.ivramyku();
                            } else {
                                voiceRoomEnumIvramyku = null;
                            }
                            if (voiceRoomEnumIvramyku != VoiceRoomFactory.VoiceRoomEnum.ivramyku) {
                                if (voiceRoomItemBean4 != null) {
                                    voiceRoomEnumIvramyku2 = voiceRoomItemBean4.ivramyku();
                                } else {
                                    voiceRoomEnumIvramyku2 = null;
                                }
                                if (voiceRoomEnumIvramyku2 != VoiceRoomFactory.VoiceRoomEnum.adhwqgfj) {
                                    if (rmykpgbtVar2.ameqpsol()) {
                                        i4 = R.mipmap.icon_func_car_effect_true;
                                    } else {
                                        i4 = R.mipmap.icon_func_car_effect_false;
                                    }
                                    if (voiceRoomItemBean4.ameqpsol() != i4) {
                                        voiceRoomItemBean4.irdyhqob(i4);
                                        roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                    } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                        if (rmykpgbtVar2.vmkneqpo()) {
                                            i3 = R.mipmap.icon_func_gift_send_true;
                                        } else {
                                            i3 = R.mipmap.icon_func_gift_send_false;
                                        }
                                        if (voiceRoomItemBean4.ameqpsol() != i3) {
                                            voiceRoomItemBean4.irdyhqob(i3);
                                            roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                        }
                                    }
                                } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                    if (rmykpgbtVar2.vmkneqpo()) {
                                        i3 = R.mipmap.icon_func_gift_send_true;
                                    } else {
                                        i3 = R.mipmap.icon_func_gift_send_false;
                                    }
                                    if (voiceRoomItemBean4.ameqpsol() != i3) {
                                        voiceRoomItemBean4.irdyhqob(i3);
                                        roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                    }
                                }
                            } else {
                                if (rmykpgbtVar2.cmnpsoju()) {
                                    i5 = R.mipmap.icon_func_gift_effect_true;
                                } else {
                                    i5 = R.mipmap.icon_func_gift_effect_false;
                                }
                                if (voiceRoomItemBean4.ameqpsol() != i5) {
                                    voiceRoomItemBean4.irdyhqob(i5);
                                    roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                } else {
                                    if (voiceRoomItemBean4 != null) {
                                        voiceRoomEnumIvramyku2 = voiceRoomItemBean4.ivramyku();
                                    } else {
                                        voiceRoomEnumIvramyku2 = null;
                                    }
                                    if (voiceRoomEnumIvramyku2 != VoiceRoomFactory.VoiceRoomEnum.adhwqgfj) {
                                        if (rmykpgbtVar2.ameqpsol()) {
                                            i4 = R.mipmap.icon_func_car_effect_true;
                                        } else {
                                            i4 = R.mipmap.icon_func_car_effect_false;
                                        }
                                        if (voiceRoomItemBean4.ameqpsol() != i4) {
                                            voiceRoomItemBean4.irdyhqob(i4);
                                            roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                        } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                            if (rmykpgbtVar2.vmkneqpo()) {
                                                i3 = R.mipmap.icon_func_gift_send_true;
                                            } else {
                                                i3 = R.mipmap.icon_func_gift_send_false;
                                            }
                                            if (voiceRoomItemBean4.ameqpsol() != i3) {
                                                voiceRoomItemBean4.irdyhqob(i3);
                                                roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                            }
                                        }
                                    } else if ((voiceRoomItemBean4 != null ? voiceRoomItemBean4.ivramyku() : null) != VoiceRoomFactory.VoiceRoomEnum.vrmdykex) {
                                        if (rmykpgbtVar2.vmkneqpo()) {
                                            i3 = R.mipmap.icon_func_gift_send_true;
                                        } else {
                                            i3 = R.mipmap.icon_func_gift_send_false;
                                        }
                                        if (voiceRoomItemBean4.ameqpsol() != i3) {
                                            voiceRoomItemBean4.irdyhqob(i3);
                                            roomInfoV2Dialog.vcdkgjlt().notifyItemChanged(i6);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i6 = i7;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void dkqsgfxu(FragmentManager fragmentManager) {
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) mdkepoxu().adhwqgfj.rayksgxt();
        if (voiceRoomInfoBean != null) {
            String strVmnepjlt = voiceRoomInfoBean.vmnepjlt();
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/voice_room_password").withString("roomId", strVmnepjlt).withString("type", "SET").navigation();
            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            ((DialogFragment) objNavigation).show(fragmentManager, new PropertyReference1Impl() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$showPassword$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.rmdnweqx
                public final Object get(Object obj) {
                    return obj.getClass();
                }
            }.toString());
        }
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_info_v2, (ViewGroup) null, false);
        int i = R.id.bv_voice_room_gift;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_voice_room_gift, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.iv_room_info_cover;
            RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_room_info_cover, constraintLayoutInflate);
            if (roundImageViewIcdkqoxt != null) {
                i = R.id.iv_voice_room_report;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_report, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.rv_voice_room_others_list;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_others_list, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.tv_quick_memu;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_quick_memu, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_voice_room_info_follow;
                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_info_follow, constraintLayoutInflate);
                            if (imageViewIcdkqoxt2 != null) {
                                i = R.id.tv_voice_room_info_id;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_info_id, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_voice_room_info_nike;
                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_info_nike, constraintLayoutInflate);
                                    if (marqueeTextViewIcdkqoxt != null) {
                                        i = R.id.tv_voice_room_info_notice;
                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_info_notice, constraintLayoutInflate);
                                        if (textViewIcdkqoxt3 != null) {
                                            i = R.id.tv_voice_room_info_notice_tip;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_info_notice_tip, constraintLayoutInflate) != null) {
                                                return new vmdpfblx(constraintLayoutInflate, viewIcdkqoxt, roundImageViewIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt2, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt, textViewIcdkqoxt3);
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

    public final void iadhwegf(String str) {
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().cykhnqbl(str), new rmykpgbt<akwqpsfx<Object>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog$clearVoiceRoomCharm$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_clear_success);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, true, null, 54), ((BaseDialogFragment) this).mCompositeDisposable);
    }

    public final VoiceRoomViewModel mdkepoxu() {
        return (VoiceRoomViewModel) this.rayksgxt.getValue();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final com.voiceroom.ui.adapter.voiceRoomInfoV2.ivramyku vcdkgjlt() {
        return (com.voiceroom.ui.adapter.voiceRoomInfoV2.ivramyku) this.ivramyku.getValue();
    }

    public final void vknwsglu(FragmentManager fragmentManager) {
        super.show(fragmentManager, "RoomInfoV2Dialog");
    }
}