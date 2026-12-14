package com.voiceroom.ui.fragment.agency.withdraw;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.vmkneqpo;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.GradientTextView;
import com.net.retrofit.bean.AgencyWalletDiamondResponse;
import com.net.retrofit.bean.AgencyWithdrawBeforeCheckResponse;
import com.net.retrofit.bean.AgencyWithdrawPriceListResponse;
import com.net.retrofit.bean.AgencyWithdrawWayListResponse;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.agency.withdraw.AgencyWithdrawPriceAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomWalletViewModel;
import com.voiceroom.ui.viewmodel.agency.AgencyWithdrawViewModel;
import irckwqgf.rmykpgbt;
import ivdykwfb.cmnpsoju;
import java.util.List;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.rayksgxt;
import rcmqpgjt.cdykhepx;
import rcmqpgjt.imynwpfb;
import rykwsojt.cykhnqbl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Agency / Agent / Celebrity Role
 * Detected Roles: Agency / Agent / Celebrity / Official
 * Domain Role Signals: voiceroom
 */

public final class AgencyWithdrawPersonalFragment extends BaseFragment<cykhnqbl> {
    public static final vmkneqpo vryhnwqf = new vmkneqpo(null);
    public String cmdkheqj;
    public AgencyWithdrawWayListResponse ihpsofjb;
    public final ViewModelLazy ikhwpfjl;
    public final ViewModelLazy irdyhqob;
    public String rmdnweqx;
    public boolean rmykpgbt;
    public final rayksgxt vrdkhpbx;
    public final ViewModelLazy vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    public AgencyWithdrawPersonalFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomWalletViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(AgencyWithdrawViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$special$$inlined$activityViewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
            }
        });
        this.cmdkheqj = "0";
        this.rmdnweqx = "0";
        this.vrdkhpbx = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<AgencyWithdrawPriceAdapter>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$adapter$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final AgencyWithdrawPriceAdapter invoke() {
                AgencyWithdrawPriceAdapter agencyWithdrawPriceAdapter = new AgencyWithdrawPriceAdapter();
                agencyWithdrawPriceAdapter.rweobxtu(this.rayksgxt.vrahqpbl().ivramyku, R.layout.voiceroom_base_empty_view);
                return agencyWithdrawPriceAdapter;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_agency_withdraw_personal, (ViewGroup) null, false);
        int i = R.id.deter;
        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.deter, constraintLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.diamond;
            GradientTextView gradientTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamond, constraintLayoutInflate);
            if (gradientTextViewIcdkqoxt != null) {
                i = R.id.diamondCl;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondCl, constraintLayoutInflate) != null) {
                    i = R.id.diamond_dollar;
                    GradientTextView gradientTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamond_dollar, constraintLayoutInflate);
                    if (gradientTextViewIcdkqoxt2 != null) {
                        i = R.id.diamondTitle;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.diamondTitle, constraintLayoutInflate) != null) {
                            i = R.id.method;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.method, constraintLayoutInflate) != null) {
                                i = R.id.recyclerView;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerView, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.set;
                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.set, constraintLayoutInflate);
                                    if (textViewIcdkqoxt2 != null) {
                                        i = R.id.typeImg;
                                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.typeImg, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt != null) {
                                            i = R.id.typeLl;
                                            LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.typeLl, constraintLayoutInflate);
                                            if (linearLayoutIcdkqoxt != null) {
                                                i = R.id.typeMethodCl;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.typeMethodCl, constraintLayoutInflate) != null) {
                                                    i = R.id.typeName;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.typeName, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        return new cykhnqbl(constraintLayoutInflate, textViewIcdkqoxt, gradientTextViewIcdkqoxt, gradientTextViewIcdkqoxt2, recyclerViewIcdkqoxt, textViewIcdkqoxt2, imageViewIcdkqoxt, linearLayoutIcdkqoxt, textViewIcdkqoxt3);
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

    public final AgencyWithdrawPriceAdapter ircdkpjt() {
        return (AgencyWithdrawPriceAdapter) this.vrdkhpbx.getValue();
    }

    public final AgencyWithdrawViewModel irmysgfb() {
        return (AgencyWithdrawViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((VoiceRoomWalletViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new cmnpsoju(new rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                String strVmkneqpo;
                String strCmnpsoju;
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                String str = "0";
                if (cdykhepxVar2 == null || (strVmkneqpo = cdykhepxVar2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment = this.rayksgxt;
                agencyWithdrawPersonalFragment.cmdkheqj = strVmkneqpo;
                if (cdykhepxVar2 != null && (strCmnpsoju = cdykhepxVar2.cmnpsoju()) != null) {
                    str = strCmnpsoju;
                }
                agencyWithdrawPersonalFragment.rmdnweqx = str;
                agencyWithdrawPersonalFragment.vrahqpbl().ameqpsol.setText(cdykhepxVar2 != null ? cdykhepxVar2.vmkneqpo() : null);
                agencyWithdrawPersonalFragment.vrahqpbl().rayksgxt.setText(cmnpsoju.irdyhqob(agencyWithdrawPersonalFragment.rmdnweqx, "$"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy = this.irdyhqob;
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ircmdwst.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyWalletDiamondResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyWalletDiamondResponse agencyWalletDiamondResponse) {
                String strVmkneqpo;
                String strCmnpsoju;
                AgencyWalletDiamondResponse agencyWalletDiamondResponse2 = agencyWalletDiamondResponse;
                String str = "0";
                if (agencyWalletDiamondResponse2 == null || (strVmkneqpo = agencyWalletDiamondResponse2.vmkneqpo()) == null) {
                    strVmkneqpo = "0";
                }
                AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment = this.rayksgxt;
                agencyWithdrawPersonalFragment.cmdkheqj = strVmkneqpo;
                if (agencyWalletDiamondResponse2 != null && (strCmnpsoju = agencyWalletDiamondResponse2.cmnpsoju()) != null) {
                    str = strCmnpsoju;
                }
                agencyWithdrawPersonalFragment.rmdnweqx = str;
                agencyWithdrawPersonalFragment.vrahqpbl().ameqpsol.setText(agencyWithdrawPersonalFragment.cmdkheqj);
                agencyWithdrawPersonalFragment.vrahqpbl().rayksgxt.setText(cmnpsoju.irdyhqob(agencyWithdrawPersonalFragment.rmdnweqx, "$"));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyWithdrawWayListResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyWithdrawWayListResponse agencyWithdrawWayListResponse) {
                AgencyWithdrawWayListResponse agencyWithdrawWayListResponse2 = agencyWithdrawWayListResponse;
                AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment = this.rayksgxt;
                agencyWithdrawPersonalFragment.ihpsofjb = agencyWithdrawWayListResponse2;
                hnqsgjbt.adhwqgfj(agencyWithdrawPersonalFragment.vrahqpbl().vrmdykex, agencyWithdrawWayListResponse2 != null);
                if (agencyWithdrawWayListResponse2 != null) {
                    float f = 16;
                    myweqsfj.rmykpgbt(agencyWithdrawPersonalFragment.vrahqpbl().ikhwpfjl, agencyWithdrawWayListResponse2.getIcon(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 0);
                    agencyWithdrawPersonalFragment.vrahqpbl().irdyhqob.setText(agencyWithdrawWayListResponse2.adhwqgfj());
                }
                agencyWithdrawPersonalFragment.vayhefxu();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl();
        irmysgfb().vrmdykex.adhwqgfj(this, new cmnpsoju(new rmykpgbt<List<? extends AgencyWithdrawPriceListResponse>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends AgencyWithdrawPriceListResponse> list) {
                AgencyWithdrawPersonalFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawPersonalFragment.vryhnwqf;
                this.rayksgxt.ircdkpjt().vmnepjlt(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().rcmdsgjl.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyWithdrawBeforeCheckResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyWithdrawBeforeCheckResponse agencyWithdrawBeforeCheckResponse) {
                AgencyWithdrawBeforeCheckResponse agencyWithdrawBeforeCheckResponse2 = agencyWithdrawBeforeCheckResponse;
                if (agencyWithdrawBeforeCheckResponse2 != null) {
                    AgencyWithdrawPersonalFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawPersonalFragment.vryhnwqf;
                    AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment = this.rayksgxt;
                    AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = (AgencyWithdrawPriceListResponse) ((vmkneqpo) agencyWithdrawPersonalFragment.ircdkpjt()).neqsfblt.get(agencyWithdrawPersonalFragment.ircdkpjt().iramdesf);
                    AgencyWithdrawWayListResponse agencyWithdrawWayListResponse = agencyWithdrawPersonalFragment.ihpsofjb;
                    String money = agencyWithdrawPersonalFragment.cmdkheqj;
                    boolean z = agencyWithdrawPersonalFragment.rmykpgbt;
                    cdhnwfbx.adhwqgfj(money, "money");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/withdraw_personal_confirm_again").withBoolean("isGuild", z).withString("money", money).withSerializable("price", agencyWithdrawPriceListResponse).withSerializable("way", agencyWithdrawWayListResponse).withSerializable("info", agencyWithdrawBeforeCheckResponse2).navigation();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrdkhpbx.adhwqgfj(this, new cmnpsoju(new rmykpgbt<AgencyWithdrawBeforeCheckResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(AgencyWithdrawBeforeCheckResponse agencyWithdrawBeforeCheckResponse) {
                AgencyWithdrawPersonalFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawPersonalFragment.vryhnwqf;
                AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment = this.rayksgxt;
                AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = (AgencyWithdrawPriceListResponse) ((vmkneqpo) agencyWithdrawPersonalFragment.ircdkpjt()).neqsfblt.get(agencyWithdrawPersonalFragment.ircdkpjt().iramdesf);
                AgencyWithdrawWayListResponse agencyWithdrawWayListResponse = agencyWithdrawPersonalFragment.ihpsofjb;
                String money = agencyWithdrawPersonalFragment.cmdkheqj;
                boolean z = agencyWithdrawPersonalFragment.rmykpgbt;
                cdhnwfbx.adhwqgfj(money, "money");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/withdraw_personal_confirm_again").withBoolean("isGuild", z).withString("money", money).withSerializable("price", agencyWithdrawPriceListResponse).withSerializable("way", agencyWithdrawWayListResponse).withSerializable("info", agencyWithdrawBeforeCheckResponse).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().myweqsfj.adhwqgfj(this, new cmnpsoju(new rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                FragmentActivity fragmentActivityRequireActivity = this.rayksgxt.requireActivity();
                cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vryhnwqf.adhwqgfj(this, new cmnpsoju(new rmykpgbt<imynwpfb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(imynwpfb imynwpfbVar) {
                imynwpfb imynwpfbVar2 = imynwpfbVar;
                FragmentActivity fragmentActivityRequireActivity = this.rayksgxt.requireActivity();
                cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
                vrmdykex vrmdykexVar = new vrmdykex(fragmentActivityRequireActivity, 1);
                vrmdykexVar.adhwqgfj(imynwpfbVar2 != null ? imynwpfbVar2.cmnpsoju() : null);
                vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_ok));
                vrmdykexVar.show();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((AgencyWithdrawViewModel) viewModelLazy.getValue()).ivhgbltu.adhwqgfj(this, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initData$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                cdhnwfbx.ivramyku(it, "it");
                this.rayksgxt.rmykpgbt(it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public void onResume() {
        super.onResume();
        irmysgfb().cdhnwfbx();
    }

    public final void vayhefxu() {
        if (this.ihpsofjb == null || ircdkpjt().iramdesf < 0) {
            vrahqpbl().cmnpsoju.setEnabled(false);
        } else {
            vrahqpbl().cmnpsoju.setEnabled(true);
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initListener$1
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/withdraw_method").navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.agency.withdraw.AgencyWithdrawPersonalFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strAmeqpsol;
                String strCmnpsoju;
                String strAmeqpsol2;
                String strCmnpsoju2;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                AgencyWithdrawPersonalFragment.vmkneqpo vmkneqpoVar = AgencyWithdrawPersonalFragment.vryhnwqf;
                AgencyWithdrawPersonalFragment agencyWithdrawPersonalFragment = this.rayksgxt;
                AgencyWithdrawPriceListResponse agencyWithdrawPriceListResponse = (AgencyWithdrawPriceListResponse) ((vmkneqpo) agencyWithdrawPersonalFragment.ircdkpjt()).neqsfblt.get(agencyWithdrawPersonalFragment.ircdkpjt().iramdesf);
                AgencyWithdrawWayListResponse agencyWithdrawWayListResponse = agencyWithdrawPersonalFragment.ihpsofjb;
                String str = "";
                if (agencyWithdrawPersonalFragment.rmykpgbt) {
                    AgencyWithdrawViewModel agencyWithdrawViewModelIrmysgfb = agencyWithdrawPersonalFragment.irmysgfb();
                    if (agencyWithdrawPriceListResponse == null || (strAmeqpsol2 = agencyWithdrawPriceListResponse.ameqpsol()) == null) {
                        strAmeqpsol2 = "";
                    }
                    if (agencyWithdrawWayListResponse != null && (strCmnpsoju2 = agencyWithdrawWayListResponse.cmnpsoju()) != null) {
                        str = strCmnpsoju2;
                    }
                    agencyWithdrawViewModelIrmysgfb.rmykpgbt(strAmeqpsol2, str);
                } else {
                    AgencyWithdrawViewModel agencyWithdrawViewModelIrmysgfb2 = agencyWithdrawPersonalFragment.irmysgfb();
                    if (agencyWithdrawPriceListResponse == null || (strAmeqpsol = agencyWithdrawPriceListResponse.ameqpsol()) == null) {
                        strAmeqpsol = "";
                    }
                    if (agencyWithdrawWayListResponse != null && (strCmnpsoju = agencyWithdrawWayListResponse.cmnpsoju()) != null) {
                        str = strCmnpsoju;
                    }
                    agencyWithdrawViewModelIrmysgfb2.ircmdwst("PERSONAL", strAmeqpsol, str);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) ircdkpjt()).irdyhqob = new ikhwpfjl(this, 19);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Bundle arguments = getArguments();
        this.rmykpgbt = arguments != null ? arguments.getBoolean("isGuild") : false;
        vrahqpbl().ivramyku.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        vrahqpbl().ivramyku.setAdapter(ircdkpjt());
    }
}