package com.showroom.ui.dialog.music;

import com.bufallobill.pikatburungributmerdu.R;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.irdyhqob;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.media.PlayState;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.widget.FadeEdgeRecyclerView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.musiccontrol.MusicPlayMode;
import com.example.common.widget.musiccontrol.MusicPlayerControlView;
import com.showroom.bean.SRMusicMediaPlayerState;
import com.showroom.bean.SRMusicPlayerStatusBean;
import com.showroom.bean.SRMusicProgressBean;
import com.showroom.ui.adapter.SRMusicPlayerListAdapter;
import com.showroom.ui.viewmodel.showroom.SRMusicPlayerViewModel;
import dykhpgtu.rmkwqpsb;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.rmykpgbt;
import kotlinx.coroutines.iramdesf;
import vadkhwpg.ikhwpfjl;

public final class SRPlayMusicDialog extends BaseDialogFragment<rmkwqpsb> {
    public boolean cmdkheqj;
    public FragmentManager ihpsofjb;
    public PopupWindow ikhwpfjl;
    public LinearLayout irdyhqob;
    public boolean rmykpgbt;
    public com.example.common.widget.musiccontrol.ameqpsol vrmdykex;
    public final int rayksgxt = 38;
    public final ameqpsol ivramyku = new ameqpsol(this);
    public final SRMusicPlayerListAdapter adhwqgfj = new SRMusicPlayerListAdapter(null, true);
    public boolean rmdnweqx = true;

    public static final class ameqpsol implements kotlin.rayksgxt<SRMusicPlayerViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public SRMusicPlayerViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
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

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final void iadhwegf(SRPlayMusicDialog sRPlayMusicDialog, boolean z) {
        if (!z) {
            ((rmkwqpsb) ((BaseDialogFragment) sRPlayMusicDialog).mBinding).cmnpsoju.vrmdykex();
        } else {
            ((rmkwqpsb) ((BaseDialogFragment) sRPlayMusicDialog).mBinding).cmnpsoju.rmdnweqx("voiceroom_music_big.svga");
            ((rmkwqpsb) ((BaseDialogFragment) sRPlayMusicDialog).mBinding).cmnpsoju.ivramyku();
        }
    }

