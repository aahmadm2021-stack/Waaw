package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.log.L;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.viewmodel.ExitVoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import rykwsojt.imdkhjlx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class ExitVoiceRoomDialog extends BaseDialogFragment<imdkhjlx> {
    public Boolean adhwqgfj;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.ExitVoiceRoomDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.ExitVoiceRoomDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final cmnpsoju ivramyku = new cmnpsoju(this);

    public static final class cmnpsoju implements kotlin.rayksgxt<ExitVoiceRoomViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public ExitVoiceRoomViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.ExitVoiceRoomViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final ExitVoiceRoomViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            ExitVoiceRoomViewModel exitVoiceRoomViewModel = this.rayksgxt;
            if (exitVoiceRoomViewModel != null) {
                return exitVoiceRoomViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(ExitVoiceRoomViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ExitVoiceRoomDialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public final void bindData() {
        ((ExitVoiceRoomViewModel) this.ivramyku.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ExitVoiceRoomDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                ExitVoiceRoomDialog.this.adhwqgfj = bool;
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((imdkhjlx) ((BaseDialogFragment) this).mBinding).ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ExitVoiceRoomDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ExitVoiceRoomDialog exitVoiceRoomDialog = ExitVoiceRoomDialog.this;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(exitVoiceRoomDialog.adhwqgfj, Boolean.TRUE)) {
                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_tips_can_no_exit_game);
                } else {
                    VoiceRoomActivity activity = exitVoiceRoomDialog.getActivity();
                    VoiceRoomActivity voiceRoomActivity = activity instanceof VoiceRoomActivity ? activity : null;
                    if (voiceRoomActivity != null) {
                        ((VoiceRoomViewModel) exitVoiceRoomDialog.rayksgxt.getValue()).vrmdykex(voiceRoomActivity);
                        exitVoiceRoomDialog.dismissAllowingStateLoss();
                        voiceRoomActivity.finish();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((imdkhjlx) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ExitVoiceRoomDialog.bindData.3
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x004a  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                Boolean boolValueOf;
                VoiceRoomService voiceRoomService;
                Iterable iterable;
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                String strRcmdsgjl;
                boolean z;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ExitVoiceRoomDialog exitVoiceRoomDialog = ExitVoiceRoomDialog.this;
                ExitVoiceRoomViewModel exitVoiceRoomViewModel = (ExitVoiceRoomViewModel) exitVoiceRoomDialog.ivramyku.getValue();
                VoiceRoomService.cmnpsoju cmnpsojuVar = exitVoiceRoomViewModel.ivramyku;
                if (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) == null || (strRcmdsgjl = voiceRoomInfoBeanAmeqpsol.rcmdsgjl()) == null) {
                    boolValueOf = null;
                } else {
                    SeatsType.irdyhqob.getClass();
                    if (SeatsType.vmkneqpo.cmnpsoju(strRcmdsgjl) || SeatsType.vmkneqpo.adhwqgfj(strRcmdsgjl)) {
                        z = true;
                    } else {
                        Boolean bool = (Boolean) exitVoiceRoomViewModel.adhwqgfj.rayksgxt();
                        if (bool == null ? false : bool.booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_tips_can_no_exit_game);
                    } else {
                        VoiceRoomActivity activity = exitVoiceRoomDialog.getActivity();
                        VoiceRoomActivity voiceRoomActivity = activity instanceof VoiceRoomActivity ? activity : null;
                        if (voiceRoomActivity != null) {
                            exitVoiceRoomDialog.dismissAllowingStateLoss();
                            VoiceRoomViewModel voiceRoomViewModel = (VoiceRoomViewModel) exitVoiceRoomDialog.rayksgxt.getValue();
                            if (voiceRoomViewModel.idynwqps) {
                                try {
                                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = voiceRoomViewModel.iramdesf;
                                    if (cmnpsojuVar2 != null && (voiceRoomService = cmnpsojuVar2.vmkneqpo) != null && (iterable = voiceRoomService.adhwqgfj) != null) {
                                        Iterator it2 = iterable.iterator();
                                        while (it2.hasNext()) {
                                            ((com.voiceroom.base.vmkneqpo) it2.next()).ameqpsol();
                                        }
                                    }
                                    voiceRoomActivity.unbindService(voiceRoomViewModel.irneqjbt);
                                    voiceRoomViewModel.idynwqps = false;
                                } catch (Exception e) {
                                    L.rayksgxt(voiceRoomViewModel.ivramyku, new Object[]{"onMinimizeRoom unbindService error", e});
                                    voiceRoomViewModel.idynwqps = false;
                                }
                            }
                            voiceRoomActivity.finish();
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((imdkhjlx) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.ExitVoiceRoomDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmnepjlt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ExitVoiceRoomDialog exitVoiceRoomDialog = ExitVoiceRoomDialog.this;
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) exitVoiceRoomDialog.rayksgxt.getValue()).adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(R.string.voiceroom_text_room_report_1);
                    arrayList.add(R.string.voiceroom_text_room_report_2);
                    arrayList.add(R.string.voiceroom_text_room_report_3);
                    arrayList.add(R.string.voiceroom_text_room_report_4);
                    FragmentManager parentFragmentManager = exitVoiceRoomDialog.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", strVmnepjlt).withString("isRoom", "YES").navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                    exitVoiceRoomDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getDialogAnimations() {
        return getResources().getConfiguration().getLayoutDirection() == 1 ? R.style.EndShowDialogStyleLdrtl : R.style.EndShowDialogStyle;
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return getResources().getConfiguration().getLayoutDirection() == 1 ? 3 : 5;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_voice_room_exit, viewGroup, false);
        int i = R.id.blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.bottom_line;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                i = R.id.iBtnChatRoomExitExitRoom;
                ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iBtnChatRoomExitExitRoom, constraintLayoutInflate);
                if (imageButtonIcdkqoxt != null) {
                    i = R.id.iBtnChatRoomExitKeepRoom;
                    ImageButton imageButtonIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iBtnChatRoomExitKeepRoom, constraintLayoutInflate);
                    if (imageButtonIcdkqoxt2 != null) {
                        i = R.id.iBtnChatRoomExitReportRoom;
                        ImageButton imageButtonIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iBtnChatRoomExitReportRoom, constraintLayoutInflate);
                        if (imageButtonIcdkqoxt3 != null) {
                            i = R.id.tv_chat_room_exit_room;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_chat_room_exit_room, constraintLayoutInflate) != null) {
                                i = R.id.tv_chat_room_keep_room;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_chat_room_keep_room, constraintLayoutInflate) != null) {
                                    i = R.id.tv_chat_room_report;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_chat_room_report, constraintLayoutInflate) != null) {
                                        return new imdkhjlx(constraintLayoutInflate, viewIcdkqoxt, imageButtonIcdkqoxt, imageButtonIcdkqoxt2, imageButtonIcdkqoxt3);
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

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        window.setLayout((int) ((255.0f * adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDisplayMetrics().density) + 0.5f), -1);
    }
}