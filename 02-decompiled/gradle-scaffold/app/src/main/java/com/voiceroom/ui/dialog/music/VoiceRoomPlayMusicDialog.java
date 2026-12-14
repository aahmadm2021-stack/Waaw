package com.voiceroom.ui.dialog.music;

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
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.irdyhqob;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.example.common.media.PlayState;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.log.L;
import com.example.common.widget.FadeEdgeRecyclerView;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.musiccontrol.MusicPlayMode;
import com.example.common.widget.musiccontrol.MusicPlayerControlView;
import com.showroom.ui.dialog.ikhwpfjl;
import com.voiceroom.bean.MusicMediaPlayerState;
import com.voiceroom.bean.cmdkheqj;
import com.voiceroom.bean.rmdnweqx;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.music.MusicPlayerListAdapter;
import com.voiceroom.ui.viewmodel.VoiceRoomPlayMusicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import dykhpgtu.ivknsgbu;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.jvm.internal.rmykpgbt;
import kotlinx.coroutines.iramdesf;
import rykwsojt.dsofjblt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomPlayMusicDialog extends BaseDialogFragment<dsofjblt> {
    public com.example.common.widget.musiccontrol.ameqpsol cmdkheqj;
    public PopupWindow irdyhqob;
    public LinearLayout rmdnweqx;
    public boolean rmykpgbt;
    public boolean vrdkhpbx;
    public FragmentManager vryhnwqf;
    public final String rayksgxt = "VoiceRoomPlayMusicDialog";
    public final int ivramyku = 38;
    public final ViewModelLazy adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ameqpsol ikhwpfjl = new ameqpsol(this);
    public final MusicPlayerListAdapter vrmdykex = new MusicPlayerListAdapter(null, false, 2, 0 == true ? 1 : 0);
    public boolean ihpsofjb = true;

    public static final class ameqpsol implements kotlin.rayksgxt<VoiceRoomPlayMusicViewModel> {
        public final /* synthetic */ Fragment ivramyku;
        public VoiceRoomPlayMusicViewModel rayksgxt;

        public ameqpsol(Fragment fragment) {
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
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog$special$$inlined$voiceRoomViewModels$1$1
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

    public static final void iadhwegf(VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog, boolean z) {
        if (!z) {
            ((dsofjblt) ((BaseDialogFragment) voiceRoomPlayMusicDialog).mBinding).cmnpsoju.vrmdykex();
        } else {
            ((dsofjblt) ((BaseDialogFragment) voiceRoomPlayMusicDialog).mBinding).cmnpsoju.rmdnweqx("voiceroom_music_big.svga");
            ((dsofjblt) ((BaseDialogFragment) voiceRoomPlayMusicDialog).mBinding).cmnpsoju.ivramyku();
        }
    }

    public final void bindData() throws NullPointerException {
        ((dsofjblt) ((BaseDialogFragment) this).mBinding).rayksgxt.setLayoutManager(new LinearLayoutManager(requireActivity()));
        FadeEdgeRecyclerView fadeEdgeRecyclerView = ((dsofjblt) ((BaseDialogFragment) this).mBinding).rayksgxt;
        MusicPlayerListAdapter musicPlayerListAdapter = this.vrmdykex;
        fadeEdgeRecyclerView.setAdapter(musicPlayerListAdapter);
        vcdkgjlt().ikhwpfjl.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends vayheslt.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog.bindData.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends vayheslt.vmkneqpo> list) {
                List<? extends vayheslt.vmkneqpo> list2 = list;
                VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
                MusicPlayerListAdapter musicPlayerListAdapter2 = voiceRoomPlayMusicDialog.vrmdykex;
                musicPlayerListAdapter2.vmnepjlt(list2);
                Collection collection = (Collection) list2;
                if ((collection == null || collection.isEmpty()) && ((com.chad.library.adapter.base.vmkneqpo) musicPlayerListAdapter2).myweqsfj == null) {
                    musicPlayerListAdapter2.rkepsjbu(ivknsgbu.ameqpsol(voiceRoomPlayMusicDialog.getLayoutInflater(), null).cmnpsoju);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().vrmdykex.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<cmdkheqj, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog.bindData.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cmdkheqj cmdkheqjVar) {
                cmdkheqj cmdkheqjVar2 = cmdkheqjVar;
                VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
                MusicPlayerControlView musicPlayerControlView = ((dsofjblt) ((BaseDialogFragment) voiceRoomPlayMusicDialog).mBinding).ameqpsol;
                musicPlayerControlView.setPlayMode(cmdkheqjVar2.ivramyku);
                MusicMediaPlayerState musicMediaPlayerState = cmdkheqjVar2.cmnpsoju;
                MusicMediaPlayerState musicMediaPlayerState2 = MusicMediaPlayerState.ivramyku;
                musicPlayerControlView.setPlayStatus(musicMediaPlayerState == musicMediaPlayerState2);
                musicPlayerControlView.setMusicDiscViewStatus(cmdkheqjVar2.cmnpsoju == musicMediaPlayerState2);
                musicPlayerControlView.setVolumeValue(cmdkheqjVar2.rayksgxt);
                rmdnweqx rmdnweqxVar = cmdkheqjVar2.ameqpsol;
                musicPlayerControlView.vmkneqpo(rmdnweqxVar.vmkneqpo, rmdnweqxVar.cmnpsoju);
                com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar = voiceRoomPlayMusicDialog.cmdkheqj;
                if (ameqpsolVar != null) {
                    ameqpsolVar.setVolumeValue(cmdkheqjVar2.rayksgxt);
                }
                MusicPlayerListAdapter musicPlayerListAdapter2 = voiceRoomPlayMusicDialog.vrmdykex;
                musicPlayerListAdapter2.iramdesf = cmdkheqjVar2;
                com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomPlayMusicDialog.vknwsglu().cdhnwfbx.rayksgxt();
                musicPlayerListAdapter2.idynwqps = rmykpgbtVar != null && rmykpgbtVar.cmnpsoju;
                musicPlayerListAdapter2.notifyDataSetChanged();
                VoiceRoomPlayMusicDialog.iadhwegf(voiceRoomPlayMusicDialog, cmdkheqjVar2.cmnpsoju == musicMediaPlayerState2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().irdyhqob.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<rmdnweqx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rmdnweqx rmdnweqxVar) {
                rmdnweqx rmdnweqxVar2 = rmdnweqxVar;
                ((dsofjblt) ((BaseDialogFragment) VoiceRoomPlayMusicDialog.this).mBinding).ameqpsol.vmkneqpo(rmdnweqxVar2.vmkneqpo, rmdnweqxVar2.cmnpsoju);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vknwsglu().cdhnwfbx.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<com.voiceroom.bean.rmykpgbt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.rmykpgbt rmykpgbtVar) {
                VoiceRoomPlayMusicDialog.this.vrmdykex.idynwqps = rmykpgbtVar.cmnpsoju;
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vcdkgjlt().cmdkheqj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (!cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    VoiceRoomPlayMusicDialog.this.mdkepoxu(false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((dsofjblt) ((BaseDialogFragment) this).mBinding).ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomPlayMusicDialog.this.dkqsgfxu();
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/select_local_music").navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((com.chad.library.adapter.base.vmkneqpo) musicPlayerListAdapter).rmdnweqx = new ikhwpfjl(this, 15);
        ((dsofjblt) ((BaseDialogFragment) this).mBinding).ameqpsol.setMusicPlayerListener(new vmkneqpo());
        List<String> listCmnpsoju = Build.VERSION.SDK_INT >= 33 ? kotlin.collections.cdhnwfbx.cmnpsoju("android.permission.READ_MEDIA_AUDIO") : kotlin.collections.cdhnwfbx.cmnpsoju("android.permission.READ_EXTERNAL_STORAGE");
        vadkhwpg.ikhwpfjl ikhwpfjlVarVmkneqpo = new cykhqpso.vmkneqpo((Fragment) this).vmkneqpo(listCmnpsoju);
        cnwepblu.rayksgxt rayksgxtVar = new cnwepblu.rayksgxt(23, this, listCmnpsoju);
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
        PopupWindow popupWindow = this.irdyhqob;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.irdyhqob = null;
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_locale_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_play_music, (ViewGroup) null, false);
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
                                    return new dsofjblt(constraintLayoutInflate, sVGAImageView2Icdkqoxt, musicPlayerControlViewIcdkqoxt, fadeEdgeRecyclerViewIcdkqoxt, textViewIcdkqoxt, viewIcdkqoxt);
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
        dkqsgfxu();
        super/*androidx.fragment.app.DialogFragment*/.dismissAllowingStateLoss();
    }

    public final void irmysgfb() {
        ImageView imageView = ((dsofjblt) ((BaseDialogFragment) this).mBinding).ameqpsol.ivramyku.ikhwpfjl;
        int i = (int) (38 * getResources().getDisplayMetrics().density);
        int i2 = (int) (116 * getResources().getDisplayMetrics().density);
        View view = this.cmdkheqj;
        if (view == null) {
            Context contextRequireContext = requireContext();
            cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
            View ameqpsolVar = new com.example.common.widget.musiccontrol.ameqpsol(contextRequireContext, (AttributeSet) null, 0, 0, 14, (rmykpgbt) null);
            ameqpsolVar.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
            ameqpsolVar.setOnValueChangeListener(new irckwqgf.rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.music.VoiceRoomPlayMusicDialog$getOrCreateVolumePopupContainer$popupView$1$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Integer num) {
                    this.rayksgxt.vcdkgjlt().rachnptu(((Number) num).intValue());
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
            popupWindow.setOnDismissListener(new com.showroom.ui.dialog.music.cmnpsoju(this, 6));
            this.irdyhqob = popupWindow;
        }
        com.example.common.widget.musiccontrol.ameqpsol ameqpsolVar2 = this.cmdkheqj;
        if (ameqpsolVar2 == null) {
            return;
        }
        cmdkheqj cmdkheqjVar = (cmdkheqj) vcdkgjlt().vrmdykex.rayksgxt();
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

    public final void mdkepoxu(boolean z) {
        FragmentManager fragmentManagerVmkneqpo;
        Window window;
        View decorView;
        if (this.rmykpgbt) {
            if (z) {
                return;
            }
            this.ihpsofjb = false;
            return;
        }
        this.ihpsofjb = z;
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
        this.vryhnwqf = fragmentManagerVmkneqpo;
        this.rmykpgbt = true;
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            ircdkpjt();
        } else {
            if (!decorView.isAttachedToWindow()) {
                ircdkpjt();
                return;
            }
            dkqsgfxu();
            decorView.animate().alpha(0.0f).translationY(decorView.getHeight()).setDuration(400L).start();
            iramdesf.cdhnwfbx(irdyhqob.ameqpsol(this), null, null, new VoiceRoomPlayMusicDialog$dismissWithBottomAnim$2(this, null), 3);
        }
    }

    public final void onDestroyView() {
        dkqsgfxu();
        super.onDestroyView();
    }

    public final void onDismiss(DialogInterface dialog) {
        FragmentManager fragmentManagerVmkneqpo;
        Window window;
        int i = 1;
        cdhnwfbx.adhwqgfj(dialog, "dialog");
        super/*androidx.fragment.app.DialogFragment*/.onDismiss(dialog);
        if (!this.ihpsofjb || this.vrdkhpbx) {
            return;
        }
        FragmentManager fragmentManager = this.vryhnwqf;
        if (fragmentManager == null) {
            try {
                int i2 = Result.rayksgxt;
                fragmentManagerVmkneqpo = getParentFragmentManager();
            } catch (Throwable th) {
                int i3 = Result.rayksgxt;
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
        this.vrdkhpbx = true;
        FragmentActivity activity = getActivity();
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            decorView.post(new com.showroom.ui.dialog.music.ameqpsol(fragmentManager, i));
            return;
        }
        Fragment fragmentIvhgbltu = fragmentManager.ivhgbltu("/module_voiceroom/dialog/floating_music");
        if (fragmentManager.imykhjxu()) {
            return;
        }
        if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
            Object objIrdyhqob = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_voiceroom/dialog/floating_music");
            DialogFragment dialogFragment = objIrdyhqob instanceof DialogFragment ? (DialogFragment) objIrdyhqob : null;
            if (dialogFragment != null) {
                dialogFragment.show(fragmentManager, "/module_voiceroom/dialog/floating_music");
            }
        }
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final VoiceRoomPlayMusicViewModel vcdkgjlt() {
        return (VoiceRoomPlayMusicViewModel) this.ikhwpfjl.getValue();
    }

    public final VoiceRoomViewModel vknwsglu() {
        return (VoiceRoomViewModel) this.adhwqgfj.getValue();
    }

    public static final class vmkneqpo implements MusicPlayerControlView.vmkneqpo {
        public vmkneqpo() {
        }

        public final void adhwqgfj(MusicPlayMode playMode) {
            cdhnwfbx.adhwqgfj(playMode, "playMode");
            VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
            voiceRoomPlayMusicDialog.dkqsgfxu();
            voiceRoomPlayMusicDialog.vcdkgjlt().irdyhqob(playMode);
        }

        public final boolean cmnpsoju(boolean z) {
            VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
            com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomPlayMusicDialog.vknwsglu().cdhnwfbx.rayksgxt();
            boolean z2 = rmykpgbtVar != null && rmykpgbtVar.cmnpsoju;
            L.vmkneqpo(voiceRoomPlayMusicDialog.rayksgxt, "房间音乐 列表播放按钮 isPlay=" + z + ", isOnMic=" + z2);
            if (z2) {
                voiceRoomPlayMusicDialog.vcdkgjlt().rmdnweqx(z);
                return true;
            }
            mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_toast_opera_after_up_mic);
            return false;
        }

        public final void ikhwpfjl() {
            VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
            com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomPlayMusicDialog.vknwsglu().cdhnwfbx.rayksgxt();
            boolean z = false;
            if (rmykpgbtVar != null && rmykpgbtVar.cmnpsoju) {
                z = true;
            }
            L.vmkneqpo(voiceRoomPlayMusicDialog.rayksgxt, "房间音乐 列表上一首 isOnMic=" + z);
            if (!z) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_toast_opera_after_up_mic);
            } else {
                voiceRoomPlayMusicDialog.dkqsgfxu();
                voiceRoomPlayMusicDialog.vcdkgjlt().vryhnwqf();
            }
        }

        public final void ivramyku() {
            VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
            PopupWindow popupWindow = voiceRoomPlayMusicDialog.irdyhqob;
            if (popupWindow == null || !popupWindow.isShowing()) {
                voiceRoomPlayMusicDialog.irmysgfb();
            } else {
                voiceRoomPlayMusicDialog.dkqsgfxu();
            }
        }

        public final void onError(String error) {
            cdhnwfbx.adhwqgfj(error, "error");
        }

        public final void vmkneqpo(int i, int i2) {
            VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
            voiceRoomPlayMusicDialog.dkqsgfxu();
            voiceRoomPlayMusicDialog.vcdkgjlt().cdhnwfbx(i, i2);
        }

        public final void vrmdykex() {
            VoiceRoomPlayMusicDialog voiceRoomPlayMusicDialog = VoiceRoomPlayMusicDialog.this;
            com.voiceroom.bean.rmykpgbt rmykpgbtVar = (com.voiceroom.bean.rmykpgbt) voiceRoomPlayMusicDialog.vknwsglu().cdhnwfbx.rayksgxt();
            boolean z = false;
            if (rmykpgbtVar != null && rmykpgbtVar.cmnpsoju) {
                z = true;
            }
            L.vmkneqpo(voiceRoomPlayMusicDialog.rayksgxt, "房间音乐 列表下一首 isOnMic=" + z);
            if (!z) {
                mdhnqpfx.ikhwpfjl.vmkneqpo(R.string.voiceroom_toast_opera_after_up_mic);
            } else {
                voiceRoomPlayMusicDialog.dkqsgfxu();
                voiceRoomPlayMusicDialog.vcdkgjlt().cmdkheqj();
            }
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