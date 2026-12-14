package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.idynwqps;
import com.net.retrofit.bean.VoiceRoomBaseEnum;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.VoiceRoomCoinsDetailsAdapter;
import com.voiceroom.ui.dialog.VoiceRoomChooseTimeDialog;
import com.voiceroom.ui.dialog.rmkwqpsb;
import com.voiceroom.ui.viewmodel.VoiceRoomTransactionDetailsCoinsViewModel;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.TimeZone;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.cyhsgfjx;
import rykwsojt.rykhwqjx;
import rykwsojt.vranwfxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTransactionDetailsCoinsFragment extends BaseFragment<rykhwqjx> {
    public Integer cmdkheqj;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(com.voiceroom.ui.viewmodel.ihpsofjb.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final VoiceRoomCoinsDetailsAdapter irdyhqob;
    public final String rmdnweqx;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public VoiceRoomTransactionDetailsCoinsFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomTransactionDetailsCoinsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = new VoiceRoomCoinsDetailsAdapter();
        this.cmdkheqj = 0;
        this.rmdnweqx = "Asia/Shanghai";
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_transaction_details_coins, (ViewGroup) null, false);
        int i = R.id.cl_info_top;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_info_top, constraintLayoutInflate) != null) {
            i = R.id.img_voice_room_transaction_details_arrow;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_transaction_details_arrow, constraintLayoutInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.linear_voice_room_transfer_details_filter;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.linear_voice_room_transfer_details_filter, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.rb_voice_room_transaction_details_coins_all;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_voice_room_transaction_details_coins_all, constraintLayoutInflate) != null) {
                        i = R.id.rb_voice_room_transaction_details_coins_expenses;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_voice_room_transaction_details_coins_expenses, constraintLayoutInflate) != null) {
                            i = R.id.rb_voice_room_transaction_details_coins_income;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_voice_room_transaction_details_coins_income, constraintLayoutInflate) != null) {
                                i = R.id.rg_voice_room_transaction_details_coins;
                                RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rg_voice_room_transaction_details_coins, constraintLayoutInflate);
                                if (radioGroupIcdkqoxt != null) {
                                    i = R.id.rv_voice_room_transaction_details_coins;
                                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_voice_room_transaction_details_coins, constraintLayoutInflate);
                                    if (recyclerViewIcdkqoxt != null) {
                                        i = R.id.srl_voice_room_transaction_details_coins;
                                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_voice_room_transaction_details_coins, constraintLayoutInflate);
                                        if (smartRefreshLayoutIcdkqoxt != null) {
                                            i = R.id.tv_voice_room_transaction_details_arrow;
                                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transaction_details_arrow, constraintLayoutInflate);
                                            if (textViewIcdkqoxt != null) {
                                                i = R.id.tv_voice_room_transaction_details_coins_expenses;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transaction_details_coins_expenses, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    i = R.id.tv_voice_room_transaction_details_coins_income;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transaction_details_coins_income, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        i = R.id.tv_voice_room_transaction_details_coins_time;
                                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_transaction_details_coins_time, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt4 != null) {
                                                            return new rykhwqjx(constraintLayoutInflate, imageViewIcdkqoxt, constraintLayoutIcdkqoxt, radioGroupIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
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
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final com.voiceroom.ui.viewmodel.ihpsofjb ircdkpjt() {
        return (com.voiceroom.ui.viewmodel.ihpsofjb) this.ikhwpfjl.getValue();
    }

    public final VoiceRoomTransactionDetailsCoinsViewModel irmysgfb() {
        return (VoiceRoomTransactionDetailsCoinsViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        irmysgfb().rmdnweqx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rmkwqpsb, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rmkwqpsb rmkwqpsbVar) {
                rmkwqpsb rmkwqpsbVar2 = rmkwqpsbVar;
                if (rmkwqpsbVar2 != null) {
                    String strCmnpsoju = rmkwqpsbVar2.cmnpsoju();
                    VoiceRoomTransactionDetailsCoinsFragment voiceRoomTransactionDetailsCoinsFragment = this.rayksgxt;
                    if (!kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strCmnpsoju, voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().ikhwpfjl.getText().toString())) {
                        voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().ikhwpfjl.setText(rmkwqpsbVar2.cmnpsoju());
                        voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().adhwqgfj.vrmdykex();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    VoiceRoomTransactionDetailsCoinsFragment voiceRoomTransactionDetailsCoinsFragment = this.rayksgxt;
                    Integer num = (Integer) voiceRoomTransactionDetailsCoinsFragment.ircdkpjt().vrmdykex.rayksgxt();
                    if (num != null && num.intValue() == 0) {
                        voiceRoomTransactionDetailsCoinsFragment.irmysgfb().ivramyku.ihpsofjb(voiceRoomTransactionDetailsCoinsFragment.ircdkpjt().ivramyku.rayksgxt());
                        voiceRoomTransactionDetailsCoinsFragment.irmysgfb().adhwqgfj.ihpsofjb(voiceRoomTransactionDetailsCoinsFragment.ircdkpjt().adhwqgfj.rayksgxt());
                        voiceRoomTransactionDetailsCoinsFragment.irmysgfb().ikhwpfjl.ihpsofjb(voiceRoomTransactionDetailsCoinsFragment.ircdkpjt().ikhwpfjl.rayksgxt());
                        voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().cmdkheqj.setText(voiceRoomTransactionDetailsCoinsFragment.irmysgfb().ivramyku.rayksgxt() + "-" + voiceRoomTransactionDetailsCoinsFragment.irmysgfb().adhwqgfj.rayksgxt() + "-" + voiceRoomTransactionDetailsCoinsFragment.irmysgfb().ikhwpfjl.rayksgxt());
                        voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().adhwqgfj.vrmdykex();
                        voiceRoomTransactionDetailsCoinsFragment.ircdkpjt().irdyhqob.ihpsofjb(Boolean.FALSE);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<cyhsgfjx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$initData$3
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:29:0x0099  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cyhsgfjx cyhsgfjxVar) {
                Collection collectionCmnpsoju;
                List listCmnpsoju;
                cyhsgfjx cyhsgfjxVar2 = cyhsgfjxVar;
                VoiceRoomTransactionDetailsCoinsFragment voiceRoomTransactionDetailsCoinsFragment = this.rayksgxt;
                rykhwqjx rykhwqjxVarVrahqpbl = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl();
                String string = voiceRoomTransactionDetailsCoinsFragment.getString(R.string.voiceroom_text_expenses_format);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(R.string.voiceroom_text_expenses_format)");
                rykhwqjxVarVrahqpbl.vrmdykex.setText(String.format(string, Arrays.copyOf(new Object[]{cyhsgfjxVar2 != null ? cyhsgfjxVar2.ameqpsol() : null}, 1)));
                rykhwqjx rykhwqjxVarVrahqpbl2 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl();
                String string2 = voiceRoomTransactionDetailsCoinsFragment.getString(R.string.voiceroom_text_income_format);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string2, "getString(R.string.voiceroom_text_income_format)");
                rykhwqjxVarVrahqpbl2.irdyhqob.setText(String.format(string2, Arrays.copyOf(new Object[]{cyhsgfjxVar2 != null ? cyhsgfjxVar2.rayksgxt() : null}, 1)));
                voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().adhwqgfj.ihpsofjb(true);
                Integer num = voiceRoomTransactionDetailsCoinsFragment.cmdkheqj;
                VoiceRoomCoinsDetailsAdapter voiceRoomCoinsDetailsAdapter = voiceRoomTransactionDetailsCoinsFragment.irdyhqob;
                if (num != null && num.intValue() == 0) {
                    voiceRoomCoinsDetailsAdapter.vmnepjlt(cyhsgfjxVar2 != null ? cyhsgfjxVar2.cmnpsoju() : null);
                    if (cyhsgfjxVar2 == null || (listCmnpsoju = cyhsgfjxVar2.cmnpsoju()) == null || !listCmnpsoju.isEmpty()) {
                        if ((cyhsgfjxVar2 != null ? cyhsgfjxVar2.cmnpsoju() : null) == null) {
                            rykhwqjx rykhwqjxVarVrahqpbl3 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl();
                            Context contextRequireContext = voiceRoomTransactionDetailsCoinsFragment.requireContext();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                            rykhwqjxVarVrahqpbl3.ivramyku.setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_voice_f2f2f2, contextRequireContext));
                            rykhwqjx rykhwqjxVarVrahqpbl4 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl();
                            ViewGroup.LayoutParams layoutParams = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().ivramyku.getLayoutParams();
                            layoutParams.height = -1;
                            rykhwqjxVarVrahqpbl4.ivramyku.setLayoutParams(layoutParams);
                        } else {
                            voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().ivramyku.setBackground((Drawable) null);
                            rykhwqjx rykhwqjxVarVrahqpbl5 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl();
                            ViewGroup.LayoutParams layoutParams2 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().ivramyku.getLayoutParams();
                            layoutParams2.height = -2;
                            rykhwqjxVarVrahqpbl5.ivramyku.setLayoutParams(layoutParams2);
                        }
                    } else {
                        rykhwqjx rykhwqjxVarVrahqpbl6 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl();
                        Context contextRequireContext2 = voiceRoomTransactionDetailsCoinsFragment.requireContext();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext2, "requireContext()");
                        rykhwqjxVarVrahqpbl6.ivramyku.setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_voice_f2f2f2, contextRequireContext2));
                        rykhwqjx rykhwqjxVarVrahqpbl7 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl();
                        ViewGroup.LayoutParams layoutParams3 = voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().ivramyku.getLayoutParams();
                        layoutParams3.height = -1;
                        rykhwqjxVarVrahqpbl7.ivramyku.setLayoutParams(layoutParams3);
                    }
                } else if (cyhsgfjxVar2 != null && (collectionCmnpsoju = cyhsgfjxVar2.cmnpsoju()) != null) {
                    voiceRoomCoinsDetailsAdapter.ameqpsol(collectionCmnpsoju);
                }
                if (((com.chad.library.adapter.base.vmkneqpo) voiceRoomCoinsDetailsAdapter).myweqsfj == null) {
                    akeqsjxt.adhwqgfj adhwqgfjVarVmkneqpo = akeqsjxt.adhwqgfj.vmkneqpo(voiceRoomTransactionDetailsCoinsFragment.getLayoutInflater(), voiceRoomTransactionDetailsCoinsFragment.vrahqpbl().ivramyku);
                    adhwqgfjVarVmkneqpo.rayksgxt.setText(voiceRoomTransactionDetailsCoinsFragment.getString(R.string.voiceroom_text_no_transactions));
                    adhwqgfjVarVmkneqpo.ameqpsol.setImageResource(R.mipmap.icon_empty);
                    voiceRoomCoinsDetailsAdapter.rkepsjbu(adhwqgfjVarVmkneqpo.cmnpsoju);
                }
                voiceRoomTransactionDetailsCoinsFragment.cmdkheqj = Integer.valueOf(((com.chad.library.adapter.base.vmkneqpo) voiceRoomCoinsDetailsAdapter).neqsfblt.size());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vrahqpbl().adhwqgfj.vrmdykex();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rykhwqjx rykhwqjxVarVrahqpbl = vrahqpbl();
        Context context = getContext();
        rykhwqjxVarVrahqpbl.cmnpsoju.setColorFilter(context != null ? com.example.common.utils.rayksgxt.vmkneqpo(R.color.theme_color, context) : Color.parseColor("#06FFC0"));
        final int i = 0;
        vrahqpbl().ameqpsol.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.fragment.rachnptu
            public final /* synthetic */ VoiceRoomTransactionDetailsCoinsFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws NullPointerException {
                switch (i) {
                    case 0:
                        final VoiceRoomTransactionDetailsCoinsFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        LayoutInflater layoutInflater = this$0.getLayoutInflater();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(layoutInflater, "layoutInflater");
                        ConstraintLayout constraintLayout = this$0.vrahqpbl().ameqpsol;
                        VoiceRoomTransactionDetailsCoinsViewModel voiceRoomTransactionDetailsCoinsViewModelIrmysgfb = this$0.irmysgfb();
                        final irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$initListener$1$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                this$0.vrahqpbl().cmnpsoju.setImageResource(R.mipmap.voiceroom_icon_theme_arrow_down);
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        List listAdhwqgfj = kotlin.collections.rachnptu.adhwqgfj(new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_all), "ALL"), new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_top_uo), "TOP_UP"), new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_gift), "GIFT"), new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_game), "GAME"));
                        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_popu_transaction_details_filter, constraintLayout, false);
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_transaction_filter, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt == null) {
                            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_transaction_filter)));
                        }
                        PopupWindow popupWindow = new PopupWindow(constraintLayoutInflate, -2, -2, true);
                        popupWindow.setOutsideTouchable(true);
                        popupWindow.setFocusable(true);
                        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.voiceroom.ui.dialog.icdkqoxt
                            public final void onDismiss() {
                                irckwqgf.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                                if (vmkneqpoVar2 != null) {
                                    vmkneqpoVar2.invoke();
                                }
                            }
                        });
                        BaseBindingAdapter<rmkwqpsb, vranwfxu> baseBindingAdapter = new BaseBindingAdapter<rmkwqpsb, vranwfxu>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransactionDetailsFilterPopupWindow$TransactionFilterAdapter
                            public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i2, LayoutInflater layoutInflater2) throws NullPointerException {
                                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater2, "layoutInflater");
                                ConstraintLayout constraintLayoutInflate2 = layoutInflater2.inflate(R.layout.voiceroom_transaction_filter_item, viewGroup, false);
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_transaction_filter, constraintLayoutInflate2);
                                if (textViewIcdkqoxt != null) {
                                    return new vranwfxu(constraintLayoutInflate2, textViewIcdkqoxt);
                                }
                                throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate2.getResources().getResourceName(R.id.tv_transaction_filter)));
                            }

                            public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
                                ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
                                rmkwqpsb rmkwqpsbVar = (rmkwqpsb) obj;
                                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
                                ((vranwfxu) helper.ivramyku).cmnpsoju.setText(rmkwqpsbVar != null ? rmkwqpsbVar.cmnpsoju() : null);
                            }
                        };
                        recyclerViewIcdkqoxt.setLayoutManager(new LinearLayoutManager(constraintLayout.getContext()));
                        recyclerViewIcdkqoxt.setAdapter(baseBindingAdapter);
                        baseBindingAdapter.vmnepjlt(listAdhwqgfj);
                        ((com.chad.library.adapter.base.vmkneqpo) baseBindingAdapter).irdyhqob = new idynwqps(voiceRoomTransactionDetailsCoinsViewModelIrmysgfb, 3, listAdhwqgfj, popupWindow);
                        acmdqlxu.irdyhqob.vmkneqpo(popupWindow, constraintLayout, 0, com.example.common.utils.ikhwpfjl.vmkneqpo(4.0f), 80);
                        this$0.vrahqpbl().cmnpsoju.setImageResource(R.mipmap.voiceroom_icon_theme_arrow_up);
                        return;
                    default:
                        VoiceRoomTransactionDetailsCoinsFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt().ivramyku.ihpsofjb(this$1.irmysgfb().ivramyku.rayksgxt());
                        this$1.ircdkpjt().adhwqgfj.ihpsofjb(this$1.irmysgfb().adhwqgfj.rayksgxt());
                        this$1.ircdkpjt().ikhwpfjl.ihpsofjb(this$1.irmysgfb().ikhwpfjl.rayksgxt());
                        VoiceRoomChooseTimeDialog.rmdnweqx.getClass();
                        VoiceRoomChooseTimeDialog voiceRoomChooseTimeDialogVmkneqpo = VoiceRoomChooseTimeDialog.vmkneqpo.vmkneqpo(this$1.rmdnweqx);
                        FragmentManager childFragmentManager = this$1.getChildFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                        voiceRoomChooseTimeDialogVmkneqpo.show(childFragmentManager, VoiceRoomChooseTimeDialog.class.getName());
                        return;
                }
            }
        });
        vrahqpbl().rayksgxt.setOnCheckedChangeListener(new com.voiceroom.ui.fragment.vmkneqpo(this, 2));
        final int i2 = 1;
        vrahqpbl().cmdkheqj.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.fragment.rachnptu
            public final /* synthetic */ VoiceRoomTransactionDetailsCoinsFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws NullPointerException {
                switch (i2) {
                    case 0:
                        final VoiceRoomTransactionDetailsCoinsFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        LayoutInflater layoutInflater = this$0.getLayoutInflater();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(layoutInflater, "layoutInflater");
                        ConstraintLayout constraintLayout = this$0.vrahqpbl().ameqpsol;
                        VoiceRoomTransactionDetailsCoinsViewModel voiceRoomTransactionDetailsCoinsViewModelIrmysgfb = this$0.irmysgfb();
                        final irckwqgf.vmkneqpo vmkneqpoVar = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTransactionDetailsCoinsFragment$initListener$1$1
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                this$0.vrahqpbl().cmnpsoju.setImageResource(R.mipmap.voiceroom_icon_theme_arrow_down);
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                        List listAdhwqgfj = kotlin.collections.rachnptu.adhwqgfj(new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_all), "ALL"), new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_top_uo), "TOP_UP"), new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_gift), "GIFT"), new rmkwqpsb(StringExtKt.rayksgxt(R.string.text_treansaction_game), "GAME"));
                        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_popu_transaction_details_filter, constraintLayout, false);
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_transaction_filter, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt == null) {
                            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.rv_transaction_filter)));
                        }
                        PopupWindow popupWindow = new PopupWindow(constraintLayoutInflate, -2, -2, true);
                        popupWindow.setOutsideTouchable(true);
                        popupWindow.setFocusable(true);
                        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.voiceroom.ui.dialog.icdkqoxt
                            public final void onDismiss() {
                                irckwqgf.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                                if (vmkneqpoVar2 != null) {
                                    vmkneqpoVar2.invoke();
                                }
                            }
                        });
                        BaseBindingAdapter<rmkwqpsb, vranwfxu> baseBindingAdapter = new BaseBindingAdapter<rmkwqpsb, vranwfxu>() { // from class: com.voiceroom.ui.dialog.VoiceRoomTransactionDetailsFilterPopupWindow$TransactionFilterAdapter
                            public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i3, LayoutInflater layoutInflater2) throws NullPointerException {
                                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater2, "layoutInflater");
                                ConstraintLayout constraintLayoutInflate2 = layoutInflater2.inflate(R.layout.voiceroom_transaction_filter_item, viewGroup, false);
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_transaction_filter, constraintLayoutInflate2);
                                if (textViewIcdkqoxt != null) {
                                    return new vranwfxu(constraintLayoutInflate2, textViewIcdkqoxt);
                                }
                                throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate2.getResources().getResourceName(R.id.tv_transaction_filter)));
                            }

                            public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
                                ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
                                rmkwqpsb rmkwqpsbVar = (rmkwqpsb) obj;
                                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(helper, "helper");
                                ((vranwfxu) helper.ivramyku).cmnpsoju.setText(rmkwqpsbVar != null ? rmkwqpsbVar.cmnpsoju() : null);
                            }
                        };
                        recyclerViewIcdkqoxt.setLayoutManager(new LinearLayoutManager(constraintLayout.getContext()));
                        recyclerViewIcdkqoxt.setAdapter(baseBindingAdapter);
                        baseBindingAdapter.vmnepjlt(listAdhwqgfj);
                        ((com.chad.library.adapter.base.vmkneqpo) baseBindingAdapter).irdyhqob = new idynwqps(voiceRoomTransactionDetailsCoinsViewModelIrmysgfb, 3, listAdhwqgfj, popupWindow);
                        acmdqlxu.irdyhqob.vmkneqpo(popupWindow, constraintLayout, 0, com.example.common.utils.ikhwpfjl.vmkneqpo(4.0f), 80);
                        this$0.vrahqpbl().cmnpsoju.setImageResource(R.mipmap.voiceroom_icon_theme_arrow_up);
                        return;
                    default:
                        VoiceRoomTransactionDetailsCoinsFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt().ivramyku.ihpsofjb(this$1.irmysgfb().ivramyku.rayksgxt());
                        this$1.ircdkpjt().adhwqgfj.ihpsofjb(this$1.irmysgfb().adhwqgfj.rayksgxt());
                        this$1.ircdkpjt().ikhwpfjl.ihpsofjb(this$1.irmysgfb().ikhwpfjl.rayksgxt());
                        VoiceRoomChooseTimeDialog.rmdnweqx.getClass();
                        VoiceRoomChooseTimeDialog voiceRoomChooseTimeDialogVmkneqpo = VoiceRoomChooseTimeDialog.vmkneqpo.vmkneqpo(this$1.rmdnweqx);
                        FragmentManager childFragmentManager = this$1.getChildFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                        voiceRoomChooseTimeDialogVmkneqpo.show(childFragmentManager, VoiceRoomChooseTimeDialog.class.getName());
                        return;
                }
            }
        });
        vrahqpbl().adhwqgfj.idwesgbx = new ircmdwst(this);
        this.irdyhqob.iramdesf(new ircmdwst(this), vrahqpbl().ivramyku);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(this.rmdnweqx));
        irmysgfb().ivramyku.ihpsofjb(Integer.valueOf(calendar.get(1)));
        irmysgfb().adhwqgfj.ihpsofjb(Integer.valueOf(calendar.get(2) + 1));
        irmysgfb().ikhwpfjl.ihpsofjb(Integer.valueOf(calendar.get(5)));
        vrahqpbl().cmdkheqj.setText(irmysgfb().ivramyku.rayksgxt() + "-" + irmysgfb().adhwqgfj.rayksgxt() + "-" + irmysgfb().ikhwpfjl.rayksgxt());
        vrahqpbl().ivramyku.setLayoutManager(new LinearLayoutManager(getContext()));
        vrahqpbl().ivramyku.setAdapter(this.irdyhqob);
        irmysgfb().cmdkheqj.ihpsofjb(VoiceRoomBaseEnum.DetailsFilterTypeEnum.ivramyku);
        rykhwqjx rykhwqjxVarVrahqpbl = vrahqpbl();
        com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        rykhwqjxVarVrahqpbl.ivramyku.addItemDecoration(new rdynqpgu.ikhwpfjl(com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 10.0f), false, 2, (kotlin.jvm.internal.rmykpgbt) null));
    }
}