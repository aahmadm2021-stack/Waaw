package com.example.common.utils.pictureSelector;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import irckwqgf.cdhnwfbx;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.cmykqsjt;
import kotlin.collections.ircmdwst;
import kotlin.collections.neqsfblt;
import kotlin.collections.rachnptu;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.ihpsofjb;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.irayejlu;
import kotlinx.coroutines.vakesoft;
import kotlinx.coroutines.vmnepjlt;

public final class SystemMediaPickerFragment extends Fragment {
    public static final /* synthetic */ int rkepsjbu = 0;

    public File f٧٢٣٥adhwqgfj;

    public boolean f٧٢٣٦cdhnwfbx;

    public File f٧٢٣٧cmdkheqj;

    public final androidx.activity.result.rayksgxt<String[]> f٧٢٣٨icdkqoxt;

    public boolean f٧٢٣٩ihpsofjb;

    public irdyhqob<ivramyku> f٧٢٤٠ikhwpfjl;

    public final androidx.activity.result.rayksgxt<androidx.activity.result.irdyhqob> f٧٢٤١ircmdwst;

    public ArrayList f٧٢٤٢irdyhqob;

    public final androidx.activity.result.rayksgxt<Uri> f٧٢٤٣ivhgbltu;

    public com.wanxing.module_main.ui.activity.rmdnweqx f٧٢٤٤ivramyku;

    public final androidx.activity.result.rayksgxt<Intent> f٧٢٤٥myweqsfj;

    public String f٧٢٤٦rachnptu;

    public vrmdykex f٧٢٤٧rayksgxt;

    public final androidx.activity.result.rayksgxt<Intent> f٧٢٤٨rcmdsgjl;

    public final ArrayList f٧٢٤٩rmdnweqx = new ArrayList();

    public final androidx.activity.result.rayksgxt<String> f٧٢٥٠rmkwqpsb;

    public int f٧٢٥١rmykpgbt;

    public vakesoft f٧٢٥٢vrdkhpbx;

    public vrmdykex f٧٢٥٣vrmdykex;

    public vakesoft f٧٢٥٤vryhnwqf;

    @cwepslxu.ameqpsol(c = "com.example.common.utils.pictureSelector.SystemMediaPickerFragment$onCreate$1", f = "MediaPickerCompat.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements cdhnwfbx<vmnepjlt, kotlin.coroutines.ameqpsol<? super kotlin.cdhnwfbx>, Object> {

        public final /* synthetic */ Context f٧٢٩٥ivramyku;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, kotlin.coroutines.ameqpsol<? super AnonymousClass1> ameqpsolVar) {
            super(2, ameqpsolVar);
            this.f٧٢٩٥ivramyku = context;
        }

        public final kotlin.coroutines.ameqpsol<kotlin.cdhnwfbx> create(Object obj, kotlin.coroutines.ameqpsol<?> ameqpsolVar) {
            return new AnonymousClass1(this.f٧٢٩٥ivramyku, ameqpsolVar);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create((vmnepjlt) obj, (kotlin.coroutines.ameqpsol) obj2).invokeSuspend(kotlin.cdhnwfbx.vmkneqpo);
        }

