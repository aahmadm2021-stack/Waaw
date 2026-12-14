package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.showroom.ui.adapter.showroominfo.SRFactory;
import com.showroom.ui.viewmodel.SRRoomInfoViewModel;
import dykhpgtu.rkepsjbu;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Self / Owner Perspective
 * Detected Roles: Self / Owner View
 * Self / Owner View Signals: isOwner
 */

public final class SRRoomInfoDialog extends BaseDialogFragment<rkepsjbu> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRRoomInfoViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt ivramyku = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<com.showroom.ui.adapter.showroominfo.ivramyku>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog$mAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final com.showroom.ui.adapter.showroominfo.ivramyku invoke() {
            return new com.showroom.ui.adapter.showroominfo.ivramyku();
        }
    });
    public final kotlin.rayksgxt adhwqgfj = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<adhwqgfj>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog$showRoomSpanSizeLookup$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final adhwqgfj invoke() {
            return new adhwqgfj(this.rayksgxt);
        }
    });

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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public final void bindData() {
        final RecyclerView recyclerView = ((rkepsjbu) ((BaseDialogFragment) this).mBinding).ivramyku;
        SRRoomInfoDialog$bindData$1$1 sRRoomInfoDialog$bindData$1$1 = new SRRoomInfoDialog$bindData$1$1(requireContext(), 4);
        sRRoomInfoDialog$bindData$1$1.setSpanSizeLookup((adhwqgfj) this.adhwqgfj.getValue());
        recyclerView.setLayoutManager(sRRoomInfoDialog$bindData$1$1);
        kotlin.rayksgxt rayksgxtVar = this.ivramyku;
        recyclerView.setAdapter((com.showroom.ui.adapter.showroominfo.ivramyku) rayksgxtVar.getValue());
        recyclerView.setHasFixedSize(false);
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new GridLayoutManager(context) { // from class: com.showroom.ui.dialog.SRRoomInfoDialog$fixGridLayoutSpacing$1
            public final boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
                cdhnwfbx.adhwqgfj(lp, "lp");
                int width = recyclerView.getWidth() / 4;
                if (width < 1) {
                    width = 1;
                }
                ((ViewGroup.MarginLayoutParams) lp).width = width;
                return true;
            }
        });
        recyclerView.addItemDecoration(new ivramyku());
        recyclerView.post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(recyclerView, 12));
        iadhwegf().cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<List<? extends SRFactory.SRRoomItemBean>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog.bindData.2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends SRFactory.SRRoomItemBean> list) {
                List<? extends SRFactory.SRRoomItemBean> it = list;
                boolean z = it != null && it.size() > 0;
                SRRoomInfoDialog sRRoomInfoDialog = SRRoomInfoDialog.this;
                hnqsgjbt.adhwqgfj(((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ivramyku, z);
                hnqsgjbt.adhwqgfj(((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).adhwqgfj, z);
                if (z) {
                    com.showroom.ui.adapter.showroominfo.ivramyku ivramykuVar = (com.showroom.ui.adapter.showroominfo.ivramyku) sRRoomInfoDialog.ivramyku.getValue();
                    cdhnwfbx.ivramyku(it, "it");
                    ivramykuVar.getClass();
                    ivramykuVar.rayksgxt = it;
                    ivramykuVar.notifyDataSetChanged();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                String name;
                String id;
                CharSequence announcement;
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRCommonRoomInfoBean;
                SRRoomInfoDialog sRRoomInfoDialog = SRRoomInfoDialog.this;
                ImageView imageView = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).rayksgxt;
                cdhnwfbx.ivramyku(imageView, "mBinding.ivVoiceRoomReport");
                boolean z = false;
                if (sRCommonRoomInfoBean2 != null && sRCommonRoomInfoBean2.icdkqoxt()) {
                    z = true;
                }
                hnqsgjbt.adhwqgfj(imageView, !z);
                MarqueeTextView marqueeTextView = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).irdyhqob;
                CharSequence charSequence = "";
                if (sRCommonRoomInfoBean2 == null || (name = sRCommonRoomInfoBean2.getName()) == null) {
                    name = "";
                }
                marqueeTextView.setText(mdhnqpfx.ivramyku.rayksgxt(name));
                TextView textView = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).vrmdykex;
                String strRayksgxt = StringExtKt.rayksgxt(R.string.text_id_format);
                if (sRCommonRoomInfoBean2 == null || (id = sRCommonRoomInfoBean2.getId()) == null) {
                    id = "";
                }
                textView.setText(String.format(strRayksgxt, Arrays.copyOf(new Object[]{id}, 1)));
                TextView textView2 = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).cmdkheqj;
                if (sRCommonRoomInfoBean2 != null && (announcement = sRCommonRoomInfoBean2.getAnnouncement()) != null) {
                    charSequence = announcement;
                }
                textView2.setText(charSequence);
                RoundImageView roundImageView = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ameqpsol;
                cdhnwfbx.ivramyku(roundImageView, "mBinding.ivRoomInfoCover");
                myweqsfj.rmdnweqx(roundImageView, StringExtKt.vrmdykex(sRCommonRoomInfoBean2 != null ? sRCommonRoomInfoBean2.cmnpsoju() : null));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog.bindData.4
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x007c  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                SRRoomInfoDialog sRRoomInfoDialog = SRRoomInfoDialog.this;
                if (str2 == null) {
                    ImageView imageView = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl;
                    cdhnwfbx.ivramyku(imageView, "mBinding.tvVoiceRoomInfoFollow");
                    hnqsgjbt.adhwqgfj(imageView, false);
                } else {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -1540670924) {
                        if (iHashCode != -21711849) {
                            if (iHashCode == 2079338417 && str2.equals("FOLLOW")) {
                                ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl.setSelected(true);
                                ImageView imageView2 = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl;
                                cdhnwfbx.ivramyku(imageView2, "mBinding.tvVoiceRoomInfoFollow");
                                hnqsgjbt.adhwqgfj(imageView2, true);
                            } else {
                                ImageView imageView3 = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl;
                                cdhnwfbx.ivramyku(imageView3, "mBinding.tvVoiceRoomInfoFollow");
                                hnqsgjbt.adhwqgfj(imageView3, false);
                            }
                        } else if (str2.equals("UN_FOLLOW")) {
                            ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl.setSelected(false);
                            ImageView imageView4 = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl;
                            cdhnwfbx.ivramyku(imageView4, "mBinding.tvVoiceRoomInfoFollow");
                            hnqsgjbt.adhwqgfj(imageView4, true);
                        } else {
                            ImageView imageView5 = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl;
                            cdhnwfbx.ivramyku(imageView5, "mBinding.tvVoiceRoomInfoFollow");
                            hnqsgjbt.adhwqgfj(imageView5, false);
                        }
                    } else if (str2.equals("FOLLOW_ING")) {
                        ImageView imageView6 = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl;
                        cdhnwfbx.ivramyku(imageView6, "mBinding.tvVoiceRoomInfoFollow");
                        hnqsgjbt.adhwqgfj(imageView6, true);
                    } else {
                        ImageView imageView7 = ((rkepsjbu) ((BaseDialogFragment) sRRoomInfoDialog).mBinding).ikhwpfjl;
                        cdhnwfbx.ivramyku(imageView7, "mBinding.tvVoiceRoomInfoFollow");
                        hnqsgjbt.adhwqgfj(imageView7, false);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((com.showroom.ui.adapter.showroominfo.ivramyku) rayksgxtVar.getValue()).ivramyku = new rmykpgbt<SRFactory.SRRoomItemBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRRoomInfoDialog.bindData.5

            public /* synthetic */ class vmkneqpo {
                public static final /* synthetic */ int[] vmkneqpo;

                static {
                    int[] iArr = new int[SRFactory.SRRoomEnum.values().length];
                    try {
                        iArr[13] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    vmkneqpo = iArr;
                }
            }

            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRFactory.SRRoomItemBean sRRoomItemBean) {
                String id;
                SRFactory.SRRoomItemBean sRRoomItemBean2 = sRRoomItemBean;
                if (sRRoomItemBean2 != null) {
                    SRFactory.SRRoomEnum sRRoomEnumIvramyku = sRRoomItemBean2.ivramyku();
                    int i = sRRoomEnumIvramyku == null ? -1 : vmkneqpo.vmkneqpo[sRRoomEnumIvramyku.ordinal()];
                    SRRoomInfoDialog sRRoomInfoDialog = SRRoomInfoDialog.this;
                    if (i == 1) {
                        SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl = sRRoomInfoDialog.iadhwegf().ikhwpfjl();
                        if (sRCommonRoomInfoBeanIkhwpfjl == null || (id = sRCommonRoomInfoBeanIkhwpfjl.getId()) == null) {
                            id = "";
                        }
                        SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl2 = sRRoomInfoDialog.iadhwegf().ikhwpfjl();
                        boolean zIcdkqoxt = sRCommonRoomInfoBeanIkhwpfjl2 != null ? sRCommonRoomInfoBeanIkhwpfjl2.icdkqoxt() : false;
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/setting").withString("roomId", id).withBoolean("isOwner", zIcdkqoxt).withString("selectType", (String) null).navigation();
                    }
                    sRRoomInfoDialog.dismissAllowingStateLoss();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        final int i = 0;
        ((rkepsjbu) ((BaseDialogFragment) this).mBinding).rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.rayksgxt
            public final /* synthetic */ SRRoomInfoDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                switch (i) {
                    case 0:
                        SRRoomInfoDialog sRRoomInfoDialog = this.ivramyku;
                        SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl = sRRoomInfoDialog.iadhwegf().ikhwpfjl();
                        if (sRCommonRoomInfoBeanIkhwpfjl != null && (id = sRCommonRoomInfoBeanIkhwpfjl.getId()) != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(R.string.text_room_report_1);
                            arrayList.add(R.string.text_room_report_2);
                            arrayList.add(R.string.text_room_report_3);
                            arrayList.add(R.string.text_room_report_4);
                            FragmentManager parentFragmentManager = sRRoomInfoDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", id).withString("isRoom", "YES").navigation();
                            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                            sRRoomInfoDialog.dismissAllowingStateLoss();
                            break;
                        }
                        break;
                    default:
                        this.ivramyku.iadhwegf().vrmdykex();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((rkepsjbu) ((BaseDialogFragment) this).mBinding).ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.showroom.ui.dialog.rayksgxt
            public final /* synthetic */ SRRoomInfoDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                String id;
                switch (i2) {
                    case 0:
                        SRRoomInfoDialog sRRoomInfoDialog = this.ivramyku;
                        SRCommonRoomInfoBean sRCommonRoomInfoBeanIkhwpfjl = sRRoomInfoDialog.iadhwegf().ikhwpfjl();
                        if (sRCommonRoomInfoBeanIkhwpfjl != null && (id = sRCommonRoomInfoBeanIkhwpfjl.getId()) != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(R.string.text_room_report_1);
                            arrayList.add(R.string.text_room_report_2);
                            arrayList.add(R.string.text_room_report_3);
                            arrayList.add(R.string.text_room_report_4);
                            FragmentManager parentFragmentManager = sRRoomInfoDialog.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/report").withIntegerArrayList("list", arrayList).withString("reportId", id).withString("isRoom", "YES").navigation();
                            cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(parentFragmentManager, (String) null);
                            sRRoomInfoDialog.dismissAllowingStateLoss();
                            break;
                        }
                        break;
                    default:
                        this.ivramyku.iadhwegf().vrmdykex();
                        break;
                }
            }
        });
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_room_info, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.bvVoiceRoomGift;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvVoiceRoomGift, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.ivRoomInfoCover;
                RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivRoomInfoCover, constraintLayoutInflate);
                if (roundImageViewIcdkqoxt != null) {
                    i = R.id.ivVoiceRoomReport;
                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivVoiceRoomReport, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.rvVoiceRoomOthersList;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvVoiceRoomOthersList, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.tvQuickMemu;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvQuickMemu, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tvVoiceRoomInfoFollow;
                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomInfoFollow, constraintLayoutInflate);
                                if (imageViewIcdkqoxt2 != null) {
                                    i = R.id.tvVoiceRoomInfoId;
                                    TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomInfoId, constraintLayoutInflate);
                                    if (textViewIcdkqoxt2 != null) {
                                        i = R.id.tvVoiceRoomInfoNike;
                                        MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomInfoNike, constraintLayoutInflate);
                                        if (marqueeTextViewIcdkqoxt != null) {
                                            i = R.id.tvVoiceRoomInfoNotice;
                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomInfoNotice, constraintLayoutInflate);
                                            if (textViewIcdkqoxt3 != null) {
                                                i = R.id.tvVoiceRoomInfoNoticeTip;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvVoiceRoomInfoNoticeTip, constraintLayoutInflate) != null) {
                                                    return new rkepsjbu(constraintLayoutInflate, viewIcdkqoxt, roundImageViewIcdkqoxt, imageViewIcdkqoxt, recyclerViewIcdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt2, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt, textViewIcdkqoxt3);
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

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final SRRoomInfoViewModel iadhwegf() {
        return (SRRoomInfoViewModel) this.rayksgxt.getValue();
    }

    public final void mdkepoxu(FragmentManager fragmentManager) {
        super.show(fragmentManager, "SRRoomInfoDialog");
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}