package com.showroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.beauty.dialog.BeautySettingDialog;
import com.beauty.manager.BeautyManager;
import com.beauty.manager.BeautyResourceDownloader;
import com.example.common.basemvp.dialog.vrmdykex;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.RtcBluetoothPermissionMonitor;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.log.L;
import com.example.common.utils.myweqsfj;
import com.example.common.utils.pictureSelector.cmdkheqj;
import com.example.common.utils.rcmdsgjl;
import com.example.common.utils.vmnepjlt;
import com.example.common.widget.RoundImageView;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonRoomLiveConfigdata;
import com.showroom.services.RtcService;
import com.showroom.services.ServiceManager;
import com.showroom.ui.dialog.setting.SRSetRoomNameDialog;
import com.showroom.ui.viewmodel.home.SRStartLiveViewModel;
import com.showroom.ui.viewmodel.preview.ShowRoomPreviewViewModel;
import com.ss.bytertc.engine.RTCVideo;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoOrientation;
import com.ss.bytertc.engine.type.PublishFallbackOption;
import com.voiceroom.base.BaseActivity;
import dykhpgtu.cmnpsoju;
import irckwqgf.rmykpgbt;
import irkhnesg.rayksgxt;
import ivdyfjbu.vmkneqpo;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;
import rcmqpgjt.acmynblt;
import rwefjblt.ivramyku;

