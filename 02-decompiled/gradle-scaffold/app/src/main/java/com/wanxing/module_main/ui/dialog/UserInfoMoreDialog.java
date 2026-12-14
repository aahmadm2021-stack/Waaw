package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.utils.StringExtKt;
import com.net.retrofit.http.RetrofitManager2;
import iamdkhob.ivhgbltu;
import kotlin.jvm.internal.cdhnwfbx;
import vadyqpsf.myweqsfj;

public final class UserInfoMoreDialog extends com.example.common.basemvp.dialog.ivramyku<myweqsfj> {
    public static final /* synthetic */ int irdyhqob = 0;
    public final ivhgbltu ikhwpfjl;
    public final vmkneqpo vrmdykex;

    public interface vmkneqpo {
        void vmkneqpo();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoMoreDialog(Context context, ivhgbltu userBean, vmkneqpo blackStateListener) {
        super(context);
        cdhnwfbx.adhwqgfj(context, "context");
        cdhnwfbx.adhwqgfj(userBean, "userBean");
        cdhnwfbx.adhwqgfj(blackStateListener, "blackStateListener");
        this.ikhwpfjl = userBean;
        this.vrmdykex = blackStateListener;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        cmnpsoju();
        myweqsfj myweqsfjVar = (myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this).adhwqgfj;
        final int i = 1;
        myweqsfjVar.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.vryhnwqf
            public final /* synthetic */ UserInfoMoreDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                final UserInfoMoreDialog this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = UserInfoMoreDialog.irdyhqob;
                        ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(false);
                        ivhgbltu ivhgbltuVar = this$0.ikhwpfjl;
                        if (!ivhgbltuVar.ivramyku()) {
                            rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().ikhnpslt(String.valueOf(ivhgbltuVar.ameqpsol().getId())), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<Object>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$3
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<Object> cmnpsojuVar) {
                                    int i3 = UserInfoMoreDialog.irdyhqob;
                                    UserInfoMoreDialog userInfoMoreDialog = this$0;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setEnabled(true);
                                    userInfoMoreDialog.vrmdykex.vmkneqpo();
                                    ivhgbltu ivhgbltuVar2 = userInfoMoreDialog.ikhwpfjl;
                                    ivhgbltuVar2.ikhwpfjl(true);
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setText(ivhgbltuVar2.ivramyku() ? StringExtKt.rayksgxt(R.string.text_remove_to_black_list) : StringExtKt.rayksgxt(R.string.text_add_to_black_list_success));
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_add_to_black_list_success));
                                    userInfoMoreDialog.dismiss();
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$4
                                {
                                    super(2);
                                }

