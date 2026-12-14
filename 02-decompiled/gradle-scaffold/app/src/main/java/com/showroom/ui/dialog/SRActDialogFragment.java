package com.showroom.ui.dialog;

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
import androidx.fragment.app.FragmentActivity;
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
import com.example.common.utils.myweqsfj;
import com.example.common.widget.playresource.AnimTypeEnum;
import com.example.common.widget.playresource.PlayAnimType;
import com.example.common.widget.playresource.RoomPlayResourceView;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.bean.SRActLevelBean;
import com.showroom.services.dispatcher.attachment.SRRoomActProgressAttachment;
import com.showroom.ui.adapter.SRActLevelAdapter;
import com.showroom.ui.adapter.SRActPrizeAdapter;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import com.showroom.ui.viewmodel.floating.SRActViewModel;
import dykhpgtu.ivacdwgj;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Triple;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import rcmqpgjt.vdneqflu;

public final class SRActDialogFragment extends BaseDialogFragment<ivacdwgj> {
    public List<vdneqflu.cmnpsoju> cdhnwfbx;
    public String ihpsofjb;
    public Triple<String, String, String> rachnptu;
    public final ArrayList rmdnweqx;
    public String rmykpgbt;
    public AnimationDrawable vrmdykex;
    public String vryhnwqf;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRActDialogFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRActDialogFragment$special$$inlined$activityViewModels$default$2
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
    public final List<Integer> adhwqgfj = rachnptu.adhwqgfj(R.mipmap.showroom_act_thumb1, R.mipmap.showroom_act_thumb2, R.mipmap.showroom_act_thumb3, R.mipmap.showroom_act_thumb4, R.mipmap.showroom_act_thumb5);
    public final ColorDrawable ikhwpfjl = new ColorDrawable();
    public final SRActLevelAdapter irdyhqob = new SRActLevelAdapter();
    public final SRActPrizeAdapter cmdkheqj = new SRActPrizeAdapter();
    public int vrdkhpbx = -1;

