package com.voiceroom.ui.dialog.pk;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.net.retrofit.bean.CharmUser;
import com.net.retrofit.bean.PkResultResponse;
import com.voiceroom.ui.adapter.PkResultListAdapter;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rykwsojt.ivdyfjbu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPKResultDialog extends BaseDialogFragment<ivdyfjbu> {
    public final PkResultListAdapter adhwqgfj;
    public final ViewModelLazy ivramyku;
    public String rayksgxt;

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public VoiceRoomPKResultDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKResultDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.pk.ivramyku.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKResultDialog$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.adhwqgfj = new PkResultListAdapter();
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ViewModelLazy viewModelLazy = this.ivramyku;
        com.voiceroom.ui.viewmodel.pk.ivramyku ivramykuVar = (com.voiceroom.ui.viewmodel.pk.ivramyku) viewModelLazy.getValue();
        String str = this.rayksgxt;
        if (str == null) {
            str = ivramykuVar.ivramyku;
        }
        ivramykuVar.ivramyku = str;
        RecyclerView recyclerView = ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).ivramyku;
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        PkResultListAdapter pkResultListAdapter = this.adhwqgfj;
        recyclerView.setAdapter(pkResultListAdapter);
        ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).vrmdykex.setOnClickListener(new com.voiceroom.ui.dialog.pk.vmkneqpo(this, 1));
        ((com.chad.library.adapter.base.vmkneqpo) pkResultListAdapter).irdyhqob = new rayksgxt(this, 0);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivdyfjbu) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKResultDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                CharmUser charmUserVmkneqpo;
                CharmUser charmUserVmkneqpo2;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                PkResultResponse pkResultResponse = (PkResultResponse) ((com.voiceroom.ui.viewmodel.pk.ivramyku) VoiceRoomPKResultDialog.this.ivramyku.getValue()).adhwqgfj.rayksgxt();
                String strCmnpsoju = null;
                if ("NO".equals((pkResultResponse == null || (charmUserVmkneqpo2 = pkResultResponse.vmkneqpo()) == null) ? null : charmUserVmkneqpo2.vmkneqpo()) && pkResultResponse != null && (charmUserVmkneqpo = pkResultResponse.vmkneqpo()) != null) {
                    strCmnpsoju = charmUserVmkneqpo.cmnpsoju();
                }
                if (strCmnpsoju != null) {
                    vrmdykex.vrdkhpbx("/module_main/activity/otherUserIfo", "userId", strCmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.voiceroom.ui.viewmodel.pk.ivramyku.ivramyku((com.voiceroom.ui.viewmodel.pk.ivramyku) viewModelLazy.getValue());
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_pk_result, viewGroup, false);
        int i = R.id.img_pk_result_bg;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_pk_result_bg, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.img_pk_result_icon;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_pk_result_icon, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.iv_star_avatar;
                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_star_avatar, constraintLayoutInflate);
                if (imageViewIcdkqoxt3 != null) {
                    i = R.id.rv_pk_result_value_list;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_pk_result_value_list, constraintLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.tv_pk_resule_top;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_resule_top, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_pk_result;
                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_result, constraintLayoutInflate);
                            if (textViewIcdkqoxt2 != null) {
                                i = R.id.tv_pk_result_close;
                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_result_close, constraintLayoutInflate);
                                if (textViewIcdkqoxt3 != null) {
                                    i = R.id.tv_pk_result_tip;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_result_tip, constraintLayoutInflate) != null) {
                                        i = R.id.tv_star_nike;
                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_star_nike, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt != null) {
                                            return new ivdyfjbu(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, marqueeTextViewIcdkqoxt);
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

    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Window window = ((BaseDialogFragment) this).mDialog.getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.dimAmount = 0.8f;
        }
        Window window2 = ((BaseDialogFragment) this).mDialog.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        Window window3 = ((BaseDialogFragment) this).mDialog.getWindow();
        if (window3 != null) {
            window3.addFlags(2);
        }
    }

    public final void onDestroyView() {
        ImageView imageViewFindViewById;
        ImageView imageView = ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).ameqpsol;
        cdhnwfbx.ivramyku(imageView, "mBinding.imgPkResultIcon");
        myweqsfj.cmnpsoju(imageView);
        ImageView imageView2 = ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).rayksgxt;
        cdhnwfbx.ivramyku(imageView2, "mBinding.ivStarAvatar");
        myweqsfj.cmnpsoju(imageView2);
        int childCount = ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).ivramyku.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).ivramyku.getChildAt(i);
            if (childAt != null && (imageViewFindViewById = childAt.findViewById(R.id.iv_pk_result_avatar)) != null) {
                myweqsfj.cmnpsoju(imageViewFindViewById);
            }
        }
        ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter((RecyclerView.Adapter) null);
        ((ivdyfjbu) ((BaseDialogFragment) this).mBinding).ivramyku.getRecycledViewPool().clear();
        ((com.chad.library.adapter.base.vmkneqpo) this.adhwqgfj).irdyhqob = null;
        super.onDestroyView();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((com.voiceroom.ui.viewmodel.pk.ivramyku) this.ivramyku.getValue()).adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new rmykpgbt<PkResultResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.pk.VoiceRoomPKResultDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(PkResultResponse pkResultResponse) {
                String strRayksgxt;
                String strRayksgxt2;
                CharmUser charmUserVmkneqpo;
                CharmUser charmUserVmkneqpo2;
                CharmUser charmUserVmkneqpo3;
                String avatar;
                CharmUser charmUserVmkneqpo4;
                PkResultResponse pkResultResponse2 = pkResultResponse;
                VoiceRoomPKResultDialog voiceRoomPKResultDialog = VoiceRoomPKResultDialog.this;
                boolean z = false;
                ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).adhwqgfj.setSelected((pkResultResponse2 == null || pkResultResponse2.ivramyku()) ? false : true);
                ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).cmnpsoju.setSelected((pkResultResponse2 == null || pkResultResponse2.ivramyku()) ? false : true);
                String avatar2 = null;
                String strAmeqpsol = pkResultResponse2 != null ? pkResultResponse2.ameqpsol() : null;
                if (strAmeqpsol != null) {
                    int iHashCode = strAmeqpsol.hashCode();
                    if (iHashCode != 81009) {
                        if (iHashCode != 2041946) {
                            if (iHashCode == 2106692 && strAmeqpsol.equals("DRAW")) {
                                myweqsfj.rayksgxt(((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).ameqpsol, R.mipmap.icon_voice_room_pk_result_draw_label);
                            }
                        } else if (strAmeqpsol.equals("BLUE")) {
                            myweqsfj.rayksgxt(((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).ameqpsol, R.mipmap.icon_voice_room_pk_result_win_blue);
                        }
                    } else if (strAmeqpsol.equals("RED")) {
                        myweqsfj.rayksgxt(((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).ameqpsol, R.mipmap.icon_voice_room_pk_result_win_red);
                    }
                }
                ImageView imageView = ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).ameqpsol;
                if (pkResultResponse2 != null && !pkResultResponse2.ivramyku()) {
                    z = true;
                }
                imageView.setSelected(z);
                TextView textView = ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).ikhwpfjl;
                if (pkResultResponse2 != null && pkResultResponse2.ivramyku()) {
                    strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_result_draw);
                } else if (pkResultResponse2 == null || !pkResultResponse2.adhwqgfj()) {
                    strRayksgxt = (pkResultResponse2 == null || !pkResultResponse2.rayksgxt()) ? StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_result_draw) : StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_result_blue_win);
                } else {
                    strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_result_red_win);
                }
                textView.setText(strRayksgxt);
                TextView textView2 = ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).adhwqgfj;
                if (pkResultResponse2 != null && pkResultResponse2.ivramyku()) {
                    strRayksgxt2 = StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_state_draw);
                } else if (pkResultResponse2 == null || !pkResultResponse2.adhwqgfj()) {
                    strRayksgxt2 = (pkResultResponse2 == null || !pkResultResponse2.rayksgxt()) ? StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_state_draw) : StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_state_blue);
                } else {
                    strRayksgxt2 = StringExtKt.rayksgxt(R.string.voiceroom_text_room_pk_state_red);
                }
                textView2.setText(strRayksgxt2);
                voiceRoomPKResultDialog.adhwqgfj.vmnepjlt(pkResultResponse2 != null ? pkResultResponse2.cmnpsoju() : null);
                if (cdhnwfbx.vmkneqpo((pkResultResponse2 == null || (charmUserVmkneqpo4 = pkResultResponse2.vmkneqpo()) == null) ? null : charmUserVmkneqpo4.vmkneqpo(), "YES")) {
                    ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).irdyhqob.setText(StringExtKt.rayksgxt(R.string.voiceroom_text_mystery_man));
                } else {
                    ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).irdyhqob.setText((pkResultResponse2 == null || (charmUserVmkneqpo = pkResultResponse2.vmkneqpo()) == null) ? null : charmUserVmkneqpo.getName());
                }
                if ((pkResultResponse2 != null ? pkResultResponse2.vmkneqpo() : null) == null || !(pkResultResponse2 == null || (charmUserVmkneqpo3 = pkResultResponse2.vmkneqpo()) == null || (avatar = charmUserVmkneqpo3.getAvatar()) == null || avatar.length() != 0)) {
                    ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).rayksgxt.setImageResource(R.mipmap.voiceroom_pk_mic_seat_star);
                } else {
                    ImageView imageView2 = ((ivdyfjbu) ((BaseDialogFragment) voiceRoomPKResultDialog).mBinding).rayksgxt;
                    int iMin = Math.min((imageView2.getResources().getDimensionPixelSize(R.dimen.sw_100dp) - imageView2.getPaddingLeft()) - imageView2.getPaddingRight(), (imageView2.getResources().getDimensionPixelSize(R.dimen.sw_71dp) - imageView2.getPaddingTop()) - imageView2.getPaddingBottom());
                    if (pkResultResponse2 != null && (charmUserVmkneqpo2 = pkResultResponse2.vmkneqpo()) != null) {
                        avatar2 = charmUserVmkneqpo2.getAvatar();
                    }
                    myweqsfj.cmdkheqj(imageView2, StringExtKt.vrmdykex(avatar2), iMin, iMin);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}