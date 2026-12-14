package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.utils.iramdesf;
import com.example.module_net.response.UserBean;
import com.wanxing.module_main.present.SetPasswordPresent;
import java.util.Arrays;

public final class SetPasswordActivity extends BaseUIActivity<SetPasswordPresent, radynpso.rmykpgbt> implements irmdqstu.vryhnwqf, View.OnClickListener {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public boolean ihpsofjb;

    public static final void ircdkpjt(SetPasswordActivity setPasswordActivity) {
        String string = ((radynpso.rmykpgbt) setPasswordActivity.mdkepoxu()).cmnpsoju.getText().toString();
        String string2 = ((radynpso.rmykpgbt) setPasswordActivity.mdkepoxu()).rayksgxt.getText().toString();
        String string3 = ((radynpso.rmykpgbt) setPasswordActivity.mdkepoxu()).ameqpsol.getText().toString();
        radynpso.rmykpgbt rmykpgbtVar = (radynpso.rmykpgbt) setPasswordActivity.mdkepoxu();
        boolean z = false;
        if (!setPasswordActivity.ihpsofjb ? !(string.length() <= 0 || string2.length() <= 0) : !(string.length() <= 0 || string2.length() <= 0 || string3.length() <= 0)) {
            z = true;
        }
        rmykpgbtVar.cmdkheqj.setEnabled(z);
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new SetPasswordPresent(this);
    }

    @Override // irmdqstu.vryhnwqf
    public final void irmneolu(boolean z) {
        if (z) {
            mdhnqpfx.ikhwpfjl.cmnpsoju(getString(R.string.text_set_password_success));
            finish();
        }
    }