    public static final class ameqpsol implements kotlin.rayksgxt<SRActViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SRActViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.showroom.ui.viewmodel.floating.SRActViewModel, com.showroom.ui.viewmodel.showroom.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SRActViewModel getValue() {
            FragmentActivity fragmentActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
            SRActViewModel sRActViewModel = this.rayksgxt;
            if (sRActViewModel != null) {
                return sRActViewModel;
            }
            cmhnepox viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            cdhnwfbx.ivramyku(viewModelStore, "activity.viewModelStore");
            icmykgfx.cmnpsoju defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            cdhnwfbx.ivramyku(defaultViewModelProviderFactory, "activity.defaultViewModelProviderFactory");
            ?? r0 = (com.showroom.ui.viewmodel.showroom.vmkneqpo) new icmykgfx(viewModelStore, defaultViewModelProviderFactory, (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SRActViewModel.class);
            r0.ivramyku();
            this.rayksgxt = r0;
            return r0;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo extends RecyclerView.OnScrollListener {
        public final /* synthetic */ SRActDialogFragment cmnpsoju;
        public final /* synthetic */ LinearSnapHelper vmkneqpo;

        public vmkneqpo(LinearSnapHelper linearSnapHelper, SRActDialogFragment sRActDialogFragment) {
            this.vmkneqpo = linearSnapHelper;
            this.cmnpsoju = sRActDialogFragment;
        }

        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            int position;
            cdhnwfbx.adhwqgfj(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            if (i != 0) {
                return;
            }
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            cdhnwfbx.rayksgxt(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = layoutManager;
            View viewFindSnapView = this.vmkneqpo.findSnapView(linearLayoutManager);
            if (viewFindSnapView == null || (position = linearLayoutManager.getPosition(viewFindSnapView)) == -1) {
                return;
            }
            SRActDialogFragment sRActDialogFragment = this.cmnpsoju;
            if (position != sRActDialogFragment.vrdkhpbx) {
                sRActDialogFragment.vrdkhpbx = position;
                sRActDialogFragment.ircdkpjt(position);
                sRActDialogFragment.vcdkgjlt().adhwqgfj(position, false);
            }
        }
    }

    public SRActDialogFragment() {
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        this.rmdnweqx = rachnptu.ikhwpfjl(new SRActLevelBean(R.mipmap.showroom_rocket1, false, null, str, 12, null), new SRActLevelBean(R.mipmap.showroom_rocket1, false, str, str2, 12, null), new SRActLevelBean(R.mipmap.showroom_rocket1, false, str2, str3, 12, null), new SRActLevelBean(R.mipmap.showroom_rocket1, false, str3, str4, 12, null), new SRActLevelBean(R.mipmap.showroom_rocket1, false, str4, null, 12, null));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    public static final void mdkepoxu(SRActDialogFragment sRActDialogFragment, vdneqflu.vmkneqpo vmkneqpoVar) {
        String strVmkneqpo;
        String strVmkneqpo2;
        String strAdhwqgfj = vmkneqpoVar.adhwqgfj();
        if (strAdhwqgfj == null) {
            strAdhwqgfj = "0";
        }
        int iIntValue = new BigDecimal(strAdhwqgfj).intValue();
        boolean zIrdyhqob = vmkneqpoVar.irdyhqob();
        hnqsgjbt.adhwqgfj(((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).rayksgxt, zIrdyhqob);
        hnqsgjbt.adhwqgfj(((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).vrdkhpbx, !zIrdyhqob);
        if (zIrdyhqob) {
            List listVrmdykex = vmkneqpoVar.vrmdykex();
            String strVmkneqpo3 = null;
            if (listVrmdykex == null) {
                strVmkneqpo = null;
            } else {
                vdneqflu.ameqpsol ameqpsolVar = (vdneqflu.ameqpsol) (rachnptu.ivramyku(listVrmdykex) >= 0 ? listVrmdykex.get(0) : null);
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
                vdneqflu.ameqpsol ameqpsolVar2 = (vdneqflu.ameqpsol) (1 <= rachnptu.ivramyku(listVrmdykex2) ? listVrmdykex2.get(1) : null);
                if (ameqpsolVar2 != null) {
                    strVmkneqpo2 = ameqpsolVar2.vmkneqpo();
                } else {
                    strVmkneqpo2 = null;
                }
            }
            List listVrmdykex3 = vmkneqpoVar.vrmdykex();
            if (listVrmdykex3 != null) {
                vdneqflu.ameqpsol ameqpsolVar3 = (vdneqflu.ameqpsol) (2 <= rachnptu.ivramyku(listVrmdykex3) ? listVrmdykex3.get(2) : null);
                if (ameqpsolVar3 != null) {
                    strVmkneqpo3 = ameqpsolVar3.vmkneqpo();
                }
            }
            Triple<String, String, String> triple = new Triple<>(strVmkneqpo, strVmkneqpo2, strVmkneqpo3);
            if (!cdhnwfbx.vmkneqpo(sRActDialogFragment.rachnptu, triple)) {
                sRActDialogFragment.rachnptu = triple;
                float f = 100;
                float f2 = 125;
                myweqsfj.ihpsofjb(((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).ikhwpfjl, strVmkneqpo, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f2));
                myweqsfj.ihpsofjb(((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).vrmdykex, strVmkneqpo2, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f2));
                myweqsfj.ihpsofjb(((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).irdyhqob, strVmkneqpo3, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f2));
            }
        } else {
            List<vdneqflu.cmnpsoju> listIkhwpfjl = vmkneqpoVar.ikhwpfjl();
            if (!cdhnwfbx.vmkneqpo(sRActDialogFragment.cdhnwfbx, listIkhwpfjl)) {
                sRActDialogFragment.cdhnwfbx = listIkhwpfjl;
                sRActDialogFragment.cmdkheqj.vmnepjlt(listIkhwpfjl);
            }
        }
        String strRmykpgbt = acdywgoj.rayksgxt.rmykpgbt("LV", vmkneqpoVar.cmnpsoju());
        if (!cdhnwfbx.vmkneqpo(sRActDialogFragment.vryhnwqf, strRmykpgbt)) {
            sRActDialogFragment.vryhnwqf = strRmykpgbt;
            ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).ircmdwst.setText(strRmykpgbt);
        }
        sRActDialogFragment.dkqsgfxu(iIntValue, vmkneqpoVar.vmkneqpo(), vmkneqpoVar.ameqpsol(), vmkneqpoVar.adhwqgfj());
        sRActDialogFragment.ircdkpjt(vmkneqpoVar.vmkneqpo);
        ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).ihpsofjb.post(new com.netease.nimlib.net.trace.vmkneqpo(9, sRActDialogFragment, vmkneqpoVar));
        if (iIntValue == 0 || iIntValue == 100) {
            ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).rmykpgbt.setThumb(sRActDialogFragment.ikhwpfjl);
        } else {
            SeekBar seekBar = ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).rmykpgbt;
            int iIntValue2 = ((Number) sRActDialogFragment.adhwqgfj.get(vmkneqpoVar.vmkneqpo)).intValue();
            ConstraintLayout constraintLayout = ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).vmkneqpo;
            WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
            seekBar.setThumb(com.example.common.utils.cmdkheqj.vmkneqpo(iIntValue2, vmnepjlt.rayksgxt.rayksgxt(constraintLayout) == 1));
        }
        String strVrmdykex = StringExtKt.vrmdykex(vmkneqpoVar.rayksgxt());
        String strIvramyku = vmkneqpoVar.ivramyku();
        if (cdhnwfbx.vmkneqpo(sRActDialogFragment.rmykpgbt, strVrmdykex) && cdhnwfbx.vmkneqpo(sRActDialogFragment.ihpsofjb, strIvramyku)) {
            return;
        }
        sRActDialogFragment.rmykpgbt = strVrmdykex;
        sRActDialogFragment.ihpsofjb = strIvramyku;
        hnqsgjbt.adhwqgfj(((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).cmnpsoju, false);
        ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).cmnpsoju.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).cmnpsoju.setPlayLoop(Integer.MAX_VALUE);
        RoomPlayResourceView roomPlayResourceView = ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).cmnpsoju;
        AnimTypeEnum.adhwqgfj.getClass();
        roomPlayResourceView.ameqpsol(new com.example.common.widget.playresource.cmnpsoju(strVrmdykex, AnimTypeEnum.vmkneqpo.vmkneqpo(strIvramyku), PlayAnimType.vrmdykex, (rayhgolt.cmnpsoju) null, 8, (rmykpgbt) null));
    }

    public static void vrahqpbl(SRActDialogFragment sRActDialogFragment, vdneqflu.vmkneqpo bean) {
        cdhnwfbx.adhwqgfj(bean, "$bean");
        ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).ihpsofjb.scrollToPosition(bean.vmkneqpo);
    }

    public final void bindData() {
        String id;
        SeekBar seekBar = ((ivacdwgj) ((BaseDialogFragment) this).mBinding).rmykpgbt;
        seekBar.setEnabled(false);
        AnimationDrawable thumb = seekBar.getThumb();
        AnimationDrawable animationDrawable = thumb instanceof AnimationDrawable ? thumb : null;
        this.vrmdykex = animationDrawable;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        RecyclerView recyclerView = ((ivacdwgj) ((BaseDialogFragment) this).mBinding).ihpsofjb;
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        LinearSnapHelper linearSnapHelper = new LinearSnapHelper();
        linearSnapHelper.attachToRecyclerView(((ivacdwgj) ((BaseDialogFragment) this).mBinding).ihpsofjb);
        SRActLevelAdapter sRActLevelAdapter = this.irdyhqob;
        recyclerView.setAdapter(sRActLevelAdapter);
        recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
        recyclerView.setItemViewCacheSize(5);
        recyclerView.addOnScrollListener(new vmkneqpo(linearSnapHelper, this));
        sRActLevelAdapter.vmnepjlt(this.rmdnweqx);
        RecyclerView recyclerView2 = ((ivacdwgj) ((BaseDialogFragment) this).mBinding).vrdkhpbx;
        recyclerView2.setOverScrollMode(2);
        recyclerView2.setLayoutManager(new GridLayoutManager(requireContext(), 2, 0, false));
        recyclerView2.setAdapter(this.cmdkheqj);
        vcdkgjlt().ivramyku.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment.bindData.4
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
                TextView textView = ((ivacdwgj) ((BaseDialogFragment) SRActDialogFragment.this).mBinding).rachnptu;
                acdywgoj.rayksgxt.neqsfblt(new Object[]{String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2)}, 1)), String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 / j4)}, 1)), String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3 % j4)}, 1))}, 3, StringExtKt.rayksgxt(R.string.text_reward_time_down), textView);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<vdneqflu.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(vdneqflu.vmkneqpo vmkneqpoVar) {
                vdneqflu.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.ivramyku(it, "it");
                SRActDialogFragment.mdkepoxu(SRActDialogFragment.this, it);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends vdneqflu.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vdneqflu.vmkneqpo> list) {
                List<? extends vdneqflu.vmkneqpo> list2 = list;
                SRActDialogFragment sRActDialogFragment = SRActDialogFragment.this;
                ArrayList arrayList = sRActDialogFragment.rmdnweqx;
                if (list2 != null) {
                    int i = 0;
                    for (Object obj : (Iterable) list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            rachnptu.irdyhqob();
                            throw null;
                        }
                        vdneqflu.vmkneqpo vmkneqpoVar = (vdneqflu.vmkneqpo) obj;
                        if (i < arrayList.size()) {
                            arrayList.set(i, new SRActLevelBean(((SRActLevelBean) arrayList.get(i)).getIconId(), ((SRActLevelBean) arrayList.get(i)).isSelect(), vmkneqpoVar.rayksgxt(), vmkneqpoVar.ivramyku()));
                        }
                        i = i2;
                    }
                }
                sRActDialogFragment.irdyhqob.notifyItemRangeChanged(0, arrayList.size());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().rmdnweqx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<SRRoomActProgressAttachment.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment.bindData.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRRoomActProgressAttachment.vmkneqpo vmkneqpoVar) {
                SRRoomActProgressAttachment.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                SRActDialogFragment sRActDialogFragment = SRActDialogFragment.this;
                if (sRActDialogFragment.vcdkgjlt().irdyhqob >= 0) {
                    Integer numRayksgxt = vmkneqpoVar2.rayksgxt();
                    int i = sRActDialogFragment.vcdkgjlt().irdyhqob;
                    if (numRayksgxt != null && numRayksgxt.intValue() == i) {
                        String strAmeqpsol = vmkneqpoVar2.ameqpsol();
                        if (strAmeqpsol == null) {
                            strAmeqpsol = "0";
                        }
                        sRActDialogFragment.dkqsgfxu(new BigDecimal(strAmeqpsol).intValue(), vmkneqpoVar2.vmkneqpo(), vmkneqpoVar2.cmnpsoju(), vmkneqpoVar2.ameqpsol());
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRActViewModel sRActViewModelVcdkgjlt = vcdkgjlt();
        SRCommonRoomInfoBean sRCommonRoomInfoBean = (SRCommonRoomInfoBean) ((ShowRoomViewModel) this.rayksgxt.getValue()).ikhwpfjl.rayksgxt();
        if (sRCommonRoomInfoBean == null || (id = sRCommonRoomInfoBean.getId()) == null) {
            id = "";
        }
        sRActViewModelVcdkgjlt.ikhwpfjl(id);
        vknwsglu();
    }

    public final void dkqsgfxu(int i, String str, String str2, String str3) {
        ((ivacdwgj) ((BaseDialogFragment) this).mBinding).rmykpgbt.setProgress(i);
        ((ivacdwgj) ((BaseDialogFragment) this).mBinding).vryhnwqf.setText(str + "/" + str2 + " " + str3 + "%");
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.showroom_dialog_room_act, viewGroup, false);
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
                                                                                            return new ivacdwgj(constraintLayoutInflate, roomPlayResourceViewIcdkqoxt, viewIcdkqoxt, groupIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, imageViewIcdkqoxt5, imageViewIcdkqoxt6, imageViewIcdkqoxt7, seekBarIcdkqoxt, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2, textViewIcdkqoxt, imageViewIcdkqoxt8, textViewIcdkqoxt2, textViewIcdkqoxt3);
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
        SRActLevelAdapter sRActLevelAdapter = this.irdyhqob;
        List list = ((com.chad.library.adapter.base.vmkneqpo) sRActLevelAdapter).neqsfblt;
        cdhnwfbx.ivramyku(list, "levelAdapter.data");
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((SRActLevelBean) it.next()).isSelect()) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == i) {
            return;
        }
        if (i2 >= 0 && i2 < ((com.chad.library.adapter.base.vmkneqpo) sRActLevelAdapter).neqsfblt.size()) {
            ((SRActLevelBean) ((com.chad.library.adapter.base.vmkneqpo) sRActLevelAdapter).neqsfblt.get(i2)).setSelect(false);
            sRActLevelAdapter.notifyItemChanged(i2, "select_state");
        }
        if (i < 0 || i >= ((com.chad.library.adapter.base.vmkneqpo) sRActLevelAdapter).neqsfblt.size()) {
            return;
        }
        ((SRActLevelBean) ((com.chad.library.adapter.base.vmkneqpo) sRActLevelAdapter).neqsfblt.get(i)).setSelect(true);
        sRActLevelAdapter.notifyItemChanged(i, "select_state");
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

    public final SRActViewModel vcdkgjlt() {
        return (SRActViewModel) this.ivramyku.getValue();
    }

    public final void vknwsglu() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivacdwgj) ((BaseDialogFragment) this).mBinding).adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                String str = com.example.module_net.http.vmkneqpo.cmnpsoju;
                if (str == null) {
                    str = String.format("https://inapp.%s/", Arrays.copyOf(new Object[]{iahnplxt.vmkneqpo.vmkneqpo[0]}, 1));
                    Context context = mdhnqpfx.adhwqgfj.vmkneqpo;
                    if (context == null) {
                        cdhnwfbx.vrdkhpbx("sContext");
                        throw null;
                    }
                    SharedPreferences sharedPreferences = context.getSharedPreferences("domain_config", 0);
                    cdhnwfbx.ivramyku(sharedPreferences, "sContext.getSharedPrefer…ME, Context.MODE_PRIVATE)");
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
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivacdwgj) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivacdwgj) ((BaseDialogFragment) this).mBinding).cdhnwfbx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String id;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRActDialogFragment sRActDialogFragment = this.rayksgxt;
                SRCommonRoomInfoBean sRCommonRoomInfoBean = (SRCommonRoomInfoBean) ((ShowRoomViewModel) sRActDialogFragment.rayksgxt.getValue()).ikhwpfjl.rayksgxt();
                if (sRCommonRoomInfoBean == null || (id = sRCommonRoomInfoBean.getId()) == null) {
                    id = "";
                }
                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/reward_details", "roomId", id, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(sRActDialogFragment.getChildFragmentManager(), new PropertyReference1Impl() { // from class: com.showroom.ui.dialog.SRActDialogFragment$initListener$3.1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.rmdnweqx
                    public final Object get(Object obj) {
                        return obj.getClass();
                    }
                }.toString());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivacdwgj) ((BaseDialogFragment) this).mBinding).cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRActDialogFragment sRActDialogFragment = this.rayksgxt;
                List list = ((com.chad.library.adapter.base.vmkneqpo) sRActDialogFragment.irdyhqob).neqsfblt;
                cdhnwfbx.ivramyku(list, "levelAdapter.data");
                Iterator it2 = list.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((SRActLevelBean) it2.next()).isSelect()) {
                        break;
                    }
                    i++;
                }
                if (i > 0) {
                    ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).ihpsofjb.smoothScrollToPosition(i - 1);
                } else {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(sRActDialogFragment.getString(R.string.text_tips_no_more));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivacdwgj) ((BaseDialogFragment) this).mBinding).rmdnweqx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRActDialogFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRActDialogFragment sRActDialogFragment = this.rayksgxt;
                List list = ((com.chad.library.adapter.base.vmkneqpo) sRActDialogFragment.irdyhqob).neqsfblt;
                cdhnwfbx.ivramyku(list, "levelAdapter.data");
                Iterator it2 = list.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((SRActLevelBean) it2.next()).isSelect()) {
                        break;
                    }
                    i++;
                }
                if (i < 0 || i >= sRActDialogFragment.irdyhqob.getItemCount() - 1) {
                    mdhnqpfx.ikhwpfjl.cmnpsoju(sRActDialogFragment.getString(R.string.text_tips_no_more));
                } else {
                    ((ivacdwgj) ((BaseDialogFragment) sRActDialogFragment).mBinding).ihpsofjb.smoothScrollToPosition(i + 1);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}