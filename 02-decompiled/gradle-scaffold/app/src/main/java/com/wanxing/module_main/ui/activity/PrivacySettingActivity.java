package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.SwitchButton;
import com.example.module_net.response.UserBean;
import com.wanxing.module_main.present.PrivacySettingPresent;

public final class PrivacySettingActivity extends BaseUIActivity<PrivacySettingPresent, radynpso.cmdkheqj> implements irmdqstu.ihpsofjb, SwitchButton.rayksgxt {
    public static final /* synthetic */ int ihpsofjb = 0;

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new PrivacySettingPresent(this);
    }

    @Override // irmdqstu.ihpsofjb
    public final void akwqpsfx(SwitchButton switchButton, boolean z) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(switchButton, "switchButton");
        if (z) {
            return;
        }
        switchButton.setOnCheckedChangeListener((SwitchButton.rayksgxt) null);
        switchButton.setChecked(!switchButton.cmhnepox);
        switchButton.setOnCheckedChangeListener(this);
    }

    @Override // irmdqstu.ihpsofjb
    public final void dnqpsglx(boolean z) {
        ((radynpso.cmdkheqj) mdkepoxu()).ameqpsol.setOnCheckedChangeListener((SwitchButton.rayksgxt) null);
        ((radynpso.cmdkheqj) mdkepoxu()).ameqpsol.setChecked(z);
        ((radynpso.cmdkheqj) mdkepoxu()).ameqpsol.setOnCheckedChangeListener(this);
    }

    @Override // irmdqstu.ihpsofjb
    public final void icdkqoxt(SwitchButton switchButton, boolean z) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(switchButton, "switchButton");
        if (z) {
            return;
        }
        switchButton.setOnCheckedChangeListener((SwitchButton.rayksgxt) null);
        switchButton.setChecked(!switchButton.cmhnepox);
        switchButton.setOnCheckedChangeListener(this);
    }

    @Override // irmdqstu.ihpsofjb
    public final void irdyhqob(String str) {
        radynpso.cmdkheqj cmdkheqjVar = (radynpso.cmdkheqj) mdkepoxu();
        boolean z = false;
        if (str != null) {
            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, "YES")) {
                z = true;
            }
        }
        cmdkheqjVar.rayksgxt.setChecked(z);
        ((radynpso.cmdkheqj) mdkepoxu()).rayksgxt.setOnCheckedChangeListener(this);
    }

    @Override // irmdqstu.ihpsofjb
    public final void irneqjbt(String str) {
        if (str == null || str.length() == 0) {
            ((radynpso.cmdkheqj) mdkepoxu()).adhwqgfj.setVisibility(8);
            ((radynpso.cmdkheqj) mdkepoxu()).ivramyku.setVisibility(8);
            return;
        }
        ((radynpso.cmdkheqj) mdkepoxu()).adhwqgfj.setVisibility(0);
        ((radynpso.cmdkheqj) mdkepoxu()).ivramyku.setVisibility(0);
        radynpso.cmdkheqj cmdkheqjVar = (radynpso.cmdkheqj) mdkepoxu();
        cmdkheqjVar.ivramyku.setChecked(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, "OFF"));
        ((radynpso.cmdkheqj) mdkepoxu()).ivramyku.setOnCheckedChangeListener(this);
    }

    public final void neqsfblt(SwitchButton view, boolean z) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        int id = view.getId();
        if (id == R.id.sbPrivacySettings) {
            ((PrivacySettingPresent) rcdeqgof()).vrmdykex(view, z);
        } else if (id == R.id.sbVoiceRoomDisplaySettings) {
            ((PrivacySettingPresent) rcdeqgof()).adhwqgfj(view, z);
        } else if (id == R.id.sbOnlyMessageSettings) {
            ((PrivacySettingPresent) rcdeqgof()).ikhwpfjl(view, z);
        }
    }

    public final void rkepsjbu() {
        vrahqpbl(true);
        ((radynpso.cmdkheqj) mdkepoxu()).cmnpsoju.ameqpsol.setImageResource(R.mipmap.icon_back_black);
        ((radynpso.cmdkheqj) mdkepoxu()).cmnpsoju.adhwqgfj.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.cmdkheqj) mdkepoxu()).cmnpsoju.vrmdykex.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.cmdkheqj) mdkepoxu()).cmnpsoju.ivramyku.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        ((radynpso.cmdkheqj) mdkepoxu()).cmnpsoju.ivramyku.setText(getResources().getString(R.string.text_privacy_settings));
        ((radynpso.cmdkheqj) mdkepoxu()).cmnpsoju.ikhwpfjl.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 17));
        ((PrivacySettingPresent) rcdeqgof()).ivramyku();
        ((PrivacySettingPresent) rcdeqgof()).ameqpsol();
        UserBean.rayksgxt.getClass();
        iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
        dnqpsglx(ihpsofjbVarRayksgxt != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(ihpsofjbVarRayksgxt.rayksgxt(), Boolean.TRUE) : false);
        ((PrivacySettingPresent) rcdeqgof()).rayksgxt();
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_mine_activity_privacy_setting, (ViewGroup) null, false);
        int i = R.id.includedPrivacySettingsTitle;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includedPrivacySettingsTitle, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            akeqsjxt.ivramyku ivramykuVarVmkneqpo = akeqsjxt.ivramyku.vmkneqpo(viewIcdkqoxt);
            i = R.id.sbOnlyMessageSettings;
            SwitchButton switchButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbOnlyMessageSettings, constraintLayoutInflate);
            if (switchButtonIcdkqoxt != null) {
                i = R.id.sbPrivacySettings;
                SwitchButton switchButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbPrivacySettings, constraintLayoutInflate);
                if (switchButtonIcdkqoxt2 != null) {
                    i = R.id.sbVoiceRoomDisplaySettings;
                    SwitchButton switchButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbVoiceRoomDisplaySettings, constraintLayoutInflate);
                    if (switchButtonIcdkqoxt3 != null) {
                        i = R.id.tvOnlyMessageSettings;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvOnlyMessageSettings, constraintLayoutInflate) != null) {
                            i = R.id.tvPrivacySettings;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvPrivacySettings, constraintLayoutInflate) != null) {
                                i = R.id.tvVoiceRoomDisplaySettings;
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomDisplaySettings, constraintLayoutInflate);
                                if (textViewIcdkqoxt != null) {
                                    i = R.id.v_bg;
                                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_bg, constraintLayoutInflate);
                                    if (viewIcdkqoxt2 != null) {
                                        return new radynpso.cmdkheqj(constraintLayoutInflate, ivramykuVarVmkneqpo, switchButtonIcdkqoxt, switchButtonIcdkqoxt2, switchButtonIcdkqoxt3, textViewIcdkqoxt, viewIcdkqoxt2);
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