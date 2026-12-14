package com.voiceroom.ui.fragment.voiceroomPreview;

import com.bufallobill.pikatburungributmerdu.R;

import acdywgoj.rayksgxt;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.voiceroom.base.BaseFragment;
import irckwqgf.rmykpgbt;
import java.io.File;
import kotlin.cmnpsoju;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.text.rachnptu;
import kotlin.text.rcmdsgjl;
import rykwsojt.icmypjxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class VoiceRoomBackgroundPreviewFragment extends BaseFragment<icmypjxt> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(rpsgjblx.vmkneqpo.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomBackgroundPreviewFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomBackgroundPreviewFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PathType {
        public static final PathType adhwqgfj;
        public static final /* synthetic */ PathType[] ikhwpfjl;
        public static final PathType ivramyku;
        public static final PathType rayksgxt;

        static {
            PathType pathType = new PathType("NETWORK", 0);
            rayksgxt = pathType;
            PathType pathType2 = new PathType("LOCAL", 1);
            ivramyku = pathType2;
            PathType pathType3 = new PathType("UNKNOWN", 2);
            adhwqgfj = pathType3;
            ikhwpfjl = new PathType[]{pathType, pathType2, pathType3};
        }

        public PathType() {
            throw null;
        }

        public static PathType valueOf(String str) {
            return (PathType) Enum.valueOf(PathType.class, str);
        }

        public static PathType[] values() {
            return (PathType[]) ikhwpfjl.clone();
        }
    }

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
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) {
        return icmypjxt.vmkneqpo(layoutInflater);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        myweqsfj.ikhwpfjl(vrahqpbl().cmnpsoju, R.mipmap.voiceroom_bg_room_background_normber);
        ((rpsgjblx.vmkneqpo) this.ikhwpfjl.getValue()).ivramyku.adhwqgfj(getViewLifecycleOwner(), new vmkneqpo(new rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.voiceroomPreview.VoiceRoomBackgroundPreviewFragment$initView$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                VoiceRoomBackgroundPreviewFragment.PathType pathType;
                String str2 = str;
                if (str2 != null) {
                    ImageView imageView = this.rayksgxt.vrahqpbl().cmnpsoju;
                    String string = rcmdsgjl.mdeqsofl(str2).toString();
                    if (string == null) {
                        string = "";
                    }
                    if (rachnptu.ircmdwst(string, "http://", false) || rachnptu.ircmdwst(string, "https://", false)) {
                        pathType = VoiceRoomBackgroundPreviewFragment.PathType.rayksgxt;
                    } else {
                        pathType = (rachnptu.ircmdwst(string, "/storage/emulated/0/Android/data/", false) || rachnptu.ircmdwst(string, "file://", false) || rachnptu.ircmdwst(string, "content://", false) || rachnptu.ircmdwst(string, "/", false)) ? VoiceRoomBackgroundPreviewFragment.PathType.ivramyku : VoiceRoomBackgroundPreviewFragment.PathType.adhwqgfj;
                    }
                    String string2 = rcmdsgjl.mdeqsofl(str2).toString();
                    String file = string2 != null ? string2 : "";
                    int iOrdinal = pathType.ordinal();
                    if (iOrdinal != 0) {
                        file = (iOrdinal == 1 && file.length() > 0) ? new File(file) : null;
                    }
                    com.example.common.utils.rcmdsgjl.ikhwpfjl(imageView, file, iramdesf.vmkneqpo(250), iramdesf.vmkneqpo(541), R.mipmap.voiceroom_bg_room_background_normber, (Integer) null, false, 4064);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
    }
}