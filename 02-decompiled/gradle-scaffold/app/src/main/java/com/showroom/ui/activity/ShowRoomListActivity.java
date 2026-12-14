package com.showroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.akwqpsfx;
import com.example.common.utils.log.L;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.showroom.EnterShowRoomUtils;
import com.showroom.bean.SRRoomListResult;
import com.showroom.services.ServiceManager;
import com.showroom.ui.fragment.ShowRoomFragment;
import com.showroom.ui.fragment.ShowRoomListFragment;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.voiceroom.base.BaseActivity;
import irckwqgf.rmykpgbt;
import ivdyfjbu.vmkneqpo;
import ivywesgo.adhwqgfj;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlinx.coroutines.iramdesf;
import kotlinx.coroutines.vakesoft;
import mdhnqpfx.ikhwpfjl;
import org.greenrobot.eventbus.ThreadMode;
import rmkpgoxt.irdyhqob;
import rweobxtu.ameqpsol;

public final class ShowRoomListActivity extends BaseActivity<dykhpgtu.vmkneqpo> {
    public static final /* synthetic */ int neqsfblt = 0;
    public int cmdkheqj;
    public final ViewModelLazy icdkqoxt;
    public boolean ihpsofjb;
    public boolean ircmdwst;
    public adhwqgfj irdyhqob;
    public boolean ivhgbltu;
    public final ViewModelLazy myweqsfj;
    public vakesoft rachnptu;
    public boolean rcmdsgjl;
    public ShowRoomFragment rkepsjbu;
    public final ViewModelLazy rmkwqpsb;
    public boolean rmykpgbt;
    public boolean rweobxtu;
    public boolean vrdkhpbx;
    public boolean vryhnwqf;
    public final String vrmdykex = "ShowRoomListActivity";
    public boolean rmdnweqx = true;
    public int cdhnwfbx = -1;

    public static final class cmnpsoju implements vamkhqpj.ivramyku, vamkhqpj.rayksgxt {
        public cmnpsoju() {
        }

        @Override // vamkhqpj.rayksgxt
        public final void ameqpsol(vmdkhoft.rayksgxt refreshLayout) throws RuntimeException {
            cdhnwfbx.adhwqgfj(refreshLayout, "refreshLayout");
            int i = ShowRoomListActivity.neqsfblt;
            ShowRoomViewModel.ikhwpfjl(ShowRoomListActivity.this.dkqsgfxu(), false, false, true, 2);
        }

        @Override // vamkhqpj.ivramyku
        public final void ivramyku(vmdkhoft.rayksgxt rayksgxtVar) throws RuntimeException {
            int i = ShowRoomListActivity.neqsfblt;
            ShowRoomViewModel.ikhwpfjl(ShowRoomListActivity.this.dkqsgfxu(), true, false, false, 4);
        }
    }

    public static final class ivramyku implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public ivramyku(rmykpgbt rmykpgbtVar) {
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

    public static final class rayksgxt extends androidx.activity.cdhnwfbx {

        public static final class ameqpsol implements vrmdykex.vmkneqpo {
            public final /* synthetic */ ShowRoomListActivity vmkneqpo;

            public ameqpsol(ShowRoomListActivity showRoomListActivity) {
                this.vmkneqpo = showRoomListActivity;
            }

            public final void vmkneqpo(boolean z) throws IllegalStateException, NullPointerException {
                if (z) {
                    ShowRoomListActivity showRoomListActivity = this.vmkneqpo;
                    vakesoft vakesoftVar = showRoomListActivity.rachnptu;
                    if (vakesoftVar != null) {
                        vakesoftVar.ameqpsol(null);
                    }
                    ServiceManager.ameqpsol();
                    showRoomListActivity.finish();
                }
            }
        }

        public static final class cmnpsoju implements vrmdykex.vmkneqpo {
            public final /* synthetic */ ShowRoomListActivity vmkneqpo;

            public cmnpsoju(ShowRoomListActivity showRoomListActivity) {
                this.vmkneqpo = showRoomListActivity;
            }

            public final void vmkneqpo(boolean z) {
                if (z) {
                    ServiceManager.ameqpsol();
                    this.vmkneqpo.finish();
                }
            }
        }

        public static final class vmkneqpo implements vrmdykex.vmkneqpo {
            public final /* synthetic */ ShowRoomListActivity vmkneqpo;

            public vmkneqpo(ShowRoomListActivity showRoomListActivity) {
                this.vmkneqpo = showRoomListActivity;
            }

            public final void vmkneqpo(boolean z) {
                if (z) {
                    ServiceManager.ameqpsol();
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/end_settlement").navigation();
                    this.vmkneqpo.finish();
                }
            }
        }

