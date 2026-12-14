package com.voiceroom.ui.dialog.lucky_bag;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.cmykqsjt;
import com.example.common.utils.imynwpfb;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.LuckyBagListResponse;
import com.voiceroom.services.LuckyBagService;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.voiceroom.ui.viewmodel.lucky_bag.OpenLuckBagViewModel;
import dkwegfbl.vmkneqpo;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.rayksgxt;
import rykwsojt.imdhwpsu;

public final class OpenLuckBagDialog extends BaseDialogFragment<imdhwpsu> {
    public final cmnpsoju ivramyku = new cmnpsoju(this);
    public String rayksgxt;

    public static final class cmnpsoju implements rayksgxt<OpenLuckBagViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public OpenLuckBagViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.lucky_bag.OpenLuckBagViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final OpenLuckBagViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            OpenLuckBagViewModel openLuckBagViewModel = this.rayksgxt;
            if (openLuckBagViewModel != null) {
                return openLuckBagViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(OpenLuckBagViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.OpenLuckBagDialog$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    vmkneqpo vmkneqpoVar = r2;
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

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static void vrahqpbl(OpenLuckBagDialog openLuckBagDialog) {
        imynwpfb.vmkneqpo(((imdhwpsu) ((BaseDialogFragment) openLuckBagDialog).mBinding).cmnpsoju, "voiceroom_lucky_bag.svga");
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        OpenLuckBagViewModel openLuckBagViewModelMdkepoxu = mdkepoxu();
        openLuckBagViewModelMdkepoxu.irdyhqob = this.rayksgxt;
        openLuckBagViewModelMdkepoxu.cmdkheqj();
        LuckyBagService luckyBagService = openLuckBagViewModelMdkepoxu.ikhwpfjl;
        if (luckyBagService != null) {
            luckyBagService.vrmdykex();
        }
        String str = this.rayksgxt;
        if (str != null && str.length() == 0) {
            dismissAllowingStateLoss();
        }
        ((imdhwpsu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new com.example.common.utils.domain.vmkneqpo(this, 28));
        ((imdhwpsu) ((BaseDialogFragment) this).mBinding).cmnpsoju.post(new cmdkheqj(this, 2));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((imdhwpsu) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.OpenLuckBagDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                OpenLuckBagDialog openLuckBagDialog = OpenLuckBagDialog.this;
                openLuckBagDialog.mdkepoxu().irdyhqob(openLuckBagDialog.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 17;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_open_luck_bag, (ViewGroup) null, false);
        int i = R.id.svga_open_luck_bag;
        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_open_luck_bag, constraintLayoutInflate);
        if (sVGAImageView2Icdkqoxt != null) {
            i = R.id.tv_open_luck_bag;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_open_luck_bag, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.vi_open_luck_bag_dismiss;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vi_open_luck_bag_dismiss, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    return new imdhwpsu(constraintLayoutInflate, sVGAImageView2Icdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final OpenLuckBagViewModel mdkepoxu() {
        return (OpenLuckBagViewModel) this.ivramyku.getValue();
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        LuckyBagService luckyBagService = mdkepoxu().ikhwpfjl;
        if (luckyBagService != null) {
            luckyBagService.vrmdykex();
            kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
        }
    }

    public final void setLiveDataObserve(ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        mdkepoxu().vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<LuckyBagListResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.OpenLuckBagDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(LuckyBagListResponse luckyBagListResponse) {
                String string;
                LuckyBagListResponse luckyBagListResponse2 = luckyBagListResponse;
                OpenLuckBagDialog openLuckBagDialog = OpenLuckBagDialog.this;
                LuckyBagService luckyBagService = openLuckBagDialog.mdkepoxu().ikhwpfjl;
                long jCmdkheqj = luckyBagService != null ? luckyBagService.cmdkheqj() : System.currentTimeMillis() / 1000;
                TextView textView = ((imdhwpsu) ((BaseDialogFragment) openLuckBagDialog).mBinding).ameqpsol;
                boolean z = false;
                if (luckyBagListResponse2 != null && luckyBagListResponse2.canAttemptReceive(jCmdkheqj)) {
                    z = true;
                }
                textView.setEnabled(z);
                TextView textView2 = ((imdhwpsu) ((BaseDialogFragment) openLuckBagDialog).mBinding).ameqpsol;
                if (luckyBagListResponse2 == null) {
                    string = openLuckBagDialog.getString(R.string.voiceroom_lucky_bag_expired);
                } else if (luckyBagListResponse2.isWaiting(jCmdkheqj)) {
                    string = openLuckBagDialog.getString(R.string.voiceroom_lucky_bag_waiting, new Object[]{cmykqsjt.rayksgxt(Long.valueOf(luckyBagListResponse2.remainingSeconds(jCmdkheqj)))});
                } else {
                    string = !luckyBagListResponse2.canAttemptReceive(jCmdkheqj) ? openLuckBagDialog.getString(R.string.voiceroom_lucky_bag_expired) : openLuckBagDialog.getString(R.string.text_open);
                }
                textView2.setText(string);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        OpenLuckBagViewModel openLuckBagViewModelMdkepoxu = mdkepoxu();
        openLuckBagViewModelMdkepoxu.rmykpgbt.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.OpenLuckBagDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                OpenLuckBagDialog.this.showLoading(Boolean.valueOf(cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        OpenLuckBagViewModel openLuckBagViewModelMdkepoxu2 = mdkepoxu();
        openLuckBagViewModelMdkepoxu2.rmdnweqx.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.lucky_bag.OpenLuckBagDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    OpenLuckBagDialog openLuckBagDialog = OpenLuckBagDialog.this;
                    if (openLuckBagDialog.rayksgxt != null) {
                        FragmentManager parentFragmentManager = openLuckBagDialog.getParentFragmentManager();
                        cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                        String str = openLuckBagDialog.rayksgxt;
                        if (str == null) {
                            str = "";
                        }
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/lucky_bag_result").withString("luckBagId", str).withString("type", "1").navigation();
                        cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_voiceroom/dialog/lucky_bag_result");
                        openLuckBagDialog.dismissAllowingStateLoss();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}