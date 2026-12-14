package com.showroom.ui.dialog.music;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.widget.DraggableMusicPlayerControlView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.musiccontrol.MusicPlayMode;
import com.showroom.bean.SRMusicMediaPlayerState;
import com.showroom.bean.SRMusicPlayerStatusBean;
import com.showroom.bean.SRMusicProgressBean;
import com.showroom.services.ServiceManager;
import com.showroom.ui.viewmodel.showroom.SRMusicPlayerViewModel;
import dykhpgtu.rmdnweqx;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;

public final class SRFloatingMusicPlayerDialog extends BaseDialogFragment<rmdnweqx> {
    public boolean cmdkheqj;
    public PopupWindow ikhwpfjl;
    public LinearLayout irdyhqob;
    public com.example.common.widget.musiccontrol.ameqpsol vrmdykex;
    public final int rayksgxt = 54;
    public final int ivramyku = 112;
    public final cmnpsoju adhwqgfj = new cmnpsoju(this);

    public static final class cmnpsoju implements kotlin.rayksgxt<SRMusicPlayerViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SRMusicPlayerViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [com.showroom.ui.viewmodel.showroom.SRMusicPlayerViewModel, com.showroom.ui.viewmodel.showroom.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final SRMusicPlayerViewModel getValue() {
            FragmentActivity fragmentActivityRequireActivity = this.ivramyku.requireActivity();
            cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
            SRMusicPlayerViewModel sRMusicPlayerViewModel = this.rayksgxt;
            if (sRMusicPlayerViewModel != null) {
                return sRMusicPlayerViewModel;
            }
            cmhnepox viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            cdhnwfbx.ivramyku(viewModelStore, "activity.viewModelStore");
            icmykgfx.cmnpsoju defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            cdhnwfbx.ivramyku(defaultViewModelProviderFactory, "activity.defaultViewModelProviderFactory");
            ?? r0 = (com.showroom.ui.viewmodel.showroom.vmkneqpo) new icmykgfx(viewModelStore, defaultViewModelProviderFactory, (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(SRMusicPlayerViewModel.class);
            r0.ivramyku();
            this.rayksgxt = r0;
            return r0;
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

    public static boolean iadhwegf(SRFloatingMusicPlayerDialog sRFloatingMusicPlayerDialog, MotionEvent event) {
        cdhnwfbx.ivramyku(event, "event");
        if (((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol.getVisibility() == 0) {
            DraggableMusicPlayerControlView draggableMusicPlayerControlView = ((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol;
            float rawX = event.getRawX();
            float rawY = event.getRawY();
            ConstraintLayout constraintLayout = draggableMusicPlayerControlView.rayksgxt.cmnpsoju;
            Rect rect = draggableMusicPlayerControlView.adhwqgfj;
            constraintLayout.getGlobalVisibleRect(rect);
            if (rect.contains((int) rawX, (int) rawY)) {
                return false;
            }
            if (event.getActionMasked() == 0) {
                sRFloatingMusicPlayerDialog.vknwsglu(null);
            }
        }
        return true;
    }

    public static final void vcdkgjlt(SRFloatingMusicPlayerDialog sRFloatingMusicPlayerDialog, boolean z) {
        SVGAImageView2 sVGAImageView2 = ((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol.rayksgxt.adhwqgfj;
        if (!z) {
            sVGAImageView2.vrmdykex();
        } else {
            sVGAImageView2.rmdnweqx("voiceroom_music_big.svga");
            sVGAImageView2.ivramyku();
        }
    }

    public static void vrahqpbl(SRFloatingMusicPlayerDialog sRFloatingMusicPlayerDialog) {
        if (!sRFloatingMusicPlayerDialog.isAdded() || sRFloatingMusicPlayerDialog.cmdkheqj) {
            return;
        }
        ((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol.rayksgxt((int) (sRFloatingMusicPlayerDialog.ivramyku * sRFloatingMusicPlayerDialog.getResources().getDisplayMetrics().density), true);
    }

    public final void bindData() {
        dkqsgfxu().vrmdykex.ihpsofjb(Boolean.valueOf(ServiceManager.vmkneqpo.cmnpsoju()));
        dkqsgfxu().ihpsofjb();
        ((rmdnweqx) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnTouchListener(new com.showroom.ui.dialog.music.vmkneqpo(this, 0));
        ((rmdnweqx) ((BaseDialogFragment) this).mBinding).ameqpsol.setListener(new DraggableMusicPlayerControlView.cmnpsoju() { // from class: com.showroom.ui.dialog.music.SRFloatingMusicPlayerDialog$initMusicPlayerControl$1
            public final void adhwqgfj(DraggableMusicPlayerControlView.PlayModeUi nextMode) {
                MusicPlayMode musicPlayMode;
                cdhnwfbx.adhwqgfj(nextMode, "nextMode");
                int iOrdinal = nextMode.ordinal();
                if (iOrdinal == 0) {
                    musicPlayMode = MusicPlayMode.vrmdykex;
                } else if (iOrdinal == 1) {
                    musicPlayMode = MusicPlayMode.adhwqgfj;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    musicPlayMode = MusicPlayMode.ikhwpfjl;
                }
                this.vmkneqpo.dkqsgfxu().adhwqgfj(musicPlayMode);
            }

            public final void ameqpsol(int i, int i2) {
                this.vmkneqpo.dkqsgfxu().vrdkhpbx(i, i2);
            }

            public final void cmdkheqj() {
                SRFloatingMusicPlayerDialog sRFloatingMusicPlayerDialog = this.vmkneqpo;
                sRFloatingMusicPlayerDialog.ircdkpjt();
                sRFloatingMusicPlayerDialog.vknwsglu(new SRFloatingMusicPlayerDialog$initMusicPlayerControl$1$onListClick$1(sRFloatingMusicPlayerDialog));
            }

            public final void cmnpsoju() {
                this.vmkneqpo.ircdkpjt();
            }

            public final void ikhwpfjl() {
                this.vmkneqpo.ircdkpjt();
            }

            public final boolean irdyhqob(boolean z) {
                this.vmkneqpo.dkqsgfxu().irdyhqob(z);
                return true;
            }

            public final void ivramyku() {
                this.vmkneqpo.vknwsglu(null);
            }

            public final void rayksgxt() {
                this.vmkneqpo.dkqsgfxu().rmykpgbt();
            }

            public final void vmkneqpo() {
                this.vmkneqpo.dkqsgfxu().vrmdykex();
            }

            public final void vrmdykex() {
                SRFloatingMusicPlayerDialog sRFloatingMusicPlayerDialog = this.vmkneqpo;
                PopupWindow popupWindow = sRFloatingMusicPlayerDialog.ikhwpfjl;
                if (popupWindow == null || !popupWindow.isShowing()) {
                    sRFloatingMusicPlayerDialog.irmysgfb();
                } else {
                    sRFloatingMusicPlayerDialog.ircdkpjt();
                }
            }
        });
        ((rmdnweqx) ((BaseDialogFragment) this).mBinding).cmnpsoju.post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(this, 14));
    }

    public final void dismiss() {
        ircdkpjt();
        super/*androidx.fragment.app.DialogFragment*/.dismiss();
    }

    public final void dismissAllowingStateLoss() {
        ircdkpjt();
        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
    }

    public final SRMusicPlayerViewModel dkqsgfxu() {
        return (SRMusicPlayerViewModel) this.adhwqgfj.getValue();
    }

    public final int getDialogAnimations() {
        return 0;
    }

    public final float getDimAmount() {
        return 0.0f;
    }

    public final int getGravity() {
        return 17;
    }

    public final int getScreenHeightProportion() {
        return -1;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_floating_music_player, viewGroup, false);
        FrameLayout frameLayout = frameLayoutInflate;
        DraggableMusicPlayerControlView draggableMusicPlayerControlViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.music_player_control_view, frameLayoutInflate);
        if (draggableMusicPlayerControlViewIcdkqoxt != null) {
            return new rmdnweqx(frameLayout, frameLayout, draggableMusicPlayerControlViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(R.id.music_player_control_view)));
    }

    public final void ircdkpjt() {
        PopupWindow popupWindow = this.ikhwpfjl;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.ikhwpfjl = null;
    }

    public final void irmysgfb() {
        ImageView imageView = ((rmdnweqx) ((BaseDialogFragment) this).mBinding).ameqpsol.rayksgxt.ivramyku;
        int i = (int) (38 * getResources().getDisplayMetrics().density);
        int i2 = (int) (116 * getResources().getDisplayMetrics().density);
        View view = this.vrmdykex;
        if (view == null) {
            Context contextRequireContext = requireContext();
            cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            View ameqpsolVar = new com.example.common.widget.musiccontrol.ameqpsol(contextRequireContext, (AttributeSet) null, 0, 0, 14, (rmykpgbt) null);
            ameqpsolVar.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
            ameqpsolVar.setOnValueChangeListener(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRFloatingMusicPlayerDialog$getOrCreateVolumePopupContainer$popupView$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Integer num) {
                    this.rayksgxt.dkqsgfxu().vryhnwqf(((Number) num).intValue());
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
            this.vrmdykex = ameqpsolVar;
            view = ameqpsolVar;
        }
        LinearLayout linearLayout = this.irdyhqob;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(requireContext());
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            linearLayout.addView(view);
            this.irdyhqob = linearLayout;
        }
        PopupWindow popupWindow = this.ikhwpfjl;
        if (popupWindow == null) {
            popupWindow = new PopupWindow(linearLayout, -2, -2, true);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setTouchable(true);
            popupWindow.setFocusable(true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent, (Resources.Theme) null)));
            popupWindow.setElevation(1.0f);
            popupWindow.setOnDismissListener(new com.showroom.ui.dialog.music.cmnpsoju(this, 0));
            this.ikhwpfjl = popupWindow;
        }
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar2 = this.vrmdykex;
        if (ameqpsolVar2 == null) {
            return;
        }
        SRMusicPlayerStatusBean sRMusicPlayerStatusBean = (SRMusicPlayerStatusBean) dkqsgfxu().adhwqgfj.rayksgxt();
        ameqpsolVar2.setVolumeValue(sRMusicPlayerStatusBean != null ? sRMusicPlayerStatusBean.getVolumeValue() : 0);
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar3 = this.vrmdykex;
        if (ameqpsolVar3 == null) {
            return;
        }
        ameqpsolVar3.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int width = (imageView.getWidth() - linearLayout.getMeasuredWidth()) / 2;
        int i3 = -(linearLayout.getMeasuredHeight() + imageView.getHeight() + ((int) (this.rayksgxt * getResources().getDisplayMetrics().density)));
        if (popupWindow.isShowing()) {
            popupWindow.dismiss();
        }
        popupWindow.setContentView(linearLayout);
        popupWindow.setWidth(linearLayout.getMeasuredWidth());
        popupWindow.setHeight(linearLayout.getMeasuredHeight());
        popupWindow.showAsDropDown(imageView, width, i3);
    }

    public final void onDestroyView() {
        ircdkpjt();
        super.onDestroyView();
    }

    public final void setLiveDataObserve(ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        dkqsgfxu().adhwqgfj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<SRMusicPlayerStatusBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRFloatingMusicPlayerDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRMusicPlayerStatusBean sRMusicPlayerStatusBean) {
                DraggableMusicPlayerControlView.PlayModeUi playModeUi;
                SRMusicPlayerStatusBean sRMusicPlayerStatusBean2 = sRMusicPlayerStatusBean;
                SRFloatingMusicPlayerDialog sRFloatingMusicPlayerDialog = SRFloatingMusicPlayerDialog.this;
                DraggableMusicPlayerControlView draggableMusicPlayerControlView = ((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol;
                SRMusicMediaPlayerState playStatus = sRMusicPlayerStatusBean2.getPlayStatus();
                SRMusicMediaPlayerState sRMusicMediaPlayerState = SRMusicMediaPlayerState.PLAYING;
                draggableMusicPlayerControlView.setPlayStatus(playStatus == sRMusicMediaPlayerState);
                DraggableMusicPlayerControlView draggableMusicPlayerControlView2 = ((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol;
                int iOrdinal = sRMusicPlayerStatusBean2.getPlayerMode().ordinal();
                if (iOrdinal == 0) {
                    playModeUi = DraggableMusicPlayerControlView.PlayModeUi.ivramyku;
                } else if (iOrdinal == 1) {
                    playModeUi = DraggableMusicPlayerControlView.PlayModeUi.adhwqgfj;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    playModeUi = DraggableMusicPlayerControlView.PlayModeUi.rayksgxt;
                }
                draggableMusicPlayerControlView2.setPlayMode(playModeUi);
                ((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol.setVolumeIcon(sRMusicPlayerStatusBean2.getVolumeValue());
                com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar = sRFloatingMusicPlayerDialog.vrmdykex;
                if (ameqpsolVar != null) {
                    ameqpsolVar.setVolumeValue(sRMusicPlayerStatusBean2.getVolumeValue());
                }
                ((rmdnweqx) ((BaseDialogFragment) sRFloatingMusicPlayerDialog).mBinding).ameqpsol.ameqpsol(sRMusicPlayerStatusBean2.getMusicProgress().getCurrentTime(), sRMusicPlayerStatusBean2.getMusicProgress().getTotalTime());
                SRFloatingMusicPlayerDialog.vcdkgjlt(sRFloatingMusicPlayerDialog, sRMusicPlayerStatusBean2.getPlayStatus() == sRMusicMediaPlayerState);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().ikhwpfjl.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<SRMusicProgressBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRFloatingMusicPlayerDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRMusicProgressBean sRMusicProgressBean) {
                SRMusicProgressBean sRMusicProgressBean2 = sRMusicProgressBean;
                ((rmdnweqx) ((BaseDialogFragment) SRFloatingMusicPlayerDialog.this).mBinding).ameqpsol.ameqpsol(sRMusicProgressBean2.getCurrentTime(), sRMusicProgressBean2.getTotalTime());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRFloatingMusicPlayerDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (!cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    SRFloatingMusicPlayerDialog.this.vknwsglu(null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void vknwsglu(final irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        Window window;
        View decorView;
        if (this.cmdkheqj) {
            return;
        }
        this.cmdkheqj = true;
        ircdkpjt();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (decorView = window.getDecorView()) != null && decorView.isAttachedToWindow()) {
            ((rmdnweqx) ((BaseDialogFragment) this).mBinding).ameqpsol.cmnpsoju(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRFloatingMusicPlayerDialog$dismissWithFadeAnim$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    SRFloatingMusicPlayerDialog sRFloatingMusicPlayerDialog = this.rayksgxt;
                    if (sRFloatingMusicPlayerDialog.isAdded()) {
                        sRFloatingMusicPlayerDialog.dismissAllowingStateLoss();
                    }
                    irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar2 = vmkneqpoVar;
                    if (vmkneqpoVar2 != null) {
                        vmkneqpoVar2.invoke();
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
            return;
        }
        dismissAllowingStateLoss();
        if (vmkneqpoVar != null) {
            ((SRFloatingMusicPlayerDialog$initMusicPlayerControl$1$onListClick$1) vmkneqpoVar).invoke();
        }
    }
}