        public rayksgxt() {
            super(true);
        }

        public final void vmkneqpo() {
            boolean zCmnpsoju = ServiceManager.vmkneqpo.cmnpsoju();
            ShowRoomListActivity showRoomListActivity = ShowRoomListActivity.this;
            if (zCmnpsoju) {
                vrmdykex vrmdykexVar = new vrmdykex(showRoomListActivity, -1);
                vrmdykexVar.irdyhqob(showRoomListActivity.getString(R.string.showroom_text_end_live));
                vrmdykexVar.adhwqgfj(showRoomListActivity.getString(R.string.showroom_text_are_you_end_live));
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                vrmdykexVar.ikhwpfjl(StringExtKt.rayksgxt(R.string.text_Cancel));
                vrmdykexVar.irdyhqob = new vmkneqpo(showRoomListActivity);
                vrmdykexVar.show();
                return;
            }
            int i = ShowRoomListActivity.neqsfblt;
            if (((SRLinkMicViewModel) showRoomListActivity.rmkwqpsb.getValue()).rmkwqpsb()) {
                vrmdykex vrmdykexVar2 = new vrmdykex(showRoomListActivity, -1);
                vrmdykexVar2.irdyhqob(showRoomListActivity.getString(R.string.showroom_text_confirm_leave_room));
                vrmdykexVar2.adhwqgfj(showRoomListActivity.getString(R.string.showroom_text_leaving_will_end_call));
                vrmdykexVar2.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                vrmdykexVar2.ikhwpfjl(StringExtKt.rayksgxt(R.string.text_Cancel));
                vrmdykexVar2.irdyhqob = new cmnpsoju(showRoomListActivity);
                vrmdykexVar2.show();
                return;
            }
            vrmdykex vrmdykexVar3 = new vrmdykex(showRoomListActivity, -1);
            vrmdykexVar3.irdyhqob(showRoomListActivity.getString(R.string.text_tips));
            vrmdykexVar3.adhwqgfj(showRoomListActivity.getString(R.string.showroom_text_exit_live_room));
            vrmdykexVar3.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
            vrmdykexVar3.ikhwpfjl(StringExtKt.rayksgxt(R.string.text_Cancel));
            vrmdykexVar3.irdyhqob = new ameqpsol(showRoomListActivity);
            vrmdykexVar3.show();
        }
    }

    public static final class vmkneqpo implements RecyclerView.OnChildAttachStateChangeListener {
        public final /* synthetic */ ShowRoomListActivity cmnpsoju;
        public final /* synthetic */ RecyclerView vmkneqpo;

        public vmkneqpo(RecyclerView recyclerView, ShowRoomListActivity showRoomListActivity) {
            this.vmkneqpo = recyclerView;
            this.cmnpsoju = showRoomListActivity;
        }

        public final void onChildViewAttachedToWindow(View view) {
            cdhnwfbx.adhwqgfj(view, "view");
            int childAdapterPosition = this.vmkneqpo.getChildAdapterPosition(view);
            if (childAdapterPosition != -1) {
                ShowRoomListActivity showRoomListActivity = this.cmnpsoju;
                Fragment fragmentIvhgbltu = showRoomListActivity.getSupportFragmentManager().ivhgbltu("f" + childAdapterPosition);
                L.ameqpsol(showRoomListActivity.vrmdykex, "onLoadCover:" + childAdapterPosition);
                boolean z = fragmentIvhgbltu instanceof ShowRoomListFragment;
                if (z) {
                    ShowRoomListFragment showRoomListFragment = (ShowRoomListFragment) fragmentIvhgbltu;
                    L.ameqpsol("ShowRoomListFragment", "onLoadCover:" + showRoomListFragment.vrmdykex);
                    if (showRoomListFragment.vrmdykex) {
                        showRoomListFragment.ircdkpjt();
                    }
                }
                if (showRoomListActivity.rmdnweqx && showRoomListActivity.cmdkheqj == childAdapterPosition) {
                    if (z) {
                        ((ShowRoomListFragment) fragmentIvhgbltu).vakesoft(showRoomListActivity.rkepsjbu);
                    }
                    showRoomListActivity.rmdnweqx = false;
                }
            }
        }

        public final void onChildViewDetachedFromWindow(View view) {
            cdhnwfbx.adhwqgfj(view, "view");
            int childAdapterPosition = this.vmkneqpo.getChildAdapterPosition(view);
            if (childAdapterPosition != -1) {
                ShowRoomListActivity showRoomListActivity = this.cmnpsoju;
                Fragment fragmentIvhgbltu = showRoomListActivity.getSupportFragmentManager().ivhgbltu("f" + childAdapterPosition);
                L.ameqpsol(showRoomListActivity.vrmdykex, "onCleanCover:" + childAdapterPosition);
                if (fragmentIvhgbltu instanceof ShowRoomListFragment) {
                    ((ShowRoomListFragment) fragmentIvhgbltu).irmysgfb();
                }
            }
        }
    }

