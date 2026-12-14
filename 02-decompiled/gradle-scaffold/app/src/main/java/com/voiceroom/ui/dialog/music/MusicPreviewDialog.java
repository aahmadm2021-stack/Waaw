package com.voiceroom.ui.dialog.music;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import cmyqfblx.cmdkheqj;
import cmyqfblx.vryhnwqf;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.media.PlayState;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.musiccontrol.MusicPlayMode;
import com.example.common.widget.musiccontrol.MusicPlayerControlView;
import com.voiceroom.ui.viewmodel.SelectLocalMusicViewModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.rachnptu;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import kotlin.random.Random;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.ichnqpsf;

public final class MusicPreviewDialog extends BaseDialogFragment<ichnqpsf> {
    public boolean adhwqgfj;
    public PopupWindow ikhwpfjl;
    public LinearLayout irdyhqob;
    public com.example.common.widget.musiccontrol.ameqpsol vrmdykex;
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SelectLocalMusicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.music.MusicPreviewDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.music.MusicPreviewDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final int ivramyku = 38;
    public final vmkneqpo cmdkheqj = new vmkneqpo();

    public static final class vmkneqpo implements MusicPlayerControlView.vmkneqpo {
        public vmkneqpo() {
        }

        public final void adhwqgfj(MusicPlayMode playMode) {
            cdhnwfbx.adhwqgfj(playMode, "playMode");
            MusicPreviewDialog.this.mdkepoxu().ihpsofjb = playMode;
        }

        public final void ameqpsol(long j) {
            ((ichnqpsf) ((BaseDialogFragment) MusicPreviewDialog.this).mBinding).ameqpsol.vmkneqpo(0L, j);
        }

