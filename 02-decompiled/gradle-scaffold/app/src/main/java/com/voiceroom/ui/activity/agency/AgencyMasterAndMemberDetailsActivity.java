package com.voiceroom.ui.activity.agency;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.viewpager2.widget.ViewPager2;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.RoundImageView;
import com.example.module_net.response.UserBean;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterDataFragment;
import com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterSalaryFragment;
import com.voiceroom.ui.fragment.agency.agentDetails.AgencyMasterWalletFragment;
import com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberDataFragment;
import com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberSalaryFragment;
import com.voiceroom.ui.fragment.agency.memberDetails.AgencyMemberWalletFragment;
import com.voiceroom.ui.viewmodel.SearchVoiceRoomViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.cmywepol;
import rykwsojt.rkepsjbu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyMasterAndMemberDetailsActivity extends BaseActivity<rkepsjbu> {
    public static final /* synthetic */ int rachnptu = 0;
    public int rmdnweqx;
    public final ViewModelLazy vrmdykex;
    public String irdyhqob = "";
    public String cmdkheqj = "";
    public String rmykpgbt = "";
    public String ihpsofjb = "";
    public String vrdkhpbx = "";
    public final ArrayList<Integer> vryhnwqf = new ArrayList<>();
    public final ArrayList<Fragment> cdhnwfbx = new ArrayList<>();

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public AgencyMasterAndMemberDetailsActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(SearchVoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.agency.AgencyMasterAndMemberDetailsActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.agency.AgencyMasterAndMemberDetailsActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.agency.AgencyMasterAndMemberDetailsActivity$special$$inlined$viewModels$default$3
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
        if (this.rmykpgbt.length() != 0) {
            ViewModelLazy viewModelLazy = this.vrmdykex;
            ((SearchVoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj(this.rmykpgbt);
            ((SearchVoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends cmywepol>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMasterAndMemberDetailsActivity$initData$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(List<? extends cmywepol> list) {
                    cmywepol cmywepolVar;
                    List<? extends cmywepol> list2 = list;
                    if (list2 != null && (cmywepolVar = (cmywepol) kotlin.collections.neqsfblt.rmkwqpsb(list2)) != null) {
                        AgencyMasterAndMemberDetailsActivity agencyMasterAndMemberDetailsActivity = this.rayksgxt;
                        RoundImageView roundImageView = agencyMasterAndMemberDetailsActivity.adynwesg().cmnpsoju;
                        cdhnwfbx.ivramyku(roundImageView, "mBinding.avatarIv");
                        float f = 48;
                        myweqsfj.cmdkheqj(roundImageView, cmywepolVar.cmnpsoju(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                        agencyMasterAndMemberDetailsActivity.adynwesg().ivramyku.setText(cmywepolVar.ikhwpfjl());
                        agencyMasterAndMemberDetailsActivity.adynwesg().ameqpsol.setText(acdywgoj.rayksgxt.rmykpgbt("ID:", cmywepolVar.rayksgxt()));
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            return;
        }
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        float f = 48;
        myweqsfj.cmdkheqj(adynwesg().cmnpsoju, userBeanAmeqpsol != null ? userBeanAmeqpsol.getAvatar() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
        adynwesg().ivramyku.setText(userBeanAmeqpsol != null ? userBeanAmeqpsol.rachnptu() : null);
        adynwesg().ameqpsol.setText(acdywgoj.rayksgxt.rmykpgbt("ID:", userBeanAmeqpsol != null ? userBeanAmeqpsol.ivramyku() : null));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_agency_member_details, (ViewGroup) null, false);
        int i = R.id.avatarIv;
        RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.avatarIv, constraintLayoutInflate);
        if (roundImageViewIcdkqoxt != null) {
            i = R.id.bottom_line;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                i = R.id.idTv;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.idTv, constraintLayoutInflate);
                if (textViewIcdkqoxt != null) {
                    i = R.id.infoFl;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.infoFl, constraintLayoutInflate) != null) {
                        i = R.id.memberGroup;
                        Group groupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.memberGroup, constraintLayoutInflate);
                        if (groupIcdkqoxt != null) {
                            i = R.id.nameTv;
                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nameTv, constraintLayoutInflate);
                            if (textViewIcdkqoxt2 != null) {
                                i = R.id.tabLine;
                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tabLine, constraintLayoutInflate);
                                if (viewIcdkqoxt != null) {
                                    i = R.id.tablayout;
                                    TabLayout tabLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tablayout, constraintLayoutInflate);
                                    if (tabLayoutIcdkqoxt != null) {
                                        i = R.id.tablayoutFl;
                                        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tablayoutFl, constraintLayoutInflate);
                                        if (frameLayoutIcdkqoxt != null) {
                                            i = R.id.titleBar;
                                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleBar, constraintLayoutInflate);
                                            if (viewIcdkqoxt2 != null) {
                                                akeqsjxt.cmnpsoju cmnpsojuVarVmkneqpo = akeqsjxt.cmnpsoju.vmkneqpo(viewIcdkqoxt2);
                                                i = R.id.titleLine;
                                                View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.titleLine, constraintLayoutInflate);
                                                if (viewIcdkqoxt3 != null) {
                                                    i = R.id.viewPager;
                                                    ViewPager2 viewPager2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.viewPager, constraintLayoutInflate);
                                                    if (viewPager2Icdkqoxt != null) {
                                                        return new rkepsjbu(constraintLayoutInflate, roundImageViewIcdkqoxt, textViewIcdkqoxt, groupIcdkqoxt, textViewIcdkqoxt2, viewIcdkqoxt, tabLayoutIcdkqoxt, frameLayoutIcdkqoxt, cmnpsojuVarVmkneqpo, viewIcdkqoxt3, viewPager2Icdkqoxt);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        String stringExtra = getIntent().getStringExtra("agencyId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.irdyhqob = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("role");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.cmdkheqj = stringExtra2;
        this.rmdnweqx = getIntent().getIntExtra("tab", 0);
        String stringExtra3 = getIntent().getStringExtra("userId");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.rmykpgbt = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("startShowDate");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.ihpsofjb = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("endShowDate");
        this.vrdkhpbx = stringExtra5 != null ? stringExtra5 : "";
        int length = this.rmykpgbt.length();
        ArrayList<Integer> arrayList = this.vryhnwqf;
        ArrayList<Fragment> arrayList2 = this.cdhnwfbx;
        if (length == 0) {
            if (cdhnwfbx.vmkneqpo(this.cmdkheqj, "MASTER")) {
                adynwesg().irdyhqob.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_data_agent_detail));
                hnqsgjbt.adhwqgfj(adynwesg().rayksgxt, false);
                AgencyMasterDataFragment.ihpsofjb.getClass();
                arrayList2.add(new AgencyMasterDataFragment());
                AgencyMasterSalaryFragment.rmdnweqx.getClass();
                arrayList2.add(new AgencyMasterSalaryFragment());
                AgencyMasterWalletFragment.vmkneqpo vmkneqpoVar = AgencyMasterWalletFragment.vrmdykex;
                String agencyId = this.irdyhqob;
                vmkneqpoVar.getClass();
                cdhnwfbx.adhwqgfj(agencyId, "agencyId");
                AgencyMasterWalletFragment agencyMasterWalletFragment = new AgencyMasterWalletFragment();
                agencyMasterWalletFragment.setArguments(new Bundle());
                arrayList2.add(agencyMasterWalletFragment);
            } else {
                adynwesg().irdyhqob.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_data_member_detail));
                hnqsgjbt.adhwqgfj(adynwesg().rayksgxt, true);
                AgencyMemberDataFragment.ihpsofjb.getClass();
                arrayList2.add(AgencyMemberDataFragment.vmkneqpo.vmkneqpo(null, null, null));
                AgencyMemberSalaryFragment.rmykpgbt.getClass();
                arrayList2.add(new AgencyMemberSalaryFragment());
                AgencyMemberWalletFragment.vmkneqpo vmkneqpoVar2 = AgencyMemberWalletFragment.vrmdykex;
                String agencyId2 = this.irdyhqob;
                vmkneqpoVar2.getClass();
                cdhnwfbx.adhwqgfj(agencyId2, "agencyId");
                AgencyMemberWalletFragment agencyMemberWalletFragment = new AgencyMemberWalletFragment();
                Bundle bundle = new Bundle();
                bundle.putString("agencyId", agencyId2);
                agencyMemberWalletFragment.setArguments(bundle);
                arrayList2.add(agencyMemberWalletFragment);
            }
            arrayList.add(R.string.voiceroom_agency_data);
            arrayList.add(R.string.voiceroom_agency_salary);
            arrayList.add(R.string.voiceroom_agency_balance);
        } else {
            adynwesg().irdyhqob.cmnpsoju.setText(StringExtKt.rayksgxt(R.string.voiceroom_agency_data_member_detail));
            hnqsgjbt.adhwqgfj(adynwesg().rayksgxt, true);
            hnqsgjbt.adhwqgfj(adynwesg().vrmdykex, false);
            AgencyMemberDataFragment.vmkneqpo vmkneqpoVar3 = AgencyMemberDataFragment.ihpsofjb;
            String str = this.rmykpgbt;
            String str2 = this.ihpsofjb;
            String str3 = this.vrdkhpbx;
            vmkneqpoVar3.getClass();
            arrayList2.add(AgencyMemberDataFragment.vmkneqpo.vmkneqpo(str, str2, str3));
            arrayList.add(R.string.voiceroom_agency_data);
        }
        adynwesg().rmdnweqx.setAdapter(new rdynqpgu.ameqpsol(this, arrayList2));
        adynwesg().rmdnweqx.setOffscreenPageLimit(arrayList.size());
        new TabLayoutMediator(adynwesg().ikhwpfjl, adynwesg().rmdnweqx, new rayksgxt(this, 0)).attach();
        TabLayout.Tab tabAt = adynwesg().ikhwpfjl.getTabAt(this.rmdnweqx);
        if (tabAt != null) {
            tabAt.select();
        }
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().irdyhqob.ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.agency.AgencyMasterAndMemberDetailsActivity$initListener$1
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
    }
}