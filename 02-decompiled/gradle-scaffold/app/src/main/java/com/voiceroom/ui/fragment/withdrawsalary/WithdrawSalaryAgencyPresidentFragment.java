package com.voiceroom.ui.fragment.withdrawsalary;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.net.retrofit.bean.WithdrawSalaryWay;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.viewmodel.WithdrawSalaryViewModel;
import irckwqgf.rmykpgbt;
import java.util.Locale;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ivramyku;
import rcmqpgjt.vrcyjxtu;
import rykwsojt.vadnsoxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class WithdrawSalaryAgencyPresidentFragment extends BaseFragment<vadnsoxt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(WithdrawSalaryViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAgencyPresidentFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAgencyPresidentFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_withdraw_agency_president, (ViewGroup) null, false);
        int i = R.id.img_voice_room_collected_by_the_president_of_the_guild_avatar;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_collected_by_the_president_of_the_guild_avatar, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.img_voice_room_collected_by_the_president_of_the_guild_copy;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_collected_by_the_president_of_the_guild_copy, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.tv_confirm;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.tv_salary_extraction_rules;
                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_salary_extraction_rules, constraintLayoutInflate);
                    if (textViewIcdkqoxt2 != null) {
                        i = R.id.tv_voice_room_collected_by_the_president_of_the_guild;
                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_collected_by_the_president_of_the_guild, constraintLayoutInflate);
                        if (textViewIcdkqoxt3 != null) {
                            i = R.id.tv_voice_room_collected_by_the_president_of_the_guild_id;
                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_collected_by_the_president_of_the_guild_id, constraintLayoutInflate);
                            if (textViewIcdkqoxt4 != null) {
                                i = R.id.tv_voice_room_collected_by_the_president_of_the_guild_name;
                                TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_collected_by_the_president_of_the_guild_name, constraintLayoutInflate);
                                if (textViewIcdkqoxt5 != null) {
                                    i = R.id.view_voice_room_collected_by_the_president_of_the_guild;
                                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_collected_by_the_president_of_the_guild, constraintLayoutInflate);
                                    if (viewIcdkqoxt != null) {
                                        return new vadnsoxt(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, viewIcdkqoxt);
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

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAgencyPresidentFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                vrcyjxtu.ameqpsol ameqpsolVarRayksgxt;
                String strAmeqpsol;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                vrcyjxtu vrcyjxtuVar = (vrcyjxtu) ((WithdrawSalaryViewModel) this.rayksgxt.ikhwpfjl.getValue()).ivramyku.rayksgxt();
                if (vrcyjxtuVar != null && (ameqpsolVarRayksgxt = vrcyjxtuVar.rayksgxt()) != null && (strAmeqpsol = ameqpsolVarRayksgxt.ameqpsol()) != null) {
                    StringExtKt.cmnpsoju(strAmeqpsol);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAgencyPresidentFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ((WithdrawSalaryViewModel) this.rayksgxt.ikhwpfjl.getValue()).adhwqgfj(WithdrawSalaryWay.adhwqgfj, null, null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ((WithdrawSalaryViewModel) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<vrcyjxtu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.withdrawsalary.WithdrawSalaryAgencyPresidentFragment$initView$1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0022  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vrcyjxtu vrcyjxtuVar) {
                boolean z;
                vrcyjxtu.ameqpsol ameqpsolVarRayksgxt;
                String strAmeqpsol;
                vrcyjxtu.ameqpsol ameqpsolVarRayksgxt2;
                vrcyjxtu.ameqpsol ameqpsolVarRayksgxt3;
                vrcyjxtu.ameqpsol ameqpsolVarRayksgxt4;
                String strAmeqpsol2;
                vrcyjxtu vrcyjxtuVar2 = vrcyjxtuVar;
                WithdrawSalaryAgencyPresidentFragment withdrawSalaryAgencyPresidentFragment = this.rayksgxt;
                TextView textView = withdrawSalaryAgencyPresidentFragment.vrahqpbl().ivramyku;
                if (vrcyjxtuVar2 == null || (strAmeqpsol2 = vrcyjxtuVar2.ameqpsol()) == null) {
                    z = false;
                } else {
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (strAmeqpsol2.equals("ENABLE")) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                hnqsgjbt.cmnpsoju(textView, !z);
                withdrawSalaryAgencyPresidentFragment.vrahqpbl().ivramyku.setText(vrcyjxtuVar2 != null ? vrcyjxtuVar2.irdyhqob() : null);
                boolean zVmkneqpo = cdhnwfbx.vmkneqpo(vrcyjxtuVar2 != null ? vrcyjxtuVar2.adhwqgfj() : null, "GUILD_MASTER_COLLECT");
                ImageView imageView = withdrawSalaryAgencyPresidentFragment.vrahqpbl().cmnpsoju;
                String strVmkneqpo = (vrcyjxtuVar2 == null || (ameqpsolVarRayksgxt4 = vrcyjxtuVar2.rayksgxt()) == null) ? null : ameqpsolVarRayksgxt4.vmkneqpo();
                float f = 48;
                myweqsfj.vrdkhpbx(imageView, strVmkneqpo, 6.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
                withdrawSalaryAgencyPresidentFragment.vrahqpbl().vrmdykex.setText((vrcyjxtuVar2 == null || (ameqpsolVarRayksgxt3 = vrcyjxtuVar2.rayksgxt()) == null) ? null : ameqpsolVarRayksgxt3.cmnpsoju());
                vadnsoxt vadnsoxtVarVrahqpbl = withdrawSalaryAgencyPresidentFragment.vrahqpbl();
                String strRayksgxt = StringExtKt.rayksgxt(R.string.text_id_format);
                String strAmeqpsol3 = (vrcyjxtuVar2 == null || (ameqpsolVarRayksgxt2 = vrcyjxtuVar2.rayksgxt()) == null) ? null : ameqpsolVarRayksgxt2.ameqpsol();
                int i = ivramyku.vmkneqpo;
                vadnsoxtVarVrahqpbl.ikhwpfjl.setText(String.format(Locale.CHINA, strRayksgxt, new Object[]{strAmeqpsol3}));
                withdrawSalaryAgencyPresidentFragment.vrahqpbl().rayksgxt.setEnabled(!zVmkneqpo && (vrcyjxtuVar2 != null && (strAmeqpsol = vrcyjxtuVar2.ameqpsol()) != null && strAmeqpsol.equals("ENABLE")));
                withdrawSalaryAgencyPresidentFragment.vrahqpbl().adhwqgfj.setText(R.string.voiceroom_text_guild_master);
                myweqsfj.vrmdykex(withdrawSalaryAgencyPresidentFragment.vrahqpbl().adhwqgfj, (vrcyjxtuVar2 == null || (ameqpsolVarRayksgxt = vrcyjxtuVar2.rayksgxt()) == null) ? null : ameqpsolVarRayksgxt.rayksgxt(), false, false, (Float) null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}