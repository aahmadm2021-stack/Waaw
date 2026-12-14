package com.showroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import achqslxu.ameqpsol;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.constraintLayout.AspectRatioConstraintLayout;
import com.example.common.widget.room_effect_one_by_one.RoomEffectPlayer;
import com.example.common.widget.vap.VapAnimView;
import com.showroom.bean.MyShowRoomConfigBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.services.dispatcher.attachment.SendGiftAllRoomAttachment;
import com.showroom.services.dispatcher.attachment.SendGiftLuckyGiftAttachment;
import com.showroom.ui.activity.ShowRoomListActivity;
import com.showroom.ui.viewmodel.anim.rmykpgbt;
import dykhpgtu.mdkepoxu;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.cmnpsoju;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.rayksgxt;
import racmeofx.cmdkheqj;
import rcmqpgjt.iamhqsgx;
import rcmqpgjt.rweobxtu;

public final class SRSystemAnimFragment extends ShowRoomBaseFragment<rmykpgbt, mdkepoxu> {
    public final rayksgxt vrmdykex = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<RoomEffectPlayer>() { // from class: com.showroom.ui.fragment.anim.SRSystemAnimFragment$effectPlayer$2
        {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // irckwqgf.vmkneqpo
        public final RoomEffectPlayer invoke() {
            SRSystemAnimFragment sRSystemAnimFragment = this.rayksgxt;
            VapAnimView vapAnimView = ((mdkepoxu) sRSystemAnimFragment.vrahqpbl()).ameqpsol;
            cdhnwfbx.ivramyku(vapAnimView, "mBinding.vapVoiceRoomSystemAnim");
            return new RoomEffectPlayer(sRSystemAnimFragment, vapAnimView, ((mdkepoxu) sRSystemAnimFragment.vrahqpbl()).cmnpsoju, (LinkedList) null, 8, (kotlin.jvm.internal.rmykpgbt) null);
        }
    });

