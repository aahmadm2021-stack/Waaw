package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.iramdesf;
import com.example.common.widget.MarqueeTextView;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.dialog.VoiceRoomInviteRulesDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomInviteViewModel;
import rcmqpgjt.rhneqgoj;
import rykwsojt.mdeqsofl;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomInviteActivity extends BaseActivity<mdeqsofl> {
    public static final /* synthetic */ int irdyhqob = 0;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return kotlin.jvm.internal.cdhnwfbx.vmkneqpo(this.vmkneqpo, ((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public VoiceRoomInviteActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(VoiceRoomInviteViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public final VoiceRoomInviteViewModel dkqsgfxu() {
        return (VoiceRoomInviteViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().rayksgxt(this);
        dkqsgfxu().ivramyku.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<rhneqgoj, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rhneqgoj rhneqgojVar) {
                String strAmeqpsol;
                rhneqgoj rhneqgojVar2 = rhneqgojVar;
                VoiceRoomInviteActivity voiceRoomInviteActivity = this.rayksgxt;
                if (rhneqgojVar2 == null || (strAmeqpsol = rhneqgojVar2.ameqpsol()) == null || !strAmeqpsol.equals("YES")) {
                    if (kotlin.text.rachnptu.rmdnweqx(rhneqgojVar2 != null ? rhneqgojVar2.irdyhqob() : null, "NO", false)) {
                        hnqsgjbt.adhwqgfj(voiceRoomInviteActivity.adynwesg().cmnpsoju, true);
                        hnqsgjbt.adhwqgfj(voiceRoomInviteActivity.adynwesg().ameqpsol, false);
                        voiceRoomInviteActivity.adynwesg().ivramyku.setEnabled(true);
                        voiceRoomInviteActivity.adynwesg().rachnptu.setEnabled(false);
                    } else {
                        hnqsgjbt.adhwqgfj(voiceRoomInviteActivity.adynwesg().cmnpsoju, false);
                        hnqsgjbt.adhwqgfj(voiceRoomInviteActivity.adynwesg().ameqpsol, true);
                        voiceRoomInviteActivity.adynwesg().ivramyku.setEnabled(false);
                        voiceRoomInviteActivity.adynwesg().rachnptu.setEnabled(false);
                        voiceRoomInviteActivity.adynwesg().ircmdwst.setText(StringExtKt.rayksgxt(R.string.voiceroom_expired));
                        voiceRoomInviteActivity.adynwesg().cdhnwfbx.setHint(StringExtKt.rayksgxt(R.string.voiceroom_cannot_be_filled_in));
                    }
                } else {
                    hnqsgjbt.adhwqgfj(voiceRoomInviteActivity.adynwesg().cmnpsoju, false);
                    hnqsgjbt.adhwqgfj(voiceRoomInviteActivity.adynwesg().ameqpsol, true);
                    voiceRoomInviteActivity.adynwesg().cdhnwfbx.setText(rhneqgojVar2.cmnpsoju());
                }
                voiceRoomInviteActivity.adynwesg().rmkwqpsb.setText(rhneqgojVar2 != null ? rhneqgojVar2.cmdkheqj() : null);
                voiceRoomInviteActivity.adynwesg().ivhgbltu.setText(rhneqgojVar2 != null ? rhneqgojVar2.rmdnweqx() : null);
                voiceRoomInviteActivity.adynwesg().myweqsfj.setText(rhneqgojVar2 != null ? rhneqgojVar2.ikhwpfjl() : null);
                float f = 102;
                com.example.common.utils.myweqsfj.cmdkheqj(voiceRoomInviteActivity.adynwesg().irdyhqob, rhneqgojVar2 != null ? rhneqgojVar2.vmkneqpo() : null, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f));
                voiceRoomInviteActivity.adynwesg().icdkqoxt.setText(rhneqgojVar2 != null ? rhneqgojVar2.vrmdykex() : null);
                voiceRoomInviteActivity.adynwesg().vryhnwqf.setText(rhneqgojVar2 != null ? rhneqgojVar2.rayksgxt() : null);
                voiceRoomInviteActivity.adynwesg().rcmdsgjl.setText(rhneqgojVar2 != null ? rhneqgojVar2.ivramyku() : null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_invite, (ViewGroup) null, false);
        int i = R.id.cl_step1;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_step1, constraintLayoutInflate) != null) {
            i = R.id.cl_step3;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_step3, constraintLayoutInflate) != null) {
                i = R.id.cl_voice_room_invite_code;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_invite_code, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.cl_voice_room_invite_code2;
                    ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_invite_code2, constraintLayoutInflate);
                    if (constraintLayoutIcdkqoxt2 != null) {
                        i = R.id.cl_voice_room_invite_friends;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_invite_friends, constraintLayoutInflate) != null) {
                            i = R.id.cl_voice_room_invite_rules;
                            ConstraintLayout constraintLayoutIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_voice_room_invite_rules, constraintLayoutInflate);
                            if (constraintLayoutIcdkqoxt3 != null) {
                                i = R.id.ed_voice_room_invite_code;
                                EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ed_voice_room_invite_code, constraintLayoutInflate);
                                if (editTextIcdkqoxt != null) {
                                    i = R.id.fl_voice_room_invite_back;
                                    FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_voice_room_invite_back, constraintLayoutInflate);
                                    if (frameLayoutIcdkqoxt != null) {
                                        i = R.id.fl_voice_room_invite_detail;
                                        FrameLayout frameLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_voice_room_invite_detail, constraintLayoutInflate);
                                        if (frameLayoutIcdkqoxt2 != null) {
                                            i = R.id.img_voice_room_invite_android_down;
                                            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_invite_android_down, constraintLayoutInflate);
                                            if (imageViewIcdkqoxt != null) {
                                                i = R.id.img_voice_room_invite_avatar;
                                                ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_invite_avatar, constraintLayoutInflate);
                                                if (imageViewIcdkqoxt2 != null) {
                                                    i = R.id.img_voice_room_invite_bottom;
                                                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_invite_bottom, constraintLayoutInflate);
                                                    if (viewIcdkqoxt != null) {
                                                        i = R.id.img_voice_room_invite_ios_down;
                                                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_invite_ios_down, constraintLayoutInflate);
                                                        if (imageViewIcdkqoxt3 != null) {
                                                            i = R.id.img_voice_room_invite_my_code_copy;
                                                            ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_invite_my_code_copy, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt4 != null) {
                                                                i = R.id.img_voice_room_invite_top;
                                                                View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.img_voice_room_invite_top, constraintLayoutInflate);
                                                                if (viewIcdkqoxt2 != null) {
                                                                    i = R.id.iv_voice_room_invite_detail;
                                                                    ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_invite_detail, constraintLayoutInflate);
                                                                    if (imageViewIcdkqoxt5 != null) {
                                                                        i = R.id.svb_bar;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svb_bar, constraintLayoutInflate) != null) {
                                                                            i = R.id.tv_step_title1;
                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_title1, constraintLayoutInflate) != null) {
                                                                                i = R.id.tv_step_title2;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_title2, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_step_title3;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_title3, constraintLayoutInflate) != null) {
                                                                                        i = R.id.tv_voice_room_invite_android_down;
                                                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_android_down, constraintLayoutInflate);
                                                                                        if (textViewIcdkqoxt != null) {
                                                                                            i = R.id.tv_voice_room_invite_code2;
                                                                                            TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_code2, constraintLayoutInflate);
                                                                                            if (textViewIcdkqoxt2 != null) {
                                                                                                i = R.id.tv_voice_room_invite_code_tip;
                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_code_tip, constraintLayoutInflate) != null) {
                                                                                                    i = R.id.tv_voice_room_invite_code_tip2;
                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_code_tip2, constraintLayoutInflate) != null) {
                                                                                                        i = R.id.tv_voice_room_invite_commit;
                                                                                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_commit, constraintLayoutInflate);
                                                                                                        if (textViewIcdkqoxt3 != null) {
                                                                                                            i = R.id.tv_voice_room_invite_commit2;
                                                                                                            TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_commit2, constraintLayoutInflate);
                                                                                                            if (textViewIcdkqoxt4 != null) {
                                                                                                                i = R.id.tv_voice_room_invite_friends_tip;
                                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_friends_tip, constraintLayoutInflate) != null) {
                                                                                                                    i = R.id.tv_voice_room_invite_ios_down;
                                                                                                                    TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_ios_down, constraintLayoutInflate);
                                                                                                                    if (textViewIcdkqoxt5 != null) {
                                                                                                                        i = R.id.tv_voice_room_invite_my_code;
                                                                                                                        TextView textViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_my_code, constraintLayoutInflate);
                                                                                                                        if (textViewIcdkqoxt6 != null) {
                                                                                                                            i = R.id.tv_voice_room_invite_my_code_tip;
                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_my_code_tip, constraintLayoutInflate) != null) {
                                                                                                                                i = R.id.tv_voice_room_invite_nike;
                                                                                                                                MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_nike, constraintLayoutInflate);
                                                                                                                                if (marqueeTextViewIcdkqoxt != null) {
                                                                                                                                    i = R.id.tv_voice_room_invite_rules;
                                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_rules, constraintLayoutInflate) != null) {
                                                                                                                                        i = R.id.tv_voice_room_invite_title;
                                                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_title, constraintLayoutInflate) != null) {
                                                                                                                                            i = R.id.tv_voice_room_invite_total;
                                                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_total, constraintLayoutInflate) != null) {
                                                                                                                                                i = R.id.tv_voice_room_invite_total_invitees;
                                                                                                                                                TextView textViewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_total_invitees, constraintLayoutInflate);
                                                                                                                                                if (textViewIcdkqoxt7 != null) {
                                                                                                                                                    i = R.id.tv_voice_room_invite_total_reward;
                                                                                                                                                    TextView textViewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_voice_room_invite_total_reward, constraintLayoutInflate);
                                                                                                                                                    if (textViewIcdkqoxt8 != null) {
                                                                                                                                                        i = R.id.view_voice_room_invite_android_url;
                                                                                                                                                        View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_android_url, constraintLayoutInflate);
                                                                                                                                                        if (viewIcdkqoxt3 != null) {
                                                                                                                                                            i = R.id.view_voice_room_invite_code;
                                                                                                                                                            View viewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_code, constraintLayoutInflate);
                                                                                                                                                            if (viewIcdkqoxt4 != null) {
                                                                                                                                                                i = R.id.view_voice_room_invite_code2;
                                                                                                                                                                View viewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_code2, constraintLayoutInflate);
                                                                                                                                                                if (viewIcdkqoxt5 != null) {
                                                                                                                                                                    i = R.id.view_voice_room_invite_friends;
                                                                                                                                                                    View viewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_friends, constraintLayoutInflate);
                                                                                                                                                                    if (viewIcdkqoxt6 != null) {
                                                                                                                                                                        i = R.id.view_voice_room_invite_ios_url;
                                                                                                                                                                        View viewIcdkqoxt7 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_ios_url, constraintLayoutInflate);
                                                                                                                                                                        if (viewIcdkqoxt7 != null) {
                                                                                                                                                                            i = R.id.view_voice_room_invite_my_code;
                                                                                                                                                                            View viewIcdkqoxt8 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_my_code, constraintLayoutInflate);
                                                                                                                                                                            if (viewIcdkqoxt8 != null) {
                                                                                                                                                                                i = R.id.view_voice_room_invite_total;
                                                                                                                                                                                View viewIcdkqoxt9 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_total, constraintLayoutInflate);
                                                                                                                                                                                if (viewIcdkqoxt9 != null) {
                                                                                                                                                                                    i = R.id.view_voice_room_invite_total_invitees;
                                                                                                                                                                                    View viewIcdkqoxt10 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_total_invitees, constraintLayoutInflate);
                                                                                                                                                                                    if (viewIcdkqoxt10 != null) {
                                                                                                                                                                                        i = R.id.view_voice_room_invite_total_reward;
                                                                                                                                                                                        View viewIcdkqoxt11 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.view_voice_room_invite_total_reward, constraintLayoutInflate);
                                                                                                                                                                                        if (viewIcdkqoxt11 != null) {
                                                                                                                                                                                            return new mdeqsofl(constraintLayoutInflate, constraintLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, constraintLayoutIcdkqoxt3, editTextIcdkqoxt, frameLayoutIcdkqoxt, frameLayoutIcdkqoxt2, imageViewIcdkqoxt, imageViewIcdkqoxt2, viewIcdkqoxt, imageViewIcdkqoxt3, imageViewIcdkqoxt4, viewIcdkqoxt2, imageViewIcdkqoxt5, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, marqueeTextViewIcdkqoxt, textViewIcdkqoxt7, textViewIcdkqoxt8, viewIcdkqoxt3, viewIcdkqoxt4, viewIcdkqoxt5, viewIcdkqoxt6, viewIcdkqoxt7, viewIcdkqoxt8, viewIcdkqoxt9, viewIcdkqoxt10, viewIcdkqoxt11);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        vcdkgjlt();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        adynwesg().ivramyku.addTextChangedListener(new com.example.common.utils.rmykpgbt(adynwesg().rachnptu, 0));
        mdeqsofl mdeqsoflVarAdynwesg = adynwesg();
        mdeqsoflVarAdynwesg.vrdkhpbx.setColorFilter(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_FFFFFF, this));
        mdeqsofl mdeqsoflVarAdynwesg2 = adynwesg();
        mdeqsoflVarAdynwesg2.adhwqgfj.setOnClickListener(new ameqpsol(this, 3));
        mdeqsofl mdeqsoflVarAdynwesg3 = adynwesg();
        mdeqsoflVarAdynwesg3.ikhwpfjl.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(1));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rachnptu, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomInviteActivity.irdyhqob;
                VoiceRoomInviteActivity voiceRoomInviteActivity = this.rayksgxt;
                voiceRoomInviteActivity.dkqsgfxu().ivramyku(voiceRoomInviteActivity.adynwesg().ivramyku.getText().toString(), voiceRoomInviteActivity);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rmykpgbt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strIkhwpfjl;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomInviteActivity.irdyhqob;
                rhneqgoj rhneqgojVar = (rhneqgoj) this.rayksgxt.dkqsgfxu().ivramyku.rayksgxt();
                if (rhneqgojVar != null && (strIkhwpfjl = rhneqgojVar.ikhwpfjl()) != null) {
                    StringExtKt.cmnpsoju(strIkhwpfjl);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().myweqsfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strIkhwpfjl;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomInviteActivity.irdyhqob;
                rhneqgoj rhneqgojVar = (rhneqgoj) this.rayksgxt.dkqsgfxu().ivramyku.rayksgxt();
                if (rhneqgojVar != null && (strIkhwpfjl = rhneqgojVar.ikhwpfjl()) != null) {
                    StringExtKt.cmnpsoju(strIkhwpfjl);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                new VoiceRoomInviteRulesDialog().show(this.rayksgxt.getSupportFragmentManager(), "VoiceRoomInviteRulesDialog");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vrmdykex, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strRayksgxt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomInviteActivity.irdyhqob;
                rhneqgoj rhneqgojVar = (rhneqgoj) this.rayksgxt.dkqsgfxu().ivramyku.rayksgxt();
                if (rhneqgojVar != null && (strRayksgxt = rhneqgojVar.rayksgxt()) != null) {
                    StringExtKt.cmnpsoju(strRayksgxt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vryhnwqf, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strRayksgxt;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomInviteActivity.irdyhqob;
                rhneqgoj rhneqgojVar = (rhneqgoj) this.rayksgxt.dkqsgfxu().ivramyku.rayksgxt();
                if (rhneqgojVar != null && (strRayksgxt = rhneqgojVar.rayksgxt()) != null) {
                    StringExtKt.cmnpsoju(strRayksgxt);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rmdnweqx, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strIvramyku;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomInviteActivity.irdyhqob;
                rhneqgoj rhneqgojVar = (rhneqgoj) this.rayksgxt.dkqsgfxu().ivramyku.rayksgxt();
                if (rhneqgojVar != null && (strIvramyku = rhneqgojVar.ivramyku()) != null) {
                    StringExtKt.cmnpsoju(strIvramyku);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rcmdsgjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.VoiceRoomInviteActivity$initListener$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                String strIvramyku;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = VoiceRoomInviteActivity.irdyhqob;
                rhneqgoj rhneqgojVar = (rhneqgoj) this.rayksgxt.dkqsgfxu().ivramyku.rayksgxt();
                if (rhneqgojVar != null && (strIvramyku = rhneqgojVar.ivramyku()) != null) {
                    StringExtKt.cmnpsoju(strIvramyku);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}