package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.viewpager.widget.ViewPager;
import com.example.module_net.response.CarInfoResponse;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.VoiceRoomChairpersonDiamondFragment;
import com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment;
import com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsDiamondsFragment;
import dykhpgtu.vdwqojbx;
import java.util.ArrayList;
import java.util.Calendar;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rykwsojt.idwesgbx;

public final class TransactionDetailsActivity extends BaseActivity<idwesgbx> implements View.OnClickListener {
    public static final /* synthetic */ int rmdnweqx = 0;
    public final ViewModelLazy vrmdykex;
    public final ArrayList<Integer> irdyhqob = new ArrayList<>();
    public final ArrayList<Fragment> cmdkheqj = new ArrayList<>();

    public TransactionDetailsActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.ihpsofjb.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.TransactionDetailsActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.TransactionDetailsActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.TransactionDetailsActivity$special$$inlined$viewModels$default$3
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

    public void onClick(View v) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(v, "v");
        if (v.getId() == R.id.ibBack) {
            finish();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_transaction_details, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.include_voice_room_transaction_details;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.include_voice_room_transaction_details, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                vdwqojbx vdwqojbxVarVmkneqpo = vdwqojbx.vmkneqpo(viewIcdkqoxt);
                i = R.id.mi_voice_room_transfer_details;
                MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mi_voice_room_transfer_details, constraintLayoutInflate);
                if (magicIndicatorIcdkqoxt != null) {
                    i = R.id.view_voice_room_transaction_details;
                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_transaction_details, constraintLayoutInflate);
                    if (viewIcdkqoxt2 != null) {
                        i = R.id.vp_voice_room_transaction_details;
                        ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vp_voice_room_transaction_details, constraintLayoutInflate);
                        if (viewPagerIcdkqoxt != null) {
                            return new idwesgbx(constraintLayoutInflate, vdwqojbxVarVmkneqpo, magicIndicatorIcdkqoxt, viewIcdkqoxt2, viewPagerIcdkqoxt);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        Calendar calendar = Calendar.getInstance();
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((com.voiceroom.ui.viewmodel.ihpsofjb) viewModelLazy.getValue()).ivramyku.ihpsofjb(Integer.valueOf(calendar.get(1)));
        ((com.voiceroom.ui.viewmodel.ihpsofjb) viewModelLazy.getValue()).adhwqgfj.ihpsofjb(Integer.valueOf(calendar.get(2) + 1));
        ((com.voiceroom.ui.viewmodel.ihpsofjb) viewModelLazy.getValue()).ikhwpfjl.ihpsofjb(Integer.valueOf(calendar.get(5)));
        ArrayList<Integer> arrayList = this.irdyhqob;
        arrayList.clear();
        ArrayList<Fragment> arrayList2 = this.cmdkheqj;
        arrayList2.clear();
        arrayList.add(R.string.voiceroom_text_coins);
        arrayList.add(R.string.voiceroom_text_diamonds);
        arrayList2.add(new VoiceRoomTransactionDetailsCoinsFragment());
        arrayList2.add(new VoiceRoomTransactionDetailsDiamondsFragment());
        UserBean.rayksgxt.getClass();
        CarInfoResponse carInfoResponseCmnpsoju = UserBean.vmkneqpo.cmnpsoju();
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(carInfoResponseCmnpsoju != null ? carInfoResponseCmnpsoju.vryhnwqf() : null, "YES")) {
            arrayList.add(R.string.voiceroom_text_agency);
            arrayList2.add(new VoiceRoomChairpersonDiamondFragment());
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        adynwesg().ivramyku.setAdapter(new rdynqpgu.rayksgxt(supportFragmentManager, arrayList2));
        adynwesg().ivramyku.setOffscreenPageLimit(arrayList.size());
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(this);
        vmkneqpoVar.setAdjustMode(true);
        vmkneqpoVar.setAdapter(new cdhnwfbx(this));
        adynwesg().ameqpsol.setNavigator(vmkneqpoVar);
        adynwesg().ivramyku.cmnpsoju(new com.voiceroom.widgets.ihpsofjb(adynwesg().ameqpsol));
        ((com.voiceroom.ui.viewmodel.ihpsofjb) viewModelLazy.getValue()).vrmdykex.ihpsofjb(0);
        adynwesg().cmnpsoju.cmnpsoju.setOnClickListener(this);
        adynwesg().cmnpsoju.cmnpsoju.setImageResource(R.mipmap.icon_back_black);
        TextView textView = adynwesg().cmnpsoju.ameqpsol;
        textView.setText(getString(R.string.voiceroom_text_transaction_details));
        Context context = textView.getContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(context, "context");
        textView.setTextColor(com.voiceroom.utils.vmkneqpo.vmkneqpo(R.color.color_333333, context));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        idwesgbx idwesgbxVarAdynwesg = adynwesg();
        idwesgbxVarAdynwesg.ivramyku.cmnpsoju(new vmkneqpo());
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
    }

    public static final class vmkneqpo implements ViewPager.cmdkheqj {
        public vmkneqpo() {
        }

        public final void onPageSelected(int i) {
            int i2 = TransactionDetailsActivity.rmdnweqx;
            ((com.voiceroom.ui.viewmodel.ihpsofjb) TransactionDetailsActivity.this.vrmdykex.getValue()).vrmdykex.ihpsofjb(Integer.valueOf(i));
        }

        public final void onPageScrollStateChanged(int i) {
        }

        public final void onPageScrolled(int i, float f, int i2) {
        }
    }
}