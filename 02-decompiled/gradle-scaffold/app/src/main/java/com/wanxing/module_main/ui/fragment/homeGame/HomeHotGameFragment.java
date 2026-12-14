package com.wanxing.module_main.ui.fragment.homeGame;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.example.common.utils.iramdesf;
import com.example.common.utils.rcmdsgjl;
import com.example.common.widget.GameNameTextView;
import com.example.common.widget.SVGAImageView2;
import com.net.retrofit.bean.HomeGame;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.dialog.HomeGameListDialog;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameViewModel;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import kotlin.reflect.cdhnwfbx;
import rcmqpgjt.myweqsfj;
import vadyqpsf.imynwpfb;

public final class HomeHotGameFragment extends BaseFragment<imynwpfb> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$special$$inlined$activityViewModels$default$2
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
        NestedScrollView nestedScrollViewInflate = layoutInflater.inflate(R.layout.module_main_fragment_hot_game, (ViewGroup) null, false);
        int i = R.id.iv_game_bg;
        if (cdhnwfbx.icdkqoxt(R.id.iv_game_bg, nestedScrollViewInflate) != null) {
            i = R.id.iv_game_icon;
            ImageView imageViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_game_icon, nestedScrollViewInflate);
            if (imageViewIcdkqoxt != null) {
                i = R.id.iv_game_match;
                SVGAImageView2 sVGAImageView2Icdkqoxt = cdhnwfbx.icdkqoxt(R.id.iv_game_match, nestedScrollViewInflate);
                if (sVGAImageView2Icdkqoxt != null) {
                    i = R.id.iv_hot_game_end;
                    ImageView imageViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.iv_hot_game_end, nestedScrollViewInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.iv_hot_game_start;
                        ImageView imageViewIcdkqoxt3 = cdhnwfbx.icdkqoxt(R.id.iv_hot_game_start, nestedScrollViewInflate);
                        if (imageViewIcdkqoxt3 != null) {
                            i = R.id.tv_game_name;
                            GameNameTextView gameNameTextViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_game_name, nestedScrollViewInflate);
                            if (gameNameTextViewIcdkqoxt != null) {
                                i = R.id.tv_hot_game_create;
                                TextView textViewIcdkqoxt = cdhnwfbx.icdkqoxt(R.id.tv_hot_game_create, nestedScrollViewInflate);
                                if (textViewIcdkqoxt != null) {
                                    i = R.id.tv_hot_game_diamond;
                                    if (cdhnwfbx.icdkqoxt(R.id.tv_hot_game_diamond, nestedScrollViewInflate) != null) {
                                        i = R.id.tv_hot_game_list;
                                        TextView textViewIcdkqoxt2 = cdhnwfbx.icdkqoxt(R.id.tv_hot_game_list, nestedScrollViewInflate);
                                        if (textViewIcdkqoxt2 != null) {
                                            return new imynwpfb(nestedScrollViewInflate, imageViewIcdkqoxt, sVGAImageView2Icdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, gameNameTextViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(nestedScrollViewInflate.getResources().getResourceName(i)));
    }

    public final void ircdkpjt(boolean z) {
        Integer num;
        int iIntValue;
        int iIntValue2;
        int i;
        List list = (List) irmysgfb().adhwqgfj.rayksgxt();
        if (list == null || (num = (Integer) irmysgfb().ikhwpfjl.rayksgxt()) == null) {
            return;
        }
        if (num.intValue() != 0) {
            if (num.intValue() == list.size() - 1) {
                if (z) {
                    i = 0;
                } else {
                    iIntValue = num.intValue();
                }
            } else if (z) {
                iIntValue2 = num.intValue();
                i = iIntValue2 + 1;
            } else {
                iIntValue = num.intValue();
            }
            i = iIntValue - 1;
        } else if (z) {
            iIntValue2 = num.intValue();
            i = iIntValue2 + 1;
        } else {
            iIntValue = list.size();
            i = iIntValue - 1;
        }
        irmysgfb().ikhwpfjl.ihpsofjb(Integer.valueOf(i));
    }

    public final HomeGameViewModel irmysgfb() {
        return (HomeGameViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        irmysgfb().rmdnweqx.adhwqgfj(this, new vmkneqpo(new rmykpgbt<myweqsfj, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(myweqsfj myweqsfjVar) {
                String strVmkneqpo;
                myweqsfj myweqsfjVar2 = myweqsfjVar;
                if (myweqsfjVar2 != null && (strVmkneqpo = myweqsfjVar2.vmkneqpo()) != null) {
                    FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                    kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                    EnterVoiceRoomUtils.cmnpsoju(parentFragmentManager, strVmkneqpo, "", (irckwqgf.vmkneqpo) null, (irckwqgf.vmkneqpo) null, 24);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().ikhwpfjl.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Integer, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Integer num) {
                HomeGame homeGame;
                Integer num2 = num;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    HomeHotGameFragment homeHotGameFragment = this.rayksgxt;
                    List list = (List) homeHotGameFragment.irmysgfb().adhwqgfj.rayksgxt();
                    if (list != null && (homeGame = (HomeGame) kotlin.collections.neqsfblt.ivhgbltu(list, iIntValue)) != null) {
                        homeHotGameFragment.vrahqpbl().adhwqgfj.setText(homeGame.cmnpsoju());
                        ImageView imageView = homeHotGameFragment.vrahqpbl().cmnpsoju;
                        String strRayksgxt = homeGame.rayksgxt();
                        float f = 181;
                        com.example.common.utils.myweqsfj.vrdkhpbx(imageView, strRayksgxt, 14.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        imynwpfb imynwpfbVarVrahqpbl = vrahqpbl();
        final int i = 0;
        imynwpfbVarVrahqpbl.ivramyku.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.homeGame.ikhwpfjl
            public final /* synthetic */ HomeHotGameFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        HomeHotGameFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(false);
                        break;
                    default:
                        HomeHotGameFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(true);
                        break;
                }
            }
        });
        imynwpfb imynwpfbVarVrahqpbl2 = vrahqpbl();
        final int i2 = 1;
        imynwpfbVarVrahqpbl2.rayksgxt.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.fragment.homeGame.ikhwpfjl
            public final /* synthetic */ HomeHotGameFragment ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                switch (i2) {
                    case 0:
                        HomeHotGameFragment this$0 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.ircdkpjt(false);
                        break;
                    default:
                        HomeHotGameFragment this$1 = this.ivramyku;
                        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$1, "this$0");
                        this$1.ircdkpjt(true);
                        break;
                }
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$initListener$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                List list;
                HomeGame homeGame;
                String strVmkneqpo;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                final HomeHotGameFragment homeHotGameFragment = this.rayksgxt;
                Integer num = (Integer) homeHotGameFragment.irmysgfb().ikhwpfjl.rayksgxt();
                if (num != null && (list = (List) homeHotGameFragment.irmysgfb().adhwqgfj.rayksgxt()) != null && (homeGame = (HomeGame) list.get(num.intValue())) != null && (strVmkneqpo = homeGame.vmkneqpo()) != null) {
                    homeHotGameFragment.rmykpgbt(true);
                    homeHotGameFragment.irmysgfb().ivramyku(strVmkneqpo, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$initListener$3$1$1$1$1
                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            vrmdykex.ihpsofjb("/module_voiceroom/activity/voiceroom_create");
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    }, new irckwqgf.vmkneqpo<kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$initListener$3$1$1$1$2
                        {
                            super(0);
                        }

                        @Override // irckwqgf.vmkneqpo
                        public final kotlin.cdhnwfbx invoke() {
                            homeHotGameFragment.rmykpgbt(false);
                            return kotlin.cdhnwfbx.vmkneqpo;
                        }
                    });
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().vrmdykex, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                HomeGameListDialog homeGameListDialog = new HomeGameListDialog();
                FragmentManager parentFragmentManager = this.rayksgxt.getParentFragmentManager();
                kotlin.jvm.internal.cdhnwfbx.ivramyku(parentFragmentManager, "parentFragmentManager");
                rcmdsgjl.rmdnweqx(homeGameListDialog, parentFragmentManager, "HomeGameListDialog");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(vrahqpbl().ameqpsol, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeHotGameFragment$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                Collection collection;
                HomeGame homeGame;
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                HomeHotGameFragment homeHotGameFragment = this.rayksgxt;
                Integer num = (Integer) homeHotGameFragment.irmysgfb().ikhwpfjl.rayksgxt();
                if (num != null && (collection = (List) homeHotGameFragment.irmysgfb().adhwqgfj.rayksgxt()) != null && !collection.isEmpty() && (homeGame = (HomeGame) collection.get(num.intValue())) != null) {
                    imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                    imdkhjlx.vmkneqpo.vmkneqpo("/module_main/activity/game_match").withSerializable("gameInfo", homeGame).navigation();
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        irmysgfb().ikhwpfjl();
        vrahqpbl().ameqpsol.rmdnweqx("game_start_match.svga");
    }
}