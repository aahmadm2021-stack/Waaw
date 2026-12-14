package com.voiceroom.ui.dialog.cp;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.net.retrofit.http.RetrofitManager2;
import com.voiceroom.bean.msgattachments.CPProposeInviteAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.cp.InviteCpAcceptViewModel;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.rdwepgjb;

public final class InviteCpAcceptDialog extends BaseDialogFragment<rdwepgjb> {
    public static final vmkneqpo adhwqgfj = new vmkneqpo(null);
    public CPProposeInviteAttachment.CPProposeInviteBean ivramyku;
    public final ameqpsol rayksgxt = new ameqpsol(this);

    public static final class ameqpsol implements rayksgxt<InviteCpAcceptViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public InviteCpAcceptViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.cp.InviteCpAcceptViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final InviteCpAcceptViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            InviteCpAcceptViewModel inviteCpAcceptViewModel = this.rayksgxt;
            if (inviteCpAcceptViewModel != null) {
                return inviteCpAcceptViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(InviteCpAcceptViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpAcceptDialog$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
        }
    }

    public final void bindData() {
        Long l;
        Long lRayksgxt;
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("InviteCpAcceptData") : null;
        this.ivramyku = serializable instanceof CPProposeInviteAttachment.CPProposeInviteBean ? (CPProposeInviteAttachment.CPProposeInviteBean) serializable : null;
        ameqpsol ameqpsolVar = this.rayksgxt;
        InviteCpAcceptViewModel inviteCpAcceptViewModel = (InviteCpAcceptViewModel) ameqpsolVar.getValue();
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean = this.ivramyku;
        long jLongValue = (cPProposeInviteBean == null || (lRayksgxt = cPProposeInviteBean.rayksgxt()) == null) ? 30L : lRayksgxt.longValue();
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean2 = this.ivramyku;
        inviteCpAcceptViewModel.irdyhqob(jLongValue, (cPProposeInviteBean2 == null || (l = cPProposeInviteBean2.rayksgxt) == null) ? 0L : l.longValue());
        ((InviteCpAcceptViewModel) ameqpsolVar.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpAcceptDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l2) {
                Long it = l2;
                cdhnwfbx.ivramyku(it, "it");
                long jLongValue2 = it.longValue();
                InviteCpAcceptDialog inviteCpAcceptDialog = InviteCpAcceptDialog.this;
                if (jLongValue2 <= 0) {
                    inviteCpAcceptDialog.dismissAllowingStateLoss();
                } else {
                    TextView textView = ((rdwepgjb) ((BaseDialogFragment) inviteCpAcceptDialog).mBinding).adhwqgfj;
                    acdywgoj.rayksgxt.neqsfblt(new Object[]{String.valueOf(it)}, 1, StringExtKt.rayksgxt(R.string.voiceroom_time_down_cancel), textView);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MarqueeTextView marqueeTextView = ((rdwepgjb) ((BaseDialogFragment) this).mBinding).vrmdykex;
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean3 = this.ivramyku;
        marqueeTextView.setText(cPProposeInviteBean3 != null ? cPProposeInviteBean3.ikhwpfjl() : null);
        MarqueeTextView marqueeTextView2 = ((rdwepgjb) ((BaseDialogFragment) this).mBinding).irdyhqob;
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean4 = this.ivramyku;
        marqueeTextView2.setText(cPProposeInviteBean4 != null ? cPProposeInviteBean4.ameqpsol() : null);
        ImageView imageView = ((rdwepgjb) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean5 = this.ivramyku;
        float f = 65;
        myweqsfj.ihpsofjb(imageView, cPProposeInviteBean5 != null ? cPProposeInviteBean5.adhwqgfj() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ImageView imageView2 = ((rdwepgjb) ((BaseDialogFragment) this).mBinding).ameqpsol;
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean6 = this.ivramyku;
        myweqsfj.ihpsofjb(imageView2, cPProposeInviteBean6 != null ? cPProposeInviteBean6.cmnpsoju() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        ImageView imageView3 = ((rdwepgjb) ((BaseDialogFragment) this).mBinding).rayksgxt;
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean7 = this.ivramyku;
        float f2 = 45;
        myweqsfj.rmykpgbt(imageView3, cPProposeInviteBean7 != null ? cPProposeInviteBean7.cmdkheqj() : null, iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2), 0);
        MarqueeTextView marqueeTextView3 = ((rdwepgjb) ((BaseDialogFragment) this).mBinding).cmdkheqj;
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean8 = this.ivramyku;
        marqueeTextView3.setText(cPProposeInviteBean8 != null ? cPProposeInviteBean8.irdyhqob() : null);
        TextView textView = ((rdwepgjb) ((BaseDialogFragment) this).mBinding).ikhwpfjl;
        String strRayksgxt = StringExtKt.rayksgxt(R.string.voiceroom_cp_intimacy);
        CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean9 = this.ivramyku;
        textView.setText(String.format(strRayksgxt, Arrays.copyOf(new Object[]{cPProposeInviteBean9 != null ? cPProposeInviteBean9.vrmdykex() : null}, 1)));
        iadhwegf();
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_invite_cp_accept, viewGroup, false);
        int i = R.id.bg;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg, constraintLayoutInflate) != null) {
            i = R.id.iv_avatar_bg;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_bg, constraintLayoutInflate) != null) {
                i = R.id.iv_avatar_blue;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_blue, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_avatar_red;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_red, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.iv_bg;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bg, constraintLayoutInflate) != null) {
                            i = R.id.iv_cp_token;
                            ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_cp_token, constraintLayoutInflate);
                            if (imageViewIcdkqoxt3 != null) {
                                i = R.id.iv_cp_token_bg;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_cp_token_bg, constraintLayoutInflate) != null) {
                                    i = R.id.iv_name_bg;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_name_bg, constraintLayoutInflate) != null) {
                                        i = R.id.tv_accept;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_accept, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i = R.id.tv_cancel;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cancel, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                i = R.id.tv_intimacy;
                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_intimacy, constraintLayoutInflate);
                                                if (textViewIcdkqoxt3 != null) {
                                                    i = R.id.tv_name_blue;
                                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_name_blue, constraintLayoutInflate);
                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                        i = R.id.tv_name_red;
                                                        MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_name_red, constraintLayoutInflate);
                                                        if (marqueeTextViewIcdkqoxt2 != null) {
                                                            i = R.id.tv_price_coin;
                                                            MarqueeTextView marqueeTextViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_price_coin, constraintLayoutInflate);
                                                            if (marqueeTextViewIcdkqoxt3 != null) {
                                                                i = R.id.tv_title;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                                                    return new rdwepgjb(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void iadhwegf() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rdwepgjb) ((BaseDialogFragment) this).mBinding).adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpAcceptDialog$bindListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strIvramyku;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                InviteCpAcceptDialog.vmkneqpo vmkneqpoVar = InviteCpAcceptDialog.adhwqgfj;
                InviteCpAcceptDialog inviteCpAcceptDialog = this.rayksgxt;
                InviteCpAcceptViewModel inviteCpAcceptViewModel = (InviteCpAcceptViewModel) inviteCpAcceptDialog.rayksgxt.getValue();
                CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean = inviteCpAcceptDialog.ivramyku;
                if (cPProposeInviteBean == null || (strIvramyku = cPProposeInviteBean.ivramyku()) == null) {
                    strIvramyku = "";
                }
                rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().dkhefjbx("REFUSE", strIvramyku), null, null, null, true, null, 55), inviteCpAcceptViewModel.rayksgxt);
                inviteCpAcceptDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rdwepgjb) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpAcceptDialog$bindListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strIvramyku;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                InviteCpAcceptDialog.vmkneqpo vmkneqpoVar = InviteCpAcceptDialog.adhwqgfj;
                InviteCpAcceptDialog inviteCpAcceptDialog = this.rayksgxt;
                InviteCpAcceptViewModel inviteCpAcceptViewModel = (InviteCpAcceptViewModel) inviteCpAcceptDialog.rayksgxt.getValue();
                CPProposeInviteAttachment.CPProposeInviteBean cPProposeInviteBean = inviteCpAcceptDialog.ivramyku;
                if (cPProposeInviteBean == null || (strIvramyku = cPProposeInviteBean.ivramyku()) == null) {
                    strIvramyku = "";
                }
                rayknepf.vmkneqpo.vrdkhpbx(kotlin.reflect.cdhnwfbx.imykhjxu(RetrofitManager2.vmkneqpo().dkhefjbx("AGREE", strIvramyku), null, null, null, true, null, 55), inviteCpAcceptViewModel.rayksgxt);
                inviteCpAcceptDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super/*androidx.fragment.app.DialogFragment*/.onCreateDialog(bundle);
        cdhnwfbx.ivramyku(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }
}