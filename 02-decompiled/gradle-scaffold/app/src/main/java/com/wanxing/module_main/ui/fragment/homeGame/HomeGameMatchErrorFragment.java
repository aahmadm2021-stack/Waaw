package com.wanxing.module_main.ui.fragment.homeGame;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.iramdesf;
import com.net.retrofit.bean.HomeGame;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameMatchViewModel;
import irckwqgf.rmykpgbt;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.myweqsfj;
import vadyqpsf.rmkwqpsb;

public final class HomeGameMatchErrorFragment extends BaseFragment<rmkwqpsb> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameMatchViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchErrorFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchErrorFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_game_match_error, (ViewGroup) null, false);
        int i = R.id.cl_game_match_create_room;
        ConstraintLayout constraintLayoutIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.cl_game_match_create_room, constraintLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            i = R.id.iv_game_match_create_room;
            if (cdhnwfbx.icdkqoxt(R.id.iv_game_match_create_room, constraintLayoutInflate) != null) {
                i = R.id.iv_match_game_error_cover;
                ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_match_game_error_cover, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.svg_match_anim;
                    if (cdhnwfbx.icdkqoxt(R.id.svg_match_anim, constraintLayoutInflate) != null) {
                        i = R.id.tv_game_match_cancel;
                        TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_game_match_cancel, constraintLayoutInflate);
                        if (textViewIcdkqoxt != null) {
                            i = R.id.tv_game_match_create_room;
                            if (cdhnwfbx.icdkqoxt(R.id.tv_game_match_create_room, constraintLayoutInflate) != null) {
                                i = R.id.tv_match_error;
                                if (cdhnwfbx.icdkqoxt(R.id.tv_match_error, constraintLayoutInflate) != null) {
                                    i = R.id.tv_match_error_msg;
                                    if (cdhnwfbx.icdkqoxt(R.id.tv_match_error_msg, constraintLayoutInflate) != null) {
                                        return new rmkwqpsb(constraintLayoutInflate, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt);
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

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ViewModelLazy viewModelLazy = this.ikhwpfjl;
        ((HomeGameMatchViewModel) viewModelLazy.getValue()).vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<myweqsfj, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchErrorFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(myweqsfj myweqsfjVar) {
                String strVmkneqpo;
                myweqsfj myweqsfjVar2 = myweqsfjVar;
                if (myweqsfjVar2 != null && (strVmkneqpo = myweqsfjVar2.vmkneqpo()) != null) {
                    final HomeGameMatchErrorFragment homeGameMatchErrorFragment = this.rayksgxt;
                    FragmentManager parentFragmentManager = homeGameMatchErrorFragment.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, strVmkneqpo, "", new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchErrorFragment$initData$1$1$1
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            homeGameMatchErrorFragment.requireActivity().finish();
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    }, (irckwqgf.vmkneqpo) null, 16);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((HomeGameMatchViewModel) viewModelLazy.getValue()).ivramyku.adhwqgfj(this, new vmkneqpo(new rmykpgbt<HomeGame, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameMatchErrorFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HomeGame homeGame) {
                HomeGame homeGame2 = homeGame;
                ImageView imageView = this.rayksgxt.vrahqpbl().ameqpsol;
                String strRayksgxt = homeGame2 != null ? homeGame2.rayksgxt() : null;
                float f = 80;
                com.example.common.utils.myweqsfj.vrdkhpbx(imageView, strRayksgxt, 8.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 32);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        rmkwqpsb rmkwqpsbVarVrahqpbl = vrahqpbl();
        rmkwqpsbVarVrahqpbl.rayksgxt.setOnClickListener(new rayksgxt(this, 1));
        rmkwqpsb rmkwqpsbVarVrahqpbl2 = vrahqpbl();
        rmkwqpsbVarVrahqpbl2.cmnpsoju.setOnClickListener(new rayksgxt(this, 0));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
    }
}