package com.voiceroom.ui.dialog.giftDialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import cmpsfbxt.vrmdykex;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.event.eventData.PayStateEven;
import com.example.common.utils.SpanUtil;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.ikhwpfjl;
import com.example.common.utils.iramdesf;
import com.example.common.utils.ivknsgbu;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.response.UserBean;
import com.google.android.material.tabs.TabLayout;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.VoiceRoomGiftForMicAdapter;
import com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftBackpackFragment;
import com.voiceroom.ui.fragment.voiceRoomGiftDialog.VoiceRoomGiftFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.GiftTopType;
import com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import org.greenrobot.eventbus.ThreadMode;
import rcmqpgjt.cdykhepx;
import rcmqpgjt.cykqpgfx;
import rcmqpgjt.dynepgxu;
import rmkpgoxt.irdyhqob;
import rykwsojt.rmhqgjlx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Self / Owner View Signals: wallet
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomGiftDialog extends BaseDialogFragment<rmhqgjlx> {
    public final ArrayList<Fragment> adhwqgfj;
    public final cmnpsoju cmdkheqj;
    public TabLayout.Tab ihpsofjb;
    public boolean ikhwpfjl;
    public final ViewModelLazy irdyhqob;
    public final ArrayList<Integer> ivramyku;
    public String rayksgxt;
    public final ameqpsol rmdnweqx;
    public int rmykpgbt;
    public ivramyku vrdkhpbx;
    public final VoiceRoomGiftForMicAdapter vrmdykex;

    public static final class ameqpsol implements kotlin.rayksgxt<VoiceRoomGiftViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomGiftViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.voiceRoomGiftDialog.VoiceRoomGiftViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomGiftViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomGiftViewModel voiceRoomGiftViewModel = this.rayksgxt;
            if (voiceRoomGiftViewModel != null) {
                return voiceRoomGiftViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomGiftViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$special$$inlined$voiceRoomActivityViewModels$2$1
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

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomMicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomMicViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r1v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomMicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomMicViewModel getValue() {
            VoiceRoomActivity voiceRoomActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomMicViewModel voiceRoomMicViewModel = this.rayksgxt;
            if (voiceRoomMicViewModel != null) {
                return voiceRoomMicViewModel;
            }
            cmhnepox viewModelStore = voiceRoomActivity.getViewModelStore();
            final ?? r1 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.voiceroom.ui.dialog.cmnpsoju.vrmdykex(viewModelStore, "activity.viewModelStore", voiceRoomActivity, "activity.defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomMicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(voiceRoomActivity, new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$special$$inlined$voiceRoomActivityViewModels$1$1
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

    public VoiceRoomGiftDialog() {
        this.ivramyku = new ArrayList<>();
        this.adhwqgfj = new ArrayList<>();
        this.vrmdykex = new VoiceRoomGiftForMicAdapter();
        this.irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.cmdkheqj = new cmnpsoju(this);
        this.rmdnweqx = new ameqpsol(this);
        this.rmykpgbt = 1;
    }

    public static void iadhwegf(VoiceRoomGiftDialog this$0, int i) {
        cdhnwfbx.adhwqgfj(this$0, "this$0");
        VoiceRoomGiftForMicAdapter voiceRoomGiftForMicAdapter = this$0.vrmdykex;
        String str = ((com.voiceroom.ui.dialog.giftDialog.vmkneqpo) ((com.chad.library.adapter.base.vmkneqpo) voiceRoomGiftForMicAdapter).neqsfblt.get(i)).vmkneqpo;
        ArrayList<String> arrayList = voiceRoomGiftForMicAdapter.iramdesf;
        if (str != null) {
            if (arrayList.contains(str)) {
                if (arrayList.contains(str)) {
                    arrayList.remove(str);
                }
            } else if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
            voiceRoomGiftForMicAdapter.notifyItemChanged(i);
        }
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).rmkwqpsb.setSelected(arrayList.size() == ((com.chad.library.adapter.base.vmkneqpo) voiceRoomGiftForMicAdapter).neqsfblt.size());
    }

    public static void mdkepoxu(VoiceRoomGiftDialog this$0, RadioGroup radioGroup, int i) {
        cdhnwfbx.adhwqgfj(this$0, "this$0");
        cdhnwfbx.adhwqgfj(radioGroup, "<anonymous parameter 0>");
        if (i == R.id.radio_dialog_gift_num_1) {
            this$0.rmykpgbt = 1;
        } else if (i == R.id.radio_dialog_gift_num_7) {
            this$0.rmykpgbt = 10;
        } else if (i == R.id.radio_dialog_gift_num_77) {
            this$0.rmykpgbt = 77;
        } else if (i == R.id.radio_dialog_gift_num_177) {
            this$0.rmykpgbt = 99;
        } else if (i == R.id.radio_dialog_gift_num_777) {
            this$0.rmykpgbt = 188;
        } else if (i == R.id.radio_dialog_gift_num_1177) {
            this$0.rmykpgbt = 777;
        } else if (i == R.id.radio_dialog_gift_num_1314) {
            this$0.rmykpgbt = 1314;
        }
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).rachnptu.setText(String.valueOf(this$0.rmykpgbt));
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).rachnptu.setSelected(false);
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).adhwqgfj.setVisibility(8);
    }

    public static void vcdkgjlt(VoiceRoomGiftDialog this$0) {
        cdhnwfbx.adhwqgfj(this$0, "this$0");
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).adhwqgfj.setVisibility(0);
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).rachnptu.setSelected(true);
    }

    public static void vrahqpbl(VoiceRoomGiftDialog this$0) {
        cdhnwfbx.adhwqgfj(this$0, "this$0");
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).adhwqgfj.setVisibility(8);
        ((rmhqgjlx) ((BaseDialogFragment) this$0).mBinding).rachnptu.setSelected(false);
    }

    public final void bindData() {
        boolean z = this.ikhwpfjl;
        if (z) {
            return;
        }
        if (!z) {
            ImageView imageView = ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmdnweqx;
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            hnqsgjbt.adhwqgfj(imageView, userBeanAmeqpsol != null && userBeanAmeqpsol.irdyhqob());
            ArrayList<Integer> arrayList = this.ivramyku;
            arrayList.clear();
            ArrayList<Fragment> arrayList2 = this.adhwqgfj;
            arrayList2.clear();
            arrayList.add(R.string.voiceroom_text_normal);
            UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
            if (userBeanAmeqpsol2 == null || !userBeanAmeqpsol2.rkepsjbu()) {
                arrayList.add(R.string.voiceroom_text_lucky);
            }
            arrayList.add(R.string.voiceroom_text_activity);
            arrayList.add(R.string.voiceroom_text_country);
            arrayList.add(R.string.voiceroom_text_cp);
            arrayList.add(R.string.voiceroom_text_custom);
            arrayList.add(R.string.text_gift_tab_my_custom);
            arrayList.add(R.string.voiceroom_text_backpack);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() == R.string.voiceroom_text_backpack) {
                    arrayList2.add(new VoiceRoomGiftBackpackFragment());
                } else {
                    arrayList2.add(new VoiceRoomGiftFragment());
                }
            }
            vayhefxu();
            RecyclerView recyclerView = ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).vryhnwqf;
            recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 0, false));
            recyclerView.setAdapter(this.vrmdykex);
        }
        irmysgfb();
        ircdkpjt().ikhwpfjl.ihpsofjb((Object) null);
        ircdkpjt().rmdnweqx();
        ircdkpjt().cmdkheqj();
        ircdkpjt().rmykpgbt();
        ircdkpjt().irdyhqob();
        ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.UNSELECTED);
        ircdkpjt().vrmdykex.ihpsofjb(Boolean.FALSE);
    }

    public final void dismiss() {
        dkqsgfxu();
        super/*androidx.fragment.app.DialogFragment*/.dismiss();
    }

    public final void dismissAllowingStateLoss() {
        dkqsgfxu();
        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
    }

    public final void dkqsgfxu() {
        try {
            this.ikhwpfjl = true;
            if (((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.getAdapter() instanceof FragmentStateAdapter) {
                ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.setAdapter((RecyclerView.Adapter) null);
            }
            this.adhwqgfj.clear();
        } catch (Exception unused) {
        }
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_gift, viewGroup, false);
        int i = R.id.btn_dialog_gift_send;
        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_gift_send, constraintLayoutInflate);
        if (marqueeTextViewIcdkqoxt != null) {
            i = R.id.bv_voice_room_gift;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_voice_room_gift, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.bv_voice_room_gift_number;
                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_voice_room_gift_number, constraintLayoutInflate);
                if (viewIcdkqoxt2 != null) {
                    i = R.id.cl_bag;
                    ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_bag, constraintLayoutInflate);
                    if (constraintLayoutIcdkqoxt != null) {
                        i = R.id.cl_dialog;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog, constraintLayoutInflate) != null) {
                            i = R.id.cl_dialog_gift_info;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog_gift_info, constraintLayoutInflate) != null) {
                                i = R.id.cl_dialog_gift_num_bg;
                                ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog_gift_num_bg, constraintLayoutInflate);
                                if (constraintLayoutIcdkqoxt2 != null) {
                                    i = R.id.cl_dialog_gift_select;
                                    ConstraintLayout constraintLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog_gift_select, constraintLayoutInflate);
                                    if (constraintLayoutIcdkqoxt3 != null) {
                                        i = R.id.divider;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.divider, constraintLayoutInflate) != null) {
                                            i = R.id.fl_gift_dialog;
                                            FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_gift_dialog, constraintLayoutInflate);
                                            if (frameLayoutIcdkqoxt != null) {
                                                i = R.id.ibtn_dialog_gift_quest;
                                                ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ibtn_dialog_gift_quest, constraintLayoutInflate);
                                                if (imageButtonIcdkqoxt != null) {
                                                    i = R.id.iv_dialog_gift_backpack;
                                                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_dialog_gift_backpack, constraintLayoutInflate);
                                                    if (imageViewIcdkqoxt != null) {
                                                        i = R.id.iv_dialog_gift_gold;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_dialog_gift_gold, constraintLayoutInflate) != null) {
                                                            i = R.id.iv_gift_firsts;
                                                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gift_firsts, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt2 != null) {
                                                                i = R.id.mi_dialog_gift;
                                                                TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_dialog_gift, constraintLayoutInflate);
                                                                if (tabLayoutIcdkqoxt != null) {
                                                                    i = R.id.pro_dialog_gift;
                                                                    ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pro_dialog_gift, constraintLayoutInflate);
                                                                    if (progressBarIcdkqoxt != null) {
                                                                        i = R.id.radio_dialog_gift_num_1;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_dialog_gift_num_1, constraintLayoutInflate) != null) {
                                                                            i = R.id.radio_dialog_gift_num_1177;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_dialog_gift_num_1177, constraintLayoutInflate) != null) {
                                                                                i = R.id.radio_dialog_gift_num_1314;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_dialog_gift_num_1314, constraintLayoutInflate) != null) {
                                                                                    i = R.id.radio_dialog_gift_num_177;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_dialog_gift_num_177, constraintLayoutInflate) != null) {
                                                                                        i = R.id.radio_dialog_gift_num_7;
                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_dialog_gift_num_7, constraintLayoutInflate) != null) {
                                                                                            i = R.id.radio_dialog_gift_num_77;
                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_dialog_gift_num_77, constraintLayoutInflate) != null) {
                                                                                                i = R.id.radio_dialog_gift_num_777;
                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radio_dialog_gift_num_777, constraintLayoutInflate) != null) {
                                                                                                    i = R.id.rg_dialog_gift_num;
                                                                                                    RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rg_dialog_gift_num, constraintLayoutInflate);
                                                                                                    if (radioGroupIcdkqoxt != null) {
                                                                                                        i = R.id.rv_dialog_gift_for_mic;
                                                                                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_dialog_gift_for_mic, constraintLayoutInflate);
                                                                                                        if (recyclerViewIcdkqoxt != null) {
                                                                                                            i = R.id.tv_bag;
                                                                                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_bag, constraintLayoutInflate);
                                                                                                            if (textViewIcdkqoxt != null) {
                                                                                                                i = R.id.tv_dialog_gift_count;
                                                                                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_count, constraintLayoutInflate);
                                                                                                                if (textViewIcdkqoxt2 != null) {
                                                                                                                    i = R.id.tv_dialog_gift_gold;
                                                                                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_gold, constraintLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt3 != null) {
                                                                                                                        i = R.id.tv_dialog_gift_level;
                                                                                                                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_level, constraintLayoutInflate);
                                                                                                                        if (imageViewIcdkqoxt3 != null) {
                                                                                                                            i = R.id.tv_dialog_gift_level_tip;
                                                                                                                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_level_tip, constraintLayoutInflate);
                                                                                                                            if (textViewIcdkqoxt4 != null) {
                                                                                                                                i = R.id.tv_dialog_gift_recharge;
                                                                                                                                ConstraintLayout constraintLayoutIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_recharge, constraintLayoutInflate);
                                                                                                                                if (constraintLayoutIcdkqoxt4 != null) {
                                                                                                                                    i = R.id.tv_gift_select_all;
                                                                                                                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_gift_select_all, constraintLayoutInflate);
                                                                                                                                    if (textViewIcdkqoxt5 != null) {
                                                                                                                                        i = R.id.v_bag;
                                                                                                                                        TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_bag, constraintLayoutInflate);
                                                                                                                                        if (textViewIcdkqoxt6 != null) {
                                                                                                                                            i = R.id.v_dialog_gift_top_line;
                                                                                                                                            View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_dialog_gift_top_line, constraintLayoutInflate);
                                                                                                                                            if (viewIcdkqoxt3 != null) {
                                                                                                                                                i = R.id.view_out_side;
                                                                                                                                                View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_out_side, constraintLayoutInflate);
                                                                                                                                                if (viewIcdkqoxt4 != null) {
                                                                                                                                                    i = R.id.vp_dialog_gift;
                                                                                                                                                    ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_dialog_gift, constraintLayoutInflate);
                                                                                                                                                    if (viewPager2Icdkqoxt != null) {
                                                                                                                                                        return new rmhqgjlx(constraintLayoutInflate, marqueeTextViewIcdkqoxt, viewIcdkqoxt, viewIcdkqoxt2, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, constraintLayoutIcdkqoxt3, frameLayoutIcdkqoxt, imageButtonIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, tabLayoutIcdkqoxt, progressBarIcdkqoxt, radioGroupIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, imageViewIcdkqoxt3, textViewIcdkqoxt4, constraintLayoutIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, viewIcdkqoxt3, viewIcdkqoxt4, viewPager2Icdkqoxt);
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

    public final VoiceRoomGiftViewModel ircdkpjt() {
        return (VoiceRoomGiftViewModel) this.rmdnweqx.getValue();
    }

    public final void irmysgfb() {
        ircdkpjt().rmykpgbt.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<GiftTopType, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GiftTopType giftTopType) {
                GiftTopType giftTopType2 = giftTopType;
                if (giftTopType2 != null) {
                    VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                    FragmentManager childFragmentManager = voiceRoomGiftDialog.getChildFragmentManager();
                    String str = giftTopType2.rayksgxt;
                    Fragment fragmentIvhgbltu = childFragmentManager.ivhgbltu(str);
                    Class cls = fragmentIvhgbltu != null ? fragmentIvhgbltu.getClass() : null;
                    Class<? extends Fragment> cls2 = giftTopType2.ivramyku;
                    if (!cdhnwfbx.vmkneqpo(cls, cls2)) {
                        ViewGroup.LayoutParams layoutParams = ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).vrmdykex.getLayoutParams();
                        layoutParams.height = ikhwpfjl.vmkneqpo(giftTopType2.adhwqgfj);
                        ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).vrmdykex.setLayoutParams(layoutParams);
                        FragmentManager childFragmentManager2 = voiceRoomGiftDialog.getChildFragmentManager();
                        childFragmentManager2.getClass();
                        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager2);
                        vmkneqpoVar.vrmdykex(str, R.id.fl_gift_dialog, cls2);
                        vmkneqpoVar.vrdkhpbx();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmdnweqx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                    voiceRoomGiftDialog.dismissAllowingStateLoss();
                    voiceRoomGiftDialog.ircdkpjt().rmdnweqx.ihpsofjb(Boolean.FALSE);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrdkhpbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomGiftBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$3
            {
                super(1);
            }

            /* JADX WARN: Failed to clean up code after switch over string restore
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v3 int, still in use, count: 4, list:
              (r13v3 int) from 0x00af: IF  (r13v3 int) == (49 int)  -> B:75:0x013d A[HIDDEN] (LINE:176)
              (r13v3 int) from 0x00b3: IF  (r13v3 int) == (55 int)  -> B:71:0x0128 A[HIDDEN] (LINE:180)
              (r13v3 int) from 0x00b7: IF  (r13v3 int) == (57 int)  -> B:67:0x0113 A[HIDDEN] (LINE:184)
              (r13v3 int) from 0x00bb: IF  (r13v3 int) != (1567 int)  -> B:49:0x00bd A[HIDDEN] (LINE:188)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
            	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
            	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
             */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomGiftBean voiceRoomGiftBean) {
                int iIndexOf;
                int iIndexOf2;
                ArrayList arrayListCmnpsoju;
                VoiceRoomGiftBean<VoiceRoomGiftBean.VoiceRoomGiftBeanItem> voiceRoomGiftBean2 = voiceRoomGiftBean;
                VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                if (!voiceRoomGiftDialog.ikhwpfjl && voiceRoomGiftDialog.isAdded()) {
                    VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem = null;
                    Object obj = null;
                    if (voiceRoomGiftBean2 != null) {
                        for (Object obj2 : voiceRoomGiftBean2) {
                            if (cdhnwfbx.vmkneqpo(((VoiceRoomGiftBean.VoiceRoomGiftBeanItem) obj2).ameqpsol(), "10")) {
                                obj = obj2;
                                break;
                            }
                        }
                        voiceRoomGiftBeanItem = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem) obj;
                    }
                    ArrayList<Fragment> arrayList = voiceRoomGiftDialog.adhwqgfj;
                    ArrayList<Integer> arrayList2 = voiceRoomGiftDialog.ivramyku;
                    if ((voiceRoomGiftBeanItem == null || (arrayListCmnpsoju = voiceRoomGiftBeanItem.cmnpsoju()) == null || !(!arrayListCmnpsoju.isEmpty())) && (iIndexOf = arrayList2.indexOf(R.string.voiceroom_text_activity)) >= 0 && iIndexOf < arrayList2.size()) {
                        ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).rmykpgbt.removeTabAt(iIndexOf);
                        arrayList2.remove(iIndexOf);
                        arrayList.remove(iIndexOf);
                        RecyclerView.Adapter adapter = ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).neqsfblt.getAdapter();
                        if (adapter != null) {
                            adapter.notifyDataSetChanged();
                        }
                    }
                    if (voiceRoomGiftBean2 != null) {
                        for (VoiceRoomGiftBean.VoiceRoomGiftBeanItem voiceRoomGiftBeanItem2 : voiceRoomGiftBean2) {
                            if (!voiceRoomGiftDialog.ikhwpfjl && voiceRoomGiftDialog.isAdded()) {
                                String strAmeqpsol = voiceRoomGiftBeanItem2.ameqpsol();
                                if (strAmeqpsol != null) {
                                    if (iHashCode == 49) {
                                        iIndexOf2 = !strAmeqpsol.equals("1") ? -1 : arrayList2.indexOf(R.string.voiceroom_text_normal);
                                    } else if (iHashCode == 55) {
                                        iIndexOf2 = !strAmeqpsol.equals("7") ? -1 : arrayList2.indexOf(R.string.voiceroom_text_country);
                                    } else if (iHashCode == 57) {
                                        iIndexOf2 = !strAmeqpsol.equals("9") ? -1 : arrayList2.indexOf(R.string.text_gift_tab_my_custom);
                                    } else if (iHashCode != 1567) {
                                        switch (strAmeqpsol) {
                                            case "3":
                                                iIndexOf2 = arrayList2.indexOf(R.string.voiceroom_text_lucky);
                                                break;
                                            case "4":
                                                iIndexOf2 = arrayList2.indexOf(R.string.voiceroom_text_cp);
                                                break;
                                            case "5":
                                                iIndexOf2 = arrayList2.indexOf(R.string.voiceroom_text_custom);
                                                break;
                                            default:
                                                iIndexOf2 = -1;
                                                break;
                                        }
                                    } else {
                                        iIndexOf2 = !strAmeqpsol.equals("10") ? -1 : arrayList2.indexOf(R.string.voiceroom_text_activity);
                                    }
                                } else {
                                    iIndexOf2 = -1;
                                }
                                if (iIndexOf2 > -1 && iIndexOf2 < arrayList.size() && !arrayList.isEmpty() && !voiceRoomGiftDialog.ikhwpfjl) {
                                    Object obj3 = arrayList.get(iIndexOf2);
                                    cdhnwfbx.ivramyku(obj3, "mFragmentList[position]");
                                    Fragment fragment = (Fragment) obj3;
                                    ArrayList arrayListCmnpsoju2 = voiceRoomGiftBeanItem2.cmnpsoju();
                                    if (arrayListCmnpsoju2 != null && arrayList.size() - 1 != iIndexOf2) {
                                        VoiceRoomGiftFragment voiceRoomGiftFragment = (VoiceRoomGiftFragment) fragment;
                                        String strAmeqpsol2 = voiceRoomGiftBeanItem2.ameqpsol();
                                        ArrayList<VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> arrayList3 = new ArrayList<>(arrayListCmnpsoju2);
                                        if (cdhnwfbx.vmkneqpo(strAmeqpsol2, "1")) {
                                            VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO = (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO) kotlin.collections.neqsfblt.ivhgbltu(arrayList3, 3);
                                            if (giftDisplayVO != null && giftDisplayVO.ihpsofjb() != 1) {
                                                if (arrayList3.size() > 2) {
                                                    VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO2 = new VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO((String) null, (String) null, (String) null, (Integer) null, (Boolean) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, 1048575, (rmykpgbt) null);
                                                    giftDisplayVO2.rmkwqpsb(1);
                                                    kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
                                                    arrayList3.add(3, giftDisplayVO2);
                                                } else {
                                                    VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO3 = new VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO((String) null, (String) null, (String) null, (Integer) null, (Boolean) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, 1048575, (rmykpgbt) null);
                                                    giftDisplayVO3.rmkwqpsb(1);
                                                    arrayList3.add(giftDisplayVO3);
                                                }
                                            }
                                        } else if (cdhnwfbx.vmkneqpo(strAmeqpsol2, "5")) {
                                            for (VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVO4 : arrayList3) {
                                                if (giftDisplayVO4 != null) {
                                                    giftDisplayVO4.rmkwqpsb(3);
                                                }
                                            }
                                        }
                                        voiceRoomGiftFragment.ircdkpjt(arrayList3);
                                    }
                                }
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomMicViewModel) this.cmdkheqj.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends VoiceRoomInfoBean.MicInfo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends VoiceRoomInfoBean.MicInfo> list) {
                List<? extends VoiceRoomInfoBean.MicInfo> it = list;
                ArrayList arrayList = new ArrayList();
                VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                int size = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomGiftDialog.vrmdykex).neqsfblt.size();
                VoiceRoomGiftForMicAdapter voiceRoomGiftForMicAdapter = voiceRoomGiftDialog.vrmdykex;
                if (size > 0) {
                    ArrayList<String> arrayList2 = voiceRoomGiftForMicAdapter.iramdesf;
                    cdhnwfbx.ivramyku(it, "it");
                    Iterator it2 = ((Iterable) it).iterator();
                    while (it2.hasNext()) {
                        VoiceRoomInfoBean.User userIvramyku = ((VoiceRoomInfoBean.MicInfo) it2.next()).ivramyku();
                        if (userIvramyku != null && kotlin.collections.neqsfblt.rachnptu(arrayList2, userIvramyku.getId())) {
                            arrayList.add(String.valueOf(userIvramyku.getId()));
                        }
                    }
                } else {
                    String str = voiceRoomGiftDialog.rayksgxt;
                    if (str != null) {
                        arrayList.add(str);
                    } else {
                        cdhnwfbx.ivramyku(it, "it");
                        Iterator it3 = ((Iterable) it).iterator();
                        while (it3.hasNext()) {
                            VoiceRoomInfoBean.User userIvramyku2 = ((VoiceRoomInfoBean.MicInfo) it3.next()).ivramyku();
                            if (userIvramyku2 != null) {
                                arrayList.add(String.valueOf(userIvramyku2.getId()));
                            }
                        }
                    }
                }
                ArrayList<String> arrayList3 = voiceRoomGiftForMicAdapter.iramdesf;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                voiceRoomGiftForMicAdapter.notifyDataSetChanged();
                ArrayList arrayList4 = new ArrayList();
                cdhnwfbx.ivramyku(it, "it");
                int i = 0;
                for (Object obj : (Iterable) it) {
                    int i2 = i + 1;
                    if (i < 0) {
                        rachnptu.irdyhqob();
                        throw null;
                    }
                    VoiceRoomInfoBean.User userIvramyku3 = ((VoiceRoomInfoBean.MicInfo) obj).ivramyku();
                    if (userIvramyku3 != null) {
                        arrayList4.add(new vmkneqpo(userIvramyku3.getId(), userIvramyku3.getAvatar(), i2));
                    }
                    i = i2;
                }
                voiceRoomGiftForMicAdapter.vmnepjlt(arrayList4);
                ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).rmkwqpsb.setSelected(arrayList.size() == arrayList4.size());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<dynepgxu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dynepgxu dynepgxuVar) {
                dynepgxu dynepgxuVar2 = dynepgxuVar;
                VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                myweqsfj.rmykpgbt(((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).rcmdsgjl, dynepgxuVar2.ameqpsol(), iramdesf.vmkneqpo(40), iramdesf.vmkneqpo(20), 0);
                ProgressBar progressBar = ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).ihpsofjb;
                Double dIkhwpfjl = dynepgxuVar2.ikhwpfjl();
                progressBar.setProgress(dIkhwpfjl != null ? (int) (dIkhwpfjl.doubleValue() * ((double) 100)) : 0);
                if (cdhnwfbx.vmkneqpo(dynepgxuVar2.vrmdykex(), Boolean.TRUE)) {
                    ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).myweqsfj.setText(StringExtKt.rayksgxt(R.string.text_your_level_upgraded));
                } else {
                    ivknsgbu ivknsgbuVar = new ivknsgbu();
                    ivknsgbuVar.vmkneqpo.append(String.format(StringExtKt.rayksgxt(R.string.text_gift_wealth_level_format), Arrays.copyOf(new Object[]{dynepgxuVar2.adhwqgfj(), dynepgxuVar2.ivramyku()}, 2)));
                    String strValueOf = String.valueOf(dynepgxuVar2.adhwqgfj());
                    Context context = ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).myweqsfj.getContext();
                    cdhnwfbx.ivramyku(context, "mBinding.tvDialogGiftLevelTip.context");
                    ivknsgbuVar.ivramyku(strValueOf, com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_fdcb0a, context), true, SpanUtil.Which.rayksgxt);
                    ivknsgbuVar.adhwqgfj(((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).myweqsfj);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).irdyhqob = new com.showroom.ui.dialog.ikhwpfjl(this, 13);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmkwqpsb, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).rmkwqpsb.setSelected(!((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).rmkwqpsb.isSelected());
                boolean zIsSelected = ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).rmkwqpsb.isSelected();
                VoiceRoomGiftForMicAdapter voiceRoomGiftForMicAdapter = voiceRoomGiftDialog.vrmdykex;
                if (zIsSelected) {
                    ArrayList arrayList = new ArrayList();
                    Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) voiceRoomGiftForMicAdapter).neqsfblt;
                    cdhnwfbx.ivramyku(iterable, "mAdapter.data");
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String str = ((vmkneqpo) it2.next()).vmkneqpo;
                        if (str != null) {
                            arrayList.add(str);
                        }
                    }
                    ArrayList<String> arrayList2 = voiceRoomGiftForMicAdapter.iramdesf;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    voiceRoomGiftForMicAdapter.notifyDataSetChanged();
                } else {
                    voiceRoomGiftForMicAdapter.iramdesf.clear();
                    voiceRoomGiftForMicAdapter.notifyDataSetChanged();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String str;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                if (!voiceRoomGiftDialog.ikhwpfjl) {
                    ArrayList<Fragment> arrayList = voiceRoomGiftDialog.adhwqgfj;
                    if (!arrayList.isEmpty()) {
                        boolean z = ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).neqsfblt.getCurrentItem() == arrayList.size() - 1;
                        Object obj = arrayList.get(((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).neqsfblt.getCurrentItem());
                        cmnpsoju cmnpsojuVar = obj instanceof cmnpsoju ? (cmnpsoju) obj : null;
                        VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO giftDisplayVOImykhjxu = cmnpsojuVar != null ? cmnpsojuVar.imykhjxu() : null;
                        if (giftDisplayVOImykhjxu == null) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_gift_select_gift_tips);
                        } else {
                            ViewModelLazy viewModelLazy = voiceRoomGiftDialog.irdyhqob;
                            VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.rayksgxt();
                            if (voiceRoomInfoBean != null) {
                                String[] strArr = (String[]) voiceRoomGiftDialog.vrmdykex.iramdesf.toArray(new String[0]);
                                if (strArr.length == 0) {
                                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_gift_select_user_tips);
                                } else if (!z || strArr.length * voiceRoomGiftDialog.rmykpgbt <= giftDisplayVOImykhjxu.ikhwpfjl()) {
                                    String strRmykpgbt = giftDisplayVOImykhjxu.rmykpgbt();
                                    if (z) {
                                        str = (strRmykpgbt == null || strRmykpgbt.length() == 0) ? "BACKPACK" : "TIMEBACKPACK";
                                    } else {
                                        str = "GOLD";
                                    }
                                    cykqpgfx cykqpgfxVar = new cykqpgfx(String.valueOf(voiceRoomInfoBean.vmnepjlt()), strArr, String.valueOf(giftDisplayVOImykhjxu.cmdkheqj()), voiceRoomGiftDialog.rmykpgbt, "VOICE_ROOM", str, (String) null, strRmykpgbt, giftDisplayVOImykhjxu.irdyhqob(), giftDisplayVOImykhjxu.rayksgxt(), 64, (rmykpgbt) null);
                                    if (cdhnwfbx.vmkneqpo(giftDisplayVOImykhjxu.irdyhqob(), Boolean.TRUE)) {
                                        ((VoiceRoomViewModel) viewModelLazy.getValue()).vrdkhpbx.ihpsofjb(cykqpgfxVar);
                                        voiceRoomGiftDialog.dismissAllowingStateLoss();
                                    } else {
                                        voiceRoomGiftDialog.ircdkpjt().ihpsofjb(cykqpgfxVar);
                                    }
                                } else {
                                    mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_text_insufficient_number_of_gifts);
                                }
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ircdkpjt().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                    if (userBeanAmeqpsol != null && userBeanAmeqpsol.irdyhqob() && ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).ikhwpfjl.getVisibility() == 0) {
                        FragmentManager childFragmentManager = voiceRoomGiftDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager2 = voiceRoomGiftDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                    voiceRoomGiftDialog.ircdkpjt().irdyhqob.ihpsofjb(Boolean.FALSE);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        final int i = 0;
        ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.giftDialog.ameqpsol
            public final /* synthetic */ VoiceRoomGiftDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        VoiceRoomGiftDialog.vcdkgjlt(this.ivramyku);
                        break;
                    case 1:
                        VoiceRoomGiftDialog.vrahqpbl(this.ivramyku);
                        break;
                    default:
                        VoiceRoomGiftDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        UserBean.rayksgxt.getClass();
                        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                        if (userBeanAmeqpsol != null && userBeanAmeqpsol.irdyhqob()) {
                            FragmentManager childFragmentManager = this$0.getChildFragmentManager();
                            Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                            if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                                ((DialogFragment) vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager, DialogFragment.class.getName());
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i2 = 1;
        ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.giftDialog.ameqpsol
            public final /* synthetic */ VoiceRoomGiftDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        VoiceRoomGiftDialog.vcdkgjlt(this.ivramyku);
                        break;
                    case 1:
                        VoiceRoomGiftDialog.vrahqpbl(this.ivramyku);
                        break;
                    default:
                        VoiceRoomGiftDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        UserBean.rayksgxt.getClass();
                        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                        if (userBeanAmeqpsol != null && userBeanAmeqpsol.irdyhqob()) {
                            FragmentManager childFragmentManager = this$0.getChildFragmentManager();
                            Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                            if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                                ((DialogFragment) vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager, DialogFragment.class.getName());
                            }
                            break;
                        }
                        break;
                }
            }
        });
        final int i3 = 2;
        ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmdnweqx.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.giftDialog.ameqpsol
            public final /* synthetic */ VoiceRoomGiftDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        VoiceRoomGiftDialog.vcdkgjlt(this.ivramyku);
                        break;
                    case 1:
                        VoiceRoomGiftDialog.vrahqpbl(this.ivramyku);
                        break;
                    default:
                        VoiceRoomGiftDialog this$0 = this.ivramyku;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        UserBean.rayksgxt.getClass();
                        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                        if (userBeanAmeqpsol != null && userBeanAmeqpsol.irdyhqob()) {
                            FragmentManager childFragmentManager = this$0.getChildFragmentManager();
                            Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                            if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                                ((DialogFragment) vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager, DialogFragment.class.getName());
                            }
                            break;
                        }
                        break;
                }
            }
        });
        ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).vrdkhpbx.setOnCheckedChangeListener(new com.showroom.ui.dialog.ameqpsol(this, i3));
        ircdkpjt().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$14
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                String strAmeqpsol;
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                TextView textView = ((rmhqgjlx) ((BaseDialogFragment) this.rayksgxt).mBinding).ircmdwst;
                if (cdykhepxVar2 == null || (strAmeqpsol = cdykhepxVar2.ameqpsol()) == null) {
                    strAmeqpsol = "--";
                }
                textView.setText(strAmeqpsol);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).icdkqoxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$15
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 0).navigation();
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).irdyhqob, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$16
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/my_leve").navigation();
                this.rayksgxt.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        VoiceRoomGiftViewModel voiceRoomGiftViewModelIrcdkpjt = ircdkpjt();
        voiceRoomGiftViewModelIrcdkpjt.vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$17
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    this.rayksgxt.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).cmdkheqj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$18
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                if (!voiceRoomGiftDialog.ikhwpfjl) {
                    ArrayList<Fragment> arrayList = voiceRoomGiftDialog.adhwqgfj;
                    if (!arrayList.isEmpty()) {
                        ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).neqsfblt.setCurrentItem(arrayList.size() - 1);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rweobxtu, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initListener$19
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
    }

    public final void onDestroy() {
        this.ikhwpfjl = true;
        try {
            this.adhwqgfj.clear();
            this.ivramyku.clear();
        } catch (Exception unused) {
        }
        super.onDestroy();
        this.rayksgxt = null;
    }

    public final void onDestroyView() {
        this.ikhwpfjl = true;
        ivramyku ivramykuVar = this.vrdkhpbx;
        if (ivramykuVar != null) {
            try {
                ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.unregisterOnPageChangeCallback(ivramykuVar);
            } catch (Exception unused) {
            }
        }
        try {
            ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.setAdapter((RecyclerView.Adapter) null);
        } catch (Exception unused2) {
        }
        try {
            ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmykpgbt.removeAllTabs();
        } catch (Exception unused3) {
        }
        this.adhwqgfj.clear();
        this.ihpsofjb = null;
        this.vrdkhpbx = null;
        super.onDestroyView();
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getAttributes();
        if (attributes != null) {
            attributes.dimAmount = 0.3f;
        }
        Dialog dialog2 = getDialog();
        Window window2 = dialog2 != null ? dialog2.getWindow() : null;
        if (window2 == null) {
            return;
        }
        window2.setAttributes(attributes);
    }

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven payStateEven) {
        vaynjbxu.vmkneqpo vmkneqpoVar;
        vaynjbxu.vmkneqpo vmkneqpoVar2;
        if (payStateEven != null && (vmkneqpoVar2 = payStateEven.rayksgxt) != null && vmkneqpoVar2.cmnpsoju()) {
            hnqsgjbt.adhwqgfj(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmdnweqx, false);
            ircdkpjt().rmykpgbt();
        } else {
            if (payStateEven == null || (vmkneqpoVar = payStateEven.rayksgxt) == null || !vmkneqpoVar.ameqpsol()) {
                return;
            }
            ircdkpjt().rmykpgbt();
        }
    }

    public final void ryqsgofu(FragmentManager fragmentManager) {
        Fragment fragmentIvhgbltu = fragmentManager.ivhgbltu("VoiceRoomGiftDialog");
        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
            super.show(fragmentManager, "VoiceRoomGiftDialog");
        }
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final Boolean useEventBus() {
        return Boolean.TRUE;
    }

    public final void vakesoft(VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO gift) {
        cdhnwfbx.adhwqgfj(gift, "gift");
        ArrayList<Integer> arrayList = this.ivramyku;
        Integer num = (Integer) arrayList.get(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.getCurrentItem());
        if (num != null && num.intValue() == R.string.voiceroom_text_normal) {
            if (gift.myweqsfj()) {
                if (gift.rcmdsgjl()) {
                    ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.WEEK_FIRST_PERIOD);
                    return;
                } else {
                    ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.WEEK);
                    return;
                }
            }
            if (gift.rachnptu()) {
                ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.WEEK);
                return;
            } else {
                ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.DEFAULT);
                return;
            }
        }
        Integer num2 = (Integer) arrayList.get(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.getCurrentItem());
        if (num2 != null && num2.intValue() == R.string.voiceroom_text_lucky) {
            if (gift.rachnptu()) {
                ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.WEEK);
                return;
            } else {
                ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.LUCK);
                return;
            }
        }
        Integer num3 = (Integer) arrayList.get(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.getCurrentItem());
        if (num3 != null && num3.intValue() == R.string.voiceroom_text_activity) {
            ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.ACTIVITY);
        } else if (gift.rachnptu()) {
            ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.WEEK);
        } else {
            ircdkpjt().rmykpgbt.ihpsofjb(GiftTopType.DEFAULT);
        }
    }

    public final void vayhefxu() {
        TabLayout.TabView tabView;
        if (this.ikhwpfjl) {
            return;
        }
        ViewPager2 viewPager2 = ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt;
        ArrayList<Fragment> arrayList = this.adhwqgfj;
        viewPager2.setOffscreenPageLimit(arrayList.size());
        ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.setAdapter(new rdynqpgu.ameqpsol(this, arrayList));
        ArrayList<Integer> arrayList2 = this.ivramyku;
        for (Integer item : arrayList2) {
            TabLayout tabLayout = ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmykpgbt;
            TabLayout.Tab tabNewTab = tabLayout.newTab();
            cdhnwfbx.ivramyku(item, "item");
            tabLayout.addTab(tabNewTab.setText(getString(item.intValue())));
        }
        this.ihpsofjb = ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmykpgbt.getTabAt(0);
        TabLayout.Tab tabAt = ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmykpgbt.getTabAt(arrayList2.size() - 1);
        if (tabAt != null && (tabView = tabAt.view) != null) {
            hnqsgjbt.adhwqgfj(tabView, false);
        }
        ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).rmykpgbt.addOnTabSelectedListener(new rayksgxt(this));
        ivramyku ivramykuVar = new ivramyku(this);
        this.vrdkhpbx = ivramykuVar;
        ((rmhqgjlx) ((BaseDialogFragment) this).mBinding).neqsfblt.registerOnPageChangeCallback(ivramykuVar);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmhqgjlx) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.giftDialog.VoiceRoomGiftDialog$initMagicIndicator$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomGiftDialog voiceRoomGiftDialog = this.rayksgxt;
                if (!voiceRoomGiftDialog.ikhwpfjl && !voiceRoomGiftDialog.adhwqgfj.isEmpty()) {
                    ((rmhqgjlx) ((BaseDialogFragment) voiceRoomGiftDialog).mBinding).neqsfblt.setCurrentItem(voiceRoomGiftDialog.ivramyku.size() - 1);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public VoiceRoomGiftDialog(String str) {
        this();
        this.rayksgxt = str;
    }

    public /* synthetic */ VoiceRoomGiftDialog(String str, int i, rmykpgbt rmykpgbtVar) {
        this((i & 1) != 0 ? null : str);
    }
}