package com.voiceroom.ui.dialog.voiceroom;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.entity.SectionEntity;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.bean.RoomGame;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.VoiceRoomFuncV2Adapter;
import com.voiceroom.ui.viewmodel.VoiceRoomFuncViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.ihpsofjb;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import kotlinx.coroutines.flow.rachnptu;
import kotlinx.coroutines.vmnepjlt;
import rykwsojt.amkpfblt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomFuncV2Dialog extends BaseDialogFragment<amkpfblt> {
    public VoiceRoomFuncV2Adapter adhwqgfj;
    public com.example.common.basemvp.dialog.vrmdykex vrmdykex;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final cmnpsoju ivramyku = new cmnpsoju(this);
    public final ArrayList<FuncV2Section> ikhwpfjl = new ArrayList<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FuncType {
        public static final FuncType adhwqgfj;
        public static final FuncType cdhnwfbx;
        public static final FuncType cmdkheqj;
        public static final FuncType ihpsofjb;
        public static final FuncType ikhwpfjl;
        public static final FuncType ircmdwst;
        public static final FuncType irdyhqob;
        public static final FuncType ivramyku;
        public static final /* synthetic */ FuncType[] myweqsfj;
        public static final FuncType rachnptu;
        public static final FuncType rayksgxt;
        public static final FuncType rcmdsgjl;
        public static final FuncType rmdnweqx;
        public static final FuncType rmykpgbt;
        public static final FuncType vrdkhpbx;
        public static final FuncType vrmdykex;
        public static final FuncType vryhnwqf;

        static {
            FuncType funcType = new FuncType("UNKNOWN", 0);
            rayksgxt = funcType;
            FuncType funcType2 = new FuncType("LOCK", 1);
            ivramyku = funcType2;
            FuncType funcType3 = new FuncType("UNLOCK", 2);
            adhwqgfj = funcType3;
            FuncType funcType4 = new FuncType("VOICE", 3);
            ikhwpfjl = funcType4;
            FuncType funcType5 = new FuncType("GIFT_DATA", 4);
            vrmdykex = funcType5;
            FuncType funcType6 = new FuncType("GIFT_EFFECTS", 5);
            irdyhqob = funcType6;
            FuncType funcType7 = new FuncType("CAR_EFFECTS", 6);
            cmdkheqj = funcType7;
            FuncType funcType8 = new FuncType("SOUND", 7);
            rmdnweqx = funcType8;
            FuncType funcType9 = new FuncType("GIFT_SENDING", 8);
            rmykpgbt = funcType9;
            FuncType funcType10 = new FuncType("FORWARD", 9);
            ihpsofjb = funcType10;
            FuncType funcType11 = new FuncType("PICTURE", 10);
            FuncType funcType12 = new FuncType("CHARM", 11);
            vrdkhpbx = funcType12;
            FuncType funcType13 = new FuncType("PK", 12);
            vryhnwqf = funcType13;
            FuncType funcType14 = new FuncType("ROOM_SET", 13);
            cdhnwfbx = funcType14;
            FuncType funcType15 = new FuncType("GAME", 14);
            rachnptu = funcType15;
            FuncType funcType16 = new FuncType("CLOSE_GAME", 15);
            ircmdwst = funcType16;
            FuncType funcType17 = new FuncType("MORE_GAME", 16);
            rcmdsgjl = funcType17;
            myweqsfj = new FuncType[]{funcType, funcType2, funcType3, funcType4, funcType5, funcType6, funcType7, funcType8, funcType9, funcType10, funcType11, funcType12, funcType13, funcType14, funcType15, funcType16, funcType17};
        }

        public FuncType() {
            throw null;
        }

        public static FuncType valueOf(String str) {
            return (FuncType) Enum.valueOf(FuncType.class, str);
        }

        public static FuncType[] values() {
            return (FuncType[]) myweqsfj.clone();
        }
    }

    public static final class FuncV2Section extends SectionEntity<FuncV2Section> {
        public FuncType adhwqgfj;
        public RoomGame ikhwpfjl;
        public int ivramyku;
        public int rayksgxt;

        public FuncV2Section() {
            this(false, null, 0, 0, null, null, 63, null);
        }

        public /* synthetic */ FuncV2Section(boolean z, String str, int i, int i2, FuncType funcType, RoomGame roomGame, int i3, rmykpgbt rmykpgbtVar) {
            this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? FuncType.rayksgxt : funcType, (i3 & 32) != 0 ? null : roomGame);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FuncV2Section(boolean z, String str, int i, int i2, FuncType funcType, RoomGame roomGame) {
            super(z, str);
            cdhnwfbx.adhwqgfj(funcType, "funcType");
            this.rayksgxt = i;
            this.ivramyku = i2;
            this.adhwqgfj = funcType;
            this.ikhwpfjl = roomGame;
        }
    }

    @cwepslxu.ameqpsol(c = "com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog$bindData$7", f = "VoiceRoomFuncV2Dialog.kt", l = {439}, m = "invokeSuspend")
    public static final class AnonymousClass7 extends SuspendLambda implements irckwqgf.cdhnwfbx<vmnepjlt, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx>, Object> {
        public int ivramyku;

        public static final class vmkneqpo<T> implements kotlinx.coroutines.flow.ivramyku {
            public final /* synthetic */ VoiceRoomFuncV2Dialog rayksgxt;

            public vmkneqpo(VoiceRoomFuncV2Dialog voiceRoomFuncV2Dialog) {
                this.rayksgxt = voiceRoomFuncV2Dialog;
            }

            @Override // kotlinx.coroutines.flow.ivramyku
            public final Object vmkneqpo(Object obj, kotlin.coroutines.ameqpsol ameqpsolVar) {
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }

        public AnonymousClass7(kotlin.coroutines.ameqpsol<? super AnonymousClass7> ameqpsolVar) {
            super(2, ameqpsolVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.ameqpsol<kotlin.cdhnwfbx> create(Object obj, kotlin.coroutines.ameqpsol<?> ameqpsolVar) {
            return VoiceRoomFuncV2Dialog.this.new AnonymousClass7(ameqpsolVar);
        }

        @Override // irckwqgf.cdhnwfbx
        public final Object invoke(vmnepjlt vmnepjltVar, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx> ameqpsolVar) throws IllegalStateException {
            ((AnonymousClass7) create(vmnepjltVar, ameqpsolVar)).invokeSuspend(kotlin.cdhnwfbx.vmkneqpo);
            return CoroutineSingletons.rayksgxt;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IllegalStateException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.rayksgxt;
            int i = this.ivramyku;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw com.netease.nimlib.j.vmkneqpo.ivramyku(obj);
            }
            ihpsofjb.cmnpsoju(obj);
            VoiceRoomFuncV2Dialog voiceRoomFuncV2Dialog = VoiceRoomFuncV2Dialog.this;
            rachnptu rachnptuVar = ((VoiceRoomFuncViewModel) voiceRoomFuncV2Dialog.ivramyku.getValue()).vrmdykex;
            vmkneqpo vmkneqpoVar = new vmkneqpo(voiceRoomFuncV2Dialog);
            this.ivramyku = 1;
            rachnptuVar.ameqpsol(vmkneqpoVar, this);
            return coroutineSingletons;
        }
    }

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomFuncViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomFuncViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomFuncViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomFuncViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomFuncViewModel voiceRoomFuncViewModel = this.rayksgxt;
            if (voiceRoomFuncViewModel != null) {
                return voiceRoomFuncViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomFuncViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public final void bindData() {
        String strRcmdsgjl;
        ArrayList<FuncV2Section> arrayList = this.ikhwpfjl;
        this.adhwqgfj = new VoiceRoomFuncV2Adapter(arrayList);
        RecyclerView recyclerView = ((amkpfblt) ((BaseDialogFragment) this).mBinding).ameqpsol;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter = this.adhwqgfj;
        if (voiceRoomFuncV2Adapter == null) {
            cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
            throw null;
        }
        recyclerView.setAdapter(voiceRoomFuncV2Adapter);
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) vrahqpbl().adhwqgfj.rayksgxt();
        cmnpsoju cmnpsojuVar = this.ivramyku;
        if (voiceRoomInfoBean != null) {
            if (voiceRoomInfoBean.ivmyhnfx() || voiceRoomInfoBean.cmhnepox()) {
                arrayList.add(new FuncV2Section(true, StringExtKt.rayksgxt(R.string.voiceroom_text_voiceroom_func_shortcuts), 0, 0, null, null, 60, null));
                if (voiceRoomInfoBean.hnqsgjbt()) {
                    FuncV2Section funcV2Section = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                    funcV2Section.rayksgxt = R.mipmap.icon_func_un_lock_v2;
                    funcV2Section.ivramyku = R.string.text_func_un_lock;
                    funcV2Section.adhwqgfj = FuncType.adhwqgfj;
                    arrayList.add(funcV2Section);
                } else {
                    FuncV2Section funcV2Section2 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                    funcV2Section2.rayksgxt = R.mipmap.icon_func_lock_v2;
                    funcV2Section2.ivramyku = R.string.text_func_lock;
                    funcV2Section2.adhwqgfj = FuncType.ivramyku;
                    arrayList.add(funcV2Section2);
                }
                FuncV2Section funcV2Section3 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                funcV2Section3.rayksgxt = R.mipmap.voiceroom_icon_func_charm_clear;
                funcV2Section3.ivramyku = R.string.voiceroom_text_voiceroom_func_clear;
                funcV2Section3.adhwqgfj = FuncType.vrdkhpbx;
                arrayList.add(funcV2Section3);
                FuncV2Section funcV2Section4 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                VoiceRoomInfoBean voiceRoomInfoBean2 = (VoiceRoomInfoBean) vrahqpbl().adhwqgfj.rayksgxt();
                funcV2Section4.rayksgxt = (voiceRoomInfoBean2 == null || !voiceRoomInfoBean2.mdeqsofl()) ? R.mipmap.voiceroom_icon_func_charm_status_off : R.mipmap.voiceroom_icon_func_charm_status_on;
                funcV2Section4.ivramyku = R.string.voiceroom_text_voiceroom_func_gift_data;
                funcV2Section4.adhwqgfj = FuncType.vrmdykex;
                arrayList.add(funcV2Section4);
                FuncV2Section funcV2Section5 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                funcV2Section5.rayksgxt = R.mipmap.icon_func_sound;
                funcV2Section5.ivramyku = R.string.voiceroom_text_voiceroom_func_soud;
                funcV2Section5.adhwqgfj = FuncType.rmdnweqx;
                arrayList.add(funcV2Section5);
                FuncV2Section funcV2Section6 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                funcV2Section6.rayksgxt = R.mipmap.icon_func_room_set;
                funcV2Section6.ivramyku = R.string.text_settings;
                funcV2Section6.adhwqgfj = FuncType.cdhnwfbx;
                arrayList.add(funcV2Section6);
                SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
                String strRcmdsgjl2 = voiceRoomInfoBean.rcmdsgjl();
                String str = "";
                if (strRcmdsgjl2 == null) {
                    strRcmdsgjl2 = "";
                }
                vmkneqpoVar.getClass();
                boolean zAmeqpsol = SeatsType.vmkneqpo.ameqpsol(strRcmdsgjl2);
                String strRcmdsgjl3 = voiceRoomInfoBean.rcmdsgjl();
                if (strRcmdsgjl3 == null) {
                    strRcmdsgjl3 = "";
                }
                boolean zRayksgxt = SeatsType.vmkneqpo.rayksgxt(strRcmdsgjl3);
                if (voiceRoomInfoBean.ivmyhnfx() && !zAmeqpsol && !zRayksgxt) {
                    FuncV2Section funcV2Section7 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                    VoiceRoomInfoBean voiceRoomInfoBean3 = (VoiceRoomInfoBean) vrahqpbl().adhwqgfj.rayksgxt();
                    if (voiceRoomInfoBean3 != null && (strRcmdsgjl = voiceRoomInfoBean3.rcmdsgjl()) != null) {
                        str = strRcmdsgjl;
                    }
                    if (SeatsType.vmkneqpo.ivramyku(str)) {
                        funcV2Section7.rayksgxt = R.mipmap.voiceroom_icon_func_pk_open;
                        funcV2Section7.ivramyku = R.string.voiceroom_text_voiceroom_func_pk_clear;
                    } else {
                        funcV2Section7.rayksgxt = R.mipmap.voiceroom_icon_func_pk_close;
                        funcV2Section7.ivramyku = R.string.voiceroom_text_voiceroom_func_pk_open;
                    }
                    funcV2Section7.adhwqgfj = FuncType.vryhnwqf;
                    arrayList.add(funcV2Section7);
                }
            }
            RoomGame roomGame = null;
            int i = 0;
            arrayList.add(new FuncV2Section(true, StringExtKt.rayksgxt(R.string.text_func_other), 0, i, null, roomGame, 60, null));
            FuncV2Section funcV2Section8 = new FuncV2Section(false, null, i, 0, roomGame, null, 63, null);
            com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) vrahqpbl().cdhnwfbx.rayksgxt();
            funcV2Section8.rayksgxt = (rmykpgbtVar == null || !rmykpgbtVar.adhwqgfj) ? R.mipmap.voiceroom_icon_func_voice_true : R.mipmap.voiceroom_icon_func_voice_false;
            funcV2Section8.ivramyku = R.string.text_func_voice;
            funcV2Section8.adhwqgfj = FuncType.ikhwpfjl;
            arrayList.add(funcV2Section8);
            FuncV2Section funcV2Section9 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
            com.voiceroom.bean.rmykpgbt rmykpgbtVar2 = (com.voiceroom.bean.rmykpgbt) vrahqpbl().cdhnwfbx.rayksgxt();
            funcV2Section9.rayksgxt = (rmykpgbtVar2 == null || !rmykpgbtVar2.cmnpsoju()) ? R.mipmap.icon_func_gift_effect_false : R.mipmap.icon_func_gift_effect_true;
            funcV2Section9.ivramyku = R.string.text_func_gift_effects;
            funcV2Section9.adhwqgfj = FuncType.irdyhqob;
            arrayList.add(funcV2Section9);
            FuncV2Section funcV2Section10 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
            com.voiceroom.bean.rmykpgbt rmykpgbtVar3 = (com.voiceroom.bean.rmykpgbt) vrahqpbl().cdhnwfbx.rayksgxt();
            funcV2Section10.rayksgxt = (rmykpgbtVar3 == null || !rmykpgbtVar3.ameqpsol()) ? R.mipmap.icon_func_car_effect_false : R.mipmap.icon_func_car_effect_true;
            funcV2Section10.ivramyku = R.string.text_func_car_effects;
            funcV2Section10.adhwqgfj = FuncType.cmdkheqj;
            arrayList.add(funcV2Section10);
            FuncV2Section funcV2Section11 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
            com.voiceroom.bean.rmykpgbt rmykpgbtVar4 = (com.voiceroom.bean.rmykpgbt) vrahqpbl().cdhnwfbx.rayksgxt();
            funcV2Section11.rayksgxt = (rmykpgbtVar4 == null || !rmykpgbtVar4.vmkneqpo()) ? R.mipmap.icon_func_gift_send_false : R.mipmap.icon_func_gift_send_true;
            funcV2Section11.ivramyku = R.string.text_func_gift_send;
            funcV2Section11.adhwqgfj = FuncType.rmykpgbt;
            arrayList.add(funcV2Section11);
            FuncV2Section funcV2Section12 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
            funcV2Section12.rayksgxt = R.mipmap.voiceroom_icon_func_forward;
            funcV2Section12.ivramyku = R.string.voiceroom_text_voiceroom_func_forward;
            funcV2Section12.adhwqgfj = FuncType.ihpsofjb;
            arrayList.add(funcV2Section12);
            if (voiceRoomInfoBean.ivmyhnfx() || voiceRoomInfoBean.cmhnepox()) {
                ((VoiceRoomFuncViewModel) cmnpsojuVar.getValue()).rmdnweqx();
            }
        }
        ((VoiceRoomFuncViewModel) cmnpsojuVar.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends RoomGame>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends RoomGame> list) throws NoSuchElementException, IllegalArgumentException {
                List<? extends RoomGame> list2 = list;
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new FuncV2Section(true, StringExtKt.rayksgxt(R.string.text_game), 0, 0, FuncType.rayksgxt, null, 44, null));
                    int i2 = list2.size() >= 8 ? 6 : 7;
                    Iterable<RoomGame> iterableCmykqsjt = kotlin.collections.neqsfblt.cmykqsjt((Iterable) list2, i2);
                    ArrayList arrayList3 = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterableCmykqsjt, 10));
                    for (RoomGame roomGame2 : iterableCmykqsjt) {
                        FuncV2Section funcV2Section13 = new FuncV2Section(false, null, 0, 0, null, null, 63, null);
                        funcV2Section13.ikhwpfjl = roomGame2;
                        funcV2Section13.adhwqgfj = FuncType.rachnptu;
                        arrayList3.add(funcV2Section13);
                    }
                    arrayList2.addAll(arrayList3);
                    if (i2 == 6) {
                        arrayList2.add(new FuncV2Section(false, null, R.mipmap.voiceroom_icon_func_more_game, R.string.voiceroom_text_room_more_game, FuncType.rcmdsgjl, null, 35, null));
                    }
                    arrayList2.add(new FuncV2Section(false, null, R.mipmap.voiceroom_icon_func_close_game, R.string.voiceroom_text_room_close, FuncType.ircmdwst, null, 34, null));
                    VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter2 = VoiceRoomFuncV2Dialog.this.adhwqgfj;
                    if (voiceRoomFuncV2Adapter2 == null) {
                        cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                        throw null;
                    }
                    ((com.chad.library.adapter.base.vmkneqpo) voiceRoomFuncV2Adapter2).neqsfblt.addAll(0, arrayList2);
                    voiceRoomFuncV2Adapter2.notifyItemRangeInserted(voiceRoomFuncV2Adapter2.ihpsofjb(), arrayList2.size());
                    voiceRoomFuncV2Adapter2.ikhwpfjl(arrayList2.size());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter2 = this.adhwqgfj;
        if (voiceRoomFuncV2Adapter2 == null) {
            cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
            throw null;
        }
        ((com.chad.library.adapter.base.vmkneqpo) voiceRoomFuncV2Adapter2).irdyhqob = new irdyhqob(this, 0);
        vrahqpbl().cdhnwfbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog.bindData.5
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x004d  */
            /* JADX WARN: Code duplicated, block: B:24:0x0051  */
            /* JADX WARN: Code duplicated, block: B:26:0x0057  */
            /* JADX WARN: Code duplicated, block: B:27:0x005b  */
            /* JADX WARN: Code duplicated, block: B:30:0x0062  */
            /* JADX WARN: Code duplicated, block: B:32:0x0068  */
            /* JADX WARN: Code duplicated, block: B:35:0x0070  */
            /* JADX WARN: Code duplicated, block: B:37:0x0076  */
            /* JADX WARN: Code duplicated, block: B:39:0x007c  */
            /* JADX WARN: Code duplicated, block: B:40:0x0080  */
            /* JADX WARN: Code duplicated, block: B:43:0x0087  */
            /* JADX WARN: Code duplicated, block: B:45:0x008d  */
            /* JADX WARN: Code duplicated, block: B:48:0x0095  */
            /* JADX WARN: Code duplicated, block: B:50:0x009b  */
            /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
            /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
            /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
            /* JADX WARN: Code duplicated, block: B:71:0x006c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:72:0x0091 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:73:0x00b6 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:77:0x00ba A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:78:0x00ba A[SYNTHETIC] */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar5) {
                int i2;
                VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter3;
                int i3;
                VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter4;
                int i4;
                VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter5;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar6 = rmykpgbtVar5;
                VoiceRoomFuncV2Dialog voiceRoomFuncV2Dialog = VoiceRoomFuncV2Dialog.this;
                VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter6 = voiceRoomFuncV2Dialog.adhwqgfj;
                if (voiceRoomFuncV2Adapter6 == null) {
                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                    throw null;
                }
                Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomFuncV2Adapter6).neqsfblt;
                cdhnwfbx.ivramyku(iterable, "voiceRoomFuncV2Adapter.data");
                int i5 = 0;
                for (Object obj : iterable) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        kotlin.collections.rachnptu.irdyhqob();
                        throw null;
                    }
                    FuncV2Section funcV2Section13 = (FuncV2Section) obj;
                    FuncType funcType = funcV2Section13.adhwqgfj;
                    if (funcType == FuncType.ikhwpfjl) {
                        int i7 = rmykpgbtVar6.adhwqgfj ? R.mipmap.voiceroom_icon_func_voice_false : R.mipmap.voiceroom_icon_func_voice_true;
                        if (funcV2Section13.rayksgxt != i7) {
                            funcV2Section13.rayksgxt = i7;
                            VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter7 = voiceRoomFuncV2Dialog.adhwqgfj;
                            if (voiceRoomFuncV2Adapter7 == null) {
                                cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                throw null;
                            }
                            voiceRoomFuncV2Adapter7.notifyItemChanged(i5);
                        } else if (funcType != FuncType.irdyhqob) {
                            if (rmykpgbtVar6.cmnpsoju()) {
                                i4 = R.mipmap.icon_func_gift_effect_true;
                            } else {
                                i4 = R.mipmap.icon_func_gift_effect_false;
                            }
                            if (funcV2Section13.rayksgxt != i4) {
                                funcV2Section13.rayksgxt = i4;
                                voiceRoomFuncV2Adapter5 = voiceRoomFuncV2Dialog.adhwqgfj;
                                if (voiceRoomFuncV2Adapter5 != null) {
                                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                    throw null;
                                }
                                voiceRoomFuncV2Adapter5.notifyItemChanged(i5);
                            } else if (funcV2Section13.adhwqgfj != FuncType.cmdkheqj) {
                                if (rmykpgbtVar6.ameqpsol()) {
                                    i3 = R.mipmap.icon_func_car_effect_true;
                                } else {
                                    i3 = R.mipmap.icon_func_car_effect_false;
                                }
                                if (funcV2Section13.rayksgxt != i3) {
                                    funcV2Section13.rayksgxt = i3;
                                    voiceRoomFuncV2Adapter4 = voiceRoomFuncV2Dialog.adhwqgfj;
                                    if (voiceRoomFuncV2Adapter4 != null) {
                                        cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                        throw null;
                                    }
                                    voiceRoomFuncV2Adapter4.notifyItemChanged(i5);
                                } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                                    continue;
                                } else {
                                    if (rmykpgbtVar6.vmkneqpo()) {
                                        i2 = R.mipmap.icon_func_gift_send_true;
                                    } else {
                                        i2 = R.mipmap.icon_func_gift_send_false;
                                    }
                                    if (funcV2Section13.rayksgxt != i2) {
                                        funcV2Section13.rayksgxt = i2;
                                        voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                                        if (voiceRoomFuncV2Adapter3 != null) {
                                            cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                            throw null;
                                        }
                                        voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                                    } else {
                                        continue;
                                    }
                                }
                            } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                                continue;
                            } else {
                                if (rmykpgbtVar6.vmkneqpo()) {
                                    i2 = R.mipmap.icon_func_gift_send_true;
                                } else {
                                    i2 = R.mipmap.icon_func_gift_send_false;
                                }
                                if (funcV2Section13.rayksgxt != i2) {
                                    funcV2Section13.rayksgxt = i2;
                                    voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                                    if (voiceRoomFuncV2Adapter3 != null) {
                                        cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                        throw null;
                                    }
                                    voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                                } else {
                                    continue;
                                }
                            }
                        } else if (funcV2Section13.adhwqgfj != FuncType.cmdkheqj) {
                            if (rmykpgbtVar6.ameqpsol()) {
                                i3 = R.mipmap.icon_func_car_effect_true;
                            } else {
                                i3 = R.mipmap.icon_func_car_effect_false;
                            }
                            if (funcV2Section13.rayksgxt != i3) {
                                funcV2Section13.rayksgxt = i3;
                                voiceRoomFuncV2Adapter4 = voiceRoomFuncV2Dialog.adhwqgfj;
                                if (voiceRoomFuncV2Adapter4 != null) {
                                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                    throw null;
                                }
                                voiceRoomFuncV2Adapter4.notifyItemChanged(i5);
                            } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                                continue;
                            } else {
                                if (rmykpgbtVar6.vmkneqpo()) {
                                    i2 = R.mipmap.icon_func_gift_send_true;
                                } else {
                                    i2 = R.mipmap.icon_func_gift_send_false;
                                }
                                if (funcV2Section13.rayksgxt != i2) {
                                    funcV2Section13.rayksgxt = i2;
                                    voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                                    if (voiceRoomFuncV2Adapter3 != null) {
                                        cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                        throw null;
                                    }
                                    voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                                } else {
                                    continue;
                                }
                            }
                        } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                            continue;
                        } else {
                            if (rmykpgbtVar6.vmkneqpo()) {
                                i2 = R.mipmap.icon_func_gift_send_true;
                            } else {
                                i2 = R.mipmap.icon_func_gift_send_false;
                            }
                            if (funcV2Section13.rayksgxt != i2) {
                                funcV2Section13.rayksgxt = i2;
                                voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                                if (voiceRoomFuncV2Adapter3 != null) {
                                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                    throw null;
                                }
                                voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                            } else {
                                continue;
                            }
                        }
                    } else if (funcType != FuncType.irdyhqob) {
                        if (rmykpgbtVar6.cmnpsoju()) {
                            i4 = R.mipmap.icon_func_gift_effect_true;
                        } else {
                            i4 = R.mipmap.icon_func_gift_effect_false;
                        }
                        if (funcV2Section13.rayksgxt != i4) {
                            funcV2Section13.rayksgxt = i4;
                            voiceRoomFuncV2Adapter5 = voiceRoomFuncV2Dialog.adhwqgfj;
                            if (voiceRoomFuncV2Adapter5 != null) {
                                cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                throw null;
                            }
                            voiceRoomFuncV2Adapter5.notifyItemChanged(i5);
                        } else if (funcV2Section13.adhwqgfj != FuncType.cmdkheqj) {
                            if (rmykpgbtVar6.ameqpsol()) {
                                i3 = R.mipmap.icon_func_car_effect_true;
                            } else {
                                i3 = R.mipmap.icon_func_car_effect_false;
                            }
                            if (funcV2Section13.rayksgxt != i3) {
                                funcV2Section13.rayksgxt = i3;
                                voiceRoomFuncV2Adapter4 = voiceRoomFuncV2Dialog.adhwqgfj;
                                if (voiceRoomFuncV2Adapter4 != null) {
                                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                    throw null;
                                }
                                voiceRoomFuncV2Adapter4.notifyItemChanged(i5);
                            } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                                continue;
                            } else {
                                if (rmykpgbtVar6.vmkneqpo()) {
                                    i2 = R.mipmap.icon_func_gift_send_true;
                                } else {
                                    i2 = R.mipmap.icon_func_gift_send_false;
                                }
                                if (funcV2Section13.rayksgxt != i2) {
                                    funcV2Section13.rayksgxt = i2;
                                    voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                                    if (voiceRoomFuncV2Adapter3 != null) {
                                        cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                        throw null;
                                    }
                                    voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                                } else {
                                    continue;
                                }
                            }
                        } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                            continue;
                        } else {
                            if (rmykpgbtVar6.vmkneqpo()) {
                                i2 = R.mipmap.icon_func_gift_send_true;
                            } else {
                                i2 = R.mipmap.icon_func_gift_send_false;
                            }
                            if (funcV2Section13.rayksgxt != i2) {
                                funcV2Section13.rayksgxt = i2;
                                voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                                if (voiceRoomFuncV2Adapter3 != null) {
                                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                    throw null;
                                }
                                voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                            } else {
                                continue;
                            }
                        }
                    } else if (funcV2Section13.adhwqgfj != FuncType.cmdkheqj) {
                        if (rmykpgbtVar6.ameqpsol()) {
                            i3 = R.mipmap.icon_func_car_effect_true;
                        } else {
                            i3 = R.mipmap.icon_func_car_effect_false;
                        }
                        if (funcV2Section13.rayksgxt != i3) {
                            funcV2Section13.rayksgxt = i3;
                            voiceRoomFuncV2Adapter4 = voiceRoomFuncV2Dialog.adhwqgfj;
                            if (voiceRoomFuncV2Adapter4 != null) {
                                cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                throw null;
                            }
                            voiceRoomFuncV2Adapter4.notifyItemChanged(i5);
                        } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                            continue;
                        } else {
                            if (rmykpgbtVar6.vmkneqpo()) {
                                i2 = R.mipmap.icon_func_gift_send_true;
                            } else {
                                i2 = R.mipmap.icon_func_gift_send_false;
                            }
                            if (funcV2Section13.rayksgxt != i2) {
                                funcV2Section13.rayksgxt = i2;
                                voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                                if (voiceRoomFuncV2Adapter3 != null) {
                                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                    throw null;
                                }
                                voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                            } else {
                                continue;
                            }
                        }
                    } else if (funcV2Section13.adhwqgfj != FuncType.rmykpgbt) {
                        continue;
                    } else {
                        if (rmykpgbtVar6.vmkneqpo()) {
                            i2 = R.mipmap.icon_func_gift_send_true;
                        } else {
                            i2 = R.mipmap.icon_func_gift_send_false;
                        }
                        if (funcV2Section13.rayksgxt != i2) {
                            funcV2Section13.rayksgxt = i2;
                            voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                            if (voiceRoomFuncV2Adapter3 != null) {
                                cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                                throw null;
                            }
                            voiceRoomFuncV2Adapter3.notifyItemChanged(i5);
                        } else {
                            continue;
                        }
                    }
                    i5 = i6;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vrahqpbl().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean4) {
                SeatsType.vmkneqpo vmkneqpoVar2 = SeatsType.irdyhqob;
                String strRcmdsgjl4 = voiceRoomInfoBean4.rcmdsgjl();
                if (strRcmdsgjl4 == null) {
                    strRcmdsgjl4 = "";
                }
                vmkneqpoVar2.getClass();
                int i2 = SeatsType.vmkneqpo.ivramyku(strRcmdsgjl4) ? R.mipmap.voiceroom_icon_func_pk_open : R.mipmap.voiceroom_icon_func_pk_close;
                VoiceRoomFuncV2Dialog voiceRoomFuncV2Dialog = VoiceRoomFuncV2Dialog.this;
                VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter3 = voiceRoomFuncV2Dialog.adhwqgfj;
                if (voiceRoomFuncV2Adapter3 == null) {
                    cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                    throw null;
                }
                Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomFuncV2Adapter3).neqsfblt;
                cdhnwfbx.ivramyku(iterable, "voiceRoomFuncV2Adapter.data");
                int i3 = 0;
                for (Object obj : iterable) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.rachnptu.irdyhqob();
                        throw null;
                    }
                    FuncV2Section funcV2Section13 = (FuncV2Section) obj;
                    if (funcV2Section13.adhwqgfj == FuncType.vryhnwqf) {
                        if (funcV2Section13.rayksgxt == i2) {
                            break;
                        }
                        funcV2Section13.rayksgxt = i2;
                        VoiceRoomFuncV2Adapter voiceRoomFuncV2Adapter4 = voiceRoomFuncV2Dialog.adhwqgfj;
                        if (voiceRoomFuncV2Adapter4 != null) {
                            voiceRoomFuncV2Adapter4.notifyItemChanged(i3);
                            break;
                        }
                        cdhnwfbx.vrdkhpbx("voiceRoomFuncV2Adapter");
                        throw null;
                    }
                    i3 = i4;
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        androidx.lifecycle.irdyhqob.ameqpsol(this).rayksgxt(new AnonymousClass7(null));
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_func_v2, viewGroup, false);
        int i = R.id.bv_func_v2;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_func_v2, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.rv_func_v2;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_func_v2, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                return new amkpfblt(constraintLayoutInflate, viewIcdkqoxt, recyclerViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf(FragmentManager fragmentManager) {
        super.show(fragmentManager, "VoiceRoomFuncV2Dialog");
    }

    public final void mdkepoxu(FragmentManager fragmentManager) {
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) vrahqpbl().adhwqgfj.rayksgxt();
        if (voiceRoomInfoBean != null) {
            String strVmnepjlt = voiceRoomInfoBean.vmnepjlt();
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/voice_room_password").withString("roomId", strVmnepjlt).withString("type", "SET").navigation();
            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            ((DialogFragment) objNavigation).show(fragmentManager, new PropertyReference1Impl() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomFuncV2Dialog$showPassword$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.rmdnweqx
                public final Object get(Object obj) {
                    return obj.getClass();
                }
            }.toString());
        }
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final VoiceRoomViewModel vrahqpbl() {
        return (VoiceRoomViewModel) this.rayksgxt.getValue();
    }
}