    public void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        if (v.getId() == R.id.tv_set_password_commit) {
            if (this.ihpsofjb) {
                ((SetPasswordPresent) rcdeqgof()).ameqpsol(((radynpso.rmykpgbt) mdkepoxu()).cmnpsoju.getText().toString(), ((radynpso.rmykpgbt) mdkepoxu()).rayksgxt.getText().toString(), ((radynpso.rmykpgbt) mdkepoxu()).ameqpsol.getText().toString());
            } else {
                ((SetPasswordPresent) rcdeqgof()).adhwqgfj(((radynpso.rmykpgbt) mdkepoxu()).cmnpsoju.getText().toString(), ((radynpso.rmykpgbt) mdkepoxu()).rayksgxt.getText().toString());
            }
        }
    }

    public final void rkepsjbu() {
        this.ihpsofjb = getIntent().getBooleanExtra("passwordExists", false);
        vrahqpbl(true);
        ((radynpso.rmykpgbt) mdkepoxu()).irdyhqob.ikhwpfjl.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.rmykpgbt) mdkepoxu()).irdyhqob.adhwqgfj.setImageResource(R.mipmap.icon_back_black);
        ((radynpso.rmykpgbt) mdkepoxu()).irdyhqob.rayksgxt.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.rmykpgbt) mdkepoxu()).irdyhqob.cmnpsoju.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        ((radynpso.rmykpgbt) mdkepoxu()).irdyhqob.cmnpsoju.setText(getResources().getString(R.string.text_set_password));
        ((radynpso.rmykpgbt) mdkepoxu()).irdyhqob.ivramyku.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 18));
        ((radynpso.rmykpgbt) mdkepoxu()).ameqpsol.setVisibility(this.ihpsofjb ? 0 : 8);
        ((radynpso.rmykpgbt) mdkepoxu()).ikhwpfjl.setVisibility(this.ihpsofjb ? 0 : 8);
        ImageView imageView = ((radynpso.rmykpgbt) mdkepoxu()).ivramyku;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        float f = 82;
        com.example.common.utils.myweqsfj.cmdkheqj(imageView, userBeanAmeqpsol != null ? userBeanAmeqpsol.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        radynpso.rmykpgbt rmykpgbtVar = (radynpso.rmykpgbt) mdkepoxu();
        String string = getString(R.string.text_id_format);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo….R.string.text_id_format)");
        UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
        rmykpgbtVar.rmdnweqx.setText(String.format(string, Arrays.copyOf(new Object[]{userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getId() : null}, 1)));
        radynpso.rmykpgbt rmykpgbtVar2 = (radynpso.rmykpgbt) mdkepoxu();
        UserBean userBeanAmeqpsol3 = UserBean.vmkneqpo.ameqpsol();
        rmykpgbtVar2.rmykpgbt.setText(userBeanAmeqpsol3 != null ? userBeanAmeqpsol3.rachnptu() : null);
        com.example.common.utils.ihpsofjb.cmnpsoju(((radynpso.rmykpgbt) mdkepoxu()).cmnpsoju, ((radynpso.rmykpgbt) mdkepoxu()).adhwqgfj);
        com.example.common.utils.ihpsofjb.cmnpsoju(((radynpso.rmykpgbt) mdkepoxu()).rayksgxt, ((radynpso.rmykpgbt) mdkepoxu()).vrmdykex);
        com.example.common.utils.ihpsofjb.cmnpsoju(((radynpso.rmykpgbt) mdkepoxu()).ameqpsol, ((radynpso.rmykpgbt) mdkepoxu()).ikhwpfjl);
        ((radynpso.rmykpgbt) mdkepoxu()).cmnpsoju.setHint(this.ihpsofjb ? getString(R.string.text_please_input_old_password) : getString(R.string.text_please_input_password));
        ((radynpso.rmykpgbt) mdkepoxu()).rayksgxt.setHint(this.ihpsofjb ? getString(R.string.text_please_input_new_password) : getString(R.string.text_please_input_again_password));
        ((radynpso.rmykpgbt) mdkepoxu()).ameqpsol.setHint(this.ihpsofjb ? getString(R.string.text_please_input_again_new_password) : getString(R.string.text_please_input_again_new_password));
        ((radynpso.rmykpgbt) mdkepoxu()).cmnpsoju.addTextChangedListener(new vmkneqpo());
        ((radynpso.rmykpgbt) mdkepoxu()).rayksgxt.addTextChangedListener(new cmnpsoju());
        ((radynpso.rmykpgbt) mdkepoxu()).ameqpsol.addTextChangedListener(new ameqpsol());
        com.example.common.utils.ihpsofjb.vmkneqpo(((radynpso.rmykpgbt) mdkepoxu()).cmnpsoju);
        com.example.common.utils.ihpsofjb.vmkneqpo(((radynpso.rmykpgbt) mdkepoxu()).rayksgxt);
        com.example.common.utils.ihpsofjb.vmkneqpo(((radynpso.rmykpgbt) mdkepoxu()).ameqpsol);
        ((radynpso.rmykpgbt) mdkepoxu()).cmdkheqj.setOnClickListener(this);
    }

    @Override // irmdqstu.vryhnwqf
    public final void rweobxtu(boolean z) {
        if (z) {
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            if (userBeanAmeqpsol != null) {
                userBeanAmeqpsol.idynwqps();
            }
            UserBean.vmkneqpo.ivramyku(userBeanAmeqpsol);
            mdhnqpfx.ikhwpfjl.cmnpsoju(getString(R.string.text_set_password_success));
            finish();
        }
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_mine_activity_set_password, (ViewGroup) null, false);
        int i = R.id.ed_set_password_one;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_set_password_one, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.ed_set_password_three;
            EditText editTextIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_set_password_three, constraintLayoutInflate);
            if (editTextIcdkqoxt2 != null) {
                i = R.id.ed_set_password_two;
                EditText editTextIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_set_password_two, constraintLayoutInflate);
                if (editTextIcdkqoxt3 != null) {
                    i = R.id.img_set_password_avatar;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_set_password_avatar, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.img_set_password_one;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_set_password_one, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.img_set_password_three;
                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_set_password_three, constraintLayoutInflate);
                            if (imageViewIcdkqoxt3 != null) {
                                i = R.id.img_set_password_two;
                                ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_set_password_two, constraintLayoutInflate);
                                if (imageViewIcdkqoxt4 != null) {
                                    i = R.id.includedPrivacySetPasswordTitle;
                                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includedPrivacySetPasswordTitle, constraintLayoutInflate);
                                    if (viewIcdkqoxt != null) {
                                        akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                                        i = R.id.tv_set_password_commit;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_set_password_commit, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.tv_set_password_id;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_set_password_id, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                i = R.id.tv_set_password_nike;
                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_set_password_nike, constraintLayoutInflate);
                                                if (textViewIcdkqoxt3 != null) {
                                                    i = R.id.tv_set_password_over_tip;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_set_password_over_tip, constraintLayoutInflate) != null) {
                                                        return new radynpso.rmykpgbt(constraintLayoutInflate, editTextIcdkqoxt, editTextIcdkqoxt2, editTextIcdkqoxt3, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, cmnpsojuVarVmkneqpo, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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

    public static final class ameqpsol implements TextWatcher {
        public ameqpsol() {
        }

        public final void afterTextChanged(Editable editable) {
            SetPasswordActivity.ircdkpjt(SetPasswordActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class cmnpsoju implements TextWatcher {
        public cmnpsoju() {
        }

        public final void afterTextChanged(Editable editable) {
            SetPasswordActivity.ircdkpjt(SetPasswordActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            SetPasswordActivity.ircdkpjt(SetPasswordActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}