package com.wanxing.module_main.ui.activity;

import android.R;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.vmnepjlt;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.wanxing.module_main.ui.fragment.ChatNotificationListFragment;
import java.util.WeakHashMap;

public final class ChatNotificationActivity extends BaseUIActivity<com.wanxing.module_main.present.rayksgxt, vradygfx.vmkneqpo> implements irmdqstu.adhwqgfj {
    public static final /* synthetic */ int vryhnwqf = 0;
    public ChatNotificationListFragment ihpsofjb;
    public final String vrdkhpbx = "tabType";

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new com.wanxing.module_main.present.rayksgxt(this);
    }

    public final void rkepsjbu() {
        String string;
        Intent intent = getIntent();
        String str = this.vrdkhpbx;
        if (!intent.hasExtra(str)) {
            finish();
            return;
        }
        vrahqpbl(true);
        FrameLayout frameLayoutFindViewById = findViewById(R.id.content);
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(frameLayoutFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        View childAt = frameLayoutFindViewById.getChildAt(0);
        if (childAt != null) {
            cmpsfbxt.vrmdykex vrmdykexVar = new cmpsfbxt.vrmdykex(6);
            WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
            vmnepjlt.vrmdykex.icdkqoxt(childAt, vrmdykexVar);
        }
        int intExtra = getIntent().getIntExtra(str, -1);
        ChatNotificationListFragment.ihpsofjb.getClass();
        this.ihpsofjb = ChatNotificationListFragment.vmkneqpo.vmkneqpo(intExtra);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = acdywgoj.rayksgxt.ivramyku(supportFragmentManager, supportFragmentManager);
        ChatNotificationListFragment chatNotificationListFragment = this.ihpsofjb;
        if (chatNotificationListFragment == null) {
            kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("fragment");
            throw null;
        }
        vmkneqpoVarIvramyku.ikhwpfjl(R.id.fl_list, chatNotificationListFragment, (String) null);
        vmkneqpoVarIvramyku.rmykpgbt(false);
        TextView textView = ((vradygfx.vmkneqpo) mdkepoxu()).cmnpsoju.rayksgxt;
        if (intExtra == 1) {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_notification_interaction);
        } else if (intExtra != 3) {
            string = "";
        } else {
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_notification_notice);
        }
        textView.setText(string);
        ((vradygfx.vmkneqpo) mdkepoxu()).cmnpsoju.ameqpsol.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 12));
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        LinearLayout linearLayoutInflate = getLayoutInflater().inflate(R.layout.chat_activity_notification1, (ViewGroup) null, false);
        int i = R.id.fl_list;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_list, linearLayoutInflate) != null) {
            i = R.id.tb;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tb, linearLayoutInflate);
            if (viewIcdkqoxt != null) {
                return new vradygfx.vmkneqpo(linearLayoutInflate, akeqsjxt.ameqpsol.vmkneqpo(viewIcdkqoxt));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }
}