package com.showroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.adhwqgfj;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.showroom.ui.viewmodel.home.SRStartLiveViewModel;
import com.showroom.ui.viewmodel.settlement.ShowRoomSettlementViewModel;
import com.voiceroom.base.BaseActivity;
import dykhpgtu.rayksgxt;
import irckwqgf.rmykpgbt;
import ivdyfjbu.vmkneqpo;
import java.util.Arrays;
import java.util.Locale;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import mdhnqpfx.ikhwpfjl;

public final class ShowRoomSettlementActivity extends BaseActivity<rayksgxt> {
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt rmykpgbtVar) {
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public ShowRoomSettlementActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(ShowRoomSettlementViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$special$$inlined$viewModels$default$3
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
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(SRStartLiveViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$special$$inlined$viewModels$default$6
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

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        ((ShowRoomSettlementViewModel) this.vrmdykex.getValue()).ivramyku();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.activity_showroom_settlement, (ViewGroup) null, false);
        int i = R.id.live_abnormal_tips;
        TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.live_abnormal_tips, linearLayoutInflate);
        if (textViewIcdkqoxt != null) {
            i = R.id.live_end_state;
            ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.live_end_state, linearLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.live_time;
                TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.live_time, linearLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.restart_live;
                    TextView textViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.restart_live, linearLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.room_list;
                        TextView textViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.room_list, linearLayoutInflate);
                        if (textViewIcdkqoxt4 != null) {
                            i = R.id.sbv_top_space;
                            if (cdhnwfbx.icdkqoxt(R.id.sbv_top_space, linearLayoutInflate) != null) {
                                return new rayksgxt(linearLayoutInflate, textViewIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        hnqsgjbt.ameqpsol(adynwesg().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                ((SRStartLiveViewModel) this.rayksgxt.irdyhqob.getValue()).vrmdykex();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((ShowRoomSettlementViewModel) this.vrmdykex.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ryheqgbt.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ryheqgbt.cmnpsoju cmnpsojuVar) {
                Long lIrdyhqob;
                ryheqgbt.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                if (cmnpsojuVar2 != null) {
                    boolean zRmykpgbt = cmnpsojuVar2.rmykpgbt();
                    ShowRoomSettlementActivity showRoomSettlementActivity = this.rayksgxt;
                    if (zRmykpgbt) {
                        hnqsgjbt.adhwqgfj(showRoomSettlementActivity.adynwesg().cmnpsoju, true);
                        rayksgxt rayksgxtVarAdynwesg = showRoomSettlementActivity.adynwesg();
                        CharSequence charSequenceVmkneqpo = cmnpsojuVar2.vmkneqpo();
                        rayksgxtVarAdynwesg.cmnpsoju.setText(charSequenceVmkneqpo != null ? charSequenceVmkneqpo : "");
                        myweqsfj.ikhwpfjl(showRoomSettlementActivity.adynwesg().ameqpsol, R.mipmap.icon_video_end_settlement_violation);
                    } else {
                        showRoomSettlementActivity.adynwesg().cmnpsoju.setText("");
                        hnqsgjbt.adhwqgfj(showRoomSettlementActivity.adynwesg().cmnpsoju, false);
                        myweqsfj.ikhwpfjl(showRoomSettlementActivity.adynwesg().ameqpsol, R.mipmap.icon_video_end_settlement_other);
                    }
                    rayksgxt rayksgxtVarAdynwesg2 = showRoomSettlementActivity.adynwesg();
                    String strRayksgxt = StringExtKt.rayksgxt(R.string.text_live_time_html);
                    adhwqgfj.vmkneqpo vmkneqpoVar = adhwqgfj.vmkneqpo;
                    String strAdhwqgfj = cmnpsojuVar2.adhwqgfj();
                    vmkneqpoVar.getClass();
                    String str = "00:00:00";
                    if (strAdhwqgfj != null && strAdhwqgfj.length() != 0 && (lIrdyhqob = kotlin.text.cdhnwfbx.irdyhqob(strAdhwqgfj)) != null) {
                        long jLongValue = lIrdyhqob.longValue();
                        long j = 3600;
                        long j2 = 60;
                        str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jLongValue / j), Long.valueOf((jLongValue % j) / j2), Long.valueOf(jLongValue % j2)}, 3));
                    }
                    rayksgxtVarAdynwesg2.rayksgxt.setText(Html.fromHtml(String.format(strRayksgxt, Arrays.copyOf(new Object[]{str}, 1))));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy = this.irdyhqob;
        SRStartLiveViewModel sRStartLiveViewModel = (SRStartLiveViewModel) viewModelLazy.getValue();
        sRStartLiveViewModel.ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRStartLiveViewModel sRStartLiveViewModel2 = (SRStartLiveViewModel) viewModelLazy.getValue();
        sRStartLiveViewModel2.ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<SRStartLiveViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomSettlementActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRStartLiveViewModel.vmkneqpo vmkneqpoVar) {
                SRStartLiveViewModel.vmkneqpo it = vmkneqpoVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof SRStartLiveViewModel.vmkneqpo.cmnpsoju;
                ShowRoomSettlementActivity showRoomSettlementActivity = this.rayksgxt;
                if (z) {
                    FragmentManager supportFragmentManager = showRoomSettlementActivity.getSupportFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/recover").navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    DialogFragment dialogFragment = (DialogFragment) objNavigation;
                    Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_showroom/dialog/recover");
                    if (!supportFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                        dialogFragment.show(supportFragmentManager, "/module_showroom/dialog/recover");
                    }
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.C٠٠٢٧vmkneqpo) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/preview").navigation();
                    showRoomSettlementActivity.finish();
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.rayksgxt) {
                    vrmdykex vrmdykexVar = new vrmdykex(showRoomSettlementActivity, 1);
                    vrmdykexVar.irdyhqob((String) null);
                    vrmdykexVar.adhwqgfj(((SRStartLiveViewModel.vmkneqpo.rayksgxt) it).vmkneqpo);
                    vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                    vrmdykexVar.show();
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.ameqpsol) {
                    ikhwpfjl.cmnpsoju(((SRStartLiveViewModel.vmkneqpo.ameqpsol) it).vmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}