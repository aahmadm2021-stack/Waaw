package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alibaba.android.arouter.facade.Postcard;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.utils.iramdesf;
import com.example.common.utils.log.L;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SwitchButton;
import com.example.module_net.response.UserBean;
import com.netease.nimlib.sdk.NIMClient;
import com.netease.nimlib.sdk.msg.MsgService;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.wanxing.module_main.present.ChatUserSettingPresenter;
import java.io.Serializable;
import java.util.Arrays;

public final class ChatUserSettingActivity extends BaseUIActivity<ChatUserSettingPresenter, vradygfx.vryhnwqf> implements irmdqstu.vrmdykex {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public String ihpsofjb = "";

    @Override // irmdqstu.vrmdykex
    public final void adhwqgfj(iamdkhob.ivhgbltu ivhgbltuVar) {
        UserBean userBeanAmeqpsol;
        UserBean userBeanAmeqpsol2;
        UserBean userBeanAmeqpsol3;
        UserBean userBeanAmeqpsol4;
        ImageView imageView = ((vradygfx.vryhnwqf) mdkepoxu()).cmnpsoju;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivAvatar");
        String strRmykpgbt = null;
        float f = 57;
        com.example.common.utils.myweqsfj.cmdkheqj(imageView, (ivhgbltuVar == null || (userBeanAmeqpsol4 = ivhgbltuVar.ameqpsol()) == null) ? null : userBeanAmeqpsol4.getAvatar(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ((vradygfx.vryhnwqf) mdkepoxu()).ikhwpfjl.setText((ivhgbltuVar == null || (userBeanAmeqpsol3 = ivhgbltuVar.ameqpsol()) == null) ? null : userBeanAmeqpsol3.rachnptu());
        ((vradygfx.vryhnwqf) mdkepoxu()).irdyhqob.setText("ID：" + ((ivhgbltuVar == null || (userBeanAmeqpsol2 = ivhgbltuVar.ameqpsol()) == null) ? null : userBeanAmeqpsol2.ivramyku()));
        vradygfx.vryhnwqf vryhnwqfVar = (vradygfx.vryhnwqf) mdkepoxu();
        ChatUserSettingPresenter chatUserSettingPresenter = (ChatUserSettingPresenter) rcdeqgof();
        MsgService msgService = (MsgService) NIMClient.getService(MsgService.class);
        iamdkhob.ivhgbltu ivhgbltuVar2 = chatUserSettingPresenter.adhwqgfj;
        if (ivhgbltuVar2 != null && (userBeanAmeqpsol = ivhgbltuVar2.ameqpsol()) != null) {
            strRmykpgbt = userBeanAmeqpsol.rmykpgbt();
        }
        vryhnwqfVar.ameqpsol.setChecked(msgService.isStickTopSession(strRmykpgbt, SessionTypeEnum.P2P));
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new ChatUserSettingPresenter(this);
    }

    @Override // irmdqstu.vrmdykex
    public final void ivmyhnfx(boolean z) {
        if (z) {
            ((vradygfx.vryhnwqf) mdkepoxu()).ivramyku.setText(R.string.text_chat_unblock);
        } else {
            ((vradygfx.vryhnwqf) mdkepoxu()).ivramyku.setText(R.string.text_chat_block_user);
        }
    }

    public final void rkepsjbu() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        vrahqpbl(true);
        ((vradygfx.vryhnwqf) mdkepoxu()).rayksgxt.rayksgxt.setText(R.string.text_settings);
        final int i = 0;
        ((vradygfx.vryhnwqf) mdkepoxu()).rayksgxt.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ivramyku
            public final /* synthetic */ ChatUserSettingActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                Serializable serializableRachnptu;
                UserBean userBeanAmeqpsol2;
                Serializable id;
                Serializable serializable = "";
                ChatUserSettingActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i3 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                        ChatUserSettingPresenter chatUserSettingPresenter = (ChatUserSettingPresenter) this$0.rcdeqgof();
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        String string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_clear_someone_history);
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "BaseApplication.getConte…at_clear_someone_history)");
                        iamdkhob.ivhgbltu ivhgbltuVar = chatUserSettingPresenter.adhwqgfj;
                        if (ivhgbltuVar != null && (userBeanAmeqpsol = ivhgbltuVar.ameqpsol()) != null && (serializableRachnptu = userBeanAmeqpsol.rachnptu()) != null) {
                            serializable = serializableRachnptu;
                        }
                        vrmdykexVar.adhwqgfj(String.format(string, Arrays.copyOf(new Object[]{serializable}, 1)));
                        vrmdykexVar.irdyhqob = new adhwqgfj(this$0);
                        vrmdykexVar.show();
                        break;
                    case 2:
                        int i4 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((ChatUserSettingPresenter) this$0.rcdeqgof()).ikhwpfjl) {
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                            vrmdykexVar2.adhwqgfj(this$0.getString(R.string.text_chat_rules_block_tips));
                            vrmdykexVar2.irdyhqob = new ikhwpfjl(this$0);
                            vrmdykexVar2.show();
                        } else {
                            ((ChatUserSettingPresenter) this$0.rcdeqgof()).ivramyku();
                        }
                        break;
                    default:
                        int i5 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Postcard postcardWithString = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/activity/chatReport").withString("pageTitle", this$0.getString(R.string.text_chat_report_page_title));
                        iamdkhob.ivhgbltu ivhgbltuVar2 = ((ChatUserSettingPresenter) this$0.rcdeqgof()).adhwqgfj;
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol2 = ivhgbltuVar2.ameqpsol()) != null && (id = userBeanAmeqpsol2.getId()) != null) {
                            serializable = id;
                        }
                        postcardWithString.withSerializable("userId", serializable).navigation();
                        break;
                }
            }
        });
        vradygfx.vryhnwqf vryhnwqfVar = (vradygfx.vryhnwqf) mdkepoxu();
        vryhnwqfVar.ameqpsol.setOnCheckedChangeListener(new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 8));
        vradygfx.vryhnwqf vryhnwqfVar2 = (vradygfx.vryhnwqf) mdkepoxu();
        final int i2 = 1;
        vryhnwqfVar2.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ivramyku
            public final /* synthetic */ ChatUserSettingActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                Serializable serializableRachnptu;
                UserBean userBeanAmeqpsol2;
                Serializable id;
                Serializable serializable = "";
                ChatUserSettingActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i4 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                        ChatUserSettingPresenter chatUserSettingPresenter = (ChatUserSettingPresenter) this$0.rcdeqgof();
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        String string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_clear_someone_history);
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "BaseApplication.getConte…at_clear_someone_history)");
                        iamdkhob.ivhgbltu ivhgbltuVar = chatUserSettingPresenter.adhwqgfj;
                        if (ivhgbltuVar != null && (userBeanAmeqpsol = ivhgbltuVar.ameqpsol()) != null && (serializableRachnptu = userBeanAmeqpsol.rachnptu()) != null) {
                            serializable = serializableRachnptu;
                        }
                        vrmdykexVar.adhwqgfj(String.format(string, Arrays.copyOf(new Object[]{serializable}, 1)));
                        vrmdykexVar.irdyhqob = new adhwqgfj(this$0);
                        vrmdykexVar.show();
                        break;
                    case 2:
                        int i5 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((ChatUserSettingPresenter) this$0.rcdeqgof()).ikhwpfjl) {
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                            vrmdykexVar2.adhwqgfj(this$0.getString(R.string.text_chat_rules_block_tips));
                            vrmdykexVar2.irdyhqob = new ikhwpfjl(this$0);
                            vrmdykexVar2.show();
                        } else {
                            ((ChatUserSettingPresenter) this$0.rcdeqgof()).ivramyku();
                        }
                        break;
                    default:
                        int i6 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Postcard postcardWithString = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/activity/chatReport").withString("pageTitle", this$0.getString(R.string.text_chat_report_page_title));
                        iamdkhob.ivhgbltu ivhgbltuVar2 = ((ChatUserSettingPresenter) this$0.rcdeqgof()).adhwqgfj;
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol2 = ivhgbltuVar2.ameqpsol()) != null && (id = userBeanAmeqpsol2.getId()) != null) {
                            serializable = id;
                        }
                        postcardWithString.withSerializable("userId", serializable).navigation();
                        break;
                }
            }
        });
        vradygfx.vryhnwqf vryhnwqfVar3 = (vradygfx.vryhnwqf) mdkepoxu();
        final int i3 = 2;
        vryhnwqfVar3.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ivramyku
            public final /* synthetic */ ChatUserSettingActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                Serializable serializableRachnptu;
                UserBean userBeanAmeqpsol2;
                Serializable id;
                Serializable serializable = "";
                ChatUserSettingActivity this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i5 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                        ChatUserSettingPresenter chatUserSettingPresenter = (ChatUserSettingPresenter) this$0.rcdeqgof();
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        String string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_clear_someone_history);
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "BaseApplication.getConte…at_clear_someone_history)");
                        iamdkhob.ivhgbltu ivhgbltuVar = chatUserSettingPresenter.adhwqgfj;
                        if (ivhgbltuVar != null && (userBeanAmeqpsol = ivhgbltuVar.ameqpsol()) != null && (serializableRachnptu = userBeanAmeqpsol.rachnptu()) != null) {
                            serializable = serializableRachnptu;
                        }
                        vrmdykexVar.adhwqgfj(String.format(string, Arrays.copyOf(new Object[]{serializable}, 1)));
                        vrmdykexVar.irdyhqob = new adhwqgfj(this$0);
                        vrmdykexVar.show();
                        break;
                    case 2:
                        int i6 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((ChatUserSettingPresenter) this$0.rcdeqgof()).ikhwpfjl) {
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                            vrmdykexVar2.adhwqgfj(this$0.getString(R.string.text_chat_rules_block_tips));
                            vrmdykexVar2.irdyhqob = new ikhwpfjl(this$0);
                            vrmdykexVar2.show();
                        } else {
                            ((ChatUserSettingPresenter) this$0.rcdeqgof()).ivramyku();
                        }
                        break;
                    default:
                        int i7 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Postcard postcardWithString = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/activity/chatReport").withString("pageTitle", this$0.getString(R.string.text_chat_report_page_title));
                        iamdkhob.ivhgbltu ivhgbltuVar2 = ((ChatUserSettingPresenter) this$0.rcdeqgof()).adhwqgfj;
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol2 = ivhgbltuVar2.ameqpsol()) != null && (id = userBeanAmeqpsol2.getId()) != null) {
                            serializable = id;
                        }
                        postcardWithString.withSerializable("userId", serializable).navigation();
                        break;
                }
            }
        });
        vradygfx.vryhnwqf vryhnwqfVar4 = (vradygfx.vryhnwqf) mdkepoxu();
        final int i4 = 3;
        vryhnwqfVar4.vrmdykex.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ivramyku
            public final /* synthetic */ ChatUserSettingActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                UserBean userBeanAmeqpsol;
                Serializable serializableRachnptu;
                UserBean userBeanAmeqpsol2;
                Serializable id;
                Serializable serializable = "";
                ChatUserSettingActivity this$0 = this.ivramyku;
                switch (i4) {
                    case 0:
                        int i5 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    case 1:
                        int i6 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                        ChatUserSettingPresenter chatUserSettingPresenter = (ChatUserSettingPresenter) this$0.rcdeqgof();
                        adkhejbu.vmkneqpo.rayksgxt.getClass();
                        String string = adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getString(R.string.text_chat_clear_someone_history);
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "BaseApplication.getConte…at_clear_someone_history)");
                        iamdkhob.ivhgbltu ivhgbltuVar = chatUserSettingPresenter.adhwqgfj;
                        if (ivhgbltuVar != null && (userBeanAmeqpsol = ivhgbltuVar.ameqpsol()) != null && (serializableRachnptu = userBeanAmeqpsol.rachnptu()) != null) {
                            serializable = serializableRachnptu;
                        }
                        vrmdykexVar.adhwqgfj(String.format(string, Arrays.copyOf(new Object[]{serializable}, 1)));
                        vrmdykexVar.irdyhqob = new adhwqgfj(this$0);
                        vrmdykexVar.show();
                        break;
                    case 2:
                        int i7 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        if (!((ChatUserSettingPresenter) this$0.rcdeqgof()).ikhwpfjl) {
                            com.example.common.basemvp.dialog.vrmdykex vrmdykexVar2 = new com.example.common.basemvp.dialog.vrmdykex(this$0, -1);
                            vrmdykexVar2.adhwqgfj(this$0.getString(R.string.text_chat_rules_block_tips));
                            vrmdykexVar2.irdyhqob = new ikhwpfjl(this$0);
                            vrmdykexVar2.show();
                        } else {
                            ((ChatUserSettingPresenter) this$0.rcdeqgof()).ivramyku();
                        }
                        break;
                    default:
                        int i8 = ChatUserSettingActivity.vrdkhpbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Postcard postcardWithString = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/activity/chatReport").withString("pageTitle", this$0.getString(R.string.text_chat_report_page_title));
                        iamdkhob.ivhgbltu ivhgbltuVar2 = ((ChatUserSettingPresenter) this$0.rcdeqgof()).adhwqgfj;
                        if (ivhgbltuVar2 != null && (userBeanAmeqpsol2 = ivhgbltuVar2.ameqpsol()) != null && (id = userBeanAmeqpsol2.getId()) != null) {
                            serializable = id;
                        }
                        postcardWithString.withSerializable("userId", serializable).navigation();
                        break;
                }
            }
        });
        ChatUserSettingPresenter chatUserSettingPresenter = (ChatUserSettingPresenter) rcdeqgof();
        String str = this.ihpsofjb;
        L.vmkneqpo(chatUserSettingPresenter.rayksgxt, acdywgoj.rayksgxt.rmykpgbt("云信账号：", str));
        if (str == null) {
            str = chatUserSettingPresenter.ivramyku;
        }
        chatUserSettingPresenter.ivramyku = str;
        ((ChatUserSettingPresenter) rcdeqgof()).rayksgxt();
        ((ChatUserSettingPresenter) rcdeqgof()).adhwqgfj();
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.chat_module_activity_user_setting, (ViewGroup) null, false);
        int i = R.id.fl_im_details_top;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_im_details_top, constraintLayoutInflate) != null) {
            i = R.id.iv_avatar;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.sb_sticky;
                SwitchButton switchButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sb_sticky, constraintLayoutInflate);
                if (switchButtonIcdkqoxt != null) {
                    i = R.id.tb;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tb, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        akeqsjxt.ameqpsol ameqpsolVarVmkneqpo = akeqsjxt.ameqpsol.vmkneqpo(viewIcdkqoxt);
                        i = R.id.tv_block;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_block, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_clear_chat_history;
                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_clear_chat_history, constraintLayoutInflate);
                            if (textViewIcdkqoxt2 != null) {
                                i = R.id.tv_nickname;
                                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_nickname, constraintLayoutInflate);
                                if (marqueeTextViewIcdkqoxt != null) {
                                    i = R.id.tv_report;
                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_report, constraintLayoutInflate);
                                    if (textViewIcdkqoxt3 != null) {
                                        i = R.id.tv_user_id;
                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_id, constraintLayoutInflate);
                                        if (textViewIcdkqoxt4 != null) {
                                            i = R.id.v_top_bg;
                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_top_bg, constraintLayoutInflate);
                                            if (viewIcdkqoxt2 != null) {
                                                return new vradygfx.vryhnwqf(constraintLayoutInflate, imageViewIcdkqoxt, switchButtonIcdkqoxt, ameqpsolVarVmkneqpo, textViewIcdkqoxt, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt, textViewIcdkqoxt3, textViewIcdkqoxt4, viewIcdkqoxt2);
                                            }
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