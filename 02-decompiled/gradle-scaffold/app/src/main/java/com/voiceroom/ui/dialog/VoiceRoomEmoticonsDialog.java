package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.viewpager.widget.ViewPager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.net.retrofit.bean.EmoticonsResponse;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.fragment.VoiceRoomEmoticonsFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomEmoticonsViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rykwsojt.vradeblt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomEmoticonsDialog extends BaseDialogFragment<vradeblt> {
    public vmkneqpo adhwqgfj;
    public final ameqpsol rayksgxt = new ameqpsol(this);
    public final ArrayList<Fragment> ivramyku = new ArrayList<>();

    public static final class ameqpsol implements kotlin.rayksgxt<VoiceRoomEmoticonsViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomEmoticonsViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomEmoticonsViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomEmoticonsViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomEmoticonsViewModel voiceRoomEmoticonsViewModel = this.rayksgxt;
            if (voiceRoomEmoticonsViewModel != null) {
                return voiceRoomEmoticonsViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomEmoticonsViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEmoticonsDialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo() {
        }
    }

    public static final void iadhwegf(VoiceRoomEmoticonsDialog voiceRoomEmoticonsDialog, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ArrayList<Fragment> arrayList2 = voiceRoomEmoticonsDialog.ivramyku;
            if (!zHasNext) {
                ViewPager viewPager = ((vradeblt) ((BaseDialogFragment) voiceRoomEmoticonsDialog).mBinding).ivramyku;
                FragmentManager childFragmentManager = voiceRoomEmoticonsDialog.getChildFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                viewPager.setAdapter(new rdynqpgu.rayksgxt(childFragmentManager, arrayList2));
                vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(voiceRoomEmoticonsDialog.getContext());
                vmkneqpoVar.setAdjustMode(false);
                vmkneqpoVar.setAdapter(new ihpsofjb(voiceRoomEmoticonsDialog, arrayList));
                ((vradeblt) ((BaseDialogFragment) voiceRoomEmoticonsDialog).mBinding).ameqpsol.setNavigator(vmkneqpoVar);
                vradeblt vradebltVar = (vradeblt) ((BaseDialogFragment) voiceRoomEmoticonsDialog).mBinding;
                vradebltVar.ivramyku.cmnpsoju(new com.voiceroom.widgets.ihpsofjb(vradebltVar.ameqpsol));
                return;
            }
            EmoticonsResponse emoticonsResponse = (EmoticonsResponse) it.next();
            VoiceRoomEmoticonsFragment voiceRoomEmoticonsFragment = new VoiceRoomEmoticonsFragment();
            voiceRoomEmoticonsFragment.irdyhqob = voiceRoomEmoticonsDialog.adhwqgfj;
            Bundle bundle = new Bundle();
            bundle.putSerializable("emoticonsList", emoticonsResponse.cmnpsoju());
            voiceRoomEmoticonsFragment.setArguments(bundle);
            arrayList2.add(voiceRoomEmoticonsFragment);
        }
    }

    public final void bindData() {
        ameqpsol ameqpsolVar = this.rayksgxt;
        ((VoiceRoomEmoticonsViewModel) ameqpsolVar.getValue()).irdyhqob();
        this.adhwqgfj = new vmkneqpo();
        ((VoiceRoomEmoticonsViewModel) ameqpsolVar.getValue()).adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<ArrayList<EmoticonsResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEmoticonsDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ArrayList<EmoticonsResponse> arrayList) {
                ArrayList<EmoticonsResponse> arrayList2 = arrayList;
                if (arrayList2 != null) {
                    VoiceRoomEmoticonsDialog.iadhwegf(VoiceRoomEmoticonsDialog.this, arrayList2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((vradeblt) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomEmoticonsDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomEmoticonsDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_emoticons, (ViewGroup) null, false);
        int i = R.id.bg_blur_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.cl_dialog;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog, constraintLayoutInflate) != null) {
                i = R.id.cl_emoticons_list;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_emoticons_list, constraintLayoutInflate) != null) {
                    i = R.id.mi_emoticons_list;
                    MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_emoticons_list, constraintLayoutInflate);
                    if (magicIndicatorIcdkqoxt != null) {
                        i = R.id.view_out_side;
                        View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_out_side, constraintLayoutInflate);
                        if (viewIcdkqoxt2 != null) {
                            i = R.id.vp_emoticons_list;
                            ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_emoticons_list, constraintLayoutInflate);
                            if (viewPagerIcdkqoxt != null) {
                                return new vradeblt(viewIcdkqoxt, viewIcdkqoxt2, constraintLayoutInflate, viewPagerIcdkqoxt, magicIndicatorIcdkqoxt);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void onDestroyView() {
        super.onDestroyView();
        try {
            ((vradeblt) ((BaseDialogFragment) this).mBinding).ivramyku.setAdapter((iamdwpsu.vmkneqpo) null);
            this.ivramyku.clear();
            this.adhwqgfj = null;
            ((vradeblt) ((BaseDialogFragment) this).mBinding).ameqpsol.setNavigator(null);
        } catch (Exception unused) {
        }
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(com.example.common.utils.ikhwpfjl.ameqpsol(), -1);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}