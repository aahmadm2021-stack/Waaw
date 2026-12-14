package com.wanxing.module_main.ui.fragment.homeGame;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.adapter.BaseBindingAdapter;
import com.example.common.adapter.ViewBindingHolder;
import com.example.common.utils.StringExtKt;
import com.example.common.utils.iramdesf;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.MarqueeTextView;
import com.example.common.widget.RoomHomeListOnlineMemberView;
import com.example.common.widget.imageView.AspectRatioImageView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.wanxing.module_main.ui.viewmodel.homeGame.HomeGameViewModel;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import rcmqpgjt.adynwesg;
import rcmqpgjt.rcdeqgof;
import vadyqpsf.rkepsjbu;

public final class HomeGameRoomsFragment extends BaseFragment<rkepsjbu> {
    public final ViewModelLazy ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(HomeGameViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameRoomsFragment$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameRoomsFragment$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final kotlin.rayksgxt irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<HomeGameRoomAdapter>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameRoomsFragment$homeGameAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final HomeGameRoomsFragment.HomeGameRoomAdapter invoke() {
            return new HomeGameRoomsFragment.HomeGameRoomAdapter();
        }
    });
    public int vrmdykex;

    public static final class HomeGameRoomAdapter extends BaseBindingAdapter<adynwesg, vadyqpsf.cmnpsoju> {
        public final icdyhqxu.vmkneqpo imykhjxu(ViewGroup viewGroup, int i, LayoutInflater layoutInflater) throws NullPointerException {
            cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
            ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.item_home_game_rooms, viewGroup, false);
            int i2 = R.id.cl_online;
            ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_online, constraintLayoutInflate);
            if (constraintLayoutIcdkqoxt != null) {
                i2 = R.id.iv_game_room_lock;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_game_room_lock, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i2 = R.id.iv_game_room_logo;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_game_room_logo, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i2 = R.id.iv_game_rooms_country;
                        ImageView imageViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_game_rooms_country, constraintLayoutInflate);
                        if (imageViewIcdkqoxt3 != null) {
                            i2 = R.id.iv_game_rooms_cover;
                            AspectRatioImageView aspectRatioImageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_game_rooms_cover, constraintLayoutInflate);
                            if (aspectRatioImageViewIcdkqoxt != null) {
                                i2 = R.id.iv_online_count;
                                ImageView imageViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_online_count, constraintLayoutInflate);
                                if (imageViewIcdkqoxt4 != null) {
                                    i2 = R.id.online_member_view;
                                    RoomHomeListOnlineMemberView roomHomeListOnlineMemberViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.online_member_view, constraintLayoutInflate);
                                    if (roomHomeListOnlineMemberViewIcdkqoxt != null) {
                                        i2 = R.id.tv_game_rooms_state;
                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_game_rooms_state, constraintLayoutInflate);
                                        if (textViewIcdkqoxt != null) {
                                            i2 = R.id.tv_home_game_rooms_name;
                                            MarqueeTextView marqueeTextViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_home_game_rooms_name, constraintLayoutInflate);
                                            if (marqueeTextViewIcdkqoxt != null) {
                                                i2 = R.id.tv_online_number;
                                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_online_number, constraintLayoutInflate);
                                                if (textViewIcdkqoxt2 != null) {
                                                    return new vadyqpsf.cmnpsoju(constraintLayoutInflate, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, imageViewIcdkqoxt3, aspectRatioImageViewIcdkqoxt, imageViewIcdkqoxt4, roomHomeListOnlineMemberViewIcdkqoxt, textViewIcdkqoxt, marqueeTextViewIcdkqoxt, textViewIcdkqoxt2);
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
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i2)));
        }

        public final void vrmdykex(ivykpsjb.cmnpsoju cmnpsojuVar, Object obj) {
            ViewBindingHolder helper = (ViewBindingHolder) cmnpsojuVar;
            adynwesg adynwesgVar = (adynwesg) obj;
            cdhnwfbx.adhwqgfj(helper, "helper");
            vadyqpsf.cmnpsoju cmnpsojuVar2 = (vadyqpsf.cmnpsoju) helper.ivramyku;
            boolean z = false;
            cmnpsojuVar2.rayksgxt.setImageResource(adynwesgVar != null ? adynwesgVar.cmnpsoju() : 0);
            float f = 170;
            myweqsfj.vrdkhpbx(cmnpsojuVar2.adhwqgfj, adynwesgVar != null ? adynwesgVar.vmkneqpo() : null, 12.0f, iramdesf.vmkneqpo(f), iramdesf.vmkneqpo(f), 48);
            ImageView imageView = cmnpsojuVar2.ameqpsol;
            ConstraintLayout constraintLayout = cmnpsojuVar2.cmnpsoju;
            TextView textView = cmnpsojuVar2.irdyhqob;
            if (adynwesgVar == null || !adynwesgVar.vrmdykex()) {
                constraintLayout.setVisibility(0);
                textView.setVisibility(0);
                imageView.setVisibility(8);
            } else {
                constraintLayout.setVisibility(8);
                textView.setVisibility(8);
                imageView.setVisibility(0);
            }
            if (adynwesgVar != null && adynwesgVar.irdyhqob()) {
                z = true;
            }
            textView.setSelected(z);
            textView.setText((adynwesgVar == null || !adynwesgVar.irdyhqob()) ? StringExtKt.rayksgxt(R.string.text_game_rooms_state_ing) : StringExtKt.rayksgxt(R.string.text_game_rooms_state_waiting));
            myweqsfj.ikhwpfjl(cmnpsojuVar2.ikhwpfjl, R.mipmap.icon_game_line);
            cmnpsojuVar2.rmdnweqx.setText(adynwesgVar != null ? adynwesgVar.ivramyku() : null);
            cmnpsojuVar2.vrmdykex.setMemberList(adynwesgVar != null ? adynwesgVar.adhwqgfj() : null);
            cmnpsojuVar2.cmdkheqj.setText(adynwesgVar != null ? adynwesgVar.rayksgxt() : null);
            adkhejbu.vmkneqpo.rayksgxt.getClass();
            myweqsfj.ivramyku(cmnpsojuVar2.ivramyku, rmwflxtu.ameqpsol.vmkneqpo(adkhejbu.vmkneqpo.vmkneqpo.vmkneqpo(), adynwesgVar != null ? adynwesgVar.ikhwpfjl() : null), 4.0f);
        }
    }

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
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_main_fragment_game_room, (ViewGroup) null, false);
        int i = R.id.rb_game_type_all;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_game_type_all, constraintLayoutInflate) != null) {
            i = R.id.rb_game_type_carrom;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_game_type_carrom, constraintLayoutInflate) != null) {
                i = R.id.rb_game_type_eighiball;
                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_game_type_eighiball, constraintLayoutInflate) != null) {
                    i = R.id.rb_game_type_jackaroo;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_game_type_jackaroo, constraintLayoutInflate) != null) {
                        i = R.id.rb_game_type_ludo;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_game_type_ludo, constraintLayoutInflate) != null) {
                            i = R.id.rb_game_type_moneyopoly;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_game_type_moneyopoly, constraintLayoutInflate) != null) {
                                i = R.id.rb_game_type_monsters;
                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rb_game_type_monsters, constraintLayoutInflate) != null) {
                                    i = R.id.rg_game_type;
                                    RadioGroup radioGroupIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rg_game_type, constraintLayoutInflate);
                                    if (radioGroupIcdkqoxt != null) {
                                        i = R.id.rv_game_room_list;
                                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_game_room_list, constraintLayoutInflate);
                                        if (recyclerViewIcdkqoxt != null) {
                                            i = R.id.srl_game_room_list;
                                            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_game_room_list, constraintLayoutInflate);
                                            if (smartRefreshLayoutIcdkqoxt != null) {
                                                i = R.id.sv_game_room_type;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sv_game_room_type, constraintLayoutInflate) != null) {
                                                    return new rkepsjbu(constraintLayoutInflate, radioGroupIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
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

    public final HomeGameRoomAdapter ircdkpjt() {
        return (HomeGameRoomAdapter) this.irdyhqob.getValue();
    }

    public final HomeGameViewModel irmysgfb() {
        return (HomeGameViewModel) this.ikhwpfjl.getValue();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        irmysgfb().cmdkheqj.adhwqgfj(this, new vmkneqpo(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameRoomsFragment$initData$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                if (cdhnwfbx.vmkneqpo(bool, Boolean.TRUE)) {
                    HomeGameRoomsFragment homeGameRoomsFragment = this.rayksgxt;
                    homeGameRoomsFragment.vrahqpbl().cmnpsoju.check(R.id.rb_game_type_all);
                    homeGameRoomsFragment.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.ALL);
                    homeGameRoomsFragment.irmysgfb().cmdkheqj.ihpsofjb(Boolean.FALSE);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.adhwqgfj(this, new vmkneqpo(new rmykpgbt<HomeGameViewModel.HotGmeMicType, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameRoomsFragment$initData$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(HomeGameViewModel.HotGmeMicType hotGmeMicType) {
                HomeGameRoomsFragment homeGameRoomsFragment = this.rayksgxt;
                homeGameRoomsFragment.vrmdykex = 0;
                homeGameRoomsFragment.irmysgfb().adhwqgfj(homeGameRoomsFragment.vrmdykex);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().vrmdykex.adhwqgfj(this, new vmkneqpo(new rmykpgbt<rcdeqgof, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.fragment.homeGame.HomeGameRoomsFragment$initData$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rcdeqgof rcdeqgofVar) {
                Collection collectionCmnpsoju;
                rcdeqgof rcdeqgofVar2 = rcdeqgofVar;
                HomeGameRoomsFragment homeGameRoomsFragment = this.rayksgxt;
                homeGameRoomsFragment.vrahqpbl().rayksgxt.ihpsofjb(true);
                if (homeGameRoomsFragment.vrmdykex == 0) {
                    homeGameRoomsFragment.ircdkpjt().vmnepjlt(rcdeqgofVar2 != null ? rcdeqgofVar2.cmnpsoju() : null);
                    if (((com.chad.library.adapter.base.vmkneqpo) homeGameRoomsFragment.ircdkpjt()).neqsfblt.isEmpty()) {
                        homeGameRoomsFragment.ircdkpjt().rweobxtu(homeGameRoomsFragment.vrahqpbl().ameqpsol, R.layout.view_empty);
                    }
                } else if (rcdeqgofVar2 != null && (collectionCmnpsoju = rcdeqgofVar2.cmnpsoju()) != null) {
                    homeGameRoomsFragment.ircdkpjt().ameqpsol(collectionCmnpsoju);
                }
                if (rcdeqgofVar2 != null ? cdhnwfbx.vmkneqpo(rcdeqgofVar2.vmkneqpo(), Boolean.TRUE) : false) {
                    homeGameRoomsFragment.ircdkpjt().rachnptu();
                } else {
                    homeGameRoomsFragment.ircdkpjt().ircmdwst(true);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.ALL);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().rayksgxt.idwesgbx = new ivramyku(this);
        ((com.chad.library.adapter.base.vmkneqpo) ircdkpjt()).irdyhqob = new ivramyku(this);
        ircdkpjt().iramdesf(new ivramyku(this), vrahqpbl().ameqpsol);
        rkepsjbu rkepsjbuVarVrahqpbl = vrahqpbl();
        rkepsjbuVarVrahqpbl.cmnpsoju.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.wanxing.module_main.ui.fragment.homeGame.adhwqgfj
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                HomeGameRoomsFragment this$0 = this.vmkneqpo;
                cdhnwfbx.adhwqgfj(this$0, "this$0");
                cdhnwfbx.adhwqgfj(radioGroup, "<anonymous parameter 0>");
                if (i == R.id.rb_game_type_all) {
                    this$0.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.ALL);
                    return;
                }
                if (i == R.id.rb_game_type_moneyopoly) {
                    this$0.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.Moneyopoly_SUD);
                    return;
                }
                if (i == R.id.rb_game_type_eighiball) {
                    this$0.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.EightBall_SUD);
                    return;
                }
                if (i == R.id.rb_game_type_ludo) {
                    this$0.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.LUDO_SUD);
                    return;
                }
                if (i == R.id.rb_game_type_carrom) {
                    this$0.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.CARROM_SUD);
                } else if (i == R.id.rb_game_type_monsters) {
                    this$0.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.MONSTERS_SUD);
                } else if (i == R.id.rb_game_type_jackaroo) {
                    this$0.irmysgfb().irdyhqob.ihpsofjb(HomeGameViewModel.HotGmeMicType.JACKAROO_SUD);
                }
            }
        });
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        rkepsjbu rkepsjbuVarVrahqpbl = vrahqpbl();
        rkepsjbuVarVrahqpbl.ameqpsol.setLayoutManager(new GridLayoutManager(requireActivity(), 2));
        vrahqpbl().ameqpsol.setAdapter(ircdkpjt());
    }
}