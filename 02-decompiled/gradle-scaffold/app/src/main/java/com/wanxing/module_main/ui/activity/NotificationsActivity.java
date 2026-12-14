package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.widget.SwitchButton;
import com.example.module_net.response.UserBean;
import com.netease.nimlib.sdk.NIMClient;
import com.wanxing.module_main.present.NotificationsPresent;

public final class NotificationsActivity extends BaseUIActivity<NotificationsPresent, radynpso.irdyhqob> implements irmdqstu.rmykpgbt, SwitchButton.rayksgxt {
    public static final /* synthetic */ int vrdkhpbx = 0;
    public iamdkhob.rachnptu ihpsofjb;

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new NotificationsPresent(this);
    }

    @Override // irmdqstu.rmykpgbt
    public final void hnqsgjbt(SwitchButton switchButton, boolean z) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(switchButton, "switchButton");
        switchButton.setChecked(z);
        int id = switchButton.getId();
        if (id == R.id.sbNotificationLike) {
            iamdkhob.rachnptu rachnptuVar = this.ihpsofjb;
            if (rachnptuVar == null) {
                return;
            }
            rachnptuVar.adhwqgfj(z);
            return;
        }
        if (id == R.id.sbNotificationNewFollowers) {
            iamdkhob.rachnptu rachnptuVar2 = this.ihpsofjb;
            if (rachnptuVar2 == null) {
                return;
            }
            rachnptuVar2.vrmdykex(z);
            return;
        }
        if (id == R.id.sbNotificationFromAmar) {
            iamdkhob.rachnptu rachnptuVar3 = this.ihpsofjb;
            if (rachnptuVar3 == null) {
                return;
            }
            rachnptuVar3.ikhwpfjl(z);
            return;
        }
        if (id == R.id.sbNotificationPrivateMessage) {
            iamdkhob.rachnptu rachnptuVar4 = this.ihpsofjb;
            if (rachnptuVar4 != null) {
                rachnptuVar4.ivramyku(z);
            }
            NIMClient.toggleNotification(z);
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            String strRmykpgbt = acdywgoj.rayksgxt.rmykpgbt("NOTICE_SETTING", userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null);
            SharedPreferences.Editor editorEdit = mdhnqpfx.ameqpsol.vmkneqpo.getSharedPreferences("amar_sp", 0).edit();
            editorEdit.putBoolean(strRmykpgbt, z);
            editorEdit.commit();
            com.example.common.utils.rcmdsgjl.cmnpsoju = z;
        }
    }

    @Override // irmdqstu.rmykpgbt
    public final void keqpflxu(iamdkhob.rachnptu rachnptuVar) {
        this.ihpsofjb = rachnptuVar;
        radynpso.irdyhqob irdyhqobVar = (radynpso.irdyhqob) mdkepoxu();
        iamdkhob.rachnptu rachnptuVar2 = this.ihpsofjb;
        irdyhqobVar.rayksgxt.setChecked(rachnptuVar2 != null ? rachnptuVar2.cmnpsoju() : false);
        radynpso.irdyhqob irdyhqobVar2 = (radynpso.irdyhqob) mdkepoxu();
        iamdkhob.rachnptu rachnptuVar3 = this.ihpsofjb;
        irdyhqobVar2.ivramyku.setChecked(rachnptuVar3 != null ? rachnptuVar3.rayksgxt() : false);
        radynpso.irdyhqob irdyhqobVar3 = (radynpso.irdyhqob) mdkepoxu();
        iamdkhob.rachnptu rachnptuVar4 = this.ihpsofjb;
        irdyhqobVar3.ameqpsol.setChecked(rachnptuVar4 != null ? rachnptuVar4.ameqpsol() : false);
        radynpso.irdyhqob irdyhqobVar4 = (radynpso.irdyhqob) mdkepoxu();
        iamdkhob.rachnptu rachnptuVar5 = this.ihpsofjb;
        irdyhqobVar4.adhwqgfj.setChecked(rachnptuVar5 != null ? rachnptuVar5.vmkneqpo() : false);
    }

    public final void neqsfblt(SwitchButton view, boolean z) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
        if (this.ihpsofjb != null) {
            int id = view.getId();
            if (id == R.id.sbNotificationLike) {
                ((NotificationsPresent) rcdeqgof()).ameqpsol("notifPostLike", view, z);
                return;
            }
            if (id == R.id.sbNotificationNewFollowers) {
                ((NotificationsPresent) rcdeqgof()).ameqpsol("notifUserFollow", view, z);
            } else if (id == R.id.sbNotificationFromAmar) {
                ((NotificationsPresent) rcdeqgof()).ameqpsol("notifSystemMessage", view, z);
            } else if (id == R.id.sbNotificationPrivateMessage) {
                ((NotificationsPresent) rcdeqgof()).ameqpsol("notifImMessage", view, z);
            }
        }
    }

    public final void rkepsjbu() {
        vrahqpbl(true);
        ((radynpso.irdyhqob) mdkepoxu()).cmnpsoju.ivramyku.setText(getResources().getString(R.string.text_notification));
        ((radynpso.irdyhqob) mdkepoxu()).cmnpsoju.ikhwpfjl.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 14));
        ((radynpso.irdyhqob) mdkepoxu()).cmnpsoju.vrmdykex.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.irdyhqob) mdkepoxu()).cmnpsoju.ameqpsol.setImageResource(R.mipmap.icon_back_black);
        ((radynpso.irdyhqob) mdkepoxu()).cmnpsoju.adhwqgfj.setBackgroundColor(getResources().getColor(R.color.color_white));
        ((radynpso.irdyhqob) mdkepoxu()).cmnpsoju.ivramyku.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        ((NotificationsPresent) rcdeqgof()).rayksgxt();
        ((radynpso.irdyhqob) mdkepoxu()).rayksgxt.setOnCheckedChangeListener(this);
        ((radynpso.irdyhqob) mdkepoxu()).ivramyku.setOnCheckedChangeListener(this);
        ((radynpso.irdyhqob) mdkepoxu()).ameqpsol.setOnCheckedChangeListener(this);
        ((radynpso.irdyhqob) mdkepoxu()).adhwqgfj.setOnCheckedChangeListener(this);
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_mine_activity_notifications, (ViewGroup) null, false);
        int i = R.id.includedNotificationTitle;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includedNotificationTitle, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            akeqsjxt.ivramyku ivramykuVarVmkneqpo = akeqsjxt.ivramyku.vmkneqpo(viewIcdkqoxt);
            i = R.id.sbNotificationFromAmar;
            SwitchButton switchButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbNotificationFromAmar, constraintLayoutInflate);
            if (switchButtonIcdkqoxt != null) {
                i = R.id.sbNotificationLike;
                SwitchButton switchButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbNotificationLike, constraintLayoutInflate);
                if (switchButtonIcdkqoxt2 != null) {
                    i = R.id.sbNotificationNewFollowers;
                    SwitchButton switchButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbNotificationNewFollowers, constraintLayoutInflate);
                    if (switchButtonIcdkqoxt3 != null) {
                        i = R.id.sbNotificationPrivateMessage;
                        SwitchButton switchButtonIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbNotificationPrivateMessage, constraintLayoutInflate);
                        if (switchButtonIcdkqoxt4 != null) {
                            i = R.id.tvNotificationFromAmar;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvNotificationFromAmar, constraintLayoutInflate) != null) {
                                i = R.id.tvNotificationLike;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvNotificationLike, constraintLayoutInflate) != null) {
                                    i = R.id.tvNotificationNewFollowers;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvNotificationNewFollowers, constraintLayoutInflate) != null) {
                                        i = R.id.tvNotificationPrivateMessage;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvNotificationPrivateMessage, constraintLayoutInflate) != null) {
                                            i = R.id.v_bg;
                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_bg, constraintLayoutInflate);
                                            if (viewIcdkqoxt2 != null) {
                                                return new radynpso.irdyhqob(constraintLayoutInflate, ivramykuVarVmkneqpo, switchButtonIcdkqoxt, switchButtonIcdkqoxt2, switchButtonIcdkqoxt3, switchButtonIcdkqoxt4, viewIcdkqoxt2);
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