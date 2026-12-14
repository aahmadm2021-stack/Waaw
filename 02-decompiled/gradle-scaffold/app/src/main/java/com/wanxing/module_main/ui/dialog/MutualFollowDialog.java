package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import java.util.Locale;
import kotlin.cdhnwfbx;
import vradygfx.rachnptu;

public final class MutualFollowDialog extends BaseDialogFragment<rachnptu> {
    public final void bindData() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("myAvatar") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("otherAvatar") : null;
        Bundle arguments3 = getArguments();
        final String string3 = arguments3 != null ? arguments3.getString("otherUserId") : null;
        Bundle arguments4 = getArguments();
        String string4 = arguments4 != null ? arguments4.getString("otherUserName") : null;
        float f = 63;
        myweqsfj.ihpsofjb(((rachnptu) ((BaseDialogFragment) this).mBinding).cmnpsoju, string, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        myweqsfj.ihpsofjb(((rachnptu) ((BaseDialogFragment) this).mBinding).ameqpsol, string2, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        TextView textView = ((rachnptu) ((BaseDialogFragment) this).mBinding).adhwqgfj;
        int i = mdhnqpfx.ivramyku.vmkneqpo;
        textView.setText(String.format(Locale.CHINA, StringExtKt.rayksgxt(R.string.text_be_friend_tips), new Object[]{string4}));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rachnptu) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MutualFollowDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                MutualFollowDialog.this.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rachnptu) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.wanxing.module_main.ui.dialog.MutualFollowDialog.bindData.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                String strRmdnweqx;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                String str = string3;
                if (str != null && (strRmdnweqx = StringExtKt.rmdnweqx(str)) != null) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/activity/chatp2p").withString("chat_account", strRmdnweqx).withBoolean("isNewFriend", true).navigation();
                }
                this.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final float getScreenWidthProportion() {
        return 0.8f;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_mutual_follow, viewGroup, false);
        int i = R.id.fl_avatar;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_avatar, constraintLayoutInflate) != null) {
            i = R.id.iv_avatar_me;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_me, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_avatar_other;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_other, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.iv_close;
                    ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close, constraintLayoutInflate);
                    if (imageViewIcdkqoxt3 != null) {
                        i = R.id.tv_say_hi;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_say_hi, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_tips;
                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_tips, constraintLayoutInflate);
                            if (textViewIcdkqoxt2 != null) {
                                return new rachnptu(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, textViewIcdkqoxt, textViewIcdkqoxt2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }
}