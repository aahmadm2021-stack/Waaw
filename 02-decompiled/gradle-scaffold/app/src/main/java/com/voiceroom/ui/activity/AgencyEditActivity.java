package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.net.retrofit.bean.AgencyInfoResponse;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.viewmodel.AgencyEditViewModel;
import dykhpgtu.vdwqojbx;
import java.util.ArrayList;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyEditActivity extends BaseActivity<rykwsojt.icdkqoxt> implements View.OnClickListener {
    public static final /* synthetic */ int irdyhqob = 0;
    public final ViewModelLazy vrmdykex;

    public AgencyEditActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(AgencyEditViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.AgencyEditActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.AgencyEditActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.AgencyEditActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public static final void dkqsgfxu(AgencyEditActivity agencyEditActivity) {
        String string = agencyEditActivity.adynwesg().ameqpsol.getText().toString();
        String string2 = agencyEditActivity.adynwesg().cmnpsoju.getText().toString();
        if (string.length() == 0) {
            agencyEditActivity.adynwesg().vrmdykex.setEnabled(false);
            return;
        }
        AgencyInfoResponse agencyInfoResponse = agencyEditActivity.ircdkpjt().adhwqgfj;
        if (string.equals(agencyInfoResponse != null ? agencyInfoResponse.getName() : null)) {
            AgencyInfoResponse agencyInfoResponse2 = agencyEditActivity.ircdkpjt().adhwqgfj;
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(string2, agencyInfoResponse2 != null ? agencyInfoResponse2.getIntroduce() : null) && agencyEditActivity.ircdkpjt().ivramyku == null) {
                agencyEditActivity.adynwesg().vrmdykex.setEnabled(false);
                return;
            }
        }
        agencyEditActivity.adynwesg().vrmdykex.setEnabled(true);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        String name;
        String name2;
        CharSequence introduce;
        AgencyInfoResponse agencyInfoResponse = ircdkpjt().adhwqgfj;
        String strCmnpsoju = agencyInfoResponse != null ? agencyInfoResponse.cmnpsoju() : null;
        if (strCmnpsoju == null || strCmnpsoju.length() == 0) {
            adynwesg().rayksgxt.setImageResource(R.mipmap.voiceroom_icon_agency_edit_add_cover);
        } else {
            ImageView imageView = adynwesg().rayksgxt;
            AgencyInfoResponse agencyInfoResponse2 = ircdkpjt().adhwqgfj;
            String strCmnpsoju2 = agencyInfoResponse2 != null ? agencyInfoResponse2.cmnpsoju() : null;
            float f = 150;
            com.example.common.utils.myweqsfj.vrdkhpbx(imageView, strCmnpsoju2, 16.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
        }
        rykwsojt.icdkqoxt icdkqoxtVarAdynwesg = adynwesg();
        AgencyInfoResponse agencyInfoResponse3 = ircdkpjt().adhwqgfj;
        CharSequence charSequence = "";
        if (agencyInfoResponse3 == null || (name = agencyInfoResponse3.getName()) == null) {
            name = "";
        }
        icdkqoxtVarAdynwesg.ameqpsol.setText(name);
        rykwsojt.icdkqoxt icdkqoxtVarAdynwesg2 = adynwesg();
        AgencyInfoResponse agencyInfoResponse4 = ircdkpjt().adhwqgfj;
        if (agencyInfoResponse4 == null || (name2 = agencyInfoResponse4.getName()) == null) {
            name2 = "";
        }
        icdkqoxtVarAdynwesg2.ikhwpfjl.setText(name2.length() + "/30");
        rykwsojt.icdkqoxt icdkqoxtVarAdynwesg3 = adynwesg();
        AgencyInfoResponse agencyInfoResponse5 = ircdkpjt().adhwqgfj;
        if (agencyInfoResponse5 != null && (introduce = agencyInfoResponse5.getIntroduce()) != null) {
            charSequence = introduce;
        }
        icdkqoxtVarAdynwesg3.cmnpsoju.setText(charSequence);
        adynwesg().ameqpsol.addTextChangedListener(new vmkneqpo());
        adynwesg().cmnpsoju.addTextChangedListener(new cmnpsoju());
    }

    public final AgencyEditViewModel ircdkpjt() {
        return (AgencyEditViewModel) this.vrmdykex.getValue();
    }

    public void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        int id = v.getId();
        if (id == R.id.ibBack) {
            finish();
            return;
        }
        if (id != R.id.tv_voice_room_agency_edit_agency_save) {
            if (id == R.id.img_voice_room_agency_edit_cover) {
                com.example.common.utils.pictureSelector.cmdkheqj.cmnpsoju(this, 1, false, 1, (ArrayList) null, false, false, 0.0f, 0.0f, 400, 400, new ameqpsol(), 29632);
                return;
            }
            return;
        }
        String string = adynwesg().ameqpsol.getText().toString();
        String string2 = adynwesg().cmnpsoju.getText().toString();
        if (string == null || string.length() == 0) {
            return;
        }
        rmykpgbt(true);
        ircdkpjt().adhwqgfj(string, string2, new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.AgencyEditActivity.onClick.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                AgencyEditActivity agencyEditActivity = AgencyEditActivity.this;
                agencyEditActivity.rmykpgbt(false);
                if (zBooleanValue) {
                    agencyEditActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_edit, (ViewGroup) null, false);
        int i = R.id.ed_voice_room_agency_edit_agency_introduction;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_voice_room_agency_edit_agency_introduction, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.ed_voice_room_agency_edit_agency_name;
            EditText editTextIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_voice_room_agency_edit_agency_name, constraintLayoutInflate);
            if (editTextIcdkqoxt2 != null) {
                i = R.id.img_voice_room_agency_edit_cover;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_agency_edit_cover, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.include_agency_edit_title;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_agency_edit_title, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
                        i = R.id.tv_voice_room_agency_edit_agency_introduction;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_edit_agency_introduction, constraintLayoutInflate) != null) {
                            i = R.id.tv_voice_room_agency_edit_agency_introduction_size;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_edit_agency_introduction_size, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_voice_room_agency_edit_agency_name;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_edit_agency_name, constraintLayoutInflate) != null) {
                                    i = R.id.tv_voice_room_agency_edit_agency_name_size;
                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_edit_agency_name_size, constraintLayoutInflate);
                                    if (textViewIcdkqoxt2 != null) {
                                        i = R.id.tv_voice_room_agency_edit_agency_save;
                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_agency_edit_agency_save, constraintLayoutInflate);
                                        if (textViewIcdkqoxt3 != null) {
                                            i = R.id.view_agency_desc;
                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_agency_desc, constraintLayoutInflate);
                                            if (viewIcdkqoxt2 != null) {
                                                i = R.id.view_agency_name;
                                                View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_agency_name, constraintLayoutInflate);
                                                if (viewIcdkqoxt3 != null) {
                                                    return new rykwsojt.icdkqoxt(constraintLayoutInflate, editTextIcdkqoxt, editTextIcdkqoxt2, imageViewIcdkqoxt, vdwqojbxVarVmkneqpo, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt2, viewIcdkqoxt3);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        AgencyEditViewModel agencyEditViewModelIrcdkpjt = ircdkpjt();
        AgencyInfoResponse serializableExtra = getIntent().getSerializableExtra("agencyInfoResponse");
        agencyEditViewModelIrcdkpjt.adhwqgfj = serializableExtra instanceof AgencyInfoResponse ? serializableExtra : null;
        if (ircdkpjt().adhwqgfj == null) {
            finish();
        }
        adynwesg().ivramyku.ameqpsol.setText(getString(R.string.voiceroom_text_edit_agency));
        adynwesg().ivramyku.ameqpsol.setTextColor(getResources().getColor(R.color.color_333333));
        adynwesg().ivramyku.cmnpsoju.setColorFilter(R.color.color_voice_black);
        adynwesg().ivramyku.ivramyku.setBackgroundColor(getResources().getColor(R.color.color_white));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().ivramyku.cmnpsoju.setOnClickListener(this);
        adynwesg().rayksgxt.setOnClickListener(this);
        adynwesg().vrmdykex.setOnClickListener(this);
        adynwesg().cmnpsoju.addTextChangedListener(new com.showroom.ui.dialog.setting.vmkneqpo(adynwesg().adhwqgfj, StringExtKt.rayksgxt(R.string.voiceroom_text_agency_edit_introduction_size), 5));
    }

    public static final class ameqpsol implements com.example.common.utils.pictureSelector.irdyhqob<com.example.common.utils.pictureSelector.ivramyku> {
        public ameqpsol() {
        }

        public final void ameqpsol(ArrayList<com.example.common.utils.pictureSelector.ivramyku> arrayList) {
            com.example.common.utils.pictureSelector.ivramyku ivramykuVar = (com.example.common.utils.pictureSelector.ivramyku) kotlin.collections.neqsfblt.rmkwqpsb(arrayList);
            if (ivramykuVar == null) {
                return;
            }
            int i = AgencyEditActivity.irdyhqob;
            AgencyEditActivity agencyEditActivity = AgencyEditActivity.this;
            agencyEditActivity.ircdkpjt().ivramyku = ivramykuVar;
            agencyEditActivity.ircdkpjt().ikhwpfjl = null;
            String str = (!ivramykuVar.cdhnwfbx || kotlin.text.rachnptu.rmdnweqx(ivramykuVar.ikhwpfjl, "image/gif", true)) ? ivramykuVar.cmnpsoju : ivramykuVar.rayksgxt;
            String str2 = str;
            float f = 150;
            com.example.common.utils.myweqsfj.vrdkhpbx(agencyEditActivity.adynwesg().rayksgxt, str2, 16.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
            AgencyEditActivity.dkqsgfxu(agencyEditActivity);
        }

        public final void vmkneqpo() {
        }
    }

    public static final class cmnpsoju implements TextWatcher {
        public cmnpsoju() {
        }

        public final void afterTextChanged(Editable editable) {
            AgencyEditActivity.this.adynwesg().adhwqgfj.setText((editable != null ? editable.length() : 0) + "/200");
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            AgencyEditActivity.dkqsgfxu(AgencyEditActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static final class vmkneqpo implements TextWatcher {
        public vmkneqpo() {
        }

        public final void afterTextChanged(Editable editable) {
            AgencyEditActivity agencyEditActivity = AgencyEditActivity.this;
            agencyEditActivity.adynwesg().ikhwpfjl.setText((editable != null ? editable.length() : 0) + "/30");
            AgencyEditActivity.dkqsgfxu(agencyEditActivity);
        }

        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            AgencyEditActivity.dkqsgfxu(AgencyEditActivity.this);
        }

        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}