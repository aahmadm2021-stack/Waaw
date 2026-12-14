package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.utils.domain.SwitchDomainAssign;
import com.example.common.utils.domain.SwitchDomainAuto;
import com.example.common.utils.domain.SwitchDomainUtil;
import com.example.common.utils.mdeqsofl;
import com.example.common.view.web.WebActivity;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.misc.DirCacheFileType;
import com.netease.nimlib.sdk.misc.MiscService;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.ws.RealWebSocket;

public final class SettingsActivity extends BaseUIActivity<com.wanxing.module_main.present.cmdkheqj, radynpso.ihpsofjb> implements irmdqstu.cdhnwfbx, View.OnClickListener {
    public static final /* synthetic */ int vryhnwqf = 0;
    public com.example.common.basemvp.dialog.vrmdykex ihpsofjb;
    public com.example.common.basemvp.dialog.vrmdykex vrdkhpbx;

    public static final class cmnpsoju implements com.example.common.basemvp.dialog.vrmdykex.vmkneqpo {
        public cmnpsoju() {
        }

        public final void vmkneqpo(boolean z) {
            if (z) {
                com.wanxing.module_main.present.cmdkheqj cmdkheqjVar = (com.wanxing.module_main.present.cmdkheqj) SettingsActivity.this.rcdeqgof();
                List<DirCacheFileType> arrayList = new ArrayList<>();
                arrayList.add(DirCacheFileType.THUMB);
                arrayList.add(DirCacheFileType.IMAGE);
                arrayList.add(DirCacheFileType.AUDIO);
                ((MiscService) NIMClient.getService(MiscService.class)).clearDirCache(arrayList, 0L, 0L).setCallback(new rwefjblt.ivramyku(cmdkheqjVar, 13));
            }
        }
    }

    public static final class vmkneqpo implements com.example.common.basemvp.dialog.vrmdykex.vmkneqpo {
        public final void vmkneqpo(boolean z) {
            if (z) {
                mdeqsofl.vmkneqpo();
            }
        }
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new com.wanxing.module_main.present.cmdkheqj(this);
    }

    @Override // irmdqstu.cdhnwfbx
    public final void iadpbltu(long j) {
        String str;
        radynpso.ihpsofjb ihpsofjbVar = (radynpso.ihpsofjb) mdkepoxu();
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (j == 0) {
            str = "0B";
        } else if (j < RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            str = decimalFormat.format(j) + "B";
        } else if (j < 1048576) {
            str = decimalFormat.format(j / 1024.0d) + "KB";
        } else if (j < 1073741824) {
            str = decimalFormat.format(j / 1048576.0d) + "MB";
        } else {
            str = decimalFormat.format(j / 1.073741824E9d) + "GB";
        }
        ihpsofjbVar.rayksgxt.setText(str);
    }

