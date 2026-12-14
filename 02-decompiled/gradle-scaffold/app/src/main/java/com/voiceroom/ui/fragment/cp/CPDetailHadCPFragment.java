package com.voiceroom.ui.fragment.cp;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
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
import com.example.common.event.eventData.CpRelationChangeEvent;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.vap.VapAnimView;
import com.example.module_net.response.UserBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.dialog.cp.CPReleaseDialog;
import com.voiceroom.ui.dialog.cp.CpRecordDialog;
import com.voiceroom.ui.viewmodel.cp.CpDetailViewModel;
import com.voiceroom.widgets.cp_progress.VoiceRoomCpProgressBar;
import com.youth.banner.Banner;
import com.youth.banner.indicator.RectangleIndicator;
import imdkhjlx.vmkneqpo;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import java.util.List;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.ivmyhnfx;
import rykwsojt.vkegoflt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: VIP / CP / Paid Tier
 * Detected Roles: VIP / Noble / CP Couple / Paid Access
 * Domain Role Signals: voiceroom, CpRelationChangeEvent
 */

public final class CPDetailHadCPFragment extends BaseFragment<vkegoflt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(CpDetailViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_cp_detail_had_cp, (ViewGroup) null, false);
        int i = R.id.banner_level;
        Banner bannerIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.banner_level, constraintLayoutInflate);
        if (bannerIcdkqoxt != null) {
            i = R.id.bottom_line;
            if (cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                i = R.id.iv_avatar_bg;
                if (cdhnwfbx.icdkqoxt(R.id.iv_avatar_bg, constraintLayoutInflate) != null) {
                    i = R.id.iv_avatar_blue;
                    ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_avatar_blue, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.iv_avatar_red;
                        ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_avatar_red, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.iv_bottom_bg;
                            if (cdhnwfbx.icdkqoxt(R.id.iv_bottom_bg, constraintLayoutInflate) != null) {
                                i = R.id.iv_cp_detail_ranking;
                                ImageView imageViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.iv_cp_detail_ranking, constraintLayoutInflate);
                                if (imageViewIcdkqoxt3 != null) {
                                    i = R.id.iv_level_rect_bg;
                                    if (cdhnwfbx.icdkqoxt(R.id.iv_level_rect_bg, constraintLayoutInflate) != null) {
                                        i = R.id.iv_record;
                                        ImageView imageViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.iv_record, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt4 != null) {
                                            i = R.id.level_banner_indicator;
                                            RectangleIndicator rectangleIndicator = (RectangleIndicator) cdhnwfbx.icdkqoxt(R.id.level_banner_indicator, constraintLayoutInflate);
                                            if (rectangleIndicator != null) {
                                                i = R.id.nameBg;
                                                View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.nameBg, constraintLayoutInflate);
                                                if (viewIcdkqoxt != null) {
                                                    i = R.id.progress_bar_level;
                                                    VoiceRoomCpProgressBar voiceRoomCpProgressBarIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.progress_bar_level, constraintLayoutInflate);
                                                    if (voiceRoomCpProgressBarIcdkqoxt != null) {
                                                        i = R.id.sbv_had_cp;
                                                        if (cdhnwfbx.icdkqoxt(R.id.sbv_had_cp, constraintLayoutInflate) != null) {
                                                            i = R.id.svga_love_cp_level;
                                                            SVGAImageView2 sVGAImageView2Icdkqoxt = cdhnwfbx.icdkqoxt(R.id.svga_love_cp_level, constraintLayoutInflate);
                                                            if (sVGAImageView2Icdkqoxt != null) {
                                                                i = R.id.svga_top_bg;
                                                                if (cdhnwfbx.icdkqoxt(R.id.svga_top_bg, constraintLayoutInflate) != null) {
                                                                    i = R.id.tv_dissolve_cp;
                                                                    TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_dissolve_cp, constraintLayoutInflate);
                                                                    if (textViewIcdkqoxt != null) {
                                                                        i = R.id.tv_level_current;
                                                                        ImageView imageViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.tv_level_current, constraintLayoutInflate);
                                                                        if (imageViewIcdkqoxt5 != null) {
                                                                            i = R.id.tv_level_desc_content;
                                                                            if (cdhnwfbx.icdkqoxt(R.id.tv_level_desc_content, constraintLayoutInflate) != null) {
                                                                                i = R.id.tv_level_desc_title;
                                                                                if (cdhnwfbx.icdkqoxt(R.id.tv_level_desc_title, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_level_next;
                                                                                    MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_level_next, constraintLayoutInflate);
                                                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                                                        i = R.id.tv_level_start;
                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_level_start, constraintLayoutInflate);
                                                                                        if (marqueeTextViewIcdkqoxt2 != null) {
                                                                                            i = R.id.tv_level_title;
                                                                                            if (cdhnwfbx.icdkqoxt(R.id.tv_level_title, constraintLayoutInflate) != null) {
                                                                                                i = R.id.tv_next_level_desc;
                                                                                                MarqueeTextView marqueeTextViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.tv_next_level_desc, constraintLayoutInflate);
                                                                                                if (marqueeTextViewIcdkqoxt3 != null) {
                                                                                                    i = R.id.tv_nickname_blue;
                                                                                                    MarqueeTextView marqueeTextViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.tv_nickname_blue, constraintLayoutInflate);
                                                                                                    if (marqueeTextViewIcdkqoxt4 != null) {
                                                                                                        i = R.id.tv_nickname_red;
                                                                                                        MarqueeTextView marqueeTextViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.tv_nickname_red, constraintLayoutInflate);
                                                                                                        if (marqueeTextViewIcdkqoxt5 != null) {
                                                                                                            i = R.id.tv_reward_title;
                                                                                                            if (cdhnwfbx.icdkqoxt(R.id.tv_reward_title, constraintLayoutInflate) != null) {
                                                                                                                i = R.id.vap_top_bg;
                                                                                                                VapAnimView vapAnimViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.vap_top_bg, constraintLayoutInflate);
                                                                                                                if (vapAnimViewIcdkqoxt != null) {
                                                                                                                    return new vkegoflt(constraintLayoutInflate, bannerIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, imageViewIcdkqoxt4, rectangleIndicator, viewIcdkqoxt, voiceRoomCpProgressBarIcdkqoxt, sVGAImageView2Icdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt5, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2, marqueeTextViewIcdkqoxt3, marqueeTextViewIcdkqoxt4, marqueeTextViewIcdkqoxt5, vapAnimViewIcdkqoxt);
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
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((CpDetailViewModel) this.ikhwpfjl.getValue()).adhwqgfj();
    }

    public final void onDestroy() {
        super.onDestroy();
        vrahqpbl().ircmdwst.ikhwpfjl();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((CpDetailViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<ivmyhnfx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ivmyhnfx ivmyhnfxVar) {
                ivmyhnfx ivmyhnfxVar2 = ivmyhnfxVar;
                if (ivmyhnfxVar2 != null) {
                    CPDetailHadCPFragment cPDetailHadCPFragment = CPDetailHadCPFragment.this;
                    ImageView imageView = cPDetailHadCPFragment.vrahqpbl().adhwqgfj;
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    hnqsgjbt.adhwqgfj(imageView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(userBeanAmeqpsol != null ? userBeanAmeqpsol.getId() : null, ivmyhnfxVar2.myweqsfj()));
                    TextView textView = cPDetailHadCPFragment.vrahqpbl().rmdnweqx;
                    String strMyweqsfj = ivmyhnfxVar2.myweqsfj();
                    UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                    hnqsgjbt.adhwqgfj(textView, kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strMyweqsfj, userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.getId() : null));
                    String strRachnptu = ivmyhnfxVar2.rachnptu();
                    if (strRachnptu != null) {
                        cPDetailHadCPFragment.vrahqpbl().ircmdwst.setLoop(Integer.MAX_VALUE);
                        cPDetailHadCPFragment.vrahqpbl().ircmdwst.cmdkheqj(strRachnptu);
                    }
                    float f = 86;
                    myweqsfj.ihpsofjb(cPDetailHadCPFragment.vrahqpbl().ameqpsol, ivmyhnfxVar2.rcmdsgjl(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    cPDetailHadCPFragment.vrahqpbl().cdhnwfbx.setText(ivmyhnfxVar2.icdkqoxt());
                    myweqsfj.ihpsofjb(cPDetailHadCPFragment.vrahqpbl().rayksgxt, ivmyhnfxVar2.rmdnweqx(), iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                    cPDetailHadCPFragment.vrahqpbl().rachnptu.setText(ivmyhnfxVar2.ihpsofjb());
                    float f2 = 89;
                    cPDetailHadCPFragment.vrahqpbl().cmdkheqj.rmykpgbt(iramdesf.vmkneqpo(f2), iramdesf.vmkneqpo(f2), ivmyhnfxVar2.ircmdwst());
                    vkegoflt vkegofltVarVrahqpbl = cPDetailHadCPFragment.vrahqpbl();
                    Context contextRequireContext = cPDetailHadCPFragment.requireContext();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
                    int identifier = contextRequireContext.getResources().getIdentifier(rayksgxt.rmykpgbt("voiceroom_cp_detail_level_lv", ivmyhnfxVar2.adhwqgfj()), "mipmap", contextRequireContext.getPackageName());
                    vkegofltVarVrahqpbl.rmykpgbt.setImageDrawable(identifier != 0 ? rykwepso.vmkneqpo.getDrawable(contextRequireContext, identifier) : null);
                    String strVrdkhpbx = ivmyhnfxVar2.vrdkhpbx();
                    kotlin.rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strVrdkhpbx, "YES")) {
                        Integer numVrmdykex = ivmyhnfxVar2.vrmdykex();
                        int iMax = Math.max(numVrmdykex != null ? numVrmdykex.intValue() : 0, 0);
                        Integer numIrdyhqob = ivmyhnfxVar2.irdyhqob();
                        int iMax2 = Math.max(iMax - (numIrdyhqob != null ? numIrdyhqob.intValue() : 0), 0);
                        cPDetailHadCPFragment.vrahqpbl().irdyhqob.setMax(iMax);
                        cPDetailHadCPFragment.vrahqpbl().irdyhqob.setProgress(iMax2);
                        hnqsgjbt.adhwqgfj(cPDetailHadCPFragment.vrahqpbl().ihpsofjb, true);
                        cPDetailHadCPFragment.vrahqpbl().ihpsofjb.setText("Lv" + ivmyhnfxVar2.ikhwpfjl());
                        cPDetailHadCPFragment.vrahqpbl().vrdkhpbx.setText("Lv1");
                        vkegoflt vkegofltVarVrahqpbl2 = cPDetailHadCPFragment.vrahqpbl();
                        String str = String.format(StringExtKt.rayksgxt(R.string.voiceroom_cp_level_upgrade_desc), Arrays.copyOf(new Object[]{ivmyhnfxVar2.irdyhqob()}, 1));
                        MarqueeTextView marqueeTextView = vkegofltVarVrahqpbl2.vryhnwqf;
                        marqueeTextView.setText(str);
                        marqueeTextView.setTextColor(marqueeTextView.getResources().getColor(R.color.color_FFFFFF));
                    } else {
                        cPDetailHadCPFragment.vrahqpbl().vrdkhpbx.setText(String.format(StringExtKt.rayksgxt(R.string.voiceroom_cp_lv_max), Arrays.copyOf(new Object[]{ivmyhnfxVar2.adhwqgfj()}, 1)));
                        hnqsgjbt.adhwqgfj(cPDetailHadCPFragment.vrahqpbl().ihpsofjb, false);
                        String strAdhwqgfj = ivmyhnfxVar2.adhwqgfj();
                        if (strAdhwqgfj != null && strAdhwqgfj.length() != 0) {
                            cPDetailHadCPFragment.vrahqpbl().irdyhqob.setMax(1);
                            cPDetailHadCPFragment.vrahqpbl().irdyhqob.setProgress(1);
                        }
                        vkegoflt vkegofltVarVrahqpbl3 = cPDetailHadCPFragment.vrahqpbl();
                        String str2 = String.format(StringExtKt.rayksgxt(R.string.voiceroom_cp_intimacy_count), Arrays.copyOf(new Object[]{ivmyhnfxVar2.ameqpsol()}, 1));
                        MarqueeTextView marqueeTextView2 = vkegofltVarVrahqpbl3.vryhnwqf;
                        marqueeTextView2.setText(str2);
                        marqueeTextView2.setTextColor(marqueeTextView2.getResources().getColor(R.color.color_FFFFFF));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((CpDetailViewModel) viewModelLazy.getValue()).irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends rcmqpgjt.cmykqsjt>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends rcmqpgjt.cmykqsjt> list) {
                CPDetailHadCPFragment.this.vrahqpbl().cmnpsoju.setDatas(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rmdnweqx, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                CPDetailHadCPFragment cPDetailHadCPFragment = this.rayksgxt;
                final ivmyhnfx ivmyhnfxVar = (ivmyhnfx) ((CpDetailViewModel) cPDetailHadCPFragment.ikhwpfjl.getValue()).ivramyku.rayksgxt();
                if (ivmyhnfxVar != null) {
                    FragmentManager parentFragmentManager = cPDetailHadCPFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    String strRcmdsgjl = ivmyhnfxVar.rcmdsgjl();
                    if (strRcmdsgjl == null) {
                        strRcmdsgjl = "";
                    }
                    String strRmdnweqx = ivmyhnfxVar.rmdnweqx();
                    String str = strRmdnweqx != null ? strRmdnweqx : "";
                    vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = vmkneqpo.vmkneqpo("/module_voiceroom/dialog/cp_release").withString("userAvatar", strRcmdsgjl).withString("targetUserAvatar", str).navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    CPReleaseDialog cPReleaseDialog = (DialogFragment) objNavigation;
                    cPReleaseDialog.show(parentFragmentManager, (String) null);
                    final CPReleaseDialog cPReleaseDialog2 = cPReleaseDialog instanceof CPReleaseDialog ? cPReleaseDialog : null;
                    if (cPReleaseDialog2 != null) {
                        cPReleaseDialog2.ivramyku = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment$initListener$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // irckwqgf.vmkneqpo
                            public final kotlin.cdhnwfbx invoke() {
                                ivmyhnfx ivmyhnfxVar2 = ivmyhnfxVar;
                                rmkpgoxt.cmnpsoju.cmnpsoju().adhwqgfj(new CpRelationChangeEvent(false, kotlin.collections.rmykpgbt.cmdkheqj(new String[]{ivmyhnfxVar2.myweqsfj(), ivmyhnfxVar2.rmykpgbt()})));
                                cPReleaseDialog2.requireActivity().finish();
                                return kotlin.cdhnwfbx.vmkneqpo;
                            }
                        };
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                CpRecordDialog cpRecordDialog = new CpRecordDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                rcmdsgjl.rmdnweqx(cpRecordDialog, parentFragmentManager, "CpRecordDialog");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.cp.CPDetailHadCPFragment$initListener$3
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                vmkneqpo.cmnpsoju().getClass();
                vmkneqpo.vmkneqpo("/module_main/activity/cp_ranking").navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vkegoflt vkegofltVarVrahqpbl = vrahqpbl();
        vkegofltVarVrahqpbl.cmnpsoju.setAdapter(new vmykhnso.vmkneqpo()).addBannerLifecycleObserver(this).setIndicator(vrahqpbl().ikhwpfjl, false);
    }
}