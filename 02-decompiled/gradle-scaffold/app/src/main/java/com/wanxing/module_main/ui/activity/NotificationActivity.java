package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.wanxing.module_main.present.NotificationPresent;
import com.wanxing.module_main.ui.fragment.ChatNotificationListFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge.BadgeAnchor;

public final class NotificationActivity extends BaseUIActivity<NotificationPresent, vradygfx.cmnpsoju> implements irmdqstu.cmdkheqj {
    public static final /* synthetic */ int cdhnwfbx = 0;
    public final kotlin.rayksgxt ihpsofjb = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<TextView>() { // from class: com.wanxing.module_main.ui.activity.NotificationActivity$tvInteractionBadge$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final TextView invoke() {
            TextView textViewInflate = this.rayksgxt.getLayoutInflater().inflate(R.layout.badge_layout, (ViewGroup) null);
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(textViewInflate, "null cannot be cast to non-null type android.widget.TextView");
            return textViewInflate;
        }
    });
    public final kotlin.rayksgxt vrdkhpbx = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<TextView>() { // from class: com.wanxing.module_main.ui.activity.NotificationActivity$tvNoticeBadge$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final TextView invoke() {
            TextView textViewInflate = this.rayksgxt.getLayoutInflater().inflate(R.layout.badge_layout, (ViewGroup) null);
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(textViewInflate, "null cannot be cast to non-null type android.widget.TextView");
            return textViewInflate;
        }
    });
    public final kotlin.rayksgxt vryhnwqf = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<List<cmnpsoju>>() { // from class: com.wanxing.module_main.ui.activity.NotificationActivity$fragmentPageList$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final List<NotificationActivity.cmnpsoju> invoke() {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            String string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_notification_interaction);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "BaseApplication.getConte…notification_interaction)");
            ChatNotificationListFragment.ihpsofjb.getClass();
            ChatNotificationListFragment chatNotificationListFragmentVmkneqpo = ChatNotificationListFragment.vmkneqpo.vmkneqpo(1);
            int i = NotificationActivity.cdhnwfbx;
            NotificationActivity notificationActivity = this.rayksgxt;
            NotificationActivity.cmnpsoju cmnpsojuVar = new NotificationActivity.cmnpsoju(string, chatNotificationListFragmentVmkneqpo, (TextView) notificationActivity.ihpsofjb.getValue());
            String string2 = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_notification_notice);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "BaseApplication.getConte…chat_notification_notice)");
            return kotlin.collections.rachnptu.ikhwpfjl(cmnpsojuVar, new NotificationActivity.cmnpsoju(string2, ChatNotificationListFragment.vmkneqpo.vmkneqpo(3), (TextView) notificationActivity.vrdkhpbx.getValue()));
        }
    });

    public static final class cmnpsoju {
        public final TextView ameqpsol;
        public final ChatNotificationListFragment cmnpsoju;
        public final String vmkneqpo;

        public cmnpsoju(String title, ChatNotificationListFragment fragment, TextView badge) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(title, "title");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(fragment, "fragment");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(badge, "badge");
            this.vmkneqpo = title;
            this.cmnpsoju = fragment;
            this.ameqpsol = badge;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof cmnpsoju)) {
                return false;
            }
            cmnpsoju cmnpsojuVar = (cmnpsoju) obj;
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, cmnpsojuVar.vmkneqpo) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.cmnpsoju, cmnpsojuVar.cmnpsoju) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.ameqpsol, cmnpsojuVar.ameqpsol);
        }

        public final int hashCode() {
            return this.ameqpsol.hashCode() + ((this.cmnpsoju.hashCode() + (this.vmkneqpo.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "NotificationTabLayoutBean(title=" + this.vmkneqpo + ", fragment=" + this.cmnpsoju + ", badge=" + this.ameqpsol + ")";
        }
    }

    public final class vmkneqpo extends rahqpfbl.vmkneqpo {
        public vmkneqpo() {
        }

        @Override // rahqpfbl.vmkneqpo
        public final rahqpfbl.rayksgxt ameqpsol(int i, Context context) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(context, "context");
            amwpgjlx.vmkneqpo vmkneqpoVar = new amwpgjlx.vmkneqpo(context);
            vcmhnelu.vmkneqpo vmkneqpoVar2 = new vcmhnelu.vmkneqpo(context);
            NotificationActivity notificationActivity = NotificationActivity.this;
            vmkneqpoVar2.setText(((cmnpsoju) ((List) notificationActivity.vryhnwqf.getValue()).get(i)).vmkneqpo);
            vmkneqpoVar2.setNormalColor(Color.parseColor("#E2E6E9"));
            vmkneqpoVar2.setSelectedColor(Color.parseColor("#212125"));
            vmkneqpoVar2.setTextSize(16.0f);
            vmkneqpoVar2.setOnClickListener(new com.showroom.ui.activity.setting.vmkneqpo(i, 9, notificationActivity));
            vmkneqpoVar.setInnerPagerTitleView(vmkneqpoVar2);
            vmkneqpoVar.setBadgeView(((cmnpsoju) ((List) notificationActivity.vryhnwqf.getValue()).get(i)).ameqpsol);
            BadgeAnchor badgeAnchor = BadgeAnchor.cmdkheqj;
            com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar3 = com.example.common.utils.irdyhqob.vmkneqpo;
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            adkhejbu.vmkneqpo vmkneqpoVarVmkneqpo = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo();
            vmkneqpoVar3.getClass();
            vmkneqpoVar.setXBadgeRule(new amwpgjlx.cmnpsoju(badgeAnchor, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(vmkneqpoVarVmkneqpo, 1.0f)));
            vmkneqpoVar.setYBadgeRule(new amwpgjlx.cmnpsoju(BadgeAnchor.irdyhqob, 0));
            vmkneqpoVar.setAutoCancelBadge(true);
            return vmkneqpoVar;
        }

        @Override // rahqpfbl.vmkneqpo
        public final rahqpfbl.ameqpsol cmnpsoju(Context context) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(context, "context");
            iayhnepg.vmkneqpo vmkneqpoVar = new iayhnepg.vmkneqpo(context);
            vmkneqpoVar.setMode(1);
            vmkneqpoVar.setColors(Integer.valueOf(Color.parseColor("#FF212125")));
            com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar2 = com.example.common.utils.irdyhqob.vmkneqpo;
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            adkhejbu.vmkneqpo vmkneqpoVarVmkneqpo = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo();
            vmkneqpoVar2.getClass();
            vmkneqpoVar.setLineHeight(com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(vmkneqpoVarVmkneqpo, 2.0f));
            vmkneqpoVar.setRoundRadius(com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), 2.0f));
            return vmkneqpoVar;
        }

        @Override // rahqpfbl.vmkneqpo
        public final int vmkneqpo() {
            return ((List) NotificationActivity.this.vryhnwqf.getValue()).size();
        }
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new NotificationPresent(this);
    }

    @Override // irmdqstu.cmdkheqj
    public final void iramdesf(iamdkhob.rmkwqpsb rmkwqpsbVar) {
        Integer numVmkneqpo = rmkwqpsbVar.vmkneqpo();
        int iIntValue = numVmkneqpo != null ? numVmkneqpo.intValue() : 0;
        Integer numCmnpsoju = rmkwqpsbVar.cmnpsoju();
        int iIntValue2 = numCmnpsoju != null ? numCmnpsoju.intValue() : 0;
        TextView textView = (TextView) this.ihpsofjb.getValue();
        if (iIntValue <= 0) {
            textView.setVisibility(8);
        } else {
            textView.setText(iIntValue > 99 ? "99+" : String.valueOf(iIntValue));
            textView.setVisibility(0);
        }
        TextView textView2 = (TextView) this.vrdkhpbx.getValue();
        if (iIntValue2 <= 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(iIntValue2 <= 99 ? String.valueOf(iIntValue2) : "99+");
            textView2.setVisibility(0);
        }
    }

    public final void rkepsjbu() {
        ((vradygfx.cmnpsoju) mdkepoxu()).ameqpsol.cmnpsoju.setText(R.string.text_chat_notification_msg);
        vradygfx.cmnpsoju cmnpsojuVar = (vradygfx.cmnpsoju) mdkepoxu();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        Iterable iterable = (List) this.vryhnwqf.getValue();
        ArrayList arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((cmnpsoju) it.next()).cmnpsoju);
        }
        cmnpsojuVar.rayksgxt.setAdapter(new rdynqpgu.rayksgxt(supportFragmentManager, arrayList));
        vradygfx.cmnpsoju cmnpsojuVar2 = (vradygfx.cmnpsoju) mdkepoxu();
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(this);
        vmkneqpoVar.setAdjustMode(true);
        vmkneqpoVar.setAdapter(new vmkneqpo());
        vmkneqpoVar.onPageSelected(((vradygfx.cmnpsoju) mdkepoxu()).rayksgxt.getCurrentItem());
        cmnpsojuVar2.cmnpsoju.setNavigator(vmkneqpoVar);
        ((vradygfx.cmnpsoju) mdkepoxu()).rayksgxt.cmnpsoju(new vykhwqgb.ameqpsol(((vradygfx.cmnpsoju) mdkepoxu()).cmnpsoju));
        ((vradygfx.cmnpsoju) mdkepoxu()).ameqpsol.ivramyku.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 13));
        ((NotificationPresent) rcdeqgof()).ameqpsol();
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        LinearLayout linearLayoutInflate = getLayoutInflater().inflate(R.layout.chat_activity_notification, (ViewGroup) null, false);
        int i = R.id.magic_indicator;
        MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.magic_indicator, linearLayoutInflate);
        if (magicIndicatorIcdkqoxt != null) {
            i = R.id.tb;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tb, linearLayoutInflate);
            if (viewIcdkqoxt != null) {
                akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt);
                ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, linearLayoutInflate);
                if (viewPagerIcdkqoxt != null) {
                    return new vradygfx.cmnpsoju(linearLayoutInflate, magicIndicatorIcdkqoxt, cmnpsojuVarVmkneqpo, viewPagerIcdkqoxt);
                }
                i = R.id.viewpager;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }
}