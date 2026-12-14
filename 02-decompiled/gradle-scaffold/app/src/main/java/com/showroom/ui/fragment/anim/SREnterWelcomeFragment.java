package com.showroom.ui.fragment.anim;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.ikhwpfjl;
import com.example.common.widget.room_effect_one_by_one.RoomEffectPlayer;
import com.example.common.widget.vap.VapAnimView;
import com.net.retrofit.bean.showroom.SRCommonRoomViewer;
import com.showroom.bean.EnterRoomRidesBean;
import com.showroom.bean.MyShowRoomConfigBean;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.ui.viewmodel.anim.irdyhqob;
import dykhpgtu.icmdnblx;
import irckwqgf.rmykpgbt;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.cmnpsoju;
import kotlin.collections.rachnptu;
import kotlin.ivramyku;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.rayksgxt;

public final class SREnterWelcomeFragment extends ShowRoomBaseFragment<irdyhqob, icmdnblx> {
    public final LinkedList<com.example.common.widget.room_effect_one_by_one.vmkneqpo> vrmdykex = new LinkedList<>();
    public final rayksgxt irdyhqob = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<List<? extends RoomEffectPlayer>>() { // from class: com.showroom.ui.fragment.anim.SREnterWelcomeFragment$roomEffectPlayerList$2
        {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // irckwqgf.vmkneqpo
        public final List<? extends RoomEffectPlayer> invoke() {
            SREnterWelcomeFragment sREnterWelcomeFragment = this.rayksgxt;
            VapAnimView vapAnimView = ((icmdnblx) sREnterWelcomeFragment.vrahqpbl()).cmnpsoju;
            cdhnwfbx.ivramyku(vapAnimView, "mBinding.vapView1");
            LinkedList<com.example.common.widget.room_effect_one_by_one.vmkneqpo> linkedList = sREnterWelcomeFragment.vrmdykex;
            RoomEffectPlayer roomEffectPlayer = new RoomEffectPlayer(sREnterWelcomeFragment, vapAnimView, (View) null, linkedList);
            VapAnimView vapAnimView2 = ((icmdnblx) sREnterWelcomeFragment.vrahqpbl()).ameqpsol;
            cdhnwfbx.ivramyku(vapAnimView2, "mBinding.vapView2");
            RoomEffectPlayer roomEffectPlayer2 = new RoomEffectPlayer(sREnterWelcomeFragment, vapAnimView2, (View) null, linkedList);
            VapAnimView vapAnimView3 = ((icmdnblx) sREnterWelcomeFragment.vrahqpbl()).rayksgxt;
            cdhnwfbx.ivramyku(vapAnimView3, "mBinding.vapView3");
            return rachnptu.adhwqgfj(roomEffectPlayer, roomEffectPlayer2, new RoomEffectPlayer(sREnterWelcomeFragment, vapAnimView3, (View) null, linkedList));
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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_enter_welcome, (ViewGroup) null, false);
        int i = R.id.space_vap2;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.space_vap2, constraintLayoutInflate) != null) {
            i = R.id.space_vap3;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.space_vap3, constraintLayoutInflate) != null) {
                i = R.id.vap_view1;
                VapAnimView vapAnimViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_view1, constraintLayoutInflate);
                if (vapAnimViewIcdkqoxt != null) {
                    i = R.id.vap_view2;
                    VapAnimView vapAnimViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_view2, constraintLayoutInflate);
                    if (vapAnimViewIcdkqoxt2 != null) {
                        i = R.id.vap_view3;
                        VapAnimView vapAnimViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.vap_view3, constraintLayoutInflate);
                        if (vapAnimViewIcdkqoxt3 != null) {
                            return new icmdnblx(constraintLayoutInflate, vapAnimViewIcdkqoxt, vapAnimViewIcdkqoxt2, vapAnimViewIcdkqoxt3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<irdyhqob> irmysgfb() {
        return irdyhqob.class;
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        super.setLiveDataObserve(ircmdwstVar);
        ircdkpjt().vrmdykex.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<EnterRoomRidesBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SREnterWelcomeFragment.setLiveDataObserve.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(EnterRoomRidesBean enterRoomRidesBean) {
                SRCommonRoomViewer.ViewerEnterEffect enterEffect;
                String strVmkneqpo;
                Object next;
                EnterRoomRidesBean enterRoomRidesBean2 = enterRoomRidesBean;
                if (enterRoomRidesBean2 != null && (enterEffect = enterRoomRidesBean2.getEnterEffect()) != null && (strVmkneqpo = enterEffect.vmkneqpo()) != null) {
                    String nick = enterRoomRidesBean2.getNick();
                    if (nick == null) {
                        nick = "";
                    }
                    SREnterWelcomeFragment sREnterWelcomeFragment = SREnterWelcomeFragment.this;
                    Iterator it = ((List) sREnterWelcomeFragment.irdyhqob.getValue()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        VapAnimView vapAnimView = ((RoomEffectPlayer) next).cmnpsoju;
                        if (!vapAnimView.rayksgxt() && !vapAnimView.myweqsfj) {
                            break;
                        }
                    }
                    RoomEffectPlayer roomEffectPlayer = (RoomEffectPlayer) next;
                    vranwfxu.vmkneqpo vmkneqpoVar = new vranwfxu.vmkneqpo(strVmkneqpo, nick);
                    if (roomEffectPlayer == null) {
                        sREnterWelcomeFragment.vrmdykex.add(vmkneqpoVar);
                    } else {
                        roomEffectPlayer.cmnpsoju(vmkneqpoVar);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<Rect, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SREnterWelcomeFragment.setLiveDataObserve.2
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Rect rect) {
                Rect it = rect;
                cdhnwfbx.adhwqgfj(it, "it");
                SREnterWelcomeFragment sREnterWelcomeFragment = SREnterWelcomeFragment.this;
                int[] iArr = {0, translationY};
                ((icmdnblx) sREnterWelcomeFragment.vrahqpbl()).vmkneqpo.getLocationOnScreen(iArr);
                int height = ((icmdnblx) sREnterWelcomeFragment.vrahqpbl()).vmkneqpo.getHeight();
                int translationY = (int) (iArr[1] - ((icmdnblx) sREnterWelcomeFragment.vrahqpbl()).vmkneqpo.getTranslationY());
                ((icmdnblx) sREnterWelcomeFragment.vrahqpbl()).vmkneqpo.setTranslationY(((it.top - translationY) - height) - ikhwpfjl.vmkneqpo(8.0f));
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().ikhwpfjl.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<MyShowRoomConfigBean, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.anim.SREnterWelcomeFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MyShowRoomConfigBean myShowRoomConfigBean) {
                MyShowRoomConfigBean myShowRoomConfigBean2 = myShowRoomConfigBean;
                if (myShowRoomConfigBean2 != null && !myShowRoomConfigBean2.getCanShowWelcomeAnima()) {
                    Iterator it = ((List) SREnterWelcomeFragment.this.irdyhqob.getValue()).iterator();
                    while (it.hasNext()) {
                        ((RoomEffectPlayer) it.next()).vmkneqpo();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final void vayhefxu() {
        Iterator it = ((List) this.irdyhqob.getValue()).iterator();
        while (it.hasNext()) {
            ((RoomEffectPlayer) it.next()).vmkneqpo();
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