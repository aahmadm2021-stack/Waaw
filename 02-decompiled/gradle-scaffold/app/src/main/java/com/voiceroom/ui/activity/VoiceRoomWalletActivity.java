package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.viewpager.widget.ViewPager;
import com.example.common.event.eventData.PayStateEven;
import com.example.common.utils.ApiPoint;
import com.example.common.utils.log.L;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.VoiceRoomDiamondsFragment;
import com.voiceroom.ui.fragment.VoiceRoomGoldSellerDiamondsFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import java.util.ArrayList;
import net.lucode.hackware.magicindicator.MagicIndicator;
import org.greenrobot.eventbus.ThreadMode;
import rykwsojt.adynwesg;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomWalletActivity extends BaseActivity<adynwesg> {
    public static final /* synthetic */ int ihpsofjb = 0;
    public final ViewModelLazy irdyhqob;
    public int rmykpgbt;
    public final String vrmdykex = "充值";
    public final ArrayList<Integer> cmdkheqj = new ArrayList<>();
    public final ArrayList<Fragment> rmdnweqx = new ArrayList<>();

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public VoiceRoomWalletActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomWalletActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomWalletActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomWalletActivity$special$$inlined$viewModels$default$3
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

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((VoiceRoomWalletViewModel) this.irdyhqob.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomWalletActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        super.onDestroy();
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(this);
    }

    public final void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        ((VoiceRoomWalletViewModel) this.irdyhqob.getValue()).adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_wallet, (ViewGroup) null, false);
        int i = R.id.ib_voice_room_wallet_details;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_voice_room_wallet_details, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.ib_voice_wallet_back;
            ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ib_voice_wallet_back, constraintLayoutInflate);
            if (imageButtonIcdkqoxt != null) {
                i = R.id.mi_voice_room_wallet;
                MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_voice_room_wallet, constraintLayoutInflate);
                if (magicIndicatorIcdkqoxt != null) {
                    i = R.id.sbv_voice_room_wallet_bar;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_voice_room_wallet_bar, constraintLayoutInflate) != null) {
                        i = R.id.vp_voice_room_wallet;
                        ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_voice_room_wallet, constraintLayoutInflate);
                        if (viewPagerIcdkqoxt != null) {
                            return new adynwesg(constraintLayoutInflate, imageViewIcdkqoxt, imageButtonIcdkqoxt, magicIndicatorIcdkqoxt, viewPagerIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @rmkpgoxt.irdyhqob(threadMode = ThreadMode.MAIN)
    public final void receiverEvent(PayStateEven payStateEven) {
        ApiPoint.vmkneqpo("Google充值", "派币成功,刷新余额");
        L.adhwqgfj(this.vrmdykex, "派币成功,刷新余额");
        if (payStateEven == null || payStateEven.rayksgxt == null) {
            return;
        }
        ((VoiceRoomWalletViewModel) this.irdyhqob.getValue()).adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(this);
        this.rmykpgbt = getIntent().getIntExtra("index", 0);
        ArrayList<Integer> arrayList = this.cmdkheqj;
        arrayList.clear();
        ArrayList<Fragment> arrayList2 = this.rmdnweqx;
        arrayList2.clear();
        arrayList.add(R.string.voiceroom_text_wallets);
        arrayList.add(R.string.voiceroom_text_diamonds);
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voice/fragment/VoiceRoomWalletFragment").navigation();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        arrayList2.add((Fragment) objNavigation);
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        arrayList2.add((userBeanAmeqpsol == null || !userBeanAmeqpsol.rkepsjbu()) ? new VoiceRoomDiamondsFragment() : new VoiceRoomGoldSellerDiamondsFragment());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        adynwesg().ivramyku.setAdapter(new rdynqpgu.rayksgxt(supportFragmentManager, arrayList2));
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(this);
        vmkneqpoVar.setAdapter(new imynwpfb(this));
        adynwesg().rayksgxt.setNavigator(vmkneqpoVar);
        adynwesg().ivramyku.cmnpsoju(new com.voiceroom.widgets.ihpsofjb(adynwesg().rayksgxt));
        adynwesg().ivramyku.setCurrentItem(this.rmykpgbt);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg adynwesgVarAdynwesg = adynwesg();
        adynwesgVarAdynwesg.ameqpsol.setOnClickListener(new ameqpsol(this, 5));
        adynwesg adynwesgVarAdynwesg2 = adynwesg();
        adynwesgVarAdynwesg2.cmnpsoju.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(3));
    }
}