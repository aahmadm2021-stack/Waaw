package com.wanxing.module_login.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.activity.cdhnwfbx;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.common.event.UnreadMineEvent;
import com.example.common.event.UnreadMsgEvent;
import com.example.common.providers.IModuleCharProvider;
import com.example.common.providers.IModuleMainHomeGameProvider;
import com.example.common.providers.IModuleMainVoiceRoomProvider;
import com.example.common.providers.IModuleMineProvider;
import com.example.common.utils.domain.SwitchDomainAssign;
import com.example.common.utils.domain.SwitchDomainAuto;
import com.example.common.utils.domain.SwitchDomainUtil;
import com.example.common.widget.vap.VapAnimView;
import com.example.module_net.response.CheckAppUpdateBean;
import com.wanxing.module_login.present.MainPresent;
import com.wanxing.module_login.ui.dialog.AppUpdateDialog;
import com.wanxing.module_login.ui.lifecycle.IMBroadcastMsgManager;
import com.wanxing.module_login.ui.lifecycle.IMManagerLifecycle;
import com.wanxing.module_login.ui.lifecycle.LogMsgLifecycle;
import com.wanxing.module_login.widget.MainBottomTabBar;
import iamdkhob.irneqjbt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.greenrobot.eventbus.ThreadMode;
import rcmqpgjt.imdkhjlx;

public final class MainActivity extends BaseUIActivity<MainPresent, iacyqpot.ikhwpfjl> implements mnwgfjbu.cmnpsoju, MainBottomTabBar.cmnpsoju, com.wanxing.module_login.ui.lifecycle.vmkneqpo {
    public static final /* synthetic */ int akwqpsfx = 0;
    public Fragment icdkqoxt;
    public IModuleMineProvider ircmdwst;
    public Fragment ivhgbltu;
    public IModuleMainHomeGameProvider myweqsfj;
    public long neqsfblt;
    public IModuleCharProvider rachnptu;
    public IModuleMainVoiceRoomProvider rcmdsgjl;
    public Fragment rkepsjbu;
    public Fragment rmkwqpsb;
    public Fragment rweobxtu;
    public final String ihpsofjb = "charFragment";
    public final String vrdkhpbx = "mineFragment";
    public final String vryhnwqf = "mainVoiceFragment";
    public final String cdhnwfbx = "gameFragment";

    public static final class cmnpsoju implements com.example.common.basemvp.dialog.vrmdykex.vmkneqpo {
        public final /* synthetic */ com.example.common.basemvp.dialog.vrmdykex vmkneqpo;

        public cmnpsoju(com.example.common.basemvp.dialog.vrmdykex vrmdykexVar) {
            this.vmkneqpo = vrmdykexVar;
        }

        public final void vmkneqpo(boolean z) {
            this.vmkneqpo.dismiss();
        }
    }

    public static final class vmkneqpo extends cdhnwfbx {
        public vmkneqpo() {
            super(true);
        }