    public ShowRoomListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.myweqsfj = new ViewModelLazy(ircmdwst.vmkneqpo(ShowRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final vmkneqpo invoke() {
                vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        this.icdkqoxt = new ViewModelLazy(ircmdwst.vmkneqpo(com.showroom.ui.viewmodel.vrmdykex.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final vmkneqpo invoke() {
                vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        this.rmkwqpsb = new ViewModelLazy(ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final vmkneqpo invoke() {
                vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public final ShowRoomViewModel dkqsgfxu() {
        return (ShowRoomViewModel) this.myweqsfj.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final androidx.activity.cdhnwfbx iadhwegf() {
        return new rayksgxt();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void iamhqsgx() throws IllegalStateException {
        rdywejbl.adhwqgfj adhwqgfjVarRachnptu = rdywejbl.adhwqgfj.rachnptu(this);
        cdhnwfbx.cmnpsoju(adhwqgfjVarRachnptu, "this");
        adhwqgfjVarRachnptu.ameqpsol(false);
        adhwqgfjVarRachnptu.vryhnwqf(false);
        adhwqgfjVarRachnptu.rmdnweqx(true);
        adhwqgfjVarRachnptu.vrmdykex();
    }

    public final boolean ircdkpjt() {
        return ((SRLinkMicViewModel) this.rmkwqpsb.getValue()).rmkwqpsb() || this.ivhgbltu;
    }

    public final void irmysgfb(String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        EnterShowRoomUtils.vmkneqpo(supportFragmentManager, str, Boolean.TRUE, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$onJumpRoom$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool.booleanValue()) {
                    ShowRoomListActivity showRoomListActivity = this.rayksgxt;
                    showRoomListActivity.rweobxtu = true;
                    showRoomListActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onCreate(Bundle bundle) {
        boolean z = bundle != null;
        this.rcmdsgjl = z;
        if (z) {
            int i = bundle != null ? bundle.getInt("KEY_RECREATE_POSITION", 0) : 0;
            this.cmdkheqj = i;
            L.ameqpsol(this.vrmdykex, rweobxtu.ameqpsol.adhwqgfj(i, "重建恢复:"));
        }
        super.onCreate(bundle);
        akwqpsfx.adhwqgfj.getClass();
        akwqpsfx.vrmdykex = new akwqpsfx(this, (kotlin.jvm.internal.rmykpgbt) null);
        getWindow().getDecorView().post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(this, 10));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() throws IllegalStateException, RuntimeException, NullPointerException {
        L.vmkneqpo(this.vrmdykex, "onDestroy");
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(128);
        }
        vakesoft vakesoftVar = this.rachnptu;
        if (vakesoftVar != null) {
            vakesoftVar.ameqpsol(null);
        }
        vacdkhel.vmkneqpo vmkneqpoVar = ServiceManager.vmkneqpo;
        if (!this.rweobxtu && !this.ircmdwst) {
            ServiceManager.ameqpsol();
            Iterable<Fragment> iterableIvramyku = getSupportFragmentManager().ameqpsol.ivramyku();
            cdhnwfbx.ivramyku(iterableIvramyku, "supportFragmentManager.fragments");
            for (Fragment fragment : iterableIvramyku) {
                if (fragment instanceof ShowRoomListFragment) {
                    ((ShowRoomListFragment) fragment).vayhefxu(this.rkepsjbu);
                }
            }
            ShowRoomFragment showRoomFragment = this.rkepsjbu;
            if (showRoomFragment != null) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                vmkneqpoVar2.rachnptu(showRoomFragment);
                vmkneqpoVar2.vrdkhpbx();
                this.rkepsjbu = null;
            }
        }
        if (this.ircmdwst) {
            ServiceManager.rayksgxt();
        }
        super.onDestroy();
    }

    @irdyhqob(threadMode = ThreadMode.MAIN)
    public final <T> void onEvent(com.example.common.event.vmkneqpo<T> vmkneqpoVar) {
        if (cdhnwfbx.vmkneqpo(vmkneqpoVar != null ? vmkneqpoVar.vmkneqpo : null, "show/room/enter/next/room")) {
            int i = this.cmdkheqj + 1;
            adhwqgfj adhwqgfjVar = this.irdyhqob;
            if (adhwqgfjVar == null) {
                cdhnwfbx.vrdkhpbx("adapter");
                throw null;
            }
            if (i < adhwqgfjVar.ivramyku.size()) {
                adynwesg().ameqpsol.setCurrentItem(i, true);
                return;
            }
            SmartRefreshLayout smartRefreshLayout = adynwesg().cmnpsoju;
            float f = (smartRefreshLayout.vknwsglu + smartRefreshLayout.ircdkpjt) / 2.0f;
            if (smartRefreshLayout.mykqpfbt == RefreshState.None && smartRefreshLayout.vryhnwqf(smartRefreshLayout.imykhjxu) && !smartRefreshLayout.iykwgfbx) {
                icdysgbt.ivramyku ivramykuVar = new icdysgbt.ivramyku(f, smartRefreshLayout.irdyhqob, smartRefreshLayout);
                smartRefreshLayout.setViceState(RefreshState.Loading);
                ivramykuVar.run();
            }
        }
    }

    public final void onSaveInstanceState(Bundle outState) {
        cdhnwfbx.adhwqgfj(outState, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
        this.ircmdwst = true;
        outState.putInt("KEY_RECREATE_POSITION", this.cmdkheqj);
        L.vmkneqpo(this.vrmdykex, "重建保存:" + this.cmdkheqj);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.activity_showroom_list, (ViewGroup) null, false);
        FrameLayout frameLayout = frameLayoutInflate;
        int i = R.id.mSmartRefreshLayout;
        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mSmartRefreshLayout, frameLayoutInflate);
        if (smartRefreshLayoutIcdkqoxt != null) {
            i = R.id.viewPager;
            ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewPager, frameLayoutInflate);
            if (viewPager2Icdkqoxt != null) {
                return new dykhpgtu.vmkneqpo(frameLayout, smartRefreshLayoutIcdkqoxt, viewPager2Icdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.util.ArrayList, java.util.List] */
    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() throws RuntimeException, NullPointerException {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(128);
        }
        Fragment fragmentIvhgbltu = getSupportFragmentManager().ivhgbltu("shared_live_fragment");
        ShowRoomFragment showRoomFragment = fragmentIvhgbltu instanceof ShowRoomFragment ? (ShowRoomFragment) fragmentIvhgbltu : null;
        this.rkepsjbu = showRoomFragment;
        String str = this.vrmdykex;
        if (showRoomFragment == null) {
            L.ameqpsol(str, "initSharedLiveFragment: 创建新的 Fragment");
            this.rkepsjbu = new ShowRoomFragment();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = acdywgoj.rayksgxt.ivramyku(supportFragmentManager, supportFragmentManager);
            ShowRoomFragment showRoomFragment2 = this.rkepsjbu;
            cdhnwfbx.ameqpsol(showRoomFragment2);
            vmkneqpoVarIvramyku.adhwqgfj(0, showRoomFragment2, "shared_live_fragment", 1);
            vmkneqpoVarIvramyku.ihpsofjb();
        } else {
            L.ameqpsol(str, "initSharedLiveFragment: 复用已存在的 Fragment，避免重复创建");
        }
        SRCommonRoomInfoBean serializableExtra = getIntent().getSerializableExtra("roomInfo");
        SRCommonRoomInfoBean sRCommonRoomInfoBean = serializableExtra instanceof SRCommonRoomInfoBean ? serializableExtra : null;
        if (sRCommonRoomInfoBean != null) {
            vacdkhel.vmkneqpo vmkneqpoVar = ServiceManager.vmkneqpo;
            boolean zIsEmpty = vmkneqpoVar.vmkneqpo.isEmpty();
            if (this.rcmdsgjl && zIsEmpty) {
                this.rcmdsgjl = false;
            }
            if (!this.rcmdsgjl) {
                synchronized (vmkneqpoVar) {
                    vmkneqpoVar.vmkneqpo.clear();
                    vmkneqpoVar.vmkneqpo.add(sRCommonRoomInfoBean);
                    vmkneqpoVar.cmnpsoju = sRCommonRoomInfoBean;
                }
                L.ameqpsol(this.vrmdykex, "主播/观众-不是恢复房间-保存一条数据");
            }
            if (vmkneqpoVar.cmnpsoju()) {
                adynwesg().cmnpsoju.myweqsfj(false);
                adynwesg().cmnpsoju.idynwqps = false;
                L.ameqpsol(this.vrmdykex, "主播-禁止上下拉刷新");
            }
            if (!vmkneqpoVar.cmnpsoju() && !this.rcmdsgjl) {
                ShowRoomViewModel.ikhwpfjl(dkqsgfxu(), true, true, false, 4);
                L.ameqpsol(this.vrmdykex, "观众-首次自动获取数据");
            }
            vmkneqpoVar.cmnpsoju();
            ((SRLinkMicViewModel) this.rmkwqpsb.getValue()).ircmdwst.adhwqgfj(this, new ivramyku(new rmykpgbt<SRLinkMicViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$initRoomData$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(SRLinkMicViewModel.vmkneqpo vmkneqpoVar2) {
                    int i = ShowRoomListActivity.neqsfblt;
                    ShowRoomListActivity showRoomListActivity = this.rayksgxt;
                    showRoomListActivity.adynwesg().ameqpsol.setUserInputEnabled(!showRoomListActivity.ircdkpjt());
                    showRoomListActivity.vayhefxu();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            ((com.showroom.ui.viewmodel.vrmdykex) this.icdkqoxt.getValue()).vryhnwqf.adhwqgfj(this, new ivramyku(new rmykpgbt<List<? extends com.showroom.ui.viewmodel.vrmdykex.cmnpsoju>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$initRoomData$2
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(List<? extends com.showroom.ui.viewmodel.vrmdykex.cmnpsoju> list) {
                    List<? extends com.showroom.ui.viewmodel.vrmdykex.cmnpsoju> slots = list;
                    cdhnwfbx.ivramyku(slots, "slots");
                    Collection collection = (Iterable) slots;
                    boolean z = false;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            SRCommonVideoChat sRCommonVideoChat = ((com.showroom.ui.viewmodel.vrmdykex.cmnpsoju) it.next()).vmkneqpo;
                            String strIrdyhqob = sRCommonVideoChat != null ? sRCommonVideoChat.irdyhqob() : null;
                            UserBean.rayksgxt.getClass();
                            iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                            if (cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt) : null)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    ShowRoomListActivity showRoomListActivity = this.rayksgxt;
                    showRoomListActivity.ivhgbltu = z;
                    showRoomListActivity.adynwesg().ameqpsol.setUserInputEnabled(true ^ showRoomListActivity.ircdkpjt());
                    showRoomListActivity.vayhefxu();
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? Ivmyhnfx = kotlin.collections.neqsfblt.ivmyhnfx(ServiceManager.vmkneqpo.vmkneqpo);
        ref$ObjectRef.rayksgxt = Ivmyhnfx;
        this.irdyhqob = new adhwqgfj(this, Ivmyhnfx);
        adynwesg().ameqpsol.setOffscreenPageLimit(2);
        dykhpgtu.vmkneqpo vmkneqpoVarAdynwesg = adynwesg();
        adhwqgfj adhwqgfjVar = this.irdyhqob;
        if (adhwqgfjVar == null) {
            cdhnwfbx.vrdkhpbx("adapter");
            throw null;
        }
        vmkneqpoVarAdynwesg.ameqpsol.setAdapter(adhwqgfjVar);
        adynwesg().ameqpsol.setCurrentItem(this.cmdkheqj, false);
        if (this.rcmdsgjl) {
            adynwesg().ameqpsol.post(new com.netease.nimlib.net.trace.vmkneqpo(8, ref$ObjectRef, this));
        }
        adynwesg().ameqpsol.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.showroom.ui.activity.ShowRoomListActivity$initViewPager$3
            public final void onPageScrollStateChanged(int i) throws IllegalStateException, NullPointerException {
                vakesoft vakesoftVar;
                ShowRoomListActivity showRoomListActivity = this.vmkneqpo;
                if (i != 0) {
                    if (i == 1 && (vakesoftVar = showRoomListActivity.rachnptu) != null) {
                        vakesoftVar.ameqpsol(null);
                        return;
                    }
                    return;
                }
                L.ameqpsol(showRoomListActivity.vrmdykex, "onPageScrollStateChanged");
                boolean zCmnpsoju = ServiceManager.vmkneqpo.cmnpsoju();
                String str2 = showRoomListActivity.vrmdykex;
                if (zCmnpsoju) {
                    L.ameqpsol(str2, "主播不触发，跳过");
                    return;
                }
                if (!showRoomListActivity.rmykpgbt) {
                    L.ameqpsol(str2, "页面没变(onPageSelected触发)，跳过");
                    return;
                }
                if (showRoomListActivity.ihpsofjb) {
                    L.ameqpsol(str2, "下拉刷新中，跳过");
                    return;
                }
                if (showRoomListActivity.vrdkhpbx) {
                    L.ameqpsol(str2, "上拉加载中，跳过");
                    return;
                }
                vakesoft vakesoftVar2 = showRoomListActivity.rachnptu;
                if (vakesoftVar2 != null) {
                    vakesoftVar2.ameqpsol(null);
                }
                showRoomListActivity.rachnptu = iramdesf.cdhnwfbx(androidx.lifecycle.irdyhqob.ameqpsol(showRoomListActivity), null, null, new ShowRoomListActivity$initViewPager$3$onPageScrollStateChanged$1(showRoomListActivity, null), 3);
            }

            public final void onPageSelected(int i) throws RuntimeException {
                ShowRoomListActivity showRoomListActivity = this.vmkneqpo;
                L.vmkneqpo(showRoomListActivity.vrmdykex, "onPageSelected   pos:" + i);
                if (i != showRoomListActivity.cmdkheqj) {
                    Fragment fragmentIvhgbltu2 = showRoomListActivity.getSupportFragmentManager().ivhgbltu("f" + showRoomListActivity.cmdkheqj);
                    if (fragmentIvhgbltu2 instanceof ShowRoomListFragment) {
                        ((ShowRoomListFragment) fragmentIvhgbltu2).vayhefxu(showRoomListActivity.rkepsjbu);
                    }
                    showRoomListActivity.rmykpgbt = true;
                }
                showRoomListActivity.cmdkheqj = i;
                showRoomListActivity.vayhefxu();
                int i2 = showRoomListActivity.cmdkheqj;
                boolean z = showRoomListActivity.ihpsofjb;
                String str2 = showRoomListActivity.vrmdykex;
                if (z || showRoomListActivity.vrdkhpbx || showRoomListActivity.vryhnwqf) {
                    L.ameqpsol(str2, "正在刷新:" + z + "、加载中:" + showRoomListActivity.vrdkhpbx + "，预加载中:" + showRoomListActivity.vryhnwqf + "，跳过");
                    return;
                }
                adhwqgfj adhwqgfjVar2 = showRoomListActivity.irdyhqob;
                if (adhwqgfjVar2 == null) {
                    cdhnwfbx.vrdkhpbx("adapter");
                    throw null;
                }
                int size = adhwqgfjVar2.ivramyku.size();
                if (size < 10) {
                    L.ameqpsol(str2, "数量小于10条，跳过");
                    return;
                }
                int i3 = (size - i2) - 1;
                if (1 > i3 || i3 >= 11) {
                    return;
                }
                if (i2 == showRoomListActivity.cdhnwfbx) {
                    L.ameqpsol(str2, "预加载跳过: 位置 " + i2 + " 已触发过预加载");
                    return;
                }
                StringBuilder sbIcdkqoxt = rayksgxt.icdkqoxt(i2, size, "预加载触发: position=", ", totalCount=", ", remainingCount=");
                sbIcdkqoxt.append(i3);
                L.ameqpsol(str2, sbIcdkqoxt.toString());
                showRoomListActivity.cdhnwfbx = i2;
                showRoomListActivity.vryhnwqf = true;
                ShowRoomViewModel.ikhwpfjl(showRoomListActivity.dkqsgfxu(), false, false, false, 2);
            }
        });
        vayhefxu();
    }

    public final void vayhefxu() {
        boolean zCmnpsoju = ServiceManager.vmkneqpo.cmnpsoju();
        String str = this.vrmdykex;
        if (zCmnpsoju) {
            L.ameqpsol(str, "主播模式，禁用刷新和加载");
            return;
        }
        adhwqgfj adhwqgfjVar = this.irdyhqob;
        if (adhwqgfjVar == null) {
            cdhnwfbx.vrdkhpbx("adapter");
            throw null;
        }
        int size = adhwqgfjVar.ivramyku.size();
        int i = this.cmdkheqj;
        boolean z = i == 0;
        boolean z2 = i == size + (-1);
        boolean z3 = z && !ircdkpjt();
        boolean z4 = z2 && !ircdkpjt();
        adynwesg().cmnpsoju.idynwqps = z3;
        adynwesg().cmnpsoju.myweqsfj(z4);
        StringBuilder sbIcdkqoxt = acdywgoj.rayksgxt.icdkqoxt(this.cmdkheqj, size, "更新 SmartRefreshLayout 状态: position=", ", total=", ", enableRefresh=");
        sbIcdkqoxt.append(z3);
        sbIcdkqoxt.append(", enableLoadMore=");
        sbIcdkqoxt.append(z4);
        L.ameqpsol(str, sbIcdkqoxt.toString());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final boolean vknwsglu() {
        return true;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        RecyclerView childAt = adynwesg().ameqpsol.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? childAt : null;
        if (recyclerView != null) {
            recyclerView.addOnChildAttachStateChangeListener(new vmkneqpo(recyclerView, this));
        }
        dykhpgtu.vmkneqpo vmkneqpoVarAdynwesg = adynwesg();
        cmnpsoju cmnpsojuVar = new cmnpsoju();
        SmartRefreshLayout smartRefreshLayout = vmkneqpoVarAdynwesg.cmnpsoju;
        smartRefreshLayout.idwesgbx = cmnpsojuVar;
        smartRefreshLayout.rhqgofbl = cmnpsojuVar;
        smartRefreshLayout.imykhjxu = smartRefreshLayout.imykhjxu || !smartRefreshLayout.cmkwpsfu;
        smartRefreshLayout.ivknsgbu = false;
        smartRefreshLayout.imynpbxt = true;
        smartRefreshLayout.cmykqsjt = false;
        smartRefreshLayout.vahqsobl = true;
        smartRefreshLayout.ivmyhnfx = false;
        smartRefreshLayout.mdeqsofl = false;
        smartRefreshLayout.rcdynqst = new ameqpsol();
        dkqsgfxu().cmdkheqj.adhwqgfj(this, new ivramyku(new rmykpgbt<SRRoomListResult, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomListActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRRoomListResult sRRoomListResult) throws RuntimeException, NullPointerException {
                List<SRCommonRoomInfoBean> list;
                SRRoomListResult sRRoomListResult2 = sRRoomListResult;
                boolean zIsRefresh = sRRoomListResult2 != null ? sRRoomListResult2.isRefresh() : false;
                boolean zIsFirstAutoLoad = sRRoomListResult2 != null ? sRRoomListResult2.isFirstAutoLoad() : false;
                boolean zIsUserPullLoadMore = sRRoomListResult2 != null ? sRRoomListResult2.isUserPullLoadMore() : false;
                int size = (sRRoomListResult2 == null || (list = sRRoomListResult2.getList()) == null) ? 0 : list.size();
                ShowRoomListActivity showRoomListActivity = this.rayksgxt;
                if (size > 0) {
                    if (!zIsRefresh || zIsFirstAutoLoad) {
                        adhwqgfj adhwqgfjVar = showRoomListActivity.irdyhqob;
                        if (adhwqgfjVar == null) {
                            cdhnwfbx.vrdkhpbx("adapter");
                            throw null;
                        }
                        List<SRCommonRoomInfoBean> list2 = sRRoomListResult2 != null ? sRRoomListResult2.getList() : null;
                        cdhnwfbx.ameqpsol(list2);
                        List<SRCommonRoomInfoBean> list3 = adhwqgfjVar.ivramyku;
                        int size2 = list3.size();
                        list3.addAll((Collection) list2);
                        adhwqgfjVar.notifyItemRangeInserted(size2, list2.size());
                        int size3 = list3.size();
                        while (size2 < size3) {
                            Fragment fragmentIvhgbltu = adhwqgfjVar.rayksgxt.getSupportFragmentManager().ivhgbltu(ameqpsol.adhwqgfj(size2, "f"));
                            if (fragmentIvhgbltu instanceof ShowRoomListFragment) {
                                SRCommonRoomInfoBean sRCommonRoomInfoBean = (SRCommonRoomInfoBean) list3.get(size2);
                                L.ameqpsol(adhwqgfjVar.adhwqgfj, "addData更新Fragment数据  position:" + size2 + "  id:" + (sRCommonRoomInfoBean != null ? sRCommonRoomInfoBean.getId() : null));
                                ((ShowRoomListFragment) fragmentIvhgbltu).ryqsgofu((SRCommonRoomInfoBean) list3.get(size2), false, null);
                            }
                            size2++;
                        }
                        if (zIsUserPullLoadMore) {
                            int i = showRoomListActivity.cmdkheqj + 1;
                            adhwqgfj adhwqgfjVar2 = showRoomListActivity.irdyhqob;
                            if (adhwqgfjVar2 == null) {
                                cdhnwfbx.vrdkhpbx("adapter");
                                throw null;
                            }
                            if (i < adhwqgfjVar2.ivramyku.size()) {
                                showRoomListActivity.adynwesg().ameqpsol.setCurrentItem(i, true);
                            }
                        }
                    } else {
                        adhwqgfj adhwqgfjVar3 = showRoomListActivity.irdyhqob;
                        if (adhwqgfjVar3 == null) {
                            cdhnwfbx.vrdkhpbx("adapter");
                            throw null;
                        }
                        List<SRCommonRoomInfoBean> list4 = sRRoomListResult2 != null ? sRRoomListResult2.getList() : null;
                        cdhnwfbx.ameqpsol(list4);
                        int i2 = showRoomListActivity.cmdkheqj;
                        ShowRoomFragment showRoomFragment = showRoomListActivity.rkepsjbu;
                        List<SRCommonRoomInfoBean> list5 = adhwqgfjVar3.ivramyku;
                        list5.clear();
                        list5.addAll((Collection) list4);
                        int size4 = list5.size();
                        int i3 = 0;
                        while (i3 < size4) {
                            Fragment fragmentIvhgbltu2 = adhwqgfjVar3.rayksgxt.getSupportFragmentManager().ivhgbltu(ameqpsol.adhwqgfj(i3, "f"));
                            if (fragmentIvhgbltu2 instanceof ShowRoomListFragment) {
                                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = (SRCommonRoomInfoBean) list5.get(i3);
                                L.ameqpsol(adhwqgfjVar3.adhwqgfj, rayksgxt.rmykpgbt("updateListItem  id:", sRCommonRoomInfoBean2 != null ? sRCommonRoomInfoBean2.getId() : null));
                                ((ShowRoomListFragment) fragmentIvhgbltu2).ryqsgofu((SRCommonRoomInfoBean) list5.get(i3), i2 == i3, showRoomFragment);
                            }
                            i3++;
                        }
                        adhwqgfjVar3.notifyDataSetChanged();
                    }
                    showRoomListActivity.cdhnwfbx = -1;
                    showRoomListActivity.vryhnwqf = false;
                } else if (zIsUserPullLoadMore || (zIsRefresh && !zIsFirstAutoLoad)) {
                    ikhwpfjl.cmnpsoju(showRoomListActivity.getString(R.string.showroom_text_no_more_live));
                }
                showRoomListActivity.adynwesg().cmnpsoju.ihpsofjb(true);
                showRoomListActivity.adynwesg().cmnpsoju.irdyhqob();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }

    public static final class ameqpsol implements vamkhqpj.ivramyku, vamkhqpj.rayksgxt, vamkhqpj.adhwqgfj {
        public ameqpsol() {
        }

        @Override // vamkhqpj.adhwqgfj
        public final void adhwqgfj(SmartRefreshLayout smartRefreshLayout, RefreshState oldState, RefreshState newState) {
            cdhnwfbx.adhwqgfj(oldState, "oldState");
            cdhnwfbx.adhwqgfj(newState, "newState");
            int iOrdinal = newState.ordinal();
            ShowRoomListActivity showRoomListActivity = ShowRoomListActivity.this;
            if (iOrdinal == 0) {
                L.ameqpsol(showRoomListActivity.vrmdykex, "None: 回到初始状态，重置标志");
                showRoomListActivity.ihpsofjb = false;
                showRoomListActivity.vrdkhpbx = false;
                return;
            }
            if (iOrdinal == 14) {
                L.ameqpsol(showRoomListActivity.vrmdykex, "RefreshFinish: 刷新完成，重置标志");
                showRoomListActivity.ihpsofjb = false;
                return;
            }
            if (iOrdinal == 15) {
                L.ameqpsol(showRoomListActivity.vrmdykex, "LoadFinish: 加载完成，重置标志");
                showRoomListActivity.vrdkhpbx = false;
                return;
            }
            switch (iOrdinal) {
                case 9:
                    L.ameqpsol(showRoomListActivity.vrmdykex, "RefreshReleased: 即将刷新，设置标志");
                    showRoomListActivity.ihpsofjb = true;
                    vakesoft vakesoftVar = showRoomListActivity.rachnptu;
                    if (vakesoftVar != null) {
                        vakesoftVar.ameqpsol(null);
                    }
                    break;
                case 10:
                    L.ameqpsol(showRoomListActivity.vrmdykex, "LoadReleased: 即将加载，设置标志");
                    showRoomListActivity.vrdkhpbx = true;
                    break;
                case 11:
                    L.ameqpsol(showRoomListActivity.vrmdykex, "Refreshing: 确认刷新");
                    showRoomListActivity.ihpsofjb = true;
                    vakesoft vakesoftVar2 = showRoomListActivity.rachnptu;
                    if (vakesoftVar2 != null) {
                        vakesoftVar2.ameqpsol(null);
                    }
                    break;
                case 12:
                    L.ameqpsol(showRoomListActivity.vrmdykex, "Loading: 确认加载");
                    showRoomListActivity.vrdkhpbx = true;
                    break;
            }
        }

        @Override // vamkhqpj.rayksgxt
        public final void ameqpsol(vmdkhoft.rayksgxt refreshLayout) {
            cdhnwfbx.adhwqgfj(refreshLayout, "refreshLayout");
        }

        @Override // vamkhqpj.ivramyku
        public final void ivramyku(vmdkhoft.rayksgxt rayksgxtVar) {
        }
    }
}