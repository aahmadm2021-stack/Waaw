package com.wanxing.module_main.ui.activity;

import android.app.Activity;
import android.os.Bundle;
import com.example.common.utils.log.L;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.NimIntent;
import com.netease.nimlib.sdk.auth.AuthService;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import java.util.ArrayList;

public final class IMPushActivity extends Activity {
    public final void onCreate(Bundle bundle) {
        IMMessage iMMessage;
        super.onCreate(bundle);
        String strAmeqpsol = mdhnqpfx.ameqpsol.ameqpsol("login_user_token", (String) null);
        if (strAmeqpsol == null || kotlin.text.rachnptu.rmykpgbt(strAmeqpsol)) {
            L.cmnpsoju("消息点击的结果=$+++++++", new Object[0]);
            ((AuthService) NIMClient.getService(AuthService.class)).logout();
        } else if (getIntent().hasExtra(NimIntent.EXTRA_NOTIFY_CONTENT)) {
            com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
            if (com.example.common.utils.vmkneqpo.cmnpsoju.isEmpty()) {
                cmpsfbxt.vrmdykex.ihpsofjb("/module_login/activity/main");
            }
            ArrayList serializableExtra = getIntent().getSerializableExtra(NimIntent.EXTRA_NOTIFY_CONTENT);
            ArrayList arrayList = serializableExtra instanceof ArrayList ? serializableExtra : null;
            if (arrayList != null && (iMMessage = (IMMessage) kotlin.collections.neqsfblt.rmkwqpsb(arrayList)) != null) {
                cmpsfbxt.vrmdykex.ivramyku("/module_chat/activity/chatp2p").withString("chat_account", iMMessage.getFromAccount()).navigation();
            }
            L.cmnpsoju("消息点击的结果=" + arrayList, new Object[0]);
        } else if (getIntent().hasExtra(NimIntent.EXTRA_NOTIFY_SESSION_CONTENT)) {
            L.cmnpsoju(acdywgoj.rayksgxt.rmykpgbt("消息点击的结果=", getIntent().getStringExtra(NimIntent.EXTRA_NOTIFY_SESSION_CONTENT)), new Object[0]);
        } else {
            L.cmnpsoju("消息点击的结果=$-----", new Object[0]);
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_login/activity/main").navigation();
        }
        finish();
    }
}