    public void onClick(View p0) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(p0, "p0");
        int id = p0.getId();
        if (id == R.id.tvLoginOut) {
            if (this.ihpsofjb == null) {
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this, -1);
                this.ihpsofjb = vrmdykexVar;
                vrmdykexVar.irdyhqob(getString(R.string.text_tips));
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = this.ihpsofjb;
                if (vrmdykexVar2 != null) {
                    vrmdykexVar2.adhwqgfj(getString(R.string.mine_settings_log_out_desc));
                }
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar3 = this.ihpsofjb;
                if (vrmdykexVar3 != null) {
                    vrmdykexVar3.irdyhqob = new vmkneqpo();
                }
            }
            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar4 = this.ihpsofjb;
            if (vrmdykexVar4 != null) {
                vrmdykexVar4.show();
                return;
            }
            return;
        }
        if (id == R.id.tvAccountSecurity) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/accountSecurity");
            return;
        }
        if (id == R.id.tvPrivacySettings) {
            cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/privacySettings");
            return;
        }
        if (id == R.id.tvClearCache) {
            if (this.vrdkhpbx == null) {
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar5 = new com.example.common.basemvp.dialog.vrmdykex(this, -1);
                this.vrdkhpbx = vrmdykexVar5;
                vrmdykexVar5.rayksgxt();
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar6 = this.vrdkhpbx;
                if (vrmdykexVar6 != null) {
                    vrmdykexVar6.irdyhqob(getString(R.string.text_tips));
                }
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar7 = this.vrdkhpbx;
                if (vrmdykexVar7 != null) {
                    vrmdykexVar7.adhwqgfj(getString(R.string.mine_settings_clear_cache_desc));
                }
                com.example.common.basemvp.dialog.vrmdykex vrmdykexVar8 = this.vrdkhpbx;
                if (vrmdykexVar8 != null) {
                    vrmdykexVar8.irdyhqob = new cmnpsoju();
                }
            }
            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar9 = this.vrdkhpbx;
            if (vrmdykexVar9 != null) {
                vrmdykexVar9.show();
                return;
            }
            return;
        }
        if (id == R.id.tvChangeDomain) {
            SwitchDomainUtil.ivramyku(SwitchDomainUtil.vmkneqpo, (String) null, (SwitchDomainAuto) null, (SwitchDomainAssign) null, (String) null, 30);
            return;
        }
        if (id != R.id.tvUserAgreement) {
            if (id == R.id.tvLanguage) {
                cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/language");
                return;
            } else {
                if (id == R.id.tvNotification) {
                    cmpsfbxt.vrmdykex.ihpsofjb("/module_mine/activity/notification");
                    return;
                }
                return;
            }
        }
        WebActivity.vmkneqpo vmkneqpoVar = WebActivity.ihpsofjb;
        String str = com.example.module_net.http.vmkneqpo.vmkneqpo;
        if (str == null) {
            str = String.format("https://www.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
            Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
            if (context == null) {
                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                throw null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
            String string = sharedPreferences.getString("Base_H5_WWW_Url", str);
            if (string != null) {
                str = string;
            }
            com.example.module_net.http.vmkneqpo.vmkneqpo = str;
        }
        String strConcat = str.concat("terms.html");
        String string2 = getResources().getString(R.string.text_user_agreement);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "resources.getString(com.…ring.text_user_agreement)");
        WebActivity.vmkneqpo.vmkneqpo(vmkneqpoVar, this, strConcat, string2, 8);
    }

    public final void rkepsjbu() {
        vrahqpbl(true);
        ((radynpso.ihpsofjb) mdkepoxu()).cmnpsoju.ivramyku.setText(getResources().getString(R.string.text_settings));
        ((radynpso.ihpsofjb) mdkepoxu()).cmnpsoju.ivramyku.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        ((radynpso.ihpsofjb) mdkepoxu()).cmnpsoju.adhwqgfj.setBackgroundColor(getResources().getColor(R.color.white));
        ((radynpso.ihpsofjb) mdkepoxu()).cmnpsoju.vrmdykex.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.ihpsofjb) mdkepoxu()).cmnpsoju.ikhwpfjl.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 19));
        ((radynpso.ihpsofjb) mdkepoxu()).cmnpsoju.ameqpsol.setImageResource(R.mipmap.icon_back_black);
        ((radynpso.ihpsofjb) mdkepoxu()).ameqpsol.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).cmdkheqj.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).irdyhqob.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).ikhwpfjl.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).adhwqgfj.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).ivramyku.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).rmdnweqx.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).rmykpgbt.setOnClickListener(this);
        ((radynpso.ihpsofjb) mdkepoxu()).vrmdykex.setOnClickListener(this);
        ((com.wanxing.module_main.present.cmdkheqj) rcdeqgof()).ameqpsol();
        ((radynpso.ihpsofjb) mdkepoxu()).ihpsofjb.setText(com.blankj.utilcode.util.rayksgxt.vmkneqpo());
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_mine_activity_settings, (ViewGroup) null, false);
        int i = R.id.includedSettingsTitle;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includedSettingsTitle, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            akeqsjxt.ivramyku ivramykuVarVmkneqpo = akeqsjxt.ivramyku.vmkneqpo(viewIcdkqoxt);
            i = R.id.tvAccountSecurity;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvAccountSecurity, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tvCache;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCache, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.tvChangeDomain;
                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvChangeDomain, constraintLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.tvClearCache;
                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvClearCache, constraintLayoutInflate);
                        if (textViewIcdkqoxt4 != null) {
                            i = R.id.tvLanguage;
                            TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvLanguage, constraintLayoutInflate);
                            if (textViewIcdkqoxt5 != null) {
                                i = R.id.tvLoginOut;
                                TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvLoginOut, constraintLayoutInflate);
                                if (textViewIcdkqoxt6 != null) {
                                    i = R.id.tvNotification;
                                    TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvNotification, constraintLayoutInflate);
                                    if (textViewIcdkqoxt7 != null) {
                                        i = R.id.tvPrivacySettings;
                                        TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvPrivacySettings, constraintLayoutInflate);
                                        if (textViewIcdkqoxt8 != null) {
                                            i = R.id.tvUserAgreement;
                                            TextView textViewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvUserAgreement, constraintLayoutInflate);
                                            if (textViewIcdkqoxt9 != null) {
                                                i = R.id.tvVersion;
                                                TextView textViewIcdkqoxt10 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVersion, constraintLayoutInflate);
                                                if (textViewIcdkqoxt10 != null) {
                                                    i = R.id.tvVersionCode;
                                                    TextView textViewIcdkqoxt11 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVersionCode, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt11 != null) {
                                                        i = R.id.v_bg;
                                                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_bg, constraintLayoutInflate);
                                                        if (viewIcdkqoxt2 != null) {
                                                            return new radynpso.ihpsofjb(constraintLayoutInflate, ivramykuVarVmkneqpo, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, textViewIcdkqoxt7, textViewIcdkqoxt8, textViewIcdkqoxt9, textViewIcdkqoxt10, textViewIcdkqoxt11, viewIcdkqoxt2);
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
}