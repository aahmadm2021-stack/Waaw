package com.voiceroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RoundImageView;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.VoiceRoomInfoBean;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.bean.MusicMediaPlayerState;
import com.voiceroom.bean.SeatsType;
import com.voiceroom.bean.msgattachments.UpdateRoomAttachment;
import com.voiceroom.services.VoiceRoomService;
import com.voiceroom.ui.activity.VoiceRoomActivity;
import com.voiceroom.ui.adapter.VoiceRoomTopBarOnlineMemberAdapter;
import com.voiceroom.ui.dialog.ExitVoiceRoomDialog;
import com.voiceroom.ui.dialog.VoiceRoomEditNoticeDialog;
import com.voiceroom.ui.dialog.VoiceRoomNoticeDialog;
import com.voiceroom.ui.dialog.voiceroom.RoomInfoV2Dialog;
import com.voiceroom.ui.fragment.voiceroomTopBar.VoiceRoomTopBarOrdinaryFragment;
import com.voiceroom.ui.fragment.voiceroomTopBar.VoiceRoomTopBarPkRankingFragment;
import com.voiceroom.ui.viewmodel.VoiceRoomPlayMusicViewModel;
import com.voiceroom.ui.viewmodel.VoiceRoomViewModel;
import com.voiceroom.ui.viewmodel.rweobxtu;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptySet;
import kotlin.collections.rcwepsjb;
import kotlin.jvm.internal.Lambda;
import rykwsojt.vcdqsofu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTopBarFragment extends BaseFragment<vcdqsofu> {
    public final String ikhwpfjl = "voiceRoomTopBarFragmentTag";
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final cmnpsoju irdyhqob = new cmnpsoju(this);
    public final VoiceRoomTopBarOnlineMemberAdapter cmdkheqj = new VoiceRoomTopBarOnlineMemberAdapter();
    public final ameqpsol rmdnweqx = new ameqpsol(this);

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
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            VoiceRoomPlayMusicViewModel voiceRoomPlayMusicViewModel = this.rayksgxt;
            if (voiceRoomPlayMusicViewModel != null) {
                return voiceRoomPlayMusicViewModel;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(VoiceRoomPlayMusicViewModel.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$special$$inlined$voiceRoomViewModels$2$1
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

    public static final class cmnpsoju implements kotlin.rayksgxt<rweobxtu> {
        public final /* synthetic */ Fragment ivramyku;
        public rweobxtu rayksgxt;

        public cmnpsoju(Fragment fragment) {
            this.ivramyku = fragment;
        }

        /* JADX WARN: Type inference failed for: r2v5, types: [com.voiceroom.ui.viewmodel.rweobxtu, dkwegfbl.vmkneqpo] */
        @Override // kotlin.rayksgxt
        public final rweobxtu getValue() {
            Fragment fragment = this.ivramyku;
            VoiceRoomActivity voiceRoomActivityRequireActivity = fragment.requireActivity();
            kotlin.jvm.internal.cdhnwfbx.rayksgxt(voiceRoomActivityRequireActivity, "null cannot be cast to non-null type com.voiceroom.ui.activity.VoiceRoomActivity");
            VoiceRoomActivity voiceRoomActivity = voiceRoomActivityRequireActivity;
            rweobxtu rweobxtuVar = this.rayksgxt;
            if (rweobxtuVar != null) {
                return rweobxtuVar;
            }
            cmhnepox viewModelStore = fragment.getViewModelStore();
            final ?? r2 = (dkwegfbl.vmkneqpo) new icmykgfx(viewModelStore, com.netease.nimlib.j.vmkneqpo.ameqpsol(viewModelStore, "viewModelStore", fragment, "defaultViewModelProviderFactory"), (ivdyfjbu.vmkneqpo) null, 4, (kotlin.jvm.internal.rmykpgbt) null).vmkneqpo(rweobxtu.class);
            voiceRoomActivity.ircdkpjt().icdkqoxt.adhwqgfj(fragment.getViewLifecycleOwner(), new dkwegfbl.cmnpsoju(new irckwqgf.rmykpgbt<VoiceRoomService.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$special$$inlined$voiceRoomViewModels$1$1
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

    public static final void ircdkpjt(VoiceRoomTopBarFragment voiceRoomTopBarFragment, String str) {
        SeatsType.vmkneqpo vmkneqpoVar = SeatsType.irdyhqob;
        if (str == null) {
            str = "";
        }
        vmkneqpoVar.getClass();
        boolean zIvramyku = SeatsType.vmkneqpo.ivramyku(str);
        String str2 = voiceRoomTopBarFragment.ikhwpfjl;
        if (zIvramyku) {
            Fragment fragmentIvhgbltu = voiceRoomTopBarFragment.getChildFragmentManager().ivhgbltu(str2);
            if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(fragmentIvhgbltu != null ? fragmentIvhgbltu.getClass() : null, VoiceRoomTopBarPkRankingFragment.class)) {
                return;
            }
            FragmentManager childFragmentManager = voiceRoomTopBarFragment.getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(childFragmentManager);
            vmkneqpoVar2.vrmdykex(str2, R.id.fl_ranking, VoiceRoomTopBarPkRankingFragment.class);
            vmkneqpoVar2.vrdkhpbx();
            return;
        }
        Fragment fragmentIvhgbltu2 = voiceRoomTopBarFragment.getChildFragmentManager().ivhgbltu(str2);
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(fragmentIvhgbltu2 != null ? fragmentIvhgbltu2.getClass() : null, VoiceRoomTopBarOrdinaryFragment.class)) {
            return;
        }
        FragmentManager childFragmentManager2 = voiceRoomTopBarFragment.getChildFragmentManager();
        childFragmentManager2.getClass();
        androidx.fragment.app.vmkneqpo vmkneqpoVar3 = new androidx.fragment.app.vmkneqpo(childFragmentManager2);
        vmkneqpoVar3.vrmdykex(str2, R.id.fl_ranking, VoiceRoomTopBarOrdinaryFragment.class);
        vmkneqpoVar3.vrdkhpbx();
    }

    public static final void irmysgfb(VoiceRoomTopBarFragment voiceRoomTopBarFragment, com.voiceroom.bean.vryhnwqf vryhnwqfVar) {
        Iterable iterableVrdkhpbx;
        List listCmykqsjt;
        rcwepsjb rcwepsjbVar = (vryhnwqfVar == null || (iterableVrdkhpbx = vryhnwqfVar.vrdkhpbx()) == null || (listCmykqsjt = kotlin.collections.neqsfblt.cmykqsjt(iterableVrdkhpbx, 5)) == null) ? null : new rcwepsjb(listCmykqsjt);
        VoiceRoomTopBarOnlineMemberAdapter voiceRoomTopBarOnlineMemberAdapter = voiceRoomTopBarFragment.cmdkheqj;
        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(((com.chad.library.adapter.base.vmkneqpo) voiceRoomTopBarOnlineMemberAdapter).neqsfblt, rcwepsjbVar)) {
            return;
        }
        voiceRoomTopBarOnlineMemberAdapter.vmnepjlt(rcwepsjbVar);
    }

    public static void vakesoft(VoiceRoomTopBarFragment voiceRoomTopBarFragment, ProgressBar progressBar, int i) {
        progressBar.setPadding(0, 0, 0, 0);
        Drawable drawable = progressBar.getContext().getDrawable(i);
        progressBar.setIndeterminateDrawable(drawable);
        progressBar.setProgressDrawable(drawable);
        progressBar.setVisibility(4);
        progressBar.setVisibility(0);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_voice_room_top_bar, (ViewGroup) null, false);
        int i = R.id.ctl_user_info;
        LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ctl_user_info, constraintLayoutInflate);
        if (linearLayoutIcdkqoxt != null) {
            i = R.id.fl_ranking;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_ranking, constraintLayoutInflate) != null) {
                i = R.id.iv_exit_room;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_exit_room, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_follow;
                    ProgressBar progressBarIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_follow, constraintLayoutInflate);
                    if (progressBarIcdkqoxt != null) {
                        i = R.id.iv_room_notice;
                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_room_notice, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.iv_share_room;
                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_share_room, constraintLayoutInflate);
                            if (imageViewIcdkqoxt2 != null) {
                                i = R.id.iv_user_avatar;
                                RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_user_avatar, constraintLayoutInflate);
                                if (roundImageViewIcdkqoxt != null) {
                                    i = R.id.musicSvga;
                                    SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.musicSvga, constraintLayoutInflate);
                                    if (sVGAImageView2Icdkqoxt != null) {
                                        i = R.id.on_click_member;
                                        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.on_click_member, constraintLayoutInflate);
                                        if (viewIcdkqoxt != null) {
                                            i = R.id.rv_online_member;
                                            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_online_member, constraintLayoutInflate);
                                            if (recyclerViewIcdkqoxt != null) {
                                                i = R.id.sbv_top_space;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_top_space, constraintLayoutInflate) != null) {
                                                    i = R.id.tv_music_play_status;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_music_play_status, constraintLayoutInflate) != null) {
                                                        i = R.id.tv_music_play_status_lin;
                                                        LinearLayout linearLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_music_play_status_lin, constraintLayoutInflate);
                                                        if (linearLayoutIcdkqoxt2 != null) {
                                                            i = R.id.tv_nickname;
                                                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_nickname, constraintLayoutInflate);
                                                            if (marqueeTextViewIcdkqoxt != null) {
                                                                i = R.id.tv_online_count;
                                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_online_count, constraintLayoutInflate);
                                                                if (textViewIcdkqoxt2 != null) {
                                                                    i = R.id.tv_user_id;
                                                                    MarqueeTextView marqueeTextViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_user_id, constraintLayoutInflate);
                                                                    if (marqueeTextViewIcdkqoxt2 != null) {
                                                                        i = R.id.view_member;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_member, constraintLayoutInflate) != null) {
                                                                            return new vcdqsofu(constraintLayoutInflate, linearLayoutIcdkqoxt, imageViewIcdkqoxt, progressBarIcdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt2, roundImageViewIcdkqoxt, sVGAImageView2Icdkqoxt, viewIcdkqoxt, recyclerViewIcdkqoxt, linearLayoutIcdkqoxt2, marqueeTextViewIcdkqoxt, textViewIcdkqoxt2, marqueeTextViewIcdkqoxt2);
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

    public final rweobxtu vayhefxu() {
        return (rweobxtu) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                new ExitVoiceRoomDialog().show(this.rayksgxt.getParentFragmentManager(), (String) null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(vrahqpbl().irdyhqob, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_voiceroom/dialog/members");
                if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                    ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_voiceroom/dialog/members", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_voiceroom/dialog/members");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().cmnpsoju, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                RoomInfoV2Dialog roomInfoV2Dialog = new RoomInfoV2Dialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                roomInfoV2Dialog.vknwsglu(parentFragmentManager);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        vcdqsofu vcdqsofuVarVrahqpbl = vrahqpbl();
        vcdqsofuVarVrahqpbl.rayksgxt.setOnClickListener(new cmdkheqj(this, 2));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                VoiceRoomInfoBean voiceRoomInfoBeanAmeqpsol;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                VoiceRoomService.cmnpsoju cmnpsojuVar = voiceRoomTopBarFragment.vayhefxu().ivramyku;
                if (cmnpsojuVar == null || (voiceRoomInfoBeanAmeqpsol = cmnpsojuVar.ameqpsol()) == null || !voiceRoomInfoBeanAmeqpsol.ivmyhnfx()) {
                    VoiceRoomNoticeDialog voiceRoomNoticeDialog = new VoiceRoomNoticeDialog();
                    FragmentManager parentFragmentManager = voiceRoomTopBarFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    voiceRoomNoticeDialog.iadhwegf(parentFragmentManager);
                } else {
                    VoiceRoomEditNoticeDialog voiceRoomEditNoticeDialog = new VoiceRoomEditNoticeDialog();
                    FragmentManager parentFragmentManager2 = voiceRoomTopBarFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                    voiceRoomEditNoticeDialog.iadhwegf(parentFragmentManager2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().rmdnweqx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) throws NullPointerException {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                List<String> listCmnpsoju = Build.VERSION.SDK_INT >= 33 ? kotlin.collections.cdhnwfbx.cmnpsoju("android.permission.READ_MEDIA_AUDIO") : kotlin.collections.cdhnwfbx.cmnpsoju("android.permission.READ_EXTERNAL_STORAGE");
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                vadkhwpg.ikhwpfjl ikhwpfjlVarVmkneqpo = new cykhqpso.vmkneqpo(voiceRoomTopBarFragment).vmkneqpo(listCmnpsoju);
                adhwqgfj adhwqgfjVar = new adhwqgfj(voiceRoomTopBarFragment, 3);
                kotlin.rayksgxt rayksgxtVar = PermissionXExtKt.vmkneqpo;
                PermissionXExtKt.ameqpsol(ikhwpfjlVarVmkneqpo, EmptySet.rayksgxt, adhwqgfjVar);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strVmnepjlt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                VoiceRoomInfoBean voiceRoomInfoBean = (VoiceRoomInfoBean) ((VoiceRoomViewModel) voiceRoomTopBarFragment.vrmdykex.getValue()).adhwqgfj.rayksgxt();
                if (voiceRoomInfoBean != null && (strVmnepjlt = voiceRoomInfoBean.vmnepjlt()) != null) {
                    String strIramdesf = voiceRoomInfoBean.iramdesf();
                    if (strIramdesf == null) {
                        strIramdesf = "";
                    }
                    String strVrmdykex = voiceRoomInfoBean.vrmdykex();
                    String str = strVrmdykex != null ? strVrmdykex : "";
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_chat/dialog/bottom_sheet_share_contact").withString("roomId", strVmnepjlt).withString("roomName", strIramdesf).withString("roomCover", str).navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    FragmentManager parentFragmentManager = voiceRoomTopBarFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    com.example.common.utils.rcmdsgjl.rmdnweqx((DialogFragment) objNavigation, parentFragmentManager, "shareVoiceRoom");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ((VoiceRoomPlayMusicViewModel) this.rmdnweqx.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.cmdkheqj, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.cmdkheqj cmdkheqjVar) {
                MusicMediaPlayerState musicMediaPlayerState = cmdkheqjVar.cmnpsoju;
                MusicMediaPlayerState musicMediaPlayerState2 = MusicMediaPlayerState.ivramyku;
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                if (musicMediaPlayerState == musicMediaPlayerState2) {
                    voiceRoomTopBarFragment.vrahqpbl().vrmdykex.rmdnweqx("voiceroom_music_small.svga");
                    voiceRoomTopBarFragment.vrahqpbl().vrmdykex.ivramyku();
                } else {
                    voiceRoomTopBarFragment.vrahqpbl().vrmdykex.vrmdykex();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        vcdqsofu vcdqsofuVarVrahqpbl = vrahqpbl();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext(), 0, true);
        RecyclerView recyclerView = vcdqsofuVarVrahqpbl.cmdkheqj;
        recyclerView.setLayoutManager(linearLayoutManager);
        com.example.common.utils.irdyhqob.vmkneqpo vmkneqpoVar = com.example.common.utils.irdyhqob.vmkneqpo;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(contextRequireContext, "requireContext()");
        vmkneqpoVar.getClass();
        recyclerView.addItemDecoration(new com.voiceroom.widgets.rmdnweqx(com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(contextRequireContext, 3.0f)));
        recyclerView.setAdapter(this.cmdkheqj);
        vayhefxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<VoiceRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomInfoBean voiceRoomInfoBean) {
                List listCmykqsjt;
                VoiceRoomInfoBean voiceRoomInfoBean2 = voiceRoomInfoBean;
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                voiceRoomTopBarFragment.vrahqpbl().ihpsofjb.setText(StringExtKt.ikhwpfjl(voiceRoomInfoBean2.icdkqoxt()));
                Iterable iterableRmkwqpsb = voiceRoomInfoBean2.rmkwqpsb();
                voiceRoomTopBarFragment.cmdkheqj.vmnepjlt((iterableRmkwqpsb == null || (listCmykqsjt = kotlin.collections.neqsfblt.cmykqsjt(iterableRmkwqpsb, 3)) == null) ? null : new rcwepsjb(listCmykqsjt));
                voiceRoomTopBarFragment.vrahqpbl().rmykpgbt.setText(voiceRoomInfoBean2.iramdesf());
                vcdqsofu vcdqsofuVarVrahqpbl2 = voiceRoomTopBarFragment.vrahqpbl();
                String string = voiceRoomTopBarFragment.getString(R.string.text_id_format);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(R.string.text_id_format)");
                vcdqsofuVarVrahqpbl2.vrdkhpbx.setText(String.format(string, Arrays.copyOf(new Object[]{voiceRoomInfoBean2.imynwpfb()}, 1)));
                com.example.common.utils.myweqsfj.rmdnweqx(voiceRoomTopBarFragment.vrahqpbl().ikhwpfjl, StringExtKt.vrmdykex(voiceRoomInfoBean2.vrmdykex()));
                if (voiceRoomInfoBean2.rcwepsjb()) {
                    voiceRoomTopBarFragment.vrahqpbl().rayksgxt.setSelected(true);
                    VoiceRoomTopBarFragment.vakesoft(voiceRoomTopBarFragment, voiceRoomTopBarFragment.vrahqpbl().rayksgxt, R.mipmap.voiceroom_followed_user);
                } else {
                    voiceRoomTopBarFragment.vrahqpbl().rayksgxt.setSelected(false);
                    VoiceRoomTopBarFragment.vakesoft(voiceRoomTopBarFragment, voiceRoomTopBarFragment.vrahqpbl().rayksgxt, R.mipmap.voiceroom_follow_user);
                }
                hnqsgjbt.adhwqgfj(voiceRoomTopBarFragment.vrahqpbl().rayksgxt, !voiceRoomInfoBean2.ivmyhnfx());
                VoiceRoomTopBarFragment.ircdkpjt(voiceRoomTopBarFragment, voiceRoomInfoBean2.rcmdsgjl());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.vryhnwqf, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.vryhnwqf vryhnwqfVar) {
                com.voiceroom.bean.vryhnwqf vryhnwqfVar2 = vryhnwqfVar;
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                vcdqsofu vcdqsofuVarVrahqpbl2 = voiceRoomTopBarFragment.vrahqpbl();
                vcdqsofuVarVrahqpbl2.ihpsofjb.setText(StringExtKt.ikhwpfjl(vryhnwqfVar2.ihpsofjb()));
                VoiceRoomTopBarFragment.irmysgfb(voiceRoomTopBarFragment, vryhnwqfVar2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<com.voiceroom.bean.vryhnwqf, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initView$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.voiceroom.bean.vryhnwqf vryhnwqfVar) {
                com.voiceroom.bean.vryhnwqf vryhnwqfVar2 = vryhnwqfVar;
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                vcdqsofu vcdqsofuVarVrahqpbl2 = voiceRoomTopBarFragment.vrahqpbl();
                vcdqsofuVarVrahqpbl2.ihpsofjb.setText(StringExtKt.ikhwpfjl(vryhnwqfVar2.ihpsofjb()));
                VoiceRoomTopBarFragment.irmysgfb(voiceRoomTopBarFragment, vryhnwqfVar2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ViewModelLazy viewModelLazy = this.vrmdykex;
        ((VoiceRoomViewModel) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initView$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    int iHashCode = str2.hashCode();
                    VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                    if (iHashCode != -1540670924) {
                        if (iHashCode != -21711849) {
                            if (iHashCode == 2079338417 && str2.equals("FOLLOW")) {
                                voiceRoomTopBarFragment.vrahqpbl().rayksgxt.setSelected(true);
                                VoiceRoomTopBarFragment.vakesoft(voiceRoomTopBarFragment, voiceRoomTopBarFragment.vrahqpbl().rayksgxt, R.mipmap.voiceroom_followed_user);
                            }
                        } else if (str2.equals("UN_FOLLOW")) {
                            voiceRoomTopBarFragment.vrahqpbl().rayksgxt.setSelected(false);
                            VoiceRoomTopBarFragment.vakesoft(voiceRoomTopBarFragment, voiceRoomTopBarFragment.vrahqpbl().rayksgxt, R.mipmap.voiceroom_follow_user);
                        }
                    } else if (str2.equals("FOLLOW_ING")) {
                        VoiceRoomTopBarFragment.vakesoft(voiceRoomTopBarFragment, voiceRoomTopBarFragment.vrahqpbl().rayksgxt, R.drawable.voiceroom_bg_progress_room_follow);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((VoiceRoomViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initView$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r5) {
                UpdateRoomAttachment.vmkneqpo.C٠٠٤٤vmkneqpo r6 = r5;
                VoiceRoomTopBarFragment voiceRoomTopBarFragment = this.rayksgxt;
                voiceRoomTopBarFragment.vrahqpbl().rmykpgbt.setText(r6 != null ? r6.ikhwpfjl() : null);
                RoundImageView roundImageView = voiceRoomTopBarFragment.vrahqpbl().ikhwpfjl;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView, "mBinding.ivUserAvatar");
                com.example.common.utils.myweqsfj.rmdnweqx(roundImageView, StringExtKt.vrmdykex(r6 != null ? r6.ameqpsol() : null));
                VoiceRoomTopBarFragment.ircdkpjt(voiceRoomTopBarFragment, r6.ivramyku());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vayhefxu().cmdkheqj.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.VoiceRoomTopBarFragment$initView$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                LinearLayout linearLayout = this.rayksgxt.vrahqpbl().rmdnweqx;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(linearLayout, "mBinding.tvMusicPlayStatusLin");
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                hnqsgjbt.adhwqgfj(linearLayout, it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}