        public final Object invokeSuspend(Object obj) {
            ihpsofjb.cmnpsoju(obj);
            long jCurrentTimeMillis = System.currentTimeMillis() - 2592000000L;
            File[] fileArrListFiles = new File(this.f٧٢٩٥ivramyku.getCacheDir(), "media_picker").listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : fileArrListFiles) {
                    if (file.isFile() && file.lastModified() < jCurrentTimeMillis) {
                        arrayList.add(file);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
            return kotlin.cdhnwfbx.vmkneqpo;
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public SystemMediaPickerFragment() {
        final int i = 0;
        androidx.activity.result.rayksgxt<androidx.activity.result.irdyhqob> rayksgxtVarRegisterForActivityResult = registerForActivityResult(new dkqsgfxu.ivramyku(), new androidx.activity.result.cmnpsoju(this) { // from class: com.example.common.utils.pictureSelector.rmdnweqx

            public final /* synthetic */ SystemMediaPickerFragment f٧٣٢٥ivramyku;

            {
                this.f٧٣٢٥ivramyku = this;
            }

            @Override // androidx.activity.result.cmnpsoju
            public final void vmkneqpo(Object obj) throws Exception {
                irdyhqob<ivramyku> irdyhqobVar;
                SystemMediaPickerFragment systemMediaPickerFragment = this.f٧٣٢٥ivramyku;
                switch (i) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i2 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(uri != null ? kotlin.collections.cdhnwfbx.cmnpsoju(uri) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 1:
                        androidx.activity.result.vmkneqpo vmkneqpoVar = (androidx.activity.result.vmkneqpo) obj;
                        int i3 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 2:
                        androidx.activity.result.vmkneqpo vmkneqpoVar2 = (androidx.activity.result.vmkneqpo) obj;
                        int i4 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar2.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar2.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 3:
                        List list = (List) obj;
                        int i5 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment2 = this.f٧٣٢٥ivramyku;
                        vrmdykex vrmdykexVar = systemMediaPickerFragment2.f٧٢٤٧rayksgxt;
                        if (vrmdykexVar == null || (irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf) == null) {
                            systemMediaPickerFragment2.vayhefxu();
                            return;
                        } else if (list.isEmpty()) {
                            systemMediaPickerFragment2.iadhwegf(irdyhqobVar);
                            return;
                        } else {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment2, list, irdyhqobVar, false, null, null, 24);
                            return;
                        }
                    case 4:
                        Boolean bool = (Boolean) obj;
                        int i6 = SystemMediaPickerFragment.rkepsjbu;
                        if (systemMediaPickerFragment.f٧٢٤٤ivramyku == null) {
                            systemMediaPickerFragment.vayhefxu();
                            return;
                        }
                        if (!bool.booleanValue()) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        Context context = systemMediaPickerFragment.getContext();
                        Context applicationContext = context != null ? context.getApplicationContext() : null;
                        if (applicationContext == null) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        try {
                            File fileVrmdykex = ikhwpfjl.vrmdykex(applicationContext, "IMG_" + System.currentTimeMillis() + ".jpg");
                            systemMediaPickerFragment.f٧٢٣٥adhwqgfj = fileVrmdykex;
                            systemMediaPickerFragment.f٧٢٤٣ivhgbltu.vmkneqpo(FileProvider.vmkneqpo(systemMediaPickerFragment.requireContext(), applicationContext.getPackageName() + ".media.fileprovider").vmkneqpo(fileVrmdykex));
                            return;
                        } catch (Exception e) {
                            if ((e instanceof ActivityNotFoundException) || (e instanceof SecurityException) || (e instanceof IllegalStateException)) {
                                systemMediaPickerFragment.ircdkpjt();
                                return;
                            } else {
                                systemMediaPickerFragment.ircdkpjt();
                                throw e;
                            }
                        }
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i7 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment3 = this.f٧٣٢٥ivramyku;
                        com.wanxing.module_main.ui.activity.rmdnweqx rmdnweqxVar = systemMediaPickerFragment3.f٧٢٤٤ivramyku;
                        if (rmdnweqxVar == null) {
                            systemMediaPickerFragment3.vayhefxu();
                            return;
                        }
                        File file = systemMediaPickerFragment3.f٧٢٣٥adhwqgfj;
                        systemMediaPickerFragment3.f٧٢٤٤ivramyku = null;
                        systemMediaPickerFragment3.f٧٢٣٥adhwqgfj = null;
                        if (bool2.booleanValue() && file != null && file.isFile() && file.length() > 0) {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment3, kotlin.collections.cdhnwfbx.cmnpsoju(Uri.fromFile(file)), rmdnweqxVar, true, file, null, 16);
                            return;
                        }
                        if (file != null) {
                            file.delete();
                        }
                        if (bool2.booleanValue()) {
                            systemMediaPickerFragment3.irmysgfb(rmdnweqxVar);
                            return;
                        } else {
                            systemMediaPickerFragment3.iadhwegf(rmdnweqxVar);
                            return;
                        }
                }
            }
        });
        kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarRegisterForActivityResult, "registerForActivityResul…OfNotNull(uri))\n        }");
        this.f٧٢٤١ircmdwst = rayksgxtVarRegisterForActivityResult;
        final int i2 = 1;
        androidx.activity.result.rayksgxt<Intent> rayksgxtVarRegisterForActivityResult2 = registerForActivityResult(new dkqsgfxu.vrmdykex(), new androidx.activity.result.cmnpsoju(this) { // from class: com.example.common.utils.pictureSelector.rmdnweqx

            public final /* synthetic */ SystemMediaPickerFragment f٧٣٢٥ivramyku;

            {
                this.f٧٣٢٥ivramyku = this;
            }

            @Override // androidx.activity.result.cmnpsoju
            public final void vmkneqpo(Object obj) throws Exception {
                irdyhqob<ivramyku> irdyhqobVar;
                SystemMediaPickerFragment systemMediaPickerFragment = this.f٧٣٢٥ivramyku;
                switch (i2) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i3 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(uri != null ? kotlin.collections.cdhnwfbx.cmnpsoju(uri) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 1:
                        androidx.activity.result.vmkneqpo vmkneqpoVar = (androidx.activity.result.vmkneqpo) obj;
                        int i4 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 2:
                        androidx.activity.result.vmkneqpo vmkneqpoVar2 = (androidx.activity.result.vmkneqpo) obj;
                        int i5 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar2.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar2.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 3:
                        List list = (List) obj;
                        int i6 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment2 = this.f٧٣٢٥ivramyku;
                        vrmdykex vrmdykexVar = systemMediaPickerFragment2.f٧٢٤٧rayksgxt;
                        if (vrmdykexVar == null || (irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf) == null) {
                            systemMediaPickerFragment2.vayhefxu();
                            return;
                        } else if (list.isEmpty()) {
                            systemMediaPickerFragment2.iadhwegf(irdyhqobVar);
                            return;
                        } else {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment2, list, irdyhqobVar, false, null, null, 24);
                            return;
                        }
                    case 4:
                        Boolean bool = (Boolean) obj;
                        int i7 = SystemMediaPickerFragment.rkepsjbu;
                        if (systemMediaPickerFragment.f٧٢٤٤ivramyku == null) {
                            systemMediaPickerFragment.vayhefxu();
                            return;
                        }
                        if (!bool.booleanValue()) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        Context context = systemMediaPickerFragment.getContext();
                        Context applicationContext = context != null ? context.getApplicationContext() : null;
                        if (applicationContext == null) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        try {
                            File fileVrmdykex = ikhwpfjl.vrmdykex(applicationContext, "IMG_" + System.currentTimeMillis() + ".jpg");
                            systemMediaPickerFragment.f٧٢٣٥adhwqgfj = fileVrmdykex;
                            systemMediaPickerFragment.f٧٢٤٣ivhgbltu.vmkneqpo(FileProvider.vmkneqpo(systemMediaPickerFragment.requireContext(), applicationContext.getPackageName() + ".media.fileprovider").vmkneqpo(fileVrmdykex));
                            return;
                        } catch (Exception e) {
                            if ((e instanceof ActivityNotFoundException) || (e instanceof SecurityException) || (e instanceof IllegalStateException)) {
                                systemMediaPickerFragment.ircdkpjt();
                                return;
                            } else {
                                systemMediaPickerFragment.ircdkpjt();
                                throw e;
                            }
                        }
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i8 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment3 = this.f٧٣٢٥ivramyku;
                        com.wanxing.module_main.ui.activity.rmdnweqx rmdnweqxVar = systemMediaPickerFragment3.f٧٢٤٤ivramyku;
                        if (rmdnweqxVar == null) {
                            systemMediaPickerFragment3.vayhefxu();
                            return;
                        }
                        File file = systemMediaPickerFragment3.f٧٢٣٥adhwqgfj;
                        systemMediaPickerFragment3.f٧٢٤٤ivramyku = null;
                        systemMediaPickerFragment3.f٧٢٣٥adhwqgfj = null;
                        if (bool2.booleanValue() && file != null && file.isFile() && file.length() > 0) {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment3, kotlin.collections.cdhnwfbx.cmnpsoju(Uri.fromFile(file)), rmdnweqxVar, true, file, null, 16);
                            return;
                        }
                        if (file != null) {
                            file.delete();
                        }
                        if (bool2.booleanValue()) {
                            systemMediaPickerFragment3.irmysgfb(rmdnweqxVar);
                            return;
                        } else {
                            systemMediaPickerFragment3.iadhwegf(rmdnweqxVar);
                            return;
                        }
                }
            }
        });
        kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarRegisterForActivityResult2, "registerForActivityResul…)\n            )\n        }");
        this.f٧٢٤٨rcmdsgjl = rayksgxtVarRegisterForActivityResult2;
        final int i3 = 2;
        androidx.activity.result.rayksgxt<Intent> rayksgxtVarRegisterForActivityResult3 = registerForActivityResult(new dkqsgfxu.vrmdykex(), new androidx.activity.result.cmnpsoju(this) { // from class: com.example.common.utils.pictureSelector.rmdnweqx

            public final /* synthetic */ SystemMediaPickerFragment f٧٣٢٥ivramyku;

            {
                this.f٧٣٢٥ivramyku = this;
            }

            @Override // androidx.activity.result.cmnpsoju
            public final void vmkneqpo(Object obj) throws Exception {
                irdyhqob<ivramyku> irdyhqobVar;
                SystemMediaPickerFragment systemMediaPickerFragment = this.f٧٣٢٥ivramyku;
                switch (i3) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i4 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(uri != null ? kotlin.collections.cdhnwfbx.cmnpsoju(uri) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 1:
                        androidx.activity.result.vmkneqpo vmkneqpoVar = (androidx.activity.result.vmkneqpo) obj;
                        int i5 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 2:
                        androidx.activity.result.vmkneqpo vmkneqpoVar2 = (androidx.activity.result.vmkneqpo) obj;
                        int i6 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar2.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar2.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 3:
                        List list = (List) obj;
                        int i7 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment2 = this.f٧٣٢٥ivramyku;
                        vrmdykex vrmdykexVar = systemMediaPickerFragment2.f٧٢٤٧rayksgxt;
                        if (vrmdykexVar == null || (irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf) == null) {
                            systemMediaPickerFragment2.vayhefxu();
                            return;
                        } else if (list.isEmpty()) {
                            systemMediaPickerFragment2.iadhwegf(irdyhqobVar);
                            return;
                        } else {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment2, list, irdyhqobVar, false, null, null, 24);
                            return;
                        }
                    case 4:
                        Boolean bool = (Boolean) obj;
                        int i8 = SystemMediaPickerFragment.rkepsjbu;
                        if (systemMediaPickerFragment.f٧٢٤٤ivramyku == null) {
                            systemMediaPickerFragment.vayhefxu();
                            return;
                        }
                        if (!bool.booleanValue()) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        Context context = systemMediaPickerFragment.getContext();
                        Context applicationContext = context != null ? context.getApplicationContext() : null;
                        if (applicationContext == null) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        try {
                            File fileVrmdykex = ikhwpfjl.vrmdykex(applicationContext, "IMG_" + System.currentTimeMillis() + ".jpg");
                            systemMediaPickerFragment.f٧٢٣٥adhwqgfj = fileVrmdykex;
                            systemMediaPickerFragment.f٧٢٤٣ivhgbltu.vmkneqpo(FileProvider.vmkneqpo(systemMediaPickerFragment.requireContext(), applicationContext.getPackageName() + ".media.fileprovider").vmkneqpo(fileVrmdykex));
                            return;
                        } catch (Exception e) {
                            if ((e instanceof ActivityNotFoundException) || (e instanceof SecurityException) || (e instanceof IllegalStateException)) {
                                systemMediaPickerFragment.ircdkpjt();
                                return;
                            } else {
                                systemMediaPickerFragment.ircdkpjt();
                                throw e;
                            }
                        }
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i9 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment3 = this.f٧٣٢٥ivramyku;
                        com.wanxing.module_main.ui.activity.rmdnweqx rmdnweqxVar = systemMediaPickerFragment3.f٧٢٤٤ivramyku;
                        if (rmdnweqxVar == null) {
                            systemMediaPickerFragment3.vayhefxu();
                            return;
                        }
                        File file = systemMediaPickerFragment3.f٧٢٣٥adhwqgfj;
                        systemMediaPickerFragment3.f٧٢٤٤ivramyku = null;
                        systemMediaPickerFragment3.f٧٢٣٥adhwqgfj = null;
                        if (bool2.booleanValue() && file != null && file.isFile() && file.length() > 0) {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment3, kotlin.collections.cdhnwfbx.cmnpsoju(Uri.fromFile(file)), rmdnweqxVar, true, file, null, 16);
                            return;
                        }
                        if (file != null) {
                            file.delete();
                        }
                        if (bool2.booleanValue()) {
                            systemMediaPickerFragment3.irmysgfb(rmdnweqxVar);
                            return;
                        } else {
                            systemMediaPickerFragment3.iadhwegf(rmdnweqxVar);
                            return;
                        }
                }
            }
        });
        kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarRegisterForActivityResult3, "registerForActivityResul…)\n            )\n        }");
        this.f٧٢٤٥myweqsfj = rayksgxtVarRegisterForActivityResult3;
        final int i4 = 3;
        androidx.activity.result.rayksgxt<String[]> rayksgxtVarRegisterForActivityResult4 = registerForActivityResult(new dkqsgfxu.ameqpsol(), new androidx.activity.result.cmnpsoju(this) { // from class: com.example.common.utils.pictureSelector.rmdnweqx

            public final /* synthetic */ SystemMediaPickerFragment f٧٣٢٥ivramyku;

            {
                this.f٧٣٢٥ivramyku = this;
            }

            @Override // androidx.activity.result.cmnpsoju
            public final void vmkneqpo(Object obj) throws Exception {
                irdyhqob<ivramyku> irdyhqobVar;
                SystemMediaPickerFragment systemMediaPickerFragment = this.f٧٣٢٥ivramyku;
                switch (i4) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i5 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(uri != null ? kotlin.collections.cdhnwfbx.cmnpsoju(uri) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 1:
                        androidx.activity.result.vmkneqpo vmkneqpoVar = (androidx.activity.result.vmkneqpo) obj;
                        int i6 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 2:
                        androidx.activity.result.vmkneqpo vmkneqpoVar2 = (androidx.activity.result.vmkneqpo) obj;
                        int i7 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar2.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar2.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 3:
                        List list = (List) obj;
                        int i8 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment2 = this.f٧٣٢٥ivramyku;
                        vrmdykex vrmdykexVar = systemMediaPickerFragment2.f٧٢٤٧rayksgxt;
                        if (vrmdykexVar == null || (irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf) == null) {
                            systemMediaPickerFragment2.vayhefxu();
                            return;
                        } else if (list.isEmpty()) {
                            systemMediaPickerFragment2.iadhwegf(irdyhqobVar);
                            return;
                        } else {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment2, list, irdyhqobVar, false, null, null, 24);
                            return;
                        }
                    case 4:
                        Boolean bool = (Boolean) obj;
                        int i9 = SystemMediaPickerFragment.rkepsjbu;
                        if (systemMediaPickerFragment.f٧٢٤٤ivramyku == null) {
                            systemMediaPickerFragment.vayhefxu();
                            return;
                        }
                        if (!bool.booleanValue()) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        Context context = systemMediaPickerFragment.getContext();
                        Context applicationContext = context != null ? context.getApplicationContext() : null;
                        if (applicationContext == null) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        try {
                            File fileVrmdykex = ikhwpfjl.vrmdykex(applicationContext, "IMG_" + System.currentTimeMillis() + ".jpg");
                            systemMediaPickerFragment.f٧٢٣٥adhwqgfj = fileVrmdykex;
                            systemMediaPickerFragment.f٧٢٤٣ivhgbltu.vmkneqpo(FileProvider.vmkneqpo(systemMediaPickerFragment.requireContext(), applicationContext.getPackageName() + ".media.fileprovider").vmkneqpo(fileVrmdykex));
                            return;
                        } catch (Exception e) {
                            if ((e instanceof ActivityNotFoundException) || (e instanceof SecurityException) || (e instanceof IllegalStateException)) {
                                systemMediaPickerFragment.ircdkpjt();
                                return;
                            } else {
                                systemMediaPickerFragment.ircdkpjt();
                                throw e;
                            }
                        }
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i10 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment3 = this.f٧٣٢٥ivramyku;
                        com.wanxing.module_main.ui.activity.rmdnweqx rmdnweqxVar = systemMediaPickerFragment3.f٧٢٤٤ivramyku;
                        if (rmdnweqxVar == null) {
                            systemMediaPickerFragment3.vayhefxu();
                            return;
                        }
                        File file = systemMediaPickerFragment3.f٧٢٣٥adhwqgfj;
                        systemMediaPickerFragment3.f٧٢٤٤ivramyku = null;
                        systemMediaPickerFragment3.f٧٢٣٥adhwqgfj = null;
                        if (bool2.booleanValue() && file != null && file.isFile() && file.length() > 0) {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment3, kotlin.collections.cdhnwfbx.cmnpsoju(Uri.fromFile(file)), rmdnweqxVar, true, file, null, 16);
                            return;
                        }
                        if (file != null) {
                            file.delete();
                        }
                        if (bool2.booleanValue()) {
                            systemMediaPickerFragment3.irmysgfb(rmdnweqxVar);
                            return;
                        } else {
                            systemMediaPickerFragment3.iadhwegf(rmdnweqxVar);
                            return;
                        }
                }
            }
        });
        kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarRegisterForActivityResult4, "registerForActivityResul…mpress = false)\n        }");
        this.f٧٢٣٨icdkqoxt = rayksgxtVarRegisterForActivityResult4;
        final int i5 = 4;
        androidx.activity.result.rayksgxt<String> rayksgxtVarRegisterForActivityResult5 = registerForActivityResult(new dkqsgfxu.ikhwpfjl(), new androidx.activity.result.cmnpsoju(this) { // from class: com.example.common.utils.pictureSelector.rmdnweqx

            public final /* synthetic */ SystemMediaPickerFragment f٧٣٢٥ivramyku;

            {
                this.f٧٣٢٥ivramyku = this;
            }

            @Override // androidx.activity.result.cmnpsoju
            public final void vmkneqpo(Object obj) throws Exception {
                irdyhqob<ivramyku> irdyhqobVar;
                SystemMediaPickerFragment systemMediaPickerFragment = this.f٧٣٢٥ivramyku;
                switch (i5) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i6 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(uri != null ? kotlin.collections.cdhnwfbx.cmnpsoju(uri) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 1:
                        androidx.activity.result.vmkneqpo vmkneqpoVar = (androidx.activity.result.vmkneqpo) obj;
                        int i7 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 2:
                        androidx.activity.result.vmkneqpo vmkneqpoVar2 = (androidx.activity.result.vmkneqpo) obj;
                        int i8 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar2.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar2.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 3:
                        List list = (List) obj;
                        int i9 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment2 = this.f٧٣٢٥ivramyku;
                        vrmdykex vrmdykexVar = systemMediaPickerFragment2.f٧٢٤٧rayksgxt;
                        if (vrmdykexVar == null || (irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf) == null) {
                            systemMediaPickerFragment2.vayhefxu();
                            return;
                        } else if (list.isEmpty()) {
                            systemMediaPickerFragment2.iadhwegf(irdyhqobVar);
                            return;
                        } else {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment2, list, irdyhqobVar, false, null, null, 24);
                            return;
                        }
                    case 4:
                        Boolean bool = (Boolean) obj;
                        int i10 = SystemMediaPickerFragment.rkepsjbu;
                        if (systemMediaPickerFragment.f٧٢٤٤ivramyku == null) {
                            systemMediaPickerFragment.vayhefxu();
                            return;
                        }
                        if (!bool.booleanValue()) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        Context context = systemMediaPickerFragment.getContext();
                        Context applicationContext = context != null ? context.getApplicationContext() : null;
                        if (applicationContext == null) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        try {
                            File fileVrmdykex = ikhwpfjl.vrmdykex(applicationContext, "IMG_" + System.currentTimeMillis() + ".jpg");
                            systemMediaPickerFragment.f٧٢٣٥adhwqgfj = fileVrmdykex;
                            systemMediaPickerFragment.f٧٢٤٣ivhgbltu.vmkneqpo(FileProvider.vmkneqpo(systemMediaPickerFragment.requireContext(), applicationContext.getPackageName() + ".media.fileprovider").vmkneqpo(fileVrmdykex));
                            return;
                        } catch (Exception e) {
                            if ((e instanceof ActivityNotFoundException) || (e instanceof SecurityException) || (e instanceof IllegalStateException)) {
                                systemMediaPickerFragment.ircdkpjt();
                                return;
                            } else {
                                systemMediaPickerFragment.ircdkpjt();
                                throw e;
                            }
                        }
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i11 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment3 = this.f٧٣٢٥ivramyku;
                        com.wanxing.module_main.ui.activity.rmdnweqx rmdnweqxVar = systemMediaPickerFragment3.f٧٢٤٤ivramyku;
                        if (rmdnweqxVar == null) {
                            systemMediaPickerFragment3.vayhefxu();
                            return;
                        }
                        File file = systemMediaPickerFragment3.f٧٢٣٥adhwqgfj;
                        systemMediaPickerFragment3.f٧٢٤٤ivramyku = null;
                        systemMediaPickerFragment3.f٧٢٣٥adhwqgfj = null;
                        if (bool2.booleanValue() && file != null && file.isFile() && file.length() > 0) {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment3, kotlin.collections.cdhnwfbx.cmnpsoju(Uri.fromFile(file)), rmdnweqxVar, true, file, null, 16);
                            return;
                        }
                        if (file != null) {
                            file.delete();
                        }
                        if (bool2.booleanValue()) {
                            systemMediaPickerFragment3.irmysgfb(rmdnweqxVar);
                            return;
                        } else {
                            systemMediaPickerFragment3.iadhwegf(rmdnweqxVar);
                            return;
                        }
                }
            }
        });
        kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarRegisterForActivityResult5, "registerForActivityResul… launchCamera()\n        }");
        this.f٧٢٥٠rmkwqpsb = rayksgxtVarRegisterForActivityResult5;
        final int i6 = 5;
        androidx.activity.result.rayksgxt<Uri> rayksgxtVarRegisterForActivityResult6 = registerForActivityResult(new dkqsgfxu.cmdkheqj(), new androidx.activity.result.cmnpsoju(this) { // from class: com.example.common.utils.pictureSelector.rmdnweqx

            public final /* synthetic */ SystemMediaPickerFragment f٧٣٢٥ivramyku;

            {
                this.f٧٣٢٥ivramyku = this;
            }

            @Override // androidx.activity.result.cmnpsoju
            public final void vmkneqpo(Object obj) throws Exception {
                irdyhqob<ivramyku> irdyhqobVar;
                SystemMediaPickerFragment systemMediaPickerFragment = this.f٧٣٢٥ivramyku;
                switch (i6) {
                    case 0:
                        Uri uri = (Uri) obj;
                        int i7 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(uri != null ? kotlin.collections.cdhnwfbx.cmnpsoju(uri) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 1:
                        androidx.activity.result.vmkneqpo vmkneqpoVar = (androidx.activity.result.vmkneqpo) obj;
                        int i8 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 2:
                        androidx.activity.result.vmkneqpo vmkneqpoVar2 = (androidx.activity.result.vmkneqpo) obj;
                        int i9 = SystemMediaPickerFragment.rkepsjbu;
                        systemMediaPickerFragment.ryqsgofu(vmkneqpoVar2.f٤٦٠rayksgxt == -1 ? ikhwpfjl.vmkneqpo(vmkneqpoVar2.f٤٥٩ivramyku) : EmptyList.rayksgxt, cmykqsjt.ameqpsol());
                        return;
                    case 3:
                        List list = (List) obj;
                        int i10 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment2 = this.f٧٣٢٥ivramyku;
                        vrmdykex vrmdykexVar = systemMediaPickerFragment2.f٧٢٤٧rayksgxt;
                        if (vrmdykexVar == null || (irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf) == null) {
                            systemMediaPickerFragment2.vayhefxu();
                            return;
                        } else if (list.isEmpty()) {
                            systemMediaPickerFragment2.iadhwegf(irdyhqobVar);
                            return;
                        } else {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment2, list, irdyhqobVar, false, null, null, 24);
                            return;
                        }
                    case 4:
                        Boolean bool = (Boolean) obj;
                        int i11 = SystemMediaPickerFragment.rkepsjbu;
                        if (systemMediaPickerFragment.f٧٢٤٤ivramyku == null) {
                            systemMediaPickerFragment.vayhefxu();
                            return;
                        }
                        if (!bool.booleanValue()) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        Context context = systemMediaPickerFragment.getContext();
                        Context applicationContext = context != null ? context.getApplicationContext() : null;
                        if (applicationContext == null) {
                            systemMediaPickerFragment.ircdkpjt();
                            return;
                        }
                        try {
                            File fileVrmdykex = ikhwpfjl.vrmdykex(applicationContext, "IMG_" + System.currentTimeMillis() + ".jpg");
                            systemMediaPickerFragment.f٧٢٣٥adhwqgfj = fileVrmdykex;
                            systemMediaPickerFragment.f٧٢٤٣ivhgbltu.vmkneqpo(FileProvider.vmkneqpo(systemMediaPickerFragment.requireContext(), applicationContext.getPackageName() + ".media.fileprovider").vmkneqpo(fileVrmdykex));
                            return;
                        } catch (Exception e) {
                            if ((e instanceof ActivityNotFoundException) || (e instanceof SecurityException) || (e instanceof IllegalStateException)) {
                                systemMediaPickerFragment.ircdkpjt();
                                return;
                            } else {
                                systemMediaPickerFragment.ircdkpjt();
                                throw e;
                            }
                        }
                    default:
                        Boolean bool2 = (Boolean) obj;
                        int i12 = SystemMediaPickerFragment.rkepsjbu;
                        SystemMediaPickerFragment systemMediaPickerFragment3 = this.f٧٣٢٥ivramyku;
                        com.wanxing.module_main.ui.activity.rmdnweqx rmdnweqxVar = systemMediaPickerFragment3.f٧٢٤٤ivramyku;
                        if (rmdnweqxVar == null) {
                            systemMediaPickerFragment3.vayhefxu();
                            return;
                        }
                        File file = systemMediaPickerFragment3.f٧٢٣٥adhwqgfj;
                        systemMediaPickerFragment3.f٧٢٤٤ivramyku = null;
                        systemMediaPickerFragment3.f٧٢٣٥adhwqgfj = null;
                        if (bool2.booleanValue() && file != null && file.isFile() && file.length() > 0) {
                            SystemMediaPickerFragment.vakesoft(systemMediaPickerFragment3, kotlin.collections.cdhnwfbx.cmnpsoju(Uri.fromFile(file)), rmdnweqxVar, true, file, null, 16);
                            return;
                        }
                        if (file != null) {
                            file.delete();
                        }
                        if (bool2.booleanValue()) {
                            systemMediaPickerFragment3.irmysgfb(rmdnweqxVar);
                            return;
                        } else {
                            systemMediaPickerFragment3.iadhwegf(rmdnweqxVar);
                            return;
                        }
                }
            }
        });
        kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarRegisterForActivityResult6, "registerForActivityResul…rceFile = file)\n        }");
        this.f٧٢٤٣ivhgbltu = rayksgxtVarRegisterForActivityResult6;
    }

    public static void dyhsfjxt() {
        mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_fail);
    }

    public static void vakesoft(SystemMediaPickerFragment systemMediaPickerFragment, List list, irdyhqob irdyhqobVar, boolean z, File file, Map map, int i) {
        File file2 = (i & 8) != 0 ? null : file;
        Map mapAmeqpsol = (i & 16) != 0 ? cmykqsjt.ameqpsol() : map;
        vrmdykex vrmdykexVar = systemMediaPickerFragment.f٧٢٤٧rayksgxt;
        Context context = systemMediaPickerFragment.getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext == null) {
            if (file2 != null) {
                file2.delete();
            }
            systemMediaPickerFragment.irmysgfb(irdyhqobVar);
        } else {
            ArrayList arrayList = new ArrayList();
            systemMediaPickerFragment.f٧٢٤٠ikhwpfjl = irdyhqobVar;
            systemMediaPickerFragment.f٧٢٥٢vrdkhpbx = iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(systemMediaPickerFragment), (kotlin.coroutines.ivramyku) null, (CoroutineStart) null, new SystemMediaPickerFragment$handleUriResult$1(systemMediaPickerFragment, irdyhqobVar, vrmdykexVar, mapAmeqpsol, z, file2, applicationContext, list, arrayList, null), 3);
        }
    }

    public static void vknwsglu(ivramyku ivramykuVar) {
        Iterable iterableAdhwqgfj = rachnptu.adhwqgfj(new String[]{ivramykuVar.f٧٣٠٩ameqpsol, ivramykuVar.f٧٣١٦ivramyku, ivramykuVar.f٧٣١٨rayksgxt});
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableAdhwqgfj) {
            if (!kotlin.text.rachnptu.rmykpgbt((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = neqsfblt.ircmdwst(arrayList).iterator();
        while (it.hasNext()) {
            new File((String) it.next()).delete();
        }
    }

    public final void dkqsgfxu() {
        File file = this.f٧٢٣٧cmdkheqj;
        if (file != null) {
            file.delete();
        }
        this.f٧٢٣٧cmdkheqj = null;
        ArrayList arrayList = this.f٧٢٤٩rmdnweqx;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vknwsglu((ivramyku) it.next());
        }
        arrayList.clear();
        EmptyList emptyList = this.f٧٢٤٢irdyhqob;
        if (emptyList == null) {
            emptyList = EmptyList.rayksgxt;
        }
        Iterator it2 = ((Iterable) emptyList).iterator();
        while (it2.hasNext()) {
            vknwsglu((ivramyku) it2.next());
        }
    }

    public final void iadhwegf(final irdyhqob<ivramyku> irdyhqobVar) {
        vcdkgjlt(irdyhqobVar, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.utils.pictureSelector.SystemMediaPickerFragment$cancelRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                irdyhqobVar.vmkneqpo();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final void iamdjlxu() {
        ArrayList arrayList;
        Integer num;
        vrmdykex vrmdykexVar = this.f٧٢٥٣vrmdykex;
        if (vrmdykexVar == null || (arrayList = this.f٧٢٤٢irdyhqob) == null) {
            return;
        }
        while (this.f٧٢٥١rmykpgbt < arrayList.size() && kotlin.text.rachnptu.rmdnweqx(((ivramyku) arrayList.get(this.f٧٢٥١rmykpgbt)).f٧٣١٤ikhwpfjl, "image/gif", true)) {
            this.f٧٢٥١rmykpgbt++;
        }
        int i = this.f٧٢٥١rmykpgbt;
        int size = arrayList.size();
        File file = null;
        irdyhqob<ivramyku> irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf;
        if (i >= size) {
            mdkepoxu();
            this.f٧٢٥٤vryhnwqf = iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(this), (kotlin.coroutines.ivramyku) null, (CoroutineStart) null, new SystemMediaPickerFragment$finishMediaResult$1(this, irdyhqobVar, true, arrayList, vrmdykexVar.f٧٣٣٣cmdkheqj, null), 3);
            return;
        }
        ivramyku ivramykuVar = (ivramyku) arrayList.get(this.f٧٢٥١rmykpgbt);
        try {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                throw new IllegalStateException("宿主 Activity 不可用");
            }
            if (activity.isFinishing() || activity.isDestroyed() || getParentFragmentManager().imykhjxu()) {
                throw new IllegalStateException("宿主 Activity 当前无法启动裁剪");
            }
            File file2 = new File(ivramykuVar.f٧٣٠٩ameqpsol);
            File fileVrmdykex = ikhwpfjl.vrmdykex(activity, "CROP_" + System.currentTimeMillis() + ".jpg");
            this.f٧٢٣٧cmdkheqj = fileVrmdykex;
            com.yalantis.ucrop.vmkneqpo vmkneqpoVarVmkneqpo = com.yalantis.ucrop.vmkneqpo.vmkneqpo(FileProvider.vmkneqpo(activity, activity.getPackageName() + ".media.fileprovider").vmkneqpo(file2), Uri.fromFile(fileVrmdykex), rachnptu.ameqpsol(new String[]{ivramykuVar.f٧٣٠٩ameqpsol}));
            if (!vrmdykexVar.f٧٣٣٨ivramyku) {
                float f = vrmdykexVar.f٧٣٣١adhwqgfj;
                float f2 = vrmdykexVar.f٧٣٣٦ikhwpfjl;
                Bundle bundle = vmkneqpoVarVmkneqpo.cmnpsoju;
                bundle.putFloat("com.yalantis.ucrop.AspectRatioX", f);
                bundle.putFloat("com.yalantis.ucrop.AspectRatioY", f2);
            }
            Integer num2 = vrmdykexVar.f٧٣٤٤vrmdykex;
            if (num2 != null && (num = vrmdykexVar.f٧٣٣٧irdyhqob) != null) {
                int iIntValue = num2.intValue();
                int iIntValue2 = num.intValue();
                if (iIntValue < 10) {
                    iIntValue = 10;
                }
                if (iIntValue2 < 10) {
                    iIntValue2 = 10;
                }
                Bundle bundle2 = vmkneqpoVarVmkneqpo.cmnpsoju;
                bundle2.putInt("com.yalantis.ucrop.MaxSizeX", iIntValue);
                bundle2.putInt("com.yalantis.ucrop.MaxSizeY", iIntValue2);
            }
            vmkneqpoVarVmkneqpo.cmnpsoju(activity, this);
        } catch (Exception unused) {
            if (0 != 0) {
                file.delete();
            }
            irmysgfb(irdyhqobVar);
        }
    }

    public final void ircdkpjt() {
        com.wanxing.module_main.ui.activity.rmdnweqx rmdnweqxVar = this.f٧٢٤٤ivramyku;
        File file = this.f٧٢٣٥adhwqgfj;
        this.f٧٢٤٤ivramyku = null;
        this.f٧٢٣٥adhwqgfj = null;
        if (file != null) {
            file.delete();
        }
        if (rmdnweqxVar != null) {
            irmysgfb(rmdnweqxVar);
        }
    }

    public final void irmysgfb(final irdyhqob<ivramyku> irdyhqobVar) {
        dyhsfjxt();
        dkqsgfxu();
        mdkepoxu();
        vcdkgjlt(irdyhqobVar, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.example.common.utils.pictureSelector.SystemMediaPickerFragment$failRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final Object invoke() {
                irdyhqobVar.vmkneqpo();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final void mdkepoxu() {
        this.f٧٢٥٣vrmdykex = null;
        this.f٧٢٤٢irdyhqob = null;
        this.f٧٢٣٧cmdkheqj = null;
        this.f٧٢٥١rmykpgbt = 0;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        String strVmkneqpo;
        File file;
        super.onActivityResult(i, i2, intent);
        if (i != 69) {
            return;
        }
        vrmdykex vrmdykexVar = this.f٧٢٥٣vrmdykex;
        ArrayList arrayList = this.f٧٢٤٢irdyhqob;
        ivramyku ivramykuVar = arrayList != null ? (ivramyku) neqsfblt.ivhgbltu(arrayList, this.f٧٢٥١rmykpgbt) : null;
        irdyhqob<ivramyku> irdyhqobVar = vrmdykexVar != null ? vrmdykexVar.f٧٣٤٥vryhnwqf : null;
        if (i2 != -1 || ivramykuVar == null || irdyhqobVar == null) {
            if (irdyhqobVar == null) {
                dkqsgfxu();
                mdkepoxu();
                return;
            } else {
                if (i2 != 0) {
                    irmysgfb(irdyhqobVar);
                    return;
                }
                dkqsgfxu();
                mdkepoxu();
                iadhwegf(irdyhqobVar);
                return;
            }
        }
        try {
            int i3 = Result.rayksgxt;
            Uri uri = intent != null ? (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri") : null;
            if (uri != null) {
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                strVmkneqpo = ikhwpfjl.adhwqgfj(contextRequireContext, uri);
            } else {
                strVmkneqpo = null;
            }
        } catch (Throwable th) {
            int i4 = Result.rayksgxt;
            strVmkneqpo = ihpsofjb.vmkneqpo(th);
        }
        if (strVmkneqpo instanceof Result.Failure) {
            strVmkneqpo = null;
        }
        String str = strVmkneqpo;
        if (str == null || str.length() == 0 || new File(str).length() <= 0) {
            if (str != null && str.length() != 0) {
                new File(str).delete();
            }
            irmysgfb(irdyhqobVar);
            return;
        }
        File file2 = this.f٧٢٣٧cmdkheqj;
        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(file2 != null ? file2.getAbsolutePath() : null, str) && (file = this.f٧٢٣٧cmdkheqj) != null) {
            file.delete();
        }
        this.f٧٢٣٧cmdkheqj = null;
        ivramykuVar.f٧٣١٢cmnpsoju = str;
        String str2 = ivramykuVar.f٧٣٠٩ameqpsol;
        ivramykuVar.f٧٣٠٩ameqpsol = str;
        ivramykuVar.f٧٣١٦ivramyku = str;
        ivramykuVar.f٧٣١٧rachnptu = true;
        ikhwpfjl.rmykpgbt(ivramykuVar);
        if (!str2.equals(str)) {
            new File(str2).delete();
        }
        this.f٧٢٥١rmykpgbt++;
        iamdjlxu();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z = false;
        if (bundle != null && bundle.getBoolean("media_picker_request_pending")) {
            z = true;
        }
        this.f٧٢٣٦cdhnwfbx = z;
        this.f٧٢٤٦rachnptu = bundle != null ? bundle.getString("media_picker_camera_path") : null;
        iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(this), irayejlu.cmnpsoju, (CoroutineStart) null, new AnonymousClass1(requireContext().getApplicationContext(), null), 2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        irdyhqob<ivramyku> irdyhqobVar;
        File file;
        vrmdykex vrmdykexVar = this.f٧٢٤٧rayksgxt;
        if ((vrmdykexVar == null || (irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf) == null) && (irdyhqobVar = this.f٧٢٤٤ivramyku) == null) {
            irdyhqobVar = this.f٧٢٤٠ikhwpfjl;
        }
        vakesoft vakesoftVar = this.f٧٢٥٢vrdkhpbx;
        if (vakesoftVar != null) {
            vakesoftVar.ameqpsol((CancellationException) null);
        }
        vakesoft vakesoftVar2 = this.f٧٢٥٤vryhnwqf;
        if (vakesoftVar2 != null) {
            vakesoftVar2.ameqpsol((CancellationException) null);
        }
        dkqsgfxu();
        FragmentActivity activity = getActivity();
        if ((activity == null || !activity.isChangingConfigurations()) && (file = this.f٧٢٣٥adhwqgfj) != null) {
            file.delete();
        }
        this.f٧٢٤٤ivramyku = null;
        this.f٧٢٣٥adhwqgfj = null;
        mdkepoxu();
        this.f٧٢٤٧rayksgxt = null;
        this.f٧٢٤٠ikhwpfjl = null;
        if (irdyhqobVar != null) {
            try {
                irdyhqobVar.vmkneqpo();
            } finally {
                super.onDestroy();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        vayhefxu();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bundle, "outState");
        bundle.putBoolean("media_picker_request_pending", (this.f٧٢٤٧rayksgxt == null && this.f٧٢٤٤ivramyku == null && this.f٧٢٤٠ikhwpfjl == null) ? false : true);
        File file = this.f٧٢٣٥adhwqgfj;
        bundle.putString("media_picker_camera_path", file != null ? file.getAbsolutePath() : null);
        super.onSaveInstanceState(bundle);
    }

    public final void ryqsgofu(List<? extends Uri> list, Map<String, ? extends vrchnsjl.vmkneqpo> map) {
        vrmdykex vrmdykexVar = this.f٧٢٤٧rayksgxt;
        if (vrmdykexVar == null) {
            vayhefxu();
            return;
        }
        int iAmeqpsol = ikhwpfjl.ameqpsol(vrmdykexVar, this.f٧٢٣٩ihpsofjb);
        this.f٧٢٣٩ihpsofjb = false;
        boolean zIsEmpty = list.isEmpty();
        irdyhqob<ivramyku> irdyhqobVar = vrmdykexVar.f٧٣٤٥vryhnwqf;
        if (zIsEmpty) {
            iadhwegf(irdyhqobVar);
            return;
        }
        Iterable iterable = vrmdykexVar.f٧٣٣٢ameqpsol;
        ArrayList arrayList = new ArrayList(ircmdwst.cmdkheqj(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ivramyku) it.next()).f٧٣٢٢vrdkhpbx);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!kotlin.text.rachnptu.rmykpgbt((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Set setHnqsgjbt = neqsfblt.hnqsgjbt(arrayList2);
        Iterable iterableCmykqsjt = neqsfblt.cmykqsjt(neqsfblt.ircmdwst((Iterable) list), iAmeqpsol);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : iterableCmykqsjt) {
            if (!setHnqsgjbt.contains(((Uri) obj2).toString())) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            iadhwegf(irdyhqobVar);
        } else {
            vakesoft(this, arrayList3, vrmdykexVar.f٧٣٤٥vryhnwqf, vrmdykexVar.f٧٣٤٢vmkneqpo == MediaType.f٧٢٣٤rayksgxt, null, map, 8);
        }
    }

    public final void vayhefxu() {
        File cacheDir;
        if (this.f٧٢٣٦cdhnwfbx) {
            this.f٧٢٣٦cdhnwfbx = false;
            String str = this.f٧٢٤٦rachnptu;
            if (str != null) {
                try {
                    int i = Result.rayksgxt;
                    Context context = getContext();
                    File canonicalFile = (context == null || (cacheDir = context.getCacheDir()) == null) ? null : new File(cacheDir, "media_picker").getCanonicalFile();
                    File canonicalFile2 = new File(str).getCanonicalFile();
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(canonicalFile2.getParentFile(), canonicalFile)) {
                        canonicalFile2.delete();
                    }
                    kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
                } catch (Throwable th) {
                    int i2 = Result.rayksgxt;
                    ihpsofjb.vmkneqpo(th);
                }
            }
            this.f٧٢٤٦rachnptu = null;
            dyhsfjxt();
        }
    }

    public final void vcdkgjlt(irdyhqob<ivramyku> irdyhqobVar, irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        vrmdykex vrmdykexVar = this.f٧٢٤٧rayksgxt;
        if ((vrmdykexVar != null ? vrmdykexVar.f٧٣٤٥vryhnwqf : null) == irdyhqobVar) {
            this.f٧٢٤٧rayksgxt = null;
        }
        if (this.f٧٢٤٤ivramyku == irdyhqobVar) {
            this.f٧٢٤٤ivramyku = null;
            this.f٧٢٣٥adhwqgfj = null;
        }
        if (this.f٧٢٤٠ikhwpfjl == irdyhqobVar) {
            this.f٧٢٤٠ikhwpfjl = null;
        }
        this.f٧٢٣٩ihpsofjb = false;
        this.f٧٢٥٢vrdkhpbx = null;
        this.f٧٢٥٤vryhnwqf = null;
        this.f٧٢٤٩rmdnweqx.clear();
        vmkneqpoVar.invoke();
    }

    public final boolean vrahqpbl(irdyhqob<ivramyku> irdyhqobVar) {
        vakesoft vakesoftVar;
        vakesoft vakesoftVar2;
        if (this.f٧٢٣٦cdhnwfbx || this.f٧٢٤٧rayksgxt != null || this.f٧٢٤٤ivramyku != null || this.f٧٢٤٠ikhwpfjl != null || (((vakesoftVar = this.f٧٢٥٢vrdkhpbx) != null && vakesoftVar.isActive()) || ((vakesoftVar2 = this.f٧٢٥٤vryhnwqf) != null && vakesoftVar2.isActive()))) {
            dyhsfjxt();
            irdyhqobVar.vmkneqpo();
            return false;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && !getParentFragmentManager().imykhjxu()) {
            return true;
        }
        dyhsfjxt();
        irdyhqobVar.vmkneqpo();
        return false;
    }
}