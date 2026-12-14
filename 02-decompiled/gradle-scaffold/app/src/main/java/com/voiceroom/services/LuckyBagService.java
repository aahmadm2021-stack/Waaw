package com.voiceroom.services;

import android.os.SystemClock;
import android.util.Log;
import com.example.common.utils.RxCallBack;
import com.net.retrofit.bean.LuckyBagListResponse;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.net.retrofit.http.RetrofitManager2;
import com.netease.nimlib.sdk.SDKOptions;
import com.voiceroom.bean.msgattachments.ReconnectVoiceRoomAttachment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptyList;
import rcmqpgjt.irhwpgfj;
import rcmqpgjt.mynwsgxu;

public final class LuckyBagService extends com.voiceroom.base.vmkneqpo {
    public static final /* synthetic */ int ivhgbltu = 0;
    public long icdkqoxt;
    public io.reactivex.disposables.cmnpsoju ircmdwst;
    public long myweqsfj;
    public Long rcmdsgjl;
    public boolean rmkwqpsb;
    public String rmykpgbt;
    public final String ikhwpfjl = "LuckyBagService";
    public final ArrayList vrmdykex = new ArrayList();
    public final LinkedHashMap irdyhqob = new LinkedHashMap();
    public final LinkedHashSet cmdkheqj = new LinkedHashSet();
    public final LinkedHashMap rmdnweqx = new LinkedHashMap();
    public final kotlinx.coroutines.flow.rachnptu ihpsofjb = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);
    public final RxCallBack<vhwegflt.rkepsjbu.vmkneqpo> vrdkhpbx = new RxCallBack<>();
    public final RxCallBack<vhwegflt.cmdkheqj.vmkneqpo> vryhnwqf = new RxCallBack<>();
    public final RxCallBack<vhwegflt.rmdnweqx.vmkneqpo> cdhnwfbx = new RxCallBack<>();
    public final kotlinx.coroutines.flow.rachnptu rachnptu = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public final void adhwqgfj() {
        this.ihpsofjb.rachnptu(kotlin.collections.neqsfblt.cmhnepox(this.vrmdykex));
    }

    public final long cmdkheqj() {
        long jCurrentTimeMillis;
        Long l = this.rcmdsgjl;
        if (l != null) {
            jCurrentTimeMillis = (SystemClock.elapsedRealtime() + l.longValue()) - this.myweqsfj;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return jCurrentTimeMillis / 1000;
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void cmnpsoju() {
        RxCallBack<vhwegflt.rmdnweqx> rxCallBack;
        RxCallBack<vhwegflt.cmdkheqj> rxCallBack2;
        RxCallBack<vhwegflt.rmykpgbt> rxCallBack3;
        RxCallBack<ReconnectVoiceRoomAttachment> rxCallBack4;
        RxCallBack<vhwegflt.rkepsjbu> rxCallBack5;
        vrmdykex();
        idynwqps idynwqpsVar = this.rayksgxt;
        io.reactivex.disposables.vmkneqpo vmkneqpoVar = this.ivramyku;
        if (idynwqpsVar != null && (rxCallBack5 = idynwqpsVar.cmhnepox) != null) {
            final int i = 1;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack5.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ihpsofjb
                public final /* synthetic */ LuckyBagService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) throws ClassCastException {
                    List<LuckyBagListResponse> listVmkneqpo;
                    LuckyBagService this$0 = this.ivramyku;
                    switch (i) {
                        case 0:
                            int i2 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            final vhwegflt.rmdnweqx.vmkneqpo data = ((vhwegflt.rmdnweqx) obj).getData();
                            if (data != null) {
                                String strVmkneqpo = data.vmkneqpo();
                                if (strVmkneqpo != null && strVmkneqpo.length() != 0) {
                                    this$0.icdkqoxt++;
                                    kotlin.collections.rmkwqpsb.vryhnwqf(this$0.vrmdykex, new irckwqgf.rmykpgbt<LuckyBagListResponse, Boolean>() { // from class: com.voiceroom.services.LuckyBagService$onInit$5$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // irckwqgf.rmykpgbt
                                        public final Boolean invoke(LuckyBagListResponse luckyBagListResponse) {
                                            LuckyBagListResponse bag = luckyBagListResponse;
                                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bag, "bag");
                                            return Boolean.valueOf(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bag.getTxId(), data.vmkneqpo()));
                                        }
                                    });
                                    this$0.adhwqgfj();
                                    this$0.rmdnweqx();
                                }
                                this$0.cdhnwfbx.vmkneqpo(data);
                            }
                            break;
                        case 1:
                            int i3 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rkepsjbu.vmkneqpo data2 = ((vhwegflt.rkepsjbu) obj).getData();
                            if (data2 != null) {
                                this$0.vrdkhpbx.vmkneqpo(data2);
                            }
                            break;
                        case 2:
                            int i4 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            this$0.vrmdykex();
                            break;
                        case 3:
                            int i5 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rmykpgbt.vmkneqpo data3 = ((vhwegflt.rmykpgbt) obj).getData();
                            if (data3 != null && (listVmkneqpo = data3.vmkneqpo()) != null) {
                                this$0.icdkqoxt++;
                                this$0.ihpsofjb(listVmkneqpo);
                                break;
                            }
                            break;
                        default:
                            int i6 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.cmdkheqj.vmkneqpo data4 = ((vhwegflt.cmdkheqj) obj).getData();
                            if (data4 != null) {
                                this$0.vryhnwqf.vmkneqpo(data4);
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar2 = this.rayksgxt;
        if (idynwqpsVar2 != null && (rxCallBack4 = idynwqpsVar2.cdhnwfbx) != null) {
            final int i2 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack4.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ihpsofjb
                public final /* synthetic */ LuckyBagService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) throws ClassCastException {
                    List<LuckyBagListResponse> listVmkneqpo;
                    LuckyBagService this$0 = this.ivramyku;
                    switch (i2) {
                        case 0:
                            int i3 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            final vhwegflt.rmdnweqx.vmkneqpo data = ((vhwegflt.rmdnweqx) obj).getData();
                            if (data != null) {
                                String strVmkneqpo = data.vmkneqpo();
                                if (strVmkneqpo != null && strVmkneqpo.length() != 0) {
                                    this$0.icdkqoxt++;
                                    kotlin.collections.rmkwqpsb.vryhnwqf(this$0.vrmdykex, new irckwqgf.rmykpgbt<LuckyBagListResponse, Boolean>() { // from class: com.voiceroom.services.LuckyBagService$onInit$5$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // irckwqgf.rmykpgbt
                                        public final Boolean invoke(LuckyBagListResponse luckyBagListResponse) {
                                            LuckyBagListResponse bag = luckyBagListResponse;
                                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bag, "bag");
                                            return Boolean.valueOf(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bag.getTxId(), data.vmkneqpo()));
                                        }
                                    });
                                    this$0.adhwqgfj();
                                    this$0.rmdnweqx();
                                }
                                this$0.cdhnwfbx.vmkneqpo(data);
                            }
                            break;
                        case 1:
                            int i4 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rkepsjbu.vmkneqpo data2 = ((vhwegflt.rkepsjbu) obj).getData();
                            if (data2 != null) {
                                this$0.vrdkhpbx.vmkneqpo(data2);
                            }
                            break;
                        case 2:
                            int i5 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            this$0.vrmdykex();
                            break;
                        case 3:
                            int i6 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rmykpgbt.vmkneqpo data3 = ((vhwegflt.rmykpgbt) obj).getData();
                            if (data3 != null && (listVmkneqpo = data3.vmkneqpo()) != null) {
                                this$0.icdkqoxt++;
                                this$0.ihpsofjb(listVmkneqpo);
                                break;
                            }
                            break;
                        default:
                            int i7 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.cmdkheqj.vmkneqpo data4 = ((vhwegflt.cmdkheqj) obj).getData();
                            if (data4 != null) {
                                this$0.vryhnwqf.vmkneqpo(data4);
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar3 = this.rayksgxt;
        if (idynwqpsVar3 != null && (rxCallBack3 = idynwqpsVar3.hnqsgjbt) != null) {
            final int i3 = 3;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack3.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ihpsofjb
                public final /* synthetic */ LuckyBagService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) throws ClassCastException {
                    List<LuckyBagListResponse> listVmkneqpo;
                    LuckyBagService this$0 = this.ivramyku;
                    switch (i3) {
                        case 0:
                            int i4 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            final vhwegflt.rmdnweqx.vmkneqpo data = ((vhwegflt.rmdnweqx) obj).getData();
                            if (data != null) {
                                String strVmkneqpo = data.vmkneqpo();
                                if (strVmkneqpo != null && strVmkneqpo.length() != 0) {
                                    this$0.icdkqoxt++;
                                    kotlin.collections.rmkwqpsb.vryhnwqf(this$0.vrmdykex, new irckwqgf.rmykpgbt<LuckyBagListResponse, Boolean>() { // from class: com.voiceroom.services.LuckyBagService$onInit$5$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // irckwqgf.rmykpgbt
                                        public final Boolean invoke(LuckyBagListResponse luckyBagListResponse) {
                                            LuckyBagListResponse bag = luckyBagListResponse;
                                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bag, "bag");
                                            return Boolean.valueOf(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bag.getTxId(), data.vmkneqpo()));
                                        }
                                    });
                                    this$0.adhwqgfj();
                                    this$0.rmdnweqx();
                                }
                                this$0.cdhnwfbx.vmkneqpo(data);
                            }
                            break;
                        case 1:
                            int i5 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rkepsjbu.vmkneqpo data2 = ((vhwegflt.rkepsjbu) obj).getData();
                            if (data2 != null) {
                                this$0.vrdkhpbx.vmkneqpo(data2);
                            }
                            break;
                        case 2:
                            int i6 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            this$0.vrmdykex();
                            break;
                        case 3:
                            int i7 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rmykpgbt.vmkneqpo data3 = ((vhwegflt.rmykpgbt) obj).getData();
                            if (data3 != null && (listVmkneqpo = data3.vmkneqpo()) != null) {
                                this$0.icdkqoxt++;
                                this$0.ihpsofjb(listVmkneqpo);
                                break;
                            }
                            break;
                        default:
                            int i8 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.cmdkheqj.vmkneqpo data4 = ((vhwegflt.cmdkheqj) obj).getData();
                            if (data4 != null) {
                                this$0.vryhnwqf.vmkneqpo(data4);
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar4 = this.rayksgxt;
        if (idynwqpsVar4 != null && (rxCallBack2 = idynwqpsVar4.mdeqsofl) != null) {
            final int i4 = 4;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack2.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ihpsofjb
                public final /* synthetic */ LuckyBagService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) throws ClassCastException {
                    List<LuckyBagListResponse> listVmkneqpo;
                    LuckyBagService this$0 = this.ivramyku;
                    switch (i4) {
                        case 0:
                            int i5 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            final vhwegflt.rmdnweqx.vmkneqpo data = ((vhwegflt.rmdnweqx) obj).getData();
                            if (data != null) {
                                String strVmkneqpo = data.vmkneqpo();
                                if (strVmkneqpo != null && strVmkneqpo.length() != 0) {
                                    this$0.icdkqoxt++;
                                    kotlin.collections.rmkwqpsb.vryhnwqf(this$0.vrmdykex, new irckwqgf.rmykpgbt<LuckyBagListResponse, Boolean>() { // from class: com.voiceroom.services.LuckyBagService$onInit$5$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // irckwqgf.rmykpgbt
                                        public final Boolean invoke(LuckyBagListResponse luckyBagListResponse) {
                                            LuckyBagListResponse bag = luckyBagListResponse;
                                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bag, "bag");
                                            return Boolean.valueOf(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bag.getTxId(), data.vmkneqpo()));
                                        }
                                    });
                                    this$0.adhwqgfj();
                                    this$0.rmdnweqx();
                                }
                                this$0.cdhnwfbx.vmkneqpo(data);
                            }
                            break;
                        case 1:
                            int i6 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rkepsjbu.vmkneqpo data2 = ((vhwegflt.rkepsjbu) obj).getData();
                            if (data2 != null) {
                                this$0.vrdkhpbx.vmkneqpo(data2);
                            }
                            break;
                        case 2:
                            int i7 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            this$0.vrmdykex();
                            break;
                        case 3:
                            int i8 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.rmykpgbt.vmkneqpo data3 = ((vhwegflt.rmykpgbt) obj).getData();
                            if (data3 != null && (listVmkneqpo = data3.vmkneqpo()) != null) {
                                this$0.icdkqoxt++;
                                this$0.ihpsofjb(listVmkneqpo);
                                break;
                            }
                            break;
                        default:
                            int i9 = LuckyBagService.ivhgbltu;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            vhwegflt.cmdkheqj.vmkneqpo data4 = ((vhwegflt.cmdkheqj) obj).getData();
                            if (data4 != null) {
                                this$0.vryhnwqf.vmkneqpo(data4);
                            }
                            break;
                    }
                }
            }), vmkneqpoVar);
        }
        idynwqps idynwqpsVar5 = this.rayksgxt;
        if (idynwqpsVar5 == null || (rxCallBack = idynwqpsVar5.irmneolu) == null) {
            return;
        }
        final int i5 = 0;
        rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.voiceroom.services.ihpsofjb
            public final /* synthetic */ LuckyBagService ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) throws ClassCastException {
                List<LuckyBagListResponse> listVmkneqpo;
                LuckyBagService this$0 = this.ivramyku;
                switch (i5) {
                    case 0:
                        int i6 = LuckyBagService.ivhgbltu;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        final vhwegflt.rmdnweqx.vmkneqpo data = ((vhwegflt.rmdnweqx) obj).getData();
                        if (data != null) {
                            String strVmkneqpo = data.vmkneqpo();
                            if (strVmkneqpo != null && strVmkneqpo.length() != 0) {
                                this$0.icdkqoxt++;
                                kotlin.collections.rmkwqpsb.vryhnwqf(this$0.vrmdykex, new irckwqgf.rmykpgbt<LuckyBagListResponse, Boolean>() { // from class: com.voiceroom.services.LuckyBagService$onInit$5$1$1
                                    {
                                        super(1);
                                    }

                                    @Override // irckwqgf.rmykpgbt
                                    public final Boolean invoke(LuckyBagListResponse luckyBagListResponse) {
                                        LuckyBagListResponse bag = luckyBagListResponse;
                                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bag, "bag");
                                        return Boolean.valueOf(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bag.getTxId(), data.vmkneqpo()));
                                    }
                                });
                                this$0.adhwqgfj();
                                this$0.rmdnweqx();
                            }
                            this$0.cdhnwfbx.vmkneqpo(data);
                        }
                        break;
                    case 1:
                        int i7 = LuckyBagService.ivhgbltu;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        vhwegflt.rkepsjbu.vmkneqpo data2 = ((vhwegflt.rkepsjbu) obj).getData();
                        if (data2 != null) {
                            this$0.vrdkhpbx.vmkneqpo(data2);
                        }
                        break;
                    case 2:
                        int i8 = LuckyBagService.ivhgbltu;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.vrmdykex();
                        break;
                    case 3:
                        int i9 = LuckyBagService.ivhgbltu;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        vhwegflt.rmykpgbt.vmkneqpo data3 = ((vhwegflt.rmykpgbt) obj).getData();
                        if (data3 != null && (listVmkneqpo = data3.vmkneqpo()) != null) {
                            this$0.icdkqoxt++;
                            this$0.ihpsofjb(listVmkneqpo);
                            break;
                        }
                        break;
                    default:
                        int i10 = LuckyBagService.ivhgbltu;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        vhwegflt.cmdkheqj.vmkneqpo data4 = ((vhwegflt.cmdkheqj) obj).getData();
                        if (data4 != null) {
                            this$0.vryhnwqf.vmkneqpo(data4);
                        }
                        break;
                }
            }
        }), vmkneqpoVar);
    }

    public final void ihpsofjb(List<LuckyBagListResponse> list) {
        Set setEntrySet = this.irdyhqob.entrySet();
        irckwqgf.rmykpgbt<Map.Entry<String, Boolean>, Boolean> rmykpgbtVar = new irckwqgf.rmykpgbt<Map.Entry<String, Boolean>, Boolean>() { // from class: com.voiceroom.services.LuckyBagService$updateLuckyBagList$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final Boolean invoke(Map.Entry<String, Boolean> entry) {
                Map.Entry<String, Boolean> it = entry;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                return Boolean.valueOf((kotlin.jvm.internal.cdhnwfbx.vmkneqpo(it.getValue(), Boolean.TRUE) || this.rayksgxt.cmdkheqj.contains(it.getKey())) ? false : true);
            }
        };
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(setEntrySet, "<this>");
        kotlin.collections.rmkwqpsb.vrdkhpbx(setEntrySet, rmykpgbtVar);
        ArrayList arrayList = this.vrmdykex;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll((Collection) list);
        }
        adhwqgfj();
        rmdnweqx();
    }

    public final LuckyBagListResponse ikhwpfjl(String str) {
        Object next;
        Iterator it = this.vrmdykex.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((LuckyBagListResponse) next).getTxId(), str)) {
                return (LuckyBagListResponse) next;
            }
        }
        next = null;
        return (LuckyBagListResponse) next;
    }

    public final void irdyhqob(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.irdyhqob.put(str, Boolean.TRUE);
        ivramyku();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    public final void ivramyku() {
        long j;
        String txId;
        String txId2;
        long jLongValue;
        final String txId3;
        ArrayList arrayList = this.vrmdykex;
        LuckyBagListResponse luckyBagListResponse = (LuckyBagListResponse) kotlin.collections.neqsfblt.rmkwqpsb(arrayList);
        LinkedHashMap linkedHashMap = this.irdyhqob;
        String str = null;
        if (luckyBagListResponse != null) {
            LuckyBagListResponse luckyBagListResponse2 = !luckyBagListResponse.isWaiting(cmdkheqj()) ? luckyBagListResponse : null;
            if (luckyBagListResponse2 != null && (txId3 = luckyBagListResponse2.getTxId()) != null) {
                if (txId3.length() <= 0) {
                    txId3 = null;
                }
                if (txId3 != null && linkedHashMap.get(txId3) == null) {
                    LinkedHashSet linkedHashSet = this.cmdkheqj;
                    if (!linkedHashSet.contains(txId3)) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        LinkedHashMap linkedHashMap2 = this.rmdnweqx;
                        Long l = (Long) linkedHashMap2.get(txId3);
                        if (jElapsedRealtime >= (l != null ? l.longValue() : 0L)) {
                            linkedHashSet.add(txId3);
                            linkedHashMap2.put(txId3, Long.valueOf(jElapsedRealtime + SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL));
                            rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().cmykgofl(txId3), new irckwqgf.rmykpgbt<rcmqpgjt.akwqpsfx<mynwsgxu>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.LuckyBagService$checkReminderReceiveState$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(rcmqpgjt.akwqpsfx<mynwsgxu> akwqpsfxVar) {
                                    mynwsgxu mynwsgxuVar;
                                    rcmqpgjt.akwqpsfx<mynwsgxu> akwqpsfxVar2 = akwqpsfxVar;
                                    LuckyBagService luckyBagService = this.rayksgxt;
                                    LinkedHashMap linkedHashMap3 = luckyBagService.irdyhqob;
                                    String str2 = txId3;
                                    boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(linkedHashMap3.get(str2), Boolean.TRUE);
                                    LinkedHashMap linkedHashMap4 = luckyBagService.irdyhqob;
                                    if (!zVmkneqpo) {
                                        com.voiceroom.bean.rmykpgbt rmykpgbtVar = luckyBagService.cmnpsoju;
                                        Boolean boolValueOf = null;
                                        String str3 = rmykpgbtVar != null ? rmykpgbtVar.vmkneqpo : null;
                                        if (akwqpsfxVar2 != null && (mynwsgxuVar = (mynwsgxu) akwqpsfxVar2.cmnpsoju()) != null && str3 != null && str3.length() != 0) {
                                            Collection collectionCmnpsoju = mynwsgxuVar.cmnpsoju();
                                            if (collectionCmnpsoju == null) {
                                                collectionCmnpsoju = EmptyList.rayksgxt;
                                            }
                                            Collection<irhwpgfj> collection = (Iterable) collectionCmnpsoju;
                                            boolean z = false;
                                            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                                                for (irhwpgfj irhwpgfjVar : collection) {
                                                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(irhwpgfjVar != null ? irhwpgfjVar.ikhwpfjl() : null, str3)) {
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            boolValueOf = Boolean.valueOf(z);
                                        }
                                        linkedHashMap4.put(str2, boolValueOf);
                                    }
                                    Log.d(luckyBagService.ikhwpfjl, "福袋实际领取结果：id=" + str2 + ", received=" + linkedHashMap4.get(str2));
                                    luckyBagService.ivramyku();
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.LuckyBagService$checkReminderReceiveState$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // irckwqgf.cdhnwfbx
                                public final kotlin.cdhnwfbx invoke(Integer num, String str2) {
                                    int iIntValue = ((Number) num).intValue();
                                    String msg = str2;
                                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(msg, "msg");
                                    LuckyBagService luckyBagService = this.rayksgxt;
                                    String str3 = luckyBagService.ikhwpfjl;
                                    StringBuilder sb = new StringBuilder("福袋领取结果查询失败：id=");
                                    String str4 = txId3;
                                    rweobxtu.ameqpsol.vrdkhpbx(sb, str4, ", code=", iIntValue, ", msg=");
                                    sb.append(msg);
                                    Log.w(str3, sb.toString());
                                    LinkedHashMap linkedHashMap3 = luckyBagService.irdyhqob;
                                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(linkedHashMap3.get(str4), Boolean.TRUE)) {
                                        linkedHashMap3.put(str4, (Object) null);
                                    }
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.LuckyBagService$checkReminderReceiveState$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // irckwqgf.vmkneqpo
                                public final kotlin.cdhnwfbx invoke() {
                                    this.rayksgxt.cmdkheqj.remove(txId3);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, false, 3L, 16), this.ivramyku);
                        }
                    }
                }
            }
        }
        if (luckyBagListResponse != null) {
            Long expireTimestamp = luckyBagListResponse.getExpireTimestamp();
            if (expireTimestamp != null) {
                jLongValue = expireTimestamp.longValue() - cmdkheqj();
                if (jLongValue < 0) {
                    jLongValue = 0;
                }
            } else {
                Long endTimestamp = luckyBagListResponse.getEndTimestamp();
                jLongValue = endTimestamp != null ? endTimestamp.longValue() : 0L;
                if (jLongValue < 0) {
                    jLongValue = 0;
                }
            }
            j = jLongValue;
        } else {
            j = 0;
        }
        boolean z = (luckyBagListResponse == null || (txId2 = luckyBagListResponse.getTxId()) == null) ? false : !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(linkedHashMap.get(txId2), Boolean.TRUE);
        if (1 <= j && j < 11) {
            String txId4 = luckyBagListResponse != null ? luckyBagListResponse.getTxId() : null;
            str = "id=" + txId4 + ", received=" + linkedHashMap.get(luckyBagListResponse != null ? luckyBagListResponse.getTxId() : null) + ", canRemind=" + z;
        }
        if (str != null && !str.equals(this.rmykpgbt)) {
            Log.d(this.ikhwpfjl, "福袋提醒窗口：remaining=" + j + ", " + str);
        }
        this.rmykpgbt = str;
        kotlinx.coroutines.flow.rachnptu rachnptuVar = this.rachnptu;
        int size = arrayList.size();
        long jRemainingSeconds = luckyBagListResponse != null ? luckyBagListResponse.remainingSeconds(cmdkheqj()) : 0L;
        if (luckyBagListResponse == null || (txId = luckyBagListResponse.getTxId()) == null) {
            txId = "";
        }
        rachnptuVar.rachnptu(new com.voiceroom.bean.ikhwpfjl(size, jRemainingSeconds, txId, j, z));
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void rayksgxt() {
        vrmdykex();
    }

    public final void rmdnweqx() {
        rmykpgbt();
        long jCmdkheqj = cmdkheqj();
        ArrayList arrayList = this.vrmdykex;
        if (kotlin.collections.rmkwqpsb.vryhnwqf(arrayList, new LuckyBagService$removeInvalidLuckyBags$1(jCmdkheqj))) {
            adhwqgfj();
        }
        ivramyku();
        if (arrayList.isEmpty()) {
            return;
        }
        this.ircmdwst = ivrknqgj.rmdnweqx.interval(1L, TimeUnit.SECONDS).observeOn(ivrcdeqf.vmkneqpo.vmkneqpo()).subscribe(new rmykpgbt(0, new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.LuckyBagService$startLuckyBagTimeDown$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                LuckyBagService luckyBagService = this.rayksgxt;
                for (LuckyBagListResponse luckyBagListResponse : luckyBagService.vrmdykex) {
                    if (luckyBagListResponse.getExpireTimestamp() == null) {
                        Long endTimestamp = luckyBagListResponse.getEndTimestamp();
                        long jLongValue = (endTimestamp != null ? endTimestamp.longValue() : 0L) - 1;
                        luckyBagListResponse.setEndTimestamp(Long.valueOf(jLongValue >= 0 ? jLongValue : 0L));
                    }
                }
                long jCmdkheqj2 = luckyBagService.cmdkheqj();
                ArrayList arrayList2 = luckyBagService.vrmdykex;
                if (kotlin.collections.rmkwqpsb.vryhnwqf(arrayList2, new LuckyBagService$removeInvalidLuckyBags$1(jCmdkheqj2))) {
                    luckyBagService.adhwqgfj();
                    luckyBagService.vrmdykex();
                }
                luckyBagService.ivramyku();
                if (arrayList2.isEmpty()) {
                    luckyBagService.rmykpgbt();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }), new rmykpgbt(1, new irckwqgf.rmykpgbt<Throwable, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.LuckyBagService$startLuckyBagTimeDown$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Throwable th) {
                int i = LuckyBagService.ivhgbltu;
                LuckyBagService luckyBagService = this.rayksgxt;
                luckyBagService.rmykpgbt();
                luckyBagService.ivramyku();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void rmykpgbt() {
        io.reactivex.disposables.cmnpsoju cmnpsojuVar = this.ircmdwst;
        if (cmnpsojuVar != null) {
            cmnpsojuVar.dispose();
        }
        this.ircmdwst = null;
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void vmkneqpo() {
        rmykpgbt();
    }

    public final void vrmdykex() {
        String strVmnepjlt;
        VoiceRoomInfoBean voiceRoomInfoBean = this.vmkneqpo;
        if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null || this.rmkwqpsb) {
            return;
        }
        this.rmkwqpsb = true;
        final long j = this.icdkqoxt;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().ichnqpsf(strVmnepjlt), new irckwqgf.rmykpgbt<rcmqpgjt.akwqpsfx<List<? extends LuckyBagListResponse>>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.LuckyBagService$getRoomLuckyBagList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcmqpgjt.akwqpsfx<List<? extends LuckyBagListResponse>> akwqpsfxVar) {
                String strRayksgxt;
                Long lIrdyhqob;
                rcmqpgjt.akwqpsfx<List<? extends LuckyBagListResponse>> akwqpsfxVar2 = akwqpsfxVar;
                LuckyBagService luckyBagService = this;
                if (akwqpsfxVar2 != null && (strRayksgxt = akwqpsfxVar2.rayksgxt()) != null && (lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(strRayksgxt)) != null) {
                    long jLongValue = lIrdyhqob.longValue();
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    luckyBagService.myweqsfj = jElapsedRealtime2;
                    luckyBagService.rcmdsgjl = Long.valueOf(((jElapsedRealtime2 - jElapsedRealtime) / 2) + jLongValue);
                }
                if (j == luckyBagService.icdkqoxt) {
                    luckyBagService.ihpsofjb(akwqpsfxVar2 != null ? (List) akwqpsfxVar2.cmnpsoju() : null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.services.LuckyBagService$getRoomLuckyBagList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final kotlin.cdhnwfbx invoke() {
                LuckyBagService luckyBagService = this.rayksgxt;
                luckyBagService.rmkwqpsb = false;
                if (j != luckyBagService.icdkqoxt) {
                    luckyBagService.vrmdykex();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, true, null, 50), this.ivramyku);
    }

    @Override // com.voiceroom.base.vmkneqpo
    public final void ameqpsol() {
    }
}