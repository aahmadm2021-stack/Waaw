package com.showroom.ui.fragment.video;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.RtcBluetoothPermissionMonitor;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.akwqpsfx;
import com.example.common.utils.log.L;
import com.example.common.utils.vmnepjlt;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonRoomLiveRtc;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.RtcService;
import com.showroom.services.ServiceManager;
import com.showroom.ui.activity.ShowRoomListActivity;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.showroom.ui.viewmodel.vrmdykex;
import com.showroom.widgets.linkmic.SRLinkMicFloatView;
import com.ss.bytertc.engine.RTCVideo;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoOrientation;
import com.ss.bytertc.engine.type.PublishFallbackOption;
import com.ss.bytertc.engine.type.SubscribeFallbackOptions;
import dykhpgtu.dkqsgfxu;
import irckwqgf.rmykpgbt;
import irkhnesg.rayksgxt;
import java.lang.ref.WeakReference;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.reflect.cdhnwfbx;
import mdhnqpfx.ikhwpfjl;

public final class SRVideoFragment extends ShowRoomBaseFragment<vrmdykex, dkqsgfxu> {
    public SRCommonRoomInfoBean vrmdykex;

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

    public static final void dyhsfjxt(SRVideoFragment sRVideoFragment) {
        ShowRoomListActivity activity = sRVideoFragment.getActivity();
        ShowRoomListActivity showRoomListActivity = activity instanceof ShowRoomListActivity ? activity : null;
        if (showRoomListActivity != null) {
            ServiceManager.ameqpsol();
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/end_settlement").navigation();
            showRoomListActivity.finish();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_video, (ViewGroup) null, false);
        FrameLayout frameLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.hostFrameLayout, constraintLayoutInflate);
        if (frameLayoutIcdkqoxt != null) {
            return new dkqsgfxu(constraintLayoutInflate, frameLayoutIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.hostFrameLayout)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<vrmdykex> irmysgfb() {
        return vrmdykex.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void ryqsgofu(SRCommonRoomInfoBean sRCommonRoomInfoBean) throws NullPointerException {
        String strVmkneqpo;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj;
        String strAmeqpsol;
        SRCommonRoomLiveRtc sRCommonRoomLiveRtcAdhwqgfj2;
        this.vrmdykex = sRCommonRoomInfoBean;
        akwqpsfx.vmkneqpo vmkneqpoVar = akwqpsfx.adhwqgfj;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity, "requireActivity()");
        vmkneqpoVar.getClass();
        akwqpsfx.vrmdykex = new akwqpsfx(fragmentActivityRequireActivity, (kotlin.jvm.internal.rmykpgbt) null);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        kotlin.jvm.internal.cdhnwfbx.ivramyku(fragmentActivityRequireActivity2, "requireActivity()");
        if (!com.showroom.widgets.linkmic.vmkneqpo.adhwqgfj) {
            com.showroom.widgets.linkmic.vmkneqpo.adhwqgfj = true;
            acpsgofl.vmkneqpo.vmkneqpo.registerActivityLifecycleCallbacks(com.showroom.widgets.linkmic.vmkneqpo.ikhwpfjl);
        }
        com.showroom.widgets.linkmic.vmkneqpo.ameqpsol = new WeakReference<>(fragmentActivityRequireActivity2);
        FrameLayout frameLayoutRayksgxt = com.showroom.widgets.linkmic.vmkneqpo.rayksgxt(fragmentActivityRequireActivity2);
        com.showroom.widgets.linkmic.vmkneqpo.cmnpsoju = frameLayoutRayksgxt != null ? new WeakReference<>(frameLayoutRayksgxt) : null;
        SRLinkMicViewModel.vmkneqpo vmkneqpoVar2 = com.showroom.widgets.linkmic.vmkneqpo.rayksgxt;
        if ((vmkneqpoVar2 instanceof SRLinkMicViewModel.vmkneqpo.cmnpsoju) || (vmkneqpoVar2 instanceof SRLinkMicViewModel.vmkneqpo.ameqpsol)) {
            com.showroom.widgets.linkmic.vmkneqpo.ameqpsol();
            WeakReference<FrameLayout> weakReference = com.showroom.widgets.linkmic.vmkneqpo.cmnpsoju;
            com.showroom.widgets.linkmic.vmkneqpo.vmkneqpo(weakReference != null ? (FrameLayout) weakReference.get() : null);
        }
        SRLinkMicFloatView sRLinkMicFloatView = com.showroom.widgets.linkmic.vmkneqpo.vmkneqpo;
        if (sRLinkMicFloatView != null) {
            sRLinkMicFloatView.cdhnwfbx.rmykpgbt.vrdkhpbx((String) null);
        }
        SRCommonRoomInfoBean sRCommonRoomInfoBean2 = this.vrmdykex;
        if (sRCommonRoomInfoBean2 == null || !sRCommonRoomInfoBean2.icdkqoxt()) {
            TextureView textureView = new TextureView(requireContext());
            ((dkqsgfxu) vrahqpbl()).cmnpsoju.removeAllViews();
            ((dkqsgfxu) vrahqpbl()).cmnpsoju.addView(textureView);
            RtcService rtcServiceVmkneqpo = ServiceManager.vmkneqpo();
            SRCommonRoomInfoBean sRCommonRoomInfoBean3 = this.vrmdykex;
            String str = "";
            if (sRCommonRoomInfoBean3 == null || (sRCommonRoomLiveRtcAdhwqgfj2 = sRCommonRoomInfoBean3.adhwqgfj()) == null || (strVmkneqpo = sRCommonRoomLiveRtcAdhwqgfj2.vmkneqpo()) == null) {
                strVmkneqpo = "";
            }
            SRCommonRoomInfoBean sRCommonRoomInfoBean4 = this.vrmdykex;
            if (sRCommonRoomInfoBean4 != null && (sRCommonRoomLiveRtcAdhwqgfj = sRCommonRoomInfoBean4.adhwqgfj()) != null && (strAmeqpsol = sRCommonRoomLiveRtcAdhwqgfj.ameqpsol()) != null) {
                str = strAmeqpsol;
            }
            rtcServiceVmkneqpo.rayksgxt.put(str, new RtcService.vmkneqpo(strVmkneqpo, str));
            irkhnesg.cmnpsoju cmnpsojuVar = rtcServiceVmkneqpo.rmykpgbt;
            if (cmnpsojuVar != null) {
                String strRmdnweqx = com.voiceroom.ui.dialog.cmnpsoju.rmdnweqx("setRtcRemoteRenderView  roomId:", strVmkneqpo, "    uid:", str);
                String str2 = cmnpsojuVar.ameqpsol;
                L.ameqpsol(str2, strRmdnweqx);
                VideoCanvas videoCanvas = new VideoCanvas();
                videoCanvas.renderView = textureView;
                videoCanvas.renderMode = 1;
                RTCVideo rTCVideo = cmnpsojuVar.rayksgxt;
                L.ameqpsol(str2, "开启拉流回退选项：" + (rTCVideo != null ? Integer.valueOf(rTCVideo.setSubscribeFallbackOption(SubscribeFallbackOptions.SUBSCRIBE_FALLBACK_OPTIONS_STREAM_LOW)) : null));
                RTCVideo rTCVideo2 = cmnpsojuVar.rayksgxt;
                if (rTCVideo2 != null) {
                    rTCVideo2.setRemoteVideoCanvas(new RemoteStreamKey(strVmkneqpo, str, StreamIndex.STREAM_INDEX_MAIN), videoCanvas);
                    return;
                }
                return;
            }
            return;
        }
        TextureView textureView2 = new TextureView(requireContext());
        ((dkqsgfxu) vrahqpbl()).cmnpsoju.removeAllViews();
        ((dkqsgfxu) vrahqpbl()).cmnpsoju.addView(textureView2);
        RtcService rtcServiceVmkneqpo2 = ServiceManager.vmkneqpo();
        irkhnesg.cmnpsoju cmnpsojuVar2 = rtcServiceVmkneqpo2.rmykpgbt;
        if (cmnpsojuVar2 != null) {
            String str3 = cmnpsojuVar2.ameqpsol;
            L.ameqpsol(str3, "setRtcLocalRenderView");
            VideoCanvas videoCanvas2 = new VideoCanvas();
            videoCanvas2.renderView = textureView2;
            videoCanvas2.renderMode = 1;
            RTCVideo rTCVideo3 = cmnpsojuVar2.rayksgxt;
            if (rTCVideo3 != null) {
                rTCVideo3.setLocalVideoCanvas(StreamIndex.STREAM_INDEX_MAIN, videoCanvas2);
            }
            RTCVideo rTCVideo4 = cmnpsojuVar2.rayksgxt;
            Integer numValueOf = rTCVideo4 != null ? Integer.valueOf(rTCVideo4.enableSimulcastMode(true)) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                L.ameqpsol(str3, "开启联播模式成功：" + numValueOf);
                RTCVideo rTCVideo5 = cmnpsojuVar2.rayksgxt;
                if (rTCVideo5 != null) {
                    rayksgxt.vmkneqpo.getClass();
                    rTCVideo5.setVideoEncoderConfig(rayksgxt.rayksgxt);
                }
                RTCVideo rTCVideo6 = cmnpsojuVar2.rayksgxt;
                L.ameqpsol(str3, "开启发布端音视频流回退选项：" + (rTCVideo6 != null ? Integer.valueOf(rTCVideo6.setPublishFallbackOption(PublishFallbackOption.SIMULCAST_SMALL_VIDEO_ONLY)) : null));
            } else {
                L.ameqpsol(str3, "开启联播模式失败，错误码：" + numValueOf);
            }
            RTCVideo rTCVideo7 = cmnpsojuVar2.rayksgxt;
            if (rTCVideo7 != null) {
                rayksgxt.vmkneqpo.getClass();
                rTCVideo7.setVideoCaptureConfig(rayksgxt.cmnpsoju);
            }
            RTCVideo rTCVideo8 = cmnpsojuVar2.rayksgxt;
            if (rTCVideo8 != null) {
                rTCVideo8.startVideoCapture();
            }
            RTCVideo rTCVideo9 = cmnpsojuVar2.rayksgxt;
            if (rTCVideo9 != null && rTCVideo9.startAudioCapture() == 0) {
                Handler handler = RtcBluetoothPermissionMonitor.vmkneqpo;
                if (Build.VERSION.SDK_INT >= 31) {
                    RtcBluetoothPermissionMonitor.vmkneqpo.post(new vmnepjlt(cmnpsojuVar2, 1));
                }
            }
            RTCVideo rTCVideo10 = cmnpsojuVar2.rayksgxt;
            if (rTCVideo10 != null) {
                rTCVideo10.setVideoOrientation(VideoOrientation.PORTRAIT);
            }
        }
        rtcServiceVmkneqpo2.rmdnweqx = true;
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    FragmentManager parentFragmentManager = SRVideoFragment.this.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/room_warning").withString("reason", str2).navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    DialogFragment dialogFragment = (DialogFragment) objNavigation;
                    Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/room_warning");
                    if (!parentFragmentManager.imykhjxu() && !dialogFragment.isAdded() && fragmentIvhgbltu == null) {
                        dialogFragment.show(parentFragmentManager, "/module_showroom/dialog/room_warning");
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool != null) {
                    SRVideoFragment.dyhsfjxt(SRVideoFragment.this);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (bool != null) {
                    SRVideoFragment.dyhsfjxt(SRVideoFragment.this);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2 != null && bool2.booleanValue()) {
                    ShowRoomListActivity activity = SRVideoFragment.this.getActivity();
                    ShowRoomListActivity showRoomListActivity = activity instanceof ShowRoomListActivity ? activity : null;
                    if (showRoomListActivity != null) {
                        ServiceManager.ameqpsol();
                        showRoomListActivity.finish();
                        ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_kicked_out_live_room));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        ((dkqsgfxu) vrahqpbl()).cmnpsoju.removeAllViews();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}