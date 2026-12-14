package com.voiceroom.ui.activity.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.iramdesf;
import com.example.common.utils.pictureSelector.cmdkheqj;
import com.example.common.utils.pictureSelector.ivramyku;
import com.example.module_net.response.UserBean;
import com.tencent.mars.xlog.Log;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.dialog.voiceroomPreview.ConfirmVoiceRoomPreviewDialog;
import com.voiceroom.ui.viewmodel.VoiceRoomSetBackgroundViewModel;
import irckwqgf.rmykpgbt;
import ivdyfjbu.vmkneqpo;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;
import kotlin.text.rcmdsgjl;
import mdhnqpfx.ikhwpfjl;
import rcmqpgjt.cdykhepx;
import rcmqpgjt.irmneolu;
import rweobxtu.ameqpsol;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomSetBackgroundActivity extends BaseActivity<rykwsojt.vmkneqpo> {
    public BigDecimal cdhnwfbx;
    public boolean icdkqoxt;
    public ivramyku ihpsofjb;
    public int ircmdwst;
    public String ivhgbltu;
    public boolean myweqsfj;
    public String neqsfblt;
    public BigDecimal rachnptu;
    public boolean rcmdsgjl;
    public String rkepsjbu;
    public String rmkwqpsb;
    public String rweobxtu;
    public String vrdkhpbx;
    public final ViewModelLazy vrmdykex;
    public String irdyhqob = "";
    public String cmdkheqj = "";
    public String rmdnweqx = "";
    public String rmykpgbt = "FREE";
    public String vryhnwqf = "";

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

    public VoiceRoomSetBackgroundActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(VoiceRoomSetBackgroundViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final vmkneqpo invoke() {
                vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
        BigDecimal ZERO = BigDecimal.ZERO;
        cdhnwfbx.ivramyku(ZERO, "ZERO");
        this.cdhnwfbx = ZERO;
        this.rachnptu = new BigDecimal("1000000");
        this.ircmdwst = 30;
        this.icdkqoxt = true;
    }

    public static final BigDecimal dkqsgfxu(VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity, String str) {
        voiceRoomSetBackgroundActivity.getClass();
        if (str == null || str.length() == 0) {
            BigDecimal ZERO = BigDecimal.ZERO;
            cdhnwfbx.ivramyku(ZERO, "ZERO");
            return ZERO;
        }
        try {
            return new BigDecimal(rachnptu.cdhnwfbx(str, ",", ""));
        } catch (Exception unused) {
            BigDecimal bigDecimal = BigDecimal.ZERO;
            cdhnwfbx.ivramyku(bigDecimal, "{\n            BigDecimal.ZERO\n        }");
            return bigDecimal;
        }
    }

    public static final void ircdkpjt(VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity) {
        voiceRoomSetBackgroundActivity.getClass();
        cmdkheqj.cmnpsoju(voiceRoomSetBackgroundActivity, 1, false, 1, (ArrayList) null, true, false, 375.0f, 812.0f, 750, 1624, new rwefjblt.ivramyku(voiceRoomSetBackgroundActivity, 11), 4096);
    }

    public static final void irmysgfb(VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity) {
        voiceRoomSetBackgroundActivity.myweqsfj = true;
        voiceRoomSetBackgroundActivity.adynwesg().cmnpsoju.setVisibility(8);
        voiceRoomSetBackgroundActivity.adynwesg().cmdkheqj.setVisibility(0);
        voiceRoomSetBackgroundActivity.adynwesg().vrmdykex.setVisibility(8);
    }

    public static final void vayhefxu(VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity, String str) {
        voiceRoomSetBackgroundActivity.getClass();
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/activity/voiceroom_preview").withString("roomBackground", str).withString("roomCover", voiceRoomSetBackgroundActivity.irdyhqob).withString("roomName", voiceRoomSetBackgroundActivity.cmdkheqj).withString("micMode", voiceRoomSetBackgroundActivity.rmdnweqx).withString("freeMicType", voiceRoomSetBackgroundActivity.rmykpgbt).navigation();
    }

    public final void dyhsfjxt() {
        BigDecimal bigDecimal = this.rachnptu;
        String plainString = (bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros()).toPlainString();
        adynwesg().irdyhqob.setText(getString(R.string.voiceroom_text_customize_rule_format, new Object[]{plainString, String.valueOf(this.ircmdwst)}));
    }

    public final void iamdjlxu() {
        String str = this.vrdkhpbx;
        boolean z = str == null || str.length() == 0;
        boolean z2 = (z || this.rcmdsgjl || !this.icdkqoxt) ? false : true;
        adynwesg().cmnpsoju.setEnabled(z2);
        adynwesg().cmnpsoju.setAlpha(z2 ? 1.0f : 0.5f);
        adynwesg().vrmdykex.setVisibility((z || this.myweqsfj) ? 8 : 0);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        rmkpgoxt.cmnpsoju.cmnpsoju().cmdkheqj(vakesoft());
        vakesoft().adhwqgfj();
        vakesoft().ivramyku();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        rmkpgoxt.cmnpsoju.cmnpsoju().rmykpgbt(vakesoft());
        vakesoft().cmdkheqj.rmykpgbt(this);
        vakesoft().irdyhqob.rmykpgbt(this);
        vakesoft().ivramyku.rmykpgbt(this);
        vakesoft().adhwqgfj.rmykpgbt(this);
        vakesoft().ikhwpfjl.rmykpgbt(this);
        vakesoft().vrmdykex.rmykpgbt(this);
        rmykpgbt(false);
        super.onDestroy();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.activity_voice_room_set_background, (ViewGroup) null, false);
        int i = R.id.barrier_upload_section;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.barrier_upload_section, constraintLayoutInflate) != null) {
            i = R.id.btn_upload;
            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btn_upload, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.cl_step_1;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_step_1, constraintLayoutInflate) != null) {
                    i = R.id.cl_step_2;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_step_2, constraintLayoutInflate) != null) {
                        i = R.id.cl_step_3;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_step_3, constraintLayoutInflate) != null) {
                            i = R.id.cl_step_4;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_step_4, constraintLayoutInflate) != null) {
                                i = R.id.fl_image_container;
                                FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_image_container, constraintLayoutInflate);
                                if (frameLayoutIcdkqoxt != null) {
                                    i = R.id.iv_back;
                                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt != null) {
                                        i = R.id.iv_select_image_placeholder;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_select_image_placeholder, constraintLayoutInflate) != null) {
                                            i = R.id.iv_selected_image;
                                            ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_selected_image, constraintLayoutInflate);
                                            if (imageViewIcdkqoxt2 != null) {
                                                i = R.id.iv_step_1_icon;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_step_1_icon, constraintLayoutInflate) != null) {
                                                    i = R.id.iv_step_2_icon;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_step_2_icon, constraintLayoutInflate) != null) {
                                                        i = R.id.iv_step_3_icon;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_step_3_icon, constraintLayoutInflate) != null) {
                                                            i = R.id.iv_step_4_icon;
                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_step_4_icon, constraintLayoutInflate) != null) {
                                                                i = R.id.ll_select_image_placeholder;
                                                                LinearLayout linearLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_select_image_placeholder, constraintLayoutInflate);
                                                                if (linearLayoutIcdkqoxt != null) {
                                                                    ConstraintLayout constraintLayout = constraintLayoutInflate;
                                                                    i = R.id.on_click;
                                                                    View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.on_click, constraintLayoutInflate);
                                                                    if (viewIcdkqoxt != null) {
                                                                        i = R.id.tv_change_image;
                                                                        TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_change_image, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt2 != null) {
                                                                            i = R.id.tv_customize_rules;
                                                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_customize_rules, constraintLayoutInflate);
                                                                            if (textViewIcdkqoxt3 != null) {
                                                                                i = R.id.tv_how_to_customize_title;
                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_how_to_customize_title, constraintLayoutInflate) != null) {
                                                                                    i = R.id.tv_step_1_desc;
                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_1_desc, constraintLayoutInflate) != null) {
                                                                                        i = R.id.tv_step_1_title;
                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_1_title, constraintLayoutInflate) != null) {
                                                                                            i = R.id.tv_step_2_desc;
                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_2_desc, constraintLayoutInflate) != null) {
                                                                                                i = R.id.tv_step_2_title;
                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_2_title, constraintLayoutInflate) != null) {
                                                                                                    i = R.id.tv_step_3_desc;
                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_3_desc, constraintLayoutInflate) != null) {
                                                                                                        i = R.id.tv_step_3_title;
                                                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_3_title, constraintLayoutInflate) != null) {
                                                                                                            i = R.id.tv_step_4_desc;
                                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_4_desc, constraintLayoutInflate) != null) {
                                                                                                                i = R.id.tv_step_4_title;
                                                                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_step_4_title, constraintLayoutInflate) != null) {
                                                                                                                    i = R.id.tv_title;
                                                                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                                                                                                                        i = R.id.tv_under_review;
                                                                                                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_under_review, constraintLayoutInflate);
                                                                                                                        if (textViewIcdkqoxt4 != null) {
                                                                                                                            return new rykwsojt.vmkneqpo(constraintLayout, textViewIcdkqoxt, frameLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, linearLayoutIcdkqoxt, viewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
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

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        String strIkhwpfjl;
        CharSequence id;
        CharSequence charSequenceIvramyku;
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        UserBean.rayksgxt.getClass();
        UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
        if (userBeanAmeqpsol != null && (charSequenceIvramyku = userBeanAmeqpsol.ivramyku()) != null) {
            if (rachnptu.rmykpgbt(charSequenceIvramyku)) {
                charSequenceIvramyku = null;
            }
            if (charSequenceIvramyku == null || (strIkhwpfjl = rcmdsgjl.mdeqsofl(charSequenceIvramyku).toString()) == null) {
                if (userBeanAmeqpsol != null) {
                    strIkhwpfjl = ameqpsol.ikhwpfjl(System.currentTimeMillis(), "bg_");
                } else {
                    strIkhwpfjl = ameqpsol.ikhwpfjl(System.currentTimeMillis(), "bg_");
                }
            }
        } else if (userBeanAmeqpsol != null || (id = userBeanAmeqpsol.getId()) == null) {
            strIkhwpfjl = ameqpsol.ikhwpfjl(System.currentTimeMillis(), "bg_");
        } else {
            CharSequence charSequence = rachnptu.rmykpgbt(id) ? null : id;
            if (charSequence != null) {
                strIkhwpfjl = rcmdsgjl.mdeqsofl(charSequence).toString();
            } else {
                strIkhwpfjl = ameqpsol.ikhwpfjl(System.currentTimeMillis(), "bg_");
            }
        }
        this.vryhnwqf = strIkhwpfjl;
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$setupClickListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                if (voiceRoomSetBackgroundActivity.myweqsfj) {
                    Intent intent = new Intent();
                    intent.putExtra("newBackgroundName", voiceRoomSetBackgroundActivity.ivhgbltu);
                    intent.putExtra("newBackgroundImagePath", voiceRoomSetBackgroundActivity.rkepsjbu);
                    intent.putExtra("newBackgroundPreviewUrl", voiceRoomSetBackgroundActivity.rweobxtu);
                    intent.putExtra("newBackgroundId", voiceRoomSetBackgroundActivity.rmkwqpsb);
                    intent.putExtra("newBackgroundStatus", voiceRoomSetBackgroundActivity.neqsfblt);
                    voiceRoomSetBackgroundActivity.setResult(-1, intent);
                }
                voiceRoomSetBackgroundActivity.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$setupClickListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomSetBackgroundActivity.ircdkpjt(this.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$setupClickListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                if (!voiceRoomSetBackgroundActivity.myweqsfj) {
                    String str = voiceRoomSetBackgroundActivity.vrdkhpbx;
                    if (str == null || str.length() == 0) {
                        ikhwpfjl.cmnpsoju(voiceRoomSetBackgroundActivity.getString(R.string.voiceroom_text_click_to_select_image));
                    } else {
                        VoiceRoomSetBackgroundActivity.vayhefxu(voiceRoomSetBackgroundActivity, str);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().vrmdykex, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$setupClickListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                VoiceRoomSetBackgroundActivity.ircdkpjt(this.rayksgxt);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$setupClickListener$5
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v11, types: [com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$setupClickListener$5$1, kotlin.jvm.internal.Lambda] */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                BigDecimal bigDecimal = voiceRoomSetBackgroundActivity.rachnptu;
                String plainString = (bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros()).toPlainString();
                Object objIrdyhqob = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_voiceroom/dialog/preview_confirm_dialog");
                ConfirmVoiceRoomPreviewDialog confirmVoiceRoomPreviewDialog = objIrdyhqob instanceof ConfirmVoiceRoomPreviewDialog ? (ConfirmVoiceRoomPreviewDialog) objIrdyhqob : null;
                if (confirmVoiceRoomPreviewDialog != null) {
                    String string = voiceRoomSetBackgroundActivity.getString(R.string.voiceroom_text_confirm_upload_message);
                    cdhnwfbx.ivramyku(string, "getString(R.string.voice…t_confirm_upload_message)");
                    if (plainString == null) {
                        plainString = "";
                    }
                    confirmVoiceRoomPreviewDialog.rayksgxt = String.format(string, Arrays.copyOf(new Object[]{plainString}, 1));
                    confirmVoiceRoomPreviewDialog.ivramyku = voiceRoomSetBackgroundActivity.getString(R.string.voiceroom_text_confirm_upload_desc);
                    confirmVoiceRoomPreviewDialog.adhwqgfj = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$setupClickListener$5.1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            String str;
                            VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity2 = voiceRoomSetBackgroundActivity;
                            ivramyku ivramykuVar = voiceRoomSetBackgroundActivity2.ihpsofjb;
                            if (ivramykuVar == null || (str = voiceRoomSetBackgroundActivity2.vrdkhpbx) == null || str.length() == 0) {
                                ikhwpfjl.cmnpsoju(voiceRoomSetBackgroundActivity2.getString(R.string.voiceroom_text_click_to_select_image));
                            } else if (voiceRoomSetBackgroundActivity2.cdhnwfbx.compareTo(voiceRoomSetBackgroundActivity2.rachnptu) < 0) {
                                UserBean.rayksgxt.getClass();
                                UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                                if (userBeanAmeqpsol2 == null || !userBeanAmeqpsol2.irdyhqob()) {
                                    FragmentManager supportFragmentManager = voiceRoomSetBackgroundActivity2.getSupportFragmentManager();
                                    Fragment fragmentVmkneqpo = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager, "supportFragmentManager", DialogFragment.class);
                                    if (fragmentVmkneqpo == null || !fragmentVmkneqpo.isAdded()) {
                                        ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_common/dialog/go_charge", "tips", null, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(supportFragmentManager, DialogFragment.class.getName());
                                    }
                                } else {
                                    FragmentManager supportFragmentManager2 = voiceRoomSetBackgroundActivity2.getSupportFragmentManager();
                                    Fragment fragmentVmkneqpo2 = com.netease.nimlib.j.vmkneqpo.vmkneqpo(supportFragmentManager2, "supportFragmentManager", DialogFragment.class);
                                    if (fragmentVmkneqpo2 == null || !fragmentVmkneqpo2.isAdded()) {
                                        ((DialogFragment) vrmdykex.ikhwpfjl("/module_common/dialog/first_charge", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).showNow(supportFragmentManager2, DialogFragment.class.getName());
                                    }
                                }
                            } else if (!voiceRoomSetBackgroundActivity2.rcmdsgjl) {
                                voiceRoomSetBackgroundActivity2.rcmdsgjl = true;
                                voiceRoomSetBackgroundActivity2.iamdjlxu();
                                voiceRoomSetBackgroundActivity2.vakesoft().ikhwpfjl(ivramykuVar, voiceRoomSetBackgroundActivity2.vryhnwqf);
                            }
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    };
                    confirmVoiceRoomPreviewDialog.show(voiceRoomSetBackgroundActivity.getSupportFragmentManager(), "ConfirmVoiceRoomPreviewDialog");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        vakesoft().cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$observeViewModel$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                Log.d("加载定位", ".mShowLoadingState.observe(this) 触发 ");
                VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                if (!voiceRoomSetBackgroundActivity.isFinishing() && !voiceRoomSetBackgroundActivity.isDestroyed()) {
                    voiceRoomSetBackgroundActivity.rmykpgbt(zBooleanValue);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().irdyhqob.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$observeViewModel$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                if (zBooleanValue) {
                    String str = voiceRoomSetBackgroundActivity.vrdkhpbx;
                    if (str == null) {
                        str = "";
                    }
                    voiceRoomSetBackgroundActivity.adynwesg().adhwqgfj.setVisibility(8);
                    voiceRoomSetBackgroundActivity.adynwesg().ikhwpfjl.setVisibility(8);
                    voiceRoomSetBackgroundActivity.adynwesg().ivramyku.setVisibility(0);
                    com.example.common.utils.rcmdsgjl.ikhwpfjl(voiceRoomSetBackgroundActivity.adynwesg().ivramyku, str, iramdesf.vmkneqpo(202), iramdesf.vmkneqpo(243), (Integer) null, (Integer) null, false, 4080);
                    voiceRoomSetBackgroundActivity.adynwesg().vrmdykex.setVisibility(0);
                    voiceRoomSetBackgroundActivity.ryqsgofu();
                    voiceRoomSetBackgroundActivity.iamdjlxu();
                } else {
                    VoiceRoomSetBackgroundActivity.ircdkpjt(voiceRoomSetBackgroundActivity);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<cdykhepx, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$observeViewModel$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(cdykhepx cdykhepxVar) {
                cdykhepx cdykhepxVar2 = cdykhepxVar;
                String strAmeqpsol = cdykhepxVar2 != null ? cdykhepxVar2.ameqpsol() : null;
                VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                voiceRoomSetBackgroundActivity.cdhnwfbx = VoiceRoomSetBackgroundActivity.dkqsgfxu(voiceRoomSetBackgroundActivity, strAmeqpsol);
                voiceRoomSetBackgroundActivity.iamdjlxu();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<irmneolu, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$observeViewModel$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irmneolu irmneoluVar) {
                String strVmkneqpo;
                Boolean boolRayksgxt;
                Integer numIvramyku;
                Long lCmnpsoju;
                irmneolu irmneoluVar2 = irmneoluVar;
                VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                if (irmneoluVar2 != null && (lCmnpsoju = irmneoluVar2.cmnpsoju()) != null) {
                    BigDecimal bigDecimalValueOf = BigDecimal.valueOf(lCmnpsoju.longValue());
                    cdhnwfbx.ivramyku(bigDecimalValueOf, "valueOf(it)");
                    voiceRoomSetBackgroundActivity.rachnptu = bigDecimalValueOf;
                } else if (irmneoluVar2 != null && (strVmkneqpo = irmneoluVar2.vmkneqpo()) != null) {
                    voiceRoomSetBackgroundActivity.rachnptu = VoiceRoomSetBackgroundActivity.dkqsgfxu(voiceRoomSetBackgroundActivity, strVmkneqpo);
                }
                if (irmneoluVar2 != null && (numIvramyku = irmneoluVar2.ivramyku()) != null) {
                    voiceRoomSetBackgroundActivity.ircmdwst = numIvramyku.intValue();
                }
                voiceRoomSetBackgroundActivity.icdkqoxt = (irmneoluVar2 == null || (boolRayksgxt = irmneoluVar2.rayksgxt()) == null) ? true : boolRayksgxt.booleanValue();
                voiceRoomSetBackgroundActivity.dyhsfjxt();
                voiceRoomSetBackgroundActivity.iamdjlxu();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<VoiceRoomSetBackgroundViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$observeViewModel$5
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r7v18, types: [com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$showUploadSuccessDialog$1, kotlin.jvm.internal.Lambda] */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomSetBackgroundViewModel.vmkneqpo vmkneqpoVar) {
                ConfirmVoiceRoomPreviewDialog confirmVoiceRoomPreviewDialog;
                VoiceRoomSetBackgroundViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                Log.d("加载定位", "uploadStateLiveData.observe(this) 触发 ");
                final VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                if (!voiceRoomSetBackgroundActivity.isFinishing() && !voiceRoomSetBackgroundActivity.isDestroyed()) {
                    voiceRoomSetBackgroundActivity.rcmdsgjl = false;
                    voiceRoomSetBackgroundActivity.iamdjlxu();
                    if (vmkneqpoVar2 instanceof VoiceRoomSetBackgroundViewModel.vmkneqpo.cmnpsoju) {
                        Log.d("加载定位", "showUploadSuccessDialog() 触发 ");
                        if (!voiceRoomSetBackgroundActivity.isFinishing() && !voiceRoomSetBackgroundActivity.isDestroyed()) {
                            Object objIrdyhqob = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_voiceroom/dialog/preview_confirm_dialog");
                            confirmVoiceRoomPreviewDialog = objIrdyhqob instanceof ConfirmVoiceRoomPreviewDialog ? (ConfirmVoiceRoomPreviewDialog) objIrdyhqob : null;
                            if (confirmVoiceRoomPreviewDialog != null) {
                                confirmVoiceRoomPreviewDialog.rayksgxt = voiceRoomSetBackgroundActivity.getString(R.string.voiceroom_text_upload_success);
                                confirmVoiceRoomPreviewDialog.ivramyku = voiceRoomSetBackgroundActivity.getString(R.string.voiceroom_text_upload_success_desc);
                                confirmVoiceRoomPreviewDialog.ikhwpfjl = false;
                                confirmVoiceRoomPreviewDialog.adhwqgfj = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$showUploadSuccessDialog$1
                                    {
                                        super(0);
                                    }

                                    @Override // irckwqgf.vmkneqpo
                                    public final kotlin.cdhnwfbx invoke() {
                                        VoiceRoomSetBackgroundActivity.irmysgfb(voiceRoomSetBackgroundActivity);
                                        return kotlin.cdhnwfbx.vmkneqpo;
                                    }
                                };
                                confirmVoiceRoomPreviewDialog.show(voiceRoomSetBackgroundActivity.getSupportFragmentManager(), "ConfirmVoiceRoomPreviewDialog_success");
                            }
                        }
                        voiceRoomSetBackgroundActivity.vakesoft().adhwqgfj();
                    } else if (vmkneqpoVar2 instanceof VoiceRoomSetBackgroundViewModel.vmkneqpo.C٠٠٦٤vmkneqpo) {
                        String string = ((VoiceRoomSetBackgroundViewModel.vmkneqpo.C٠٠٦٤vmkneqpo) vmkneqpoVar2).vmkneqpo;
                        if (!voiceRoomSetBackgroundActivity.isFinishing() && !voiceRoomSetBackgroundActivity.isDestroyed()) {
                            Object objIrdyhqob2 = com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_voiceroom/dialog/preview_confirm_dialog");
                            confirmVoiceRoomPreviewDialog = objIrdyhqob2 instanceof ConfirmVoiceRoomPreviewDialog ? (ConfirmVoiceRoomPreviewDialog) objIrdyhqob2 : null;
                            if (confirmVoiceRoomPreviewDialog != null) {
                                confirmVoiceRoomPreviewDialog.rayksgxt = voiceRoomSetBackgroundActivity.getString(R.string.voiceroom_text_upload_failed_title);
                                if (string == null) {
                                    string = voiceRoomSetBackgroundActivity.getString(R.string.voiceroom_text_upload_failed_desc);
                                }
                                confirmVoiceRoomPreviewDialog.ivramyku = string;
                                confirmVoiceRoomPreviewDialog.ikhwpfjl = false;
                                confirmVoiceRoomPreviewDialog.show(voiceRoomSetBackgroundActivity.getSupportFragmentManager(), "ConfirmVoiceRoomPreviewDialog_failed");
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        vakesoft().vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<VoiceRoomSetBackgroundViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.voiceroomPreview.VoiceRoomSetBackgroundActivity$observeViewModel$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(VoiceRoomSetBackgroundViewModel.cmnpsoju cmnpsojuVar) {
                VoiceRoomSetBackgroundViewModel.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                VoiceRoomSetBackgroundActivity voiceRoomSetBackgroundActivity = this.rayksgxt;
                if (!voiceRoomSetBackgroundActivity.isFinishing() && !voiceRoomSetBackgroundActivity.isDestroyed() && cmnpsojuVar2 != null) {
                    voiceRoomSetBackgroundActivity.rmkwqpsb = cmnpsojuVar2.vmkneqpo;
                    voiceRoomSetBackgroundActivity.ivhgbltu = cmnpsojuVar2.cmnpsoju;
                    String str = cmnpsojuVar2.ameqpsol;
                    voiceRoomSetBackgroundActivity.rkepsjbu = str == null ? voiceRoomSetBackgroundActivity.vrdkhpbx : str;
                    String str2 = cmnpsojuVar2.rayksgxt;
                    if (str2 != null) {
                        str = str2;
                    } else if (str == null) {
                        str = voiceRoomSetBackgroundActivity.vrdkhpbx;
                    }
                    voiceRoomSetBackgroundActivity.rweobxtu = str;
                    voiceRoomSetBackgroundActivity.neqsfblt = cmnpsojuVar2.ivramyku;
                    VoiceRoomSetBackgroundActivity.irmysgfb(voiceRoomSetBackgroundActivity);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dyhsfjxt();
        iamdjlxu();
        ryqsgofu();
    }

    public final void ryqsgofu() {
        String str = this.vrdkhpbx;
        adynwesg().ameqpsol.setBackgroundResource(!(str == null || str.length() == 0) ? R.mipmap.bg_agency_online_user_upload : R.mipmap.bg_agency_online_user_noup);
    }

    public final VoiceRoomSetBackgroundViewModel vakesoft() {
        return (VoiceRoomSetBackgroundViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
    }
}