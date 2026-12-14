package com.showroom.ui.activity.setting;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.viewpager.widget.ViewPager;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.showroom.ui.fragment.setting.ShowRoomAdminSetByAdminFragment;
import com.showroom.ui.fragment.setting.ShowRoomAdminSetByMemberFragment;
import com.showroom.ui.viewmodel.setting.ShowRoomAdminSetViewModel;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.base.BaseFragment;
import dykhpgtu.acmynblt;
import dykhpgtu.irayejlu;
import dykhpgtu.ivramyku;
import irckwqgf.rmykpgbt;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rdynqpgu.rayksgxt;

public final class ShowRoomAdminSetActivity extends BaseActivity<ivramyku> {
    public final ViewModelLazy rmdnweqx;
    public String vrmdykex = "";
    public final List<BaseFragment<irayejlu>> irdyhqob = rachnptu.adhwqgfj(new ShowRoomAdminSetByMemberFragment(), new ShowRoomAdminSetByAdminFragment());
    public final List<String> cmdkheqj = rachnptu.adhwqgfj(StringExtKt.rayksgxt(R.string.text_member_list), StringExtKt.rayksgxt(R.string.text_admin_list));

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public ShowRoomAdminSetActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.rmdnweqx = new ViewModelLazy(ircmdwst.vmkneqpo(ShowRoomAdminSetViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.setting.ShowRoomAdminSetActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.setting.ShowRoomAdminSetActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.setting.ShowRoomAdminSetActivity$special$$inlined$viewModels$default$3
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
    public final void idywqpfx() throws NullPointerException {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        if (this.vrmdykex == null) {
            finish();
            return;
        }
        ShowRoomAdminSetViewModel showRoomAdminSetViewModel = (ShowRoomAdminSetViewModel) this.rmdnweqx.getValue();
        String str = this.vrmdykex;
        cdhnwfbx.ameqpsol(str);
        showRoomAdminSetViewModel.ivramyku = str;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.activity_sr_admin_set, (ViewGroup) null, false);
        int i = R.id.adminSet;
        MagicIndicator magicIndicatorIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.adminSet, constraintLayoutInflate);
        if (magicIndicatorIcdkqoxt != null) {
            i = R.id.titleBar;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                ConstraintLayout constraintLayout = constraintLayoutIcdkqoxt;
                int i2 = R.id.ibBack;
                ImageButton imageButtonIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ibBack, constraintLayoutIcdkqoxt);
                if (imageButtonIcdkqoxt != null) {
                    i2 = R.id.tvTitle;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutIcdkqoxt);
                    if (textViewIcdkqoxt != null) {
                        acmynblt acmynbltVar = new acmynblt(constraintLayout, imageButtonIcdkqoxt, textViewIcdkqoxt, 0);
                        i = R.id.vLine;
                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vLine, constraintLayoutInflate);
                        if (viewIcdkqoxt != null) {
                            i = R.id.viewpager;
                            ViewPager viewPagerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewpager, constraintLayoutInflate);
                            if (viewPagerIcdkqoxt != null) {
                                return new ivramyku(constraintLayoutInflate, magicIndicatorIcdkqoxt, acmynbltVar, viewIcdkqoxt, viewPagerIcdkqoxt);
                            }
                        }
                    }
                }
                throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutIcdkqoxt.getResources().getResourceName(i2)));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        adynwesg().ameqpsol.rayksgxt.setText(StringExtKt.rayksgxt(R.string.text_admin_settings));
        ivramyku ivramykuVarAdynwesg = adynwesg();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
        List<BaseFragment<irayejlu>> list = this.irdyhqob;
        ivramykuVarAdynwesg.ivramyku.setAdapter(new rayksgxt(supportFragmentManager, list));
        adynwesg().ivramyku.setOffscreenPageLimit(list.size());
        vraepsgx.vmkneqpo vmkneqpoVar = new vraepsgx.vmkneqpo(this);
        vmkneqpoVar.setAdjustMode(true);
        vmkneqpoVar.setAdapter(new cmnpsoju(this));
        adynwesg().cmnpsoju.setNavigator(vmkneqpoVar);
        adynwesg().ivramyku.cmnpsoju(new vykhwqgb.ameqpsol(adynwesg().cmnpsoju));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        hnqsgjbt.ameqpsol(adynwesg().ameqpsol.ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomAdminSetActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ShowRoomAdminSetViewModel showRoomAdminSetViewModel = (ShowRoomAdminSetViewModel) this.rmdnweqx.getValue();
        showRoomAdminSetViewModel.adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomAdminSetActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}