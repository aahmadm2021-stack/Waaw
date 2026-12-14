package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.MicModeWithGroupBean;
import com.net.retrofit.bean.RoomBackgroundItemBean;
import com.net.retrofit.bean.VoiceRoomCreateTag;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.bean.SeatsPreviewType;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseBackgroundAdapter;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseBackgroundTypeAdapter;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseMicListAdapter;
import com.voiceroom.ui.adapter.voiceRoomSet.VoiceRoomChooseMicTypeAdapter;
import com.voiceroom.ui.dialog.VoiceRoomSetNoticeDialog;
import com.voiceroom.ui.dialog.VoiceRoomSetTitleDialog;
import com.voiceroom.ui.dialog.voiceroom.VoiceRoomTipDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomRoomSetViewModel;
import com.voiceroom.widgets.RoomLabelChoosePopupWindow;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.icmypjxt;
import rcmqpgjt.irdhweju;
import rcmqpgjt.irmneolu;
import rcmqpgjt.rdyhnjxu;
import rykwsojt.cmkwpsfu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Self / Owner View, Audio / Voice Room (Mic Seats)
 * Self / Owner View Signals: isOwner
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomRoomSetActivity extends BaseActivity<cmkwpsfu> {
    public static final /* synthetic */ int myweqsfj = 0;
    public final ViewModelLazy cmdkheqj;
    public boolean irdyhqob;
    public String rmdnweqx;
    public com.example.common.utils.pictureSelector.ivramyku rmykpgbt;
    public icmypjxt vrdkhpbx;
    public String vrmdykex;
    public VoiceRoomCreateTag ihpsofjb = new VoiceRoomCreateTag((String) null, (String) null, 3, (kotlin.jvm.internal.rmykpgbt) null);
    public final VoiceRoomChooseMicListAdapter vryhnwqf = new VoiceRoomChooseMicListAdapter();
    public final VoiceRoomChooseMicTypeAdapter cdhnwfbx = new VoiceRoomChooseMicTypeAdapter();
    public final VoiceRoomChooseBackgroundTypeAdapter rachnptu = new VoiceRoomChooseBackgroundTypeAdapter();
    public final VoiceRoomChooseBackgroundAdapter ircmdwst = new VoiceRoomChooseBackgroundAdapter();
    public final int rcmdsgjl = 520;

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public VoiceRoomRoomSetActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.cmdkheqj = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomRoomSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$special$$inlined$viewModels$default$3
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

    public static final void dkqsgfxu(VoiceRoomRoomSetActivity voiceRoomRoomSetActivity, boolean z) {
        voiceRoomRoomSetActivity.getClass();
        int iVmkneqpo = com.example.common.utils.rayksgxt.vmkneqpo(z ? R.color.color_white : R.color.color_50white, voiceRoomRoomSetActivity);
        int iVmkneqpo2 = com.example.common.utils.rayksgxt.vmkneqpo(z ? R.color.color_50white : R.color.color_white, voiceRoomRoomSetActivity);
        voiceRoomRoomSetActivity.adynwesg().myweqsfj.setTextColor(iVmkneqpo);
        voiceRoomRoomSetActivity.adynwesg().icdkqoxt.setTextColor(iVmkneqpo2);
        voiceRoomRoomSetActivity.adynwesg().myweqsfj.setBackgroundResource(z ? R.drawable.bg_voiceroom_roomset_mode_item_select : R.drawable.voiceroom_room_mic_type_bg);
        voiceRoomRoomSetActivity.adynwesg().icdkqoxt.setBackgroundResource(z ? R.drawable.voiceroom_room_mic_type_bg : R.drawable.bg_voiceroom_roomset_mode_item_select);
        voiceRoomRoomSetActivity.adynwesg().vrmdykex.setImageResource(z ? R.mipmap.icon_voice_room_creat_checkout : R.mipmap.icon_voice_room_creat_checkout_nor);
        voiceRoomRoomSetActivity.adynwesg().irdyhqob.setImageResource(z ? R.mipmap.icon_voice_room_creat_checkout_nor : R.mipmap.icon_voice_room_creat_checkout);
        icmypjxt icmypjxtVar = voiceRoomRoomSetActivity.vrdkhpbx;
        if (icmypjxtVar != null) {
            icmypjxtVar.icdkqoxt(z ? "FREE" : "APPLY");
        }
        voiceRoomRoomSetActivity.vakesoft();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        vayhefxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends MicModeWithGroupBean>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initData$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:30:0x008d  */
            /* JADX WARN: Code duplicated, block: B:33:0x009f  */
            /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
            /* JADX WARN: Code duplicated, block: B:37:0x00af  */
            /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
            /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:45:0x00ec A[LOOP:3: B:38:0x00b7->B:45:0x00ec, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:60:0x00f4 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:61:0x00ee A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:62:0x00d1 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:63:0x00f2 A[SYNTHETIC] */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends MicModeWithGroupBean> list) {
                int i;
                int i2;
                Iterable iterableVmkneqpo;
                int i3;
                int i4;
                Object next;
                List<? extends MicModeWithGroupBean> micTopTypeList = list;
                int i5 = VoiceRoomRoomSetActivity.myweqsfj;
                VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                icmypjxt icmypjxtVar = (icmypjxt) voiceRoomRoomSetActivity.vayhefxu().ivramyku.rayksgxt();
                MicModeWithGroupBean.MicMode micMode = null;
                Object obj = null;
                String strVrmdykex = icmypjxtVar != null ? icmypjxtVar.vrmdykex() : null;
                String str = voiceRoomRoomSetActivity.rmdnweqx;
                VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = voiceRoomRoomSetActivity.vryhnwqf;
                VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = voiceRoomRoomSetActivity.cdhnwfbx;
                if (str != null) {
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(micTopTypeList, "micTopTypeList");
                    Iterator it = ((Iterable) micTopTypeList).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) next).cmnpsoju(), voiceRoomRoomSetActivity.rmdnweqx));
                    MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) next;
                    if (micModeWithGroupBean != null) {
                        micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        Iterable iterableVmkneqpo2 = micModeWithGroupBean.vmkneqpo();
                        if (iterableVmkneqpo2 != null) {
                            for (Object obj2 : iterableVmkneqpo2) {
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj2).vmkneqpo(), strVrmdykex)) {
                                    obj = obj2;
                                    break;
                                }
                            }
                            micMode = (MicModeWithGroupBean.MicMode) obj;
                        }
                        if (micMode != null) {
                            micMode.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.vmnepjlt(micTopTypeList);
                        voiceRoomChooseMicListAdapter.vmnepjlt(micModeWithGroupBean.vmkneqpo());
                    } else {
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(micTopTypeList, "micTopTypeList");
                        i = 0;
                        loop2: for (Object obj3 : (Iterable) micTopTypeList) {
                            i2 = i + 1;
                            if (i >= 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            iterableVmkneqpo = ((MicModeWithGroupBean) obj3).vmkneqpo();
                            if (iterableVmkneqpo != null) {
                                i3 = 0;
                                for (Object obj4 : iterableVmkneqpo) {
                                    i4 = i3 + 1;
                                    if (i3 >= 0) {
                                        kotlin.collections.rachnptu.irdyhqob();
                                        throw null;
                                    }
                                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj4).vmkneqpo(), strVrmdykex)) {
                                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) micTopTypeList.get(i);
                                        Boolean bool = Boolean.TRUE;
                                        micModeWithGroupBean2.ivramyku(bool);
                                        ((MicModeWithGroupBean.MicMode) iterableVmkneqpo.get(i3)).ikhwpfjl(bool);
                                        voiceRoomChooseMicTypeAdapter.vmnepjlt(micTopTypeList);
                                        voiceRoomChooseMicListAdapter.vmnepjlt(iterableVmkneqpo);
                                        break loop2;
                                    }
                                    i3 = i4;
                                }
                            }
                            i = i2;
                        }
                    }
                } else {
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(micTopTypeList, "micTopTypeList");
                    i = 0;
                    loop2: while (r0.hasNext()) {
                        i2 = i + 1;
                        if (i >= 0) {
                            kotlin.collections.rachnptu.irdyhqob();
                            throw null;
                        }
                        iterableVmkneqpo = ((MicModeWithGroupBean) obj3).vmkneqpo();
                        if (iterableVmkneqpo != null) {
                            i3 = 0;
                            while (r9.hasNext()) {
                                i4 = i3 + 1;
                                if (i3 >= 0) {
                                    kotlin.collections.rachnptu.irdyhqob();
                                    throw null;
                                }
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj4).vmkneqpo(), strVrmdykex)) {
                                    MicModeWithGroupBean micModeWithGroupBean3 = (MicModeWithGroupBean) micTopTypeList.get(i);
                                    Boolean bool2 = Boolean.TRUE;
                                    micModeWithGroupBean3.ivramyku(bool2);
                                    ((MicModeWithGroupBean.MicMode) iterableVmkneqpo.get(i3)).ikhwpfjl(bool2);
                                    voiceRoomChooseMicTypeAdapter.vmnepjlt(micTopTypeList);
                                    voiceRoomChooseMicListAdapter.vmnepjlt(iterableVmkneqpo);
                                    break loop2;
                                }
                                i3 = i4;
                            }
                        }
                        i = i2;
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().rmykpgbt.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rdyhnjxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rdyhnjxu rdyhnjxuVar) {
                rdyhnjxu rdyhnjxuVar2 = rdyhnjxuVar;
                if (rdyhnjxuVar2 != null) {
                    String strVmkneqpo = rdyhnjxuVar2.vmkneqpo();
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVmkneqpo, "YES")) {
                        new VoiceRoomTipDialog().show(this.rayksgxt.getSupportFragmentManager(), "VoiceRoomTipDialog");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends irdhweju.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends irdhweju.vmkneqpo> list) {
                Object next;
                List<? extends irdhweju.vmkneqpo> list2 = list;
                if (list2 != null) {
                    VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                    voiceRoomRoomSetActivity.rachnptu.vmnepjlt(list2);
                    Iterator it = ((Iterable) list2).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((irdhweju.vmkneqpo) next).ivramyku(), Boolean.TRUE));
                    irdhweju.vmkneqpo vmkneqpoVar = (irdhweju.vmkneqpo) next;
                    if (vmkneqpoVar == null) {
                        vmkneqpoVar = (irdhweju.vmkneqpo) kotlin.collections.neqsfblt.rmkwqpsb(list2);
                    }
                    voiceRoomRoomSetActivity.ircmdwst.vmnepjlt(vmkneqpoVar != null ? vmkneqpoVar.ameqpsol() : null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                if (it.booleanValue()) {
                    this.rayksgxt.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<icmypjxt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(icmypjxt icmypjxtVar) {
                String strCmnpsoju;
                String strCmdkheqj;
                icmypjxt icmypjxtVar2 = icmypjxtVar;
                icmypjxt icmypjxtVarVmkneqpo = icmypjxtVar2 != null ? icmypjxt.vmkneqpo(icmypjxtVar2) : null;
                VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                voiceRoomRoomSetActivity.vrdkhpbx = icmypjxtVarVmkneqpo;
                voiceRoomRoomSetActivity.vayhefxu().vrmdykex();
                VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = voiceRoomRoomSetActivity.vayhefxu();
                String str = voiceRoomRoomSetActivity.vrmdykex;
                if (str == null) {
                    kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
                    throw null;
                }
                voiceRoomRoomSetViewModelVayhefxu.ikhwpfjl(str);
                int length = 0;
                if (voiceRoomRoomSetActivity.rmykpgbt == null) {
                    com.example.common.utils.myweqsfj.rmdnweqx(voiceRoomRoomSetActivity.adynwesg().ikhwpfjl, StringExtKt.vrmdykex(icmypjxtVar2 != null ? icmypjxtVar2.rayksgxt() : null));
                    Group group = voiceRoomRoomSetActivity.adynwesg().adhwqgfj;
                    String strRayksgxt = icmypjxtVar2 != null ? icmypjxtVar2.rayksgxt() : null;
                    hnqsgjbt.adhwqgfj(group, !(strRayksgxt == null || strRayksgxt.length() == 0));
                }
                VoiceRoomRoomSetActivity.dkqsgfxu(voiceRoomRoomSetActivity, icmypjxtVar2 != null && icmypjxtVar2.ihpsofjb());
                VoiceRoomCreateTag voiceRoomCreateTag = voiceRoomRoomSetActivity.ihpsofjb;
                if (voiceRoomCreateTag != null) {
                    voiceRoomCreateTag.cmnpsoju(icmypjxtVar2 != null ? icmypjxtVar2.rmdnweqx() : null);
                }
                voiceRoomRoomSetActivity.adynwesg().ivramyku.setText(icmypjxtVar2 != null ? icmypjxtVar2.cmdkheqj() : null);
                voiceRoomRoomSetActivity.adynwesg().vrdkhpbx.setText(((icmypjxtVar2 == null || (strCmdkheqj = icmypjxtVar2.cmdkheqj()) == null) ? 0 : strCmdkheqj.length()) + "/30");
                voiceRoomRoomSetActivity.adynwesg().rcmdsgjl.setText(icmypjxtVar2 != null ? icmypjxtVar2.cmnpsoju() : null);
                cmkwpsfu cmkwpsfuVarAdynwesg = voiceRoomRoomSetActivity.adynwesg();
                if (icmypjxtVar2 != null && (strCmnpsoju = icmypjxtVar2.cmnpsoju()) != null) {
                    length = strCmnpsoju.length();
                }
                cmkwpsfuVarAdynwesg.rmkwqpsb.setText(length + "/200");
                voiceRoomRoomSetActivity.vakesoft();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().rmdnweqx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initData$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                this.rayksgxt.adynwesg().ircmdwst.setText(str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().adhwqgfj();
    }

    public final String ircdkpjt() {
        Object next;
        String strVmkneqpo;
        Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) this.vryhnwqf).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseMicListAdapter.data");
        Iterator it = iterable.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) next).adhwqgfj(), Boolean.TRUE));
        MicModeWithGroupBean.MicMode micMode = (MicModeWithGroupBean.MicMode) next;
        return (micMode == null || (strVmkneqpo = micMode.vmkneqpo()) == null) ? "" : strVmkneqpo;
    }

    public final String irmysgfb(com.example.common.utils.pictureSelector.ivramyku ivramykuVar) {
        String str;
        if (ivramykuVar == null || !ivramykuVar.cdhnwfbx) {
            return (ivramykuVar == null || (str = ivramykuVar.cmnpsoju) == null) ? "" : str;
        }
        return kotlin.text.rachnptu.rmdnweqx(ivramykuVar.ikhwpfjl, "image/gif", true) ? ivramykuVar.cmnpsoju : ivramykuVar.rayksgxt;
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        super/*androidx.fragment.app.FragmentActivity*/.onActivityResult(i, i2, intent);
        if (i == this.rcmdsgjl && i2 == -1) {
            Serializable serializableExtra = intent != null ? intent.getSerializableExtra("selectTag") : null;
            VoiceRoomCreateTag voiceRoomCreateTag = serializableExtra instanceof VoiceRoomCreateTag ? (VoiceRoomCreateTag) serializableExtra : null;
            if (voiceRoomCreateTag == null) {
                return;
            }
            this.ihpsofjb = voiceRoomCreateTag;
            cmkwpsfu cmkwpsfuVarAdynwesg = adynwesg();
            VoiceRoomCreateTag voiceRoomCreateTag2 = this.ihpsofjb;
            cmkwpsfuVarAdynwesg.ircmdwst.setText(voiceRoomCreateTag2 != null ? voiceRoomCreateTag2.vmkneqpo() : null);
            vakesoft();
            VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = vayhefxu();
            String str = this.vrmdykex;
            if (str == null) {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
                throw null;
            }
            voiceRoomRoomSetViewModelVayhefxu.irdyhqob(str);
            vayhefxu().cmdkheqj();
        }
    }

    public final void onStart() {
        super.onStart();
        VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = vayhefxu();
        String str = this.vrmdykex;
        if (str == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
            throw null;
        }
        voiceRoomRoomSetViewModelVayhefxu.irdyhqob(str);
        vayhefxu().cmdkheqj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_room_set, (ViewGroup) null, false);
        int i = R.id.bg_mask;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_mask, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.cl_func_set_admin;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_func_set_admin, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.cl_func_set_black;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_func_set_black, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.edit_debut_voice_room_title;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edit_debut_voice_room_title, constraintLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.group_replace;
                        Group groupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.group_replace, constraintLayoutInflate);
                        if (groupIcdkqoxt != null) {
                            i = R.id.ib_debut_picture_add;
                            RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_debut_picture_add, constraintLayoutInflate);
                            if (roundImageViewIcdkqoxt != null) {
                                i = R.id.iv_back;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate) != null) {
                                    i = R.id.iv_free_select_status;
                                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_free_select_status, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt != null) {
                                        i = R.id.iv_replace;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_replace, constraintLayoutInflate) != null) {
                                            i = R.id.iv_wait_select_status;
                                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_wait_select_status, constraintLayoutInflate);
                                            if (imageViewIcdkqoxt2 != null) {
                                                i = R.id.rv_room_background_list;
                                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_background_list, constraintLayoutInflate);
                                                if (recyclerViewIcdkqoxt != null) {
                                                    i = R.id.rv_room_background_type;
                                                    RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_background_type, constraintLayoutInflate);
                                                    if (recyclerViewIcdkqoxt2 != null) {
                                                        i = R.id.rv_room_mic_type;
                                                        RecyclerView recyclerViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_mic_type, constraintLayoutInflate);
                                                        if (recyclerViewIcdkqoxt3 != null) {
                                                            i = R.id.rv_room_mic_type_list;
                                                            RecyclerView recyclerViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_room_mic_type_list, constraintLayoutInflate);
                                                            if (recyclerViewIcdkqoxt4 != null) {
                                                                i = R.id.tv_debut_voice_room_title_number;
                                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_debut_voice_room_title_number, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt4 != null) {
                                                                    i = R.id.tv_other_setting;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_other_setting, constraintLayoutInflate) != null) {
                                                                        i = R.id.tv_replace;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_replace, constraintLayoutInflate) != null) {
                                                                            i = R.id.tv_room_background;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_background, constraintLayoutInflate) != null) {
                                                                                i = R.id.tv_room_mic_type;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_mic_type, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_room_name;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_name, constraintLayoutInflate) != null) {
                                                                                        i = R.id.tv_room_name_icon;
                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_name_icon, constraintLayoutInflate) != null) {
                                                                                            i = R.id.v_input_notice_content;
                                                                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_input_notice_content, constraintLayoutInflate);
                                                                                            if (viewIcdkqoxt2 != null) {
                                                                                                i = R.id.v_input_room_name;
                                                                                                View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_input_room_name, constraintLayoutInflate);
                                                                                                if (viewIcdkqoxt3 != null) {
                                                                                                    i = R.id.vertical_line;
                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vertical_line, constraintLayoutInflate) != null) {
                                                                                                        i = R.id.voice_room_btn_room_set_confirm;
                                                                                                        TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_room_set_confirm, constraintLayoutInflate);
                                                                                                        if (textViewIcdkqoxt5 != null) {
                                                                                                            i = R.id.voice_room_btn_room_set_label;
                                                                                                            TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_btn_room_set_label, constraintLayoutInflate);
                                                                                                            if (textViewIcdkqoxt6 != null) {
                                                                                                                i = R.id.voice_room_edit_room_set_content;
                                                                                                                TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_edit_room_set_content, constraintLayoutInflate);
                                                                                                                if (textViewIcdkqoxt7 != null) {
                                                                                                                    i = R.id.voice_room_rbtn_room_set_model_free;
                                                                                                                    TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rbtn_room_set_model_free, constraintLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt8 != null) {
                                                                                                                        i = R.id.voice_room_rbtn_room_set_model_wait;
                                                                                                                        TextView textViewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_rbtn_room_set_model_wait, constraintLayoutInflate);
                                                                                                                        if (textViewIcdkqoxt9 != null) {
                                                                                                                            i = R.id.voice_room_tv_room_set_content;
                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_set_content, constraintLayoutInflate) != null) {
                                                                                                                                i = R.id.voice_room_tv_room_set_content_count;
                                                                                                                                TextView textViewIcdkqoxt10 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_set_content_count, constraintLayoutInflate);
                                                                                                                                if (textViewIcdkqoxt10 != null) {
                                                                                                                                    i = R.id.voice_room_tv_room_set_tip_label;
                                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_set_tip_label, constraintLayoutInflate) != null) {
                                                                                                                                        i = R.id.voice_room_tv_room_set_tip_model;
                                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_set_tip_model, constraintLayoutInflate) != null) {
                                                                                                                                            return new cmkwpsfu(constraintLayoutInflate, viewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, groupIcdkqoxt, roundImageViewIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, recyclerViewIcdkqoxt3, recyclerViewIcdkqoxt4, textViewIcdkqoxt4, viewIcdkqoxt2, viewIcdkqoxt3, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, textViewIcdkqoxt8, textViewIcdkqoxt9, textViewIcdkqoxt10);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        String stringExtra = getIntent().getStringExtra("roomId");
        if (stringExtra == null) {
            finish();
            return;
        }
        this.vrmdykex = stringExtra;
        this.irdyhqob = getIntent().getBooleanExtra("isOwner", false);
        this.rmdnweqx = getIntent().getStringExtra("selectType");
        cmkwpsfu cmkwpsfuVarAdynwesg = adynwesg();
        cmkwpsfuVarAdynwesg.rmykpgbt.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().rmykpgbt.setAdapter(this.cdhnwfbx);
        cmkwpsfu cmkwpsfuVarAdynwesg2 = adynwesg();
        cmkwpsfuVarAdynwesg2.ihpsofjb.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().ihpsofjb.setAdapter(this.vryhnwqf);
        cmkwpsfu cmkwpsfuVarAdynwesg3 = adynwesg();
        cmkwpsfuVarAdynwesg3.rmdnweqx.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().rmdnweqx.setAdapter(this.rachnptu);
        cmkwpsfu cmkwpsfuVarAdynwesg4 = adynwesg();
        cmkwpsfuVarAdynwesg4.cmdkheqj.setLayoutManager(new LinearLayoutManager(this, 0, false));
        adynwesg().cmdkheqj.setAdapter(this.ircmdwst);
        hnqsgjbt.adhwqgfj(adynwesg().ameqpsol, this.irdyhqob);
        VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = vayhefxu();
        String str = this.vrmdykex;
        if (str != null) {
            voiceRoomRoomSetViewModelVayhefxu.rmdnweqx(str);
        } else {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
            throw null;
        }
    }

    public final void vakesoft() {
        String strCmnpsoju;
        String strVrmdykex;
        cmkwpsfu cmkwpsfuVarAdynwesg = adynwesg();
        boolean z = false;
        if (this.rmykpgbt == null) {
            icmypjxt icmypjxtVar = this.vrdkhpbx;
            Boolean boolValueOf = icmypjxtVar != null ? Boolean.valueOf(icmypjxtVar.ihpsofjb()) : null;
            icmypjxt icmypjxtVar2 = (icmypjxt) vayhefxu().ivramyku.rayksgxt();
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(boolValueOf, icmypjxtVar2 != null ? Boolean.valueOf(icmypjxtVar2.ihpsofjb()) : null)) {
                icmypjxt icmypjxtVar3 = this.vrdkhpbx;
                String strRmdnweqx = icmypjxtVar3 != null ? icmypjxtVar3.rmdnweqx() : null;
                VoiceRoomCreateTag voiceRoomCreateTag = this.ihpsofjb;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strRmdnweqx, voiceRoomCreateTag != null ? voiceRoomCreateTag.getId() : null)) {
                    icmypjxt icmypjxtVar4 = this.vrdkhpbx;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(icmypjxtVar4 != null ? icmypjxtVar4.cmdkheqj() : null, adynwesg().ivramyku.getText().toString())) {
                        icmypjxt icmypjxtVar5 = this.vrdkhpbx;
                        String str = "";
                        if (icmypjxtVar5 == null || (strCmnpsoju = icmypjxtVar5.cmnpsoju()) == null) {
                            strCmnpsoju = "";
                        }
                        if (strCmnpsoju.equals(adynwesg().rcmdsgjl.getText().toString())) {
                            icmypjxt icmypjxtVar6 = this.vrdkhpbx;
                            if (icmypjxtVar6 != null && (strVrmdykex = icmypjxtVar6.vrmdykex()) != null) {
                                str = strVrmdykex;
                            }
                            icmypjxt icmypjxtVar7 = (icmypjxt) vayhefxu().ivramyku.rayksgxt();
                            if (str.equals(icmypjxtVar7 != null ? icmypjxtVar7.vrmdykex() : null)) {
                                icmypjxt icmypjxtVar8 = (icmypjxt) vayhefxu().ivramyku.rayksgxt();
                                String strAmeqpsol = icmypjxtVar8 != null ? icmypjxtVar8.ameqpsol() : null;
                                icmypjxt icmypjxtVar9 = this.vrdkhpbx;
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strAmeqpsol, icmypjxtVar9 != null ? icmypjxtVar9.ameqpsol() : null)) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        cmkwpsfuVarAdynwesg.rachnptu.setEnabled(!z);
    }

    public final VoiceRoomRoomSetViewModel vayhefxu() {
        return (VoiceRoomRoomSetViewModel) this.cmdkheqj.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                String string = voiceRoomRoomSetActivity.adynwesg().ivramyku.getText().toString();
                VoiceRoomSetTitleDialog voiceRoomSetTitleDialog = new VoiceRoomSetTitleDialog();
                FragmentManager supportFragmentManager = voiceRoomRoomSetActivity.getSupportFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                voiceRoomSetTitleDialog.mdkepoxu(supportFragmentManager, string, new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$1.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(String str) {
                        String it2 = str;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        VoiceRoomRoomSetActivity voiceRoomRoomSetActivity2 = voiceRoomRoomSetActivity;
                        voiceRoomRoomSetActivity2.adynwesg().ivramyku.setText(it2);
                        voiceRoomRoomSetActivity2.vakesoft();
                        voiceRoomRoomSetActivity2.adynwesg().vrdkhpbx.setText(it2.length() + "/30");
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rcmdsgjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                String string = voiceRoomRoomSetActivity.adynwesg().rcmdsgjl.getText().toString();
                VoiceRoomSetNoticeDialog voiceRoomSetNoticeDialog = new VoiceRoomSetNoticeDialog();
                FragmentManager supportFragmentManager = voiceRoomRoomSetActivity.getSupportFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                voiceRoomSetNoticeDialog.iadhwegf(supportFragmentManager, string, new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$2.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(String str) {
                        String it2 = str;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        VoiceRoomRoomSetActivity voiceRoomRoomSetActivity2 = voiceRoomRoomSetActivity;
                        voiceRoomRoomSetActivity2.adynwesg().rcmdsgjl.setText(it2);
                        voiceRoomRoomSetActivity2.vakesoft();
                        voiceRoomRoomSetActivity2.adynwesg().rmkwqpsb.setText(it2.length() + "/200");
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rachnptu, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                Object obj;
                Object next;
                icmypjxt icmypjxtVar;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                if (voiceRoomRoomSetActivity.vrdkhpbx != null) {
                    Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomRoomSetActivity.vryhnwqf).neqsfblt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "voiceRoomChooseMicListAdapter.data");
                    Iterator it2 = iterable.iterator();
                    do {
                        obj = null;
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) next).adhwqgfj(), Boolean.TRUE));
                    MicModeWithGroupBean.MicMode micMode = (MicModeWithGroupBean.MicMode) next;
                    String strVmkneqpo = micMode != null ? micMode.vmkneqpo() : null;
                    if (strVmkneqpo != null && (icmypjxtVar = voiceRoomRoomSetActivity.vrdkhpbx) != null) {
                        icmypjxtVar.myweqsfj(strVmkneqpo);
                    }
                    icmypjxt icmypjxtVar2 = voiceRoomRoomSetActivity.vrdkhpbx;
                    if (icmypjxtVar2 != null) {
                        VoiceRoomCreateTag voiceRoomCreateTag = voiceRoomRoomSetActivity.ihpsofjb;
                        icmypjxtVar2.ivhgbltu(voiceRoomCreateTag != null ? voiceRoomCreateTag.getId() : null);
                    }
                    icmypjxt icmypjxtVar3 = voiceRoomRoomSetActivity.vrdkhpbx;
                    if (icmypjxtVar3 != null) {
                        icmypjxtVar3.rmkwqpsb(voiceRoomRoomSetActivity.adynwesg().ivramyku.getText().toString());
                    }
                    icmypjxt icmypjxtVar4 = voiceRoomRoomSetActivity.vrdkhpbx;
                    if (icmypjxtVar4 != null) {
                        icmypjxtVar4.vrdkhpbx(voiceRoomRoomSetActivity.adynwesg().rcmdsgjl.getText().toString());
                    }
                    Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomRoomSetActivity.ircmdwst).neqsfblt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseBackgroundAdapter.data");
                    for (Object obj2 : iterable2) {
                        RoomBackgroundItemBean roomBackgroundItemBean = (RoomBackgroundItemBean) obj2;
                        if (roomBackgroundItemBean != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean.ikhwpfjl(), Boolean.TRUE) : false) {
                            obj = obj2;
                            break;
                        }
                    }
                    RoomBackgroundItemBean roomBackgroundItemBean2 = (RoomBackgroundItemBean) obj;
                    if (roomBackgroundItemBean2 != null) {
                        icmypjxt icmypjxtVar5 = voiceRoomRoomSetActivity.vrdkhpbx;
                        if (icmypjxtVar5 != null) {
                            icmypjxtVar5.vryhnwqf(roomBackgroundItemBean2.getId());
                        }
                        icmypjxt icmypjxtVar6 = voiceRoomRoomSetActivity.vrdkhpbx;
                        if (icmypjxtVar6 != null) {
                            icmypjxtVar6.rcmdsgjl(roomBackgroundItemBean2.ameqpsol());
                        }
                    }
                    if (voiceRoomRoomSetActivity.rmykpgbt != null) {
                        VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = voiceRoomRoomSetActivity.vayhefxu();
                        com.example.common.utils.pictureSelector.ivramyku ivramykuVar = voiceRoomRoomSetActivity.rmykpgbt;
                        kotlin.jvm.internal.cdhnwfbx.ameqpsol(ivramykuVar);
                        voiceRoomRoomSetViewModelVayhefxu.ihpsofjb(voiceRoomRoomSetActivity, ivramykuVar, voiceRoomRoomSetActivity.vrdkhpbx);
                    } else {
                        voiceRoomRoomSetActivity.vayhefxu().ivramyku(voiceRoomRoomSetActivity.vrdkhpbx, voiceRoomRoomSetActivity);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ikhwpfjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomRoomSetActivity.myweqsfj;
                VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                voiceRoomRoomSetActivity.getClass();
                com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(voiceRoomRoomSetActivity, 1, true, 1, (ArrayList) null, false, false, 170.0f, 218.0f, 680, 872, new rwefjblt.ivramyku(voiceRoomRoomSetActivity, 10), 28864);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ircmdwst, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final VoiceRoomRoomSetActivity voiceRoomRoomSetActivity = this.rayksgxt;
                new RoomLabelChoosePopupWindow(voiceRoomRoomSetActivity, voiceRoomRoomSetActivity.adynwesg().ircmdwst).vmkneqpo(voiceRoomRoomSetActivity.vayhefxu().cmdkheqj, new irckwqgf.rmykpgbt<VoiceRoomCreateTag, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$5.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(VoiceRoomCreateTag voiceRoomCreateTag) {
                        VoiceRoomCreateTag it2 = voiceRoomCreateTag;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        VoiceRoomRoomSetActivity voiceRoomRoomSetActivity2 = voiceRoomRoomSetActivity;
                        voiceRoomRoomSetActivity2.ihpsofjb = it2;
                        cmkwpsfu cmkwpsfuVarAdynwesg = voiceRoomRoomSetActivity2.adynwesg();
                        VoiceRoomCreateTag voiceRoomCreateTag2 = voiceRoomRoomSetActivity2.ihpsofjb;
                        cmkwpsfuVarAdynwesg.ircmdwst.setText(voiceRoomCreateTag2 != null ? voiceRoomCreateTag2.vmkneqpo() : null);
                        voiceRoomRoomSetActivity2.vakesoft();
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$5.2
                    {
                        super(0);
                    }

                    @Override // irckwqgf.vmkneqpo
                    public final kotlin.cdhnwfbx invoke() {
                        VoiceRoomRoomSetActivity voiceRoomRoomSetActivity2 = voiceRoomRoomSetActivity;
                        voiceRoomRoomSetActivity2.adynwesg().ircmdwst.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, voiceRoomRoomSetActivity2.getDrawable(R.mipmap.icon_voice_room_label_show), (Drawable) null);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$5.3
                    {
                        super(0);
                    }

                    @Override // irckwqgf.vmkneqpo
                    public final kotlin.cdhnwfbx invoke() {
                        VoiceRoomRoomSetActivity voiceRoomRoomSetActivity2 = voiceRoomRoomSetActivity;
                        voiceRoomRoomSetActivity2.adynwesg().ircmdwst.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, voiceRoomRoomSetActivity2.getDrawable(R.mipmap.icon_voice_room_label_hide), (Drawable) null);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                String str = this.rayksgxt.vrmdykex;
                if (str != null) {
                    cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/black_list", "roomId", str);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
                throw null;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                String str = this.rayksgxt.vrmdykex;
                if (str != null) {
                    cmpsfbxt.vrmdykex.vrdkhpbx("/module_voiceroom/activity/admins_set", "roomId", str);
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("roomId");
                throw null;
            }
        });
        final int i = 0;
        ((com.chad.library.adapter.base.vmkneqpo) this.cdhnwfbx).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.rkepsjbu
            public final /* synthetic */ VoiceRoomRoomSetActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0058  */
            /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i2) {
                MicModeWithGroupBean.MicMode micMode;
                Boolean boolCmnpsoju;
                Iterable iterable;
                Object next;
                irdhweju.vmkneqpo vmkneqpoVar2;
                irdhweju.vmkneqpo vmkneqpoVar3;
                int i3;
                String strIrdyhqob;
                String strAmeqpsol;
                String strVmkneqpo = null;
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                strVmkneqpo = null;
                int i4 = 0;
                VoiceRoomRoomSetActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i5 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.cdhnwfbx;
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        int i6 = 0;
                        for (Object obj2 : iterable2) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i6 == i2) {
                                return;
                            } else {
                                i6 = i7;
                            }
                        }
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable3.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i2);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i2);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode2 = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        icmypjxt icmypjxtVar = this$0.vrdkhpbx;
                        if (icmypjxtVar != null) {
                            if (listVmkneqpo != null && (micMode = (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0)) != null) {
                                strVmkneqpo = micMode.vmkneqpo();
                            }
                            icmypjxtVar.myweqsfj(strVmkneqpo);
                        }
                        this$0.vryhnwqf.vmnepjlt(listVmkneqpo);
                        VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = this$0.vayhefxu();
                        voiceRoomRoomSetViewModelVayhefxu.rmykpgbt((List) voiceRoomRoomSetViewModelVayhefxu.adhwqgfj.rayksgxt());
                        this$0.vakesoft();
                        return;
                    case 1:
                        int i8 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.vryhnwqf;
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable4) {
                            int i9 = i4 + 1;
                            if (i4 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i4 == i2) {
                                return;
                            } else {
                                i4 = i9;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable5.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        icmypjxt icmypjxtVar2 = this$0.vrdkhpbx;
                        if (icmypjxtVar2 != null) {
                            MicModeWithGroupBean.MicMode micMode3 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i2);
                            icmypjxtVar2.myweqsfj(micMode3 != null ? micMode3.vmkneqpo() : null);
                        }
                        MicModeWithGroupBean.MicMode micMode4 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i2);
                        if (micMode4 != null) {
                            micMode4.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        this$0.vakesoft();
                        return;
                    case 2:
                        int i10 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.rachnptu;
                        irdhweju.vmkneqpo vmkneqpoVar4 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i2);
                        if (vmkneqpoVar4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar4.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar5 = SeatsPreviewType.cmdkheqj;
                            String strIrcdkpjt = this$0.ircdkpjt();
                            vmkneqpoVar5.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i11 = 0;
                        for (Object obj4 : iterable6) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((irdhweju.vmkneqpo) obj4).ivramyku(), Boolean.TRUE) && i11 == i2) {
                                return;
                            } else {
                                i11 = i12;
                            }
                        }
                        Iterable iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable7.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i2);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i2);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        if (listAmeqpsol != null) {
                            for (Object obj5 : (Iterable) listAmeqpsol) {
                                RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.irdyhqob()) != false) {
                                    obj = obj5;
                                    roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                }
                            }
                            roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                        }
                        if (roomBackgroundItemBean != null) {
                            roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                        }
                        this$0.ircmdwst.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i13 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.ircmdwst;
                        if (i2 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            String strIrcdkpjt2 = this$0.ircdkpjt();
                            SeatsPreviewType.cmdkheqj.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                            VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu2 = this$0.vayhefxu();
                            int size = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.size() - 1;
                            irmneolu irmneoluVar = voiceRoomRoomSetViewModelVayhefxu2.ihpsofjb;
                            if (irmneoluVar == null) {
                                voiceRoomRoomSetViewModelVayhefxu2.adhwqgfj();
                            } else {
                                if (irmneoluVar != null) {
                                    try {
                                        String strAmeqpsol2 = irmneoluVar.ameqpsol();
                                        if (strAmeqpsol2 != null) {
                                            i3 = Integer.parseInt(strAmeqpsol2);
                                        } else {
                                            i3 = 0;
                                        }
                                        break;
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    i3 = 0;
                                }
                                if (size < i3) {
                                    String strIrmysgfb = this$0.irmysgfb(this$0.rmykpgbt);
                                    String string = this$0.adynwesg().ivramyku.getText().toString();
                                    icmypjxt icmypjxtVar3 = this$0.vrdkhpbx;
                                    if (icmypjxtVar3 == null || (strIrdyhqob = icmypjxtVar3.irdyhqob()) == null) {
                                        strIrdyhqob = "APPLY";
                                    }
                                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrmysgfb).withString("roomName", string).withString("micMode", strIrcdkpjt2).withString("freeMicType", strIrdyhqob).navigation();
                                    return;
                                }
                            }
                            String string2 = this$0.getString(R.string.voiceroom_maximum_custom_backgrounds);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(R.string.voice…ximum_custom_backgrounds)");
                            try {
                                irmneolu irmneoluVar2 = this$0.vayhefxu().ihpsofjb;
                                if (irmneoluVar2 != null && (strAmeqpsol = irmneoluVar2.ameqpsol()) != null) {
                                    i4 = Integer.parseInt(strAmeqpsol);
                                }
                                break;
                            } catch (Throwable unused2) {
                            }
                            mdhnqpfx.ikhwpfjl.cmnpsoju(String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1)));
                            return;
                        }
                        Iterable iterable8 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable8, "voiceRoomChooseBackgroundAdapter.data");
                        int i14 = 0;
                        for (Object obj6 : iterable8) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            RoomBackgroundItemBean roomBackgroundItemBean4 = (RoomBackgroundItemBean) obj6;
                            if ((roomBackgroundItemBean4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean4.ikhwpfjl(), Boolean.TRUE) : false) && i14 == i2) {
                                return;
                            } else {
                                i14 = i15;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i2);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i2);
                            if ((roomBackgroundItemBean6 == null || roomBackgroundItemBean6.vrmdykex()) ? false : true) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable9 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable9, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable9) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i2);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        RoomBackgroundItemBean roomBackgroundItemBean9 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i2);
                        icmypjxt icmypjxtVar4 = this$0.vrdkhpbx;
                        if (icmypjxtVar4 != null) {
                            VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter2 = this$0.rachnptu;
                            if (voiceRoomChooseBackgroundTypeAdapter2 == null || (iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter2).neqsfblt) == null) {
                                boolCmnpsoju = Boolean.FALSE;
                            } else {
                                Iterator it5 = iterable.iterator();
                                do {
                                    if (it5.hasNext()) {
                                        next = it5.next();
                                        vmkneqpoVar3 = (irdhweju.vmkneqpo) next;
                                    } else {
                                        next = null;
                                    }
                                    vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                    if (vmkneqpoVar2 != null || (boolCmnpsoju = vmkneqpoVar2.cmnpsoju()) == null) {
                                        boolCmnpsoju = Boolean.FALSE;
                                    }
                                } while (!(vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.ivramyku(), Boolean.TRUE) : false));
                                vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                if (vmkneqpoVar2 != null) {
                                    boolCmnpsoju = Boolean.FALSE;
                                } else {
                                    boolCmnpsoju = Boolean.FALSE;
                                }
                            }
                            icmypjxtVar4.rachnptu(boolCmnpsoju);
                        }
                        icmypjxt icmypjxtVar5 = this$0.vrdkhpbx;
                        if (icmypjxtVar5 != null) {
                            icmypjxtVar5.vryhnwqf(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.getId() : null);
                        }
                        icmypjxt icmypjxtVar6 = this$0.vrdkhpbx;
                        if (icmypjxtVar6 != null) {
                            icmypjxtVar6.rcmdsgjl(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.ameqpsol() : null);
                        }
                        this$0.vakesoft();
                        return;
                }
            }
        };
        final int i2 = 1;
        ((com.chad.library.adapter.base.vmkneqpo) this.vryhnwqf).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.rkepsjbu
            public final /* synthetic */ VoiceRoomRoomSetActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0058  */
            /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i3) {
                MicModeWithGroupBean.MicMode micMode;
                Boolean boolCmnpsoju;
                Iterable iterable;
                Object next;
                irdhweju.vmkneqpo vmkneqpoVar2;
                irdhweju.vmkneqpo vmkneqpoVar3;
                int i4;
                String strIrdyhqob;
                String strAmeqpsol;
                String strVmkneqpo = null;
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                strVmkneqpo = null;
                int i5 = 0;
                VoiceRoomRoomSetActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i6 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.cdhnwfbx;
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        int i7 = 0;
                        for (Object obj2 : iterable2) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i7 == i3) {
                                return;
                            } else {
                                i7 = i8;
                            }
                        }
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable3.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i3);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i3);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode2 = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        icmypjxt icmypjxtVar = this$0.vrdkhpbx;
                        if (icmypjxtVar != null) {
                            if (listVmkneqpo != null && (micMode = (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0)) != null) {
                                strVmkneqpo = micMode.vmkneqpo();
                            }
                            icmypjxtVar.myweqsfj(strVmkneqpo);
                        }
                        this$0.vryhnwqf.vmnepjlt(listVmkneqpo);
                        VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = this$0.vayhefxu();
                        voiceRoomRoomSetViewModelVayhefxu.rmykpgbt((List) voiceRoomRoomSetViewModelVayhefxu.adhwqgfj.rayksgxt());
                        this$0.vakesoft();
                        return;
                    case 1:
                        int i9 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.vryhnwqf;
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable4) {
                            int i10 = i5 + 1;
                            if (i5 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i5 == i3) {
                                return;
                            } else {
                                i5 = i10;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable5.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        icmypjxt icmypjxtVar2 = this$0.vrdkhpbx;
                        if (icmypjxtVar2 != null) {
                            MicModeWithGroupBean.MicMode micMode3 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i3);
                            icmypjxtVar2.myweqsfj(micMode3 != null ? micMode3.vmkneqpo() : null);
                        }
                        MicModeWithGroupBean.MicMode micMode4 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i3);
                        if (micMode4 != null) {
                            micMode4.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        this$0.vakesoft();
                        return;
                    case 2:
                        int i11 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.rachnptu;
                        irdhweju.vmkneqpo vmkneqpoVar4 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i3);
                        if (vmkneqpoVar4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar4.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar5 = SeatsPreviewType.cmdkheqj;
                            String strIrcdkpjt = this$0.ircdkpjt();
                            vmkneqpoVar5.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i12 = 0;
                        for (Object obj4 : iterable6) {
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((irdhweju.vmkneqpo) obj4).ivramyku(), Boolean.TRUE) && i12 == i3) {
                                return;
                            } else {
                                i12 = i13;
                            }
                        }
                        Iterable iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable7.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i3);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i3);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        if (listAmeqpsol != null) {
                            for (Object obj5 : (Iterable) listAmeqpsol) {
                                RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.irdyhqob()) != false) {
                                    obj = obj5;
                                    roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                }
                            }
                            roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                        }
                        if (roomBackgroundItemBean != null) {
                            roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                        }
                        this$0.ircmdwst.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i14 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.ircmdwst;
                        if (i3 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            String strIrcdkpjt2 = this$0.ircdkpjt();
                            SeatsPreviewType.cmdkheqj.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                            VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu2 = this$0.vayhefxu();
                            int size = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.size() - 1;
                            irmneolu irmneoluVar = voiceRoomRoomSetViewModelVayhefxu2.ihpsofjb;
                            if (irmneoluVar == null) {
                                voiceRoomRoomSetViewModelVayhefxu2.adhwqgfj();
                            } else {
                                if (irmneoluVar != null) {
                                    try {
                                        String strAmeqpsol2 = irmneoluVar.ameqpsol();
                                        if (strAmeqpsol2 != null) {
                                            i4 = Integer.parseInt(strAmeqpsol2);
                                        } else {
                                            i4 = 0;
                                        }
                                        break;
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    i4 = 0;
                                }
                                if (size < i4) {
                                    String strIrmysgfb = this$0.irmysgfb(this$0.rmykpgbt);
                                    String string = this$0.adynwesg().ivramyku.getText().toString();
                                    icmypjxt icmypjxtVar3 = this$0.vrdkhpbx;
                                    if (icmypjxtVar3 == null || (strIrdyhqob = icmypjxtVar3.irdyhqob()) == null) {
                                        strIrdyhqob = "APPLY";
                                    }
                                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrmysgfb).withString("roomName", string).withString("micMode", strIrcdkpjt2).withString("freeMicType", strIrdyhqob).navigation();
                                    return;
                                }
                            }
                            String string2 = this$0.getString(R.string.voiceroom_maximum_custom_backgrounds);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(R.string.voice…ximum_custom_backgrounds)");
                            try {
                                irmneolu irmneoluVar2 = this$0.vayhefxu().ihpsofjb;
                                if (irmneoluVar2 != null && (strAmeqpsol = irmneoluVar2.ameqpsol()) != null) {
                                    i5 = Integer.parseInt(strAmeqpsol);
                                }
                                break;
                            } catch (Throwable unused2) {
                            }
                            mdhnqpfx.ikhwpfjl.cmnpsoju(String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i5)}, 1)));
                            return;
                        }
                        Iterable iterable8 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable8, "voiceRoomChooseBackgroundAdapter.data");
                        int i15 = 0;
                        for (Object obj6 : iterable8) {
                            int i16 = i15 + 1;
                            if (i15 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            RoomBackgroundItemBean roomBackgroundItemBean4 = (RoomBackgroundItemBean) obj6;
                            if ((roomBackgroundItemBean4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean4.ikhwpfjl(), Boolean.TRUE) : false) && i15 == i3) {
                                return;
                            } else {
                                i15 = i16;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i3);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i3);
                            if ((roomBackgroundItemBean6 == null || roomBackgroundItemBean6.vrmdykex()) ? false : true) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable9 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable9, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable9) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i3);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        RoomBackgroundItemBean roomBackgroundItemBean9 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i3);
                        icmypjxt icmypjxtVar4 = this$0.vrdkhpbx;
                        if (icmypjxtVar4 != null) {
                            VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter2 = this$0.rachnptu;
                            if (voiceRoomChooseBackgroundTypeAdapter2 == null || (iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter2).neqsfblt) == null) {
                                boolCmnpsoju = Boolean.FALSE;
                            } else {
                                Iterator it5 = iterable.iterator();
                                do {
                                    if (it5.hasNext()) {
                                        next = it5.next();
                                        vmkneqpoVar3 = (irdhweju.vmkneqpo) next;
                                    } else {
                                        next = null;
                                    }
                                    vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                    if (vmkneqpoVar2 != null || (boolCmnpsoju = vmkneqpoVar2.cmnpsoju()) == null) {
                                        boolCmnpsoju = Boolean.FALSE;
                                    }
                                } while (!(vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.ivramyku(), Boolean.TRUE) : false));
                                vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                if (vmkneqpoVar2 != null) {
                                    boolCmnpsoju = Boolean.FALSE;
                                } else {
                                    boolCmnpsoju = Boolean.FALSE;
                                }
                            }
                            icmypjxtVar4.rachnptu(boolCmnpsoju);
                        }
                        icmypjxt icmypjxtVar5 = this$0.vrdkhpbx;
                        if (icmypjxtVar5 != null) {
                            icmypjxtVar5.vryhnwqf(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.getId() : null);
                        }
                        icmypjxt icmypjxtVar6 = this$0.vrdkhpbx;
                        if (icmypjxtVar6 != null) {
                            icmypjxtVar6.rcmdsgjl(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.ameqpsol() : null);
                        }
                        this$0.vakesoft();
                        return;
                }
            }
        };
        final int i3 = 2;
        ((com.chad.library.adapter.base.vmkneqpo) this.rachnptu).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.rkepsjbu
            public final /* synthetic */ VoiceRoomRoomSetActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0058  */
            /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i4) {
                MicModeWithGroupBean.MicMode micMode;
                Boolean boolCmnpsoju;
                Iterable iterable;
                Object next;
                irdhweju.vmkneqpo vmkneqpoVar2;
                irdhweju.vmkneqpo vmkneqpoVar3;
                int i5;
                String strIrdyhqob;
                String strAmeqpsol;
                String strVmkneqpo = null;
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                strVmkneqpo = null;
                int i6 = 0;
                VoiceRoomRoomSetActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i7 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.cdhnwfbx;
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        int i8 = 0;
                        for (Object obj2 : iterable2) {
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i8 == i4) {
                                return;
                            } else {
                                i8 = i9;
                            }
                        }
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable3.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i4);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i4);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode2 = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        icmypjxt icmypjxtVar = this$0.vrdkhpbx;
                        if (icmypjxtVar != null) {
                            if (listVmkneqpo != null && (micMode = (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0)) != null) {
                                strVmkneqpo = micMode.vmkneqpo();
                            }
                            icmypjxtVar.myweqsfj(strVmkneqpo);
                        }
                        this$0.vryhnwqf.vmnepjlt(listVmkneqpo);
                        VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = this$0.vayhefxu();
                        voiceRoomRoomSetViewModelVayhefxu.rmykpgbt((List) voiceRoomRoomSetViewModelVayhefxu.adhwqgfj.rayksgxt());
                        this$0.vakesoft();
                        return;
                    case 1:
                        int i10 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.vryhnwqf;
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable4) {
                            int i11 = i6 + 1;
                            if (i6 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i6 == i4) {
                                return;
                            } else {
                                i6 = i11;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable5.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        icmypjxt icmypjxtVar2 = this$0.vrdkhpbx;
                        if (icmypjxtVar2 != null) {
                            MicModeWithGroupBean.MicMode micMode3 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i4);
                            icmypjxtVar2.myweqsfj(micMode3 != null ? micMode3.vmkneqpo() : null);
                        }
                        MicModeWithGroupBean.MicMode micMode4 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i4);
                        if (micMode4 != null) {
                            micMode4.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        this$0.vakesoft();
                        return;
                    case 2:
                        int i12 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.rachnptu;
                        irdhweju.vmkneqpo vmkneqpoVar4 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i4);
                        if (vmkneqpoVar4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar4.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar5 = SeatsPreviewType.cmdkheqj;
                            String strIrcdkpjt = this$0.ircdkpjt();
                            vmkneqpoVar5.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i13 = 0;
                        for (Object obj4 : iterable6) {
                            int i14 = i13 + 1;
                            if (i13 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((irdhweju.vmkneqpo) obj4).ivramyku(), Boolean.TRUE) && i13 == i4) {
                                return;
                            } else {
                                i13 = i14;
                            }
                        }
                        Iterable iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable7.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i4);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i4);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        if (listAmeqpsol != null) {
                            for (Object obj5 : (Iterable) listAmeqpsol) {
                                RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.irdyhqob()) != false) {
                                    obj = obj5;
                                    roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                }
                            }
                            roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                        }
                        if (roomBackgroundItemBean != null) {
                            roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                        }
                        this$0.ircmdwst.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i15 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.ircmdwst;
                        if (i4 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            String strIrcdkpjt2 = this$0.ircdkpjt();
                            SeatsPreviewType.cmdkheqj.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                            VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu2 = this$0.vayhefxu();
                            int size = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.size() - 1;
                            irmneolu irmneoluVar = voiceRoomRoomSetViewModelVayhefxu2.ihpsofjb;
                            if (irmneoluVar == null) {
                                voiceRoomRoomSetViewModelVayhefxu2.adhwqgfj();
                            } else {
                                if (irmneoluVar != null) {
                                    try {
                                        String strAmeqpsol2 = irmneoluVar.ameqpsol();
                                        if (strAmeqpsol2 != null) {
                                            i5 = Integer.parseInt(strAmeqpsol2);
                                        } else {
                                            i5 = 0;
                                        }
                                        break;
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    i5 = 0;
                                }
                                if (size < i5) {
                                    String strIrmysgfb = this$0.irmysgfb(this$0.rmykpgbt);
                                    String string = this$0.adynwesg().ivramyku.getText().toString();
                                    icmypjxt icmypjxtVar3 = this$0.vrdkhpbx;
                                    if (icmypjxtVar3 == null || (strIrdyhqob = icmypjxtVar3.irdyhqob()) == null) {
                                        strIrdyhqob = "APPLY";
                                    }
                                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrmysgfb).withString("roomName", string).withString("micMode", strIrcdkpjt2).withString("freeMicType", strIrdyhqob).navigation();
                                    return;
                                }
                            }
                            String string2 = this$0.getString(R.string.voiceroom_maximum_custom_backgrounds);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(R.string.voice…ximum_custom_backgrounds)");
                            try {
                                irmneolu irmneoluVar2 = this$0.vayhefxu().ihpsofjb;
                                if (irmneoluVar2 != null && (strAmeqpsol = irmneoluVar2.ameqpsol()) != null) {
                                    i6 = Integer.parseInt(strAmeqpsol);
                                }
                                break;
                            } catch (Throwable unused2) {
                            }
                            mdhnqpfx.ikhwpfjl.cmnpsoju(String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1)));
                            return;
                        }
                        Iterable iterable8 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable8, "voiceRoomChooseBackgroundAdapter.data");
                        int i16 = 0;
                        for (Object obj6 : iterable8) {
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            RoomBackgroundItemBean roomBackgroundItemBean4 = (RoomBackgroundItemBean) obj6;
                            if ((roomBackgroundItemBean4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean4.ikhwpfjl(), Boolean.TRUE) : false) && i16 == i4) {
                                return;
                            } else {
                                i16 = i17;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i4);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i4);
                            if ((roomBackgroundItemBean6 == null || roomBackgroundItemBean6.vrmdykex()) ? false : true) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable9 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable9, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable9) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i4);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        RoomBackgroundItemBean roomBackgroundItemBean9 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i4);
                        icmypjxt icmypjxtVar4 = this$0.vrdkhpbx;
                        if (icmypjxtVar4 != null) {
                            VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter2 = this$0.rachnptu;
                            if (voiceRoomChooseBackgroundTypeAdapter2 == null || (iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter2).neqsfblt) == null) {
                                boolCmnpsoju = Boolean.FALSE;
                            } else {
                                Iterator it5 = iterable.iterator();
                                do {
                                    if (it5.hasNext()) {
                                        next = it5.next();
                                        vmkneqpoVar3 = (irdhweju.vmkneqpo) next;
                                    } else {
                                        next = null;
                                    }
                                    vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                    if (vmkneqpoVar2 != null || (boolCmnpsoju = vmkneqpoVar2.cmnpsoju()) == null) {
                                        boolCmnpsoju = Boolean.FALSE;
                                    }
                                } while (!(vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.ivramyku(), Boolean.TRUE) : false));
                                vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                if (vmkneqpoVar2 != null) {
                                    boolCmnpsoju = Boolean.FALSE;
                                } else {
                                    boolCmnpsoju = Boolean.FALSE;
                                }
                            }
                            icmypjxtVar4.rachnptu(boolCmnpsoju);
                        }
                        icmypjxt icmypjxtVar5 = this$0.vrdkhpbx;
                        if (icmypjxtVar5 != null) {
                            icmypjxtVar5.vryhnwqf(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.getId() : null);
                        }
                        icmypjxt icmypjxtVar6 = this$0.vrdkhpbx;
                        if (icmypjxtVar6 != null) {
                            icmypjxtVar6.rcmdsgjl(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.ameqpsol() : null);
                        }
                        this$0.vakesoft();
                        return;
                }
            }
        };
        final int i4 = 3;
        ((com.chad.library.adapter.base.vmkneqpo) this.ircmdwst).irdyhqob = new com.chad.library.adapter.base.vmkneqpo.adhwqgfj(this) { // from class: com.voiceroom.ui.activity.rkepsjbu
            public final /* synthetic */ VoiceRoomRoomSetActivity ivramyku;

            {
                this.ivramyku = this;
            }

            /* JADX WARN: Code duplicated, block: B:19:0x0058  */
            /* JADX WARN: Code duplicated, block: B:93:0x01b8  */
            /* JADX WARN: Multi-variable type inference failed */
            public final void adhwqgfj(com.chad.library.adapter.base.vmkneqpo vmkneqpoVar, View view, int i5) {
                MicModeWithGroupBean.MicMode micMode;
                Boolean boolCmnpsoju;
                Iterable iterable;
                Object next;
                irdhweju.vmkneqpo vmkneqpoVar2;
                irdhweju.vmkneqpo vmkneqpoVar3;
                int i6;
                String strIrdyhqob;
                String strAmeqpsol;
                String strVmkneqpo = null;
                Object obj = null;
                RoomBackgroundItemBean roomBackgroundItemBean = null;
                strVmkneqpo = null;
                int i7 = 0;
                VoiceRoomRoomSetActivity this$0 = this.ivramyku;
                switch (i4) {
                    case 0:
                        int i8 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicTypeAdapter voiceRoomChooseMicTypeAdapter = this$0.cdhnwfbx;
                        Iterable iterable2 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable2, "voiceRoomChooseMicTypeAdapter.data");
                        int i9 = 0;
                        for (Object obj2 : iterable2) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean) obj2).rayksgxt(), Boolean.TRUE) && i9 == i5) {
                                return;
                            } else {
                                i9 = i10;
                            }
                        }
                        Iterable iterable3 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable3, "voiceRoomChooseMicTypeAdapter.data");
                        Iterator it = iterable3.iterator();
                        while (it.hasNext()) {
                            ((MicModeWithGroupBean) it.next()).ivramyku(Boolean.FALSE);
                        }
                        MicModeWithGroupBean micModeWithGroupBean = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i5);
                        if (micModeWithGroupBean != null) {
                            micModeWithGroupBean.ivramyku(Boolean.TRUE);
                        }
                        voiceRoomChooseMicTypeAdapter.notifyDataSetChanged();
                        MicModeWithGroupBean micModeWithGroupBean2 = (MicModeWithGroupBean) voiceRoomChooseMicTypeAdapter.getItem(i5);
                        List listVmkneqpo = micModeWithGroupBean2 != null ? micModeWithGroupBean2.vmkneqpo() : null;
                        if (listVmkneqpo != null) {
                            Iterator it2 = ((Iterable) listVmkneqpo).iterator();
                            while (it2.hasNext()) {
                                ((MicModeWithGroupBean.MicMode) it2.next()).ikhwpfjl(Boolean.FALSE);
                            }
                        }
                        MicModeWithGroupBean.MicMode micMode2 = listVmkneqpo != null ? (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0) : null;
                        if (micMode2 != null) {
                            micMode2.ikhwpfjl(Boolean.TRUE);
                        }
                        icmypjxt icmypjxtVar = this$0.vrdkhpbx;
                        if (icmypjxtVar != null) {
                            if (listVmkneqpo != null && (micMode = (MicModeWithGroupBean.MicMode) listVmkneqpo.get(0)) != null) {
                                strVmkneqpo = micMode.vmkneqpo();
                            }
                            icmypjxtVar.myweqsfj(strVmkneqpo);
                        }
                        this$0.vryhnwqf.vmnepjlt(listVmkneqpo);
                        VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu = this$0.vayhefxu();
                        voiceRoomRoomSetViewModelVayhefxu.rmykpgbt((List) voiceRoomRoomSetViewModelVayhefxu.adhwqgfj.rayksgxt());
                        this$0.vakesoft();
                        return;
                    case 1:
                        int i11 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseMicListAdapter voiceRoomChooseMicListAdapter = this$0.vryhnwqf;
                        Iterable iterable4 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable4, "voiceRoomChooseMicListAdapter.data");
                        for (Object obj3 : iterable4) {
                            int i12 = i7 + 1;
                            if (i7 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((MicModeWithGroupBean.MicMode) obj3).adhwqgfj(), Boolean.TRUE) && i7 == i5) {
                                return;
                            } else {
                                i7 = i12;
                            }
                        }
                        Iterable iterable5 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseMicListAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable5, "voiceRoomChooseMicListAdapter.data");
                        Iterator it3 = iterable5.iterator();
                        while (it3.hasNext()) {
                            ((MicModeWithGroupBean.MicMode) it3.next()).ikhwpfjl(Boolean.FALSE);
                        }
                        icmypjxt icmypjxtVar2 = this$0.vrdkhpbx;
                        if (icmypjxtVar2 != null) {
                            MicModeWithGroupBean.MicMode micMode3 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i5);
                            icmypjxtVar2.myweqsfj(micMode3 != null ? micMode3.vmkneqpo() : null);
                        }
                        MicModeWithGroupBean.MicMode micMode4 = (MicModeWithGroupBean.MicMode) voiceRoomChooseMicListAdapter.getItem(i5);
                        if (micMode4 != null) {
                            micMode4.ikhwpfjl(Boolean.TRUE);
                        }
                        voiceRoomChooseMicListAdapter.notifyDataSetChanged();
                        this$0.vakesoft();
                        return;
                    case 2:
                        int i13 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter = this$0.rachnptu;
                        irdhweju.vmkneqpo vmkneqpoVar4 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i5);
                        if (vmkneqpoVar4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar4.cmnpsoju(), Boolean.TRUE) : false) {
                            SeatsPreviewType.vmkneqpo vmkneqpoVar5 = SeatsPreviewType.cmdkheqj;
                            String strIrcdkpjt = this$0.ircdkpjt();
                            vmkneqpoVar5.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                        }
                        Iterable iterable6 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable6, "voiceRoomChooseBackgroundTypeAdapter.data");
                        int i14 = 0;
                        for (Object obj4 : iterable6) {
                            int i15 = i14 + 1;
                            if (i14 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((irdhweju.vmkneqpo) obj4).ivramyku(), Boolean.TRUE) && i14 == i5) {
                                return;
                            } else {
                                i14 = i15;
                            }
                        }
                        Iterable iterable7 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable7, "voiceRoomChooseBackgroundTypeAdapter.data");
                        Iterator it4 = iterable7.iterator();
                        while (it4.hasNext()) {
                            ((irdhweju.vmkneqpo) it4.next()).adhwqgfj(Boolean.FALSE);
                        }
                        irdhweju.vmkneqpo vmkneqpoVar6 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i5);
                        if (vmkneqpoVar6 != null) {
                            vmkneqpoVar6.adhwqgfj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundTypeAdapter.notifyDataSetChanged();
                        irdhweju.vmkneqpo vmkneqpoVar7 = (irdhweju.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter.getItem(i5);
                        List listAmeqpsol = vmkneqpoVar7 != null ? vmkneqpoVar7.ameqpsol() : null;
                        if (listAmeqpsol != null) {
                            for (RoomBackgroundItemBean roomBackgroundItemBean2 : (Iterable) listAmeqpsol) {
                                if (roomBackgroundItemBean2 != null) {
                                    roomBackgroundItemBean2.cmdkheqj(Boolean.FALSE);
                                }
                            }
                        }
                        if (listAmeqpsol != null) {
                            for (Object obj5 : (Iterable) listAmeqpsol) {
                                RoomBackgroundItemBean roomBackgroundItemBean3 = (RoomBackgroundItemBean) obj5;
                                if ((roomBackgroundItemBean3 != null && roomBackgroundItemBean3.irdyhqob()) != false) {
                                    obj = obj5;
                                    roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                                }
                            }
                            roomBackgroundItemBean = (RoomBackgroundItemBean) obj;
                        }
                        if (roomBackgroundItemBean != null) {
                            roomBackgroundItemBean.cmdkheqj(Boolean.TRUE);
                        }
                        this$0.ircmdwst.vmnepjlt(listAmeqpsol);
                        return;
                    default:
                        int i16 = VoiceRoomRoomSetActivity.myweqsfj;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        VoiceRoomChooseBackgroundAdapter voiceRoomChooseBackgroundAdapter = this$0.ircmdwst;
                        if (i5 == 0 && ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.get(0) == null) {
                            String strIrcdkpjt2 = this$0.ircdkpjt();
                            SeatsPreviewType.cmdkheqj.getClass();
                            if (SeatsPreviewType.vmkneqpo.vmkneqpo(strIrcdkpjt2) == null) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_the_mode_is_currently_not_supported));
                                return;
                            }
                            VoiceRoomRoomSetViewModel voiceRoomRoomSetViewModelVayhefxu2 = this$0.vayhefxu();
                            int size = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt.size() - 1;
                            irmneolu irmneoluVar = voiceRoomRoomSetViewModelVayhefxu2.ihpsofjb;
                            if (irmneoluVar == null) {
                                voiceRoomRoomSetViewModelVayhefxu2.adhwqgfj();
                            } else {
                                if (irmneoluVar != null) {
                                    try {
                                        String strAmeqpsol2 = irmneoluVar.ameqpsol();
                                        if (strAmeqpsol2 != null) {
                                            i6 = Integer.parseInt(strAmeqpsol2);
                                        } else {
                                            i6 = 0;
                                        }
                                        break;
                                    } catch (Throwable unused) {
                                    }
                                } else {
                                    i6 = 0;
                                }
                                if (size < i6) {
                                    String strIrmysgfb = this$0.irmysgfb(this$0.rmykpgbt);
                                    String string = this$0.adynwesg().ivramyku.getText().toString();
                                    icmypjxt icmypjxtVar3 = this$0.vrdkhpbx;
                                    if (icmypjxtVar3 == null || (strIrdyhqob = icmypjxtVar3.irdyhqob()) == null) {
                                        strIrdyhqob = "APPLY";
                                    }
                                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/room_set_background_upload").withString("roomCover", strIrmysgfb).withString("roomName", string).withString("micMode", strIrcdkpjt2).withString("freeMicType", strIrdyhqob).navigation();
                                    return;
                                }
                            }
                            String string2 = this$0.getString(R.string.voiceroom_maximum_custom_backgrounds);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(R.string.voice…ximum_custom_backgrounds)");
                            try {
                                irmneolu irmneoluVar2 = this$0.vayhefxu().ihpsofjb;
                                if (irmneoluVar2 != null && (strAmeqpsol = irmneoluVar2.ameqpsol()) != null) {
                                    i7 = Integer.parseInt(strAmeqpsol);
                                }
                                break;
                            } catch (Throwable unused2) {
                            }
                            mdhnqpfx.ikhwpfjl.cmnpsoju(String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i7)}, 1)));
                            return;
                        }
                        Iterable iterable8 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable8, "voiceRoomChooseBackgroundAdapter.data");
                        int i17 = 0;
                        for (Object obj6 : iterable8) {
                            int i18 = i17 + 1;
                            if (i17 < 0) {
                                kotlin.collections.rachnptu.irdyhqob();
                                throw null;
                            }
                            RoomBackgroundItemBean roomBackgroundItemBean4 = (RoomBackgroundItemBean) obj6;
                            if ((roomBackgroundItemBean4 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean4.ikhwpfjl(), Boolean.TRUE) : false) && i17 == i5) {
                                return;
                            } else {
                                i17 = i18;
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean5 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i5);
                        if (roomBackgroundItemBean5 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomBackgroundItemBean5.vmkneqpo(), Boolean.TRUE) : false) {
                            RoomBackgroundItemBean roomBackgroundItemBean6 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i5);
                            if ((roomBackgroundItemBean6 == null || roomBackgroundItemBean6.vrmdykex()) ? false : true) {
                                mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getString(R.string.voiceroom_not_yet_approved_for_review));
                                return;
                            }
                        }
                        Iterable<RoomBackgroundItemBean> iterable9 = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundAdapter).neqsfblt;
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable9, "voiceRoomChooseBackgroundAdapter.data");
                        for (RoomBackgroundItemBean roomBackgroundItemBean7 : iterable9) {
                            if (roomBackgroundItemBean7 != null) {
                                roomBackgroundItemBean7.cmdkheqj(Boolean.FALSE);
                            }
                        }
                        RoomBackgroundItemBean roomBackgroundItemBean8 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i5);
                        if (roomBackgroundItemBean8 != null) {
                            roomBackgroundItemBean8.cmdkheqj(Boolean.TRUE);
                        }
                        voiceRoomChooseBackgroundAdapter.notifyDataSetChanged();
                        RoomBackgroundItemBean roomBackgroundItemBean9 = (RoomBackgroundItemBean) voiceRoomChooseBackgroundAdapter.getItem(i5);
                        icmypjxt icmypjxtVar4 = this$0.vrdkhpbx;
                        if (icmypjxtVar4 != null) {
                            VoiceRoomChooseBackgroundTypeAdapter voiceRoomChooseBackgroundTypeAdapter2 = this$0.rachnptu;
                            if (voiceRoomChooseBackgroundTypeAdapter2 == null || (iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomChooseBackgroundTypeAdapter2).neqsfblt) == null) {
                                boolCmnpsoju = Boolean.FALSE;
                            } else {
                                Iterator it5 = iterable.iterator();
                                do {
                                    if (it5.hasNext()) {
                                        next = it5.next();
                                        vmkneqpoVar3 = (irdhweju.vmkneqpo) next;
                                    } else {
                                        next = null;
                                    }
                                    vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                    if (vmkneqpoVar2 != null || (boolCmnpsoju = vmkneqpoVar2.cmnpsoju()) == null) {
                                        boolCmnpsoju = Boolean.FALSE;
                                    }
                                } while (!(vmkneqpoVar3 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar3.ivramyku(), Boolean.TRUE) : false));
                                vmkneqpoVar2 = (irdhweju.vmkneqpo) next;
                                if (vmkneqpoVar2 != null) {
                                    boolCmnpsoju = Boolean.FALSE;
                                } else {
                                    boolCmnpsoju = Boolean.FALSE;
                                }
                            }
                            icmypjxtVar4.rachnptu(boolCmnpsoju);
                        }
                        icmypjxt icmypjxtVar5 = this$0.vrdkhpbx;
                        if (icmypjxtVar5 != null) {
                            icmypjxtVar5.vryhnwqf(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.getId() : null);
                        }
                        icmypjxt icmypjxtVar6 = this$0.vrdkhpbx;
                        if (icmypjxtVar6 != null) {
                            icmypjxtVar6.rcmdsgjl(roomBackgroundItemBean9 != null ? roomBackgroundItemBean9.ameqpsol() : null);
                        }
                        this$0.vakesoft();
                        return;
                }
            }
        };
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().myweqsfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$12
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomRoomSetActivity.dkqsgfxu(this.rayksgxt, true);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().icdkqoxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomRoomSetActivity$initListener$13
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomRoomSetActivity.dkqsgfxu(this.rayksgxt, false);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}