package com.voiceroom.services;

import com.example.common.utils.RxCallBack;
import com.net.retrofit.bean.BalootGameRoomInfo;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.BalootGameCostChangeAttachment;
import com.voiceroom.bean.msgattachments.GamePlayStatusChangeAttachment;
import com.voiceroom.bean.msgattachments.GameReadyStatusChangeAttachment;
import com.voiceroom.bean.msgattachments.ReconnectVoiceRoomAttachment;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;

public final class BalootService extends com.voiceroom.base.vmkneqpo {
    public String ikhwpfjl;
    public final kotlinx.coroutines.flow.rachnptu vrmdykex = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);
    public final kotlinx.coroutines.flow.rachnptu irdyhqob = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);
    public final kotlinx.coroutines.flow.rachnptu cmdkheqj = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);
    public final kotlinx.coroutines.flow.rachnptu rmdnweqx = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);

    public final void adhwqgfj(String str) {
        rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().ivrdsojx(str), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<BalootGameRoomInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.BalootService$refreshBalootGameDetail$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<BalootGameRoomInfo> cmnpsojuVar) {
                BalootGameRoomInfo balootGameRoomInfo;
                iamdkhob.cmnpsoju<BalootGameRoomInfo> cmnpsojuVar2 = cmnpsojuVar;
                if (cmnpsojuVar2 != null && (balootGameRoomInfo = (BalootGameRoomInfo) cmnpsojuVar2.cmnpsoju()) != null) {
                    BalootService balootService = this.rayksgxt;
                    kotlinx.coroutines.iramdesf.cdhnwfbx(balootService.adhwqgfj, null, null, new BalootService$refreshBalootGameDetail$1$1$1(balootService, balootGameRoomInfo, null), 3);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 30), this.ivramyku);
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void cmnpsoju() {
        RxCallBack<UpdateRoomAttachment> rxCallBack;
        RxCallBack<BalootGameCostChangeAttachment> rxCallBack2;
        RxCallBack<ReconnectVoiceRoomAttachment> rxCallBack3;
        RxCallBack<GamePlayStatusChangeAttachment> rxCallBack4;
        RxCallBack<GameReadyStatusChangeAttachment> rxCallBack5;
        VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
        VoiceRoomService.cmnpsoju cmnpsojuVar = this.ameqpsol;
        this.ikhwpfjl = (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) == null) ? null : voiceRoomInfoBeanAmeqpsol.rcmdsgjl();
        idynwqps idynwqpsVar = this.rayksgxt;
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.ivramyku;
        if (idynwqpsVar != null && (rxCallBack5 = idynwqpsVar.ivknsgbu) != null) {
            final int i = 0;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack5.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.cmnpsoju
                public final /* synthetic */ BalootService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strVmnepjlt;
                    String strCmnpsoju;
                    UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r9;
                    switch (i) {
                        case 0:
                            BalootService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BalootService$onInit$1$1((GameReadyStatusChangeAttachment) obj, this$0, null), 3);
                            break;
                        case 1:
                            BalootService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$1.adhwqgfj, null, null, new BalootService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$1, null), 3);
                            break;
                        case 2:
                            BalootService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$2.adhwqgfj, null, null, new BalootService$onInit$4$1((BalootGameCostChangeAttachment) obj, this$2, null), 3);
                            break;
                        case 3:
                            BalootService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            String str = SeatsType.BALOOT_GAME.rayksgxt;
                            VoiceRoomInfoBean voiceRoomInfoBean = this$3.vmkneqpo;
                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, voiceRoomInfoBean != null ? voiceRoomInfoBean.rcmdsgjl() : null)) {
                                this$3.ivramyku(false);
                                break;
                            } else {
                                VoiceRoomInfoBean voiceRoomInfoBean2 = this$3.vmkneqpo;
                                if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                                    rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iveqsgju(strVmnepjlt), (irckwqgf.rmykpgbt) null, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 31), this$3.ivramyku);
                                    this$3.adhwqgfj(strVmnepjlt);
                                    break;
                                }
                            }
                            break;
                        default:
                            BalootService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                            String strIvramyku = (data == null || (r9 = data.vmkneqpo()) == null) ? null : r9.ivramyku();
                            VoiceRoomService.cmnpsoju cmnpsojuVar2 = this$4.ameqpsol;
                            if (cmnpsojuVar2 != null && (strCmnpsoju = cmnpsojuVar2.cmnpsoju()) != null && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(SeatsType.BALOOT_GAME.rayksgxt, strIvramyku) && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$4.ikhwpfjl, strIvramyku)) {
                                this$4.ikhwpfjl = strIvramyku;
                                this$4.adhwqgfj(strCmnpsoju);
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar2 = this.rayksgxt;
        if (idynwqpsVar2 != null && (rxCallBack4 = idynwqpsVar2.cmykqsjt) != null) {
            final int i2 = 1;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack4.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.cmnpsoju
                public final /* synthetic */ BalootService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strVmnepjlt;
                    String strCmnpsoju;
                    UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r9;
                    switch (i2) {
                        case 0:
                            BalootService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BalootService$onInit$1$1((GameReadyStatusChangeAttachment) obj, this$0, null), 3);
                            break;
                        case 1:
                            BalootService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$1.adhwqgfj, null, null, new BalootService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$1, null), 3);
                            break;
                        case 2:
                            BalootService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$2.adhwqgfj, null, null, new BalootService$onInit$4$1((BalootGameCostChangeAttachment) obj, this$2, null), 3);
                            break;
                        case 3:
                            BalootService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            String str = SeatsType.BALOOT_GAME.rayksgxt;
                            VoiceRoomInfoBean voiceRoomInfoBean = this$3.vmkneqpo;
                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, voiceRoomInfoBean != null ? voiceRoomInfoBean.rcmdsgjl() : null)) {
                                this$3.ivramyku(false);
                                break;
                            } else {
                                VoiceRoomInfoBean voiceRoomInfoBean2 = this$3.vmkneqpo;
                                if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                                    rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iveqsgju(strVmnepjlt), (irckwqgf.rmykpgbt) null, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 31), this$3.ivramyku);
                                    this$3.adhwqgfj(strVmnepjlt);
                                    break;
                                }
                            }
                            break;
                        default:
                            BalootService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                            String strIvramyku = (data == null || (r9 = data.vmkneqpo()) == null) ? null : r9.ivramyku();
                            VoiceRoomService.cmnpsoju cmnpsojuVar2 = this$4.ameqpsol;
                            if (cmnpsojuVar2 != null && (strCmnpsoju = cmnpsojuVar2.cmnpsoju()) != null && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(SeatsType.BALOOT_GAME.rayksgxt, strIvramyku) && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$4.ikhwpfjl, strIvramyku)) {
                                this$4.ikhwpfjl = strIvramyku;
                                this$4.adhwqgfj(strCmnpsoju);
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar3 = this.rayksgxt;
        if (idynwqpsVar3 != null && (rxCallBack3 = idynwqpsVar3.cdhnwfbx) != null) {
            final int i3 = 3;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack3.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.cmnpsoju
                public final /* synthetic */ BalootService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strVmnepjlt;
                    String strCmnpsoju;
                    UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r9;
                    switch (i3) {
                        case 0:
                            BalootService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BalootService$onInit$1$1((GameReadyStatusChangeAttachment) obj, this$0, null), 3);
                            break;
                        case 1:
                            BalootService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$1.adhwqgfj, null, null, new BalootService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$1, null), 3);
                            break;
                        case 2:
                            BalootService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$2.adhwqgfj, null, null, new BalootService$onInit$4$1((BalootGameCostChangeAttachment) obj, this$2, null), 3);
                            break;
                        case 3:
                            BalootService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            String str = SeatsType.BALOOT_GAME.rayksgxt;
                            VoiceRoomInfoBean voiceRoomInfoBean = this$3.vmkneqpo;
                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, voiceRoomInfoBean != null ? voiceRoomInfoBean.rcmdsgjl() : null)) {
                                this$3.ivramyku(false);
                                break;
                            } else {
                                VoiceRoomInfoBean voiceRoomInfoBean2 = this$3.vmkneqpo;
                                if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                                    rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iveqsgju(strVmnepjlt), (irckwqgf.rmykpgbt) null, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 31), this$3.ivramyku);
                                    this$3.adhwqgfj(strVmnepjlt);
                                    break;
                                }
                            }
                            break;
                        default:
                            BalootService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                            String strIvramyku = (data == null || (r9 = data.vmkneqpo()) == null) ? null : r9.ivramyku();
                            VoiceRoomService.cmnpsoju cmnpsojuVar2 = this$4.ameqpsol;
                            if (cmnpsojuVar2 != null && (strCmnpsoju = cmnpsojuVar2.cmnpsoju()) != null && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(SeatsType.BALOOT_GAME.rayksgxt, strIvramyku) && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$4.ikhwpfjl, strIvramyku)) {
                                this$4.ikhwpfjl = strIvramyku;
                                this$4.adhwqgfj(strCmnpsoju);
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar4 = this.rayksgxt;
        if (idynwqpsVar4 != null && (rxCallBack2 = idynwqpsVar4.irayejlu) != null) {
            final int i4 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack2.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.cmnpsoju
                public final /* synthetic */ BalootService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strVmnepjlt;
                    String strCmnpsoju;
                    UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r9;
                    switch (i4) {
                        case 0:
                            BalootService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BalootService$onInit$1$1((GameReadyStatusChangeAttachment) obj, this$0, null), 3);
                            break;
                        case 1:
                            BalootService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$1.adhwqgfj, null, null, new BalootService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$1, null), 3);
                            break;
                        case 2:
                            BalootService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$2.adhwqgfj, null, null, new BalootService$onInit$4$1((BalootGameCostChangeAttachment) obj, this$2, null), 3);
                            break;
                        case 3:
                            BalootService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            String str = SeatsType.BALOOT_GAME.rayksgxt;
                            VoiceRoomInfoBean voiceRoomInfoBean = this$3.vmkneqpo;
                            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, voiceRoomInfoBean != null ? voiceRoomInfoBean.rcmdsgjl() : null)) {
                                this$3.ivramyku(false);
                                break;
                            } else {
                                VoiceRoomInfoBean voiceRoomInfoBean2 = this$3.vmkneqpo;
                                if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                                    rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iveqsgju(strVmnepjlt), (irckwqgf.rmykpgbt) null, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 31), this$3.ivramyku);
                                    this$3.adhwqgfj(strVmnepjlt);
                                    break;
                                }
                            }
                            break;
                        default:
                            BalootService this$4 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                            UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                            String strIvramyku = (data == null || (r9 = data.vmkneqpo()) == null) ? null : r9.ivramyku();
                            VoiceRoomService.cmnpsoju cmnpsojuVar2 = this$4.ameqpsol;
                            if (cmnpsojuVar2 != null && (strCmnpsoju = cmnpsojuVar2.cmnpsoju()) != null && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(SeatsType.BALOOT_GAME.rayksgxt, strIvramyku) && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$4.ikhwpfjl, strIvramyku)) {
                                this$4.ikhwpfjl = strIvramyku;
                                this$4.adhwqgfj(strCmnpsoju);
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar5 = this.rayksgxt;
        if (idynwqpsVar5 == null || (rxCallBack = idynwqpsVar5.irdyhqob) == null) {
            return;
        }
        final int i5 = 4;
        rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.cmnpsoju
            public final /* synthetic */ BalootService ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strVmnepjlt;
                String strCmnpsoju;
                UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r9;
                switch (i5) {
                    case 0:
                        BalootService this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BalootService$onInit$1$1((GameReadyStatusChangeAttachment) obj, this$0, null), 3);
                        break;
                    case 1:
                        BalootService this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        kotlinx.coroutines.iramdesf.cdhnwfbx(this$1.adhwqgfj, null, null, new BalootService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$1, null), 3);
                        break;
                    case 2:
                        BalootService this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        kotlinx.coroutines.iramdesf.cdhnwfbx(this$2.adhwqgfj, null, null, new BalootService$onInit$4$1((BalootGameCostChangeAttachment) obj, this$2, null), 3);
                        break;
                    case 3:
                        BalootService this$3 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                        String str = SeatsType.BALOOT_GAME.rayksgxt;
                        VoiceRoomInfoBean voiceRoomInfoBean = this$3.vmkneqpo;
                        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, voiceRoomInfoBean != null ? voiceRoomInfoBean.rcmdsgjl() : null)) {
                            this$3.ivramyku(false);
                            break;
                        } else {
                            VoiceRoomInfoBean voiceRoomInfoBean2 = this$3.vmkneqpo;
                            if (voiceRoomInfoBean2 != null && (strVmnepjlt = voiceRoomInfoBean2.vmnepjlt()) != null) {
                                rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iveqsgju(strVmnepjlt), (irckwqgf.rmykpgbt) null, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 31), this$3.ivramyku);
                                this$3.adhwqgfj(strVmnepjlt);
                                break;
                            }
                        }
                        break;
                    default:
                        BalootService this$4 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$4, "this$0");
                        UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                        String strIvramyku = (data == null || (r9 = data.vmkneqpo()) == null) ? null : r9.ivramyku();
                        VoiceRoomService.cmnpsoju cmnpsojuVar2 = this$4.ameqpsol;
                        if (cmnpsojuVar2 != null && (strCmnpsoju = cmnpsojuVar2.cmnpsoju()) != null && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(SeatsType.BALOOT_GAME.rayksgxt, strIvramyku) && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$4.ikhwpfjl, strIvramyku)) {
                            this$4.ikhwpfjl = strIvramyku;
                            this$4.adhwqgfj(strCmnpsoju);
                            break;
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
    }

    public final void ivramyku(boolean z) {
        com.voiceroom.bean.rmykpgbt rmykpgbtVar = this.cmnpsoju;
        if (rmykpgbtVar == null || z != rmykpgbtVar.ihpsofjb) {
            if (rmykpgbtVar != null) {
                rmykpgbtVar.ihpsofjb = z;
            }
            VoiceRoomService.cmnpsoju cmnpsojuVar = this.ameqpsol;
            if (cmnpsojuVar != null) {
                cmnpsojuVar.ivramyku();
            }
        }
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void ameqpsol() {
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void rayksgxt() {
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void vmkneqpo() {
    }
}