package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.agencysign.AgencyAgencySignFragment;
import com.voiceroom.ui.fragment.agencysign.AgencyAnchorSignFragment;
import com.voiceroom.ui.fragment.agencysign.AgencySignTimeFragment;
import com.voiceroom.ui.viewmodel.AgencySignCeremonyViewModel;
import rykwsojt.irneqjbt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencySignCeremonyActivity extends BaseActivity<irneqjbt> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public final ViewModelLazy cmdkheqj;
    public String vrmdykex = "";
    public String irdyhqob = "";

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public AgencySignCeremonyActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.cmdkheqj = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(AgencySignCeremonyViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.AgencySignCeremonyActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.AgencySignCeremonyActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.AgencySignCeremonyActivity$special$$inlined$viewModels$default$3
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

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        String str = this.vrmdykex;
        if (str == null || str.length() == 0) {
            finish();
            return;
        }
        ViewModelLazy viewModelLazy = this.cmdkheqj;
        ((AgencySignCeremonyViewModel) viewModelLazy.getValue()).irdyhqob = this.vrmdykex;
        ((AgencySignCeremonyViewModel) viewModelLazy.getValue()).cmdkheqj = this.irdyhqob;
        ((AgencySignCeremonyViewModel) viewModelLazy.getValue()).ivramyku();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_sign_ceremony, (ViewGroup) null, false);
        int i = R.id.fl_content_fragment;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_content_fragment, constraintLayoutInflate) != null) {
            i = R.id.iv_back;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.line1;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line1, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.line2;
                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.line2, constraintLayoutInflate);
                    if (viewIcdkqoxt2 != null) {
                        i = R.id.ll_status_bar;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_status_bar, constraintLayoutInflate) != null) {
                            i = R.id.tv_agency_sign;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_agency_sign, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_anchor_sign;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_anchor_sign, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_sign_time;
                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_sign_time, constraintLayoutInflate);
                                    if (textViewIcdkqoxt3 != null) {
                                        return new irneqjbt(constraintLayoutInflate, imageViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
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
        adynwesg().cmnpsoju.setColorFilter(R.color.color_voice_black);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.AgencySignCeremonyActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((AgencySignCeremonyViewModel) this.cmdkheqj.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.AgencySignCeremonyActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer it = num;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                int iIntValue = it.intValue();
                int i = AgencySignCeremonyActivity.rmdnweqx;
                AgencySignCeremonyActivity agencySignCeremonyActivity = this.rayksgxt;
                int color = agencySignCeremonyActivity.getResources().getColor(R.color.color_voice_b1b1b1);
                int color2 = agencySignCeremonyActivity.getResources().getColor(R.color.theme_color);
                int[] iArr = {R.mipmap.voiceroom_agency_sign_status_wait, R.mipmap.voiceroom_agency_sign_status_wait, R.mipmap.voiceroom_agency_sign_status_wait};
                int[] iArr2 = {R.mipmap.voiceroom_agency_sign_step2, R.mipmap.voiceroom_agency_sign_status_wait, R.mipmap.voiceroom_agency_sign_status_wait};
                int[] iArr3 = {R.mipmap.voiceroom_agency_sign_step3, R.mipmap.voiceroom_agency_sign_step3, R.mipmap.voiceroom_agency_sign_status_finish};
                irneqjbt irneqjbtVarAdynwesg = agencySignCeremonyActivity.adynwesg();
                int i2 = iIntValue >= 0 ? color2 : color;
                TextView textView = irneqjbtVarAdynwesg.ikhwpfjl;
                textView.setTextColor(i2);
                Integer numRmykpgbt = kotlin.collections.rmykpgbt.rmykpgbt(iIntValue, iArr);
                textView.setCompoundDrawablesWithIntrinsicBounds(0, numRmykpgbt != null ? numRmykpgbt.intValue() : 0, 0, 0);
                irneqjbt irneqjbtVarAdynwesg2 = agencySignCeremonyActivity.adynwesg();
                int i3 = iIntValue >= 1 ? color2 : color;
                TextView textView2 = irneqjbtVarAdynwesg2.adhwqgfj;
                textView2.setTextColor(i3);
                Integer numRmykpgbt2 = kotlin.collections.rmykpgbt.rmykpgbt(iIntValue, iArr2);
                textView2.setCompoundDrawablesWithIntrinsicBounds(0, numRmykpgbt2 != null ? numRmykpgbt2.intValue() : 0, 0, 0);
                irneqjbt irneqjbtVarAdynwesg3 = agencySignCeremonyActivity.adynwesg();
                if (iIntValue >= 2) {
                    color = color2;
                }
                TextView textView3 = irneqjbtVarAdynwesg3.ivramyku;
                textView3.setTextColor(color);
                Integer numRmykpgbt3 = kotlin.collections.rmykpgbt.rmykpgbt(iIntValue, iArr3);
                textView3.setCompoundDrawablesWithIntrinsicBounds(0, numRmykpgbt3 != null ? numRmykpgbt3.intValue() : 0, 0, 0);
                agencySignCeremonyActivity.adynwesg().ameqpsol.setSelected(iIntValue >= 1);
                agencySignCeremonyActivity.adynwesg().rayksgxt.setSelected(iIntValue >= 2);
                Class cls = (Class) kotlin.collections.neqsfblt.ivhgbltu(kotlin.collections.rachnptu.adhwqgfj(AgencySignTimeFragment.class, AgencyAnchorSignFragment.class, AgencyAgencySignFragment.class), it.intValue());
                if (cls != null) {
                    FragmentManager supportFragmentManager = agencySignCeremonyActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                    vmkneqpoVar.vrmdykex((String) null, R.id.fl_content_fragment, cls);
                    vmkneqpoVar.rmykpgbt(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}