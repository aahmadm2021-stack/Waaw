package com.voiceroom.ui.dialog.music;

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
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.utils.log.L;
import com.example.common.widget.DraggableMusicPlayerControlView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.musiccontrol.MusicPlayMode;
import com.voiceroom.bean.MusicMediaPlayerState;
import com.voiceroom.bean.rmdnweqx;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.dialog.game.cmdkheqj;
import com.voiceroom.ui.viewmodel.VoiceRoomPlayMusicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.mykqpfbt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomFloatingMusicPlayerDialog extends BaseDialogFragment<mykqpfbt> {
    public com.example.common.widget.musiccontrol.ameqpsol cmdkheqj;
    public PopupWindow irdyhqob;
    public LinearLayout rmdnweqx;
    public boolean rmykpgbt;
    public final String rayksgxt = "VoiceRoomFloatingMusicPlayerDialog";
    public final int ivramyku = 54;
    public final int adhwqgfj = 112;
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final cmnpsoju vrmdykex = new cmnpsoju(this);

    public static final class cmnpsoju implements kotlin.rayksgxt<VoiceRoomPlayMusicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomPlayMusicViewModel rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.VoiceRoomPlayMusicViewModel, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final VoiceRoomPlayMusicViewModel getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomPlayMusicViewModel voiceRoomPlayMusicViewModel = this.rayksgxt;
            if (voiceRoomPlayMusicViewModel != null) {
                return voiceRoomPlayMusicViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (rmykpgbt) null).vmkneqpo(VoiceRoomPlayMusicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static void iadhwegf(VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog) {
        if (!voiceRoomFloatingMusicPlayerDialog.isAdded() || voiceRoomFloatingMusicPlayerDialog.rmykpgbt) {
            return;
        }
        ((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol.rayksgxt((int) (voiceRoomFloatingMusicPlayerDialog.adhwqgfj * voiceRoomFloatingMusicPlayerDialog.getResources().getDisplayMetrics().density), true);
    }

    public static final void vcdkgjlt(VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog, boolean z) {
        SVGAImageView2 sVGAImageView2 = ((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol.rayksgxt.adhwqgfj;
        if (!z) {
            sVGAImageView2.vrmdykex();
        } else {
            sVGAImageView2.rmdnweqx("voiceroom_music_big.svga");
            sVGAImageView2.ivramyku();
        }
    }

    public static boolean vrahqpbl(VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog, MotionEvent event) {
        cdhnwfbx.ivramyku(event, "event");
        if (((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol.getVisibility() == 0) {
            DraggableMusicPlayerControlView draggableMusicPlayerControlView = ((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol;
            float rawX = event.getRawX();
            float rawY = event.getRawY();
            ConstraintLayout constraintLayout = draggableMusicPlayerControlView.rayksgxt.cmnpsoju;
            Rect rect = draggableMusicPlayerControlView.adhwqgfj;
            constraintLayout.getGlobalVisibleRect(rect);
            if (rect.contains((int) rawX, (int) rawY)) {
                return false;
            }
            if (event.getActionMasked() == 0) {
                voiceRoomFloatingMusicPlayerDialog.vknwsglu(null);
            }
        }
        return true;
    }

    public final void bindData() {
        dkqsgfxu().cmdkheqj.ihpsofjb(Boolean.TRUE);
        ((mykqpfbt) ((BaseDialogFragment) this).mBinding).cmnpsoju.setOnTouchListener(new com.showroom.ui.dialog.music.vmkneqpo(this, 1));
        ((mykqpfbt) ((BaseDialogFragment) this).mBinding).ameqpsol.setListener(new DraggableMusicPlayerControlView.cmnpsoju() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog$initMusicPlayerControl$1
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
                this.vmkneqpo.dkqsgfxu().irdyhqob(musicPlayMode);
            }

            public final void ameqpsol(int i, int i2) {
                this.vmkneqpo.dkqsgfxu().cdhnwfbx(i, i2);
            }

            public final void cmdkheqj() {
                VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog = this.vmkneqpo;
                voiceRoomFloatingMusicPlayerDialog.ircdkpjt();
                voiceRoomFloatingMusicPlayerDialog.vknwsglu(new VoiceRoomFloatingMusicPlayerDialog$initMusicPlayerControl$1$onListClick$1(voiceRoomFloatingMusicPlayerDialog));
            }

            public final void cmnpsoju() {
                this.vmkneqpo.ircdkpjt();
            }

            public final void ikhwpfjl() {
                this.vmkneqpo.ircdkpjt();
            }

            public final boolean irdyhqob(boolean z) {
                VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog = this.vmkneqpo;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) ((VoiceRoomViewModel) voiceRoomFloatingMusicPlayerDialog.ikhwpfjl.getValue()).cdhnwfbx.rayksgxt();
                boolean z2 = rmykpgbtVar != null && rmykpgbtVar.cmnpsoju;
                L.vmkneqpo(voiceRoomFloatingMusicPlayerDialog.rayksgxt, "房间音乐 悬浮播放按钮 isPlay=" + z + ", isOnMic=" + z2);
                if (z2) {
                    voiceRoomFloatingMusicPlayerDialog.dkqsgfxu().rmdnweqx(z);
                    return true;
                }
                ikhwpfjl.vmkneqpo(R.string.voiceroom_toast_opera_after_up_mic);
                return false;
            }

            public final void ivramyku() {
                this.vmkneqpo.vknwsglu(null);
            }

            public final void rayksgxt() {
                VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog = this.vmkneqpo;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) ((VoiceRoomViewModel) voiceRoomFloatingMusicPlayerDialog.ikhwpfjl.getValue()).cdhnwfbx.rayksgxt();
                boolean z = false;
                if (rmykpgbtVar != null && rmykpgbtVar.cmnpsoju) {
                    z = true;
                }
                L.vmkneqpo(voiceRoomFloatingMusicPlayerDialog.rayksgxt, "房间音乐 悬浮上一首 isOnMic=" + z);
                if (z) {
                    voiceRoomFloatingMusicPlayerDialog.dkqsgfxu().vryhnwqf();
                } else {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_toast_opera_after_up_mic);
                }
            }

            public final void vmkneqpo() {
                VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog = this.vmkneqpo;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) ((VoiceRoomViewModel) voiceRoomFloatingMusicPlayerDialog.ikhwpfjl.getValue()).cdhnwfbx.rayksgxt();
                boolean z = false;
                if (rmykpgbtVar != null && rmykpgbtVar.cmnpsoju) {
                    z = true;
                }
                L.vmkneqpo(voiceRoomFloatingMusicPlayerDialog.rayksgxt, "房间音乐 悬浮下一首 isOnMic=" + z);
                if (z) {
                    voiceRoomFloatingMusicPlayerDialog.dkqsgfxu().cmdkheqj();
                } else {
                    ikhwpfjl.vmkneqpo(R.string.voiceroom_toast_opera_after_up_mic);
                }
            }

            public final void vrmdykex() {
                VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog = this.vmkneqpo;
                PopupWindow popupWindow = voiceRoomFloatingMusicPlayerDialog.irdyhqob;
                if (popupWindow == null || !popupWindow.isShowing()) {
                    voiceRoomFloatingMusicPlayerDialog.irmysgfb();
                } else {
                    voiceRoomFloatingMusicPlayerDialog.ircdkpjt();
                }
            }
        });
        ((mykqpfbt) ((BaseDialogFragment) this).mBinding).cmnpsoju.post(new cmdkheqj(this, 3));
    }

    public final void dismiss() {
        ircdkpjt();
        super/*androidx.fragment.app.DialogFragment*/.dismiss();
    }

    public final void dismissAllowingStateLoss() {
        ircdkpjt();
        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
    }

    public final VoiceRoomPlayMusicViewModel dkqsgfxu() {
        return (VoiceRoomPlayMusicViewModel) this.vrmdykex.getValue();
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
        FrameLayout frameLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_floating_music_player, viewGroup, false);
        FrameLayout frameLayout = frameLayoutInflate;
        DraggableMusicPlayerControlView draggableMusicPlayerControlViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.music_player_control_view, frameLayoutInflate);
        if (draggableMusicPlayerControlViewIcdkqoxt != null) {
            return new mykqpfbt(frameLayout, frameLayout, draggableMusicPlayerControlViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(frameLayoutInflate.getResources().getResourceName(R.id.music_player_control_view)));
    }

    public final void ircdkpjt() {
        PopupWindow popupWindow = this.irdyhqob;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.irdyhqob = null;
    }

    public final void irmysgfb() {
        ImageView imageView = ((mykqpfbt) ((BaseDialogFragment) this).mBinding).ameqpsol.rayksgxt.ivramyku;
        int i = (int) (38 * getResources().getDisplayMetrics().density);
        int i2 = (int) (116 * getResources().getDisplayMetrics().density);
        View view = this.cmdkheqj;
        if (view == null) {
            Context contextRequireContext = requireContext();
            cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            View ameqpsolVar = new com.example.common.widget.musiccontrol.ameqpsol(contextRequireContext, (AttributeSet) null, 0, 0, 14, (rmykpgbt) null);
            ameqpsolVar.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
            ameqpsolVar.setOnValueChangeListener(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog$getOrCreateVolumePopupContainer$popupView$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Integer num) {
                    this.rayksgxt.dkqsgfxu().rachnptu(((Number) num).intValue());
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
            this.cmdkheqj = ameqpsolVar;
            view = ameqpsolVar;
        }
        LinearLayout linearLayout = this.rmdnweqx;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(requireContext());
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            linearLayout.addView(view);
            this.rmdnweqx = linearLayout;
        }
        PopupWindow popupWindow = this.irdyhqob;
        if (popupWindow == null) {
            popupWindow = new PopupWindow(linearLayout, -2, -2, true);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setTouchable(true);
            popupWindow.setFocusable(true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent, (Resources.Theme) null)));
            popupWindow.setElevation(1.0f);
            popupWindow.setOnDismissListener(new com.showroom.ui.dialog.music.cmnpsoju(this, 5));
            this.irdyhqob = popupWindow;
        }
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar2 = this.cmdkheqj;
        if (ameqpsolVar2 == null) {
            return;
        }
        com.voiceroom.bean.cmdkheqj cmdkheqjVar = (com.voiceroom.bean.cmdkheqj) dkqsgfxu().vrmdykex.rayksgxt();
        ameqpsolVar2.setVolumeValue(cmdkheqjVar != null ? cmdkheqjVar.rayksgxt : 0);
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar3 = this.cmdkheqj;
        if (ameqpsolVar3 == null) {
            return;
        }
        ameqpsolVar3.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int width = (imageView.getWidth() - linearLayout.getMeasuredWidth()) / 2;
        int i3 = -(linearLayout.getMeasuredHeight() + imageView.getHeight() + ((int) (this.ivramyku * getResources().getDisplayMetrics().density)));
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

    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst viewLifecycleOwner) {
        cdhnwfbx.adhwqgfj(viewLifecycleOwner, "viewLifecycleOwner");
        dkqsgfxu().vrmdykex.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.cmdkheqj, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.cmdkheqj cmdkheqjVar) {
                DraggableMusicPlayerControlView.PlayModeUi playModeUi;
                com.voiceroom.bean.cmdkheqj cmdkheqjVar2 = cmdkheqjVar;
                VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog = VoiceRoomFloatingMusicPlayerDialog.this;
                DraggableMusicPlayerControlView draggableMusicPlayerControlView = ((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol;
                MusicMediaPlayerState musicMediaPlayerState = cmdkheqjVar2.cmnpsoju;
                MusicMediaPlayerState musicMediaPlayerState2 = MusicMediaPlayerState.ivramyku;
                draggableMusicPlayerControlView.setPlayStatus(musicMediaPlayerState == musicMediaPlayerState2);
                DraggableMusicPlayerControlView draggableMusicPlayerControlView2 = ((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol;
                int iOrdinal = cmdkheqjVar2.ivramyku.ordinal();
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
                ((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol.setVolumeIcon(cmdkheqjVar2.rayksgxt);
                com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar = voiceRoomFloatingMusicPlayerDialog.cmdkheqj;
                if (ameqpsolVar != null) {
                    ameqpsolVar.setVolumeValue(cmdkheqjVar2.rayksgxt);
                }
                DraggableMusicPlayerControlView draggableMusicPlayerControlView3 = ((mykqpfbt) ((BaseDialogFragment) voiceRoomFloatingMusicPlayerDialog).mBinding).ameqpsol;
                rmdnweqx rmdnweqxVar = cmdkheqjVar2.ameqpsol;
                draggableMusicPlayerControlView3.ameqpsol(rmdnweqxVar.vmkneqpo, rmdnweqxVar.cmnpsoju);
                VoiceRoomFloatingMusicPlayerDialog.vcdkgjlt(voiceRoomFloatingMusicPlayerDialog, cmdkheqjVar2.cmnpsoju == musicMediaPlayerState2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().irdyhqob.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<rmdnweqx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rmdnweqx rmdnweqxVar) {
                rmdnweqx rmdnweqxVar2 = rmdnweqxVar;
                ((mykqpfbt) ((BaseDialogFragment) VoiceRoomFloatingMusicPlayerDialog.this).mBinding).ameqpsol.ameqpsol(rmdnweqxVar2.vmkneqpo, rmdnweqxVar2.cmnpsoju);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().cmdkheqj.adhwqgfj(viewLifecycleOwner, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (!cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    VoiceRoomFloatingMusicPlayerDialog.this.vknwsglu(null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void vknwsglu(final irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar) {
        Window window;
        View decorView;
        if (this.rmykpgbt) {
            return;
        }
        this.rmykpgbt = true;
        ircdkpjt();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (decorView = window.getDecorView()) != null && decorView.isAttachedToWindow()) {
            ((mykqpfbt) ((BaseDialogFragment) this).mBinding).ameqpsol.cmnpsoju(new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomFloatingMusicPlayerDialog$dismissWithFadeAnim$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // irckwqgf.vmkneqpo
                public final kotlin.cdhnwfbx invoke() {
                    VoiceRoomFloatingMusicPlayerDialog voiceRoomFloatingMusicPlayerDialog = this.rayksgxt;
                    if (voiceRoomFloatingMusicPlayerDialog.isAdded()) {
                        voiceRoomFloatingMusicPlayerDialog.dismissAllowingStateLoss();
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
            ((VoiceRoomFloatingMusicPlayerDialog$initMusicPlayerControl$1$onListClick$1) vmkneqpoVar).invoke();
        }
    }
}