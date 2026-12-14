package com.voiceroom.ui.fragment.pk;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.cmykqsjt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.VerticalGradientMarqueeTextView;
import com.net.retrofit.bean.PKUserBean;
import com.net.retrofit.bean.PkProgressBean;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.cmdkheqj;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.pk.VoiceRoomPkStartDialog;
import com.voiceroom.widgets.StartPkView;
import com.voiceroom.widgets.VoiceRoomPkCampTopThreeView;
import com.voiceroom.widgets.pk.PlayVapInRectView;
import com.voiceroom.widgets.pkprogress.PkProgressBar;
import com.voiceroom.widgets.pkprogress.PkProgressBarLayout;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.ivyqsobu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats), PK Team Leader vs Challenger
 * Domain Role Signals: PKUserBean, voiceroom
 */

public final class VoiceRoomPkMicLayoutFragment extends BaseFragment<ivyqsobu> {
    public AnimatorSet cmdkheqj;
    public ameqpsol ihpsofjb;
    public final cmdkheqj ikhwpfjl;
    public boolean irdyhqob;
    public boolean rmdnweqx;
    public boolean rmykpgbt;
    public PlayVapInRectView vrdkhpbx;
    public final cmnpsoju vrmdykex;
    public final Handler vryhnwqf;

    public static final class cmnpsoju implements kotlin.rayksgxt<com.voiceroom.ui.viewmodel.pk.rayksgxt> {
        public final /* synthetic */ Fragment ivramyku;
        public com.voiceroom.ui.viewmodel.pk.rayksgxt rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.pk.rayksgxt, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final com.voiceroom.ui.viewmodel.pk.rayksgxt getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            com.voiceroom.ui.viewmodel.pk.rayksgxt rayksgxtVar = this.rayksgxt;
            if (rayksgxtVar != null) {
                return rayksgxtVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(com.voiceroom.ui.viewmodel.pk.rayksgxt.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment$special$$inlined$voiceRoomViewModels$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(VoiceRoomService.cmnpsoju cmnpsojuVar) {
                    VoiceRoomService.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                    dkwegfbl.vmkneqpo vmkneqpoVar = r2;
                    if (cmnpsojuVar2 == null) {
                        vmkneqpoVar.vrmdykex();
                    } else {
                        vmkneqpoVar.ivramyku(cmnpsojuVar2);
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            }));
            this.rayksgxt = r2;
            return r2;
        }

        @Override // kotlin.rayksgxt
        public final boolean vmkneqpo() {
            throw null;
        }
    }

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public VoiceRoomPkMicLayoutFragment() {
        adkhejbu.vmkneqpo.rayksgxt.getClass();
        this.ikhwpfjl = new cmdkheqj(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo());
        this.vrmdykex = new cmnpsoju(this);
        this.vryhnwqf = new Handler(Looper.getMainLooper());
    }

    public static final void ircdkpjt(VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment) {
        if (voiceRoomPkMicLayoutFragment.vrahqpbl().irdyhqob.getDrawable() == null) {
            cmdkheqj.vmkneqpo(voiceRoomPkMicLayoutFragment.ikhwpfjl, "voiceroom_pk_pking_bg.svga", new rayksgxt(voiceRoomPkMicLayoutFragment));
        } else {
            if (voiceRoomPkMicLayoutFragment.getLifecycle().cmnpsoju().compareTo(Lifecycle.State.adhwqgfj) < 0 || voiceRoomPkMicLayoutFragment.irdyhqob) {
                return;
            }
            voiceRoomPkMicLayoutFragment.vrahqpbl().irdyhqob.ivramyku();
        }
    }

    public static final void irmysgfb(VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment) {
        if (voiceRoomPkMicLayoutFragment.rmykpgbt) {
            voiceRoomPkMicLayoutFragment.vrahqpbl().irdyhqob.irdyhqob(true);
        }
    }

