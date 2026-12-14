package com.showroom.ui.fragment.video;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import akeqsjxt.irdyhqob;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.Postcard;
import com.example.common.utils.PermissionXExtKt;
import com.example.common.utils.StringExtKt;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.showroom.SRCommonRoomInfoBean;
import com.net.retrofit.bean.showroom.SRCommonVideoChat;
import com.net.retrofit.bean.showroom.SREnterRoomBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.ServiceManager;
import com.showroom.ui.activity.ShowRoomListActivity;
import com.showroom.ui.dialog.ikhwpfjl;
import com.showroom.ui.view.SRMultiVideoMicSeatLayout;
import com.showroom.ui.viewmodel.anim.SRRoomAnimViewModel;
import com.showroom.ui.viewmodel.linkMic.SRLinkMicViewModel;
import com.showroom.ui.viewmodel.vrmdykex;
import icdyhqxu.vmkneqpo;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.cdhnwfbx;
import kotlin.cmnpsoju;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public abstract class SRMultiVideoFragment<VB extends icdyhqxu.vmkneqpo> extends ShowRoomBaseFragment<vrmdykex, VB> {
    public final ViewModelLazy vrmdykex = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRRoomAnimViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy irdyhqob = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRLinkMicViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$special$$inlined$activityViewModels$default$4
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

    public static final void dyhsfjxt(SRMultiVideoFragment sRMultiVideoFragment) {
        ShowRoomListActivity activity = sRMultiVideoFragment.getActivity();
        ShowRoomListActivity showRoomListActivity = activity instanceof ShowRoomListActivity ? activity : null;
        if (showRoomListActivity != null) {
            ServiceManager.ameqpsol();
            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
            imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/activity/end_settlement").navigation();
            showRoomListActivity.finish();
        }
    }

    public abstract SRMultiVideoMicSeatLayout iamdjlxu();

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<vrmdykex> irmysgfb() {
        return vrmdykex.class;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        ((SRRoomAnimViewModel) this.vrmdykex.getValue()).myweqsfj.clear();
        SRMultiVideoMicSeatLayout sRMultiVideoMicSeatLayoutIamdjlxu = iamdjlxu();
        ivywesgo.cmnpsoju cmnpsojuVar = sRMultiVideoMicSeatLayoutIamdjlxu.ivramyku;
        LinkedHashSet linkedHashSet = cmnpsojuVar.ikhwpfjl;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((ivywesgo.cmnpsoju.ameqpsol) it.next()).cmnpsoju();
        }
        EmptyList emptyList = EmptyList.rayksgxt;
        cmnpsojuVar.rayksgxt = emptyList;
        cmnpsojuVar.ivramyku = emptyList;
        linkedHashSet.clear();
        cmnpsojuVar.vrmdykex.evictAll();
        cmnpsojuVar.irdyhqob = null;
        cmnpsojuVar.cmdkheqj = null;
        irdyhqob irdyhqobVar = sRMultiVideoMicSeatLayoutIamdjlxu.rayksgxt;
        irdyhqobVar.ameqpsol.setAdapter((RecyclerView.Adapter) null);
        irdyhqobVar.ameqpsol.setLayoutManager((RecyclerView.LayoutManager) null);
        sRMultiVideoMicSeatLayoutIamdjlxu.vrmdykex = null;
        sRMultiVideoMicSeatLayoutIamdjlxu.irdyhqob = null;
        sRMultiVideoMicSeatLayoutIamdjlxu.rmdnweqx = null;
        sRMultiVideoMicSeatLayoutIamdjlxu.rmykpgbt = emptyList;
        super.onDestroyView();
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().vryhnwqf.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<List<? extends vrmdykex.cmnpsoju>, cdhnwfbx>(this) { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment.setLiveDataObserve.1
            public final /* synthetic */ SRMultiVideoFragment<VB> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.rayksgxt = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(List<? extends vrmdykex.cmnpsoju> list) {
                List<? extends vrmdykex.cmnpsoju> slots = list;
                SRMultiVideoFragment<VB> sRMultiVideoFragment = this.rayksgxt;
                SRMultiVideoMicSeatLayout sRMultiVideoMicSeatLayoutIamdjlxu = sRMultiVideoFragment.iamdjlxu();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(slots, "slots");
                sRMultiVideoMicSeatLayoutIamdjlxu.rmykpgbt = slots;
                sRMultiVideoMicSeatLayoutIamdjlxu.ihpsofjb = slots.size();
                sRMultiVideoMicSeatLayoutIamdjlxu.cmnpsoju();
                if (sRMultiVideoMicSeatLayoutIamdjlxu.cmdkheqj) {
                    sRMultiVideoMicSeatLayoutIamdjlxu.ivramyku.rayksgxt(slots);
                } else {
                    sRMultiVideoMicSeatLayoutIamdjlxu.rmdnweqx = slots;
                }
                sRMultiVideoFragment.iamdjlxu().post(new com.google.android.exoplayer2.source.smoothstreaming.vmkneqpo(sRMultiVideoFragment, 16));
                return cdhnwfbx.vmkneqpo;
            }
        }));
        rayknepf.vmkneqpo.vrdkhpbx(ServiceManager.vmkneqpo().vrdkhpbx.cmnpsoju(new ikhwpfjl(this, 6)), this.ivramyku);
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<String, cdhnwfbx>(this) { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment.setLiveDataObserve.3
            public final /* synthetic */ SRMultiVideoFragment<VB> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.rayksgxt = this;
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(String str) {
                String str2 = str;
                if (str2 != null) {
                    FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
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
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>(this) { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment.setLiveDataObserve.4
            public final /* synthetic */ SRMultiVideoFragment<VB> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.rayksgxt = this;
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    SRMultiVideoFragment.dyhsfjxt(this.rayksgxt);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>(this) { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment.setLiveDataObserve.5
            public final /* synthetic */ SRMultiVideoFragment<VB> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.rayksgxt = this;
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    SRMultiVideoFragment.dyhsfjxt(this.rayksgxt);
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Boolean, cdhnwfbx>(this) { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment.setLiveDataObserve.6
            public final /* synthetic */ SRMultiVideoFragment<VB> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.rayksgxt = this;
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(Boolean bool) {
                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    ShowRoomListActivity activity = this.rayksgxt.getActivity();
                    ShowRoomListActivity showRoomListActivity = activity instanceof ShowRoomListActivity ? activity : null;
                    if (showRoomListActivity != null) {
                        ServiceManager.ameqpsol();
                        showRoomListActivity.finish();
                        mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_kicked_out_live_room));
                    }
                }
                return cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        SRMultiVideoMicSeatLayout sRMultiVideoMicSeatLayoutIamdjlxu = iamdjlxu();
        EmptyList emptyList = EmptyList.rayksgxt;
        sRMultiVideoMicSeatLayoutIamdjlxu.rmykpgbt = emptyList;
        ivywesgo.cmnpsoju cmnpsojuVar = sRMultiVideoMicSeatLayoutIamdjlxu.ivramyku;
        cmnpsojuVar.getClass();
        cmnpsojuVar.rayksgxt(emptyList);
        ((SRRoomAnimViewModel) this.vrmdykex.getValue()).myweqsfj.clear();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        iamdjlxu().setMicSeatLayoutSpec(vradeblt());
        iamdjlxu().setOnApplyMicClickListener(new irckwqgf.vmkneqpo<cdhnwfbx>(this) { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$initView$1
            public final /* synthetic */ SRMultiVideoFragment<VB> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.rayksgxt = this;
            }

            @Override // irckwqgf.vmkneqpo
            public final cdhnwfbx invoke() {
                Fragment fragmentIvhgbltu;
                final SRMultiVideoFragment<VB> sRMultiVideoFragment = this.rayksgxt;
                sRMultiVideoFragment.getClass();
                if (ServiceManager.vmkneqpo.cmnpsoju()) {
                    FragmentManager parentFragmentManager = sRMultiVideoFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    if (!parentFragmentManager.imykhjxu() && ((fragmentIvhgbltu = parentFragmentManager.ivhgbltu("/module_showroom/dialog/inviteMic")) == null || !fragmentIvhgbltu.isAdded())) {
                        ((DialogFragment) cmpsfbxt.vrmdykex.ikhwpfjl("/module_showroom/dialog/inviteMic", "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "/module_showroom/dialog/inviteMic");
                    }
                } else {
                    Collection collection = (List) ((vrmdykex) sRMultiVideoFragment.ircdkpjt()).vryhnwqf.rayksgxt();
                    if (collection == null) {
                        collection = EmptyList.rayksgxt;
                    }
                    Collection collection2 = (Iterable) collection;
                    if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                        PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo(sRMultiVideoFragment), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$onEmptyMicSeatClick$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final cdhnwfbx invoke(Boolean bool) {
                                if (bool.booleanValue()) {
                                    SRLinkMicViewModel.rmdnweqx((SRLinkMicViewModel) sRMultiVideoFragment.irdyhqob.getValue(), null, 3);
                                } else {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_live_permission_error));
                                }
                                return cdhnwfbx.vmkneqpo;
                            }
                        });
                    } else {
                        Iterator it = collection2.iterator();
                        while (it.hasNext()) {
                            SRCommonVideoChat sRCommonVideoChat = ((vrmdykex.cmnpsoju) it.next()).vmkneqpo;
                            if (sRCommonVideoChat != null) {
                                String strIrdyhqob = sRCommonVideoChat.irdyhqob();
                                UserBean.rayksgxt.getClass();
                                iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                                if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIrdyhqob, ihpsofjbVarRayksgxt != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt) : null)) {
                                }
                            }
                        }
                        PermissionXExtKt.cmnpsoju(new cykhqpso.vmkneqpo(sRMultiVideoFragment), new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, new rmykpgbt<Boolean, cdhnwfbx>() { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$onEmptyMicSeatClick$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // irckwqgf.rmykpgbt
                            public final cdhnwfbx invoke(Boolean bool) {
                                if (bool.booleanValue()) {
                                    SRLinkMicViewModel.rmdnweqx((SRLinkMicViewModel) sRMultiVideoFragment.irdyhqob.getValue(), null, 3);
                                } else {
                                    mdhnqpfx.ikhwpfjl.cmnpsoju(StringExtKt.rayksgxt(R.string.showroom_text_live_permission_error));
                                }
                                return cdhnwfbx.vmkneqpo;
                            }
                        });
                    }
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
        iamdjlxu().setOnOccupiedMicSeatClickListener(new rmykpgbt<SRCommonVideoChat, cdhnwfbx>(this) { // from class: com.showroom.ui.fragment.video.SRMultiVideoFragment$initView$2
            public final /* synthetic */ SRMultiVideoFragment<VB> rayksgxt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.rayksgxt = this;
            }

            @Override // irckwqgf.rmykpgbt
            public final cdhnwfbx invoke(SRCommonVideoChat sRCommonVideoChat) {
                SREnterRoomBean sREnterRoomBean;
                SRCommonRoomInfoBean sRCommonRoomInfoBeanVmkneqpo;
                String id;
                SRCommonVideoChat videoChat = sRCommonVideoChat;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(videoChat, "videoChat");
                ShowRoomBaseFragment showRoomBaseFragment = this.rayksgxt;
                showRoomBaseFragment.getClass();
                String strIrdyhqob = videoChat.irdyhqob();
                if (strIrdyhqob != null && (sREnterRoomBean = ((vrmdykex) showRoomBaseFragment.ircdkpjt()).cdhnwfbx) != null && (sRCommonRoomInfoBeanVmkneqpo = sREnterRoomBean.vmkneqpo()) != null && (id = sRCommonRoomInfoBeanVmkneqpo.getId()) != null) {
                    String strIrdyhqob2 = videoChat.irdyhqob();
                    UserBean.rayksgxt.getClass();
                    iamdkhob.ihpsofjb ihpsofjbVarRayksgxt = UserBean.vmkneqpo.rayksgxt();
                    if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(strIrdyhqob2, ihpsofjbVarRayksgxt != null ? com.netease.nimlib.j.vmkneqpo.rayksgxt(ihpsofjbVarRayksgxt) : null)) {
                        if (ServiceManager.vmkneqpo.cmnpsoju()) {
                            FragmentManager parentFragmentManager = showRoomBaseFragment.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                            Fragment fragmentIvhgbltu = parentFragmentManager.ivhgbltu("ShowRoomCardDialog");
                            if (fragmentIvhgbltu == null || !fragmentIvhgbltu.isAdded()) {
                                ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", strIrdyhqob, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager, "ShowRoomCardDialog");
                            }
                        } else {
                            FragmentManager parentFragmentManager2 = showRoomBaseFragment.getParentFragmentManager();
                            kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager2, "parentFragmentManager");
                            Boolean boolVryhnwqf = videoChat.vryhnwqf();
                            Boolean bool = Boolean.TRUE;
                            boolean zVmkneqpo = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(boolVryhnwqf, bool);
                            boolean zVmkneqpo2 = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(videoChat.vrdkhpbx(), bool);
                            imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                            Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/liveInteraction").withString("roomId", id).withBoolean("isVideoMode", zVmkneqpo).withBoolean("isMute", zVmkneqpo2).withBoolean("isMultiMic", true).navigation();
                            kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                            ((DialogFragment) objNavigation).show(parentFragmentManager2, "/module_showroom/dialog/liveInteraction");
                        }
                    } else if (ServiceManager.vmkneqpo.cmnpsoju()) {
                        FragmentManager parentFragmentManager3 = showRoomBaseFragment.getParentFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager3, "parentFragmentManager");
                        Boolean boolVryhnwqf2 = videoChat.vryhnwqf();
                        Boolean bool2 = Boolean.TRUE;
                        boolean zVmkneqpo3 = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(boolVryhnwqf2, bool2);
                        boolean zVmkneqpo4 = kotlin.jvm.internal.cdhnwfbx.vmkneqpo(videoChat.vrdkhpbx(), bool2);
                        boolean z = !kotlin.jvm.internal.cdhnwfbx.vmkneqpo(videoChat.cdhnwfbx(), Boolean.FALSE);
                        imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                        Postcard postcardVmkneqpo = imdkhjlx.vmkneqpo.vmkneqpo("/module_showroom/dialog/hostLiveInteraction");
                        postcardVmkneqpo.withString("userId", strIrdyhqob);
                        postcardVmkneqpo.withString("roomId", id);
                        postcardVmkneqpo.withBoolean("isVideoMode", zVmkneqpo3);
                        postcardVmkneqpo.withBoolean("isMute", zVmkneqpo4);
                        postcardVmkneqpo.withBoolean("isVideoVisible", z);
                        postcardVmkneqpo.withBoolean("isMultiMic", true);
                        Object objNavigation2 = postcardVmkneqpo.navigation();
                        kotlin.jvm.internal.cdhnwfbx.rayksgxt(objNavigation2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                        ((DialogFragment) objNavigation2).show(parentFragmentManager3, "/module_showroom/dialog/hostLiveInteraction");
                    } else {
                        FragmentManager parentFragmentManager4 = showRoomBaseFragment.getParentFragmentManager();
                        kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager4, "parentFragmentManager");
                        Fragment fragmentIvhgbltu2 = parentFragmentManager4.ivhgbltu("ShowRoomCardDialog");
                        if (fragmentIvhgbltu2 == null || !fragmentIvhgbltu2.isAdded()) {
                            ((DialogFragment) com.voiceroom.ui.dialog.cmnpsoju.cmdkheqj("/module_showroom/dialog/userCard", "userId", strIrdyhqob, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment")).show(parentFragmentManager4, "ShowRoomCardDialog");
                        }
                    }
                }
                return cdhnwfbx.vmkneqpo;
            }
        });
    }

    public abstract com.showroom.ui.view.vmkneqpo vradeblt();

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}