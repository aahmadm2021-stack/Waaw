package com.showroom.ui.activity.setting;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.pictureSelector.cmdkheqj;
import com.example.common.widget.RoundImageView;
import com.showroom.ui.dialog.setting.SRSetRoomNameDialog;
import com.showroom.ui.dialog.setting.SRSetRoomNoticeDialog;
import com.showroom.ui.viewmodel.setting.ShowRoomSettingViewModel;
import com.voiceroom.base.BaseActivity;
import irckwqgf.rmykpgbt;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import mdhnqpfx.ikhwpfjl;
import rwefjblt.ivramyku;

public final class ShowRoomSettingActivity extends BaseActivity<dykhpgtu.ameqpsol> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final ViewModelLazy irdyhqob;
    public String vrmdykex = "";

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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public ShowRoomSettingActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(ShowRoomSettingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$special$$inlined$viewModels$default$3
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

    public final ShowRoomSettingViewModel dkqsgfxu() {
        return (ShowRoomSettingViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
        imdkhjlx.vmkneqpo.ameqpsol(this);
        ShowRoomSettingViewModel showRoomSettingViewModelDkqsgfxu = dkqsgfxu();
        String str = this.vrmdykex;
        if (str != null) {
            showRoomSettingViewModelDkqsgfxu.vryhnwqf = str;
        }
        dkqsgfxu().adhwqgfj();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.activity_showroom_setting, (ViewGroup) null, false);
        int i = R.id.bgMask;
        View viewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.bgMask, constraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.clFuncSetAdmin;
            TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.clFuncSetAdmin, constraintLayoutInflate);
            if (textViewIcdkqoxt != null) {
                i = R.id.clFuncSetBlack;
                TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.clFuncSetBlack, constraintLayoutInflate);
                if (textViewIcdkqoxt2 != null) {
                    i = R.id.editDebutVoiceRoomTitle;
                    TextView textViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.editDebutVoiceRoomTitle, constraintLayoutInflate);
                    if (textViewIcdkqoxt3 != null) {
                        i = R.id.group_replace;
                        if (cdhnwfbx.icdkqoxt(R.id.group_replace, constraintLayoutInflate) != null) {
                            i = R.id.ibDebutPictureAdd;
                            RoundImageView roundImageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.ibDebutPictureAdd, constraintLayoutInflate);
                            if (roundImageViewIcdkqoxt != null) {
                                i = R.id.iv_back;
                                ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
                                if (imageViewIcdkqoxt != null) {
                                    i = R.id.iv_replace;
                                    ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_replace, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt2 != null) {
                                        i = R.id.roomBtnRoomSetConfirm;
                                        TextView textViewIcdkqoxt4 = cdhnwfbx.icdkqoxt(R.id.roomBtnRoomSetConfirm, constraintLayoutInflate);
                                        if (textViewIcdkqoxt4 != null) {
                                            i = R.id.tv_debut_voice_room_title_number;
                                            TextView textViewIcdkqoxt5 = cdhnwfbx.icdkqoxt(R.id.tv_debut_voice_room_title_number, constraintLayoutInflate);
                                            if (textViewIcdkqoxt5 != null) {
                                                i = R.id.tvOtherSetting;
                                                if (cdhnwfbx.icdkqoxt(R.id.tvOtherSetting, constraintLayoutInflate) != null) {
                                                    i = R.id.tv_replace;
                                                    TextView textViewIcdkqoxt6 = cdhnwfbx.icdkqoxt(R.id.tv_replace, constraintLayoutInflate);
                                                    if (textViewIcdkqoxt6 != null) {
                                                        i = R.id.tv_room_name;
                                                        if (cdhnwfbx.icdkqoxt(R.id.tv_room_name, constraintLayoutInflate) != null) {
                                                            i = R.id.tv_room_name_icon;
                                                            if (cdhnwfbx.icdkqoxt(R.id.tv_room_name_icon, constraintLayoutInflate) != null) {
                                                                i = R.id.v_input_notice_content;
                                                                View viewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.v_input_notice_content, constraintLayoutInflate);
                                                                if (viewIcdkqoxt2 != null) {
                                                                    i = R.id.v_input_room_name;
                                                                    View viewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.v_input_room_name, constraintLayoutInflate);
                                                                    if (viewIcdkqoxt3 != null) {
                                                                        i = R.id.voice_room_edit_room_set_content;
                                                                        TextView textViewIcdkqoxt7 = cdhnwfbx.icdkqoxt(R.id.voice_room_edit_room_set_content, constraintLayoutInflate);
                                                                        if (textViewIcdkqoxt7 != null) {
                                                                            i = R.id.voice_room_tv_room_set_content;
                                                                            if (cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_set_content, constraintLayoutInflate) != null) {
                                                                                i = R.id.voice_room_tv_room_set_content_count;
                                                                                TextView textViewIcdkqoxt8 = cdhnwfbx.icdkqoxt(R.id.voice_room_tv_room_set_content_count, constraintLayoutInflate);
                                                                                if (textViewIcdkqoxt8 != null) {
                                                                                    return new dykhpgtu.ameqpsol(constraintLayoutInflate, viewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, roundImageViewIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, textViewIcdkqoxt4, textViewIcdkqoxt5, textViewIcdkqoxt6, viewIcdkqoxt2, viewIcdkqoxt3, textViewIcdkqoxt7, textViewIcdkqoxt8);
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
    public final void vrahqpbl() {
        hnqsgjbt.ameqpsol(adynwesg().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().adhwqgfj, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = ShowRoomSettingActivity.cmdkheqj;
                ShowRoomSettingActivity showRoomSettingActivity = this.rayksgxt;
                showRoomSettingActivity.getClass();
                cmdkheqj.cmnpsoju(showRoomSettingActivity, 1, true, 1, (ArrayList) null, false, false, 170.0f, 218.0f, 680, 872, new ivramyku(showRoomSettingActivity, 7), 28864);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = ShowRoomSettingActivity.cmdkheqj;
                final ShowRoomSettingActivity showRoomSettingActivity = this.rayksgxt;
                String str = (String) showRoomSettingActivity.dkqsgfxu().ikhwpfjl.rayksgxt();
                if (str == null) {
                    str = "";
                }
                SRSetRoomNameDialog sRSetRoomNameDialog = new SRSetRoomNameDialog();
                FragmentManager supportFragmentManager = showRoomSettingActivity.getSupportFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                sRSetRoomNameDialog.mdkepoxu(supportFragmentManager, str, new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$showRoomName$1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(String str2) {
                        String it2 = str2;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        ShowRoomSettingViewModel showRoomSettingViewModelDkqsgfxu = showRoomSettingActivity.dkqsgfxu();
                        showRoomSettingViewModelDkqsgfxu.ikhwpfjl.ihpsofjb(it2);
                        showRoomSettingViewModelDkqsgfxu.rmdnweqx.ihpsofjb(Boolean.TRUE);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().vrdkhpbx, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                int i = ShowRoomSettingActivity.cmdkheqj;
                final ShowRoomSettingActivity showRoomSettingActivity = this.rayksgxt;
                String str = (String) showRoomSettingActivity.dkqsgfxu().cmdkheqj.rayksgxt();
                if (str == null) {
                    str = "";
                }
                SRSetRoomNoticeDialog sRSetRoomNoticeDialog = new SRSetRoomNoticeDialog();
                FragmentManager supportFragmentManager = showRoomSettingActivity.getSupportFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                sRSetRoomNoticeDialog.iadhwegf(supportFragmentManager, str, new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$showRoomNotice$1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(String str2) {
                        String it2 = str2;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it2, "it");
                        ShowRoomSettingViewModel showRoomSettingViewModelDkqsgfxu = showRoomSettingActivity.dkqsgfxu();
                        showRoomSettingViewModelDkqsgfxu.cmdkheqj.ihpsofjb(it2);
                        showRoomSettingViewModelDkqsgfxu.rmdnweqx.ihpsofjb(Boolean.TRUE);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/black_list").withString("roomId", this.rayksgxt.vrmdykex).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/admins_set").withString("roomId", this.rayksgxt.vrmdykex).navigation();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().irdyhqob, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.dkqsgfxu().ikhwpfjl();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        ShowRoomSettingViewModel showRoomSettingViewModelDkqsgfxu = dkqsgfxu();
        showRoomSettingViewModelDkqsgfxu.adhwqgfj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ShowRoomSettingViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ShowRoomSettingViewModel.vmkneqpo vmkneqpoVar) {
                ShowRoomSettingViewModel.vmkneqpo it = vmkneqpoVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it.vmkneqpo;
                ShowRoomSettingActivity showRoomSettingActivity = this.rayksgxt;
                showRoomSettingActivity.rmykpgbt(z);
                if (it.cmnpsoju) {
                    ikhwpfjl.vmkneqpo(R.string.showroom_text_set_room_info_success);
                    showRoomSettingActivity.finish();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().rmykpgbt.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                TextView textView = this.rayksgxt.adynwesg().ameqpsol;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.clFuncSetAdmin");
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                hnqsgjbt.adhwqgfj(textView, it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    ShowRoomSettingActivity showRoomSettingActivity = this.rayksgxt;
                    RoundImageView roundImageView = showRoomSettingActivity.adynwesg().adhwqgfj;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(roundImageView, "mBinding.ibDebutPictureAdd");
                    myweqsfj.rmdnweqx(roundImageView, str2);
                    View view = showRoomSettingActivity.adynwesg().cmnpsoju;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(view, "mBinding.bgMask");
                    hnqsgjbt.adhwqgfj(view, true);
                    ImageView imageView = showRoomSettingActivity.adynwesg().vrmdykex;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(imageView, "mBinding.ivReplace");
                    hnqsgjbt.adhwqgfj(imageView, true);
                    TextView textView = showRoomSettingActivity.adynwesg().rmdnweqx;
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(textView, "mBinding.tvReplace");
                    hnqsgjbt.adhwqgfj(textView, true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$11
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    ShowRoomSettingActivity showRoomSettingActivity = this.rayksgxt;
                    showRoomSettingActivity.adynwesg().ivramyku.setText(str2);
                    showRoomSettingActivity.adynwesg().cmdkheqj.setText(str2.length() + "/30");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$12
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    ShowRoomSettingActivity showRoomSettingActivity = this.rayksgxt;
                    showRoomSettingActivity.adynwesg().vrdkhpbx.setText(str2);
                    showRoomSettingActivity.adynwesg().vryhnwqf.setText(str2.length() + "/200");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().rmdnweqx.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.setting.ShowRoomSettingActivity$initListener$13
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean it = bool;
                dykhpgtu.ameqpsol ameqpsolVarAdynwesg = this.rayksgxt.adynwesg();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(it, "it");
                ameqpsolVarAdynwesg.irdyhqob.setEnabled(it.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
    }
}