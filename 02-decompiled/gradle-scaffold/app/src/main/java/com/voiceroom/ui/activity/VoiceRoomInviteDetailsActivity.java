package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.VoiceRoomInviteRewardDetailsFragment;
import com.voiceroom.ui.fragment.VoiceRoomInviteUserDetailsFragment;
import java.util.ArrayList;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rykwsojt.dnqpsglx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomInviteDetailsActivity extends BaseActivity<dnqpsglx> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final ArrayList<Integer> vrmdykex = new ArrayList<>();
    public final ArrayList<Fragment> irdyhqob = new ArrayList<>();

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_acvity_invite_details, (ViewGroup) null, false);
        int i = R.id.fl_voice_room_invite_details_back;
        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_voice_room_invite_details_back, constraintLayoutInflate);
        if (frameLayoutIcdkqoxt != null) {
            i = R.id.mi_voice_room_invite_detail;
            MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_voice_room_invite_detail, constraintLayoutInflate);
            if (magicIndicatorIcdkqoxt != null) {
                i = R.id.vp_voice_room_invite_detail;
                ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_voice_room_invite_detail, constraintLayoutInflate);
                if (viewPagerIcdkqoxt != null) {
                    return new dnqpsglx(constraintLayoutInflate, frameLayoutIcdkqoxt, magicIndicatorIcdkqoxt, viewPagerIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        ArrayList<Integer> arrayList = this.vrmdykex;
        arrayList.clear();
        ArrayList<Fragment> arrayList2 = this.irdyhqob;
        arrayList2.clear();
        arrayList.add(R.string.voiceroom_invite_user_details);
        arrayList.add(R.string.voiceroom_invite_reward_details);
        VoiceRoomInviteUserDetailsFragment voiceRoomInviteUserDetailsFragment = new VoiceRoomInviteUserDetailsFragment();
        VoiceRoomInviteRewardDetailsFragment voiceRoomInviteRewardDetailsFragment = new VoiceRoomInviteRewardDetailsFragment();
        arrayList2.add(voiceRoomInviteUserDetailsFragment);
        arrayList2.add(voiceRoomInviteRewardDetailsFragment);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        adynwesg().rayksgxt.setAdapter(new rdynqpgu.rayksgxt(supportFragmentManager, arrayList2));
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(this);
        vmkneqpoVar.setAdapter(new rmkwqpsb(this));
        adynwesg().ameqpsol.setNavigator(vmkneqpoVar);
        adynwesg().rayksgxt.cmnpsoju(new com.voiceroom.widgets.ihpsofjb(adynwesg().ameqpsol));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        dnqpsglx dnqpsglxVarAdynwesg = adynwesg();
        dnqpsglxVarAdynwesg.cmnpsoju.setOnClickListener(new ameqpsol(this, 4));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }
}