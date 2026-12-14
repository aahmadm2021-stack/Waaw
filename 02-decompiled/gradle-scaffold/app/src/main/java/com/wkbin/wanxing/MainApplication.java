package com.wkbin.wanxing;

import adkhejbu.vmkneqpo;
import android.content.Context;
import android.os.LocaleList;
import androidx.lifecycle.iramdesf;
import com.wkbin.wanxing.lifecycle.ARouterLifecycle;
import com.wkbin.wanxing.lifecycle.AppImageLifecycle;
import com.wkbin.wanxing.lifecycle.FirebaseCrashLifecycle;
import com.wkbin.wanxing.lifecycle.HttpInitLifecycle;
import com.wkbin.wanxing.lifecycle.LogUtilsLifecycle;
import com.wkbin.wanxing.lifecycle.MultiInstanceLifecycle;
import com.wkbin.wanxing.lifecycle.NIMClientLifecycle;
import com.wkbin.wanxing.lifecycle.OtherUtilLifecycle;
import com.wkbin.wanxing.lifecycle.PictureSelectorLifecycle;
import com.wkbin.wanxing.lifecycle.SmartRefreshLifecycle;
import com.wkbin.wanxing.lifecycle.SvgaLifecycle;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.cdhnwfbx;
import rcmwqgoj.ameqpsol;

public class MainApplication extends vmkneqpo {
    public void attachBaseContext(Context base) {
        String iSO3Country;
        vmkneqpo.vmkneqpo vmkneqpoVar = vmkneqpo.rayksgxt;
        cdhnwfbx.adhwqgfj(base, "base");
        super/*android.content.ContextWrapper*/.attachBaseContext(base);
        try {
            Locale locale = base.getResources().getConfiguration().locale;
            cdhnwfbx.ivramyku(locale, "base.resources.configuration.locale");
            vmkneqpoVar.getClass();
            vmkneqpo.adhwqgfj = locale;
            String iSO3Country2 = locale.getISO3Country();
            if (iSO3Country2 == null || iSO3Country2.length() == 0) {
                LocaleList locales = base.getResources().getConfiguration().getLocales();
                cdhnwfbx.ivramyku(locales, "base.resources.configuration.locales");
                int size = locales.size();
                for (int i = 0; i < size; i++) {
                    Locale locale2 = locales.get(i);
                    if (locale2 != null && (iSO3Country = locale2.getISO3Country()) != null && iSO3Country.length() != 0) {
                        vmkneqpo.adhwqgfj = locale2;
                        break;
                    }
                }
                if (vmkneqpo.adhwqgfj == null) {
                    Locale locale3 = Locale.getDefault();
                    cdhnwfbx.ivramyku(locale3, "getDefault()");
                    vmkneqpo.adhwqgfj = locale3;
                }
            }
            int i2 = getSharedPreferences("amar_sp", 0).getInt("LANGUAFE", -2);
            if (i2 != -2) {
                ameqpsol.cmnpsoju(i2, this);
                return;
            }
            String language = vmkneqpo.adhwqgfj.getLanguage();
            int iIntValue = 1;
            for (Map.Entry entry : rcmwqgoj.vmkneqpo.vmkneqpo.entrySet()) {
                Integer num = (Integer) entry.getKey();
                if (((Locale) entry.getValue()).getLanguage().equals(language)) {
                    iIntValue = num.intValue();
                }
            }
            ameqpsol.cmnpsoju(iIntValue, this);
        } catch (Exception unused) {
        }
    }

    public final void onCreate() {
        super.onCreate();
        vmkneqpo.rayksgxt.getClass();
        vmkneqpo.ivramyku = this;
        iramdesf.cmnpsoju cmnpsojuVar = iramdesf.rmykpgbt;
        cmnpsojuVar.getClass();
        iramdesf iramdesfVar = iramdesf.ihpsofjb;
        iramdesfVar.irdyhqob.vmkneqpo(new LogUtilsLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new OtherUtilLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new AppImageLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new PictureSelectorLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new MultiInstanceLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new SvgaLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new ARouterLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new NIMClientLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new FirebaseCrashLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new HttpInitLifecycle(this));
        cmnpsojuVar.getClass();
        iramdesfVar.irdyhqob.vmkneqpo(new SmartRefreshLifecycle(this));
    }
}