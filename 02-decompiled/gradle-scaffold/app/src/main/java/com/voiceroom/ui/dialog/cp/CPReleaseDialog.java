package com.voiceroom.ui.dialog.cp;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.basemvp.dialog.BaseLoadingDialog;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.net.retrofit.http.RetrofitManager2;
import kotlin.cdhnwfbx;
import kotlin.ivramyku;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import mdhnqpfx.ikhwpfjl;
import rcmqpgjt.akwqpsfx;
import rykwsojt.iamdjlxu;

public final class CPReleaseDialog extends BaseDialogFragment<iamdjlxu> {
    public irckwqgf.vmkneqpo<cdhnwfbx> ivramyku;
    public final rayksgxt rayksgxt = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<BaseLoadingDialog>() { // from class: com.voiceroom.ui.dialog.cp.CPReleaseDialog$loadingDialog$2
        @Override // irckwqgf.vmkneqpo
        public final BaseLoadingDialog invoke() {
            return new BaseLoadingDialog(false, 1, (rmykpgbt) null);
        }
    });

    public final void bindData() {
        final int i = 0;
        ((iamdjlxu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cp.vmkneqpo
            public final /* synthetic */ CPReleaseDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        this.ivramyku.vrahqpbl();
                        break;
                    default:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((iamdjlxu) ((BaseDialogFragment) this).mBinding).ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cp.vmkneqpo
            public final /* synthetic */ CPReleaseDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        this.ivramyku.vrahqpbl();
                        break;
                    default:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                }
            }
        });
        ImageView imageView = ((iamdjlxu) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        Bundle arguments = getArguments();
        float f = 60;
        myweqsfj.cmdkheqj(imageView, arguments != null ? arguments.getString("userAvatar") : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ImageView imageView2 = ((iamdjlxu) ((BaseDialogFragment) this).mBinding).ameqpsol;
        Bundle arguments2 = getArguments();
        myweqsfj.cmdkheqj(imageView2, arguments2 != null ? arguments2.getString("targetUserAvatar") : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_cp_release, (ViewGroup) null, false);
        int i = R.id.iv_avatar_bg;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_bg, constraintLayoutInflate) != null) {
            i = R.id.iv_avatar_blue;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_blue, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_avatar_red;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_red, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.iv_cp_record;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_cp_record, constraintLayoutInflate) != null) {
                        i = R.id.tv_cp_record;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_record, constraintLayoutInflate) != null) {
                            i = R.id.tv_cp_release_agree;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_release_agree, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_cp_release_cancel;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_release_cancel, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_cp_release_tip;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cp_release_tip, constraintLayoutInflate) != null) {
                                        return new iamdjlxu(imageViewIcdkqoxt, imageViewIcdkqoxt2, textViewIcdkqoxt, textViewIcdkqoxt2, constraintLayoutInflate);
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

    public final void vrahqpbl() {
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) this.rayksgxt.getValue();
        FragmentManager parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
        baseLoadingDialog.iadhwegf(parentFragmentManager);
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().rhqgofbl(), new irckwqgf.rmykpgbt<akwqpsfx<Object>, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.CPReleaseDialog$cpRelieve$1
            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(akwqpsfx<Object> akwqpsfxVar) {
                ikhwpfjl.vmkneqpo(R.string.text_successful_operation);
                return cdhnwfbx.vmkneqpo;
            }
        }, null, new irckwqgf.vmkneqpo<cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.CPReleaseDialog$cpRelieve$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cdhnwfbx invoke() {
                CPReleaseDialog cPReleaseDialog = this.rayksgxt;
                ((BaseLoadingDialog) cPReleaseDialog.rayksgxt.getValue()).dismissAllowingStateLoss();
                cPReleaseDialog.dismissAllowingStateLoss();
                irckwqgf.vmkneqpo<cdhnwfbx> vmkneqpoVar = cPReleaseDialog.ivramyku;
                if (vmkneqpoVar != null) {
                    vmkneqpoVar.invoke();
                }
                return cdhnwfbx.vmkneqpo;
            }
        }, true, null, 50), ((BaseDialogFragment) this).mCompositeDisposable);
    }
}