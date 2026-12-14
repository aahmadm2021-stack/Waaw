package com.voiceroom.ui.fragment.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RoundImageView;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import java.util.Arrays;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rykwsojt.vrkhpgxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomTopBarPreviewFragment extends BaseFragment<vrkhpgxt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(rpsgjblx.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomTopBarPreviewFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomTopBarPreviewFragment$special$$inlined$activityViewModels$default$2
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_voice_room_top_bar_perview, (ViewGroup) null, false);
        int i = R.id.banner_ranking;
        if (cdhnwfbx.icdkqoxt(R.id.banner_ranking, constraintLayoutInflate) != null) {
            i = R.id.ctl_user_info;
            if (cdhnwfbx.icdkqoxt(R.id.ctl_user_info, constraintLayoutInflate) != null) {
                i = R.id.fl_ranking;
                if (cdhnwfbx.icdkqoxt(R.id.fl_ranking, constraintLayoutInflate) != null) {
                    i = R.id.iv_exit_room;
                    ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_exit_room, constraintLayoutInflate);
                    if (imageViewIcdkqoxt != null) {
                        i = R.id.iv_ranking_list;
                        if (cdhnwfbx.icdkqoxt(R.id.iv_ranking_list, constraintLayoutInflate) != null) {
                            i = R.id.iv_share_room;
                            if (cdhnwfbx.icdkqoxt(R.id.iv_share_room, constraintLayoutInflate) != null) {
                                i = R.id.iv_user_avatar;
                                RoundImageView roundImageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_user_avatar, constraintLayoutInflate);
                                if (roundImageViewIcdkqoxt != null) {
                                    i = R.id.musicSvga;
                                    if (cdhnwfbx.icdkqoxt(R.id.musicSvga, constraintLayoutInflate) != null) {
                                        i = R.id.sbv_top_space;
                                        if (cdhnwfbx.icdkqoxt(R.id.sbv_top_space, constraintLayoutInflate) != null) {
                                            i = R.id.tv_music_play_status;
                                            if (cdhnwfbx.icdkqoxt(R.id.tv_music_play_status, constraintLayoutInflate) != null) {
                                                i = R.id.tv_music_play_status_lin;
                                                if (cdhnwfbx.icdkqoxt(R.id.tv_music_play_status_lin, constraintLayoutInflate) != null) {
                                                    i = R.id.tv_nickname;
                                                    MarqueeTextView marqueeTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_nickname, constraintLayoutInflate);
                                                    if (marqueeTextViewIcdkqoxt != null) {
                                                        i = R.id.tv_online_count;
                                                        if (cdhnwfbx.icdkqoxt(R.id.tv_online_count, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_user_id;
                                                            MarqueeTextView marqueeTextViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_user_id, constraintLayoutInflate);
                                                            if (marqueeTextViewIcdkqoxt2 != null) {
                                                                i = R.id.user_avatar;
                                                                if (cdhnwfbx.icdkqoxt(R.id.user_avatar, constraintLayoutInflate) != null) {
                                                                    return new vrkhpgxt(constraintLayoutInflate, imageViewIcdkqoxt, roundImageViewIcdkqoxt, marqueeTextViewIcdkqoxt, marqueeTextViewIcdkqoxt2);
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
    public final void vcdkgjlt() {
        vrkhpgxt vrkhpgxtVarVrahqpbl = vrahqpbl();
        vrkhpgxtVarVrahqpbl.cmnpsoju.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 7));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((rpsgjblx.vmkneqpo) viewModelLazy.getValue()).adhwqgfj.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomTopBarPreviewFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                RoundImageView roundImageView = this.rayksgxt.vrahqpbl().ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView, "mBinding.ivUserAvatar");
                myweqsfj.rmdnweqx(roundImageView, str);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((rpsgjblx.vmkneqpo) viewModelLazy.getValue()).ikhwpfjl.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomTopBarPreviewFragment$initView$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                VoiceRoomTopBarPreviewFragment voiceRoomTopBarPreviewFragment = this.rayksgxt;
                vrkhpgxt vrkhpgxtVarVrahqpbl = voiceRoomTopBarPreviewFragment.vrahqpbl();
                String string = voiceRoomTopBarPreviewFragment.getString(R.string.text_id_format);
                kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "getString(R.string.text_id_format)");
                if (str2 == null) {
                    str2 = "*******";
                }
                vrkhpgxtVarVrahqpbl.ivramyku.setText(String.format(string, Arrays.copyOf(new Object[]{str2}, 1)));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((rpsgjblx.vmkneqpo) viewModelLazy.getValue()).vrmdykex.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomTopBarPreviewFragment$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                vrkhpgxt vrkhpgxtVarVrahqpbl = this.rayksgxt.vrahqpbl();
                if (str2 == null) {
                    str2 = "Room Name";
                }
                vrkhpgxtVarVrahqpbl.rayksgxt.setText(str2);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }
}