    public static final class vmkneqpo implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public final RoomEffectPlayer dyhsfjxt() {
        return (RoomEffectPlayer) this.vrmdykex.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        AspectRatioConstraintLayout aspectRatioConstraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_system_anim, (ViewGroup) null, false);
        int i = R.id.click_view;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.click_view, aspectRatioConstraintLayoutInflate);
        if (viewIcdkqoxt != null) {
            i = R.id.vap_voice_room_system_anim;
            VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_voice_room_system_anim, aspectRatioConstraintLayoutInflate);
            if (vapAnimViewIcdkqoxt != null) {
                return new mdkepoxu(aspectRatioConstraintLayoutInflate, viewIcdkqoxt, vapAnimViewIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(aspectRatioConstraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<rmykpgbt> irmysgfb() {
        return rmykpgbt.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() throws RuntimeException {
        super.onDestroyView();
        idynwqps();
        try {
            ((mdkepoxu) vrahqpbl()).ameqpsol.irdyhqob();
        } catch (Exception unused) {
        }
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().irdyhqob.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<MyShowRoomConfigBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRSystemAnimFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MyShowRoomConfigBean myShowRoomConfigBean) {
                MyShowRoomConfigBean myShowRoomConfigBean2 = myShowRoomConfigBean;
                if (myShowRoomConfigBean2 != null && !myShowRoomConfigBean2.getCanShowGiftSendPushAnim()) {
                    SRSystemAnimFragment.this.dyhsfjxt().vmkneqpo();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new irckwqgf.rmykpgbt<com.showroom.services.dispatcher.base.vmkneqpo<?>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SRSystemAnimFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.showroom.services.dispatcher.base.vmkneqpo<?> vmkneqpoVar) {
                SendGiftLuckyGiftAttachment.vmkneqpo data;
                Iterable<ivrckeoj.ivramyku.vmkneqpo> iterableRmdnweqx;
                String strRayksgxt;
                iamhqsgx iamhqsgxVar;
                com.showroom.services.dispatcher.base.vmkneqpo<?> vmkneqpoVar2 = vmkneqpoVar;
                if (vmkneqpoVar2 != null) {
                    SRSystemAnimFragment sRSystemAnimFragment = SRSystemAnimFragment.this;
                    ShowRoomListActivity activity = sRSystemAnimFragment.getActivity();
                    ShowRoomListActivity showRoomListActivity = activity instanceof ShowRoomListActivity ? activity : null;
                    if (showRoomListActivity != null) {
                        WeakReference weakReference = new WeakReference(showRoomListActivity);
                        if (vmkneqpoVar2 instanceof SendGiftAllRoomAttachment) {
                            SendGiftAllRoomAttachment sendGiftAllRoomAttachment = (SendGiftAllRoomAttachment) vmkneqpoVar2;
                            ivrckeoj.ivramyku data2 = sendGiftAllRoomAttachment.getData();
                            if (data2 != null && (iterableRmdnweqx = data2.rmdnweqx()) != null) {
                                for (ivrckeoj.ivramyku.vmkneqpo vmkneqpoVar3 : iterableRmdnweqx) {
                                    ivrckeoj.ivramyku data3 = sendGiftAllRoomAttachment.getData();
                                    String strRcmdsgjl = data3 != null ? data3.rcmdsgjl() : null;
                                    ivrckeoj.ivramyku data4 = sendGiftAllRoomAttachment.getData();
                                    String strIcdkqoxt = data4 != null ? data4.icdkqoxt() : null;
                                    ivrckeoj.ivramyku data5 = sendGiftAllRoomAttachment.getData();
                                    String strAmeqpsol = data5 != null ? data5.ameqpsol() : null;
                                    ivrckeoj.ivramyku data6 = sendGiftAllRoomAttachment.getData();
                                    String strVryhnwqf = data6 != null ? data6.vryhnwqf() : null;
                                    ivrckeoj.ivramyku data7 = sendGiftAllRoomAttachment.getData();
                                    String strCdhnwfbx = data7 != null ? data7.cdhnwfbx() : null;
                                    ivrckeoj.ivramyku data8 = sendGiftAllRoomAttachment.getData();
                                    String strAmeqpsol2 = (data8 == null || (iamhqsgxVar = ((rweobxtu) data8).vmkneqpo) == null) ? null : iamhqsgxVar.ameqpsol();
                                    ivrckeoj.ivramyku data9 = sendGiftAllRoomAttachment.getData();
                                    String strValueOf = String.valueOf(data9 != null ? data9.ikhwpfjl() : null);
                                    String strVmkneqpo = vmkneqpoVar3 != null ? vmkneqpoVar3.vmkneqpo() : null;
                                    String strRayksgxt2 = vmkneqpoVar3 != null ? vmkneqpoVar3.rayksgxt() : null;
                                    ivrckeoj.ivramyku data10 = sendGiftAllRoomAttachment.getData();
                                    String strMyweqsfj = data10 != null ? data10.myweqsfj() : null;
                                    ivrckeoj.ivramyku data11 = sendGiftAllRoomAttachment.getData();
                                    String strVrdkhpbx = data11 != null ? data11.vrdkhpbx() : null;
                                    ivrckeoj.ivramyku data12 = sendGiftAllRoomAttachment.getData();
                                    String strVrmdykex = data12 != null ? data12.vrmdykex() : null;
                                    ivrckeoj.ivramyku data13 = sendGiftAllRoomAttachment.getData();
                                    String strAdhwqgfj = data13 != null ? data13.adhwqgfj() : null;
                                    ivrckeoj.ivramyku data14 = sendGiftAllRoomAttachment.getData();
                                    ivrckeoj.vmkneqpo vmkneqpoVar4 = new ivrckeoj.vmkneqpo(strRcmdsgjl, strIcdkqoxt, strAmeqpsol, strVryhnwqf, strCdhnwfbx, strAmeqpsol2, strValueOf, strVmkneqpo, strRayksgxt2, strMyweqsfj, strVrdkhpbx, strVrmdykex, strAdhwqgfj, data14 != null ? data14.ivramyku() : null);
                                    String strCmnpsoju = vmkneqpoVar3 != null ? vmkneqpoVar3.cmnpsoju() : null;
                                    rayksgxt rayksgxtVar = StringExtKt.vmkneqpo;
                                    if (cdhnwfbx.vmkneqpo(strCmnpsoju, "YES")) {
                                        RoomEffectPlayer roomEffectPlayerDyhsfjxt = sRSystemAnimFragment.dyhsfjxt();
                                        boolean z = !sRSystemAnimFragment.ircdkpjt().rmdnweqx;
                                        ivrckeoj.ivramyku data15 = sendGiftAllRoomAttachment.getData();
                                        if (data15 == null || (strRayksgxt = data15.rayksgxt()) == null) {
                                            strRayksgxt = "";
                                        }
                                        roomEffectPlayerDyhsfjxt.cmnpsoju(new achqslxu.cmnpsoju(z, weakReference, strRayksgxt, sRSystemAnimFragment.ircdkpjt().cmdkheqj, vmkneqpoVar4));
                                    } else {
                                        sRSystemAnimFragment.dyhsfjxt().cmnpsoju(new achqslxu.vmkneqpo(!sRSystemAnimFragment.ircdkpjt().rmdnweqx, weakReference, sRSystemAnimFragment.ircdkpjt().cmdkheqj, vmkneqpoVar4));
                                    }
                                }
                            }
                        } else if ((vmkneqpoVar2 instanceof SendGiftLuckyGiftAttachment) && (data = ((SendGiftLuckyGiftAttachment) vmkneqpoVar2).getData()) != null) {
                            Collection collectionAdhwqgfj = data.adhwqgfj();
                            if (collectionAdhwqgfj == null || collectionAdhwqgfj.isEmpty()) {
                                sRSystemAnimFragment.dyhsfjxt().cmnpsoju(new ameqpsol(!sRSystemAnimFragment.ircdkpjt().rmdnweqx, weakReference, sRSystemAnimFragment.ircdkpjt().cmdkheqj, data, null));
                            } else {
                                Iterable iterableAdhwqgfj = data.adhwqgfj();
                                if (iterableAdhwqgfj != null) {
                                    Iterator it = iterableAdhwqgfj.iterator();
                                    while (it.hasNext()) {
                                        sRSystemAnimFragment.dyhsfjxt().cmnpsoju(new achqslxu.rayksgxt(!sRSystemAnimFragment.ircdkpjt().rmdnweqx, weakReference, sRSystemAnimFragment.ircdkpjt().cmdkheqj, data, (cmdkheqj) it.next()));
                                    }
                                }
                            }
                        }
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        try {
            dyhsfjxt().vmkneqpo();
        } catch (Exception unused) {
        }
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