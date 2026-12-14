package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.vmnepjlt;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.playresource.AnimTypeEnum;
import com.example.common.widget.playresource.PlayAnimType;
import com.example.common.widget.playresource.RoomPlayResourceView;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.bean.msgattachments.VoiceRoomActProgressAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.VoiceRoomActLevelAdapter;
import com.voiceroom.ui.adapter.VoiceRoomActPrizeAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.voiceroomAc.VoiceRoomActViewModel;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Triple;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import rcmqpgjt.vdneqflu;
import rykwsojt.cmdkqsjb;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 * Key Role Branches:
 *   - L658 [Audio vs Video Room]: if (((com.voiceroom.bean.ircmdwst) it2.next()).cmnpsoju) {
 *   - L690 [Audio vs Video Room]: if (((com.voiceroom.bean.ircmdwst) it2.next()).cmnpsoju) {
 */

public final class VoiceRoomActDialogFragment extends BaseDialogFragment<cmdkqsjb> {
    public List<vdneqflu.cmnpsoju> cdhnwfbx;
    public String ihpsofjb;
    public Triple<String, String, String> rachnptu;
    public final ArrayList rmdnweqx;
    public String rmykpgbt;
    public AnimationDrawable vrmdykex;
    public String vryhnwqf;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ameqpsol ivramyku = new ameqpsol(this);
    public final List<Integer> adhwqgfj = kotlin.collections.rachnptu.adhwqgfj(R.mipmap.voiceroom_act_thumb1, R.mipmap.voiceroom_act_thumb2, R.mipmap.voiceroom_act_thumb3, R.mipmap.voiceroom_act_thumb4, R.mipmap.voiceroom_act_thumb5);
    public final ColorDrawable ikhwpfjl = new ColorDrawable();
    public final VoiceRoomActLevelAdapter irdyhqob = new VoiceRoomActLevelAdapter();
    public final VoiceRoomActPrizeAdapter cmdkheqj = new VoiceRoomActPrizeAdapter();
    public int vrdkhpbx = -1;

    public static final class ameqpsol implements kotlin.rayksgxt<VoiceRoomActViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomActViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceroomAc.VoiceRoomActViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomActViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomActViewModel voiceRoomActViewModel = this.rayksgxt;
            if (voiceRoomActViewModel != null) {
                return voiceRoomActViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomActViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$special$$inlined$voiceRoomActivityViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r1;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r1;
            return r1;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class cmnpsoju implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static final class vmkneqpo extends RecyclerView.OnScrollListener {
        public final /* synthetic */ VoiceRoomActDialogFragment cmnpsoju;
        public final /* synthetic */ LinearSnapHelper vmkneqpo;

        public vmkneqpo(LinearSnapHelper linearSnapHelper, VoiceRoomActDialogFragment voiceRoomActDialogFragment) {
            this.vmkneqpo = linearSnapHelper;
            this.cmnpsoju = voiceRoomActDialogFragment;
        }

        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            int position;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.cdhnwfbx.rayksgxt(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = layoutManager;
                View viewFindSnapView = this.vmkneqpo.findSnapView(linearLayoutManager);
                if (viewFindSnapView == null || (position = linearLayoutManager.getPosition(viewFindSnapView)) == -1) {
                    return;
                }
                VoiceRoomActDialogFragment voiceRoomActDialogFragment = this.cmnpsoju;
                if (position != voiceRoomActDialogFragment.vrdkhpbx) {
                    voiceRoomActDialogFragment.vrdkhpbx = position;
                    voiceRoomActDialogFragment.ircdkpjt(position);
                    voiceRoomActDialogFragment.vcdkgjlt().irdyhqob(position, false);
                }
            }
        }
    }

    public VoiceRoomActDialogFragment() {
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        this.rmdnweqx = kotlin.collections.rachnptu.ikhwpfjl(new com.voiceroom.bean.ircmdwst(R.mipmap.voiceroom_rocket1, false, null, str, 12, null), new com.voiceroom.bean.ircmdwst(R.mipmap.voiceroom_rocket2, false, str, str2, 12, null), new com.voiceroom.bean.ircmdwst(R.mipmap.voiceroom_rocket3, false, str2, str3, 12, null), new com.voiceroom.bean.ircmdwst(R.mipmap.voiceroom_rocket4, false, str3, str4, 12, null), new com.voiceroom.bean.ircmdwst(R.mipmap.voiceroom_rocket5, false, str4, null, 12, null));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    public static final void mdkepoxu(final VoiceRoomActDialogFragment voiceRoomActDialogFragment, final vdneqflu.vmkneqpo vmkneqpoVar) {
        String strVmkneqpo;
        String strVmkneqpo2;
        String strAdhwqgfj = vmkneqpoVar.adhwqgfj();
        if (strAdhwqgfj == null) {
            strAdhwqgfj = "0";
        }
        int iIntValue = new BigDecimal(strAdhwqgfj).intValue();
        boolean zIrdyhqob = vmkneqpoVar.irdyhqob();
        hnqsgjbt.adhwqgfj(((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).rayksgxt, zIrdyhqob);
        hnqsgjbt.adhwqgfj(((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).vrdkhpbx, !zIrdyhqob);
        if (zIrdyhqob) {
            List listVrmdykex = vmkneqpoVar.vrmdykex();
            String strVmkneqpo3 = null;
            if (listVrmdykex == null) {
                strVmkneqpo = null;
            } else {
                vdneqflu.ameqpsol ameqpsolVar = (vdneqflu.ameqpsol) (kotlin.collections.rachnptu.ivramyku(listVrmdykex) >= 0 ? listVrmdykex.get(0) : null);
                if (ameqpsolVar != null) {
                    strVmkneqpo = ameqpsolVar.vmkneqpo();
                } else {
                    strVmkneqpo = null;
                }
            }
            List listVrmdykex2 = vmkneqpoVar.vrmdykex();
            if (listVrmdykex2 == null) {
                strVmkneqpo2 = null;
            } else {
                vdneqflu.ameqpsol ameqpsolVar2 = (vdneqflu.ameqpsol) (1 <= kotlin.collections.rachnptu.ivramyku(listVrmdykex2) ? listVrmdykex2.get(1) : null);
                if (ameqpsolVar2 != null) {
                    strVmkneqpo2 = ameqpsolVar2.vmkneqpo();
                } else {
                    strVmkneqpo2 = null;
                }
            }
            List listVrmdykex3 = vmkneqpoVar.vrmdykex();
            if (listVrmdykex3 != null) {
                vdneqflu.ameqpsol ameqpsolVar3 = (vdneqflu.ameqpsol) (2 <= kotlin.collections.rachnptu.ivramyku(listVrmdykex3) ? listVrmdykex3.get(2) : null);
                if (ameqpsolVar3 != null) {
                    strVmkneqpo3 = ameqpsolVar3.vmkneqpo();
                }
            }
            Triple<String, String, String> triple = new Triple<>(strVmkneqpo, strVmkneqpo2, strVmkneqpo3);
            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomActDialogFragment.rachnptu, triple)) {
                voiceRoomActDialogFragment.rachnptu = triple;
                float f = 100;
                float f2 = 125;
                com.example.common.utils.myweqsfj.ihpsofjb(((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).ikhwpfjl, strVmkneqpo, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f2));
                com.example.common.utils.myweqsfj.ihpsofjb(((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).vrmdykex, strVmkneqpo2, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f2));
                com.example.common.utils.myweqsfj.ihpsofjb(((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).irdyhqob, strVmkneqpo3, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f2));
            }
        } else {
            List<vdneqflu.cmnpsoju> listIkhwpfjl = vmkneqpoVar.ikhwpfjl();
            if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomActDialogFragment.cdhnwfbx, listIkhwpfjl)) {
                voiceRoomActDialogFragment.cdhnwfbx = listIkhwpfjl;
                voiceRoomActDialogFragment.cmdkheqj.vmnepjlt(listIkhwpfjl);
            }
        }
        String strRmykpgbt = acdywgoj.rayksgxt.rmykpgbt("LV", vmkneqpoVar.cmnpsoju());
        if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomActDialogFragment.vryhnwqf, strRmykpgbt)) {
            voiceRoomActDialogFragment.vryhnwqf = strRmykpgbt;
            ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).ircmdwst.setText(strRmykpgbt);
        }
        voiceRoomActDialogFragment.dkqsgfxu(iIntValue, vmkneqpoVar.vmkneqpo(), vmkneqpoVar.ameqpsol(), vmkneqpoVar.adhwqgfj());
        voiceRoomActDialogFragment.ircdkpjt(vmkneqpoVar.vmkneqpo);
        ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).ihpsofjb.post(new Runnable() { // from class: com.voiceroom.ui.dialog.rmykpgbt
            public final void run() {
                VoiceRoomActDialogFragment.vrahqpbl(this.rayksgxt, vmkneqpoVar);
            }
        });
        if (iIntValue == 0 || iIntValue == 100) {
            ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).rmykpgbt.setThumb(voiceRoomActDialogFragment.ikhwpfjl);
        } else {
            SeekBar seekBar = ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).rmykpgbt;
            int iIntValue2 = ((Number) voiceRoomActDialogFragment.adhwqgfj.get(vmkneqpoVar.vmkneqpo)).intValue();
            ConstraintLayout constraintLayout = ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).vmkneqpo;
            WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
            seekBar.setThumb(com.example.common.utils.cmdkheqj.vmkneqpo(iIntValue2, vmnepjlt.rayksgxt.rayksgxt(constraintLayout) == 1));
        }
        String strVrmdykex = StringExtKt.vrmdykex(vmkneqpoVar.rayksgxt());
        String strIvramyku = vmkneqpoVar.ivramyku();
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomActDialogFragment.rmykpgbt, strVrmdykex) && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(voiceRoomActDialogFragment.ihpsofjb, strIvramyku)) {
            return;
        }
        voiceRoomActDialogFragment.rmykpgbt = strVrmdykex;
        voiceRoomActDialogFragment.ihpsofjb = strIvramyku;
        hnqsgjbt.adhwqgfj(((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).cmnpsoju, false);
        ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).cmnpsoju.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).cmnpsoju.setPlayLoop(Integer.MAX_VALUE);
        RoomPlayResourceView roomPlayResourceView = ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).cmnpsoju;
        AnimTypeEnum.adhwqgfj.getClass();
        roomPlayResourceView.ameqpsol(new com.example.common.widget.playresource.cmnpsoju(strVrmdykex, AnimTypeEnum.vmkneqpo.vmkneqpo(strIvramyku), PlayAnimType.vrmdykex, (rayhgolt.cmnpsoju) null, 8, (kotlin.jvm.internal.rmykpgbt) null));
    }

    public static void vrahqpbl(VoiceRoomActDialogFragment voiceRoomActDialogFragment, vdneqflu.vmkneqpo bean) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(bean, "$bean");
        ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).ihpsofjb.scrollToPosition(bean.vmkneqpo);
    }

    public final void bindData() {
        String strVmnepjlt;
        SeekBar seekBar = ((cmdkqsjb) ((BaseDialogFragment) this).mBinding).rmykpgbt;
        seekBar.setEnabled(false);
        AnimationDrawable thumb = seekBar.getThumb();
        AnimationDrawable animationDrawable = thumb instanceof AnimationDrawable ? thumb : null;
        this.vrmdykex = animationDrawable;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        RecyclerView recyclerView = ((cmdkqsjb) ((BaseDialogFragment) this).mBinding).ihpsofjb;
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        linearSnapHelper.attachToRecyclerView(((cmdkqsjb) ((BaseDialogFragment) this).mBinding).ihpsofjb);
        VoiceRoomActLevelAdapter voiceRoomActLevelAdapter = this.irdyhqob;
        recyclerView.setAdapter(voiceRoomActLevelAdapter);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setItemViewCacheSize(5);
        recyclerView.addOnScrollListener(new vmkneqpo(linearSnapHelper, this));
        voiceRoomActLevelAdapter.vmnepjlt(this.rmdnweqx);
        RecyclerView recyclerView2 = ((cmdkqsjb) ((BaseDialogFragment) this).mBinding).vrdkhpbx;
        recyclerView2.setOverScrollMode(2);
        recyclerView2.setLayoutManager(new GridLayoutManager(requireContext(), 2, 0, false));
        recyclerView2.setAdapter(this.cmdkheqj);
        vcdkgjlt().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                long jLongValue = l.longValue() % ((long) 86400);
                long j = 3600;
                long j2 = jLongValue / j;
                long j3 = jLongValue % j;
                long j4 = 60;
                TextView textView = ((cmdkqsjb) ((BaseDialogFragment) VoiceRoomActDialogFragment.this).mBinding).rachnptu;
                acdywgoj.rayksgxt.neqsfblt(new Object[]{String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1)), String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 / j4)}, 1)), String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 % j4)}, 1))}, 3, StringExtKt.rayksgxt(R.string.voiceroom_text_reward_time_down), textView);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<vdneqflu.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vdneqflu.vmkneqpo vmkneqpoVar) {
                vdneqflu.vmkneqpo it = vmkneqpoVar;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                VoiceRoomActDialogFragment.mdkepoxu(VoiceRoomActDialogFragment.this, it);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends vdneqflu.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vdneqflu.vmkneqpo> list) {
                List<? extends vdneqflu.vmkneqpo> list2 = list;
                VoiceRoomActDialogFragment voiceRoomActDialogFragment = VoiceRoomActDialogFragment.this;
                ArrayList arrayList = voiceRoomActDialogFragment.rmdnweqx;
                if (list2 != null) {
                    int i = 0;
                    for (Object obj : (Iterable) list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            kotlin.collections.rachnptu.irdyhqob();
                            throw null;
                        }
                        vdneqflu.vmkneqpo vmkneqpoVar = (vdneqflu.vmkneqpo) obj;
                        if (i < arrayList.size()) {
                            arrayList.set(i, new com.voiceroom.bean.ircmdwst(((com.voiceroom.bean.ircmdwst) arrayList.get(i)).vmkneqpo, ((com.voiceroom.bean.ircmdwst) arrayList.get(i)).cmnpsoju, vmkneqpoVar.rayksgxt(), vmkneqpoVar.ivramyku()));
                        }
                        i = i2;
                    }
                }
                voiceRoomActDialogFragment.irdyhqob.notifyItemRangeChanged(0, arrayList.size());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().rmykpgbt.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomActProgressAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment.bindData.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomActProgressAttachment.vmkneqpo vmkneqpoVar) {
                VoiceRoomActProgressAttachment.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                VoiceRoomActDialogFragment voiceRoomActDialogFragment = VoiceRoomActDialogFragment.this;
                if (voiceRoomActDialogFragment.vcdkgjlt().cmdkheqj >= 0) {
                    Integer numRayksgxt = vmkneqpoVar2.rayksgxt();
                    int i = voiceRoomActDialogFragment.vcdkgjlt().cmdkheqj;
                    if (numRayksgxt != null && numRayksgxt.intValue() == i) {
                        String strAmeqpsol = vmkneqpoVar2.ameqpsol();
                        if (strAmeqpsol == null) {
                            strAmeqpsol = "0";
                        }
                        voiceRoomActDialogFragment.dkqsgfxu(new BigDecimal(strAmeqpsol).intValue(), vmkneqpoVar2.vmkneqpo(), vmkneqpoVar2.cmnpsoju(), vmkneqpoVar2.ameqpsol());
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        VoiceRoomActViewModel voiceRoomActViewModelVcdkgjlt = vcdkgjlt();
        VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) this.rayksgxt.getValue()).adhwqgfj.rayksgxt();
        if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null) {
            strVmnepjlt = "";
        }
        voiceRoomActViewModelVcdkgjlt.cmdkheqj(strVmnepjlt);
        vknwsglu();
    }

    public final void dkqsgfxu(int i, String str, String str2, String str3) {
        ((cmdkqsjb) ((BaseDialogFragment) this).mBinding).rmykpgbt.setProgress(i);
        ((cmdkqsjb) ((BaseDialogFragment) this).mBinding).vryhnwqf.setText(str + "/" + str2 + " " + str3 + "%");
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_act, viewGroup, false);
        int i = R.id.anim_top_rocket;
        RoomPlayResourceView roomPlayResourceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.anim_top_rocket, constraintLayoutInflate);
        if (roomPlayResourceViewIcdkqoxt != null) {
            i = R.id.cl_act_ranking;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_act_ranking, constraintLayoutInflate) != null) {
                i = R.id.cl_act_ranking_bg;
                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_act_ranking_bg, constraintLayoutInflate);
                if (viewIcdkqoxt != null) {
                    i = R.id.cl_act_ranking_group;
                    Group groupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_act_ranking_group, constraintLayoutInflate);
                    if (groupIcdkqoxt != null) {
                        i = R.id.fl_bottom;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_bottom, constraintLayoutInflate) != null) {
                            i = R.id.iv_act_close;
                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_act_close, constraintLayoutInflate);
                            if (imageViewIcdkqoxt != null) {
                                i = R.id.iv_act_rules;
                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_act_rules, constraintLayoutInflate);
                                if (imageViewIcdkqoxt2 != null) {
                                    i = R.id.iv_bg_light;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_bg_light, constraintLayoutInflate) != null) {
                                        i = R.id.iv_ranking_avatar1;
                                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_avatar1, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt3 != null) {
                                            i = R.id.iv_ranking_avatar2;
                                            ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_avatar2, constraintLayoutInflate);
                                            if (imageViewIcdkqoxt4 != null) {
                                                i = R.id.iv_ranking_avatar3;
                                                ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_ranking_avatar3, constraintLayoutInflate);
                                                if (imageViewIcdkqoxt5 != null) {
                                                    i = R.id.iv_top_last;
                                                    ImageView imageViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_top_last, constraintLayoutInflate);
                                                    if (imageViewIcdkqoxt6 != null) {
                                                        i = R.id.iv_top_next;
                                                        ImageView imageViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_top_next, constraintLayoutInflate);
                                                        if (imageViewIcdkqoxt7 != null) {
                                                            i = R.id.progressbar;
                                                            SeekBar seekBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.progressbar, constraintLayoutInflate);
                                                            if (seekBarIcdkqoxt != null) {
                                                                i = R.id.rv_level;
                                                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_level, constraintLayoutInflate);
                                                                if (recyclerViewIcdkqoxt != null) {
                                                                    i = R.id.rv_prize;
                                                                    RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_prize, constraintLayoutInflate);
                                                                    if (recyclerViewIcdkqoxt2 != null) {
                                                                        i = R.id.tv_progress;
                                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_progress, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt != null) {
                                                                            i = R.id.tv_record;
                                                                            ImageView imageViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_record, constraintLayoutInflate);
                                                                            if (imageViewIcdkqoxt8 != null) {
                                                                                i = R.id.tv_reset_time_down;
                                                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_reset_time_down, constraintLayoutInflate);
                                                                                if (textViewIcdkqoxt2 != null) {
                                                                                    i = R.id.tv_send_gift_desc;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_send_gift_desc, constraintLayoutInflate) != null) {
                                                                                        i = R.id.tv_top_level;
                                                                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_top_level, constraintLayoutInflate);
                                                                                        if (textViewIcdkqoxt3 != null) {
                                                                                            return new cmdkqsjb(constraintLayoutInflate, roomPlayResourceViewIcdkqoxt, viewIcdkqoxt, groupIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, imageViewIcdkqoxt5, imageViewIcdkqoxt6, imageViewIcdkqoxt7, seekBarIcdkqoxt, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, textViewIcdkqoxt, imageViewIcdkqoxt8, textViewIcdkqoxt2, textViewIcdkqoxt3);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt(int i) {
        VoiceRoomActLevelAdapter voiceRoomActLevelAdapter = this.irdyhqob;
        List list = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomActLevelAdapter).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "levelAdapter.data");
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((com.voiceroom.bean.ircmdwst) it.next()).cmnpsoju) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == i) {
            return;
        }
        if (i2 >= 0 && i2 < ((com.chad.library.adapter.base.vmkneqpo) voiceRoomActLevelAdapter).neqsfblt.size()) {
            ((com.voiceroom.bean.ircmdwst) ((com.chad.library.adapter.base.vmkneqpo) voiceRoomActLevelAdapter).neqsfblt.get(i2)).cmnpsoju = false;
            voiceRoomActLevelAdapter.notifyItemChanged(i2, "select_state");
        }
        if (i < 0 || i >= ((com.chad.library.adapter.base.vmkneqpo) voiceRoomActLevelAdapter).neqsfblt.size()) {
            return;
        }
        ((com.voiceroom.bean.ircmdwst) ((com.chad.library.adapter.base.vmkneqpo) voiceRoomActLevelAdapter).neqsfblt.get(i)).cmnpsoju = true;
        voiceRoomActLevelAdapter.notifyItemChanged(i, "select_state");
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.style_no_background);
    }

    public final void onDestroyView() {
        AnimationDrawable animationDrawable = this.vrmdykex;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        super.onDestroyView();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final VoiceRoomActViewModel vcdkgjlt() {
        return (VoiceRoomActViewModel) this.ivramyku.getValue();
    }

    public final void vknwsglu() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkqsjb) ((BaseDialogFragment) this).mBinding).adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
                if (str == null) {
                    str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
                    Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
                    if (context == null) {
                        kotlin.jvm.internal.cdhnwfbx.vrdkhpbx("sContext");
                        throw null;
                    }
                    SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
                    String string = sharedPreferences.getString("Base_H5_INAPP_Url", str);
                    if (string != null) {
                        str = string;
                    }
                    com.example.module_net.http.vmkneqpo.cmnpsoju = str;
                }
                cmpsfbxt.vrmdykex.vryhnwqf("/module_common/activity/h5web", "title", "", "url", str.concat("rules/rocket-activity.html"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkqsjb) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkqsjb) ((BaseDialogFragment) this).mBinding).cdhnwfbx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmnepjlt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomActDialogFragment voiceRoomActDialogFragment = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) voiceRoomActDialogFragment.rayksgxt.getValue()).adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean == null || (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) == null) {
                    strVmnepjlt = "";
                }
                ((DialogFragment) cmnpsoju.cmdkheqj("/module_voiceroom/dialog/reward_details", "roomId", strVmnepjlt, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(voiceRoomActDialogFragment.getChildFragmentManager(), new PropertyReference1Impl() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$initListener$3.1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.rmdnweqx
                    public final Object get(Object obj) {
                        return obj.getClass();
                    }
                }.toString());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkqsjb) ((BaseDialogFragment) this).mBinding).cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomActDialogFragment voiceRoomActDialogFragment = this.rayksgxt;
                List list = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomActDialogFragment.irdyhqob).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "levelAdapter.data");
                Iterator it2 = list.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((com.voiceroom.bean.ircmdwst) it2.next()).cmnpsoju) { // [ROLE: Audio vs Video Room]
                        break;
                    }
                    i++;
                }
                if (i > 0) {
                    ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).ihpsofjb.smoothScrollToPosition(i - 1);
                } else {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(voiceRoomActDialogFragment.getString(R.string.voiceroom_tips_no_more));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((cmdkqsjb) ((BaseDialogFragment) this).mBinding).rmdnweqx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomActDialogFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomActDialogFragment voiceRoomActDialogFragment = this.rayksgxt;
                List list = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomActDialogFragment.irdyhqob).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "levelAdapter.data");
                Iterator it2 = list.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((com.voiceroom.bean.ircmdwst) it2.next()).cmnpsoju) { // [ROLE: Audio vs Video Room]
                        break;
                    }
                    i++;
                }
                if (i < 0 || i >= voiceRoomActDialogFragment.irdyhqob.getItemCount() - 1) {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(voiceRoomActDialogFragment.getString(R.string.voiceroom_tips_no_more));
                } else {
                    ((cmdkqsjb) ((BaseDialogFragment) voiceRoomActDialogFragment).mBinding).ihpsofjb.smoothScrollToPosition(i + 1);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}