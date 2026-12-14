package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.viewpager.widget.ViewPager;
import com.example.common.utils.StringExtKt;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.fragment.VoiceRoomAdminSetByAdminFragment;
import com.voiceroom.ui.fragment.VoiceRoomAdminSetByMemberFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomAdminSetViewModel;
import dykhpgtu.acmynblt;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomAdminSetActivity extends BaseActivity<rykwsojt.ircmdwst> {
    public final ViewModelLazy cmdkheqj;
    public final List<BaseFragment<? extends icdyhqxu.vmkneqpo>> vrmdykex = kotlin.collections.rachnptu.adhwqgfj(new VoiceRoomAdminSetByMemberFragment(), new VoiceRoomAdminSetByAdminFragment());
    public final List<String> irdyhqob = kotlin.collections.rachnptu.adhwqgfj(StringExtKt.rayksgxt(R.string.text_member_list), StringExtKt.rayksgxt(R.string.text_admin_list));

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

    public VoiceRoomAdminSetActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.cmdkheqj = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomAdminSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomAdminSetActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomAdminSetActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomAdminSetActivity$special$$inlined$viewModels$default$3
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
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_admin_set, (ViewGroup) null, false);
        int i = R.id.mi_voice_admin_set;
        MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_voice_admin_set, constraintLayoutInflate);
        if (magicIndicatorIcdkqoxt != null) {
            i = R.id.title_bar;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.title_bar, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                acmynblt acmynbltVarVmkneqpo = acmynblt.vmkneqpo(viewIcdkqoxt);
                i = R.id.v_line;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_line, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    i = R.id.viewpager;
                    ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, constraintLayoutInflate);
                    if (viewPagerIcdkqoxt != null) {
                        return new rykwsojt.ircmdwst(constraintLayoutInflate, magicIndicatorIcdkqoxt, acmynbltVarVmkneqpo, viewIcdkqoxt2, viewPagerIcdkqoxt);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("roomId") : null;
        if (stringExtra == null) {
            finish();
            return;
        }
        ((VoiceRoomAdminSetViewModel) this.cmdkheqj.getValue()).ivramyku = stringExtra;
        Iterable<BaseFragment> iterable = this.vrmdykex;
        for (BaseFragment baseFragment : iterable) {
            Bundle bundle = new Bundle();
            bundle.putString("roomId", stringExtra);
            baseFragment.setArguments(bundle);
        }
        adynwesg().ameqpsol.rayksgxt.setText(StringExtKt.rayksgxt(R.string.text_admin_settings));
        rykwsojt.ircmdwst ircmdwstVarAdynwesg = adynwesg();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        ircmdwstVarAdynwesg.ivramyku.setAdapter(new rdynqpgu.rayksgxt(supportFragmentManager, iterable));
        adynwesg().ivramyku.setOffscreenPageLimit(iterable.size());
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(this);
        vmkneqpoVar.setAdjustMode(true);
        vmkneqpoVar.setAdapter(new ircmdwst(this));
        adynwesg().cmnpsoju.setNavigator(vmkneqpoVar);
        adynwesg().ivramyku.cmnpsoju(new vykhwqgb.ameqpsol(adynwesg().cmnpsoju));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        VoiceRoomAdminSetViewModel voiceRoomAdminSetViewModel = (VoiceRoomAdminSetViewModel) this.cmdkheqj.getValue();
        voiceRoomAdminSetViewModel.ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomAdminSetActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }
}