    public final void bindData() throws NullPointerException {
        vcdkgjlt().ihpsofjb();
        ((rmkwqpsb) ((BaseDialogFragment) this).mBinding).rayksgxt.setLayoutManager(new LinearLayoutManager(requireActivity()));
        FadeEdgeRecyclerView fadeEdgeRecyclerView = ((rmkwqpsb) ((BaseDialogFragment) this).mBinding).rayksgxt;
        SRMusicPlayerListAdapter sRMusicPlayerListAdapter = this.adhwqgfj;
        fadeEdgeRecyclerView.setAdapter(sRMusicPlayerListAdapter);
        vcdkgjlt().ivramyku.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends vayheslt.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRPlayMusicDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vayheslt.vmkneqpo> list) {
                List<? extends vayheslt.vmkneqpo> list2 = list;
                SRPlayMusicDialog sRPlayMusicDialog = SRPlayMusicDialog.this;
                SRMusicPlayerListAdapter sRMusicPlayerListAdapter2 = sRPlayMusicDialog.adhwqgfj;
                sRMusicPlayerListAdapter2.vmnepjlt(list2);
                Collection collection = (Collection) list2;
                if ((collection == null || collection.isEmpty()) && ((com.chad.library.adapter.base.vmkneqpo) sRMusicPlayerListAdapter2).myweqsfj == null) {
                    sRMusicPlayerListAdapter2.rweobxtu(((rmkwqpsb) ((BaseDialogFragment) sRPlayMusicDialog).mBinding).rayksgxt, R.layout.view_empty);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().adhwqgfj.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new irckwqgf.rmykpgbt<SRMusicPlayerStatusBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRPlayMusicDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRMusicPlayerStatusBean sRMusicPlayerStatusBean) {
                SRMusicPlayerStatusBean sRMusicPlayerStatusBean2 = sRMusicPlayerStatusBean;
                SRPlayMusicDialog sRPlayMusicDialog = SRPlayMusicDialog.this;
                MusicPlayerControlView musicPlayerControlView = ((rmkwqpsb) ((BaseDialogFragment) sRPlayMusicDialog).mBinding).ameqpsol;
                musicPlayerControlView.setPlayMode(sRMusicPlayerStatusBean2.getPlayerMode());
                SRMusicMediaPlayerState playStatus = sRMusicPlayerStatusBean2.getPlayStatus();
                SRMusicMediaPlayerState sRMusicMediaPlayerState = SRMusicMediaPlayerState.PLAYING;
                musicPlayerControlView.setPlayStatus(playStatus == sRMusicMediaPlayerState);
                musicPlayerControlView.setMusicDiscViewStatus(sRMusicPlayerStatusBean2.getPlayStatus() == sRMusicMediaPlayerState);
                musicPlayerControlView.setVolumeValue(sRMusicPlayerStatusBean2.getVolumeValue());
                musicPlayerControlView.vmkneqpo(sRMusicPlayerStatusBean2.getMusicProgress().getCurrentTime(), sRMusicPlayerStatusBean2.getMusicProgress().getTotalTime());
                com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar = sRPlayMusicDialog.vrmdykex;
                if (ameqpsolVar != null) {
                    ameqpsolVar.setVolumeValue(sRMusicPlayerStatusBean2.getVolumeValue());
                }
                SRMusicPlayerListAdapter sRMusicPlayerListAdapter2 = sRPlayMusicDialog.adhwqgfj;
                sRMusicPlayerListAdapter2.iramdesf = sRMusicPlayerStatusBean2;
                sRMusicPlayerListAdapter2.notifyDataSetChanged();
                SRPlayMusicDialog.iadhwegf(sRPlayMusicDialog, sRMusicPlayerStatusBean2.getPlayStatus() == sRMusicMediaPlayerState);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().ikhwpfjl.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new irckwqgf.rmykpgbt<SRMusicProgressBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRPlayMusicDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRMusicProgressBean sRMusicProgressBean) {
                SRMusicProgressBean sRMusicProgressBean2 = sRMusicProgressBean;
                ((rmkwqpsb) ((BaseDialogFragment) SRPlayMusicDialog.this).mBinding).ameqpsol.vmkneqpo(sRMusicProgressBean2.getCurrentTime(), sRMusicProgressBean2.getTotalTime());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().vrmdykex.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRPlayMusicDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                SRPlayMusicDialog sRPlayMusicDialog = SRPlayMusicDialog.this;
                SRMusicPlayerListAdapter sRMusicPlayerListAdapter2 = sRPlayMusicDialog.adhwqgfj;
                Boolean bool3 = Boolean.TRUE;
                sRMusicPlayerListAdapter2.idynwqps = cdhnwfbx.vmkneqpo(bool2, bool3);
                sRPlayMusicDialog.adhwqgfj.notifyDataSetChanged();
                if (!cdhnwfbx.vmkneqpo(bool2, bool3)) {
                    sRPlayMusicDialog.mdkepoxu(false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((rmkwqpsb) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRPlayMusicDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRPlayMusicDialog.this.vknwsglu();
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/select_local_music").navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) sRMusicPlayerListAdapter).rmdnweqx = new rayksgxt(this);
        ((rmkwqpsb) ((BaseDialogFragment) this).mBinding).ameqpsol.setMusicPlayerListener(new vmkneqpo());
        ikhwpfjl ikhwpfjlVarVmkneqpo = new cykhqpso.vmkneqpo((Fragment) this).vmkneqpo(Build.VERSION.SDK_INT >= 33 ? kotlin.collections.cdhnwfbx.cmnpsoju("android.permission.READ_MEDIA_AUDIO") : kotlin.collections.cdhnwfbx.cmnpsoju("android.permission.READ_EXTERNAL_STORAGE"));
        rayksgxt rayksgxtVar = new rayksgxt(this);
        kotlin.rayksgxt rayksgxtVar2 = PermissionXExtKt.vmkneqpo;
        PermissionXExtKt.ameqpsol(ikhwpfjlVarVmkneqpo, EmptySet.rayksgxt, rayksgxtVar);
    }

    public final void dismiss() {
        mdkepoxu(true);
    }

    public final void dismissAllowingStateLoss() {
        mdkepoxu(true);
    }

    public final void dkqsgfxu() {
        vknwsglu();
        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_play_music, viewGroup, false);
        int i = R.id.bg_blur_view;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_blur_view, constraintLayoutInflate) != null) {
            i = R.id.music_disc_view_svga;
            SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.music_disc_view_svga, constraintLayoutInflate);
            if (sVGAImageView2Icdkqoxt != null) {
                i = R.id.music_player_control_view;
                MusicPlayerControlView musicPlayerControlViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.music_player_control_view, constraintLayoutInflate);
                if (musicPlayerControlViewIcdkqoxt != null) {
                    i = R.id.rv_music;
                    FadeEdgeRecyclerView fadeEdgeRecyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_music, constraintLayoutInflate);
                    if (fadeEdgeRecyclerViewIcdkqoxt != null) {
                        i = R.id.tv_add_music;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_add_music, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_title;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                i = R.id.v_line;
                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_line, constraintLayoutInflate);
                                if (viewIcdkqoxt != null) {
                                    return new rmkwqpsb(constraintLayoutInflate, sVGAImageView2Icdkqoxt, musicPlayerControlViewIcdkqoxt, fadeEdgeRecyclerViewIcdkqoxt, textViewIcdkqoxt, viewIcdkqoxt);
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

    public final void ircdkpjt() {
        ImageView imageView = ((rmkwqpsb) ((BaseDialogFragment) this).mBinding).ameqpsol.ivramyku.ikhwpfjl;
        int i = (int) (38 * getResources().getDisplayMetrics().density);
        int i2 = (int) (116 * getResources().getDisplayMetrics().density);
        View view = this.vrmdykex;
        if (view == null) {
            Context contextRequireContext = requireContext();
            cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            View ameqpsolVar = new com.example.common.widget.musiccontrol.ameqpsol(contextRequireContext, (AttributeSet) null, 0, 0, 14, (rmykpgbt) null);
            ameqpsolVar.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
            ameqpsolVar.setOnValueChangeListener(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.music.SRPlayMusicDialog$getOrCreateVolumePopupContainer$popupView$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Integer num) {
                    this.rayksgxt.vcdkgjlt().vryhnwqf(((Number) num).intValue());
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
            popupWindow.setOnDismissListener(new com.showroom.ui.dialog.music.cmnpsoju(this, 1));
            this.ikhwpfjl = popupWindow;
        }
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar2 = this.vrmdykex;
        if (ameqpsolVar2 == null) {
            return;
        }
        SRMusicPlayerStatusBean sRMusicPlayerStatusBean = (SRMusicPlayerStatusBean) vcdkgjlt().adhwqgfj.rayksgxt();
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

    public final void mdkepoxu(boolean z) {
        FragmentManager fragmentManagerVmkneqpo;
        Window window;
        View decorView;
        if (this.cmdkheqj) {
            if (z) {
                return;
            }
            this.rmdnweqx = false;
            return;
        }
        this.rmdnweqx = z;
        try {
            int i = Result.rayksgxt;
            fragmentManagerVmkneqpo = getParentFragmentManager();
        } catch (Throwable th) {
            int i2 = Result.rayksgxt;
            fragmentManagerVmkneqpo = kotlin.ihpsofjb.vmkneqpo(th);
        }
        if (fragmentManagerVmkneqpo instanceof Result.Failure) {
            fragmentManagerVmkneqpo = null;
        }
        this.ihpsofjb = fragmentManagerVmkneqpo;
        this.cmdkheqj = true;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            dkqsgfxu();
        } else {
            if (!decorView.isAttachedToWindow()) {
                dkqsgfxu();
                return;
            }
            vknwsglu();
            decorView.animate().alpha(0.0f).translationY(decorView.getHeight()).setDuration(400L).start();
            iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this), null, null, new SRPlayMusicDialog$dismissWithBottomAnim$2(this, null), 3);
        }
    }

    public final void onDestroyView() {
        vknwsglu();
        super.onDestroyView();
    }

    public final void onDismiss(DialogInterface dialog) {
        FragmentManager fragmentManagerVmkneqpo;
        Window window;
        cdhnwfbx.adhwqgfj(dialog, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
        if (!this.rmdnweqx || this.rmykpgbt) {
            return;
        }
        FragmentManager fragmentManager = this.ihpsofjb;
        if (fragmentManager == null) {
            try {
                int i = Result.rayksgxt;
                fragmentManagerVmkneqpo = getParentFragmentManager();
            } catch (Throwable th) {
                int i2 = Result.rayksgxt;
                fragmentManagerVmkneqpo = kotlin.ihpsofjb.vmkneqpo(th);
            }
            if (fragmentManagerVmkneqpo instanceof Result.Failure) {
                fragmentManagerVmkneqpo = null;
            }
            fragmentManager = fragmentManagerVmkneqpo;
            if (fragmentManager == null) {
                return;
            }
        }
        this.rmykpgbt = true;
        FragmentActivity activity = getActivity();
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            decorView.post(new com.showroom.ui.dialog.music.ameqpsol(fragmentManager, 0));
            return;
        }
        Fragment fragmentIvhgbltu = fragmentManager.ivhgbltu("/module_showroom/dialog/floating_music");
        if (fragmentManager.imykhjxu()) {
            return;
        }
        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
            Object objIrdyhqob = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_showroom/dialog/floating_music");
            DialogFragment dialogFragment = objIrdyhqob instanceof DialogFragment ? (DialogFragment) objIrdyhqob : null;
            if (dialogFragment != null) {
                dialogFragment.show(fragmentManager, "/module_showroom/dialog/floating_music");
            }
        }
    }

    public final void onStart() {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        Window window3;
        Window window4;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        View decorView3 = null;
        View decorView4 = (dialog == null || (window4 = dialog.getWindow()) == null) ? null : window4.getDecorView();
        float height = 0.0f;
        if (decorView4 != null) {
            decorView4.setAlpha(0.0f);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            decorView3 = window3.getDecorView();
        }
        if (decorView3 != null) {
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window2 = dialog3.getWindow()) != null && (decorView2 = window2.getDecorView()) != null) {
                height = decorView2.getHeight();
            }
            decorView3.setTranslationY(height);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 == null || (window = dialog4.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(this, 15));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final SRMusicPlayerViewModel vcdkgjlt() {
        return (SRMusicPlayerViewModel) this.ivramyku.getValue();
    }

    public final void vknwsglu() {
        PopupWindow popupWindow = this.ikhwpfjl;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.ikhwpfjl = null;
    }

    public static final class vmkneqpo implements MusicPlayerControlView.vmkneqpo {
        public vmkneqpo() {
        }

        public final void adhwqgfj(MusicPlayMode playMode) {
            cdhnwfbx.adhwqgfj(playMode, "playMode");
            SRPlayMusicDialog sRPlayMusicDialog = SRPlayMusicDialog.this;
            sRPlayMusicDialog.vknwsglu();
            sRPlayMusicDialog.vcdkgjlt().adhwqgfj(playMode);
        }

        public final boolean cmnpsoju(boolean z) {
            SRPlayMusicDialog.this.vcdkgjlt().irdyhqob(z);
            return true;
        }

        public final void ivramyku() {
            SRPlayMusicDialog sRPlayMusicDialog = SRPlayMusicDialog.this;
            PopupWindow popupWindow = sRPlayMusicDialog.ikhwpfjl;
            if (popupWindow == null || !popupWindow.isShowing()) {
                sRPlayMusicDialog.ircdkpjt();
            } else {
                sRPlayMusicDialog.vknwsglu();
            }
        }

        public final void onError(String error) {
            cdhnwfbx.adhwqgfj(error, "error");
        }

        public final void vmkneqpo(int i, int i2) {
            SRPlayMusicDialog sRPlayMusicDialog = SRPlayMusicDialog.this;
            sRPlayMusicDialog.vknwsglu();
            sRPlayMusicDialog.vcdkgjlt().vrdkhpbx(i, i2);
        }

        public final void vrmdykex() {
            SRPlayMusicDialog sRPlayMusicDialog = SRPlayMusicDialog.this;
            sRPlayMusicDialog.vknwsglu();
            sRPlayMusicDialog.vcdkgjlt().vrmdykex();
        }

        public final void ikhwpfjl() {
        }

        public final void onCompletion() {
        }

        public final void ameqpsol(long j) {
        }

        public final void rayksgxt(PlayState playState) {
        }

        public final void onProgressUpdate(long j, long j2) {
        }
    }
}