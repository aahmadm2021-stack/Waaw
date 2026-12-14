package com.example.common.utils.domain;

import com.bufallobill.pikatburungributmerdu.R;

import akeqsjxt.icdkqoxt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.irdyhqob;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.log.L;
import com.example.module_net.http.RetrofitManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.EmptyList;
import kotlin.collections.rmdnweqx;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.rmykpgbt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.irayejlu;
import okhttp3.neqsfblt;
import rcmqpgjt.rmhqgjlx;

public final class SwitchDomainDialog extends BaseDialogFragment<icdkqoxt> {

    public static final vmkneqpo f٧٠٩٩vrdkhpbx = new vmkneqpo(null);

    public String f٧١٠٠adhwqgfj;

    public final neqsfblt f٧١٠٢ihpsofjb;

    public SwitchDomainAuto f٧١٠٣ikhwpfjl;

    public String f٧١٠٤irdyhqob;

    public String f٧١٠٧rmdnweqx;

    public SwitchDomainAssign f٧١٠٩vrmdykex;

    public final String f٧١٠٦rayksgxt = "域名检测弹窗";

    public boolean f٧١٠٥ivramyku = true;

    public boolean f٧١٠١cmdkheqj = true;

    public long f٧١٠٨rmykpgbt = Long.MAX_VALUE;

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    public SwitchDomainDialog() {
        neqsfblt.vmkneqpo vmkneqpoVar = new neqsfblt.vmkneqpo();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        vmkneqpoVar.vmkneqpo(15L, timeUnit);
        vmkneqpoVar.ameqpsol(15L, timeUnit);
        this.f٧١٠٢ihpsofjb = new neqsfblt(vmkneqpoVar);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3 A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:22:0x005f, B:24:0x00a3, B:26:0x00a7, B:29:0x00b3, B:38:0x0116), top: B:44:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7 A[Catch: Exception -> 0x00ac, TryCatch #0 {Exception -> 0x00ac, blocks: (B:22:0x005f, B:24:0x00a3, B:26:0x00a7, B:29:0x00b3, B:38:0x0116), top: B:44:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x0116 A[Catch: Exception -> 0x00ac, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ac, blocks: (B:22:0x005f, B:24:0x00a3, B:26:0x00a7, B:29:0x00b3, B:38:0x0116), top: B:44:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ad -> B:40:0x0136). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c7 -> B:33:0x00cb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0116 -> B:41:0x0146). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object vrahqpbl(com.example.common.utils.domain.SwitchDomainDialog r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.common.utils.domain.SwitchDomainDialog.vrahqpbl(com.example.common.utils.domain.SwitchDomainDialog, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final void bindData() {
        Collection collectionVmkneqpo;
        Map<String, String> mapVmkneqpo;
        String strCmnpsoju;
        Map<String, String> mapVmkneqpo2;
        Bundle arguments = getArguments();
        this.f٧١٠٥ivramyku = arguments != null ? arguments.getBoolean("isNetError") : true;
        Bundle arguments2 = getArguments();
        this.f٧١٠٠adhwqgfj = arguments2 != null ? arguments2.getString("method") : null;
        Bundle arguments3 = getArguments();
        this.f٧١٠٣ikhwpfjl = (SwitchDomainAuto) (arguments3 != null ? arguments3.getSerializable("autoDomains") : null);
        Bundle arguments4 = getArguments();
        this.f٧١٠٩vrmdykex = (SwitchDomainAssign) (arguments4 != null ? arguments4.getSerializable("countryDomains") : null);
        Bundle arguments5 = getArguments();
        this.f٧١٠٤irdyhqob = arguments5 != null ? arguments5.getString("userDomain") : null;
        this.mBinding.ameqpsol.setText(getString(this.f٧١٠٥ivramyku ? R.string.text_domain_fail : R.string.text_domain_check));
        setCancelable(false);
        this.mBinding.cmnpsoju.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 1));
        String str = this.f٧١٠٠adhwqgfj;
        String str2 = this.f٧١٠٦rayksgxt;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 2020783) {
                if (iHashCode != 2614219) {
                    if (iHashCode == 1675813750 && str.equals("COUNTRY")) {
                        if (this.f٧١٠٩vrmdykex != null) {
                            L.ameqpsol(str2, "配置: country");
                            ArrayList arrayList = new ArrayList();
                            SwitchDomainAssign switchDomainAssign = this.f٧١٠٩vrmdykex;
                            if (switchDomainAssign != null && (mapVmkneqpo2 = switchDomainAssign.vmkneqpo()) != null && mapVmkneqpo2.containsKey(RetrofitManager.vmkneqpo())) {
                                SwitchDomainAssign switchDomainAssign2 = this.f٧١٠٩vrmdykex;
                                mapVmkneqpo = switchDomainAssign2 != null ? switchDomainAssign2.vmkneqpo() : null;
                                cdhnwfbx.ameqpsol(mapVmkneqpo);
                                String str3 = (String) mapVmkneqpo.get(RetrofitManager.vmkneqpo());
                                cdhnwfbx.ameqpsol(str3);
                                arrayList.add(str3);
                            }
                            SwitchDomainAssign switchDomainAssign3 = this.f٧١٠٩vrmdykex;
                            if (switchDomainAssign3 != null && (strCmnpsoju = switchDomainAssign3.cmnpsoju()) != null) {
                                arrayList.add(strCmnpsoju);
                            }
                            mdkepoxu(arrayList);
                            return;
                        }
                        return;
                    }
                } else if (str.equals("USER")) {
                    if (this.f٧١٠٤irdyhqob != null) {
                        L.ameqpsol(str2, "配置: user");
                        ArrayList arrayList2 = new ArrayList();
                        String str4 = this.f٧١٠٤irdyhqob;
                        cdhnwfbx.ameqpsol(str4);
                        arrayList2.add(str4);
                        mdkepoxu(arrayList2);
                        return;
                    }
                    return;
                }
            } else if (str.equals("AUTO")) {
                SwitchDomainAuto switchDomainAuto = this.f٧١٠٣ikhwpfjl;
                if (switchDomainAuto == null || (collectionVmkneqpo = switchDomainAuto.vmkneqpo()) == null || collectionVmkneqpo.isEmpty()) {
                    return;
                }
                L.ameqpsol(str2, "配置: auto");
                SwitchDomainAuto switchDomainAuto2 = this.f٧١٠٣ikhwpfjl;
                mapVmkneqpo = switchDomainAuto2 != null ? switchDomainAuto2.vmkneqpo() : null;
                cdhnwfbx.ameqpsol(mapVmkneqpo);
                mdkepoxu(mapVmkneqpo);
                return;
            }
        }
        L.ameqpsol(str2, "配置: local");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(rmdnweqx.cmnpsoju(irahepot.vmkneqpo.vmkneqpo));
        mdkepoxu(arrayList3);
    }

    @Override // com.example.common.basemvp.dialog.BaseDialogFragment
    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_switch_domain, viewGroup, false);
        ConstraintLayout constraintLayout = constraintLayoutInflate;
        int i = R.id.loading;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.loading, constraintLayoutInflate) != null) {
            i = R.id.tvCancel;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tvTips;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    return new icdkqoxt(constraintLayout, textViewIcdkqoxt, textViewIcdkqoxt2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final Object iadhwegf(String str) {
        SwitchDomainAuto switchDomainAutoCmnpsoju;
        Collection collectionVmkneqpo;
        String str2 = this.f٧١٠٦rayksgxt;
        try {
            ArrayList arrayList = new ArrayList();
            if (cdhnwfbx.vmkneqpo(((rmhqgjlx) new Gson().fromJson(str, new TypeToken<rmhqgjlx<?>>() { // from class: com.example.common.utils.domain.SwitchDomainDialog$parseRemoteDomains$data$1
            }.getType())).cmnpsoju(), "SWITCH_DOMAIN") && (switchDomainAutoCmnpsoju = ((SwitchDomainDataBean) ((rmhqgjlx) new Gson().fromJson(str, new TypeToken<rmhqgjlx<SwitchDomainDataBean>>() { // from class: com.example.common.utils.domain.SwitchDomainDialog$parseRemoteDomains$data$2
            }.getType())).vmkneqpo()).cmnpsoju()) != null && (collectionVmkneqpo = switchDomainAutoCmnpsoju.vmkneqpo()) != null && !collectionVmkneqpo.isEmpty()) {
                L.ameqpsol(str2, "保底AUTO");
                Collection collectionVmkneqpo2 = switchDomainAutoCmnpsoju.vmkneqpo();
                cdhnwfbx.ameqpsol(collectionVmkneqpo2);
                arrayList.addAll(collectionVmkneqpo2);
                return arrayList;
            }
            return arrayList;
        } catch (Exception e) {
            L.ameqpsol(str2, "解析远程配置JSON失败: " + e.getMessage());
            return EmptyList.rayksgxt;
        }
    }

    public final void mdkepoxu(List<String> list) {
        iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this), irayejlu.cmnpsoju, (CoroutineStart) null, new SwitchDomainDialog$testDomain$1(this, list, null), 2);
    }
}