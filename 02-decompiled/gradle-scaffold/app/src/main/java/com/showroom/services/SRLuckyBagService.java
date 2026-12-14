package com.showroom.services;

import com.example.common.utils.RxCallBack;
import com.net.retrofit.bean.LuckyBagListResponse;
import com.net.retrofit.http.RetrofitManager2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.neqsfblt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.vmnepjlt;
import rcmqpgjt.akwqpsfx;

public final class SRLuckyBagService extends vmkneqpo {
    public boolean irdyhqob;
    public final ArrayList ameqpsol = new ArrayList();
    public final kotlinx.coroutines.flow.rachnptu rayksgxt = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);
    public final RxCallBack<racmeofx.ihpsofjb.vmkneqpo> ivramyku = new RxCallBack<>();
    public final RxCallBack<racmeofx.ikhwpfjl.vmkneqpo> adhwqgfj = new RxCallBack<>();
    public final RxCallBack<racmeofx.vrmdykex.vmkneqpo> ikhwpfjl = new RxCallBack<>();
    public final kotlinx.coroutines.flow.rachnptu vrmdykex = kotlinx.coroutines.flow.ircmdwst.vmkneqpo(1, 2);

    @Override // com.showroom.services.vmkneqpo
    public final void ameqpsol() {
        RxCallBack<racmeofx.vrmdykex> rxCallBack;
        RxCallBack<racmeofx.ikhwpfjl> rxCallBack2;
        RxCallBack<racmeofx.irdyhqob> rxCallBack3;
        RxCallBack<racmeofx.ihpsofjb> rxCallBack4;
        kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().ichnqpsf(ServiceManager.vmkneqpo.vmkneqpo()), new irckwqgf.rmykpgbt<akwqpsfx<List<? extends LuckyBagListResponse>>, kotlin.cdhnwfbx>() { // from class: com.showroom.services.SRLuckyBagService$getRoomLuckyBagList$1$1

            @cwepslxu.ameqpsol(c = "com.showroom.services.SRLuckyBagService$getRoomLuckyBagList$1$1$2", f = "SRLuckyBagService.kt", l = {118}, m = "invokeSuspend")
            final class AnonymousClass2 extends SuspendLambda implements irckwqgf.cdhnwfbx<vmnepjlt, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx>, Object> {
                public final /* synthetic */ SRLuckyBagService adhwqgfj;
                public int ivramyku;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(SRLuckyBagService sRLuckyBagService, kotlin.coroutines.ameqpsol<? super AnonymousClass2> ameqpsolVar) {
                    super(2, ameqpsolVar);
                    this.adhwqgfj = sRLuckyBagService;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.ameqpsol<kotlin.cdhnwfbx> create(Object obj, kotlin.coroutines.ameqpsol<?> ameqpsolVar) {
                    return new AnonymousClass2(this.adhwqgfj, ameqpsolVar);
                }

                @Override // irckwqgf.cdhnwfbx
                public final Object invoke(vmnepjlt vmnepjltVar, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx> ameqpsolVar) {
                    return ((AnonymousClass2) create(vmnepjltVar, ameqpsolVar)).invokeSuspend(kotlin.cdhnwfbx.vmkneqpo);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws IllegalStateException {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.rayksgxt;
                    int i = this.ivramyku;
                    if (i == 0) {
                        kotlin.ihpsofjb.cmnpsoju(obj);
                        SRLuckyBagService sRLuckyBagService = this.adhwqgfj;
                        kotlinx.coroutines.flow.rachnptu rachnptuVar = sRLuckyBagService.rayksgxt;
                        ArrayList arrayList = sRLuckyBagService.ameqpsol;
                        this.ivramyku = 1;
                        if (rachnptuVar.vmkneqpo(arrayList, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ihpsofjb.cmnpsoju(obj);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }

            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<List<? extends LuckyBagListResponse>> akwqpsfxVar) {
                Collection collection;
                akwqpsfx<List<? extends LuckyBagListResponse>> akwqpsfxVar2 = akwqpsfxVar;
                SRLuckyBagService sRLuckyBagService = this.rayksgxt;
                sRLuckyBagService.ameqpsol.clear();
                if (akwqpsfxVar2 != null && (collection = (List) akwqpsfxVar2.cmnpsoju()) != null) {
                    sRLuckyBagService.ameqpsol.addAll(collection);
                }
                sRLuckyBagService.rayksgxt();
                iramdesf.cdhnwfbx(sRLuckyBagService.cmnpsoju, null, null, new AnonymousClass2(sRLuckyBagService, null), 3);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, true, null, 54);
        vrmheofx.vmkneqpo vmkneqpoVar = ServiceManager.cmnpsoju;
        io.reactivex.disposables.vmkneqpo vmkneqpoVar2 = this.vmkneqpo;
        if (vmkneqpoVar != null && (rxCallBack4 = vmkneqpoVar.rayksgxt) != null) {
            final int i = 1;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack4.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.showroom.services.ircmdwst
                public final /* synthetic */ SRLuckyBagService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Collection collectionVmkneqpo;
                    switch (i) {
                        case 0:
                            SRLuckyBagService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            racmeofx.irdyhqob.vmkneqpo data = ((racmeofx.irdyhqob) obj).getData();
                            if (data != null && (collectionVmkneqpo = data.vmkneqpo()) != null) {
                                ArrayList arrayList = this$0.ameqpsol;
                                arrayList.clear();
                                arrayList.addAll(collectionVmkneqpo);
                                this$0.rayksgxt();
                                iramdesf.cdhnwfbx(this$0.cmnpsoju, null, null, new SRLuckyBagService$onInitRoom$2$1$1(this$0, null), 3);
                                break;
                            }
                            break;
                        case 1:
                            SRLuckyBagService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            racmeofx.ihpsofjb.vmkneqpo data2 = ((racmeofx.ihpsofjb) obj).getData();
                            if (data2 != null) {
                                this$1.ivramyku.vmkneqpo(data2);
                            }
                            break;
                        case 2:
                            SRLuckyBagService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            racmeofx.ikhwpfjl.vmkneqpo data3 = ((racmeofx.ikhwpfjl) obj).getData();
                            if (data3 != null) {
                                this$2.adhwqgfj.vmkneqpo(data3);
                            }
                            break;
                        default:
                            SRLuckyBagService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            racmeofx.vrmdykex.vmkneqpo data4 = ((racmeofx.vrmdykex) obj).getData();
                            if (data4 != null) {
                                this$3.ikhwpfjl.vmkneqpo(data4);
                            }
                            break;
                    }
                }
            }), vmkneqpoVar2);
        }
        if (vmkneqpoVar != null && (rxCallBack3 = vmkneqpoVar.ikhwpfjl) != null) {
            final int i2 = 0;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack3.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.showroom.services.ircmdwst
                public final /* synthetic */ SRLuckyBagService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Collection collectionVmkneqpo;
                    switch (i2) {
                        case 0:
                            SRLuckyBagService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            racmeofx.irdyhqob.vmkneqpo data = ((racmeofx.irdyhqob) obj).getData();
                            if (data != null && (collectionVmkneqpo = data.vmkneqpo()) != null) {
                                ArrayList arrayList = this$0.ameqpsol;
                                arrayList.clear();
                                arrayList.addAll(collectionVmkneqpo);
                                this$0.rayksgxt();
                                iramdesf.cdhnwfbx(this$0.cmnpsoju, null, null, new SRLuckyBagService$onInitRoom$2$1$1(this$0, null), 3);
                                break;
                            }
                            break;
                        case 1:
                            SRLuckyBagService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            racmeofx.ihpsofjb.vmkneqpo data2 = ((racmeofx.ihpsofjb) obj).getData();
                            if (data2 != null) {
                                this$1.ivramyku.vmkneqpo(data2);
                            }
                            break;
                        case 2:
                            SRLuckyBagService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            racmeofx.ikhwpfjl.vmkneqpo data3 = ((racmeofx.ikhwpfjl) obj).getData();
                            if (data3 != null) {
                                this$2.adhwqgfj.vmkneqpo(data3);
                            }
                            break;
                        default:
                            SRLuckyBagService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            racmeofx.vrmdykex.vmkneqpo data4 = ((racmeofx.vrmdykex) obj).getData();
                            if (data4 != null) {
                                this$3.ikhwpfjl.vmkneqpo(data4);
                            }
                            break;
                    }
                }
            }), vmkneqpoVar2);
        }
        if (vmkneqpoVar != null && (rxCallBack2 = vmkneqpoVar.ivramyku) != null) {
            final int i3 = 2;
            rayknepf.vmkneqpo.vrdkhpbx(rxCallBack2.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.showroom.services.ircmdwst
                public final /* synthetic */ SRLuckyBagService ivramyku;

                {
                    this.ivramyku = this;
                }

                @Override // amdyhsgb.ikhwpfjl
                public final void accept(Object obj) {
                    Collection collectionVmkneqpo;
                    switch (i3) {
                        case 0:
                            SRLuckyBagService this$0 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                            racmeofx.irdyhqob.vmkneqpo data = ((racmeofx.irdyhqob) obj).getData();
                            if (data != null && (collectionVmkneqpo = data.vmkneqpo()) != null) {
                                ArrayList arrayList = this$0.ameqpsol;
                                arrayList.clear();
                                arrayList.addAll(collectionVmkneqpo);
                                this$0.rayksgxt();
                                iramdesf.cdhnwfbx(this$0.cmnpsoju, null, null, new SRLuckyBagService$onInitRoom$2$1$1(this$0, null), 3);
                                break;
                            }
                            break;
                        case 1:
                            SRLuckyBagService this$1 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                            racmeofx.ihpsofjb.vmkneqpo data2 = ((racmeofx.ihpsofjb) obj).getData();
                            if (data2 != null) {
                                this$1.ivramyku.vmkneqpo(data2);
                            }
                            break;
                        case 2:
                            SRLuckyBagService this$2 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                            racmeofx.ikhwpfjl.vmkneqpo data3 = ((racmeofx.ikhwpfjl) obj).getData();
                            if (data3 != null) {
                                this$2.adhwqgfj.vmkneqpo(data3);
                            }
                            break;
                        default:
                            SRLuckyBagService this$3 = this.ivramyku;
                            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                            racmeofx.vrmdykex.vmkneqpo data4 = ((racmeofx.vrmdykex) obj).getData();
                            if (data4 != null) {
                                this$3.ikhwpfjl.vmkneqpo(data4);
                            }
                            break;
                    }
                }
            }), vmkneqpoVar2);
        }
        if (vmkneqpoVar == null || (rxCallBack = vmkneqpoVar.adhwqgfj) == null) {
            return;
        }
        final int i4 = 3;
        rayknepf.vmkneqpo.vrdkhpbx(rxCallBack.cmnpsoju(new amdyhsgb.ikhwpfjl(this) { // from class: com.showroom.services.ircmdwst
            public final /* synthetic */ SRLuckyBagService ivramyku;

            {
                this.ivramyku = this;
            }

            @Override // amdyhsgb.ikhwpfjl
            public final void accept(Object obj) {
                Collection collectionVmkneqpo;
                switch (i4) {
                    case 0:
                        SRLuckyBagService this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        racmeofx.irdyhqob.vmkneqpo data = ((racmeofx.irdyhqob) obj).getData();
                        if (data != null && (collectionVmkneqpo = data.vmkneqpo()) != null) {
                            ArrayList arrayList = this$0.ameqpsol;
                            arrayList.clear();
                            arrayList.addAll(collectionVmkneqpo);
                            this$0.rayksgxt();
                            iramdesf.cdhnwfbx(this$0.cmnpsoju, null, null, new SRLuckyBagService$onInitRoom$2$1$1(this$0, null), 3);
                            break;
                        }
                        break;
                    case 1:
                        SRLuckyBagService this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        racmeofx.ihpsofjb.vmkneqpo data2 = ((racmeofx.ihpsofjb) obj).getData();
                        if (data2 != null) {
                            this$1.ivramyku.vmkneqpo(data2);
                        }
                        break;
                    case 2:
                        SRLuckyBagService this$2 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$2, "this$0");
                        racmeofx.ikhwpfjl.vmkneqpo data3 = ((racmeofx.ikhwpfjl) obj).getData();
                        if (data3 != null) {
                            this$2.adhwqgfj.vmkneqpo(data3);
                        }
                        break;
                    default:
                        SRLuckyBagService this$3 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$3, "this$0");
                        racmeofx.vrmdykex.vmkneqpo data4 = ((racmeofx.vrmdykex) obj).getData();
                        if (data4 != null) {
                            this$3.ikhwpfjl.vmkneqpo(data4);
                        }
                        break;
                }
            }
        }), vmkneqpoVar2);
    }

    public final void rayksgxt() {
        Long endTimestamp;
        if (this.irdyhqob) {
            return;
        }
        ArrayList arrayList = this.ameqpsol;
        if (kotlin.collections.rmkwqpsb.vryhnwqf(arrayList, new irckwqgf.rmykpgbt<LuckyBagListResponse, Boolean>() { // from class: com.showroom.services.SRLuckyBagService$startLuckyBagTimeDown$1
            /* JADX WARN: Code duplicated, block: B:8:0x0021  */
            @Override // irckwqgf.rmykpgbt
            public final Boolean invoke(LuckyBagListResponse luckyBagListResponse) throws NullPointerException {
                boolean z;
                LuckyBagListResponse it = luckyBagListResponse;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                if (it.getEndTimestamp() != null) {
                    Long endTimestamp2 = it.getEndTimestamp();
                    kotlin.jvm.internal.cdhnwfbx.ameqpsol(endTimestamp2);
                    if (endTimestamp2.longValue() <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        })) {
            SRLuckyBagService$startLuckyBagTimeDown$2 sRLuckyBagService$startLuckyBagTimeDown$2 = new SRLuckyBagService$startLuckyBagTimeDown$2(this, null);
            kotlinx.coroutines.internal.vrmdykex vrmdykexVar = this.cmnpsoju;
            iramdesf.cdhnwfbx(vrmdykexVar, null, null, sRLuckyBagService$startLuckyBagTimeDown$2, 3);
            iramdesf.cdhnwfbx(vrmdykexVar, null, null, new SRLuckyBagService$emitLuckyBagFloatData$1$1(this, (LuckyBagListResponse) neqsfblt.rmkwqpsb(arrayList), null), 3);
        }
        LuckyBagListResponse luckyBagListResponse = (LuckyBagListResponse) neqsfblt.rmkwqpsb(arrayList);
        if (luckyBagListResponse == null || (endTimestamp = luckyBagListResponse.getEndTimestamp()) == null) {
            return;
        }
        long jLongValue = endTimestamp.longValue();
        this.irdyhqob = true;
        io.reactivex.disposables.cmnpsoju cmnpsojuVarSubscribe = ivrknqgj.rmdnweqx.interval(1L, TimeUnit.SECONDS).take(jLongValue).observeOn(ivrcdeqf.vmkneqpo.vmkneqpo()).subscribe(new rcmdsgjl(0, new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.showroom.services.SRLuckyBagService$startLuckyBagTimeDown$3

            @cwepslxu.ameqpsol(c = "com.showroom.services.SRLuckyBagService$startLuckyBagTimeDown$3$2", f = "SRLuckyBagService.kt", l = {144}, m = "invokeSuspend")
            final class AnonymousClass2 extends SuspendLambda implements irckwqgf.cdhnwfbx<vmnepjlt, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx>, Object> {
                public final /* synthetic */ SRLuckyBagService adhwqgfj;
                public int ivramyku;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(SRLuckyBagService sRLuckyBagService, kotlin.coroutines.ameqpsol<? super AnonymousClass2> ameqpsolVar) {
                    super(2, ameqpsolVar);
                    this.adhwqgfj = sRLuckyBagService;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.ameqpsol<kotlin.cdhnwfbx> create(Object obj, kotlin.coroutines.ameqpsol<?> ameqpsolVar) {
                    return new AnonymousClass2(this.adhwqgfj, ameqpsolVar);
                }

                @Override // irckwqgf.cdhnwfbx
                public final Object invoke(vmnepjlt vmnepjltVar, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx> ameqpsolVar) {
                    return ((AnonymousClass2) create(vmnepjltVar, ameqpsolVar)).invokeSuspend(kotlin.cdhnwfbx.vmkneqpo);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws IllegalStateException {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.rayksgxt;
                    int i = this.ivramyku;
                    if (i == 0) {
                        kotlin.ihpsofjb.cmnpsoju(obj);
                        SRLuckyBagService sRLuckyBagService = this.adhwqgfj;
                        kotlinx.coroutines.flow.rachnptu rachnptuVar = sRLuckyBagService.rayksgxt;
                        ArrayList arrayList = sRLuckyBagService.ameqpsol;
                        this.ivramyku = 1;
                        if (rachnptuVar.vmkneqpo(arrayList, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ihpsofjb.cmnpsoju(obj);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }

            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) throws ClassCastException {
                SRLuckyBagService sRLuckyBagService = this.rayksgxt;
                boolean zVryhnwqf = kotlin.collections.rmkwqpsb.vryhnwqf(sRLuckyBagService.ameqpsol, new irckwqgf.rmykpgbt<LuckyBagListResponse, Boolean>() { // from class: com.showroom.services.SRLuckyBagService$startLuckyBagTimeDown$3.1
                    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
                    @Override // irckwqgf.rmykpgbt
                    public final Boolean invoke(LuckyBagListResponse luckyBagListResponse2) throws NullPointerException {
                        boolean z;
                        LuckyBagListResponse it = luckyBagListResponse2;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                        if (it.getEndTimestamp() != null) {
                            Long endTimestamp2 = it.getEndTimestamp();
                            kotlin.jvm.internal.cdhnwfbx.ameqpsol(endTimestamp2);
                            if (endTimestamp2.longValue() <= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                });
                kotlinx.coroutines.internal.vrmdykex vrmdykexVar2 = sRLuckyBagService.cmnpsoju;
                if (zVryhnwqf) {
                    iramdesf.cdhnwfbx(vrmdykexVar2, null, null, new AnonymousClass2(sRLuckyBagService, null), 3);
                }
                ArrayList<LuckyBagListResponse> arrayList2 = sRLuckyBagService.ameqpsol;
                for (LuckyBagListResponse luckyBagListResponse2 : arrayList2) {
                    Long endTimestamp2 = luckyBagListResponse2.getEndTimestamp();
                    luckyBagListResponse2.setEndTimestamp(Long.valueOf((endTimestamp2 != null ? endTimestamp2.longValue() : 1L) - 1));
                }
                iramdesf.cdhnwfbx(vrmdykexVar2, null, null, new SRLuckyBagService$emitLuckyBagFloatData$1$1(sRLuckyBagService, (LuckyBagListResponse) neqsfblt.rmkwqpsb(arrayList2), null), 3);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }), new rcmdsgjl(1, new irckwqgf.rmykpgbt<Throwable, kotlin.cdhnwfbx>() { // from class: com.showroom.services.SRLuckyBagService$startLuckyBagTimeDown$4
            @Override // irckwqgf.rmykpgbt
            public final /* bridge */ /* synthetic */ kotlin.cdhnwfbx invoke(Throwable th) {
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }), new amdyhsgb.vmkneqpo() { // from class: com.showroom.services.myweqsfj
            @Override // amdyhsgb.vmkneqpo
            public final void run() {
                SRLuckyBagService this$0 = this.rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                this$0.irdyhqob = false;
                this$0.rayksgxt();
            }
        });
        kotlin.jvm.internal.cdhnwfbx.ivramyku(cmnpsojuVarSubscribe, "private fun startLuckyBa…RoomExitDisposable)\n    }");
        rayknepf.vmkneqpo.vrdkhpbx(cmnpsojuVarSubscribe, this.vmkneqpo);
    }

    @Override // com.showroom.services.vmkneqpo
    public final void cmnpsoju() {
    }

    @Override // com.showroom.services.vmkneqpo
    public final void vmkneqpo() {
    }
}