        public final boolean cmnpsoju(boolean z) {
            PlayState playState = PlayState.vrmdykex;
            if (z) {
                MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
                musicPreviewDialog.vcdkgjlt();
                ivramyku.vmkneqpo vmkneqpoVar = ivramyku.vrmdykex;
                int iOrdinal = vmkneqpoVar.vmkneqpo().ameqpsol.ordinal();
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        musicPreviewDialog.vknwsglu(musicPreviewDialog.mdkepoxu().adhwqgfj());
                    } else {
                        ivramyku ivramykuVarVmkneqpo = vmkneqpoVar.vmkneqpo();
                        MediaPlayer mediaPlayer = ivramykuVarVmkneqpo.vmkneqpo;
                        if (mediaPlayer != null && ivramykuVarVmkneqpo.ameqpsol == playState) {
                            mediaPlayer.start();
                            ivramykuVarVmkneqpo.ameqpsol(PlayState.ikhwpfjl);
                            if (!ivramykuVarVmkneqpo.adhwqgfj) {
                                ivramykuVarVmkneqpo.adhwqgfj = true;
                                ivramykuVarVmkneqpo.ivramyku.post(ivramykuVarVmkneqpo.ikhwpfjl);
                            }
                        }
                    }
                }
            } else {
                ivramyku ivramykuVarVmkneqpo2 = ivramyku.vrmdykex.vmkneqpo();
                MediaPlayer mediaPlayer2 = ivramykuVarVmkneqpo2.vmkneqpo;
                if (mediaPlayer2 != null && mediaPlayer2.isPlaying()) {
                    mediaPlayer2.pause();
                    ivramykuVarVmkneqpo2.ameqpsol(playState);
                    ivramykuVarVmkneqpo2.adhwqgfj = false;
                    ivramykuVarVmkneqpo2.ivramyku.removeCallbacks(ivramykuVarVmkneqpo2.ikhwpfjl);
                }
            }
            return true;
        }

        public final void ikhwpfjl() {
            rcmynsbx.vmkneqpo vmkneqpoVarAdhwqgfj;
            MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
            SelectLocalMusicViewModel selectLocalMusicViewModelMdkepoxu = musicPreviewDialog.mdkepoxu();
            List<com.example.common.utils.pictureSelector.ivramyku> listIkhwpfjl = selectLocalMusicViewModelMdkepoxu.ikhwpfjl();
            if (listIkhwpfjl.isEmpty()) {
                vmkneqpoVarAdhwqgfj = null;
            } else {
                int i = selectLocalMusicViewModelMdkepoxu.vryhnwqf;
                selectLocalMusicViewModelMdkepoxu.vryhnwqf = i <= 0 ? rachnptu.ivramyku(listIkhwpfjl) : i - 1;
                vmkneqpoVarAdhwqgfj = selectLocalMusicViewModelMdkepoxu.adhwqgfj();
            }
            musicPreviewDialog.vknwsglu(vmkneqpoVarAdhwqgfj);
        }

        public final void ivramyku() {
            MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
            PopupWindow popupWindow = musicPreviewDialog.ikhwpfjl;
            if (popupWindow == null || !popupWindow.isShowing()) {
                musicPreviewDialog.dkqsgfxu();
            } else {
                musicPreviewDialog.vcdkgjlt();
            }
        }

        public final void onCompletion() throws NoSuchElementException {
            rcmynsbx.vmkneqpo vmkneqpoVarAdhwqgfj;
            MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
            SelectLocalMusicViewModel selectLocalMusicViewModelMdkepoxu = musicPreviewDialog.mdkepoxu();
            Collection collectionIkhwpfjl = selectLocalMusicViewModelMdkepoxu.ikhwpfjl();
            if (collectionIkhwpfjl.isEmpty()) {
                vmkneqpoVarAdhwqgfj = null;
            } else {
                int iOrdinal = selectLocalMusicViewModelMdkepoxu.ihpsofjb.ordinal();
                if (iOrdinal == 0) {
                    selectLocalMusicViewModelMdkepoxu.vryhnwqf = (selectLocalMusicViewModelMdkepoxu.vryhnwqf + 1) % collectionIkhwpfjl.size();
                } else if (iOrdinal == 1) {
                    cmdkheqj cmdkheqjVarRayksgxt = rachnptu.rayksgxt(collectionIkhwpfjl);
                    Random.Default random = Random.rayksgxt;
                    cdhnwfbx.adhwqgfj(random, "random");
                    try {
                        selectLocalMusicViewModelMdkepoxu.vryhnwqf = rayknepf.vmkneqpo.imynwpfb(random, cmdkheqjVarRayksgxt);
                    } catch (IllegalArgumentException e) {
                        throw new NoSuchElementException(e.getMessage());
                    }
                }
                vmkneqpoVarAdhwqgfj = selectLocalMusicViewModelMdkepoxu.adhwqgfj();
            }
            musicPreviewDialog.vknwsglu(vmkneqpoVarAdhwqgfj);
        }

        public final void onError(String error) {
            cdhnwfbx.adhwqgfj(error, "error");
            Log.e("音乐", "音乐预览失败 ".concat(error));
            MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
            if (!musicPreviewDialog.isAdded() || musicPreviewDialog.getView() == null) {
                return;
            }
            MusicPreviewDialog.iadhwegf(musicPreviewDialog, false);
            musicPreviewDialog.vcdkgjlt();
            ikhwpfjl.vmkneqpo(R.string.voiceroom_text_music_play_failed);
        }

        public final void onProgressUpdate(long j, long j2) {
            MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
            if (!musicPreviewDialog.isAdded() || musicPreviewDialog.getView() == null) {
                return;
            }
            ((ichnqpsf) ((BaseDialogFragment) musicPreviewDialog).mBinding).ameqpsol.vmkneqpo(j, j2);
        }

        public final void rayksgxt(PlayState playState) {
            MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
            if (!musicPreviewDialog.isAdded() || musicPreviewDialog.getView() == null) {
                return;
            }
            int iOrdinal = playState.ordinal();
            if (iOrdinal == 3) {
                MusicPreviewDialog.iadhwegf(musicPreviewDialog, true);
            } else if (iOrdinal != 4) {
                MusicPreviewDialog.iadhwegf(musicPreviewDialog, false);
            } else {
                MusicPreviewDialog.iadhwegf(musicPreviewDialog, false);
            }
        }

        public final void vmkneqpo(int i, int i2) {
            if (i2 <= 0) {
                return;
            }
            MusicPreviewDialog.this.vcdkgjlt();
            ivramyku ivramykuVarVmkneqpo = ivramyku.vrmdykex.vmkneqpo();
            long j = i;
            MediaPlayer mediaPlayer = ivramykuVarVmkneqpo.vmkneqpo;
            if (mediaPlayer != null) {
                PlayState playState = ivramykuVarVmkneqpo.ameqpsol;
                if (playState == PlayState.ikhwpfjl || playState == PlayState.vrmdykex) {
                    try {
                        mediaPlayer.seekTo((int) j);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        public final void vrmdykex() {
            rcmynsbx.vmkneqpo vmkneqpoVarAdhwqgfj;
            MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
            SelectLocalMusicViewModel selectLocalMusicViewModelMdkepoxu = musicPreviewDialog.mdkepoxu();
            List<com.example.common.utils.pictureSelector.ivramyku> listIkhwpfjl = selectLocalMusicViewModelMdkepoxu.ikhwpfjl();
            if (listIkhwpfjl.isEmpty()) {
                vmkneqpoVarAdhwqgfj = null;
            } else {
                selectLocalMusicViewModelMdkepoxu.vryhnwqf = (selectLocalMusicViewModelMdkepoxu.vryhnwqf + 1) % listIkhwpfjl.size();
                vmkneqpoVarAdhwqgfj = selectLocalMusicViewModelMdkepoxu.adhwqgfj();
            }
            musicPreviewDialog.vknwsglu(vmkneqpoVarAdhwqgfj);
        }
    }

    public static final void iadhwegf(MusicPreviewDialog musicPreviewDialog, boolean z) {
        ((ichnqpsf) ((BaseDialogFragment) musicPreviewDialog).mBinding).ameqpsol.setPlayStatus(z);
        if (!z) {
            ((ichnqpsf) ((BaseDialogFragment) musicPreviewDialog).mBinding).cmnpsoju.vrmdykex();
        } else {
            ((ichnqpsf) ((BaseDialogFragment) musicPreviewDialog).mBinding).cmnpsoju.rmdnweqx("voiceroom_music_big.svga");
            ((ichnqpsf) ((BaseDialogFragment) musicPreviewDialog).mBinding).cmnpsoju.ivramyku();
        }
    }

    public final void bindData() {
        if (mdkepoxu().rmdnweqx.isEmpty()) {
            ikhwpfjl.vmkneqpo(R.string.voiceroom_text_please_select);
            super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
            return;
        }
        mdkepoxu().vryhnwqf = 0;
        MusicPlayerControlView musicPlayerControlView = ((ichnqpsf) ((BaseDialogFragment) this).mBinding).ameqpsol;
        vmkneqpo listener = this.cmdkheqj;
        musicPlayerControlView.setMusicPlayerListener(listener);
        ((ichnqpsf) ((BaseDialogFragment) this).mBinding).ameqpsol.setPlayMode(mdkepoxu().ihpsofjb);
        ((ichnqpsf) ((BaseDialogFragment) this).mBinding).ameqpsol.setVolumeValue(mdkepoxu().vrdkhpbx);
        ivramyku ivramykuVarVmkneqpo = ivramyku.vrmdykex.vmkneqpo();
        cdhnwfbx.adhwqgfj(listener, "listener");
        ArrayList arrayList = ivramykuVarVmkneqpo.rayksgxt;
        if (!arrayList.contains(listener)) {
            arrayList.add(listener);
        }
        vknwsglu(mdkepoxu().adhwqgfj());
    }

    public final void dismissAllowingStateLoss() {
        if (this.adhwqgfj) {
            return;
        }
        this.adhwqgfj = true;
        vcdkgjlt();
        ivramyku.vmkneqpo vmkneqpoVar = ivramyku.vrmdykex;
        ivramyku ivramykuVarVmkneqpo = vmkneqpoVar.vmkneqpo();
        vmkneqpo listener = this.cmdkheqj;
        cdhnwfbx.adhwqgfj(listener, "listener");
        ivramykuVarVmkneqpo.rayksgxt.remove(listener);
        vmkneqpoVar.vmkneqpo().cmnpsoju();
        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
    }

    public final void dkqsgfxu() {
        ImageView imageView = ((ichnqpsf) ((BaseDialogFragment) this).mBinding).ameqpsol.ivramyku.ikhwpfjl;
        int i = (int) (38 * getResources().getDisplayMetrics().density);
        int i2 = (int) (116 * getResources().getDisplayMetrics().density);
        View view = this.vrmdykex;
        if (view == null) {
            Context contextRequireContext = requireContext();
            cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            View ameqpsolVar = new com.example.common.widget.musiccontrol.ameqpsol(contextRequireContext, (AttributeSet) null, 0, 0, 14, (rmykpgbt) null);
            ameqpsolVar.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
            ameqpsolVar.setOnValueChangeListener(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.MusicPreviewDialog$getOrCreateVolumePopupContainer$popupView$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Integer num) {
                    int iIntValue = ((Number) num).intValue();
                    MusicPreviewDialog musicPreviewDialog = MusicPreviewDialog.this;
                    musicPreviewDialog.mdkepoxu().vrdkhpbx = iIntValue;
                    ivramyku ivramykuVarVmkneqpo = ivramyku.vrmdykex.vmkneqpo();
                    float fVmkneqpo = vryhnwqf.vmkneqpo(iIntValue / 100.0f, 0.0f, 1.0f);
                    MediaPlayer mediaPlayer = ivramykuVarVmkneqpo.vmkneqpo;
                    if (mediaPlayer != null) {
                        mediaPlayer.setVolume(fVmkneqpo, fVmkneqpo);
                    }
                    ((ichnqpsf) ((BaseDialogFragment) musicPreviewDialog).mBinding).ameqpsol.setVolumeValue(iIntValue);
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
            popupWindow.setOnDismissListener(new com.showroom.ui.dialog.music.cmnpsoju(this, 4));
            this.ikhwpfjl = popupWindow;
        }
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar2 = this.vrmdykex;
        if (ameqpsolVar2 == null) {
            return;
        }
        ameqpsolVar2.setVolumeValue(mdkepoxu().vrdkhpbx);
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar3 = this.vrmdykex;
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

    public final int getDialogAnimations() {
        return R.style.VoiceRoomMusicPreviewDialogStyle;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_preview_music, (ViewGroup) null, false);
        int i = R.id.music_disc_view_svga;
        SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.music_disc_view_svga, constraintLayoutInflate);
        if (sVGAImageView2Icdkqoxt != null) {
            i = R.id.music_player_control_view;
            MusicPlayerControlView musicPlayerControlViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.music_player_control_view, constraintLayoutInflate);
            if (musicPlayerControlViewIcdkqoxt != null) {
                return new ichnqpsf(constraintLayoutInflate, sVGAImageView2Icdkqoxt, musicPlayerControlViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final SelectLocalMusicViewModel mdkepoxu() {
        return (SelectLocalMusicViewModel) this.rayksgxt.getValue();
    }

    public final void onDestroyView() {
        vcdkgjlt();
        ivramyku.vmkneqpo vmkneqpoVar = ivramyku.vrmdykex;
        ivramyku ivramykuVarVmkneqpo = vmkneqpoVar.vmkneqpo();
        vmkneqpo listener = this.cmdkheqj;
        cdhnwfbx.adhwqgfj(listener, "listener");
        ivramykuVarVmkneqpo.rayksgxt.remove(listener);
        vmkneqpoVar.vmkneqpo().cmnpsoju();
        super.onDestroyView();
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final void vcdkgjlt() {
        PopupWindow popupWindow = this.ikhwpfjl;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.ikhwpfjl = null;
    }

    public final void vknwsglu(rcmynsbx.vmkneqpo vmkneqpoVar) {
        PlayState playState;
        PlayState playState2;
        if (vmkneqpoVar == null) {
            vcdkgjlt();
            ikhwpfjl.vmkneqpo(R.string.voiceroom_text_music_play_failed);
            return;
        }
        final ivramyku ivramykuVarVmkneqpo = ivramyku.vrmdykex.vmkneqpo();
        float fVmkneqpo = vryhnwqf.vmkneqpo(mdkepoxu().vrdkhpbx / 100.0f, 0.0f, 1.0f);
        MediaPlayer mediaPlayer = ivramykuVarVmkneqpo.vmkneqpo;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(fVmkneqpo, fVmkneqpo);
        }
        PlayState playState3 = PlayState.rmdnweqx;
        String str = vmkneqpoVar.rayksgxt;
        try {
            rcmynsbx.vmkneqpo vmkneqpoVar2 = ivramykuVarVmkneqpo.cmnpsoju;
            if (cdhnwfbx.vmkneqpo(vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo : null, vmkneqpoVar.vmkneqpo) && (playState = ivramykuVarVmkneqpo.ameqpsol) == (playState2 = PlayState.vrmdykex)) {
                MediaPlayer mediaPlayer2 = ivramykuVarVmkneqpo.vmkneqpo;
                if (mediaPlayer2 == null || playState != playState2) {
                    return;
                }
                mediaPlayer2.start();
                ivramykuVarVmkneqpo.ameqpsol(PlayState.ikhwpfjl);
                if (ivramykuVarVmkneqpo.adhwqgfj) {
                    return;
                }
                ivramykuVarVmkneqpo.adhwqgfj = true;
                ivramykuVarVmkneqpo.ivramyku.post(ivramykuVarVmkneqpo.ikhwpfjl);
                return;
            }
            ivramykuVarVmkneqpo.cmnpsoju();
            ivramykuVarVmkneqpo.cmnpsoju = vmkneqpoVar;
            ivramykuVarVmkneqpo.ameqpsol(PlayState.ivramyku);
            MediaPlayer mediaPlayer3 = new MediaPlayer();
            mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
            if (kotlin.text.rachnptu.ircmdwst(str, "content://", false)) {
                adkhejbu.vmkneqpo.rayksgxt.getClass();
                mediaPlayer3.setDataSource(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), Uri.parse(str));
            } else if (vmkneqpoVar.ivramyku) {
                mediaPlayer3.setDataSource(str);
            } else {
                mediaPlayer3.setDataSource(str);
            }
            mediaPlayer3.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.voiceroom.ui.dialog.music.vmkneqpo
                public final void onPrepared(MediaPlayer mediaPlayer4) {
                    ivramyku.vmkneqpo vmkneqpoVar3 = ivramyku.vrmdykex;
                    ivramyku ivramykuVar = ivramykuVarVmkneqpo;
                    ivramykuVar.ameqpsol(PlayState.adhwqgfj);
                    long duration = mediaPlayer4.getDuration();
                    Iterator it = ivramykuVar.rayksgxt.iterator();
                    while (it.hasNext()) {
                        ((MusicPlayerControlView.vmkneqpo) it.next()).ameqpsol(duration);
                    }
                    mediaPlayer4.start();
                    ivramykuVar.ameqpsol(PlayState.ikhwpfjl);
                    if (ivramykuVar.adhwqgfj) {
                        return;
                    }
                    ivramykuVar.adhwqgfj = true;
                    ivramykuVar.ivramyku.post(ivramykuVar.ikhwpfjl);
                }
            });
            mediaPlayer3.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.voiceroom.ui.dialog.music.cmnpsoju
                public final void onCompletion(MediaPlayer mediaPlayer4) {
                    ivramyku.vmkneqpo vmkneqpoVar3 = ivramyku.vrmdykex;
                    ivramyku ivramykuVar = ivramykuVarVmkneqpo;
                    ivramykuVar.ameqpsol(PlayState.cmdkheqj);
                    ivramykuVar.adhwqgfj = false;
                    ivramykuVar.ivramyku.removeCallbacks(ivramykuVar.ikhwpfjl);
                    Iterator it = ivramykuVar.rayksgxt.iterator();
                    while (it.hasNext()) {
                        ((MusicPlayerControlView.vmkneqpo) it.next()).onCompletion();
                    }
                }
            });
            mediaPlayer3.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.voiceroom.ui.dialog.music.ameqpsol
                public final boolean onError(MediaPlayer mediaPlayer4, int i, int i2) {
                    ivramyku.vmkneqpo vmkneqpoVar3 = ivramyku.vrmdykex;
                    ivramyku ivramykuVar = ivramykuVarVmkneqpo;
                    String strIvramyku = ivdykwfb.cmnpsoju.ivramyku(i, i2, "MediaPlayer error: what=", ", extra=");
                    ivramykuVar.ameqpsol(PlayState.rmdnweqx);
                    ivramykuVar.adhwqgfj = false;
                    ivramykuVar.ivramyku.removeCallbacks(ivramykuVar.ikhwpfjl);
                    ivramykuVar.vmkneqpo(strIvramyku);
                    return true;
                }
            });
            mediaPlayer3.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: com.voiceroom.ui.dialog.music.rayksgxt
                public final void onBufferingUpdate(MediaPlayer mediaPlayer4, int i) {
                    ivramyku.vmkneqpo vmkneqpoVar3 = ivramyku.vrmdykex;
                    Iterator it = ivramykuVarVmkneqpo.rayksgxt.iterator();
                    while (it.hasNext()) {
                        ((MusicPlayerControlView.vmkneqpo) it.next()).getClass();
                    }
                }
            });
            mediaPlayer3.prepareAsync();
            ivramykuVarVmkneqpo.vmkneqpo = mediaPlayer3;
        } catch (IOException e) {
            ivramykuVarVmkneqpo.ameqpsol(playState3);
            ivramykuVarVmkneqpo.vmkneqpo("Failed to load music: " + e.getMessage());
        } catch (Exception e2) {
            ivramykuVarVmkneqpo.ameqpsol(playState3);
            ivramykuVarVmkneqpo.vmkneqpo("Unexpected error: " + e2.getMessage());
        }
    }
}