                                @Override // irckwqgf.cdhnwfbx
                                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                                    ((Number) num).intValue();
                                    String msg = str;
                                    cdhnwfbx.adhwqgfj(msg, "msg");
                                    int i3 = UserInfoMoreDialog.irdyhqob;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(true);
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, (irckwqgf.vmkneqpo) null, false, 28), ((com.example.common.basemvp.dialog.ivramyku) this$0).ivramyku);
                        } else {
                            rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iacmhnbl(String.valueOf(ivhgbltuVar.ameqpsol().getId())), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<Object>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$1
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<Object> cmnpsojuVar) {
                                    int i3 = UserInfoMoreDialog.irdyhqob;
                                    UserInfoMoreDialog userInfoMoreDialog = this$0;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setEnabled(true);
                                    userInfoMoreDialog.vrmdykex.vmkneqpo();
                                    ivhgbltu ivhgbltuVar2 = userInfoMoreDialog.ikhwpfjl;
                                    ivhgbltuVar2.ikhwpfjl(false);
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setText(ivhgbltuVar2.ivramyku() ? StringExtKt.rayksgxt(R.string.text_remove_to_black_list) : StringExtKt.rayksgxt(R.string.text_add_to_black_list));
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_remove_to_black_list_success));
                                    userInfoMoreDialog.dismiss();
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$2
                                {
                                    super(2);
                                }

                                @Override // irckwqgf.cdhnwfbx
                                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                                    ((Number) num).intValue();
                                    String msg = str;
                                    cdhnwfbx.adhwqgfj(msg, "msg");
                                    int i3 = UserInfoMoreDialog.irdyhqob;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(true);
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, (irckwqgf.vmkneqpo) null, false, 28), ((com.example.common.basemvp.dialog.ivramyku) this$0).ivramyku);
                        }
                        break;
                    case 1:
                        int i3 = UserInfoMoreDialog.irdyhqob;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dismiss();
                        break;
                    default:
                        int i4 = UserInfoMoreDialog.irdyhqob;
                        cmpsfbxt.vrmdykex.ivramyku("/module_chat/activity/chatReport").withString("pageTitle", StringExtKt.rayksgxt(R.string.text_chat_report_page_title)).withSerializable("userId", this$0.ikhwpfjl.ameqpsol().getId()).navigation();
                        this$0.dismiss();
                        break;
                }
            }
        });
        final int i2 = 2;
        myweqsfjVar.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.vryhnwqf
            public final /* synthetic */ UserInfoMoreDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                final UserInfoMoreDialog this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = UserInfoMoreDialog.irdyhqob;
                        ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(false);
                        ivhgbltu ivhgbltuVar = this$0.ikhwpfjl;
                        if (!ivhgbltuVar.ivramyku()) {
                            rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().ikhnpslt(String.valueOf(ivhgbltuVar.ameqpsol().getId())), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<Object>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$3
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<Object> cmnpsojuVar) {
                                    int i4 = UserInfoMoreDialog.irdyhqob;
                                    UserInfoMoreDialog userInfoMoreDialog = this$0;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setEnabled(true);
                                    userInfoMoreDialog.vrmdykex.vmkneqpo();
                                    ivhgbltu ivhgbltuVar2 = userInfoMoreDialog.ikhwpfjl;
                                    ivhgbltuVar2.ikhwpfjl(true);
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setText(ivhgbltuVar2.ivramyku() ? StringExtKt.rayksgxt(R.string.text_remove_to_black_list) : StringExtKt.rayksgxt(R.string.text_add_to_black_list_success));
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_add_to_black_list_success));
                                    userInfoMoreDialog.dismiss();
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$4
                                {
                                    super(2);
                                }

                                @Override // irckwqgf.cdhnwfbx
                                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                                    ((Number) num).intValue();
                                    String msg = str;
                                    cdhnwfbx.adhwqgfj(msg, "msg");
                                    int i4 = UserInfoMoreDialog.irdyhqob;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(true);
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, (irckwqgf.vmkneqpo) null, false, 28), ((com.example.common.basemvp.dialog.ivramyku) this$0).ivramyku);
                        } else {
                            rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iacmhnbl(String.valueOf(ivhgbltuVar.ameqpsol().getId())), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<Object>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$1
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<Object> cmnpsojuVar) {
                                    int i4 = UserInfoMoreDialog.irdyhqob;
                                    UserInfoMoreDialog userInfoMoreDialog = this$0;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setEnabled(true);
                                    userInfoMoreDialog.vrmdykex.vmkneqpo();
                                    ivhgbltu ivhgbltuVar2 = userInfoMoreDialog.ikhwpfjl;
                                    ivhgbltuVar2.ikhwpfjl(false);
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setText(ivhgbltuVar2.ivramyku() ? StringExtKt.rayksgxt(R.string.text_remove_to_black_list) : StringExtKt.rayksgxt(R.string.text_add_to_black_list));
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_remove_to_black_list_success));
                                    userInfoMoreDialog.dismiss();
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$2
                                {
                                    super(2);
                                }

                                @Override // irckwqgf.cdhnwfbx
                                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                                    ((Number) num).intValue();
                                    String msg = str;
                                    cdhnwfbx.adhwqgfj(msg, "msg");
                                    int i4 = UserInfoMoreDialog.irdyhqob;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(true);
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, (irckwqgf.vmkneqpo) null, false, 28), ((com.example.common.basemvp.dialog.ivramyku) this$0).ivramyku);
                        }
                        break;
                    case 1:
                        int i4 = UserInfoMoreDialog.irdyhqob;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dismiss();
                        break;
                    default:
                        int i5 = UserInfoMoreDialog.irdyhqob;
                        cmpsfbxt.vrmdykex.ivramyku("/module_chat/activity/chatReport").withString("pageTitle", StringExtKt.rayksgxt(R.string.text_chat_report_page_title)).withSerializable("userId", this$0.ikhwpfjl.ameqpsol().getId()).navigation();
                        this$0.dismiss();
                        break;
                }
            }
        });
        myweqsfjVar.cmnpsoju.setText(this.ikhwpfjl.ivramyku() ? StringExtKt.rayksgxt(R.string.text_remove_to_black_list) : StringExtKt.rayksgxt(R.string.text_add_to_black_list));
        final int i3 = 0;
        myweqsfjVar.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.vryhnwqf
            public final /* synthetic */ UserInfoMoreDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                final UserInfoMoreDialog this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = UserInfoMoreDialog.irdyhqob;
                        ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(false);
                        ivhgbltu ivhgbltuVar = this$0.ikhwpfjl;
                        if (!ivhgbltuVar.ivramyku()) {
                            rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().ikhnpslt(String.valueOf(ivhgbltuVar.ameqpsol().getId())), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<Object>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$3
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<Object> cmnpsojuVar) {
                                    int i5 = UserInfoMoreDialog.irdyhqob;
                                    UserInfoMoreDialog userInfoMoreDialog = this$0;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setEnabled(true);
                                    userInfoMoreDialog.vrmdykex.vmkneqpo();
                                    ivhgbltu ivhgbltuVar2 = userInfoMoreDialog.ikhwpfjl;
                                    ivhgbltuVar2.ikhwpfjl(true);
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setText(ivhgbltuVar2.ivramyku() ? StringExtKt.rayksgxt(R.string.text_remove_to_black_list) : StringExtKt.rayksgxt(R.string.text_add_to_black_list_success));
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_add_to_black_list_success));
                                    userInfoMoreDialog.dismiss();
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$4
                                {
                                    super(2);
                                }

                                @Override // irckwqgf.cdhnwfbx
                                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                                    ((Number) num).intValue();
                                    String msg = str;
                                    cdhnwfbx.adhwqgfj(msg, "msg");
                                    int i5 = UserInfoMoreDialog.irdyhqob;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(true);
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, (irckwqgf.vmkneqpo) null, false, 28), ((com.example.common.basemvp.dialog.ivramyku) this$0).ivramyku);
                        } else {
                            rayknepf.vmkneqpo.vrdkhpbx(rayknepf.vmkneqpo.iramdesf(RetrofitManager2.vmkneqpo().iacmhnbl(String.valueOf(ivhgbltuVar.ameqpsol().getId())), new irckwqgf.rmykpgbt<iamdkhob.cmnpsoju<Object>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$1
                                {
                                    super(1);
                                }

                                @Override // irckwqgf.rmykpgbt
                                public final kotlin.cdhnwfbx invoke(iamdkhob.cmnpsoju<Object> cmnpsojuVar) {
                                    int i5 = UserInfoMoreDialog.irdyhqob;
                                    UserInfoMoreDialog userInfoMoreDialog = this$0;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setEnabled(true);
                                    userInfoMoreDialog.vrmdykex.vmkneqpo();
                                    ivhgbltu ivhgbltuVar2 = userInfoMoreDialog.ikhwpfjl;
                                    ivhgbltuVar2.ikhwpfjl(false);
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) userInfoMoreDialog).adhwqgfj).cmnpsoju.setText(ivhgbltuVar2.ivramyku() ? StringExtKt.rayksgxt(R.string.text_remove_to_black_list) : StringExtKt.rayksgxt(R.string.text_add_to_black_list));
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.text_remove_to_black_list_success));
                                    userInfoMoreDialog.dismiss();
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, new irckwqgf.cdhnwfbx<Integer, String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.UserInfoMoreDialog$onCreate$3$2
                                {
                                    super(2);
                                }

                                @Override // irckwqgf.cdhnwfbx
                                public final kotlin.cdhnwfbx invoke(Integer num, String str) {
                                    ((Number) num).intValue();
                                    String msg = str;
                                    cdhnwfbx.adhwqgfj(msg, "msg");
                                    int i5 = UserInfoMoreDialog.irdyhqob;
                                    ((myweqsfj) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj).cmnpsoju.setEnabled(true);
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(msg);
                                    return kotlin.cdhnwfbx.vmkneqpo;
                                }
                            }, (irckwqgf.vmkneqpo) null, false, 28), ((com.example.common.basemvp.dialog.ivramyku) this$0).ivramyku);
                        }
                        break;
                    case 1:
                        int i5 = UserInfoMoreDialog.irdyhqob;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dismiss();
                        break;
                    default:
                        int i6 = UserInfoMoreDialog.irdyhqob;
                        cmpsfbxt.vrmdykex.ivramyku("/module_chat/activity/chatReport").withString("pageTitle", StringExtKt.rayksgxt(R.string.text_chat_report_page_title)).withSerializable("userId", this$0.ikhwpfjl.ameqpsol().getId()).navigation();
                        this$0.dismiss();
                        break;
                }
            }
        });
    }

    public final icdyhqxu.vmkneqpo vmkneqpo(LayoutInflater layoutInflater) throws NullPointerException {
        cdhnwfbx.ameqpsol(layoutInflater);
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_dialog_user_info_more, (ViewGroup) null, false);
        int i = R.id.tvAddBlack;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvAddBlack, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.tvCancel;
            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvCancel, constraintLayoutInflate);
            if (textViewIcdkqoxt2 != null) {
                i = R.id.tvReport;
                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvReport, constraintLayoutInflate);
                if (textViewIcdkqoxt3 != null) {
                    return new myweqsfj(constraintLayoutInflate, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}