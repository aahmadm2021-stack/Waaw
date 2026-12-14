package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Canvas;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.keqpflxu;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.SystemConfigManager;
import com.example.common.utils.hnqsgjbt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.net.retrofit.bean.CpCarBean;
import com.net.retrofit.bean.ExtendResources;
import com.net.retrofit.bean.MallBean;
import com.net.retrofit.bean.UserWearUsingResponse;
import com.voiceroom.base.BaseActivity;
import com.wanxing.module_main.contract.ResourceGoodsType;
import com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackAvatarFrameFragment;
import com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackBubbleFragment;
import com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackEntryBannerFragment;
import com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackMicWaveFragment;
import com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackProfileCardFragment;
import com.wanxing.module_main.ui.fragment.userBackpack.UserBackpackRidesFragment;
import com.wanxing.module_main.ui.viewmodel.userBackpack.UserBackpackViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.iykhqblx;

public final class UserBackpackActivity extends BaseActivity<radynpso.rayksgxt> implements com.wanxing.module_main.ui.adapter.rmykpgbt.vmkneqpo {
    public static final int cdhnwfbx;
    public static final int ircmdwst;
    public static final int rachnptu;
    public com.wanxing.module_main.ui.adapter.rmykpgbt cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public int vrdkhpbx;
    public int vrmdykex;
    public final ArrayList<ameqpsol> rmdnweqx = new ArrayList<>();
    public final ArrayList<Fragment> rmykpgbt = new ArrayList<>();
    public final PagerSnapHelper ihpsofjb = new PagerSnapHelper();
    public final ArrayList<ivaepsbu.vmkneqpo> vryhnwqf = new ArrayList<>();

    public static final class ameqpsol {
        public final SystemConfigManager.SystemBadgeType cmnpsoju;
        public final int vmkneqpo;