public final class ShowRoomPreviewActivity extends BaseActivity<cmnpsoju> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public boolean cmdkheqj;
    public final ViewModelLazy irdyhqob;
    public final ViewModelLazy vrmdykex;

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(rmykpgbt function) {
            cdhnwfbx.adhwqgfj(function, "function");
            this.vmkneqpo = (Lambda) function;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof ihpsofjb)) {
                return false;
            }
            return cdhnwfbx.vmkneqpo(this.vmkneqpo, ((ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public ShowRoomPreviewActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.vrmdykex = new ViewModelLazy(ircmdwst.vmkneqpo(ShowRoomPreviewViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$special$$inlined$viewModels$default$3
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
        this.irdyhqob = new ViewModelLazy(ircmdwst.vmkneqpo(SRStartLiveViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$special$$inlined$viewModels$default$6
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
    }

    public final ShowRoomPreviewViewModel dkqsgfxu() {
        return (ShowRoomPreviewViewModel) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu().ikhwpfjl();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void onDestroy() {
        super.onDestroy();
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(128);
        }
        adynwesg().vryhnwqf.removeAllViews();
        if (this.cmdkheqj) {
            return;
        }
        ServiceManager.ameqpsol();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.activity_showroom_preview, (ViewGroup) null, false);
        int i = R.id.beauty_icon;
        ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.beauty_icon, constraintLayoutInflate);
        if (imageViewIcdkqoxt != null) {
            i = R.id.bg_room_name;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_room_name, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.bottom_line;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
                    i = R.id.but_start;
                    TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.but_start, constraintLayoutInflate);
                    if (textViewIcdkqoxt != null) {
                        i = R.id.close_view;
                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.close_view, constraintLayoutInflate);
                        if (imageViewIcdkqoxt2 != null) {
                            i = R.id.countdown_bg;
                            View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.countdown_bg, constraintLayoutInflate);
                            if (viewIcdkqoxt2 != null) {
                                i = R.id.countdown_context;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.countdown_context, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.coverMask;
                                    View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.coverMask, constraintLayoutInflate);
                                    if (viewIcdkqoxt3 != null) {
                                        i = R.id.edit_debut_voice_room_title;
                                        TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edit_debut_voice_room_title, constraintLayoutInflate);
                                        if (textViewIcdkqoxt3 != null) {
                                            i = R.id.fill_data;
                                            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fill_data, constraintLayoutInflate);
                                            if (constraintLayoutIcdkqoxt != null) {
                                                i = R.id.iv_debut_picture_add;
                                                RoundImageView roundImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_debut_picture_add, constraintLayoutInflate);
                                                if (roundImageViewIcdkqoxt != null) {
                                                    i = R.id.iv_replace;
                                                    ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_replace, constraintLayoutInflate);
                                                    if (imageViewIcdkqoxt3 != null) {
                                                        i = R.id.live_connect;
                                                        ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.live_connect, constraintLayoutInflate);
                                                        if (imageViewIcdkqoxt4 != null) {
                                                            i = R.id.mirror_icon;
                                                            ImageView imageViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.mirror_icon, constraintLayoutInflate);
                                                            if (imageViewIcdkqoxt5 != null) {
                                                                i = R.id.previewFrameLayout;
                                                                FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.previewFrameLayout, constraintLayoutInflate);
                                                                if (frameLayoutIcdkqoxt != null) {
                                                                    i = R.id.ready_live_title;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ready_live_title, constraintLayoutInflate) != null) {
                                                                        i = R.id.sbv_top_space;
                                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_top_space, constraintLayoutInflate) != null) {
                                                                            i = R.id.start_animation;
                                                                            ConstraintLayout constraintLayoutIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.start_animation, constraintLayoutInflate);
                                                                            if (constraintLayoutIcdkqoxt2 != null) {
                                                                                i = R.id.switch_icon;
                                                                                ImageView imageViewIcdkqoxt6 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.switch_icon, constraintLayoutInflate);
                                                                                if (imageViewIcdkqoxt6 != null) {
                                                                                    i = R.id.tv_debut_voice_room_title_number;
                                                                                    TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_debut_voice_room_title_number, constraintLayoutInflate);
                                                                                    if (textViewIcdkqoxt4 != null) {
                                                                                        i = R.id.tv_replace;
                                                                                        TextView textViewIcdkqoxt5 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_replace, constraintLayoutInflate);
                                                                                        if (textViewIcdkqoxt5 != null) {
                                                                                            i = R.id.tv_room_name;
                                                                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_room_name, constraintLayoutInflate) != null) {
                                                                                                return new cmnpsoju(constraintLayoutInflate, imageViewIcdkqoxt, viewIcdkqoxt, textViewIcdkqoxt, imageViewIcdkqoxt2, viewIcdkqoxt2, textViewIcdkqoxt2, viewIcdkqoxt3, textViewIcdkqoxt3, constraintLayoutIcdkqoxt, roundImageViewIcdkqoxt, imageViewIcdkqoxt3, imageViewIcdkqoxt4, imageViewIcdkqoxt5, frameLayoutIcdkqoxt, constraintLayoutIcdkqoxt2, imageViewIcdkqoxt6, textViewIcdkqoxt4, textViewIcdkqoxt5);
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
    public final void rkepsjbu() throws NullPointerException {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(128);
        }
        TextureView textureView = new TextureView(this);
        adynwesg().vryhnwqf.removeAllViews();
        adynwesg().vryhnwqf.addView(textureView);
        RtcService rtcServiceVmkneqpo = ServiceManager.vmkneqpo();
        irkhnesg.cmnpsoju cmnpsojuVar = rtcServiceVmkneqpo.rmykpgbt;
        if (cmnpsojuVar != null) {
            String str = cmnpsojuVar.ameqpsol;
            L.ameqpsol(str, "setRtcLocalRenderView");
            VideoCanvas videoCanvas = new VideoCanvas();
            videoCanvas.renderView = textureView;
            videoCanvas.renderMode = 1;
            RTCVideo rTCVideo = cmnpsojuVar.rayksgxt;
            if (rTCVideo != null) {
                rTCVideo.setLocalVideoCanvas(StreamIndex.STREAM_INDEX_MAIN, videoCanvas);
            }
            RTCVideo rTCVideo2 = cmnpsojuVar.rayksgxt;
            Integer numValueOf = rTCVideo2 != null ? Integer.valueOf(rTCVideo2.enableSimulcastMode(true)) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                L.ameqpsol(str, "开启联播模式成功：" + numValueOf);
                RTCVideo rTCVideo3 = cmnpsojuVar.rayksgxt;
                if (rTCVideo3 != null) {
                    rayksgxt.vmkneqpo.getClass();
                    rTCVideo3.setVideoEncoderConfig(rayksgxt.rayksgxt);
                }
                RTCVideo rTCVideo4 = cmnpsojuVar.rayksgxt;
                L.ameqpsol(str, "开启发布端音视频流回退选项：" + (rTCVideo4 != null ? Integer.valueOf(rTCVideo4.setPublishFallbackOption(PublishFallbackOption.SIMULCAST_SMALL_VIDEO_ONLY)) : null));
            } else {
                L.ameqpsol(str, "开启联播模式失败，错误码：" + numValueOf);
            }
            RTCVideo rTCVideo5 = cmnpsojuVar.rayksgxt;
            if (rTCVideo5 != null) {
                rayksgxt.vmkneqpo.getClass();
                rTCVideo5.setVideoCaptureConfig(rayksgxt.cmnpsoju);
            }
            RTCVideo rTCVideo6 = cmnpsojuVar.rayksgxt;
            if (rTCVideo6 != null) {
                rTCVideo6.startVideoCapture();
            }
            RTCVideo rTCVideo7 = cmnpsojuVar.rayksgxt;
            if (rTCVideo7 != null && rTCVideo7.startAudioCapture() == 0) {
                Handler handler = RtcBluetoothPermissionMonitor.vmkneqpo;
                if (Build.VERSION.SDK_INT >= 31) {
                    RtcBluetoothPermissionMonitor.vmkneqpo.post(new vmnepjlt(cmnpsojuVar, 1));
                }
            }
            RTCVideo rTCVideo8 = cmnpsojuVar.rayksgxt;
            if (rTCVideo8 != null) {
                rTCVideo8.setVideoOrientation(VideoOrientation.PORTRAIT);
            }
        }
        rtcServiceVmkneqpo.rmdnweqx = true;
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        hnqsgjbt.ameqpsol(adynwesg().ivramyku, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().rmdnweqx, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = ShowRoomPreviewActivity.rmdnweqx;
                ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                showRoomPreviewActivity.getClass();
                cmdkheqj.cmnpsoju(showRoomPreviewActivity, 1, true, 1, (ArrayList) null, false, false, 170.0f, 218.0f, 680, 872, new ivramyku(showRoomPreviewActivity, 6), 28864);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().irdyhqob, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                int i = ShowRoomPreviewActivity.rmdnweqx;
                final ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                String str = (String) showRoomPreviewActivity.dkqsgfxu().cmdkheqj.rayksgxt();
                if (str == null) {
                    str = "";
                }
                SRSetRoomNameDialog sRSetRoomNameDialog = new SRSetRoomNameDialog();
                FragmentManager supportFragmentManager = showRoomPreviewActivity.getSupportFragmentManager();
                cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                sRSetRoomNameDialog.mdkepoxu(supportFragmentManager, str, new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$showRoomName$1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(String str2) {
                        String it2 = str2;
                        cdhnwfbx.adhwqgfj(it2, "it");
                        int i2 = ShowRoomPreviewActivity.rmdnweqx;
                        showRoomPreviewActivity.dkqsgfxu().rmdnweqx(it2);
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().rachnptu, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$4
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ServiceManager.vmkneqpo().vrmdykex(null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().vrdkhpbx, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$5
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                ServiceManager.vmkneqpo().irdyhqob(null);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        dkqsgfxu().rmdnweqx.adhwqgfj(this, new vmkneqpo(new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$6
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) {
                SRCommonRoomLiveConfigdata sRCommonRoomLiveConfigdataIvramyku;
                Boolean boolVmkneqpo;
                SRCommonRoomLiveConfigdata sRCommonRoomLiveConfigdataIvramyku2;
                Boolean boolCmnpsoju;
                SRCommonRoomInfoBean sRCommonRoomInfoBean2 = sRCommonRoomInfoBean;
                if (sRCommonRoomInfoBean2 != null && (sRCommonRoomLiveConfigdataIvramyku2 = sRCommonRoomInfoBean2.ivramyku()) != null && (boolCmnpsoju = sRCommonRoomLiveConfigdataIvramyku2.cmnpsoju()) != null) {
                    ServiceManager.vmkneqpo().irdyhqob(boolCmnpsoju);
                }
                if (sRCommonRoomInfoBean2 != null && (sRCommonRoomLiveConfigdataIvramyku = sRCommonRoomInfoBean2.ivramyku()) != null && (boolVmkneqpo = sRCommonRoomLiveConfigdataIvramyku.vmkneqpo()) != null) {
                    ServiceManager.vmkneqpo().vrmdykex(boolVmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        hnqsgjbt.ameqpsol(adynwesg().cmnpsoju, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                irkhnesg.cmnpsoju cmnpsojuVar = ServiceManager.vmkneqpo().rmykpgbt;
                BeautyManager beautyManager = cmnpsojuVar != null ? cmnpsojuVar.adhwqgfj : null;
                if (beautyManager != null) {
                    BeautySettingDialog.vmkneqpo vmkneqpoVar = BeautySettingDialog.vryhnwqf;
                    ShowRoomPreviewActivity$initListener$7$1$dialog$1 downloadSuccess = new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$7$1$dialog$1
                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            ServiceManager.vmkneqpo().adhwqgfj();
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    };
                    vmkneqpoVar.getClass();
                    cdhnwfbx.adhwqgfj(downloadSuccess, "downloadSuccess");
                    BeautySettingDialog beautySettingDialog = new BeautySettingDialog();
                    beautySettingDialog.adhwqgfj = beautyManager;
                    beautySettingDialog.cmdkheqj = downloadSuccess;
                    beautySettingDialog.show(this.rayksgxt.getSupportFragmentManager(), "BeautySettingDialog");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        dkqsgfxu().vrmdykex();
        dkqsgfxu().rachnptu.adhwqgfj(this, new vmkneqpo(new rmykpgbt<acmynblt, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$8
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(acmynblt acmynbltVar) {
                acmynblt acmynbltVar2 = acmynbltVar;
                String str = BeautyResourceDownloader.vmkneqpo;
                String strAmeqpsol = acmynbltVar2.ameqpsol();
                if (strAmeqpsol == null) {
                    strAmeqpsol = "";
                }
                BeautyResourceDownloader.cmnpsoju = strAmeqpsol;
                String strCmnpsoju = acmynbltVar2.cmnpsoju();
                BeautyResourceDownloader.vmkneqpo = strCmnpsoju != null ? strCmnpsoju : "";
                if (BeautyResourceDownloader.cmnpsoju()) {
                    ServiceManager.vmkneqpo().adhwqgfj();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        hnqsgjbt.ameqpsol(adynwesg().ihpsofjb, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$9
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        hnqsgjbt.ameqpsol(adynwesg().rayksgxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$10
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                final ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo((FragmentActivity) showRoomPreviewActivity), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$10.1
                    {
                        super(1);
                    }

                    @Override // irckwqgf.rmykpgbt
                    public final kotlin.cdhnwfbx invoke(Boolean bool) {
                        irckwqgf.vmkneqpo<kotlin.cdhnwfbx> vmkneqpoVar;
                        irckwqgf.vmkneqpo vmkneqpoVar2;
                        if (bool.booleanValue()) {
                            String str = rcmdsgjl.ameqpsol;
                            if (str != null && str.length() != 0 && (vmkneqpoVar2 = rcmdsgjl.rayksgxt) != null) {
                                vmkneqpoVar2.invoke();
                            }
                            String str2 = com.showroom.cmnpsoju.ameqpsol;
                            if (str2 != null && str2.length() != 0 && (vmkneqpoVar = com.showroom.cmnpsoju.rayksgxt) != null) {
                                vmkneqpoVar.invoke();
                            }
                            int i = ShowRoomPreviewActivity.rmdnweqx;
                            ((SRStartLiveViewModel) showRoomPreviewActivity.irdyhqob.getValue()).vrmdykex();
                        } else {
                            ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_live_permission_error));
                        }
                        return kotlin.cdhnwfbx.vmkneqpo;
                    }
                });
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        dkqsgfxu().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$11
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                    RoundImageView roundImageView = showRoomPreviewActivity.adynwesg().rmdnweqx;
                    cdhnwfbx.ivramyku(roundImageView, "mBinding.ivDebutPictureAdd");
                    myweqsfj.rmdnweqx(roundImageView, str2);
                    View view = showRoomPreviewActivity.adynwesg().vrmdykex;
                    cdhnwfbx.ivramyku(view, "mBinding.coverMask");
                    hnqsgjbt.adhwqgfj(view, true);
                    ImageView imageView = showRoomPreviewActivity.adynwesg().rmykpgbt;
                    cdhnwfbx.ivramyku(imageView, "mBinding.ivReplace");
                    hnqsgjbt.adhwqgfj(imageView, true);
                    TextView textView = showRoomPreviewActivity.adynwesg().rcmdsgjl;
                    cdhnwfbx.ivramyku(textView, "mBinding.tvReplace");
                    hnqsgjbt.adhwqgfj(textView, true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$12
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                    RoundImageView roundImageView = showRoomPreviewActivity.adynwesg().rmdnweqx;
                    cdhnwfbx.ivramyku(roundImageView, "mBinding.ivDebutPictureAdd");
                    myweqsfj.rmdnweqx(roundImageView, str2);
                    View view = showRoomPreviewActivity.adynwesg().vrmdykex;
                    cdhnwfbx.ivramyku(view, "mBinding.coverMask");
                    hnqsgjbt.adhwqgfj(view, true);
                    ImageView imageView = showRoomPreviewActivity.adynwesg().rmykpgbt;
                    cdhnwfbx.ivramyku(imageView, "mBinding.ivReplace");
                    hnqsgjbt.adhwqgfj(imageView, true);
                    TextView textView = showRoomPreviewActivity.adynwesg().rcmdsgjl;
                    cdhnwfbx.ivramyku(textView, "mBinding.tvReplace");
                    hnqsgjbt.adhwqgfj(textView, true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$13
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                if (str2 == null || str2.length() == 0) {
                    showRoomPreviewActivity.adynwesg().irdyhqob.setText(showRoomPreviewActivity.getString(R.string.text_debut_edit_title_hint));
                    showRoomPreviewActivity.adynwesg().irdyhqob.setTextColor(showRoomPreviewActivity.getColor(R.color.color_80FFFFFF));
                } else {
                    showRoomPreviewActivity.adynwesg().irdyhqob.setText(str2);
                    showRoomPreviewActivity.adynwesg().irdyhqob.setTextColor(showRoomPreviewActivity.getColor(R.color.color_white));
                }
                showRoomPreviewActivity.adynwesg().ircmdwst.setText((str2 != null ? str2.length() : 0) + "/30");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ShowRoomPreviewViewModel showRoomPreviewViewModelDkqsgfxu = dkqsgfxu();
        showRoomPreviewViewModelDkqsgfxu.rmykpgbt.adhwqgfj(this, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$14
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String it = str;
                cdhnwfbx.adhwqgfj(it, "it");
                ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                showRoomPreviewActivity.adynwesg().ikhwpfjl.setText(it);
                if (it.equals("0")) {
                    showRoomPreviewActivity.dkqsgfxu().irdyhqob();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ShowRoomPreviewViewModel showRoomPreviewViewModelDkqsgfxu2 = dkqsgfxu();
        showRoomPreviewViewModelDkqsgfxu2.cdhnwfbx.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$15
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().vryhnwqf.adhwqgfj(this, new vmkneqpo(new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$16
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) throws NullPointerException {
                SRCommonRoomInfoBean it = sRCommonRoomInfoBean;
                cdhnwfbx.ivramyku(it, "it");
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/showroom_list").withSerializable("roomInfo", it).navigation();
                ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                showRoomPreviewActivity.cmdkheqj = true;
                RtcService rtcServiceVmkneqpo = ServiceManager.vmkneqpo();
                Boolean bool = Boolean.FALSE;
                irkhnesg.cmnpsoju cmnpsojuVar = rtcServiceVmkneqpo.rmykpgbt;
                if (cmnpsojuVar != null) {
                    L.ameqpsol(cmnpsojuVar.ameqpsol, "cleanRtcLocalRenderView");
                    if (bool.equals(Boolean.TRUE)) {
                        RTCVideo rTCVideo = cmnpsojuVar.rayksgxt;
                        if (rTCVideo != null) {
                            rTCVideo.stopVideoCapture();
                        }
                        RTCVideo rTCVideo2 = cmnpsojuVar.rayksgxt;
                        if (rTCVideo2 != null) {
                            rTCVideo2.stopAudioCapture();
                        }
                        RtcBluetoothPermissionMonitor.vmkneqpo(cmnpsojuVar);
                    }
                    VideoCanvas videoCanvas = new VideoCanvas();
                    videoCanvas.renderView = null;
                    RTCVideo rTCVideo3 = cmnpsojuVar.rayksgxt;
                    if (rTCVideo3 != null) {
                        rTCVideo3.setLocalVideoCanvas(StreamIndex.STREAM_INDEX_MAIN, videoCanvas);
                    }
                }
                rtcServiceVmkneqpo.rmdnweqx = false;
                showRoomPreviewActivity.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dkqsgfxu().irdyhqob.adhwqgfj(this, new vmkneqpo(new rmykpgbt<ShowRoomPreviewViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$17
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(ShowRoomPreviewViewModel.vmkneqpo vmkneqpoVar) {
                ShowRoomPreviewViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                if (vmkneqpoVar2 != null) {
                    boolean z = vmkneqpoVar2 instanceof ShowRoomPreviewViewModel.vmkneqpo.cmnpsoju;
                    ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                    if (z) {
                        ConstraintLayout constraintLayout = showRoomPreviewActivity.adynwesg().cmdkheqj;
                        cdhnwfbx.ivramyku(constraintLayout, "mBinding.fillData");
                        hnqsgjbt.adhwqgfj(constraintLayout, true);
                        ConstraintLayout constraintLayout2 = showRoomPreviewActivity.adynwesg().cdhnwfbx;
                        cdhnwfbx.ivramyku(constraintLayout2, "mBinding.startAnimation");
                        hnqsgjbt.adhwqgfj(constraintLayout2, false);
                        showRoomPreviewActivity.adynwesg().rayksgxt.setText(showRoomPreviewActivity.getString(R.string.text_live_start));
                        showRoomPreviewActivity.adynwesg().rayksgxt.setBackgroundResource(R.drawable.bg_ffffff_r37);
                        cmnpsoju cmnpsojuVarAdynwesg = showRoomPreviewActivity.adynwesg();
                        cmnpsojuVarAdynwesg.rayksgxt.setTextColor(showRoomPreviewActivity.getColor(R.color.color_b1b1b1));
                    } else if (vmkneqpoVar2 instanceof ShowRoomPreviewViewModel.vmkneqpo.ameqpsol) {
                        ConstraintLayout constraintLayout3 = showRoomPreviewActivity.adynwesg().cmdkheqj;
                        cdhnwfbx.ivramyku(constraintLayout3, "mBinding.fillData");
                        hnqsgjbt.adhwqgfj(constraintLayout3, true);
                        ConstraintLayout constraintLayout4 = showRoomPreviewActivity.adynwesg().cdhnwfbx;
                        cdhnwfbx.ivramyku(constraintLayout4, "mBinding.startAnimation");
                        hnqsgjbt.adhwqgfj(constraintLayout4, false);
                        showRoomPreviewActivity.adynwesg().rayksgxt.setText(showRoomPreviewActivity.getString(R.string.text_live_start));
                        showRoomPreviewActivity.adynwesg().rayksgxt.setBackgroundResource(R.drawable.theme_gradient_button);
                        showRoomPreviewActivity.adynwesg().rayksgxt.setTextColor(showRoomPreviewActivity.getColor(R.color.color_white));
                    } else if (vmkneqpoVar2 instanceof ShowRoomPreviewViewModel.vmkneqpo.C٠٠٣٠vmkneqpo) {
                        ConstraintLayout constraintLayout5 = showRoomPreviewActivity.adynwesg().cmdkheqj;
                        cdhnwfbx.ivramyku(constraintLayout5, "mBinding.fillData");
                        hnqsgjbt.adhwqgfj(constraintLayout5, false);
                        ConstraintLayout constraintLayout6 = showRoomPreviewActivity.adynwesg().cdhnwfbx;
                        cdhnwfbx.ivramyku(constraintLayout6, "mBinding.startAnimation");
                        hnqsgjbt.adhwqgfj(constraintLayout6, true);
                        cmnpsoju cmnpsojuVarAdynwesg2 = showRoomPreviewActivity.adynwesg();
                        cmnpsojuVarAdynwesg2.rayksgxt.setText(showRoomPreviewActivity.getString(R.string.text_Cancel));
                        showRoomPreviewActivity.adynwesg().rayksgxt.setBackgroundResource(R.drawable.theme_gradient_button);
                        showRoomPreviewActivity.adynwesg().rayksgxt.setTextColor(showRoomPreviewActivity.getColor(R.color.color_white));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRStartLiveViewModel sRStartLiveViewModel = (SRStartLiveViewModel) this.irdyhqob.getValue();
        sRStartLiveViewModel.ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<SRStartLiveViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.activity.ShowRoomPreviewActivity$initListener$18
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRStartLiveViewModel.vmkneqpo vmkneqpoVar) throws IllegalStateException, NullPointerException {
                SRStartLiveViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                boolean z = it instanceof SRStartLiveViewModel.vmkneqpo.cmnpsoju;
                ShowRoomPreviewActivity showRoomPreviewActivity = this.rayksgxt;
                if (z) {
                    FragmentManager supportFragmentManager = showRoomPreviewActivity.getSupportFragmentManager();
                    cdhnwfbx.ivramyku(supportFragmentManager, "supportFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/recover").navigation();
                    cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    DialogFragment dialogFragment = (DialogFragment) objNavigation;
                    Fragment fragmentIvhgbltu = supportFragmentManager.ivhgbltu("/module_showroom/dialog/recover");
                    if (!supportFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                        dialogFragment.show(supportFragmentManager, "/module_showroom/dialog/recover");
                    }
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.C٠٠٢٧vmkneqpo) {
                    int i = ShowRoomPreviewActivity.rmdnweqx;
                    showRoomPreviewActivity.dkqsgfxu().ihpsofjb();
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.rayksgxt) {
                    vrmdykex vrmdykexVar = new vrmdykex(showRoomPreviewActivity, 1);
                    vrmdykexVar.irdyhqob((String) null);
                    vrmdykexVar.adhwqgfj(((SRStartLiveViewModel.vmkneqpo.rayksgxt) it).vmkneqpo);
                    vrmdykexVar.vrmdykex(StringExtKt.rayksgxt(R.string.text_Confirm));
                    vrmdykexVar.show();
                } else if (it instanceof SRStartLiveViewModel.vmkneqpo.ameqpsol) {
                    ikhwpfjl.cmnpsoju(((SRStartLiveViewModel.vmkneqpo.ameqpsol) it).vmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }
}