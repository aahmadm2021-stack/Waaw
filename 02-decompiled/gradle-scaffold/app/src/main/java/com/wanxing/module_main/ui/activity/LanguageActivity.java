package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.activity.BaseActivity;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.utils.StringExtKt;
import com.example.module_net.http.RetrofitManager;
import com.net.retrofit.http.RetrofitManager2;

public final class LanguageActivity extends BaseUIActivity<com.wanxing.module_main.present.vrmdykex, radynpso.ikhwpfjl> implements irmdqstu.rmdnweqx {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public int ihpsofjb = ((BaseActivity) this).ikhwpfjl;

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new com.wanxing.module_main.present.vrmdykex(this);
    }

    public final void ircdkpjt(int i) {
        rcmwqgoj.ameqpsol.cmnpsoju(i, getApplicationContext());
        String str = ((BaseActivity) this).adhwqgfj;
        if (i == ((BaseActivity) this).ikhwpfjl) {
            mdhnqpfx.ameqpsol.ikhwpfjl(str);
        } else {
            SharedPreferences.Editor editorEdit = mdhnqpfx.ameqpsol.vmkneqpo.getSharedPreferences("amar_sp", 0).edit();
            editorEdit.putInt(str, i);
            editorEdit.commit();
        }
        RetrofitManager2.vmkneqpo().vahqsobl();
        mdhnqpfx.cmnpsoju.vmkneqpo.getClass();
        mdhnqpfx.cmnpsoju.vrmdykex = null;
        RetrofitManager.cmnpsoju = "";
        com.example.common.utils.ivramyku.ikhwpfjl = null;
        mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_modified_success));
        com.example.common.utils.rcmdsgjl.vrdkhpbx();
        com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
        com.example.common.utils.vmkneqpo.ameqpsol.getClass();
        com.example.common.utils.vmkneqpo.ameqpsol();
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/main").navigation();
    }

    public final void rkepsjbu() {
        vrahqpbl(true);
        this.ihpsofjb = mdhnqpfx.ameqpsol.vmkneqpo(((BaseActivity) this).ikhwpfjl, ((BaseActivity) this).adhwqgfj).intValue();
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.ivramyku.setText(getResources().getString(R.string.text_language));
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.vrmdykex.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.ameqpsol.setImageResource(R.mipmap.icon_back_black);
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.adhwqgfj.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.ivramyku.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        final int i = 0;
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.rachnptu
            public final /* synthetic */ LanguageActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                LanguageActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = LanguageActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i3 = LanguageActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((radynpso.ikhwpfjl) this$0.mdkepoxu()).cmnpsoju.rayksgxt.setEnabled(false);
                        if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).rayksgxt.isChecked() && this$0.ihpsofjb != ((BaseActivity) this$0).ikhwpfjl) {
                            this$0.ircdkpjt(-2);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ikhwpfjl.isChecked() && this$0.ihpsofjb != 1) {
                            this$0.ircdkpjt(1);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).adhwqgfj.isChecked() && this$0.ihpsofjb != 0) {
                            this$0.ircdkpjt(0);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).vrdkhpbx.isChecked() && this$0.ihpsofjb != 2) {
                            this$0.ircdkpjt(2);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).cmdkheqj.isChecked() && this$0.ihpsofjb != 3) {
                            this$0.ircdkpjt(3);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ihpsofjb.isChecked() && this$0.ihpsofjb != 4) {
                            this$0.ircdkpjt(4);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ameqpsol.isChecked() && this$0.ihpsofjb != 5) {
                            this$0.ircdkpjt(5);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).rmdnweqx.isChecked() && this$0.ihpsofjb != 6) {
                            this$0.ircdkpjt(6);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).vrmdykex.isChecked() && this$0.ihpsofjb != 7) {
                            this$0.ircdkpjt(7);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ivramyku.isChecked() && this$0.ihpsofjb != 8) {
                            this$0.ircdkpjt(8);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).irdyhqob.isChecked() && this$0.ihpsofjb != 9) {
                            this$0.ircdkpjt(9);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).rmykpgbt.isChecked() && this$0.ihpsofjb != 10) {
                            this$0.ircdkpjt(10);
                        } else {
                            mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getResources().getString(R.string.text_modified_success));
                            this$0.finish();
                        }
                        break;
                }
            }
        });
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.rayksgxt.setVisibility(0);
        switch (this.ihpsofjb) {
            case 0:
                ((radynpso.ikhwpfjl) mdkepoxu()).adhwqgfj.setChecked(true);
                break;
            case 1:
                ((radynpso.ikhwpfjl) mdkepoxu()).ikhwpfjl.setChecked(true);
                break;
            case 2:
                ((radynpso.ikhwpfjl) mdkepoxu()).vrdkhpbx.setChecked(true);
                break;
            case 3:
                ((radynpso.ikhwpfjl) mdkepoxu()).cmdkheqj.setChecked(true);
                break;
            case 4:
                ((radynpso.ikhwpfjl) mdkepoxu()).ihpsofjb.setChecked(true);
                break;
            case 5:
                ((radynpso.ikhwpfjl) mdkepoxu()).ameqpsol.setChecked(true);
                break;
            case 6:
                ((radynpso.ikhwpfjl) mdkepoxu()).rmdnweqx.setChecked(true);
                break;
            case 7:
                ((radynpso.ikhwpfjl) mdkepoxu()).vrmdykex.setChecked(true);
                break;
            case 8:
                ((radynpso.ikhwpfjl) mdkepoxu()).ivramyku.setChecked(true);
                break;
            case 9:
                ((radynpso.ikhwpfjl) mdkepoxu()).irdyhqob.setChecked(true);
                break;
            case 10:
                ((radynpso.ikhwpfjl) mdkepoxu()).rmykpgbt.setChecked(true);
                break;
            default:
                ((radynpso.ikhwpfjl) mdkepoxu()).rayksgxt.setChecked(true);
                break;
        }
        final int i2 = 1;
        ((radynpso.ikhwpfjl) mdkepoxu()).cmnpsoju.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.rachnptu
            public final /* synthetic */ LanguageActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                LanguageActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = LanguageActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i4 = LanguageActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((radynpso.ikhwpfjl) this$0.mdkepoxu()).cmnpsoju.rayksgxt.setEnabled(false);
                        if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).rayksgxt.isChecked() && this$0.ihpsofjb != ((BaseActivity) this$0).ikhwpfjl) {
                            this$0.ircdkpjt(-2);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ikhwpfjl.isChecked() && this$0.ihpsofjb != 1) {
                            this$0.ircdkpjt(1);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).adhwqgfj.isChecked() && this$0.ihpsofjb != 0) {
                            this$0.ircdkpjt(0);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).vrdkhpbx.isChecked() && this$0.ihpsofjb != 2) {
                            this$0.ircdkpjt(2);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).cmdkheqj.isChecked() && this$0.ihpsofjb != 3) {
                            this$0.ircdkpjt(3);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ihpsofjb.isChecked() && this$0.ihpsofjb != 4) {
                            this$0.ircdkpjt(4);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ameqpsol.isChecked() && this$0.ihpsofjb != 5) {
                            this$0.ircdkpjt(5);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).rmdnweqx.isChecked() && this$0.ihpsofjb != 6) {
                            this$0.ircdkpjt(6);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).vrmdykex.isChecked() && this$0.ihpsofjb != 7) {
                            this$0.ircdkpjt(7);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).ivramyku.isChecked() && this$0.ihpsofjb != 8) {
                            this$0.ircdkpjt(8);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).irdyhqob.isChecked() && this$0.ihpsofjb != 9) {
                            this$0.ircdkpjt(9);
                        } else if (((radynpso.ikhwpfjl) this$0.mdkepoxu()).rmykpgbt.isChecked() && this$0.ihpsofjb != 10) {
                            this$0.ircdkpjt(10);
                        } else {
                            mdhnqpfx.ikhwpfjl.cmnpsoju(this$0.getResources().getString(R.string.text_modified_success));
                            this$0.finish();
                        }
                        break;
                }
            }
        });
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_mine_activity_language, (ViewGroup) null, false);
        int i = R.id.includeLanguageTitle;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includeLanguageTitle, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            akeqsjxt.ivramyku ivramykuVarVmkneqpo = akeqsjxt.ivramyku.vmkneqpo(viewIcdkqoxt);
            i = R.id.rbtnLanguageAr;
            RadioButton radioButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageAr, constraintLayoutInflate);
            if (radioButtonIcdkqoxt != null) {
                i = R.id.rbtnLanguageAuto;
                RadioButton radioButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageAuto, constraintLayoutInflate);
                if (radioButtonIcdkqoxt2 != null) {
                    i = R.id.rbtnLanguageBd;
                    RadioButton radioButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageBd, constraintLayoutInflate);
                    if (radioButtonIcdkqoxt3 != null) {
                        i = R.id.rbtnLanguageChina;
                        RadioButton radioButtonIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageChina, constraintLayoutInflate);
                        if (radioButtonIcdkqoxt4 != null) {
                            i = R.id.rbtnLanguageEnglish;
                            RadioButton radioButtonIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageEnglish, constraintLayoutInflate);
                            if (radioButtonIcdkqoxt5 != null) {
                                i = R.id.rbtnLanguageEs;
                                RadioButton radioButtonIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageEs, constraintLayoutInflate);
                                if (radioButtonIcdkqoxt6 != null) {
                                    i = R.id.rbtnLanguageIr;
                                    RadioButton radioButtonIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageIr, constraintLayoutInflate);
                                    if (radioButtonIcdkqoxt7 != null) {
                                        i = R.id.rbtnLanguageMaLai;
                                        RadioButton radioButtonIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageMaLai, constraintLayoutInflate);
                                        if (radioButtonIcdkqoxt8 != null) {
                                            i = R.id.rbtnLanguagePt;
                                            RadioButton radioButtonIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguagePt, constraintLayoutInflate);
                                            if (radioButtonIcdkqoxt9 != null) {
                                                i = R.id.rbtnLanguageTr;
                                                RadioButton radioButtonIcdkqoxt10 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageTr, constraintLayoutInflate);
                                                if (radioButtonIcdkqoxt10 != null) {
                                                    i = R.id.rbtnLanguageYinDi;
                                                    RadioButton radioButtonIcdkqoxt11 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageYinDi, constraintLayoutInflate);
                                                    if (radioButtonIcdkqoxt11 != null) {
                                                        i = R.id.rbtnLanguageYingni;
                                                        RadioButton radioButtonIcdkqoxt12 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rbtnLanguageYingni, constraintLayoutInflate);
                                                        if (radioButtonIcdkqoxt12 != null) {
                                                            i = R.id.rgpLanguage;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rgpLanguage, constraintLayoutInflate) != null) {
                                                                return new radynpso.ikhwpfjl(constraintLayoutInflate, ivramykuVarVmkneqpo, radioButtonIcdkqoxt, radioButtonIcdkqoxt2, radioButtonIcdkqoxt3, radioButtonIcdkqoxt4, radioButtonIcdkqoxt5, radioButtonIcdkqoxt6, radioButtonIcdkqoxt7, radioButtonIcdkqoxt8, radioButtonIcdkqoxt9, radioButtonIcdkqoxt10, radioButtonIcdkqoxt11, radioButtonIcdkqoxt12);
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
}