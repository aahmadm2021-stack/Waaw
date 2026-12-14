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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.cp.CpTokenAdapter;
import com.voiceroom.ui.viewmodel.cp.CpProposeDialogViewModel;
import irckwqgf.rachnptu;
import java.io.Serializable;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rcmqpgjt.irayejlu;
import rykwsojt.dnwesjlx;

public final class InviteCpProposeDialog extends BaseDialogFragment<dnwesjlx> {
    public final CpTokenAdapter adhwqgfj;
    public rachnptu<? super String, ? super String, ? super String, cdhnwfbx> ikhwpfjl;
    public VoiceRoomInfoBean.User ivramyku;
    public final cmnpsoju rayksgxt = new cmnpsoju(this);

    public static final class cmnpsoju implements rayksgxt<CpProposeDialogViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public CpProposeDialogViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.cp.CpProposeDialogViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final CpProposeDialogViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            CpProposeDialogViewModel cpProposeDialogViewModel = this.rayksgxt;
            if (cpProposeDialogViewModel != null) {
                return cpProposeDialogViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(CpProposeDialogViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpProposeDialog$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return cdhnwfbx.vmkneqpo;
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

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public InviteCpProposeDialog() {
        CpTokenAdapter cpTokenAdapter = new CpTokenAdapter();
        cpTokenAdapter.iramdesf = 0;
        cpTokenAdapter.notifyDataSetChanged();
        this.adhwqgfj = cpTokenAdapter;
    }

    public final void bindData() {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("user") : null;
        this.ivramyku = serializable instanceof VoiceRoomInfoBean.User ? (VoiceRoomInfoBean.User) serializable : null;
        RecyclerView recyclerView = ((dnwesjlx) ((BaseDialogFragment) this).mBinding).ivramyku;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        recyclerView.setAdapter(this.adhwqgfj);
        cmnpsoju cmnpsojuVar = this.rayksgxt;
        ((CpProposeDialogViewModel) cmnpsojuVar.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends irayejlu>, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpProposeDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(List<? extends irayejlu> list) {
                InviteCpProposeDialog.this.adhwqgfj.vmnepjlt(list);
                return cdhnwfbx.vmkneqpo;
            }
        }));
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol != null) {
            ((dnwesjlx) ((BaseDialogFragment) this).mBinding).adhwqgfj.setText(userBeanAmeqpsol.rachnptu());
            float f = 65;
            myweqsfj.ihpsofjb(((dnwesjlx) ((BaseDialogFragment) this).mBinding).cmnpsoju, StringExtKt.vrmdykex(userBeanAmeqpsol.getAvatar()), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        }
        VoiceRoomInfoBean.User user = this.ivramyku;
        if (user != null) {
            ((dnwesjlx) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setText(user.irdyhqob());
            float f2 = 65;
            myweqsfj.ihpsofjb(((dnwesjlx) ((BaseDialogFragment) this).mBinding).ameqpsol, StringExtKt.vrmdykex(user.getAvatar()), iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2));
        }
        vrahqpbl();
        ((CpProposeDialogViewModel) cmnpsojuVar.getValue()).irdyhqob();
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_invite_cp_propose, viewGroup, false);
        int i = R.id.iv_avatar_bg;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_bg, constraintLayoutInflate) != null) {
            i = R.id.iv_avatar_blue;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_blue, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_avatar_red;
                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_avatar_red, constraintLayoutInflate);
                if (imageViewIcdkqoxt2 != null) {
                    i = R.id.iv_bg;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bg, constraintLayoutInflate) != null) {
                        i = R.id.iv_close;
                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close, constraintLayoutInflate);
                        if (imageViewIcdkqoxt3 != null) {
                            i = R.id.iv_name_bg;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_name_bg, constraintLayoutInflate) != null) {
                                i = R.id.rv_cp_token;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_cp_token, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.tv_name_blue;
                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_name_blue, constraintLayoutInflate);
                                    if (marqueeTextViewIcdkqoxt != null) {
                                        i = R.id.tv_name_red;
                                        MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_name_red, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt2 != null) {
                                            i = R.id.tv_propose;
                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_propose, constraintLayoutInflate);
                                            if (textViewIcdkqoxt != null) {
                                                i = R.id.tv_title;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                                    return new dnwesjlx(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, recyclerViewIcdkqoxt, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, textViewIcdkqoxt);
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

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super/*androidx.fragment.app.DialogFragment*/.onCreateDialog(bundle);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    public final void vrahqpbl() {
        ((com.chad.library.adapter.base.vmkneqpo) this.adhwqgfj).irdyhqob = new ikhwpfjl(this, 12);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dnwesjlx) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpProposeDialog$bindListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.dismissAllowingStateLoss();
                return cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dnwesjlx) ((BaseDialogFragment) this).mBinding).vrmdykex, 500L, new irckwqgf.rmykpgbt<View, cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.cp.InviteCpProposeDialog$bindListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(View view) {
                String id;
                String strCmnpsoju;
                VoiceRoomService.cmnpsoju cmnpsojuVar;
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                String strVmnepjlt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                InviteCpProposeDialog inviteCpProposeDialog = this.rayksgxt;
                VoiceRoomInfoBean.User user = inviteCpProposeDialog.ivramyku;
                if (user != null && (id = user.getId()) != null) {
                    CpTokenAdapter cpTokenAdapter = inviteCpProposeDialog.adhwqgfj;
                    List list = ((com.chad.library.adapter.base.vmkneqpo) cpTokenAdapter).neqsfblt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "cpTokenAdapter.data");
                    irayejlu irayejluVar = (irayejlu) kotlin.collections.neqsfblt.ivhgbltu(list, cpTokenAdapter.iramdesf);
                    if (irayejluVar != null && (strCmnpsoju = irayejluVar.cmnpsoju()) != null && (cmnpsojuVar = ((CpProposeDialogViewModel) inviteCpProposeDialog.rayksgxt.getValue()).ivramyku) != null && (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) != null && (strVmnepjlt = voiceRoomInfoBeanAmeqpsol.vmnepjlt()) != null) {
                        rachnptu<? super String, ? super String, ? super String, cdhnwfbx> rachnptuVar = inviteCpProposeDialog.ikhwpfjl;
                        if (rachnptuVar != null) {
                            rachnptuVar.vrdkhpbx(id, strCmnpsoju, strVmnepjlt);
                        }
                        inviteCpProposeDialog.dismissAllowingStateLoss();
                    }
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
    }
}