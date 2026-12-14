package com.voiceroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.providers.IModuleMainShowRoomMyLiveProvider;
import com.example.common.utils.irdyhqob;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import rykwsojt.irmdhlxt;

public final class MainVoiceFollowFragment extends BaseFragment<irmdhlxt> {
    public final ArrayList<Integer> ikhwpfjl = new ArrayList<>();
    public final ArrayList<Fragment> vrmdykex = new ArrayList<>();

    public static void ircdkpjt(TextView textView, boolean z, String str) {
        if (textView != null) {
            if (str != null) {
                textView.setText(str);
            }
            textView.setTextSize(14.0f);
            if (z) {
                textView.setTextColor(textView.getResources().getColor(R.color.color_white));
                textView.setBackgroundResource(R.drawable.theme_color_gradient_rect_btn2);
            } else {
                textView.setTextColor(textView.getResources().getColor(R.color.color_b2b3b3b3));
                textView.setBackgroundResource(R.drawable.bg_white_r100);
            }
            textView.setTypeface(Typeface.defaultFromStyle(1));
            irdyhqob.vmkneqpo vmkneqpoVar = irdyhqob.vmkneqpo;
            Context context = textView.getContext();
            cdhnwfbx.ivramyku(context, "context");
            vmkneqpoVar.getClass();
            int iVmkneqpo = irdyhqob.vmkneqpo.vmkneqpo(context, 12.0f);
            Context context2 = textView.getContext();
            cdhnwfbx.ivramyku(context2, "context");
            int iVmkneqpo2 = irdyhqob.vmkneqpo.vmkneqpo(context2, 6.0f);
            Context context3 = textView.getContext();
            cdhnwfbx.ivramyku(context3, "context");
            int iVmkneqpo3 = irdyhqob.vmkneqpo.vmkneqpo(context3, 12.0f);
            Context context4 = textView.getContext();
            cdhnwfbx.ivramyku(context4, "context");
            textView.setPadding(iVmkneqpo, iVmkneqpo2, iVmkneqpo3, irdyhqob.vmkneqpo.vmkneqpo(context4, 6.0f));
            Context context5 = textView.getContext();
            cdhnwfbx.ivramyku(context5, "context");
            textView.setMinWidth(irdyhqob.vmkneqpo.vmkneqpo(context5, 82.0f));
            textView.setGravity(17);
            textView.invalidate();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_main_voice_follow, (ViewGroup) null, false);
        int i = R.id.mi_main_voice_room_follow;
        TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_main_voice_room_follow, constraintLayoutInflate);
        if (tabLayoutIcdkqoxt != null) {
            i = R.id.viewpager;
            ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, constraintLayoutInflate);
            if (viewPager2Icdkqoxt != null) {
                return new irmdhlxt(constraintLayoutInflate, tabLayoutIcdkqoxt, viewPager2Icdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ArrayList<Fragment> arrayList = this.vrmdykex;
        MainVoiceFollowListFragment.rmykpgbt.getClass();
        arrayList.add(MainVoiceFollowListFragment.vmkneqpo.vmkneqpo(1));
        arrayList.add(MainVoiceFollowListFragment.vmkneqpo.vmkneqpo(2));
        arrayList.add(MainVoiceFollowListFragment.vmkneqpo.vmkneqpo(3));
        ArrayList<Integer> arrayList2 = this.ikhwpfjl;
        arrayList2.add(R.string.voiceroom_home_tab_my_room);
        arrayList2.add(R.string.voiceroom_home_tab_followed);
        arrayList2.add(R.string.voiceroom_home_tab_recently);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        IModuleMainShowRoomMyLiveProvider iModuleMainShowRoomMyLiveProvider = (IModuleMainShowRoomMyLiveProvider) imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/providers/my_live").navigation();
        if (iModuleMainShowRoomMyLiveProvider != null) {
            arrayList.add(iModuleMainShowRoomMyLiveProvider.ivramyku());
            arrayList2.add(R.string.text_my_live);
        }
        vrahqpbl().ameqpsol.setAdapter(new rdynqpgu.ameqpsol(this, arrayList));
        irmdhlxt irmdhlxtVarVrahqpbl = vrahqpbl();
        irmdhlxtVarVrahqpbl.ameqpsol.setOffscreenPageLimit(arrayList2.size());
        irmdhlxt irmdhlxtVarVrahqpbl2 = vrahqpbl();
        irmdhlxt irmdhlxtVarVrahqpbl3 = vrahqpbl();
        new TabLayoutMediator(irmdhlxtVarVrahqpbl2.cmnpsoju, irmdhlxtVarVrahqpbl3.ameqpsol, new ikhwpfjl(this, 21)).attach();
        irmdhlxt irmdhlxtVarVrahqpbl4 = vrahqpbl();
        irmdhlxtVarVrahqpbl4.cmnpsoju.addOnTabSelectedListener(new vmkneqpo());
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}