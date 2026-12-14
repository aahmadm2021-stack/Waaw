package com.showroom.ui.fragment.video;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.vmnepjlt;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.lifecycle.rweobxtu;
import com.alibaba.android.arouter.facade.Postcard;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.RtcBluetoothPermissionMonitor;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.log.L;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.showroom.MicMode;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.net.retrofit.bean.showroom.SREnterRoomBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.RtcService;
import com.showroom.services.ServiceManager;
import com.showroom.services.dispatcher.attachment.MicInviteAttachment;
import com.showroom.services.dispatcher.attachment.MicModeInfoAttachment;
import com.showroom.ui.viewmodel.ShowRoomViewModel;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.showroom.ui.viewmodel.vrmdykex;
import com.showroom.widgets.linkmic.SRLinkMicFloatView;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCVideo;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.StreamIndex;
import dykhpgtu.ivknsgbu;
import irckwqgf.rmykpgbt;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.cmnpsoju;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import mdhnqpfx.ikhwpfjl;

public final class SRVideoContainerFragment extends ShowRoomBaseFragment<vrmdykex, ivknsgbu> implements iacmhnbl.vmkneqpo {
    public MicMode vrmdykex;
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy cmdkheqj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(ShowRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment$special$$inlined$activityViewModels$default$4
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

    public final SRLinkMicViewModel dyhsfjxt() {
        return (SRLinkMicViewModel) this.irdyhqob.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_video_container, (ViewGroup) null, false);
        if (cdhnwfbx.icdkqoxt(R.id.flSrVideoContent, constraintLayoutInflate) != null) {
            return new ivknsgbu(constraintLayoutInflate, 2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.flSrVideoContent)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<vrmdykex> irmysgfb() {
        return vrmdykex.class;
    }

    @Override // iacmhnbl.vmkneqpo
    public final void neqsfblt() {
        if (dyhsfjxt().rmkwqpsb()) {
            PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo(this), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment$onExpandLinkMic$1
                {
                    super(1);
                }

                @Override // irckwqgf.rmykpgbt
                public final kotlin.cdhnwfbx invoke(Boolean bool) {
                    if (bool.booleanValue()) {
                        SRLinkMicViewModel.rmdnweqx(this.rayksgxt.dyhsfjxt(), null, 2);
                    } else {
                        ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_live_permission_error));
                    }
                    return kotlin.cdhnwfbx.vmkneqpo;
                }
            });
        } else {
            SRLinkMicViewModel.rmdnweqx(dyhsfjxt(), null, 2);
        }
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ShowRoomViewModel showRoomViewModel = (ShowRoomViewModel) this.cmdkheqj.getValue();
        showRoomViewModel.vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<SRCommonRoomInfoBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:33:0x0098 A[EDGE_INSN: B:33:0x0098->B:34:0x0099 BREAK  A[LOOP:0: B:20:0x0065->B:64:0x0065]] */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRCommonRoomInfoBean sRCommonRoomInfoBean) throws NullPointerException {
                SRCommonRoomInfoBean sRCommonRoomInfoBeanVmkneqpo;
                boolean z;
                SRCommonRoomInfoBean roomInfo = sRCommonRoomInfoBean;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(roomInfo, "roomInfo");
                SRVideoContainerFragment sRVideoContainerFragment = SRVideoContainerFragment.this;
                SRLinkMicViewModel sRLinkMicViewModelDyhsfjxt = sRVideoContainerFragment.dyhsfjxt();
                String id = null;
                if (roomInfo.getId() != null && kotlin.jvm.internal.cdhnwfbx.vmkneqpo(roomInfo.getId(), sRLinkMicViewModelDyhsfjxt.adhwqgfj)) {
                    sRLinkMicViewModelDyhsfjxt.rmdnweqx = roomInfo.rweobxtu();
                    rweobxtu<MicMode> rweobxtuVar = sRLinkMicViewModelDyhsfjxt.vrdkhpbx;
                    MicMode.vmkneqpo vmkneqpoVar = MicMode.ivramyku;
                    String strVrmdykex = roomInfo.vrmdykex();
                    vmkneqpoVar.getClass();
                    rweobxtuVar.ihpsofjb(MicMode.vmkneqpo.vmkneqpo(strVrmdykex));
                    MicMode micMode = (MicMode) rweobxtuVar.rayksgxt();
                    if (micMode != null && micMode.vmkneqpo()) {
                        Collection collectionIrdyhqob = roomInfo.irdyhqob();
                        if (collectionIrdyhqob == null) {
                            collectionIrdyhqob = EmptyList.rayksgxt;
                        }
                        Collection collection = (Iterable) collectionIrdyhqob;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator it = collection.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z = false;
                                    break;
                                }
                                SRCommonVideoChat sRCommonVideoChat = (SRCommonVideoChat) it.next();
                                if (sRCommonVideoChat != null) {
                                    String strIrdyhqob = sRCommonVideoChat.irdyhqob();
                                    UserBean.rayksgxt.getClass();
                                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt) : null) && sRCommonVideoChat.ameqpsol() != SRCommonVideoChat.ConnectionState.rayksgxt) {
                                        z = true;
                                        break;
                                    }
                                }
                            }
                        } else {
                            z = false;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                    sRLinkMicViewModelDyhsfjxt.vrmdykex = z;
                    sRLinkMicViewModelDyhsfjxt.myweqsfj();
                }
                vrmdykex vrmdykexVarIrcdkpjt = sRVideoContainerFragment.ircdkpjt();
                vrmdykexVarIrcdkpjt.getClass();
                if (roomInfo.getId() != null) {
                    String id2 = roomInfo.getId();
                    SREnterRoomBean sREnterRoomBean = vrmdykexVarIrcdkpjt.cdhnwfbx;
                    if (sREnterRoomBean != null && (sRCommonRoomInfoBeanVmkneqpo = sREnterRoomBean.vmkneqpo()) != null) {
                        id = sRCommonRoomInfoBeanVmkneqpo.getId();
                    }
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(id2, id)) {
                        rweobxtu<MicMode> rweobxtuVar2 = vrmdykexVarIrcdkpjt.vrdkhpbx;
                        MicMode micMode2 = (MicMode) rweobxtuVar2.rayksgxt();
                        if (micMode2 != null && micMode2.vmkneqpo()) {
                            vrmdykexVarIrcdkpjt.rmykpgbt(EmptyList.rayksgxt);
                        }
                        SREnterRoomBean sREnterRoomBean2 = vrmdykexVarIrcdkpjt.cdhnwfbx;
                        if (sREnterRoomBean2 != null) {
                            sREnterRoomBean2.ameqpsol(roomInfo);
                        }
                        MicMode.vmkneqpo vmkneqpoVar2 = MicMode.ivramyku;
                        String strVrmdykex2 = roomInfo.vrmdykex();
                        vmkneqpoVar2.getClass();
                        MicMode micModeVmkneqpo = MicMode.vmkneqpo.vmkneqpo(strVrmdykex2);
                        rweobxtuVar2.ihpsofjb(micModeVmkneqpo);
                        if (micModeVmkneqpo.vmkneqpo()) {
                            vrmdykexVarIrcdkpjt.ikhwpfjl(roomInfo.getId(), roomInfo.vrmdykex(), roomInfo.ikhwpfjl(), roomInfo.irdyhqob());
                        }
                        vrmdykexVarIrcdkpjt.cmdkheqj.ihpsofjb(new MicModeInfoAttachment.MicModeInfoData(roomInfo.getId(), roomInfo.vrmdykex(), roomInfo.ikhwpfjl(), roomInfo.irdyhqob()));
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().cmdkheqj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<MicModeInfoAttachment.MicModeInfoData, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
            /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
            /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicModeInfoAttachment.MicModeInfoData micModeInfoData) throws NullPointerException {
                ShowRoomBaseFragment sRVideoFragment;
                ViewGroup parent;
                ViewGroup viewGroup;
                MicModeInfoAttachment.MicModeInfoData it = micModeInfoData;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                MicMode.vmkneqpo vmkneqpoVar = MicMode.ivramyku;
                String strAmeqpsol = it.ameqpsol();
                vmkneqpoVar.getClass();
                MicMode micModeVmkneqpo = MicMode.vmkneqpo.vmkneqpo(strAmeqpsol);
                SRVideoContainerFragment sRVideoContainerFragment = SRVideoContainerFragment.this;
                SREnterRoomBean sREnterRoomBean = sRVideoContainerFragment.ircdkpjt().cdhnwfbx;
                iacmhnbl.cmnpsoju cmnpsojuVarRmkwqpsb = sRVideoContainerFragment.getChildFragmentManager().rmkwqpsb(R.id.flSrVideoContent);
                iacmhnbl.cmnpsoju cmnpsojuVar = cmnpsojuVarRmkwqpsb instanceof iacmhnbl.cmnpsoju ? cmnpsojuVarRmkwqpsb : null;
                if (sRVideoContainerFragment.vrmdykex != micModeVmkneqpo || cmnpsojuVar == null) {
                    int iOrdinal = micModeVmkneqpo.ordinal();
                    if (iOrdinal == 0) {
                        sRVideoFragment = new SRVideoFragment();
                    } else if (iOrdinal == 1) {
                        sRVideoFragment = new SRFourVideoFragment();
                    } else if (iOrdinal == 2) {
                        sRVideoFragment = new SRSixVideoFragment();
                    } else {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        sRVideoFragment = new SRTenVideoFragment();
                    }
                    FragmentManager childFragmentManager = sRVideoContainerFragment.getChildFragmentManager();
                    androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = rayksgxt.ivramyku(childFragmentManager, childFragmentManager);
                    vmkneqpoVarIvramyku.ikhwpfjl(R.id.flSrVideoContent, sRVideoFragment, micModeVmkneqpo.rayksgxt);
                    vmkneqpoVarIvramyku.vrdkhpbx();
                    sRVideoContainerFragment.vrmdykex = micModeVmkneqpo;
                    if (micModeVmkneqpo.vmkneqpo()) {
                        SRLinkMicFloatView sRLinkMicFloatView = com.showroom.widgets.linkmic.vmkneqpo.vmkneqpo;
                        if (sRLinkMicFloatView != null) {
                            sRLinkMicFloatView.cdhnwfbx.rayksgxt.removeAllViews();
                        }
                        SRLinkMicFloatView sRLinkMicFloatView2 = com.showroom.widgets.linkmic.vmkneqpo.vmkneqpo;
                        if (sRLinkMicFloatView2 != null) {
                            WeakReference<FrameLayout> weakReference = com.showroom.widgets.linkmic.vmkneqpo.cmnpsoju;
                            FrameLayout frameLayout = weakReference != null ? (FrameLayout) weakReference.get() : null;
                            if (frameLayout != null) {
                                WeakHashMap weakHashMap = vmnepjlt.vmkneqpo;
                                if (vmnepjlt.adhwqgfj.cmnpsoju(sRLinkMicFloatView2)) {
                                    frameLayout.removeView(sRLinkMicFloatView2);
                                } else {
                                    parent = sRLinkMicFloatView2.getParent();
                                    if (parent instanceof ViewGroup) {
                                        viewGroup = parent;
                                    } else {
                                        viewGroup = null;
                                    }
                                    if (viewGroup != null) {
                                        viewGroup.removeView(sRLinkMicFloatView2);
                                    }
                                }
                            } else {
                                parent = sRLinkMicFloatView2.getParent();
                                if (parent instanceof ViewGroup) {
                                    viewGroup = parent;
                                } else {
                                    viewGroup = null;
                                }
                                if (viewGroup != null) {
                                    viewGroup.removeView(sRLinkMicFloatView2);
                                }
                            }
                        }
                    } else {
                        com.showroom.widgets.linkmic.vmkneqpo.adhwqgfj((SRLinkMicViewModel.vmkneqpo) sRVideoContainerFragment.dyhsfjxt().ircmdwst.rayksgxt());
                    }
                    sRVideoFragment.rcwepsjb(sREnterRoomBean);
                    sRVideoFragment.ryqsgofu(sREnterRoomBean != null ? sREnterRoomBean.vmkneqpo() : null);
                } else {
                    cmnpsojuVar.ivhgbltu(sREnterRoomBean != null ? sREnterRoomBean.vmkneqpo() : null);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmdnweqx.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<MicInviteAttachment.MicInviteData, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicInviteAttachment.MicInviteData micInviteData) {
                MicInviteAttachment.MicInviteData micInviteData2 = micInviteData;
                UserBean.rayksgxt.getClass();
                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(micInviteData2 != null ? micInviteData2.rayksgxt() : null, ihpsofjbVarRayksgxt != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt) : null)) {
                    SRVideoContainerFragment.this.ircdkpjt().rmykpgbt.ihpsofjb(micInviteData2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().rmykpgbt.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<MicInviteAttachment.MicInviteData, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MicInviteAttachment.MicInviteData micInviteData) {
                Fragment fragmentIvhgbltu;
                Fragment fragmentIvhgbltu2;
                MicInviteAttachment.MicInviteData micInviteData2 = micInviteData;
                if (micInviteData2 != null) {
                    SRVideoContainerFragment sRVideoContainerFragment = SRVideoContainerFragment.this;
                    FragmentManager parentFragmentManager = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    if (parentFragmentManager.imykhjxu() || ((fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/inviteConnect")) != null && fragmentIvhgbltu.isAdded())) {
                        sRVideoContainerFragment.ircdkpjt().rmykpgbt.ihpsofjb((Object) null);
                    } else {
                        String strAmeqpsol = micInviteData2.ameqpsol();
                        String strCmnpsoju = micInviteData2.cmnpsoju();
                        String strVmkneqpo = micInviteData2.vmkneqpo();
                        if (!parentFragmentManager.imykhjxu() && ((fragmentIvhgbltu2 = parentFragmentManager.ivhgbltu("/module_showroom/dialog/inviteConnect")) == null || !fragmentIvhgbltu2.isAdded())) {
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/inviteConnect").withString("inviterNick", strAmeqpsol).withString("liveRoomId", strCmnpsoju).withString("inviteId", strVmkneqpo).navigation();
                            kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_showroom/dialog/inviteConnect");
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        getParentFragmentManager().acyesfbt("showroom_invite_connect_dismiss", ircmdwstVar, new com.showroom.ui.dialog.ikhwpfjl(this, 7));
        dyhsfjxt().icdkqoxt.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                Boolean bool2 = bool;
                if (bool2 != null) {
                    MicMode micMode = SRVideoContainerFragment.this.vrmdykex;
                    if (micMode != null && micMode.vmkneqpo()) {
                        bool2 = null;
                    }
                    if (bool2 != null) {
                        boolean zBooleanValue = bool2.booleanValue();
                        com.showroom.widgets.linkmic.vmkneqpo.ivramyku = bool2;
                        SRLinkMicFloatView sRLinkMicFloatView = com.showroom.widgets.linkmic.vmkneqpo.vmkneqpo;
                        if (sRLinkMicFloatView != null) {
                            hnqsgjbt.adhwqgfj(sRLinkMicFloatView.cdhnwfbx.ivramyku, !zBooleanValue);
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dyhsfjxt().rcmdsgjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Float, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.7
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Float f) {
                Float f2 = f;
                if (f2 != null) {
                    MicMode micMode = SRVideoContainerFragment.this.vrmdykex;
                    if (micMode != null && micMode.vmkneqpo()) {
                        f2 = null;
                    }
                    if (f2 != null) {
                        float fFloatValue = f2.floatValue();
                        SRLinkMicFloatView sRLinkMicFloatView = com.showroom.widgets.linkmic.vmkneqpo.vmkneqpo;
                        if (sRLinkMicFloatView != null && fFloatValue > 2.0f) {
                            sRLinkMicFloatView.cdhnwfbx.rmykpgbt.vryhnwqf();
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        dyhsfjxt().ircmdwst.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<SRLinkMicViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.8
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRLinkMicViewModel.vmkneqpo vmkneqpoVar) throws NullPointerException {
                MicMode micMode;
                SRLinkMicViewModel.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                if (vmkneqpoVar2 != null && ((micMode = SRVideoContainerFragment.this.vrmdykex) == null || !micMode.vmkneqpo())) {
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), Boolean.TRUE)) {
                        RtcService rtcServiceVmkneqpo = ServiceManager.vmkneqpo();
                        irkhnesg.cmnpsoju cmnpsojuVar = rtcServiceVmkneqpo.rmykpgbt;
                        if (cmnpsojuVar != null) {
                            L.ameqpsol(cmnpsojuVar.ameqpsol, "cleanLinkMicRtcLocalRenderView");
                            RTCRoom rTCRoom = cmnpsojuVar.ivramyku;
                            if (rTCRoom != null) {
                                rTCRoom.publishStreamVideo(false);
                            }
                            RTCRoom rTCRoom2 = cmnpsojuVar.ivramyku;
                            if (rTCRoom2 != null) {
                                rTCRoom2.publishStreamAudio(false);
                            }
                            RTCVideo rTCVideo = cmnpsojuVar.rayksgxt;
                            if (rTCVideo != null) {
                                rTCVideo.stopVideoCapture();
                            }
                            RTCVideo rTCVideo2 = cmnpsojuVar.rayksgxt;
                            if (rTCVideo2 != null) {
                                rTCVideo2.stopAudioCapture();
                            }
                            RtcBluetoothPermissionMonitor.vmkneqpo(cmnpsojuVar);
                            RTCRoom rTCRoom3 = cmnpsojuVar.ivramyku;
                            if (rTCRoom3 != null) {
                                rTCRoom3.setUserVisibility(false);
                            }
                            VideoCanvas videoCanvas = new VideoCanvas();
                            videoCanvas.renderView = null;
                            RTCVideo rTCVideo3 = cmnpsojuVar.rayksgxt;
                            if (rTCVideo3 != null) {
                                rTCVideo3.setLocalVideoCanvas(StreamIndex.STREAM_INDEX_MAIN, videoCanvas);
                            }
                        }
                        rtcServiceVmkneqpo.rmdnweqx = false;
                    } else if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(vmkneqpoVar2.vmkneqpo(), Boolean.FALSE)) {
                        ServiceManager.vmkneqpo().rayksgxt(null);
                    }
                    com.showroom.widgets.linkmic.vmkneqpo.adhwqgfj(vmkneqpoVar2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        SRLinkMicViewModel sRLinkMicViewModelDyhsfjxt = dyhsfjxt();
        sRLinkMicViewModelDyhsfjxt.rachnptu.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<SRLinkMicViewModel.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRVideoContainerFragment.setLiveDataObserve.9
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(SRLinkMicViewModel.cmnpsoju cmnpsojuVar) {
                SRLinkMicViewModel.cmnpsoju it = cmnpsojuVar;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SRVideoContainerFragment sRVideoContainerFragment = SRVideoContainerFragment.this;
                if (it instanceof SRLinkMicViewModel.cmnpsoju.rayksgxt) {
                    FragmentManager parentFragmentManager = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/HostAudienceConnection").navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation).show(parentFragmentManager, "/module_showroom/dialog/HostAudienceConnection");
                } else if (it instanceof SRLinkMicViewModel.cmnpsoju.ivramyku) {
                    FragmentManager parentFragmentManager2 = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                    Postcard postcardIvramyku = cmpsfbxt.vrmdykex.ivramyku("/module_showroom/dialog/HostConnectionRequest");
                    String str = ((SRLinkMicViewModel.cmnpsoju.ivramyku) it).vmkneqpo;
                    if (str != null) {
                        postcardIvramyku.withString("roomId", str);
                    }
                    Object objNavigation2 = postcardIvramyku.navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation2).show(parentFragmentManager2, "/module_showroom/dialog/HostConnectionRequest");
                } else if (it instanceof SRLinkMicViewModel.cmnpsoju.C٠٠٢٨cmnpsoju) {
                    FragmentManager parentFragmentManager3 = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager3, "parentFragmentManager");
                    SRLinkMicViewModel.cmnpsoju.C٠٠٢٨cmnpsoju r12 = (SRLinkMicViewModel.cmnpsoju.C٠٠٢٨cmnpsoju) it;
                    Postcard postcardIvramyku2 = cmpsfbxt.vrmdykex.ivramyku("/module_showroom/dialog/hostLiveInteraction");
                    String str2 = r12.vmkneqpo;
                    if (str2 != null) {
                        postcardIvramyku2.withString("userId", str2);
                    }
                    String str3 = r12.cmnpsoju;
                    if (str3 != null) {
                        postcardIvramyku2.withString("roomId", str3);
                    }
                    postcardIvramyku2.withBoolean("isVideoMode", false);
                    postcardIvramyku2.withBoolean("isMute", false);
                    postcardIvramyku2.withBoolean("isVideoVisible", true);
                    postcardIvramyku2.withBoolean("isMultiMic", false);
                    Object objNavigation3 = postcardIvramyku2.navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation3, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation3).show(parentFragmentManager3, "/module_showroom/dialog/hostLiveInteraction");
                } else if (it instanceof SRLinkMicViewModel.cmnpsoju.ameqpsol) {
                    FragmentManager parentFragmentManager4 = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager4, "parentFragmentManager");
                    String userId = ((SRLinkMicViewModel.cmnpsoju.ameqpsol) it).vmkneqpo;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(userId, "userId");
                    Fragment fragmentIvhgbltu = parentFragmentManager4.ivhgbltu("ShowRoomCardDialog");
                    if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                        ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", userId, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager4, "ShowRoomCardDialog");
                    }
                } else if (it instanceof SRLinkMicViewModel.cmnpsoju.ikhwpfjl) {
                    FragmentManager parentFragmentManager5 = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager5, "parentFragmentManager");
                    Object objNavigation4 = cmpsfbxt.vrmdykex.ivramyku("/module_showroom/dialog/selectConnectMode").withString("roomId", ((SRLinkMicViewModel.cmnpsoju.ikhwpfjl) it).vmkneqpo).navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation4, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation4).show(parentFragmentManager5, "/module_showroom/dialog/selectConnectMode");
                } else if (it instanceof SRLinkMicViewModel.cmnpsoju.adhwqgfj) {
                    FragmentManager parentFragmentManager6 = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager6, "parentFragmentManager");
                    SRLinkMicViewModel.cmnpsoju.adhwqgfj adhwqgfjVar = (SRLinkMicViewModel.cmnpsoju.adhwqgfj) it;
                    String roomId = adhwqgfjVar.vmkneqpo;
                    kotlin.jvm.internal.cdhnwfbx.adhwqgfj(roomId, "roomId");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation5 = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/liveInteraction").withString("roomId", roomId).withBoolean("isVideoMode", adhwqgfjVar.cmnpsoju).withBoolean("isMute", adhwqgfjVar.ameqpsol).withBoolean("isMultiMic", adhwqgfjVar.rayksgxt).navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation5, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation5).show(parentFragmentManager6, "/module_showroom/dialog/liveInteraction");
                } else if (it instanceof SRLinkMicViewModel.cmnpsoju.vrmdykex) {
                    FragmentManager parentFragmentManager7 = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager7, "parentFragmentManager");
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    Object objNavigation6 = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/waitingConnection").navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation6, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation6).show(parentFragmentManager7, "/module_showroom/dialog/waitingConnection");
                } else if (it instanceof SRLinkMicViewModel.cmnpsoju.vmkneqpo) {
                    FragmentManager parentFragmentManager8 = sRVideoContainerFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager8, "parentFragmentManager");
                    Object objNavigation7 = cmpsfbxt.vrmdykex.ivramyku("/module_showroom/dialog/ConnectionData").withString("roomId", ((SRLinkMicViewModel.cmnpsoju.vmkneqpo) it).vmkneqpo).navigation();
                    kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation7, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    ((DialogFragment) objNavigation7).show(parentFragmentManager8, "/module_showroom/dialog/ConnectionData");
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vakesoft(SREnterRoomBean sREnterRoomBean) {
        dyhsfjxt().ivramyku(sREnterRoomBean);
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() throws RuntimeException, NullPointerException {
        SRLinkMicViewModel sRLinkMicViewModelDyhsfjxt = dyhsfjxt();
        sRLinkMicViewModelDyhsfjxt.rayksgxt.rayksgxt();
        sRLinkMicViewModelDyhsfjxt.rayksgxt();
        this.vrmdykex = null;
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
        ServiceManager.vmkneqpo().rayksgxt(null);
        com.showroom.widgets.linkmic.vmkneqpo.ivramyku();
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