package com.voiceroom.services;

import com.example.common.utils.RxCallBack;
import com.net.retrofit.bean.BalootGameRoomInfo;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.GamePlayStatusChangeAttachment;
import com.voiceroom.bean.msgattachments.ReconnectVoiceRoomAttachment;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;

public final class BaiShunService extends com.voiceroom.base.vmkneqpo {
    public String ikhwpfjl;
    public final kotlinx.coroutines.flow.rachnptu vrmdykex = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);
    public final kotlinx.coroutines.flow.rachnptu irdyhqob = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);

    public final void adhwqgfj(String str) {
        rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().ivrdsojx(str), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<BalootGameRoomInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.BaiShunService$refreshBaiShunGameDetail$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<BalootGameRoomInfo> cmnpsojuVar) {
                BalootGameRoomInfo balootGameRoomInfo;
                iamdkhob.cmnpsoju<BalootGameRoomInfo> cmnpsojuVar2 = cmnpsojuVar;
                if (cmnpsojuVar2 != null && (balootGameRoomInfo = (BalootGameRoomInfo) cmnpsojuVar2.cmnpsoju()) != null) {
                    BaiShunService baiShunService = this.rayksgxt;
                    kotlinx.coroutines.iramdesf.cdhnwfbx(baiShunService.adhwqgfj, null, null, new BaiShunService$refreshBaiShunGameDetail$1$1$1(baiShunService, balootGameRoomInfo, null), 3);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, (irckwqgf.cdhnwfbx) null, (irckwqgf.vmkneqpo) null, false, 30), this.ivramyku);
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void cmnpsoju() {
        RxCallBack<UpdateRoomAttachment> rxCallBack;
        RxCallBack<GamePlayStatusChangeAttachment> rxCallBack2;
        RxCallBack<ReconnectVoiceRoomAttachment> rxCallBack3;
        VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
        String strRcmdsgjl;
        VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol2;
        VoiceRoomService.cmnpsoju cmnpsojuVar = this.ameqpsol;
        this.ikhwpfjl = (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol2 = cmnpsojuVar.ameqpsol()) == null) ? null : voiceRoomInfoBeanAmeqpsol2.rcmdsgjl();
        VoiceRoomService.cmnpsoju cmnpsojuVar2 = this.ameqpsol;
        if (cmnpsojuVar2 != null && (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar2.ameqpsol()) != null && (strRcmdsgjl = voiceRoomInfoBeanAmeqpsol.rcmdsgjl()) != null) {
            SeatsType.irdyhqob.getClass();
            ivramyku(SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl));
        }
        idynwqps idynwqpsVar = this.rayksgxt;
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.ivramyku;
        if (idynwqpsVar != null && (rxCallBack3 = idynwqpsVar.cdhnwfbx) != null) {
            final int i = 1;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack3.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.vmkneqpo
                public final /* synthetic */ BaiShunService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strRcmdsgjl2;
                    VoiceRoomInfoBean voiceRoomInfoBean;
                    String strVmnepjlt;
                    String strCmnpsoju;
                    String strRcmdsgjl3;
                    UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r5;
                    switch (i) {
                        case 0:
                            BaiShunService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BaiShunService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$0, null), 3);
                            break;
                        case 1:
                            BaiShunService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            SeatsType.vmkneqpo vmkneqpoVar2 = SeatsType.irdyhqob;
                            VoiceRoomInfoBean voiceRoomInfoBean2 = this$1.vmkneqpo;
                            if (voiceRoomInfoBean2 == null || (strRcmdsgjl2 = voiceRoomInfoBean2.rcmdsgjl()) == null) {
                                strRcmdsgjl2 = "";
                            }
                            vmkneqpoVar2.getClass();
                            boolean zCmnpsoju = SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl2);
                            if (zCmnpsoju && (voiceRoomInfoBean = this$1.vmkneqpo) != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                                this$1.adhwqgfj(strVmnepjlt);
                            }
                            this$1.ivramyku(zCmnpsoju);
                            break;
                        default:
                            BaiShunService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                            String strIvramyku = (data == null || (r5 = data.vmkneqpo()) == null) ? null : r5.ivramyku();
                            VoiceRoomService.cmnpsoju cmnpsojuVar3 = this$2.ameqpsol;
                            if (cmnpsojuVar3 != null && (strCmnpsoju = cmnpsojuVar3.cmnpsoju()) != null) {
                                SeatsType.vmkneqpo vmkneqpoVar3 = SeatsType.irdyhqob;
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean3 == null || (strRcmdsgjl3 = voiceRoomInfoBean3.rcmdsgjl()) == null) {
                                    strRcmdsgjl3 = "";
                                }
                                vmkneqpoVar3.getClass();
                                boolean zCmnpsoju2 = SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl3);
                                if (zCmnpsoju2 && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$2.ikhwpfjl, strIvramyku)) {
                                    this$2.ikhwpfjl = strIvramyku;
                                    this$2.adhwqgfj(strCmnpsoju);
                                }
                                this$2.ivramyku(zCmnpsoju2);
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar2 = this.rayksgxt;
        if (idynwqpsVar2 != null && (rxCallBack2 = idynwqpsVar2.cmykqsjt) != null) {
            final int i2 = 0;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack2.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.vmkneqpo
                public final /* synthetic */ BaiShunService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    String strRcmdsgjl2;
                    VoiceRoomInfoBean voiceRoomInfoBean;
                    String strVmnepjlt;
                    String strCmnpsoju;
                    String strRcmdsgjl3;
                    UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r5;
                    switch (i2) {
                        case 0:
                            BaiShunService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BaiShunService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$0, null), 3);
                            break;
                        case 1:
                            BaiShunService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            SeatsType.vmkneqpo vmkneqpoVar2 = SeatsType.irdyhqob;
                            VoiceRoomInfoBean voiceRoomInfoBean2 = this$1.vmkneqpo;
                            if (voiceRoomInfoBean2 == null || (strRcmdsgjl2 = voiceRoomInfoBean2.rcmdsgjl()) == null) {
                                strRcmdsgjl2 = "";
                            }
                            vmkneqpoVar2.getClass();
                            boolean zCmnpsoju = SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl2);
                            if (zCmnpsoju && (voiceRoomInfoBean = this$1.vmkneqpo) != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                                this$1.adhwqgfj(strVmnepjlt);
                            }
                            this$1.ivramyku(zCmnpsoju);
                            break;
                        default:
                            BaiShunService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                            String strIvramyku = (data == null || (r5 = data.vmkneqpo()) == null) ? null : r5.ivramyku();
                            VoiceRoomService.cmnpsoju cmnpsojuVar3 = this$2.ameqpsol;
                            if (cmnpsojuVar3 != null && (strCmnpsoju = cmnpsojuVar3.cmnpsoju()) != null) {
                                SeatsType.vmkneqpo vmkneqpoVar3 = SeatsType.irdyhqob;
                                VoiceRoomInfoBean voiceRoomInfoBean3 = this$2.vmkneqpo;
                                if (voiceRoomInfoBean3 == null || (strRcmdsgjl3 = voiceRoomInfoBean3.rcmdsgjl()) == null) {
                                    strRcmdsgjl3 = "";
                                }
                                vmkneqpoVar3.getClass();
                                boolean zCmnpsoju2 = SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl3);
                                if (zCmnpsoju2 && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$2.ikhwpfjl, strIvramyku)) {
                                    this$2.ikhwpfjl = strIvramyku;
                                    this$2.adhwqgfj(strCmnpsoju);
                                }
                                this$2.ivramyku(zCmnpsoju2);
                                break;
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar3 = this.rayksgxt;
        if (idynwqpsVar3 == null || (rxCallBack = idynwqpsVar3.irdyhqob) == null) {
            return;
        }
        final int i3 = 2;
        rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.vmkneqpo
            public final /* synthetic */ BaiShunService ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                String strRcmdsgjl2;
                VoiceRoomInfoBean voiceRoomInfoBean;
                String strVmnepjlt;
                String strCmnpsoju;
                String strRcmdsgjl3;
                UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r5;
                switch (i3) {
                    case 0:
                        BaiShunService this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        kotlinx.coroutines.iramdesf.cdhnwfbx(this$0.adhwqgfj, null, null, new BaiShunService$onInit$2$1((GamePlayStatusChangeAttachment) obj, this$0, null), 3);
                        break;
                    case 1:
                        BaiShunService this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        SeatsType.vmkneqpo vmkneqpoVar2 = SeatsType.irdyhqob;
                        VoiceRoomInfoBean voiceRoomInfoBean2 = this$1.vmkneqpo;
                        if (voiceRoomInfoBean2 == null || (strRcmdsgjl2 = voiceRoomInfoBean2.rcmdsgjl()) == null) {
                            strRcmdsgjl2 = "";
                        }
                        vmkneqpoVar2.getClass();
                        boolean zCmnpsoju = SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl2);
                        if (zCmnpsoju && (voiceRoomInfoBean = this$1.vmkneqpo) != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                            this$1.adhwqgfj(strVmnepjlt);
                        }
                        this$1.ivramyku(zCmnpsoju);
                        break;
                    default:
                        BaiShunService this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        UpdateRoomAttachment.vmkneqpo data = ((UpdateRoomAttachment) obj).getData();
                        String strIvramyku = (data == null || (r5 = data.vmkneqpo()) == null) ? null : r5.ivramyku();
                        VoiceRoomService.cmnpsoju cmnpsojuVar3 = this$2.ameqpsol;
                        if (cmnpsojuVar3 != null && (strCmnpsoju = cmnpsojuVar3.cmnpsoju()) != null) {
                            SeatsType.vmkneqpo vmkneqpoVar3 = SeatsType.irdyhqob;
                            VoiceRoomInfoBean voiceRoomInfoBean3 = this$2.vmkneqpo;
                            if (voiceRoomInfoBean3 == null || (strRcmdsgjl3 = voiceRoomInfoBean3.rcmdsgjl()) == null) {
                                strRcmdsgjl3 = "";
                            }
                            vmkneqpoVar3.getClass();
                            boolean zCmnpsoju2 = SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl3);
                            if (zCmnpsoju2 && !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this$2.ikhwpfjl, strIvramyku)) {
                                this$2.ikhwpfjl = strIvramyku;
                                this$2.adhwqgfj(strCmnpsoju);
                            }
                            this$2.ivramyku(zCmnpsoju2);
                            break;
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
    }

    public final void ivramyku(boolean z) {
        com.voiceroom.bean.rmykpgbt rmykpgbtVar = this.cmnpsoju;
        if (rmykpgbtVar == null || z != rmykpgbtVar.vrdkhpbx) {
            if (rmykpgbtVar != null) {
                rmykpgbtVar.vrdkhpbx = z;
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