    public static List vayhefxu(float f, View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", new float[]{0.0f, 1.0f});
        objectAnimatorOfFloat.setDuration(500L);
        kotlin.cdhnwfbx cdhnwfbxVar = kotlin.cdhnwfbx.vmkneqpo;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", new float[]{f, 0.0f});
        objectAnimatorOfFloat2.setDuration(500L);
        return rachnptu.adhwqgfj(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public final void dyhsfjxt() {
        if (this.rmykpgbt) {
            Rect rect = new Rect();
            int[] iArr = new int[2];
            vrahqpbl().irdyhqob.getLocationOnScreen(iArr);
            int i = iArr[0];
            rect.left = i;
            rect.top = iArr[1];
            rect.right = vrahqpbl().irdyhqob.getWidth() + i;
            rect.bottom = vrahqpbl().irdyhqob.getHeight() + rect.top;
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            PlayVapInRectView playVapInRectView = this.vrdkhpbx;
            if (playVapInRectView != null) {
                playVapInRectView.vmkneqpo();
            }
            this.vrdkhpbx = null;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
            irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment$playStartPkAnim$1$1
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment = this.rayksgxt;
                    voiceRoomPkMicLayoutFragment.vrdkhpbx = null;
                    voiceRoomPkMicLayoutFragment.vryhnwqf.post(new com.voiceroom.ui.dialog.game.cmdkheqj(voiceRoomPkMicLayoutFragment, 4));
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            };
            ViewGroup viewGroupFindViewById = fragmentActivityRequireActivity.findViewById(R.id.content);
            PlayVapInRectView playVapInRectView2 = new PlayVapInRectView(fragmentActivityRequireActivity, "voiceroom_start_pk_amin.mp4", new Rect(0, 0, viewGroupFindViewById.getWidth(), viewGroupFindViewById.getHeight()), vmkneqpoVar, null);
            playVapInRectView2.rayksgxt.rmdnweqx(playVapInRectView2.cmnpsoju);
            this.vrdkhpbx = playVapInRectView2;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_pk_mic_layout, (ViewGroup) null, false);
        int i = R.id.camp_view_blue;
        VoiceRoomPkCampTopThreeView voiceRoomPkCampTopThreeViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.camp_view_blue, constraintLayoutInflate);
        if (voiceRoomPkCampTopThreeViewIcdkqoxt != null) {
            i = R.id.camp_view_red;
            VoiceRoomPkCampTopThreeView voiceRoomPkCampTopThreeViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.camp_view_red, constraintLayoutInflate);
            if (voiceRoomPkCampTopThreeViewIcdkqoxt2 != null) {
                i = R.id.cl_top;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_top, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.ivMicSeatBg;
                    ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ivMicSeatBg, constraintLayoutInflate);
                    if (constraintLayoutIcdkqoxt2 != null) {
                        i = R.id.llTime;
                        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.llTime, constraintLayoutInflate);
                        if (linearLayoutIcdkqoxt != null) {
                            i = R.id.pk_progress_bar_layout;
                            PkProgressBarLayout pkProgressBarLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pk_progress_bar_layout, constraintLayoutInflate);
                            if (pkProgressBarLayoutIcdkqoxt != null) {
                                i = R.id.pkStateTips;
                                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.pkStateTips, constraintLayoutInflate);
                                if (textViewIcdkqoxt != null) {
                                    i = R.id.svga_pking_bg;
                                    SVGAImageView sVGAImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_pking_bg, constraintLayoutInflate);
                                    if (sVGAImageViewIcdkqoxt != null) {
                                        i = R.id.timeLine;
                                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.timeLine, constraintLayoutInflate);
                                        if (viewIcdkqoxt != null) {
                                            i = R.id.tvBigTime;
                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBigTime, constraintLayoutInflate);
                                            if (textViewIcdkqoxt2 != null) {
                                                i = R.id.tv_blue_camp_title;
                                                VerticalGradientMarqueeTextView verticalGradientMarqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_blue_camp_title, constraintLayoutInflate);
                                                if (verticalGradientMarqueeTextViewIcdkqoxt != null) {
                                                    i = R.id.tv_pk_look_result;
                                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_pk_look_result, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt3 != null) {
                                                        i = R.id.tv_red_camp_title;
                                                        VerticalGradientMarqueeTextView verticalGradientMarqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_red_camp_title, constraintLayoutInflate);
                                                        if (verticalGradientMarqueeTextViewIcdkqoxt2 != null) {
                                                            i = R.id.tv_start_pk;
                                                            StartPkView startPkViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_start_pk, constraintLayoutInflate);
                                                            if (startPkViewIcdkqoxt != null) {
                                                                i = R.id.tv_time_down;
                                                                TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_time_down, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt4 != null) {
                                                                    return new ivyqsobu(constraintLayoutInflate, voiceRoomPkCampTopThreeViewIcdkqoxt, voiceRoomPkCampTopThreeViewIcdkqoxt2, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, linearLayoutIcdkqoxt, pkProgressBarLayoutIcdkqoxt, textViewIcdkqoxt, sVGAImageViewIcdkqoxt, viewIcdkqoxt, textViewIcdkqoxt2, verticalGradientMarqueeTextViewIcdkqoxt, textViewIcdkqoxt3, verticalGradientMarqueeTextViewIcdkqoxt2, startPkViewIcdkqoxt, textViewIcdkqoxt4);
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
    public final void onDestroyView() {
        ameqpsol ameqpsolVar = this.ihpsofjb;
        if (ameqpsolVar != null && vrahqpbl().vmkneqpo.getViewTreeObserver().isAlive()) {
            vrahqpbl().vmkneqpo.getViewTreeObserver().removeOnPreDrawListener(ameqpsolVar);
        }
        this.ihpsofjb = null;
        AnimatorSet animatorSet = this.cmdkheqj;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.cmdkheqj = null;
        PlayVapInRectView playVapInRectView = this.vrdkhpbx;
        if (playVapInRectView != null) {
            playVapInRectView.vmkneqpo();
        }
        this.vrdkhpbx = null;
        this.irdyhqob = false;
        this.rmykpgbt = false;
        this.vryhnwqf.removeCallbacksAndMessages((Object) null);
        vrahqpbl().vryhnwqf.setOnClickListener((View.OnClickListener) null);
        vrahqpbl().cmnpsoju.setClickItemListener(null);
        vrahqpbl().ameqpsol.setClickItemListener(null);
        vrahqpbl().ihpsofjb.setOnClickListener((View.OnClickListener) null);
        vrahqpbl().irdyhqob.irdyhqob(true);
        ryqsgofu();
        super.onDestroyView();
    }

    public final void ryqsgofu() {
        TextView textView = vrahqpbl().ihpsofjb;
        cdhnwfbx.ivramyku(textView, "mBinding.tvPkLookResult");
        hnqsgjbt.adhwqgfj(textView, false);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        vakesoft().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                Long it = l;
                long jCurrentTimeMillis = System.currentTimeMillis();
                cdhnwfbx.ivramyku(it, "it");
                if (jCurrentTimeMillis - it.longValue() < 5000) {
                    VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment = VoiceRoomPkMicLayoutFragment.this;
                    VoiceRoomPkMicLayoutFragment.irmysgfb(voiceRoomPkMicLayoutFragment);
                    voiceRoomPkMicLayoutFragment.irdyhqob = true;
                    if (voiceRoomPkMicLayoutFragment.vrahqpbl().irdyhqob.getDrawable() == null) {
                        cmdkheqj.vmkneqpo(voiceRoomPkMicLayoutFragment.ikhwpfjl, "voiceroom_pk_pking_bg.svga", new ivramyku(voiceRoomPkMicLayoutFragment));
                    } else {
                        voiceRoomPkMicLayoutFragment.dyhsfjxt();
                    }
                    voiceRoomPkMicLayoutFragment.vakesoft().ikhwpfjl.ihpsofjb(0L);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                String str2 = str;
                final VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment = VoiceRoomPkMicLayoutFragment.this;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomPkMicLayoutFragment.vakesoft().ivramyku;
                boolean z = (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) == null || !voiceRoomInfoBeanAmeqpsol.ivmyhnfx()) ? false : true;
                com.net.retrofit.bean.vmkneqpo.vmkneqpo.getClass();
                if (cdhnwfbx.vmkneqpo(str2, com.net.retrofit.bean.vmkneqpo.cmnpsoju)) {
                    voiceRoomPkMicLayoutFragment.vrahqpbl().vryhnwqf.vmkneqpo(Boolean.valueOf(z), true);
                    VoiceRoomPkMicLayoutFragment.irmysgfb(voiceRoomPkMicLayoutFragment);
                    akeqsjxt.ameqpsol ameqpsolVar = voiceRoomPkMicLayoutFragment.vrahqpbl().ikhwpfjl.rayksgxt;
                    ameqpsolVar.ameqpsol.setStartArrowAnim(false);
                    hnqsgjbt.adhwqgfj(ameqpsolVar.rayksgxt, false);
                    hnqsgjbt.adhwqgfj(voiceRoomPkMicLayoutFragment.vrahqpbl().adhwqgfj, false);
                    voiceRoomPkMicLayoutFragment.vrahqpbl().rmdnweqx.setText(voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_text_ready));
                    voiceRoomPkMicLayoutFragment.vrahqpbl().vrmdykex.setText(voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_waiting_for_start));
                    voiceRoomPkMicLayoutFragment.ryqsgofu();
                } else if (cdhnwfbx.vmkneqpo(str2, com.net.retrofit.bean.vmkneqpo.ameqpsol)) {
                    StartPkView startPkView = voiceRoomPkMicLayoutFragment.vrahqpbl().vryhnwqf;
                    int i = StartPkView.rayksgxt;
                    startPkView.vmkneqpo(null, false);
                    VoiceRoomPkMicLayoutFragment.ircdkpjt(voiceRoomPkMicLayoutFragment);
                    akeqsjxt.ameqpsol ameqpsolVar2 = voiceRoomPkMicLayoutFragment.vrahqpbl().ikhwpfjl.rayksgxt;
                    ameqpsolVar2.ameqpsol.setStartArrowAnim(true);
                    hnqsgjbt.adhwqgfj(ameqpsolVar2.rayksgxt, true);
                    hnqsgjbt.adhwqgfj(voiceRoomPkMicLayoutFragment.vrahqpbl().adhwqgfj, true);
                    voiceRoomPkMicLayoutFragment.ryqsgofu();
                } else if (cdhnwfbx.vmkneqpo(str2, com.net.retrofit.bean.vmkneqpo.rayksgxt)) {
                    voiceRoomPkMicLayoutFragment.vrahqpbl().vryhnwqf.vmkneqpo(Boolean.valueOf(z), true);
                    VoiceRoomPkMicLayoutFragment.irmysgfb(voiceRoomPkMicLayoutFragment);
                    akeqsjxt.ameqpsol ameqpsolVar3 = voiceRoomPkMicLayoutFragment.vrahqpbl().ikhwpfjl.rayksgxt;
                    ameqpsolVar3.ameqpsol.setStartArrowAnim(false);
                    hnqsgjbt.adhwqgfj(ameqpsolVar3.rayksgxt, false);
                    hnqsgjbt.adhwqgfj(voiceRoomPkMicLayoutFragment.vrahqpbl().adhwqgfj, false);
                    voiceRoomPkMicLayoutFragment.vrahqpbl().rmdnweqx.setText(voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_text_pk_ended));
                    hnqsgjbt.adhwqgfj(voiceRoomPkMicLayoutFragment.vrahqpbl().ihpsofjb, true);
                    com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(voiceRoomPkMicLayoutFragment.vrahqpbl().ihpsofjb, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment$showPkResultView$1
                        {
                            super(1);
                        }

                        @Override // irckwqgf.rmykpgbt
                        public final kotlin.cdhnwfbx invoke(View view) {
                            View it = view;
                            cdhnwfbx.adhwqgfj(it, "it");
                            VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment2 = voiceRoomPkMicLayoutFragment;
                            FragmentManager parentFragmentManager = voiceRoomPkMicLayoutFragment2.getParentFragmentManager();
                            cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            String roomId = voiceRoomPkMicLayoutFragment2.vakesoft().adhwqgfj;
                            cdhnwfbx.adhwqgfj(roomId, "roomId");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/pk_record");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/pk_record", "roomId", roomId, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_voiceroom/dialog/pk_record");
                            }
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                } else {
                    StartPkView startPkView2 = voiceRoomPkMicLayoutFragment.vrahqpbl().vryhnwqf;
                    int i2 = StartPkView.rayksgxt;
                    startPkView2.vmkneqpo(null, false);
                    VoiceRoomPkMicLayoutFragment.irmysgfb(voiceRoomPkMicLayoutFragment);
                    akeqsjxt.ameqpsol ameqpsolVar4 = voiceRoomPkMicLayoutFragment.vrahqpbl().ikhwpfjl.rayksgxt;
                    ameqpsolVar4.ameqpsol.setStartArrowAnim(false);
                    hnqsgjbt.adhwqgfj(ameqpsolVar4.rayksgxt, false);
                    hnqsgjbt.adhwqgfj(voiceRoomPkMicLayoutFragment.vrahqpbl().adhwqgfj, false);
                    voiceRoomPkMicLayoutFragment.vrahqpbl().rmdnweqx.setText(voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_text_ready));
                    voiceRoomPkMicLayoutFragment.vrahqpbl().vrmdykex.setText(voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_waiting_for_start));
                    voiceRoomPkMicLayoutFragment.ryqsgofu();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends PKUserBean>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends PKUserBean> list) {
                VoiceRoomPkMicLayoutFragment.this.vrahqpbl().cmnpsoju.setData(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().cmdkheqj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends PKUserBean>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends PKUserBean> list) {
                VoiceRoomPkMicLayoutFragment.this.vrahqpbl().ameqpsol.setData(list);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().rmdnweqx.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<PkProgressBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment.setLiveDataObserve.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(PkProgressBean pkProgressBean) {
                PkProgressBean pkProgressBean2 = pkProgressBean;
                Long lAmeqpsol = pkProgressBean2.ameqpsol();
                long jLongValue = lAmeqpsol != null ? lAmeqpsol.longValue() : 0L;
                String startTeamProgressTxt = pkProgressBean2.rayksgxt();
                if (startTeamProgressTxt == null) {
                    startTeamProgressTxt = String.valueOf(jLongValue);
                }
                Long lVmkneqpo = pkProgressBean2.vmkneqpo();
                long jLongValue2 = lVmkneqpo != null ? lVmkneqpo.longValue() : 0L;
                String endTeamProgressTxt = pkProgressBean2.cmnpsoju();
                if (endTeamProgressTxt == null) {
                    endTeamProgressTxt = String.valueOf(jLongValue2);
                }
                VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment = VoiceRoomPkMicLayoutFragment.this;
                PkProgressBarLayout pkProgressBarLayout = voiceRoomPkMicLayoutFragment.vrahqpbl().ikhwpfjl;
                cdhnwfbx.adhwqgfj(startTeamProgressTxt, "startTeamProgressTxt");
                cdhnwfbx.adhwqgfj(endTeamProgressTxt, "endTeamProgressTxt");
                PkProgressBar pkProgressBar = pkProgressBarLayout.rayksgxt.ameqpsol;
                com.voiceroom.widgets.pkprogress.cmnpsoju cmnpsojuVar = pkProgressBar.akwqpsfx;
                cmnpsojuVar.cmnpsoju = jLongValue;
                cmnpsojuVar.ameqpsol = startTeamProgressTxt;
                com.voiceroom.widgets.pkprogress.cmnpsoju cmnpsojuVar2 = pkProgressBar.imynwpfb;
                cmnpsojuVar2.cmnpsoju = jLongValue2;
                cmnpsojuVar2.ameqpsol = endTeamProgressTxt;
                if (jLongValue > jLongValue2) {
                    ivyqsobu ivyqsobuVarVrahqpbl = voiceRoomPkMicLayoutFragment.vrahqpbl();
                    String string = voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_red_leads);
                    cdhnwfbx.ivramyku(string, "getString(R.string.voiceroom_red_leads)");
                    ivyqsobuVarVrahqpbl.vrmdykex.setText(String.format(string, Arrays.copyOf(new Object[]{rcmdsgjl.rmykpgbt(jLongValue - jLongValue2)}, 1)));
                } else if (jLongValue2 > jLongValue) {
                    ivyqsobu ivyqsobuVarVrahqpbl2 = voiceRoomPkMicLayoutFragment.vrahqpbl();
                    String string2 = voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_blue_leads);
                    cdhnwfbx.ivramyku(string2, "getString(R.string.voiceroom_blue_leads)");
                    ivyqsobuVarVrahqpbl2.vrmdykex.setText(String.format(string2, Arrays.copyOf(new Object[]{rcmdsgjl.rmykpgbt(jLongValue2 - jLongValue)}, 1)));
                } else {
                    voiceRoomPkMicLayoutFragment.vrahqpbl().vrmdykex.setText(voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_draw_leads));
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().rmykpgbt.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Long, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment.setLiveDataObserve.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Long l) {
                String strRayksgxt = cmykqsjt.rayksgxt(l);
                VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment = VoiceRoomPkMicLayoutFragment.this;
                voiceRoomPkMicLayoutFragment.vrahqpbl().cdhnwfbx.setText(strRayksgxt);
                if (!cdhnwfbx.vmkneqpo(strRayksgxt, "00:00")) {
                    voiceRoomPkMicLayoutFragment.vrahqpbl().rmdnweqx.setText(strRayksgxt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.voiceroom.ui.viewmodel.pk.rayksgxt rayksgxtVarVakesoft = vakesoft();
        rayksgxtVarVakesoft.ihpsofjb.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment.setLiveDataObserve.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment = VoiceRoomPkMicLayoutFragment.this;
                    FragmentManager parentFragmentManager = voiceRoomPkMicLayoutFragment.getParentFragmentManager();
                    cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    String roomId = voiceRoomPkMicLayoutFragment.vakesoft().adhwqgfj;
                    cdhnwfbx.adhwqgfj(roomId, "roomId");
                    Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/pk_result");
                    if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                        ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/pk_result", "roomId", roomId, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_voiceroom/dialog/pk_result");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final com.voiceroom.ui.viewmodel.pk.rayksgxt vakesoft() {
        return (com.voiceroom.ui.viewmodel.pk.rayksgxt) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vryhnwqf, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomPkMicLayoutFragment voiceRoomPkMicLayoutFragment = this.rayksgxt;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomPkMicLayoutFragment.vakesoft().ivramyku;
                if (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) == null || !voiceRoomInfoBeanAmeqpsol.ivmyhnfx()) {
                    ikhwpfjl.cmnpsoju(voiceRoomPkMicLayoutFragment.getString(R.string.voiceroom_waiting_for_homeowner_start));
                } else {
                    new VoiceRoomPkStartDialog().show(voiceRoomPkMicLayoutFragment.getParentFragmentManager(), kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomPkStartDialog.class).rayksgxt());
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ivyqsobu ivyqsobuVarVrahqpbl = vrahqpbl();
        ivyqsobuVarVrahqpbl.cmnpsoju.setClickItemListener(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                ((Number) num).intValue();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/pk_ranking");
                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                    ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/pk_ranking", "type", "BLUE", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_voiceroom/dialog/pk_ranking");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ivyqsobu ivyqsobuVarVrahqpbl2 = vrahqpbl();
        ivyqsobuVarVrahqpbl2.ameqpsol.setClickItemListener(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.pk.VoiceRoomPkMicLayoutFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                ((Number) num).intValue();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/pk_ranking");
                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                    ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_voiceroom/dialog/pk_ranking", "type", "RED", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_voiceroom/dialog/pk_ranking");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        this.rmykpgbt = true;
        for (View view : rachnptu.adhwqgfj(vrahqpbl().ameqpsol, vrahqpbl().vrdkhpbx, vrahqpbl().cmnpsoju, vrahqpbl().rmykpgbt, vrahqpbl().rayksgxt, vrahqpbl().ivramyku)) {
            view.setAlpha(0.0f);
            view.setTranslationX(0.0f);
        }
        ameqpsol ameqpsolVar = this.ihpsofjb;
        if (ameqpsolVar != null && vrahqpbl().vmkneqpo.getViewTreeObserver().isAlive()) {
            vrahqpbl().vmkneqpo.getViewTreeObserver().removeOnPreDrawListener(ameqpsolVar);
        }
        this.ihpsofjb = new ameqpsol(this);
        vrahqpbl().vmkneqpo.getViewTreeObserver().addOnPreDrawListener(this.ihpsofjb);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}