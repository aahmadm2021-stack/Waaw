package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.providers.IModuleVoiceRoomByRankProvider;
import com.example.common.utils.StringExtKt;
import com.wanxing.module_main.ui.fragment.CharmListFragment;
import com.wanxing.module_main.ui.fragment.RichListFragment;
import java.util.ArrayList;
import java.util.Arrays;

public final class RankingActivity extends BaseUIActivity<com.wanxing.module_main.present.irdyhqob, vadyqpsf.irdyhqob> implements irmdqstu.vrdkhpbx {
    public static final /* synthetic */ int cdhnwfbx = 0;
    public final ArrayList<String> ihpsofjb = new ArrayList<>();
    public final ArrayList<Fragment> vrdkhpbx = new ArrayList<>();
    public int vryhnwqf;

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new com.wanxing.module_main.present.irdyhqob(this);
    }

    public final void rkepsjbu() {
        iamhqsgx(R.color.color_053540);
        vadyqpsf.irdyhqob irdyhqobVar = (vadyqpsf.irdyhqob) mdkepoxu();
        final int i = 0;
        irdyhqobVar.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.icdkqoxt
            public final /* synthetic */ RankingActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                RankingActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = RankingActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        return;
                    default:
                        int i3 = RankingActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.vryhnwqf != 2) {
                            com.wanxing.module_main.present.irdyhqob irdyhqobVar2 = (com.wanxing.module_main.present.irdyhqob) this$0.rcdeqgof();
                            if (irdyhqobVar2.rayksgxt == null) {
                                irdyhqobVar2.rayksgxt = new com.example.common.basemvp.dialog.vrmdykex(this$0, 1);
                            }
                            String strRayksgxt = StringExtKt.rayksgxt(R.string.text_ranking_tip);
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = irdyhqobVar2.rayksgxt;
                            if (vrmdykexVar != null) {
                                vrmdykexVar.adhwqgfj(strRayksgxt);
                            }
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = irdyhqobVar2.rayksgxt;
                            if (vrmdykexVar2 != null) {
                                vrmdykexVar2.show();
                                return;
                            }
                            return;
                        }
                        String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
                        if (str == null) {
                            str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
                            Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
                            if (context == null) {
                                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                                throw null;
                            }
                            SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
                            String string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
                            if (string != null) {
                                str = string;
                            }
                            com.example.module_net.http.vmkneqpo.cmnpsoju = str;
                        }
                        cmpsfbxt.vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", str.concat("rules/room-ranking.html"));
                        return;
                }
            }
        });
        vadyqpsf.irdyhqob irdyhqobVar2 = (vadyqpsf.irdyhqob) mdkepoxu();
        final int i2 = 1;
        irdyhqobVar2.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.icdkqoxt
            public final /* synthetic */ RankingActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                RankingActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = RankingActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        return;
                    default:
                        int i4 = RankingActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (this$0.vryhnwqf != 2) {
                            com.wanxing.module_main.present.irdyhqob irdyhqobVar3 = (com.wanxing.module_main.present.irdyhqob) this$0.rcdeqgof();
                            if (irdyhqobVar3.rayksgxt == null) {
                                irdyhqobVar3.rayksgxt = new com.example.common.basemvp.dialog.vrmdykex(this$0, 1);
                            }
                            String strRayksgxt = StringExtKt.rayksgxt(R.string.text_ranking_tip);
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = irdyhqobVar3.rayksgxt;
                            if (vrmdykexVar != null) {
                                vrmdykexVar.adhwqgfj(strRayksgxt);
                            }
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = irdyhqobVar3.rayksgxt;
                            if (vrmdykexVar2 != null) {
                                vrmdykexVar2.show();
                                return;
                            }
                            return;
                        }
                        String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
                        if (str == null) {
                            str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
                            Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
                            if (context == null) {
                                kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                                throw null;
                            }
                            SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
                            String string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
                            if (string != null) {
                                str = string;
                            }
                            com.example.module_net.http.vmkneqpo.cmnpsoju = str;
                        }
                        cmpsfbxt.vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", str.concat("rules/room-ranking.html"));
                        return;
                }
            }
        });
        ArrayList<String> arrayList = this.ihpsofjb;
        arrayList.add(getString(R.string.text_rich_list));
        arrayList.add(getString(R.string.text_charm_list));
        arrayList.add(getString(R.string.text_room_list));
        ArrayList<Fragment> arrayList2 = this.vrdkhpbx;
        arrayList2.add(new RichListFragment());
        arrayList2.add(new CharmListFragment());
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        IModuleVoiceRoomByRankProvider iModuleVoiceRoomByRankProvider = (IModuleVoiceRoomByRankProvider) imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/providers/rank_room").navigation();
        if (iModuleVoiceRoomByRankProvider != null) {
            arrayList2.add(iModuleVoiceRoomByRankProvider.adhwqgfj());
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        ((vadyqpsf.irdyhqob) mdkepoxu()).ikhwpfjl.setAdapter(new rdynqpgu.rayksgxt(supportFragmentManager, arrayList2));
        vadyqpsf.irdyhqob irdyhqobVar3 = (vadyqpsf.irdyhqob) mdkepoxu();
        irdyhqobVar3.ikhwpfjl.setOffscreenPageLimit(arrayList2.size());
        vadyqpsf.irdyhqob irdyhqobVar4 = (vadyqpsf.irdyhqob) mdkepoxu();
        irdyhqobVar4.ivramyku.setOnCheckedChangeListener(new com.showroom.ui.dialog.ameqpsol(this, 5));
        vadyqpsf.irdyhqob irdyhqobVar5 = (vadyqpsf.irdyhqob) mdkepoxu();
        irdyhqobVar5.ikhwpfjl.cmnpsoju(new rmkwqpsb(this));
        int intExtra = getIntent().getIntExtra("type", 0);
        if (intExtra < arrayList.size()) {
            ((vadyqpsf.irdyhqob) mdkepoxu()).ikhwpfjl.setCurrentItem(intExtra);
        }
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_main_activity_ranking, (ViewGroup) null, false);
        int i = R.id.charm_radio;
        RadioButton radioButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.charm_radio, constraintLayoutInflate);
        if (radioButtonIcdkqoxt != null) {
            i = R.id.flRankingBack;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flRankingBack, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.icon_back;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.icon_back, constraintLayoutInflate) != null) {
                    i = R.id.imgRankingMsg;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgRankingMsg, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.miRanking;
                        RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.miRanking, constraintLayoutInflate);
                        if (radioGroupIcdkqoxt != null) {
                            i = R.id.ranking_info;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ranking_info, constraintLayoutInflate) != null) {
                                i = R.id.room_radio;
                                RadioButton radioButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.room_radio, constraintLayoutInflate);
                                if (radioButtonIcdkqoxt2 != null) {
                                    i = R.id.vpRanking;
                                    ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vpRanking, constraintLayoutInflate);
                                    if (viewPagerIcdkqoxt != null) {
                                        i = R.id.wealth_radio;
                                        RadioButton radioButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.wealth_radio, constraintLayoutInflate);
                                        if (radioButtonIcdkqoxt3 != null) {
                                            return new vadyqpsf.irdyhqob(constraintLayoutInflate, radioButtonIcdkqoxt, viewIcdkqoxt, imageViewIcdkqoxt, radioGroupIcdkqoxt, radioButtonIcdkqoxt2, viewPagerIcdkqoxt, radioButtonIcdkqoxt3);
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