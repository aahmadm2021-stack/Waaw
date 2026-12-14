package com.wanxing.module_main.ui.fragment.resourcePreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.StringExtKt;
import com.example.common.widget.AvatarView;
import com.example.module_net.response.UserBean;
import com.net.retrofit.bean.MallBean;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import radynpso.imykhjxu;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Store Buyer/Gifter vs Wearer (Frames & Entrances)
 * Detected Roles: Store Buyer / Gifter vs Wearer (Frames & Entrances)
 * Domain Role Signals: voiceroom
 */

public final class PreviewAvatarFrameFragment extends BaseFragment<imykhjxu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(com.wanxing.module_main.ui.viewmodel.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewAvatarFrameFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewAvatarFrameFragment$special$$inlined$activityViewModels$default$2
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
        public final /* synthetic */ rmykpgbt vmkneqpo;

        public vmkneqpo(rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = rmykpgbtVar;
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
        public final cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_fragment_preview_avatar_frame, (ViewGroup) null, false);
        AvatarView avatarViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.preview_avatar_frame, constraintLayoutInflate);
        if (avatarViewIcdkqoxt != null) {
            return new imykhjxu(constraintLayoutInflate, avatarViewIcdkqoxt);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(R.id.preview_avatar_frame)));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ((com.wanxing.module_main.ui.viewmodel.vmkneqpo) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<MallBean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.resourcePreview.PreviewAvatarFrameFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MallBean mallBean) {
                MallBean mallBean2 = mallBean;
                if (mallBean2 != null) {
                    AvatarView avatarView = this.rayksgxt.vrahqpbl().cmnpsoju;
                    UserBean.rayksgxt.getClass();
                    UserBean userBeanAmeqpsol = UserBean.vmkneqpo.ameqpsol();
                    String strVrmdykex = StringExtKt.vrmdykex(userBeanAmeqpsol != null ? userBeanAmeqpsol.getAvatar() : null);
                    String strVrmdykex2 = StringExtKt.vrmdykex(mallBean2.vryhnwqf());
                    Boolean boolCmnpsoju = mallBean2.cmnpsoju();
                    UserBean userBeanAmeqpsol2 = UserBean.vmkneqpo.ameqpsol();
                    AvatarView.vmkneqpo vmkneqpoVar = new AvatarView.vmkneqpo(strVrmdykex, strVrmdykex2, boolCmnpsoju, userBeanAmeqpsol2 != null ? userBeanAmeqpsol2.rachnptu() : null, (String) null, 16, (kotlin.jvm.internal.rmykpgbt) null);
                    int i = AvatarView.ikhwpfjl;
                    avatarView.cmnpsoju(vmkneqpoVar, false);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        imykhjxu imykhjxuVarVrahqpbl = vrahqpbl();
        imykhjxuVarVrahqpbl.vmkneqpo.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 25));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}