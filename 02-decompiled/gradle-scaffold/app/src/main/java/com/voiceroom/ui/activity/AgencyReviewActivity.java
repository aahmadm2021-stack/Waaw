package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.event.UnreadMineEvent;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.VoiceRoomAgencyAddFragment;
import com.voiceroom.ui.fragment.VoiceRoomAgencyLeaveFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyReviewActivity extends BaseActivity<rykwsojt.imynwpfb> {
    public static final /* synthetic */ int ihpsofjb = 0;
    public String rmykpgbt;
    public final ArrayList<Integer> vrmdykex = new ArrayList<>();
    public final ArrayList<Fragment> irdyhqob = new ArrayList<>();
    public final HashMap<Integer, View> cmdkheqj = new HashMap<>();
    public Integer rmdnweqx = 0;

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_review, (ViewGroup) null, false);
        int i = R.id.ib_voice_room_agency_review_back;
        ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_voice_room_agency_review_back, constraintLayoutInflate);
        if (imageButtonIcdkqoxt != null) {
            i = R.id.mi_voice_room_agency_review;
            TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_voice_room_agency_review, constraintLayoutInflate);
            if (tabLayoutIcdkqoxt != null) {
                i = R.id.vp_voice_room_agency_review;
                ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_voice_room_agency_review, constraintLayoutInflate);
                if (viewPager2Icdkqoxt != null) {
                    return new rykwsojt.imynwpfb(constraintLayoutInflate, imageButtonIcdkqoxt, tabLayoutIcdkqoxt, viewPager2Icdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0094  */
    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        final int i = 0;
        final int i2 = 1;
        mdkepoxu(true);
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("agencyId") : null;
        Intent intent2 = getIntent();
        this.rmykpgbt = intent2 != null ? intent2.getStringExtra("role") : null;
        Intent intent3 = getIntent();
        this.rmdnweqx = intent3 != null ? Integer.valueOf(intent3.getIntExtra("type", 0)) : null;
        Bundle bundle = new Bundle();
        bundle.putSerializable("guildId", serializableExtra);
        VoiceRoomAgencyAddFragment voiceRoomAgencyAddFragment = new VoiceRoomAgencyAddFragment();
        VoiceRoomAgencyLeaveFragment voiceRoomAgencyLeaveFragment = new VoiceRoomAgencyLeaveFragment();
        voiceRoomAgencyAddFragment.setArguments(bundle);
        voiceRoomAgencyLeaveFragment.setArguments(bundle);
        ArrayList<Integer> arrayList = this.vrmdykex;
        arrayList.clear();
        ArrayList<Fragment> arrayList2 = this.irdyhqob;
        arrayList2.clear();
        arrayList.add(R.string.voiceroom_text_add_in);
        arrayList2.add(voiceRoomAgencyAddFragment);
        String str = this.rmykpgbt;
        if (str != null) {
            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
            if (str.equals("MASTER")) {
                adynwesg().ameqpsol.setSelectedTabIndicatorHeight(com.example.common.utils.ikhwpfjl.vmkneqpo(2.0f));
                arrayList2.add(voiceRoomAgencyLeaveFragment);
                arrayList.add(R.string.voiceroom_text_leave);
            } else {
                adynwesg().ameqpsol.setSelectedTabIndicatorHeight(com.example.common.utils.ikhwpfjl.vmkneqpo(0.0f));
            }
        } else {
            adynwesg().ameqpsol.setSelectedTabIndicatorHeight(com.example.common.utils.ikhwpfjl.vmkneqpo(0.0f));
        }
        adynwesg().rayksgxt.setAdapter(new rdynqpgu.ameqpsol(this, arrayList2));
        new TabLayoutMediator(adynwesg().ameqpsol, adynwesg().rayksgxt, new rayksgxt(this, i)).attach();
        adynwesg().ameqpsol.addOnTabSelectedListener(new ivramyku(this));
        UnreadMineEvent.vmkneqpo();
        androidx.lifecycle.neqsfblt neqsfbltVar = new androidx.lifecycle.neqsfblt(this) { // from class: com.voiceroom.ui.activity.cmnpsoju
            public final /* synthetic */ AgencyReviewActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                AgencyReviewActivity this$0 = this.cmnpsoju;
                int i3 = i;
                int iIntValue = ((Integer) obj).intValue();
                switch (i3) {
                    case 0:
                        int i4 = AgencyReviewActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        View view = (View) this$0.cmdkheqj.get(R.string.voiceroom_text_add_in);
                        if (view != null) {
                            if (iIntValue <= 0) {
                                hnqsgjbt.adhwqgfj(view, false);
                            } else {
                                hnqsgjbt.adhwqgfj(view, true);
                            }
                        }
                        break;
                    default:
                        int i5 = AgencyReviewActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        View view2 = (View) this$0.cmdkheqj.get(R.string.voiceroom_text_leave);
                        if (view2 != null) {
                            if (iIntValue <= 0) {
                                hnqsgjbt.adhwqgfj(view2, false);
                            } else {
                                hnqsgjbt.adhwqgfj(view2, true);
                            }
                        }
                        break;
                }
            }
        };
        UnreadMineEvent.rayksgxt();
        UnreadMineEvent.cmdkheqj.adhwqgfj(this, neqsfbltVar);
        androidx.lifecycle.neqsfblt neqsfbltVar2 = new androidx.lifecycle.neqsfblt(this) { // from class: com.voiceroom.ui.activity.cmnpsoju
            public final /* synthetic */ AgencyReviewActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                AgencyReviewActivity this$0 = this.cmnpsoju;
                int i3 = i2;
                int iIntValue = ((Integer) obj).intValue();
                switch (i3) {
                    case 0:
                        int i4 = AgencyReviewActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        View view = (View) this$0.cmdkheqj.get(R.string.voiceroom_text_add_in);
                        if (view != null) {
                            if (iIntValue <= 0) {
                                hnqsgjbt.adhwqgfj(view, false);
                            } else {
                                hnqsgjbt.adhwqgfj(view, true);
                            }
                        }
                        break;
                    default:
                        int i5 = AgencyReviewActivity.ihpsofjb;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        View view2 = (View) this$0.cmdkheqj.get(R.string.voiceroom_text_leave);
                        if (view2 != null) {
                            if (iIntValue <= 0) {
                                hnqsgjbt.adhwqgfj(view2, false);
                            } else {
                                hnqsgjbt.adhwqgfj(view2, true);
                            }
                        }
                        break;
                }
            }
        };
        UnreadMineEvent.rayksgxt();
        UnreadMineEvent.rmdnweqx.adhwqgfj(this, neqsfbltVar2);
        rykwsojt.imynwpfb imynwpfbVarAdynwesg = adynwesg();
        Integer num = this.rmdnweqx;
        imynwpfbVarAdynwesg.rayksgxt.setCurrentItem(num != null ? num.intValue() : 0);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        rykwsojt.imynwpfb imynwpfbVarAdynwesg = adynwesg();
        imynwpfbVarAdynwesg.cmnpsoju.setOnClickListener(new ameqpsol(this, 0));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }
}