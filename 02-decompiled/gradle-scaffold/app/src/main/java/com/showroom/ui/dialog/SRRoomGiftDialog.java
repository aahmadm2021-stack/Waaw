package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import androidx.lifecycle.rweobxtu;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.SpanUtil;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.ivknsgbu;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.module_net.response.UserBean;
import com.google.android.material.tabs.TabLayout;
import com.net.retrofit.bean.VoiceRoomGiftBean;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.showroom.ui.adapter.SRGiftRecipientAdapter;
import com.showroom.ui.fragment.giftDialog.SRGiftBackpackFragment;
import com.showroom.ui.fragment.giftDialog.SRGiftFragment;
import com.showroom.ui.viewmodel.giftDialog.SRGiftViewModel;
import dykhpgtu.ivhgbltu;
import dykhpgtu.vdwqojbx;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.cdhnwfbx;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.dynepgxu;

public final class SRRoomGiftDialog extends BaseDialogFragment<ivhgbltu> {
    public TabLayout.Tab rmdnweqx;
    public cmnpsoju rmykpgbt;
    public String rayksgxt = "";
    public String ivramyku = "";
    public String adhwqgfj = "";
    public final ArrayList<Fragment> ikhwpfjl = new ArrayList<>();
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRGiftViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.showroom.ui.viewmodel.vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog$special$$inlined$activityViewModels$default$4
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final SRGiftRecipientAdapter cmdkheqj = new SRGiftRecipientAdapter();

    public static final class ameqpsol implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ameqpsol(rmykpgbt rmykpgbtVar) {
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

    public static final class cmnpsoju extends ViewPager2.OnPageChangeCallback {
        public final /* synthetic */ SRRoomGiftDialog cmnpsoju;
        public final /* synthetic */ List<Integer> vmkneqpo;

        public cmnpsoju(SRRoomGiftDialog sRRoomGiftDialog, List list) {
            this.vmkneqpo = list;
            this.cmnpsoju = sRRoomGiftDialog;
        }

        public final void onPageSelected(int i) {
            List<Integer> list = this.vmkneqpo;
            Integer num = (Integer) kotlin.collections.neqsfblt.ivhgbltu(list, i);
            SRRoomGiftDialog sRRoomGiftDialog = this.cmnpsoju;
            if (num != null && num.intValue() == R.string.text_gift_tab_lucky) {
                sRRoomGiftDialog.ircdkpjt().rmdnweqx.ihpsofjb(new Pair(SRGiftViewModel.GiftTopType.LUCK, null));
            }
            if (i < list.size() - 1) {
                ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.ikhwpfjl.setSelectedTabIndicator(R.drawable.tab_indicator_gift);
                TabLayout.Tab tabAt = ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.ikhwpfjl.getTabAt(i);
                if (tabAt != null) {
                    tabAt.select();
                }
                ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.cmnpsoju.setSelected(false);
                ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.ivramyku.setSelected(false);
                ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.adhwqgfj.setColorFilter(sRRoomGiftDialog.getResources().getColor(R.color.color_white), PorterDuff.Mode.SRC_IN);
                return;
            }
            TabLayout.Tab tab = sRRoomGiftDialog.rmdnweqx;
            if (tab != null) {
                tab.select();
            }
            ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.ikhwpfjl.selectTab((TabLayout.Tab) null);
            ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.ikhwpfjl.setSelectedTabIndicator((Drawable) null);
            TabLayout.Tab tab2 = sRRoomGiftDialog.rmdnweqx;
            TabLayout.TabView tabView = tab2 != null ? tab2.view : null;
            if (tabView != null) {
                tabView.setSelected(false);
            }
            ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.cmnpsoju.setSelected(true);
            ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.ivramyku.setSelected(true);
            ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ikhwpfjl.adhwqgfj.setColorFilter(sRRoomGiftDialog.getResources().getColor(R.color.theme_color_level2), PorterDuff.Mode.SRC_IN);
        }
    }