        public ameqpsol(int i, SystemConfigManager.SystemBadgeType tabType) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(tabType, "tabType");
            this.vmkneqpo = i;
            this.cmnpsoju = tabType;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ameqpsol)) {
                return false;
            }
            ameqpsol ameqpsolVar = (ameqpsol) obj;
            return this.vmkneqpo == ameqpsolVar.vmkneqpo && this.cmnpsoju == ameqpsolVar.cmnpsoju;
        }

        public final int hashCode() {
            return this.cmnpsoju.hashCode() + (Integer.hashCode(this.vmkneqpo) * 31);
        }

        public final String toString() {
            return "UserBackpackTabBean(tabId=" + this.vmkneqpo + ", tabType=" + this.cmnpsoju + ")";
        }
    }

    public final class cmnpsoju extends RecyclerView.ItemDecoration {
        public cmnpsoju(UserBackpackActivity userBackpackActivity) {
        }

        public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(c, "c");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(parent, "parent");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(state, "state");
            int width = parent.getWidth() / 2;
            keqpflxu it = kotlin.reflect.cdhnwfbx.rmkwqpsb(parent).iterator();
            while (true) {
                keqpflxu keqpflxuVar = it;
                if (!keqpflxuVar.hasNext()) {
                    return;
                }
                View view = (View) keqpflxuVar.next();
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(0.0f);
                int left = view.getLeft();
                int i = UserBackpackActivity.cdhnwfbx;
                float fAbs = Math.abs(((i / 2) + left) - width);
                float f = i;
                float fVmkneqpo = cmyqfblx.vryhnwqf.vmkneqpo(fAbs / (f * 2.0f), 0.0f, 1.0f);
                float f2 = 1.0f - (0.28f * fVmkneqpo);
                view.setScaleX(f2);
                view.setScaleY(f2);
                view.setAlpha(1.0f - (fVmkneqpo * 0.5f));
                view.setTranslationY(fAbs < f / 2.0f ? UserBackpackActivity.rachnptu : UserBackpackActivity.ircmdwst);
            }
        }
    }

    public static final class ikhwpfjl implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ikhwpfjl(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public static final class ivramyku extends ViewPager2.OnPageChangeCallback {
        public ivramyku() {
        }

        public final void onPageSelected(int i) {
            List<iykhqblx> list;
            List<iykhqblx> list2;
            UserBackpackActivity userBackpackActivity = UserBackpackActivity.this;
            com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar = userBackpackActivity.cmdkheqj;
            int size = (rmykpgbtVar == null || (list2 = rmykpgbtVar.rayksgxt) == null) ? 0 : list2.size();
            if (size == 0) {
                return;
            }
            userBackpackActivity.adynwesg().rayksgxt.scrollToPosition((1073741823 - (1073741823 % size)) + i);
            androidx.lifecycle.rweobxtu<iykhqblx> rweobxtuVar = userBackpackActivity.dkqsgfxu().vryhnwqf;
            com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar2 = userBackpackActivity.cmdkheqj;
            rweobxtuVar.ihpsofjb((rmykpgbtVar2 == null || (list = rmykpgbtVar2.rayksgxt) == null) ? null : (iykhqblx) list.get(i % size));
        }
    }

    public static final class rayksgxt extends RecyclerView.OnScrollListener {
        public rayksgxt() {
        }

        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
            List<iykhqblx> list;
            List<iykhqblx> list2;
            View viewFindSnapView;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0) {
                int i2 = UserBackpackActivity.cdhnwfbx;
                UserBackpackActivity userBackpackActivity = UserBackpackActivity.this;
                RecyclerView.LayoutManager layoutManager = userBackpackActivity.adynwesg().rayksgxt.getLayoutManager();
                int position = -1;
                if (layoutManager != null && (viewFindSnapView = userBackpackActivity.ihpsofjb.findSnapView(layoutManager)) != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                }
                com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar = userBackpackActivity.cmdkheqj;
                int size = (rmykpgbtVar == null || (list2 = rmykpgbtVar.rayksgxt) == null) ? 0 : list2.size();
                if (size == 0) {
                    return;
                }
                int i3 = position % size;
                androidx.lifecycle.rweobxtu<iykhqblx> rweobxtuVar = userBackpackActivity.dkqsgfxu().vryhnwqf;
                com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar2 = userBackpackActivity.cmdkheqj;
                rweobxtuVar.ihpsofjb((rmykpgbtVar2 == null || (list = rmykpgbtVar2.rayksgxt) == null) ? null : (iykhqblx) list.get(i3));
                com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar3 = userBackpackActivity.cmdkheqj;
                androidx.lifecycle.rweobxtu<Integer> rweobxtuVar2 = rmykpgbtVar3 != null ? rmykpgbtVar3.ikhwpfjl : null;
                if (rweobxtuVar2 != null) {
                    rweobxtuVar2.ihpsofjb(Integer.valueOf(position));
                }
                com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar4 = userBackpackActivity.cmdkheqj;
                if (rmykpgbtVar4 != null) {
                    rmykpgbtVar4.notifyDataSetChanged();
                }
                userBackpackActivity.adynwesg().irdyhqob.setCurrentItem(i3);
            }
        }
    }

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        cdhnwfbx = (int) adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDimension(R.dimen.sw_75dp);
        rachnptu = (int) adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDimension(R.dimen.sw_61dp);
        ircmdwst = (int) adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo().getResources().getDimension(R.dimen.sw_54dp);
    }

    public UserBackpackActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(UserBackpackViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.UserBackpackActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.UserBackpackActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.UserBackpackActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public final UserBackpackViewModel dkqsgfxu() {
        return (UserBackpackViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().rmykpgbt();
        dkqsgfxu().vryhnwqf.adhwqgfj(this, new ikhwpfjl(new irckwqgf.rmykpgbt<iykhqblx, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserBackpackActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(iykhqblx iykhqblxVar) {
                iykhqblx iykhqblxVar2 = iykhqblxVar;
                ImageView imageView = this.rayksgxt.adynwesg().ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivPlay");
                String strVrmdykex = iykhqblxVar2 != null ? iykhqblxVar2.vrmdykex() : null;
                kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                hnqsgjbt.adhwqgfj(imageView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVrmdykex, "YES"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().rmykpgbt.adhwqgfj(this, new ikhwpfjl(new irckwqgf.rmykpgbt<UserWearUsingResponse, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserBackpackActivity$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UserWearUsingResponse userWearUsingResponse) {
                View viewFindSnapView;
                List<iykhqblx> list;
                UserWearUsingResponse userWearUsingResponse2 = userWearUsingResponse;
                if (userWearUsingResponse2 != null) {
                    UserBackpackActivity userBackpackActivity = this.rayksgxt;
                    com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar = userBackpackActivity.cmdkheqj;
                    int size = (rmykpgbtVar == null || (list = rmykpgbtVar.rayksgxt) == null) ? 0 : list.size();
                    if (size > 0) {
                        RecyclerView.LayoutManager layoutManager = userBackpackActivity.adynwesg().rayksgxt.getLayoutManager();
                        int position = (layoutManager == null || (viewFindSnapView = userBackpackActivity.ihpsofjb.findSnapView(layoutManager)) == null) ? -1 : layoutManager.getPosition(viewFindSnapView);
                        if (position != -1) {
                            userBackpackActivity.vrdkhpbx = position % size;
                        }
                    }
                    userBackpackActivity.cmdkheqj = new com.wanxing.module_main.ui.adapter.rmykpgbt(userWearUsingResponse2, userBackpackActivity, Integer.MAX_VALUE);
                    userBackpackActivity.adynwesg().rayksgxt.setAdapter(userBackpackActivity.cmdkheqj);
                    int size2 = userWearUsingResponse2.size();
                    if (size2 != 0) {
                        int i = 1073741823 - (1073741823 % size2);
                        int i2 = userBackpackActivity.vrdkhpbx;
                        int i3 = size2 - 1;
                        if (i2 > i3) {
                            i2 = i3;
                        }
                        int i4 = i + i2;
                        userBackpackActivity.adynwesg().rayksgxt.scrollToPosition(i4);
                        com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar2 = userBackpackActivity.cmdkheqj;
                        androidx.lifecycle.rweobxtu<Integer> rweobxtuVar = rmykpgbtVar2 != null ? rmykpgbtVar2.ikhwpfjl : null;
                        if (rweobxtuVar != null) {
                            rweobxtuVar.ihpsofjb(Integer.valueOf(i4));
                        }
                        com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar3 = userBackpackActivity.cmdkheqj;
                        if (rmykpgbtVar3 != null) {
                            rmykpgbtVar3.notifyDataSetChanged();
                        }
                        userBackpackActivity.dkqsgfxu().vryhnwqf.ihpsofjb(kotlin.collections.neqsfblt.ivhgbltu(userWearUsingResponse2, userBackpackActivity.vrdkhpbx));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().vrdkhpbx.adhwqgfj(this, new ikhwpfjl(new irckwqgf.rmykpgbt<List<? extends String>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserBackpackActivity$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends String> list) {
                List<? extends String> list2 = list;
                if (list2 != null) {
                    boolean zIsEmpty = list2.isEmpty();
                    UserBackpackActivity userBackpackActivity = this.rayksgxt;
                    if (zIsEmpty) {
                        Iterator it = userBackpackActivity.vryhnwqf.iterator();
                        while (it.hasNext()) {
                            hnqsgjbt.adhwqgfj(((ivaepsbu.vmkneqpo) it.next()).ikhwpfjl, false);
                        }
                    } else {
                        for (ivaepsbu.vmkneqpo vmkneqpoVar : userBackpackActivity.vryhnwqf) {
                            boolean zRachnptu = kotlin.collections.neqsfblt.rachnptu((Iterable) list2, vmkneqpoVar.getTag());
                            View view = vmkneqpoVar.ikhwpfjl;
                            if (zRachnptu) {
                                hnqsgjbt.adhwqgfj(view, true);
                            } else {
                                hnqsgjbt.adhwqgfj(view, false);
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_activity_mine_user_backpack, (ViewGroup) null, false);
        int i = R.id.iv_back;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.iv_play;
            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_play, constraintLayoutInflate);
            if (imageViewIcdkqoxt2 != null) {
                i = R.id.mi_user_backpack;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_user_backpack, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    i = R.id.sbv_title_bar;
                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate);
                    if (viewIcdkqoxt != null) {
                        i = R.id.tab_user_backpack_title;
                        TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tab_user_backpack_title, constraintLayoutInflate);
                        if (tabLayoutIcdkqoxt != null) {
                            i = R.id.tv_mall_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_mall_title, constraintLayoutInflate) != null) {
                                i = R.id.view_mall_item;
                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_mall_item, constraintLayoutInflate);
                                if (viewIcdkqoxt2 != null) {
                                    i = R.id.view_user_backpack;
                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_user_backpack, constraintLayoutInflate);
                                    if (viewIcdkqoxt3 != null) {
                                        i = R.id.vp_user_backpack;
                                        ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_user_backpack, constraintLayoutInflate);
                                        if (viewPager2Icdkqoxt != null) {
                                            return new radynpso.rayksgxt(constraintLayoutInflate, imageViewIcdkqoxt, imageViewIcdkqoxt2, recyclerViewIcdkqoxt, viewIcdkqoxt, tabLayoutIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3, viewPager2Icdkqoxt);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        vcdkgjlt();
        this.vrmdykex = getIntent().getIntExtra("index", 0);
        RecyclerView recyclerView = adynwesg().rayksgxt;
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        int iAmeqpsol = (com.example.common.utils.ikhwpfjl.ameqpsol() - cdhnwfbx) / 2;
        recyclerView.setPadding(iAmeqpsol, 0, iAmeqpsol, 0);
        recyclerView.addItemDecoration(new cmnpsoju(this));
        this.ihpsofjb.attachToRecyclerView(recyclerView);
        ArrayList<ameqpsol> arrayList = this.rmdnweqx;
        arrayList.add(new ameqpsol(R.string.text_user_avatar_frame, SystemConfigManager.SystemBadgeType.rayksgxt));
        ArrayList<Fragment> arrayList2 = this.rmykpgbt;
        arrayList2.add(new UserBackpackAvatarFrameFragment());
        arrayList.add(new ameqpsol(R.string.text_user_rides, SystemConfigManager.SystemBadgeType.ivramyku));
        arrayList2.add(new UserBackpackRidesFragment());
        arrayList.add(new ameqpsol(R.string.text_user_entry_banner, SystemConfigManager.SystemBadgeType.adhwqgfj));
        arrayList2.add(new UserBackpackEntryBannerFragment());
        arrayList.add(new ameqpsol(R.string.text_user_bubble, SystemConfigManager.SystemBadgeType.ikhwpfjl));
        arrayList2.add(new UserBackpackBubbleFragment());
        arrayList.add(new ameqpsol(R.string.text_user_mic_wave, SystemConfigManager.SystemBadgeType.vrmdykex));
        arrayList2.add(new UserBackpackMicWaveFragment());
        arrayList.add(new ameqpsol(R.string.text_user_profile_card, SystemConfigManager.SystemBadgeType.irdyhqob));
        arrayList2.add(new UserBackpackProfileCardFragment());
        rdynqpgu.ameqpsol ameqpsolVar = new rdynqpgu.ameqpsol(this, arrayList2);
        ViewPager2 viewPager2 = adynwesg().irdyhqob;
        viewPager2.setAdapter(ameqpsolVar);
        viewPager2.setOffscreenPageLimit(arrayList.size());
        viewPager2.setCurrentItem(this.vrmdykex);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        radynpso.rayksgxt rayksgxtVarAdynwesg = adynwesg();
        final int i = 0;
        rayksgxtVarAdynwesg.cmnpsoju.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ivhgbltu
            public final /* synthetic */ UserBackpackActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                MallBean mallBean;
                UserBackpackActivity this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = UserBackpackActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i3 = UserBackpackActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        iykhqblx iykhqblxVar = (iykhqblx) this$0.dkqsgfxu().vryhnwqf.rayksgxt();
                        if (iykhqblxVar != null) {
                            String strVrmdykex = iykhqblxVar.vrmdykex();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVrmdykex, "YES")) {
                                String strIkhwpfjl = iykhqblxVar.ikhwpfjl();
                                ResourceGoodsType.vmkneqpo vmkneqpoVar = ResourceGoodsType.ikhwpfjl;
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "AVATAR_FRAME")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.irdyhqob(), iykhqblxVar.rayksgxt(), false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 66715581, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "RIDE")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.irdyhqob(), iykhqblxVar.rayksgxt(), false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 66715581, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "SLOT_EFFECT")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 67108797, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "BUBBLE")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.irdyhqob(), (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 66977725, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "CUTE_ID_CARD")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 67108797, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "MIC_WAVE")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 67108797, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "ROOM_CARD")) {
                                    String strIkhwpfjl2 = iykhqblxVar.ikhwpfjl();
                                    String strRmdnweqx = iykhqblxVar.rmdnweqx();
                                    mallBean = new MallBean((String) null, strIkhwpfjl2, (String) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.rayksgxt(), false, false, new ExtendResources(iykhqblxVar.rmykpgbt(), strRmdnweqx, iykhqblxVar.cmnpsoju(), iykhqblxVar.vmkneqpo(), iykhqblxVar.ameqpsol()), (String) null, (String) null, (String) null, (CpCarBean) null, 64749565, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "CUTE_ID")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, iykhqblxVar.ivramyku(), (CpCarBean) null, 50331581, (kotlin.jvm.internal.rmykpgbt) null);
                                } else {
                                    mallBean = null;
                                }
                                if (mallBean != null) {
                                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                    imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/activity/resourcePreview").withSerializable("mallBean", mallBean).navigation();
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        });
        radynpso.rayksgxt rayksgxtVarAdynwesg2 = adynwesg();
        final int i2 = 1;
        rayksgxtVarAdynwesg2.ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.activity.ivhgbltu
            public final /* synthetic */ UserBackpackActivity ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                MallBean mallBean;
                UserBackpackActivity this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = UserBackpackActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.finish();
                        break;
                    default:
                        int i4 = UserBackpackActivity.cdhnwfbx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        iykhqblx iykhqblxVar = (iykhqblx) this$0.dkqsgfxu().vryhnwqf.rayksgxt();
                        if (iykhqblxVar != null) {
                            String strVrmdykex = iykhqblxVar.vrmdykex();
                            kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVrmdykex, "YES")) {
                                String strIkhwpfjl = iykhqblxVar.ikhwpfjl();
                                ResourceGoodsType.vmkneqpo vmkneqpoVar = ResourceGoodsType.ikhwpfjl;
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "AVATAR_FRAME")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.irdyhqob(), iykhqblxVar.rayksgxt(), false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 66715581, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "RIDE")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.irdyhqob(), iykhqblxVar.rayksgxt(), false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 66715581, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "SLOT_EFFECT")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 67108797, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "BUBBLE")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.irdyhqob(), (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 66977725, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "CUTE_ID_CARD")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 67108797, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "MIC_WAVE")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, (String) null, (CpCarBean) null, 67108797, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "ROOM_CARD")) {
                                    String strIkhwpfjl2 = iykhqblxVar.ikhwpfjl();
                                    String strRmdnweqx = iykhqblxVar.rmdnweqx();
                                    mallBean = new MallBean((String) null, strIkhwpfjl2, (String) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, iykhqblxVar.rayksgxt(), false, false, new ExtendResources(iykhqblxVar.rmykpgbt(), strRmdnweqx, iykhqblxVar.cmnpsoju(), iykhqblxVar.vmkneqpo(), iykhqblxVar.ameqpsol()), (String) null, (String) null, (String) null, (CpCarBean) null, 64749565, (kotlin.jvm.internal.rmykpgbt) null);
                                } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIkhwpfjl, "CUTE_ID")) {
                                    mallBean = new MallBean((String) null, iykhqblxVar.ikhwpfjl(), (String) null, (String) null, (List) null, (String) null, iykhqblxVar.cmdkheqj(), (String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, false, (ExtendResources) null, (String) null, (String) null, iykhqblxVar.ivramyku(), (CpCarBean) null, 50331581, (kotlin.jvm.internal.rmykpgbt) null);
                                } else {
                                    mallBean = null;
                                }
                                if (mallBean != null) {
                                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                                    imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/activity/resourcePreview").withSerializable("mallBean", mallBean).navigation();
                                }
                            }
                            break;
                        }
                        break;
                }
            }
        });
        radynpso.rayksgxt rayksgxtVarAdynwesg3 = adynwesg();
        rayksgxtVarAdynwesg3.rayksgxt.addOnScrollListener(new rayksgxt());
        radynpso.rayksgxt rayksgxtVarAdynwesg4 = adynwesg();
        radynpso.rayksgxt rayksgxtVarAdynwesg5 = adynwesg();
        new TabLayoutMediator(rayksgxtVarAdynwesg4.adhwqgfj, rayksgxtVarAdynwesg5.irdyhqob, new com.voiceroom.ui.viewmodel.game.vmkneqpo(this, 9)).attach();
        radynpso.rayksgxt rayksgxtVarAdynwesg6 = adynwesg();
        rayksgxtVarAdynwesg6.irdyhqob.registerOnPageChangeCallback(new ivramyku());
        radynpso.rayksgxt rayksgxtVarAdynwesg7 = adynwesg();
        rayksgxtVarAdynwesg7.adhwqgfj.addOnTabSelectedListener(new adhwqgfj());
    }

    @Override // com.wanxing.module_main.ui.adapter.rmykpgbt.vmkneqpo
    public final void vrmdykex(int i) {
        List<iykhqblx> list;
        List<iykhqblx> list2;
        com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar = this.cmdkheqj;
        int size = (rmykpgbtVar == null || (list2 = rmykpgbtVar.rayksgxt) == null) ? 0 : list2.size();
        if (size == 0) {
            return;
        }
        int i2 = 1073741823 - (1073741823 % size);
        int i3 = i % size;
        adynwesg().rayksgxt.scrollToPosition(i2 + i3);
        androidx.lifecycle.rweobxtu<iykhqblx> rweobxtuVar = dkqsgfxu().vryhnwqf;
        com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar2 = this.cmdkheqj;
        rweobxtuVar.ihpsofjb((rmykpgbtVar2 == null || (list = rmykpgbtVar2.rayksgxt) == null) ? null : (iykhqblx) list.get(i3));
        adynwesg().irdyhqob.setCurrentItem(i);
    }

    public static final class adhwqgfj implements TabLayout.OnTabSelectedListener {
        public adhwqgfj() {
        }

        public final void onTabSelected(TabLayout.Tab tab) {
            View customView;
            List<iykhqblx> list;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(tab, "tab");
            UserBackpackActivity userBackpackActivity = UserBackpackActivity.this;
            com.wanxing.module_main.ui.adapter.rmykpgbt rmykpgbtVar = userBackpackActivity.cmdkheqj;
            int i = 0;
            int size = (rmykpgbtVar == null || (list = rmykpgbtVar.rayksgxt) == null) ? 0 : list.size();
            if (size == 0 || tab.getPosition() == -1) {
                return;
            }
            userBackpackActivity.adynwesg().rayksgxt.scrollToPosition(tab.getPosition() + (1073741823 - (1073741823 % size)));
            int tabCount = userBackpackActivity.adynwesg().adhwqgfj.getTabCount();
            while (i < tabCount) {
                TabLayout.Tab tabAt = userBackpackActivity.adynwesg().adhwqgfj.getTabAt(i);
                TextView textView = (tabAt == null || (customView = tabAt.getCustomView()) == null) ? null : (TextView) customView.findViewById(R.id.tab_title);
                if (textView != null) {
                    textView.setTextSize((tabAt == null || i != tabAt.getPosition()) ? 14.0f : 16.0f);
                }
                i++;
            }
        }

        public final void onTabReselected(TabLayout.Tab tab) {
        }

        public final void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}