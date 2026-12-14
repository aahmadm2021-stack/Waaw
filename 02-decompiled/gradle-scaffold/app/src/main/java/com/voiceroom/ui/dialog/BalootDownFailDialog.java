package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.bean.SeatsType;

public final class BalootDownFailDialog extends BaseDialogFragment<rykwsojt.cmnpsoju> {
    public final vmkneqpo ivramyku;
    public final String rayksgxt;

    public interface vmkneqpo {
        void vmkneqpo();
    }

    public BalootDownFailDialog(String gameType, vmkneqpo downloadAgain) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(gameType, "gameType");
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(downloadAgain, "downloadAgain");
        this.rayksgxt = gameType;
        this.ivramyku = downloadAgain;
    }

    public final void bindData() {
        int i;
        final int i2 = 0;
        ((rykwsojt.cmnpsoju) ((BaseDialogFragment) this).mBinding).ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.rayksgxt
            public final /* synthetic */ BalootDownFailDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        BalootDownFailDialog balootDownFailDialog = this.ivramyku;
                        balootDownFailDialog.dismissAllowingStateLoss();
                        balootDownFailDialog.ivramyku.vmkneqpo();
                        break;
                }
            }
        });
        final int i3 = 1;
        ((rykwsojt.cmnpsoju) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.rayksgxt
            public final /* synthetic */ BalootDownFailDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    default:
                        BalootDownFailDialog balootDownFailDialog = this.ivramyku;
                        balootDownFailDialog.dismissAllowingStateLoss();
                        balootDownFailDialog.ivramyku.vmkneqpo();
                        break;
                }
            }
        });
        ImageView imageView = ((rykwsojt.cmnpsoju) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        String str = SeatsType.BALOOT_GAME.rayksgxt;
        String str2 = this.rayksgxt;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, str)) {
            i = R.mipmap.icon_baloot_down_fail_top;
        } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, SeatsType.UNO_BAISHUN.rayksgxt)) {
            i = R.mipmap.icon_uno_down_fail_top;
        } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, SeatsType.LUDO_BAISHUN.rayksgxt)) {
            i = R.mipmap.icon_ludo_down_fail_top;
        } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, SeatsType.DOMINO_BAISHUN.rayksgxt)) {
            i = R.mipmap.icon_domino_down_fail_top;
        } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, SeatsType.CARROM_SUD.rayksgxt)) {
            i = R.mipmap.icon_sud_carrom_down_fail_top;
        } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, SeatsType.JACKAROO_SUD.rayksgxt)) {
            i = R.mipmap.icon_sud_jackaroo_down_fail_top;
        } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, SeatsType.MONSTERMATCH_SUD.rayksgxt)) {
            i = R.mipmap.icon_sud_monsters_down_fail_top;
        } else {
            i = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str2, SeatsType.LUDO_SUD.rayksgxt) ? R.mipmap.icon_sud_ludo_down_fail_top : 0;
        }
        com.example.common.utils.myweqsfj.ikhwpfjl(imageView, Integer.valueOf(i));
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_baloot_down_fail, viewGroup, false);
        int i = R.id.iv_baloot_top;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_baloot_top, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.tv_baloot_cancel;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_baloot_cancel, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.tv_baloot_commit;
                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_baloot_commit, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.tv_baloot_fail_msg;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_baloot_fail_msg, constraintLayoutInflate) != null) {
                        i = R.id.tv_baloot_fail_title;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_baloot_fail_title, constraintLayoutInflate) != null) {
                            i = R.id.view_baloot_fail;
                            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_baloot_fail, constraintLayoutInflate);
                            if (viewIcdkqoxt != null) {
                                return new rykwsojt.cmnpsoju(constraintLayoutInflate, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.vmkneqpo(295.0f), getScreenHeightProportion());
    }
}