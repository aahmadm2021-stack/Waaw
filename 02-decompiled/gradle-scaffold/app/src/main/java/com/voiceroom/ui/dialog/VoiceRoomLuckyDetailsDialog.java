package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.icmdnblx;
import androidx.core.view.vmnepjlt;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.widget.GradientMarqueeTextView;
import com.example.common.widget.GradientShadowTextView;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.LuckyRewardDetailResponse;
import com.voiceroom.bean.LuckyRewardPeriod;
import com.voiceroom.ui.adapter.LuckyRewardAdapter;
import com.voiceroom.ui.viewmodel.LuckyDetailsViewModel;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.dnwesjlx;
import rykwsojt.raynpgjl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomLuckyDetailsDialog extends BaseDialogFragment<raynpgjl> {
    public final LuckyRewardAdapter ivramyku;
    public final ViewModelLazy rayksgxt;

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

    public VoiceRoomLuckyDetailsDialog() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.dialog.VoiceRoomLuckyDetailsDialog$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(LuckyDetailsViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.VoiceRoomLuckyDetailsDialog$special$$inlined$viewModels$default$2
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
        this.ivramyku = new LuckyRewardAdapter();
    }

    public static final void iadhwegf(VoiceRoomLuckyDetailsDialog voiceRoomLuckyDetailsDialog, String str) {
        BigDecimal bigDecimalIvramyku;
        int i;
        Triple triple;
        String string;
        if (str == null || (string = kotlin.text.rcmdsgjl.mdeqsofl(kotlin.text.rachnptu.cdhnwfbx(str, ",", "")).toString()) == null || (bigDecimalIvramyku = kotlin.text.vryhnwqf.ivramyku(string)) == null) {
            bigDecimalIvramyku = BigDecimal.ZERO;
        }
        if (bigDecimalIvramyku.compareTo(new BigDecimal("2500000")) < 0) {
            i = 0;
        } else {
            i = bigDecimalIvramyku.compareTo(new BigDecimal("25000000")) < 0 ? 1 : 2;
        }
        if (i != 0) {
            triple = i != 1 ? new Triple(R.mipmap.bg_summary_background_3, R.mipmap.bg_dialog_lucky_details_3, kotlin.collections.rachnptu.adhwqgfj("#602600", "#BA6039")) : new Triple(R.mipmap.bg_summary_background_2, R.mipmap.bg_dialog_lucky_details_2, kotlin.collections.rachnptu.adhwqgfj("#002776", "#397EBA"));
        } else {
            triple = new Triple(R.mipmap.bg_summary_background_1, R.mipmap.bg_dialog_lucky_details_1, kotlin.collections.rachnptu.adhwqgfj("#762D00", "#A16D45"));
        }
        int iIntValue = ((Number) triple.rayksgxt).intValue();
        int iIntValue2 = ((Number) triple.ivramyku).intValue();
        List list = (List) triple.adhwqgfj;
        ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).adhwqgfj.setImageResource(iIntValue);
        ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).rayksgxt.setImageResource(iIntValue2);
        String str2 = (String) kotlin.collections.rachnptu.adhwqgfj("#B2050F03", "#B2020514", "#B2140404").get(i);
        String str3 = (String) kotlin.collections.rachnptu.adhwqgfj("#CC26180F", "#CC102251", "#CC512910").get(i);
        GradientDrawable gradientDrawableMutate = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).cmnpsoju.getBackground().mutate();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(gradientDrawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        gradientDrawableMutate.setColor(Color.parseColor(str2));
        GradientDrawable gradientDrawableMutate2 = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).ameqpsol.getBackground().mutate();
        kotlin.jvm.internal.cdhnwfbx.rayksgxt(gradientDrawableMutate2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        gradientDrawableMutate2.setColor(Color.parseColor(str3));
        ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).ircmdwst.setGradientColor(list);
        ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).ircmdwst.setShowGradient(true);
        ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).ircmdwst.invalidate();
    }

    public final void bindData() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        final int i = 0;
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cdhnwfbx
            public final /* synthetic */ VoiceRoomLuckyDetailsDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws RuntimeException {
                switch (i) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    case 1:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.TODAY);
                        break;
                    case 2:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_WEEK);
                        break;
                    default:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_MONTH);
                        break;
                }
            }
        });
        float dimension = getResources().getDimension(R.dimen.sw_1dp);
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).myweqsfj.setShadowLayer(dimension, 0.0f, dimension, Color.parseColor("#80602600"));
        int[] iArr = {Color.parseColor("#FFEFA6"), Color.parseColor("#FCCD5D"), Color.parseColor("#FEFEEA"), Color.parseColor("#FFEC9C"), Color.parseColor("#FFD667")};
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).ihpsofjb.vmkneqpo(iArr, dimension, Color.parseColor("#CC6F3409"));
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).vryhnwqf.vmkneqpo(iArr, dimension, Color.parseColor("#CC6F3409"));
        RecyclerView recyclerView = ((raynpgjl) ((BaseDialogFragment) this).mBinding).irdyhqob;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(this.ivramyku);
        final int i2 = 2;
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).vrmdykex.setOnScrollChangeListener(new com.voiceroom.ui.dialog.vmkneqpo(this, i2));
        final int i3 = 1;
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).rcmdsgjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cdhnwfbx
            public final /* synthetic */ VoiceRoomLuckyDetailsDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws RuntimeException {
                switch (i3) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    case 1:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.TODAY);
                        break;
                    case 2:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_WEEK);
                        break;
                    default:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_MONTH);
                        break;
                }
            }
        });
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).rachnptu.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cdhnwfbx
            public final /* synthetic */ VoiceRoomLuckyDetailsDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws RuntimeException {
                switch (i2) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    case 1:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.TODAY);
                        break;
                    case 2:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_WEEK);
                        break;
                    default:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_MONTH);
                        break;
                }
            }
        });
        final int i4 = 3;
        ((raynpgjl) ((BaseDialogFragment) this).mBinding).cdhnwfbx.setOnClickListener(new View.OnClickListener(this) { // from class: com.voiceroom.ui.dialog.cdhnwfbx
            public final /* synthetic */ VoiceRoomLuckyDetailsDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) throws RuntimeException {
                switch (i4) {
                    case 0:
                        this.ivramyku.dismissAllowingStateLoss();
                        break;
                    case 1:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.TODAY);
                        break;
                    case 2:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_WEEK);
                        break;
                    default:
                        this.ivramyku.mdkepoxu().adhwqgfj(LuckyRewardPeriod.THIS_MONTH);
                        break;
                }
            }
        });
        final ConstraintLayout constraintLayout = ((raynpgjl) ((BaseDialogFragment) this).mBinding).ikhwpfjl;
        final int paddingLeft = constraintLayout.getPaddingLeft();
        final int paddingRight = constraintLayout.getPaddingRight();
        final int paddingBottom = constraintLayout.getPaddingBottom();
        FrameLayout frameLayout = ((raynpgjl) ((BaseDialogFragment) this).mBinding).vmkneqpo;
        androidx.core.view.icdkqoxt icdkqoxtVar = new androidx.core.view.icdkqoxt() { // from class: com.voiceroom.ui.dialog.rachnptu
            public final icmdnblx onApplyWindowInsets(View view, icmdnblx icmdnblxVar) {
                ConstraintLayout constraintLayout2 = constraintLayout;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "<anonymous parameter 0>");
                vacysoft.rayksgxt rayksgxtVarIkhwpfjl = icmdnblxVar.vmkneqpo.ikhwpfjl(135);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(rayksgxtVarIkhwpfjl, "insets.getInsets(WindowI…pat.Type.displayCutout())");
                constraintLayout2.setPadding(paddingLeft + rayksgxtVarIkhwpfjl.vmkneqpo, constraintLayout2.getPaddingTop(), paddingRight + rayksgxtVarIkhwpfjl.ameqpsol, paddingBottom + rayksgxtVarIkhwpfjl.rayksgxt);
                return icmdnblxVar;
            }
        };
        WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
        vmnepjlt.vrmdykex.icdkqoxt(frameLayout, icdkqoxtVar);
    }

    public final float getDimAmount() {
        return 0.4f;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_lucky_details, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, frameLayoutInflate) != null) {
            i = R.id.clLucky;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clLucky, frameLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                i = R.id.cl_tip;
                ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_tip, frameLayoutInflate);
                if (constraintLayoutIcdkqoxt2 != null) {
                    i = R.id.flTopInfo;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flTopInfo, frameLayoutInflate) != null) {
                        i = R.id.flTotalRewards;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flTotalRewards, frameLayoutInflate) != null) {
                            i = R.id.guide_stat_divider_one;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.guide_stat_divider_one, frameLayoutInflate) != null) {
                                i = R.id.guide_stat_divider_two;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.guide_stat_divider_two, frameLayoutInflate) != null) {
                                    i = R.id.iv_background;
                                    RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_background, frameLayoutInflate);
                                    if (roundImageViewIcdkqoxt != null) {
                                        i = R.id.iv_close;
                                        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_close, frameLayoutInflate);
                                        if (imageViewIcdkqoxt != null) {
                                            i = R.id.iv_coin_rebates_coin;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_coin_rebates_coin, frameLayoutInflate) != null) {
                                                i = R.id.iv_high_wins_coin;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_high_wins_coin, frameLayoutInflate) != null) {
                                                    i = R.id.iv_lucky_days_icon;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_lucky_days_icon, frameLayoutInflate) != null) {
                                                        i = R.id.iv_rewards_background;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_rewards_background, frameLayoutInflate) != null) {
                                                            i = R.id.iv_summary_background;
                                                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_summary_background, frameLayoutInflate);
                                                            if (imageViewIcdkqoxt2 != null) {
                                                                i = R.id.iv_tip_background;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_tip_background, frameLayoutInflate) != null) {
                                                                    i = R.id.iv_tip_icon;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_tip_icon, frameLayoutInflate) != null) {
                                                                        i = R.id.iv_total_rebates_coin;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_total_rebates_coin, frameLayoutInflate) != null) {
                                                                            i = R.id.iv_total_rewards_background;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_total_rewards_background, frameLayoutInflate) != null) {
                                                                                i = R.id.iv_total_rewards_coin;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_total_rewards_coin, frameLayoutInflate) != null) {
                                                                                    i = R.id.ll_content;
                                                                                    ConstraintLayout constraintLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_content, frameLayoutInflate);
                                                                                    if (constraintLayoutIcdkqoxt3 != null) {
                                                                                        i = R.id.llTab;
                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llTab, frameLayoutInflate) != null) {
                                                                                            i = R.id.nsLuckyDetail;
                                                                                            NestedScrollView nestedScrollViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.nsLuckyDetail, frameLayoutInflate);
                                                                                            if (nestedScrollViewIcdkqoxt != null) {
                                                                                                i = R.id.rv_rewards;
                                                                                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_rewards, frameLayoutInflate);
                                                                                                if (recyclerViewIcdkqoxt != null) {
                                                                                                    i = R.id.tv_all_rewards;
                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_all_rewards, frameLayoutInflate) != null) {
                                                                                                        i = R.id.tv_coin_rebates;
                                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_coin_rebates, frameLayoutInflate);
                                                                                                        if (marqueeTextViewIcdkqoxt != null) {
                                                                                                            i = R.id.tv_coin_rebates_label;
                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_coin_rebates_label, frameLayoutInflate) != null) {
                                                                                                                i = R.id.tv_high_multiplier_wins;
                                                                                                                MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_high_multiplier_wins, frameLayoutInflate);
                                                                                                                if (marqueeTextViewIcdkqoxt2 != null) {
                                                                                                                    i = R.id.tv_high_wins_label;
                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_high_wins_label, frameLayoutInflate) != null) {
                                                                                                                        i = R.id.tv_lucky_days;
                                                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_days, frameLayoutInflate);
                                                                                                                        if (marqueeTextViewIcdkqoxt3 != null) {
                                                                                                                            i = R.id.tv_lucky_days_label;
                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_days_label, frameLayoutInflate) != null) {
                                                                                                                                i = R.id.tv_lucky_details_tip;
                                                                                                                                GradientShadowTextView gradientShadowTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_details_tip, frameLayoutInflate);
                                                                                                                                if (gradientShadowTextViewIcdkqoxt != null) {
                                                                                                                                    i = R.id.tv_rewards_empty;
                                                                                                                                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_rewards_empty, frameLayoutInflate);
                                                                                                                                    if (textViewIcdkqoxt != null) {
                                                                                                                                        i = R.id.tv_rewards_period;
                                                                                                                                        GradientShadowTextView gradientShadowTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_rewards_period, frameLayoutInflate);
                                                                                                                                        if (gradientShadowTextViewIcdkqoxt2 != null) {
                                                                                                                                            i = R.id.tv_this_month;
                                                                                                                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_this_month, frameLayoutInflate);
                                                                                                                                            if (textViewIcdkqoxt2 != null) {
                                                                                                                                                i = R.id.tv_this_week;
                                                                                                                                                TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_this_week, frameLayoutInflate);
                                                                                                                                                if (textViewIcdkqoxt3 != null) {
                                                                                                                                                    i = R.id.tvTips;
                                                                                                                                                    GradientMarqueeTextView gradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTips, frameLayoutInflate);
                                                                                                                                                    if (gradientMarqueeTextViewIcdkqoxt != null) {
                                                                                                                                                        i = R.id.tv_title;
                                                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, frameLayoutInflate) != null) {
                                                                                                                                                            i = R.id.tv_today;
                                                                                                                                                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_today, frameLayoutInflate);
                                                                                                                                                            if (textViewIcdkqoxt4 != null) {
                                                                                                                                                                i = R.id.tv_total_rebates;
                                                                                                                                                                MarqueeTextView marqueeTextViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_total_rebates, frameLayoutInflate);
                                                                                                                                                                if (marqueeTextViewIcdkqoxt4 != null) {
                                                                                                                                                                    i = R.id.tv_total_rewards;
                                                                                                                                                                    MarqueeTextView marqueeTextViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_total_rewards, frameLayoutInflate);
                                                                                                                                                                    if (marqueeTextViewIcdkqoxt5 != null) {
                                                                                                                                                                        return new raynpgjl(frameLayoutInflate, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, roundImageViewIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, constraintLayoutIcdkqoxt3, nestedScrollViewIcdkqoxt, recyclerViewIcdkqoxt, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3, gradientShadowTextViewIcdkqoxt, textViewIcdkqoxt, gradientShadowTextViewIcdkqoxt2, textViewIcdkqoxt2, textViewIcdkqoxt3, gradientMarqueeTextViewIcdkqoxt, textViewIcdkqoxt4, marqueeTextViewIcdkqoxt4, marqueeTextViewIcdkqoxt5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(i)));
    }

    public final LuckyDetailsViewModel mdkepoxu() {
        return (LuckyDetailsViewModel) this.rayksgxt.getValue();
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, Math.min(getResources().getDimensionPixelSize(R.dimen.sw_510dp), (int) (window.getDecorView().getResources().getDisplayMetrics().heightPixels * 0.9f)));
        FrameLayout frameLayout = ((raynpgjl) ((BaseDialogFragment) this).mBinding).vmkneqpo;
        WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
        vmnepjlt.ikhwpfjl.ameqpsol(frameLayout);
    }

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        mdkepoxu().ivramyku.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<LuckyRewardDetailResponse, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomLuckyDetailsDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(LuckyRewardDetailResponse luckyRewardDetailResponse) {
                BigInteger bigIntegerAdhwqgfj;
                String monthReward;
                String string;
                LuckyRewardDetailResponse luckyRewardDetailResponse2 = luckyRewardDetailResponse;
                LuckyRewardDetailResponse.Summary summary = luckyRewardDetailResponse2.getSummary();
                if (summary == null || (monthReward = summary.getMonthReward()) == null || (string = kotlin.text.rcmdsgjl.mdeqsofl(kotlin.text.rachnptu.cdhnwfbx(monthReward, ",", "")).toString()) == null || (bigIntegerAdhwqgfj = kotlin.text.vryhnwqf.adhwqgfj(string)) == null) {
                    bigIntegerAdhwqgfj = BigInteger.ZERO;
                }
                VoiceRoomLuckyDetailsDialog voiceRoomLuckyDetailsDialog = VoiceRoomLuckyDetailsDialog.this;
                ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).myweqsfj.setText(NumberFormat.getIntegerInstance(Locale.US).format(bigIntegerAdhwqgfj));
                LuckyRewardDetailResponse.Summary summary2 = luckyRewardDetailResponse2.getSummary();
                VoiceRoomLuckyDetailsDialog.iadhwegf(voiceRoomLuckyDetailsDialog, summary2 != null ? summary2.getMonthReward() : null);
                MarqueeTextView marqueeTextView = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).rmdnweqx;
                LuckyRewardDetailResponse.Summary summary3 = luckyRewardDetailResponse2.getSummary();
                marqueeTextView.setText(summary3 != null ? summary3.getMaxSingleReward() : null);
                MarqueeTextView marqueeTextView2 = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).cmdkheqj;
                LuckyRewardDetailResponse.Summary summary4 = luckyRewardDetailResponse2.getSummary();
                marqueeTextView2.setText(summary4 != null ? summary4.getRewardCount() : null);
                MarqueeTextView marqueeTextView3 = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).rmykpgbt;
                LuckyRewardDetailResponse.Summary summary5 = luckyRewardDetailResponse2.getSummary();
                marqueeTextView3.setText(summary5 != null ? summary5.getLuckyDays() : null);
                ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).icdkqoxt.setText(luckyRewardDetailResponse2.getTotalRewards());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<dnwesjlx<LuckyRewardDetailResponse.Reward>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomLuckyDetailsDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<LuckyRewardDetailResponse.Reward> dnwesjlxVar) {
                dnwesjlx<LuckyRewardDetailResponse.Reward> dnwesjlxVar2 = dnwesjlxVar;
                VoiceRoomLuckyDetailsDialog voiceRoomLuckyDetailsDialog = VoiceRoomLuckyDetailsDialog.this;
                voiceRoomLuckyDetailsDialog.ivramyku.vmnepjlt(dnwesjlxVar2.vmkneqpo);
                RecyclerView recyclerView = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).irdyhqob;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(recyclerView, "mBinding.rvRewards");
                ArrayList arrayList = dnwesjlxVar2.vmkneqpo;
                recyclerView.setVisibility(!arrayList.isEmpty() ? 0 : 8);
                TextView textView = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).vrdkhpbx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.tvRewardsEmpty");
                textView.setVisibility(arrayList.isEmpty() ? 0 : 8);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<LuckyRewardPeriod, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.VoiceRoomLuckyDetailsDialog.setLiveDataObserve.3

            public /* synthetic */ class vmkneqpo {
                public static final /* synthetic */ int[] vmkneqpo;

                static {
                    int[] iArr = new int[LuckyRewardPeriod.values().length];
                    try {
                        iArr[0] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[1] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[2] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    vmkneqpo = iArr;
                }
            }

            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(LuckyRewardPeriod luckyRewardPeriod) {
                int i;
                LuckyRewardPeriod luckyRewardPeriod2 = luckyRewardPeriod;
                VoiceRoomLuckyDetailsDialog voiceRoomLuckyDetailsDialog = VoiceRoomLuckyDetailsDialog.this;
                ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).vrmdykex.scrollTo(0, 0);
                ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).rcmdsgjl.setSelected(luckyRewardPeriod2 == LuckyRewardPeriod.TODAY);
                ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).rachnptu.setSelected(luckyRewardPeriod2 == LuckyRewardPeriod.THIS_WEEK);
                ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).cdhnwfbx.setSelected(luckyRewardPeriod2 == LuckyRewardPeriod.THIS_MONTH);
                GradientShadowTextView gradientShadowTextView = ((raynpgjl) ((BaseDialogFragment) voiceRoomLuckyDetailsDialog).mBinding).vryhnwqf;
                int i2 = luckyRewardPeriod2 == null ? -1 : vmkneqpo.vmkneqpo[luckyRewardPeriod2.ordinal()];
                if (i2 == 1) {
                    i = R.string.voiceroom_lucky_details_rewards_today;
                } else if (i2 == 2) {
                    i = R.string.voiceroom_lucky_details_rewards_week;
                } else {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = R.string.voiceroom_lucky_details_rewards_month;
                }
                gradientShadowTextView.setText(i);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}