package com.voiceroom.ui.dialog.voiceroom;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientTextView;
import com.example.common.widget.MarqueeTextView;
import com.net.retrofit.http.RetrofitManager2;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.jvm.internal.cdhnwfbx;
import rcmqpgjt.akwqpsfx;
import rcmqpgjt.vakesoft;
import rykwsojt.acmdqlxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomMedalsDialog extends BaseDialogFragment<acmdqlxu> {
    public final kotlin.rayksgxt rayksgxt = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<VoiceRoomMedalsAdapter>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomMedalsDialog$voiceRoomMedalsAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final VoiceRoomMedalsDialog.VoiceRoomMedalsAdapter invoke() {
            return new VoiceRoomMedalsDialog.VoiceRoomMedalsAdapter();
        }
    });

    public static final class VoiceRoomMedalsAdapter extends BaseBindingAdapter<vakesoft.vmkneqpo, rykwsojt.rmdnweqx> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.item_voice_room_medals, viewGroup, false);
            int i2 = R.id.iv_voice_room_item_medals;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_item_medals, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i2 = R.id.tv_voice_room_item_medals_name;
                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_item_medals_name, constraintLayoutInflate);
                if (marqueeTextViewIcdkqoxt != null) {
                    return new rykwsojt.rmdnweqx(constraintLayoutInflate, imageViewIcdkqoxt, marqueeTextViewIcdkqoxt);
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            vakesoft.vmkneqpo vmkneqpoVar = (vakesoft.vmkneqpo) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            rykwsojt.rmdnweqx rmdnweqxVar = (rykwsojt.rmdnweqx) helper.ivramyku;
            float f = 81;
            myweqsfj.rmykpgbt(rmdnweqxVar.cmnpsoju, vmkneqpoVar != null ? vmkneqpoVar.rayksgxt() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
            rmdnweqxVar.ameqpsol.setText(vmkneqpoVar != null ? vmkneqpoVar.ameqpsol() : null);
        }
    }

    public final void bindData() throws NullPointerException {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("userId") : null;
        if (string != null && string.length() == 0) {
            dismissAllowingStateLoss();
        }
        ((acmdqlxu) ((BaseDialogFragment) this).mBinding).rayksgxt.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        RecyclerView recyclerView = ((acmdqlxu) ((BaseDialogFragment) this).mBinding).rayksgxt;
        kotlin.rayksgxt rayksgxtVar = this.rayksgxt;
        recyclerView.setAdapter((VoiceRoomMedalsAdapter) rayksgxtVar.getValue());
        akeqsjxt.rayksgxt rayksgxtVarVrmdykex = akeqsjxt.rayksgxt.vrmdykex(getLayoutInflater(), ((acmdqlxu) ((BaseDialogFragment) this).mBinding).rayksgxt);
        rayksgxtVarVrmdykex.ameqpsol.setTextColor(getResources().getColor(R.color.color_white));
        ((VoiceRoomMedalsAdapter) rayksgxtVar.getValue()).rkepsjbu(rayksgxtVarVrmdykex.cmnpsoju);
        nesgojbt.vmkneqpo vmkneqpoVarVmkneqpo = RetrofitManager2.vmkneqpo();
        if (string == null) {
            string = "";
        }
        rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(vmkneqpoVarVmkneqpo.cdykhepx(string), new rmykpgbt<akwqpsfx<vakesoft>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomMedalsDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(akwqpsfx<vakesoft> akwqpsfxVar) {
                vakesoft vakesoftVar;
                akwqpsfx<vakesoft> akwqpsfxVar2 = akwqpsfxVar;
                if (akwqpsfxVar2 != null && (vakesoftVar = (vakesoft) akwqpsfxVar2.cmnpsoju()) != null) {
                    VoiceRoomMedalsDialog voiceRoomMedalsDialog = VoiceRoomMedalsDialog.this;
                    ((VoiceRoomMedalsAdapter) voiceRoomMedalsDialog.rayksgxt.getValue()).vmnepjlt(vakesoftVar.cmnpsoju());
                    float f = 68;
                    myweqsfj.cmdkheqj(((acmdqlxu) ((BaseDialogFragment) voiceRoomMedalsDialog).mBinding).ameqpsol, vakesoftVar.vmkneqpo(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    ((acmdqlxu) ((BaseDialogFragment) voiceRoomMedalsDialog).mBinding).ivramyku.setText(vakesoftVar.ameqpsol());
                    ((acmdqlxu) ((BaseDialogFragment) voiceRoomMedalsDialog).mBinding).adhwqgfj.setText(String.format(StringExtKt.rayksgxt(R.string.text_total_format), Arrays.copyOf(new Object[]{vakesoftVar.rayksgxt()}, 1)));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }, null, null, true, null, 54), ((BaseDialogFragment) this).mCompositeDisposable);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((acmdqlxu) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.voiceroom.VoiceRoomMedalsDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomMedalsDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_medals, viewGroup, false);
        int i = R.id.cl_root;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_root, constraintLayoutInflate) != null) {
            i = R.id.close;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.close, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_medals_avatar;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_medals_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.rv_voice_room_medals_list;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_medals_list, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.tv_medals_nike;
                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_medals_nike, constraintLayoutInflate);
                        if (marqueeTextViewIcdkqoxt != null) {
                            i = R.id.tv_medals_number;
                            GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_medals_number, constraintLayoutInflate);
                            if (gradientTextViewIcdkqoxt != null) {
                                i = R.id.tv_medals_tip;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_medals_tip, constraintLayoutInflate) != null) {
                                    return new acmdqlxu(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, recyclerViewIcdkqoxt, marqueeTextViewIcdkqoxt, gradientTextViewIcdkqoxt);
                                }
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
        window.setLayout(com.example.common.utils.ikhwpfjl.vmkneqpo(307.0f), -2);
    }
}