        public final void vmkneqpo() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MainActivity mainActivity = MainActivity.this;
            if (jCurrentTimeMillis - mainActivity.neqsfblt > 2000) {
                mdhnqpfx.ikhwpfjl.cmnpsoju(mainActivity.getResources().getString(R.string.text_system_finish));
                mainActivity.neqsfblt = jCurrentTimeMillis;
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                mainActivity.startActivity(intent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // mnwgfjbu.cmnpsoju
    public final void acyesfbt(imdkhjlx imdkhjlxVar) {
        com.example.common.basemvp.dialog.vrmdykex vrmdykexVar = new com.example.common.basemvp.dialog.vrmdykex(this, 1);
        vrmdykexVar.irdyhqob = new cmnpsoju(vrmdykexVar);
        Long lCmnpsoju = imdkhjlxVar.cmnpsoju();
        if (lCmnpsoju != null) {
            String strCmnpsoju = com.example.common.utils.ivramyku.ivramyku().cmnpsoju(Long.valueOf(lCmnpsoju.longValue()));
            String string = getString(R.string.text_guild_will_expire_format);
            kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(com.wanxing.mo…guild_will_expire_format)");
            vrmdykexVar.adhwqgfj(String.format(string, Arrays.copyOf(new Object[]{strCmnpsoju}, 1)));
            vrmdykexVar.irdyhqob(getString(R.string.text_contract_expiry_reminder));
            vrmdykexVar.vrmdykex(getString(R.string.text_i_see));
            vrmdykexVar.show();
        }
    }

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new MainPresent(this);
    }

    public final boolean iadhwegf() {
        return true;
    }

    public final cdhnwfbx idywqpfx() {
        return new vmkneqpo();
    }

    @Override // com.wanxing.module_login.widget.MainBottomTabBar.cmnpsoju
    public final void imykhjxu(int i) throws NullPointerException {
        Fragment fragmentIkhwpfjl;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = acdywgoj.rayksgxt.ivramyku(supportFragmentManager, supportFragmentManager);
        if (this.rmkwqpsb != null) {
            FragmentManager supportFragmentManager2 = getSupportFragmentManager();
            androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku2 = acdywgoj.rayksgxt.ivramyku(supportFragmentManager2, supportFragmentManager2);
            Fragment fragment = this.rmkwqpsb;
            kotlin.jvm.internal.cdhnwfbx.ameqpsol(fragment);
            vmkneqpoVarIvramyku2.cdhnwfbx(fragment);
            vmkneqpoVarIvramyku2.rmykpgbt(true);
        }
        if (this.icdkqoxt != null) {
            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
            androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku3 = acdywgoj.rayksgxt.ivramyku(supportFragmentManager3, supportFragmentManager3);
            Fragment fragment2 = this.icdkqoxt;
            kotlin.jvm.internal.cdhnwfbx.ameqpsol(fragment2);
            vmkneqpoVarIvramyku3.cdhnwfbx(fragment2);
            vmkneqpoVarIvramyku3.rmykpgbt(true);
        }
        if (this.ivhgbltu != null) {
            FragmentManager supportFragmentManager4 = getSupportFragmentManager();
            androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku4 = acdywgoj.rayksgxt.ivramyku(supportFragmentManager4, supportFragmentManager4);
            Fragment fragment3 = this.ivhgbltu;
            kotlin.jvm.internal.cdhnwfbx.ameqpsol(fragment3);
            vmkneqpoVarIvramyku4.cdhnwfbx(fragment3);
            vmkneqpoVarIvramyku4.rmykpgbt(true);
        }
        if (this.rkepsjbu != null) {
            FragmentManager supportFragmentManager5 = getSupportFragmentManager();
            androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku5 = acdywgoj.rayksgxt.ivramyku(supportFragmentManager5, supportFragmentManager5);
            Fragment fragment4 = this.rkepsjbu;
            kotlin.jvm.internal.cdhnwfbx.ameqpsol(fragment4);
            vmkneqpoVarIvramyku5.cdhnwfbx(fragment4);
            vmkneqpoVarIvramyku5.rmykpgbt(true);
        }
        iykheoju.vmkneqpo.vmkneqpo.getClass();
        if (i == iykheoju.vmkneqpo.ivramyku) {
            Fragment fragment5 = this.rkepsjbu;
            if (fragment5 == null) {
                IModuleMainHomeGameProvider iModuleMainHomeGameProvider = this.myweqsfj;
                fragmentIkhwpfjl = iModuleMainHomeGameProvider != null ? iModuleMainHomeGameProvider.rayksgxt() : null;
                this.rkepsjbu = fragmentIkhwpfjl;
                if (fragmentIkhwpfjl != null && !fragmentIkhwpfjl.isAdded()) {
                    com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
                    com.example.common.utils.vmkneqpo vmkneqpoVar = com.example.common.utils.vmkneqpo.ameqpsol;
                    FragmentManager supportFragmentManager6 = getSupportFragmentManager();
                    Fragment fragment6 = this.rkepsjbu;
                    vmkneqpoVar.getClass();
                    com.example.common.utils.vmkneqpo.vmkneqpo(supportFragmentManager6, fragment6, this.cdhnwfbx);
                }
            } else {
                vmkneqpoVarIvramyku.cmdkheqj(fragment5);
                vmkneqpoVarIvramyku.rmykpgbt(true);
            }
            this.rweobxtu = this.icdkqoxt;
        } else if (i == iykheoju.vmkneqpo.cmnpsoju) {
            Fragment fragment7 = this.icdkqoxt;
            if (fragment7 == null) {
                IModuleCharProvider iModuleCharProvider = this.rachnptu;
                fragmentIkhwpfjl = iModuleCharProvider != null ? iModuleCharProvider.ameqpsol() : null;
                this.icdkqoxt = fragmentIkhwpfjl;
                if (fragmentIkhwpfjl != null && !fragmentIkhwpfjl.isAdded()) {
                    com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
                    com.example.common.utils.vmkneqpo vmkneqpoVar2 = com.example.common.utils.vmkneqpo.ameqpsol;
                    FragmentManager supportFragmentManager7 = getSupportFragmentManager();
                    Fragment fragment8 = this.icdkqoxt;
                    vmkneqpoVar2.getClass();
                    com.example.common.utils.vmkneqpo.vmkneqpo(supportFragmentManager7, fragment8, this.ihpsofjb);
                }
            } else {
                vmkneqpoVarIvramyku.cmdkheqj(fragment7);
                vmkneqpoVarIvramyku.rmykpgbt(true);
            }
            this.rweobxtu = this.icdkqoxt;
        } else if (i == iykheoju.vmkneqpo.ameqpsol) {
            Fragment fragment9 = this.rmkwqpsb;
            if (fragment9 == null) {
                IModuleMineProvider iModuleMineProvider = this.ircmdwst;
                fragmentIkhwpfjl = iModuleMineProvider != null ? iModuleMineProvider.vmkneqpo() : null;
                this.rmkwqpsb = fragmentIkhwpfjl;
                if (fragmentIkhwpfjl != null && !fragmentIkhwpfjl.isAdded()) {
                    com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
                    com.example.common.utils.vmkneqpo vmkneqpoVar3 = com.example.common.utils.vmkneqpo.ameqpsol;
                    FragmentManager supportFragmentManager8 = getSupportFragmentManager();
                    Fragment fragment10 = this.rmkwqpsb;
                    vmkneqpoVar3.getClass();
                    com.example.common.utils.vmkneqpo.vmkneqpo(supportFragmentManager8, fragment10, this.vrdkhpbx);
                }
            } else {
                vmkneqpoVarIvramyku.cmdkheqj(fragment9);
                vmkneqpoVarIvramyku.rmykpgbt(true);
            }
            this.rweobxtu = this.rmkwqpsb;
        } else if (i == iykheoju.vmkneqpo.rayksgxt) {
            Fragment fragment11 = this.ivhgbltu;
            if (fragment11 == null) {
                IModuleMainVoiceRoomProvider iModuleMainVoiceRoomProvider = this.rcmdsgjl;
                fragmentIkhwpfjl = iModuleMainVoiceRoomProvider != null ? iModuleMainVoiceRoomProvider.ikhwpfjl() : null;
                this.ivhgbltu = fragmentIkhwpfjl;
                if (fragmentIkhwpfjl != null && !fragmentIkhwpfjl.isAdded()) {
                    com.example.common.utils.vmkneqpo.vmkneqpo.getClass();
                    com.example.common.utils.vmkneqpo vmkneqpoVar4 = com.example.common.utils.vmkneqpo.ameqpsol;
                    FragmentManager supportFragmentManager9 = getSupportFragmentManager();
                    Fragment fragment12 = this.ivhgbltu;
                    vmkneqpoVar4.getClass();
                    com.example.common.utils.vmkneqpo.vmkneqpo(supportFragmentManager9, fragment12, this.vryhnwqf);
                }
            } else {
                vmkneqpoVarIvramyku.cmdkheqj(fragment11);
                vmkneqpoVarIvramyku.rmykpgbt(true);
            }
            this.rweobxtu = this.ivhgbltu;
            rmkpgoxt.cmnpsoju.cmnpsoju().adhwqgfj(new com.example.common.event.vmkneqpo("login/sign_task/switch/state", -1));
        }
        IMManagerLifecycle iMManagerLifecycle = IMManagerLifecycle.ivramyku;
        boolean zRcwepsjb = rcwepsjb();
        iMManagerLifecycle.getClass();
        IMManagerLifecycle.cmnpsoju(zRcwepsjb);
    }

    @Override // mnwgfjbu.cmnpsoju
    public final void irayejlu(CheckAppUpdateBean checkAppUpdateBean) {
        AppUpdateDialog.vmkneqpo vmkneqpoVar = AppUpdateDialog.ivramyku;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        vmkneqpoVar.getClass();
        AppUpdateDialog appUpdateDialog = new AppUpdateDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("KEY_UPGRADE_DATA", checkAppUpdateBean);
        appUpdateDialog.setArguments(bundle);
        if (supportFragmentManager.imykhjxu() || appUpdateDialog.isAdded()) {
            return;
        }
        appUpdateDialog.show(supportFragmentManager, (String) null);
    }

    public final void onDestroy() {
        ((iacyqpot.ikhwpfjl) mdkepoxu()).ameqpsol.ikhwpfjl();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        super/*com.trello.rxlifecycle3.components.support.RxAppCompatActivity*/.onResume();
        ((MainPresent) rcdeqgof()).ivramyku();
        ArrayList arrayList = com.example.common.utils.launch.rayksgxt.vmkneqpo;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.example.common.utils.launch.vmkneqpo) it.next()).vmkneqpo(this);
        }
        com.example.common.utils.launch.rayksgxt.vmkneqpo.clear();
    }

    @Override // com.wanxing.module_login.ui.lifecycle.vmkneqpo
    public final boolean rcwepsjb() {
        return !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.rweobxtu, this.icdkqoxt);
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(com.example.common.event.vmkneqpo<?> vmkneqpoVar) {
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar != null ? vmkneqpoVar.vmkneqpo : null, "clearAllConversation")) {
            ((iacyqpot.ikhwpfjl) mdkepoxu()).cmnpsoju.setImUnreadCountBadge(0);
        }
    }

    public final void rkepsjbu() {
        vrahqpbl(true);
        iamhqsgx(R.color.color_black);
        ((iacyqpot.ikhwpfjl) mdkepoxu()).ameqpsol.setLoop(Integer.MAX_VALUE);
        ((iacyqpot.ikhwpfjl) mdkepoxu()).ameqpsol.rmdnweqx("home_top_anniversary_fireworks.mp4");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
        Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu(this.ihpsofjb);
        if (fragmentIvhgbltu != null && this.icdkqoxt == null) {
            vmkneqpoVar.rachnptu(fragmentIvhgbltu);
        }
        Fragment fragmentIvhgbltu2 = supportFragmentManager.ivhgbltu(this.vrdkhpbx);
        if (fragmentIvhgbltu2 != null && this.rmkwqpsb == null) {
            vmkneqpoVar.rachnptu(fragmentIvhgbltu2);
        }
        Fragment fragmentIvhgbltu3 = supportFragmentManager.ivhgbltu(this.cdhnwfbx);
        if (fragmentIvhgbltu3 != null && this.rkepsjbu == null) {
            vmkneqpoVar.rachnptu(fragmentIvhgbltu3);
        }
        Fragment fragmentIvhgbltu4 = supportFragmentManager.ivhgbltu(this.vryhnwqf);
        if (fragmentIvhgbltu4 != null && this.ivhgbltu == null) {
            vmkneqpoVar.rachnptu(fragmentIvhgbltu4);
        }
        vmkneqpoVar.vrdkhpbx();
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        this.ircmdwst = (IModuleMineProvider) imdkhjlx.vmkneqpo.vmkneqpo("/module_mine/providers/mine").navigation();
        this.rachnptu = (IModuleCharProvider) com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_char/providers/char");
        this.myweqsfj = (IModuleMainHomeGameProvider) com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_main/providers/game");
        this.rcmdsgjl = (IModuleMainVoiceRoomProvider) com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_voiceroom/providers/voice_list");
        ((iacyqpot.ikhwpfjl) mdkepoxu()).cmnpsoju.setSelectListener(this);
        MainBottomTabBar mainBottomTabBar = ((iacyqpot.ikhwpfjl) mdkepoxu()).cmnpsoju;
        iykheoju.vmkneqpo.vmkneqpo.getClass();
        mainBottomTabBar.cmnpsoju(iykheoju.vmkneqpo.rayksgxt, false);
        MainPresent mainPresent = (MainPresent) rcdeqgof();
        mdhnqpfx.cmnpsoju.vmkneqpo.getClass();
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(mdhnqpfx.cmnpsoju.vmkneqpo.cmnpsoju(), "android_google")) {
            vayknqxu.vmkneqpo.vmkneqpo vmkneqpoVar2 = new vayknqxu.vmkneqpo.vmkneqpo(this);
            vmkneqpoVar2.ameqpsol = mainPresent.ivramyku;
            vmkneqpoVar2.rayksgxt = true;
            vmkneqpoVar2.vmkneqpo = new cnegblxt.vmkneqpo();
            vayknqxu.cmnpsoju cmnpsojuVarVmkneqpo = vmkneqpoVar2.vmkneqpo();
            mainPresent.rayksgxt = cmnpsojuVarVmkneqpo;
            cmnpsojuVarVmkneqpo.rayksgxt(new com.wanxing.module_login.present.cmnpsoju(mainPresent));
        }
        getLifecycle().vmkneqpo(LogMsgLifecycle.ivramyku);
        getLifecycle().vmkneqpo(IMManagerLifecycle.ivramyku);
        getLifecycle().vmkneqpo(IMBroadcastMsgManager.rayksgxt);
        final int i = 0;
        neqsfblt neqsfbltVar = new neqsfblt(this) { // from class: com.wanxing.module_login.ui.activity.adhwqgfj
            public final /* synthetic */ MainActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                MainActivity this$0 = this.cmnpsoju;
                int i2 = i;
                int iIntValue = ((Integer) obj).intValue();
                switch (i2) {
                    case 0:
                        int i3 = MainActivity.akwqpsfx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((iacyqpot.ikhwpfjl) this$0.mdkepoxu()).cmnpsoju.setImUnreadCountBadge(iIntValue);
                        break;
                    default:
                        int i4 = MainActivity.akwqpsfx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((iacyqpot.ikhwpfjl) this$0.mdkepoxu()).cmnpsoju.setMineUnreadCountBadge(iIntValue);
                        break;
                }
            }
        };
        UnreadMsgEvent.cmnpsoju();
        UnreadMsgEvent.adhwqgfj.adhwqgfj(this, neqsfbltVar);
        final int i2 = 1;
        neqsfblt neqsfbltVar2 = new neqsfblt(this) { // from class: com.wanxing.module_login.ui.activity.adhwqgfj
            public final /* synthetic */ MainActivity cmnpsoju;

            {
                this.cmnpsoju = this;
            }

            public final void cmnpsoju(Object obj) {
                MainActivity this$0 = this.cmnpsoju;
                int i3 = i2;
                int iIntValue = ((Integer) obj).intValue();
                switch (i3) {
                    case 0:
                        int i4 = MainActivity.akwqpsfx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((iacyqpot.ikhwpfjl) this$0.mdkepoxu()).cmnpsoju.setImUnreadCountBadge(iIntValue);
                        break;
                    default:
                        int i5 = MainActivity.akwqpsfx;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        ((iacyqpot.ikhwpfjl) this$0.mdkepoxu()).cmnpsoju.setMineUnreadCountBadge(iIntValue);
                        break;
                }
            }
        };
        UnreadMineEvent.rayksgxt();
        UnreadMineEvent.irdyhqob.adhwqgfj(this, neqsfbltVar2);
        UnreadMsgEvent.vmkneqpo();
        ((MainPresent) rcdeqgof()).ameqpsol();
        ((MainPresent) rcdeqgof()).adhwqgfj();
        ((MainPresent) rcdeqgof()).rayksgxt();
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_login_activity_main, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = constraintLayoutInflate;
        int i = R.id.main_fragment;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.main_fragment, constraintLayoutInflate) != null) {
            i = R.id.mainTab;
            MainBottomTabBar mainBottomTabBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mainTab, constraintLayoutInflate);
            if (mainBottomTabBarIcdkqoxt != null) {
                i = R.id.vap_top_bg;
                VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_top_bg, constraintLayoutInflate);
                if (vapAnimViewIcdkqoxt != null) {
                    return new iacyqpot.ikhwpfjl(constraintLayout, mainBottomTabBarIcdkqoxt, vapAnimViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // mnwgfjbu.cmnpsoju
    public final void vryhnwqf() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_login/dialog/banner_dialog").withString("source", "FIRST").navigation();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
        ((DialogFragment) objNavigation).show(supportFragmentManager, "/module_login/dialog/banner_dialog");
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(irneqjbt event) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(event, "event");
        SwitchDomainUtil.ivramyku(SwitchDomainUtil.vmkneqpo, (String) null, (SwitchDomainAuto) null, (SwitchDomainAssign) null, (String) null, 31);
    }
}