    public static final void dkqsgfxu(SRRoomGiftDialog sRRoomGiftDialog, List list) {
        ArrayList arrayList;
        String strIrdyhqob;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : (Iterable) list) {
            int i2 = i + 1;
            SRGiftRecipientAdapter.vmkneqpo vmkneqpoVar = null;
            if (i < 0) {
                rachnptu.irdyhqob();
                throw null;
            }
            SRCommonVideoChat sRCommonVideoChat = ((com.showroom.ui.viewmodel.vrmdykex.cmnpsoju) obj).vmkneqpo;
            if (sRCommonVideoChat != null && (strIrdyhqob = sRCommonVideoChat.irdyhqob()) != null) {
                vmkneqpoVar = new SRGiftRecipientAdapter.vmkneqpo(strIrdyhqob, sRCommonVideoChat.getAvatar(), i2);
            }
            if (vmkneqpoVar != null) {
                arrayList2.add(vmkneqpoVar);
            }
            i = i2;
        }
        if (arrayList2.isEmpty()) {
            hnqsgjbt.adhwqgfj(((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ameqpsol, false);
            return;
        }
        SRGiftRecipientAdapter sRGiftRecipientAdapter = sRRoomGiftDialog.cmdkheqj;
        if (((com.chad.library.adapter.base.vmkneqpo) sRGiftRecipientAdapter).neqsfblt.isEmpty()) {
            arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((SRGiftRecipientAdapter.vmkneqpo) it.next()).vmkneqpo);
            }
        } else {
            Iterable iterableCmhnepox = kotlin.collections.neqsfblt.cmhnepox(sRGiftRecipientAdapter.iramdesf);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : iterableCmhnepox) {
                String str = (String) obj2;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (((SRGiftRecipientAdapter.vmkneqpo) it2.next()).vmkneqpo.equals(str)) {
                            arrayList3.add(obj2);
                            break;
                        }
                    }
                }
            }
            arrayList = arrayList3;
        }
        sRGiftRecipientAdapter.vmnepjlt(arrayList2);
        sRGiftRecipientAdapter.irneqjbt(arrayList);
        hnqsgjbt.adhwqgfj(((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ameqpsol, true);
        sRRoomGiftDialog.vakesoft();
    }

    public static void iadhwegf(SRRoomGiftDialog sRRoomGiftDialog) {
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).cmnpsoju.setVisibility(8);
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).rmdnweqx.setVisibility(8);
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).irdyhqob.rayksgxt.setSelected(false);
    }

    public static void mdkepoxu(SRRoomGiftDialog sRRoomGiftDialog) {
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).irdyhqob.rayksgxt.setSelected(true);
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).cmnpsoju.setVisibility(0);
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).rmdnweqx.setVisibility(0);
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).rmdnweqx.post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(sRRoomGiftDialog, 11));
    }

    public static final List vknwsglu(SRRoomGiftDialog sRRoomGiftDialog) {
        if (((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ameqpsol.getVisibility() == 0) {
            return kotlin.collections.neqsfblt.cmhnepox(sRRoomGiftDialog.cmdkheqj.iramdesf);
        }
        String str = sRRoomGiftDialog.adhwqgfj;
        if (str == null || str.length() <= 0) {
            str = null;
        }
        return str != null ? cdhnwfbx.cmnpsoju(str) : EmptyList.rayksgxt;
    }

    public static void vrahqpbl(SRRoomGiftDialog sRRoomGiftDialog) {
        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).rmdnweqx.requestLayout();
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        irmysgfb();
        hnqsgjbt.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRRoomGiftDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).irdyhqob.adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                if (!sRRoomGiftDialog.ikhwpfjl.isEmpty()) {
                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(sRRoomGiftDialog.rayksgxt, "/module_showroom/activity/showroom_list")) {
                        sRRoomGiftDialog.ircdkpjt().rmykpgbt(sRRoomGiftDialog.adhwqgfj);
                    } else if (sRRoomGiftDialog.ivramyku != null) {
                        List<String> listVknwsglu = SRRoomGiftDialog.vknwsglu(sRRoomGiftDialog);
                        if (listVknwsglu.isEmpty()) {
                            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.text_gift_select_recipient_tips);
                        } else {
                            sRRoomGiftDialog.ircdkpjt().rmdnweqx(sRRoomGiftDialog.ivramyku, listVknwsglu);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        final int i = 0;
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).irdyhqob.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.cmnpsoju
            public final /* synthetic */ SRRoomGiftDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        SRRoomGiftDialog.mdkepoxu(this.ivramyku);
                        break;
                    default:
                        SRRoomGiftDialog.iadhwegf(this.ivramyku);
                        break;
                }
            }
        });
        final int i2 = 1;
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.cmnpsoju
            public final /* synthetic */ SRRoomGiftDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        SRRoomGiftDialog.mdkepoxu(this.ivramyku);
                        break;
                    default:
                        SRRoomGiftDialog.iadhwegf(this.ivramyku);
                        break;
                }
            }
        });
        hnqsgjbt.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).irdyhqob.ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                FragmentManager childFragmentManager;
                Fragment fragmentVmkneqpo;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                UserBean.rayksgxt.getClass();
                UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                if (userBeanAmeqpsol != null && userBeanAmeqpsol.irdyhqob() && ((fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo((childFragmentManager = SRRoomGiftDialog.this.getChildFragmentManager()), "childFragmentManager", DialogFragment.class)) == null || !fragmentVmkneqpo.isAdded())) {
                    ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager, DialogFragment.class.getName());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).rmdnweqx.setOnCheckedChangeListener(new com.showroom.ui.dialog.ameqpsol(this, 0));
        hnqsgjbt.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).irdyhqob.vrmdykex, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.bindData.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/wallet").withInt("index", 0).navigation();
                SRRoomGiftDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).vrmdykex.cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.bindData.8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/my_leve").navigation();
                SRRoomGiftDialog.this.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.bindData.9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                if (!sRRoomGiftDialog.ikhwpfjl.isEmpty()) {
                    ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vryhnwqf.setCurrentItem(sRRoomGiftDialog.ikhwpfjl.size() - 1);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ircdkpjt().ihpsofjb.ihpsofjb((Object) null);
        rweobxtu<List<Integer>> rweobxtuVar = ircdkpjt().adhwqgfj;
        Collection collection = (Collection) rweobxtuVar.rayksgxt();
        if (collection == null || collection.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(R.string.text_gift_tab_normal);
            UserBean.rayksgxt.getClass();
            UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
            if (userBeanAmeqpsol == null || !userBeanAmeqpsol.rkepsjbu()) {
                arrayList.add(R.string.text_gift_tab_lucky);
            }
            arrayList.add(R.string.text_gift_tab_country);
            arrayList.add(R.string.text_gift_tab_custom);
            arrayList.add(R.string.text_gift_tab_my_custom);
            arrayList.add(R.string.text_gift_tab_backpack);
            rweobxtuVar.ihpsofjb(arrayList);
        }
        SRGiftViewModel sRGiftViewModelIrcdkpjt = ircdkpjt();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(1);
        arrayList2.add(10);
        arrayList2.add(77);
        arrayList2.add(99);
        arrayList2.add(188);
        arrayList2.add(777);
        arrayList2.add(1314);
        sRGiftViewModelIrcdkpjt.ikhwpfjl.ihpsofjb(arrayList2);
        sRGiftViewModelIrcdkpjt.vryhnwqf.ihpsofjb(1);
        rweobxtu<Boolean> rweobxtuVar2 = ircdkpjt().cdhnwfbx;
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
        rweobxtuVar2.ihpsofjb(Boolean.valueOf(userBeanAmeqpsol2 != null && userBeanAmeqpsol2.irdyhqob()));
        ircdkpjt().irdyhqob();
        ircdkpjt().vrmdykex();
        ircdkpjt().ikhwpfjl();
        ircdkpjt().cmdkheqj();
        ircdkpjt().ivramyku.ihpsofjb(this.rayksgxt);
        ircdkpjt().rmdnweqx.ihpsofjb(new Pair(SRGiftViewModel.GiftTopType.UNSELECTED, null));
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_room_gift, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.clDialogGiftNumBg;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clDialogGiftNumBg, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.clGiftRecipient;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clGiftRecipient, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.closeView;
                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.closeView, constraintLayoutInflate);
                    if (viewIcdkqoxt2 != null) {
                        i = R.id.flGiftDialog;
                        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flGiftDialog, constraintLayoutInflate);
                        if (frameLayoutIcdkqoxt != null) {
                            i = R.id.giftBg;
                            View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.giftBg, constraintLayoutInflate);
                            if (viewIcdkqoxt3 != null) {
                                i = R.id.ilGiftTab;
                                LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ilGiftTab, constraintLayoutInflate);
                                if (linearLayoutIcdkqoxt != null) {
                                    int i2 = R.id.bagIndicator;
                                    View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bagIndicator, linearLayoutIcdkqoxt);
                                    if (viewIcdkqoxt4 != null) {
                                        i2 = R.id.cl_bag;
                                        ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_bag, linearLayoutIcdkqoxt);
                                        if (constraintLayoutIcdkqoxt2 != null) {
                                            i2 = R.id.divider;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.divider, linearLayoutIcdkqoxt) != null) {
                                                i2 = R.id.iv_dialog_gift_backpack;
                                                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_dialog_gift_backpack, linearLayoutIcdkqoxt);
                                                if (imageViewIcdkqoxt != null) {
                                                    i2 = R.id.mi_dialog_gift;
                                                    TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_dialog_gift, linearLayoutIcdkqoxt);
                                                    if (tabLayoutIcdkqoxt != null) {
                                                        i2 = R.id.tvBag;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBag, linearLayoutIcdkqoxt);
                                                        if (textViewIcdkqoxt != null) {
                                                            akeqsjxt.cmnpsoju cmnpsojuVar = new akeqsjxt.cmnpsoju(linearLayoutIcdkqoxt, viewIcdkqoxt4, constraintLayoutIcdkqoxt2, imageViewIcdkqoxt, tabLayoutIcdkqoxt, textViewIcdkqoxt);
                                                            i = R.id.ilLevel;
                                                            LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ilLevel, constraintLayoutInflate);
                                                            if (linearLayoutIcdkqoxt2 != null) {
                                                                int i3 = R.id.ibtn_dialog_gift_quest;
                                                                ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ibtn_dialog_gift_quest, linearLayoutIcdkqoxt2);
                                                                if (imageButtonIcdkqoxt != null) {
                                                                    i3 = R.id.pro_dialog_gift;
                                                                    ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pro_dialog_gift, linearLayoutIcdkqoxt2);
                                                                    if (progressBarIcdkqoxt != null) {
                                                                        i3 = R.id.tv_dialog_gift_level;
                                                                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_level, linearLayoutIcdkqoxt2);
                                                                        if (imageViewIcdkqoxt2 != null) {
                                                                            i3 = R.id.tv_dialog_gift_level_tip;
                                                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_level_tip, linearLayoutIcdkqoxt2);
                                                                            if (textViewIcdkqoxt2 != null) {
                                                                                vdwqojbx vdwqojbxVar = new vdwqojbx(linearLayoutIcdkqoxt2, imageButtonIcdkqoxt, progressBarIcdkqoxt, imageViewIcdkqoxt2, textViewIcdkqoxt2, 0);
                                                                                i = R.id.ilSendButton;
                                                                                LinearLayout linearLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ilSendButton, constraintLayoutInflate);
                                                                                if (linearLayoutIcdkqoxt3 != null) {
                                                                                    int i4 = R.id.btn_dialog_gift_send;
                                                                                    MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_dialog_gift_send, linearLayoutIcdkqoxt3);
                                                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                                                        i4 = R.id.cl_dialog_gift_select;
                                                                                        LinearLayout linearLayoutIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dialog_gift_select, linearLayoutIcdkqoxt3);
                                                                                        if (linearLayoutIcdkqoxt4 != null) {
                                                                                            i4 = R.id.iv_dialog_gift_gold;
                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_dialog_gift_gold, linearLayoutIcdkqoxt3) != null) {
                                                                                                i4 = R.id.iv_gift_firsts;
                                                                                                ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_gift_firsts, linearLayoutIcdkqoxt3);
                                                                                                if (imageViewIcdkqoxt3 != null) {
                                                                                                    i4 = R.id.tv_dialog_gift_count;
                                                                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_count, linearLayoutIcdkqoxt3);
                                                                                                    if (textViewIcdkqoxt3 != null) {
                                                                                                        i4 = R.id.tv_dialog_gift_gold;
                                                                                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_gold, linearLayoutIcdkqoxt3);
                                                                                                        if (textViewIcdkqoxt4 != null) {
                                                                                                            i4 = R.id.tv_dialog_gift_recharge;
                                                                                                            LinearLayout linearLayoutIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_dialog_gift_recharge, linearLayoutIcdkqoxt3);
                                                                                                            if (linearLayoutIcdkqoxt5 != null) {
                                                                                                                akeqsjxt.ivramyku ivramykuVar = new akeqsjxt.ivramyku(linearLayoutIcdkqoxt3, marqueeTextViewIcdkqoxt, linearLayoutIcdkqoxt4, imageViewIcdkqoxt3, textViewIcdkqoxt3, textViewIcdkqoxt4, linearLayoutIcdkqoxt5);
                                                                                                                i = R.id.radioDialogGiftNum1;
                                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDialogGiftNum1, constraintLayoutInflate) != null) {
                                                                                                                    i = R.id.radioDialogGiftNum10;
                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDialogGiftNum10, constraintLayoutInflate) != null) {
                                                                                                                        i = R.id.radioDialogGiftNum1314;
                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDialogGiftNum1314, constraintLayoutInflate) != null) {
                                                                                                                            i = R.id.radioDialogGiftNum188;
                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDialogGiftNum188, constraintLayoutInflate) != null) {
                                                                                                                                i = R.id.radioDialogGiftNum77;
                                                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDialogGiftNum77, constraintLayoutInflate) != null) {
                                                                                                                                    i = R.id.radioDialogGiftNum777;
                                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDialogGiftNum777, constraintLayoutInflate) != null) {
                                                                                                                                        i = R.id.radioDialogGiftNum99;
                                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.radioDialogGiftNum99, constraintLayoutInflate) != null) {
                                                                                                                                            i = R.id.rvGiftRecipient;
                                                                                                                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvGiftRecipient, constraintLayoutInflate);
                                                                                                                                            if (recyclerViewIcdkqoxt != null) {
                                                                                                                                                i = R.id.selectGiftNumberView;
                                                                                                                                                RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.selectGiftNumberView, constraintLayoutInflate);
                                                                                                                                                if (radioGroupIcdkqoxt != null) {
                                                                                                                                                    i = R.id.tvGiftSelectAll;
                                                                                                                                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvGiftSelectAll, constraintLayoutInflate);
                                                                                                                                                    if (textViewIcdkqoxt5 != null) {
                                                                                                                                                        i = R.id.vInterval;
                                                                                                                                                        View viewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vInterval, constraintLayoutInflate);
                                                                                                                                                        if (viewIcdkqoxt5 != null) {
                                                                                                                                                            i = R.id.vTopLine;
                                                                                                                                                            View viewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vTopLine, constraintLayoutInflate);
                                                                                                                                                            if (viewIcdkqoxt6 != null) {
                                                                                                                                                                i = R.id.vpDialogGift;
                                                                                                                                                                ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vpDialogGift, constraintLayoutInflate);
                                                                                                                                                                if (viewPager2Icdkqoxt != null) {
                                                                                                                                                                    return new ivhgbltu(constraintLayoutInflate, viewIcdkqoxt, constraintLayoutIcdkqoxt, viewIcdkqoxt2, frameLayoutIcdkqoxt, viewIcdkqoxt3, cmnpsojuVar, vdwqojbxVar, ivramykuVar, recyclerViewIcdkqoxt, radioGroupIcdkqoxt, textViewIcdkqoxt5, viewIcdkqoxt5, viewIcdkqoxt6, viewPager2Icdkqoxt);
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
                                                                                    throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutIcdkqoxt3.getResources().getResourceName(i4)));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutIcdkqoxt2.getResources().getResourceName(i3)));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutIcdkqoxt.getResources().getResourceName(i2)));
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

    public final SRGiftViewModel ircdkpjt() {
        return (SRGiftViewModel) this.vrmdykex.getValue();
    }

    public final void irmysgfb() {
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).cmdkheqj.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        RecyclerView recyclerView = ((ivhgbltu) ((BaseDialogFragment) this).mBinding).cmdkheqj;
        SRGiftRecipientAdapter sRGiftRecipientAdapter = this.cmdkheqj;
        recyclerView.setAdapter(sRGiftRecipientAdapter);
        ((com.chad.library.adapter.base.vmkneqpo) sRGiftRecipientAdapter).irdyhqob = new com.beauty.dialog.vmkneqpo(this, 29);
        hnqsgjbt.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).rmykpgbt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog$initGiftRecipientSelector$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRRoomGiftDialog sRRoomGiftDialog = this.rayksgxt;
                boolean zIsSelected = ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).rmykpgbt.isSelected();
                SRGiftRecipientAdapter sRGiftRecipientAdapter2 = sRRoomGiftDialog.cmdkheqj;
                if (zIsSelected) {
                    sRGiftRecipientAdapter2.irneqjbt(EmptyList.rayksgxt);
                } else {
                    Iterable iterable = ((com.chad.library.adapter.base.vmkneqpo) sRGiftRecipientAdapter2).neqsfblt;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(iterable, "mGiftRecipientAdapter.data");
                    Iterable iterable2 = iterable;
                    ArrayList arrayList = new ArrayList(kotlin.collections.ircmdwst.cmdkheqj(iterable2, 10));
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((SRGiftRecipientAdapter.vmkneqpo) it2.next()).vmkneqpo);
                    }
                    sRGiftRecipientAdapter2.irneqjbt(arrayList);
                }
                sRRoomGiftDialog.vakesoft();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public final void onDestroyView() {
        cmnpsoju cmnpsojuVar = this.rmykpgbt;
        if (cmnpsojuVar != null) {
            try {
                ((ivhgbltu) ((BaseDialogFragment) this).mBinding).vryhnwqf.unregisterOnPageChangeCallback(cmnpsojuVar);
            } catch (Exception unused) {
            }
        }
        try {
            ((ivhgbltu) ((BaseDialogFragment) this).mBinding).vryhnwqf.setAdapter((RecyclerView.Adapter) null);
        } catch (Exception unused2) {
        }
        try {
            ((ivhgbltu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.ikhwpfjl.removeAllTabs();
            ((ivhgbltu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.ikhwpfjl.clearOnTabSelectedListeners();
        } catch (Exception unused3) {
        }
        this.ikhwpfjl.clear();
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).cmdkheqj.setAdapter((RecyclerView.Adapter) null);
        this.rmdnweqx = null;
        this.rmykpgbt = null;
        super.onDestroyView();
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).rmdnweqx.requestLayout();
        ((com.showroom.ui.viewmodel.vrmdykex) this.irdyhqob.getValue()).vryhnwqf.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<List<? extends com.showroom.ui.viewmodel.vrmdykex.cmnpsoju>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends com.showroom.ui.viewmodel.vrmdykex.cmnpsoju> list) {
                List<? extends com.showroom.ui.viewmodel.vrmdykex.cmnpsoju> slots = list;
                SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(sRRoomGiftDialog.rayksgxt, "/module_showroom/activity/showroom_list")) {
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(slots, "slots");
                    SRRoomGiftDialog.dkqsgfxu(sRRoomGiftDialog, slots);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<List<? extends Integer>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends Integer> list) throws NullPointerException {
                List<? extends Integer> titleList = list;
                SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                ArrayList<Fragment> arrayList = sRRoomGiftDialog.ikhwpfjl;
                arrayList.clear();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(titleList, "titleList");
                Iterator it = ((Iterable) titleList).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue == R.string.text_gift_tab_backpack) {
                        arrayList.add(new SRGiftBackpackFragment());
                    } else {
                        SRGiftFragment.cmdkheqj.getClass();
                        SRGiftFragment sRGiftFragment = new SRGiftFragment();
                        Bundle bundle = new Bundle();
                        bundle.putInt("name_string_id", iIntValue);
                        sRGiftFragment.setArguments(bundle);
                        arrayList.add(sRGiftFragment);
                    }
                }
                sRRoomGiftDialog.vayhefxu(titleList);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRGiftViewModel sRGiftViewModelIrcdkpjt = ircdkpjt();
        sRGiftViewModelIrcdkpjt.vrmdykex.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    SRRoomGiftDialog.this.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRGiftViewModel sRGiftViewModelIrcdkpjt2 = ircdkpjt();
        sRGiftViewModelIrcdkpjt2.irdyhqob.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                    if (userBeanAmeqpsol == null || !userBeanAmeqpsol.irdyhqob()) {
                        FragmentManager childFragmentManager = sRRoomGiftDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(childFragmentManager, DialogFragment.class.getName());
                        }
                    } else {
                        FragmentManager childFragmentManager2 = sRRoomGiftDialog.getChildFragmentManager();
                        Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(childFragmentManager2, "childFragmentManager", DialogFragment.class);
                        if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                            ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(childFragmentManager2, DialogFragment.class.getName());
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cdhnwfbx.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2 != null) {
                    boolean zBooleanValue = bool2.booleanValue();
                    ImageView imageView = ((ivhgbltu) ((BaseDialogFragment) SRRoomGiftDialog.this).mBinding).irdyhqob.ameqpsol;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ilSendButton.ivGiftFirsts");
                    hnqsgjbt.adhwqgfj(imageView, zBooleanValue);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vryhnwqf.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                Integer num2 = num;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                    ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).irdyhqob.rayksgxt.setText(String.valueOf(iIntValue));
                    ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).irdyhqob.rayksgxt.setSelected(false);
                    ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).cmnpsoju.setVisibility(8);
                    ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).rmdnweqx.setVisibility(8);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cmdkheqj.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<dynepgxu, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dynepgxu dynepgxuVar) {
                dynepgxu dynepgxuVar2 = dynepgxuVar;
                if (dynepgxuVar2 != null) {
                    SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                    myweqsfj.rmykpgbt(((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vrmdykex.adhwqgfj, dynepgxuVar2.ameqpsol(), iramdesf.vmkneqpo(40), iramdesf.vmkneqpo(20), 0);
                    ProgressBar progressBar = ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vrmdykex.ivramyku;
                    Double dIkhwpfjl = dynepgxuVar2.ikhwpfjl();
                    progressBar.setProgress(dIkhwpfjl != null ? (int) (dIkhwpfjl.doubleValue() * ((double) 100)) : 0);
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(dynepgxuVar2.vrmdykex(), Boolean.TRUE)) {
                        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vrmdykex.ameqpsol.setText(StringExtKt.rayksgxt(R.string.text_your_level_upgraded));
                    } else {
                        ivknsgbu ivknsgbuVar = new ivknsgbu();
                        ivknsgbuVar.vmkneqpo.append(String.format(StringExtKt.rayksgxt(R.string.text_gift_wealth_level_format), Arrays.copyOf(new Object[]{dynepgxuVar2.adhwqgfj(), dynepgxuVar2.ivramyku()}, 2)));
                        String strValueOf = String.valueOf(dynepgxuVar2.adhwqgfj());
                        Context context = ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vrmdykex.ameqpsol.getContext();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(context, "mBinding.ilLevel.tvDialogGiftLevelTip.context");
                        ivknsgbuVar.ivramyku(strValueOf, com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_fdcb0a, context), true, SpanUtil.Which.rayksgxt);
                        ivknsgbuVar.adhwqgfj(((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vrmdykex.ameqpsol);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ihpsofjb.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                TextView textView = ((ivhgbltu) ((BaseDialogFragment) SRRoomGiftDialog.this).mBinding).irdyhqob.ivramyku;
                if (str2 == null) {
                    str2 = "--";
                }
                textView.setText(str2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmdnweqx.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.9
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair) {
                SRGiftViewModel.GiftTopType giftTopType;
                Pair<? extends SRGiftViewModel.GiftTopType, ? extends VoiceRoomGiftBean.VoiceRoomGiftBeanItem.GiftDisplayVO> pair2 = pair;
                if (pair2 != null && (giftTopType = (SRGiftViewModel.GiftTopType) pair2.rayksgxt) != null) {
                    SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                    FragmentManager childFragmentManager = sRRoomGiftDialog.getChildFragmentManager();
                    String str = giftTopType.rayksgxt;
                    Fragment fragmentIvhgbltu = childFragmentManager.ivhgbltu(str);
                    Class cls = fragmentIvhgbltu != null ? fragmentIvhgbltu.getClass() : null;
                    Class<? extends Fragment> cls2 = giftTopType.ivramyku;
                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(cls, cls2)) {
                        ViewGroup.LayoutParams layoutParams = ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ivramyku.getLayoutParams();
                        layoutParams.height = com.example.common.utils.ikhwpfjl.vmkneqpo(giftTopType.adhwqgfj);
                        ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ivramyku.setLayoutParams(layoutParams);
                        FragmentManager childFragmentManager2 = sRRoomGiftDialog.getChildFragmentManager();
                        childFragmentManager2.getClass();
                        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(childFragmentManager2);
                        vmkneqpoVar.vrmdykex(str, ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ivramyku.getId(), cls2);
                        vmkneqpoVar.vrdkhpbx();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ivramyku.adhwqgfj(viewLifecycleOwner, new ameqpsol(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog.setLiveDataObserve.10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(str, "/module_showroom/activity/showroom_list");
                SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
                if (zVmkneqpo) {
                    FrameLayout frameLayout = ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ivramyku;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(frameLayout, "mBinding.flGiftDialog");
                    hnqsgjbt.adhwqgfj(frameLayout, true);
                } else {
                    FrameLayout frameLayout2 = ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).ivramyku;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(frameLayout2, "mBinding.flGiftDialog");
                    hnqsgjbt.adhwqgfj(frameLayout2, false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vakesoft() {
        TextView textView = ((ivhgbltu) ((BaseDialogFragment) this).mBinding).rmykpgbt;
        SRGiftRecipientAdapter sRGiftRecipientAdapter = this.cmdkheqj;
        Collection collection = ((com.chad.library.adapter.base.vmkneqpo) sRGiftRecipientAdapter).neqsfblt;
        kotlin.jvm.internal.cdhnwfbx.ivramyku(collection, "mGiftRecipientAdapter.data");
        textView.setSelected(!collection.isEmpty() && kotlin.collections.neqsfblt.cmhnepox(sRGiftRecipientAdapter.iramdesf).size() == ((com.chad.library.adapter.base.vmkneqpo) sRGiftRecipientAdapter).neqsfblt.size());
    }

    public final void vayhefxu(final List<Integer> list) throws NullPointerException {
        TabLayout.TabView tabView;
        ViewPager2 viewPager2 = ((ivhgbltu) ((BaseDialogFragment) this).mBinding).vryhnwqf;
        ArrayList<Fragment> arrayList = this.ikhwpfjl;
        viewPager2.setOffscreenPageLimit(arrayList.size());
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).vryhnwqf.setAdapter(new rdynqpgu.ameqpsol(this, arrayList));
        TabLayout tabLayout = ((ivhgbltu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.ikhwpfjl;
        tabLayout.removeAllTabs();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tabLayout.addTab(tabLayout.newTab().setText(getString(((Number) it.next()).intValue())));
        }
        this.rmdnweqx = tabLayout.getTabAt(0);
        TabLayout.Tab tabAt = tabLayout.getTabAt(list.size() - 1);
        if (tabAt != null && (tabView = tabAt.view) != null) {
            hnqsgjbt.adhwqgfj(tabView, false);
        }
        tabLayout.clearOnTabSelectedListeners();
        tabLayout.addOnTabSelectedListener(new vmkneqpo());
        cmnpsoju cmnpsojuVar = new cmnpsoju(this, list);
        this.rmykpgbt = cmnpsojuVar;
        ((ivhgbltu) ((BaseDialogFragment) this).mBinding).vryhnwqf.unregisterOnPageChangeCallback(cmnpsojuVar);
        ViewPager2 viewPager3 = ((ivhgbltu) ((BaseDialogFragment) this).mBinding).vryhnwqf;
        cmnpsoju cmnpsojuVar2 = this.rmykpgbt;
        kotlin.jvm.internal.cdhnwfbx.ameqpsol(cmnpsojuVar2);
        viewPager3.registerOnPageChangeCallback(cmnpsojuVar2);
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((ivhgbltu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomGiftDialog$initMagicIndicator$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it2 = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                SRRoomGiftDialog sRRoomGiftDialog = this.rayksgxt;
                if (!sRRoomGiftDialog.ikhwpfjl.isEmpty()) {
                    ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vryhnwqf.setCurrentItem(list.size() - 1);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    public static final class vmkneqpo implements TabLayout.OnTabSelectedListener {
        public vmkneqpo() {
        }

        public final void onTabSelected(TabLayout.Tab tab) {
            SRRoomGiftDialog sRRoomGiftDialog = SRRoomGiftDialog.this;
            sRRoomGiftDialog.rmdnweqx = tab;
            if (tab != null) {
                ((ivhgbltu) ((BaseDialogFragment) sRRoomGiftDialog).mBinding).vryhnwqf.setCurrentItem(tab.getPosition());
            }
        }

        public final void onTabReselected(TabLayout.Tab tab) {
        }

        public final void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}