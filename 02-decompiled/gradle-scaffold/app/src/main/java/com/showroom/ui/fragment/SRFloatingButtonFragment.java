package com.showroom.ui.fragment;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.keqpflxu;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ircmdwst;
import androidx.lifecycle.neqsfblt;
import com.example.common.utils.hnqsgjbt;
import com.example.common.utils.myweqsfj;
import com.example.common.widget.SVGAImageView2;
import com.example.common.widget.playresource.RoomPlayResourceView;
import com.example.module_net.response.GameResponse;
import com.showroom.mvvm.ShowRoomBaseFragment;
import com.showroom.ui.dialog.ikhwpfjl;
import com.showroom.ui.viewmodel.floating.SRFloatingButtonViewModel;
import com.showroom.widgets.GameIndicatorView;
import com.youth.banner.Banner;
import dykhpgtu.mdeqsofl;
import irckwqgf.rmykpgbt;
import java.io.Serializable;
import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.ivramyku;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.rayksgxt;

public final class SRFloatingButtonFragment extends ShowRoomBaseFragment<SRFloatingButtonViewModel, mdeqsofl> {
    public final rayksgxt vrmdykex = ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<ivywesgo.vmkneqpo>() { // from class: com.showroom.ui.fragment.SRFloatingButtonFragment$mGameAdapter$2
        @Override // irckwqgf.vmkneqpo
        public final ivywesgo.vmkneqpo invoke() {
            return new ivywesgo.vmkneqpo();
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
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public static void dyhsfjxt(View view) {
        if (view instanceof ImageView) {
            myweqsfj.cmnpsoju((ImageView) view);
        } else {
            if (!(view instanceof ViewGroup)) {
                return;
            }
            keqpflxu it = kotlin.reflect.cdhnwfbx.rmkwqpsb((ViewGroup) view).iterator();
            while (true) {
                keqpflxu keqpflxuVar = it;
                if (!keqpflxuVar.hasNext()) {
                    return;
                } else {
                    dyhsfjxt((View) keqpflxuVar.next());
                }
            }
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.fragment_sr_floating_button, (ViewGroup) null, false);
        int i = R.id.anim_act_rocket;
        RoomPlayResourceView roomPlayResourceViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.anim_act_rocket, constraintLayoutInflate);
        if (roomPlayResourceViewIcdkqoxt != null) {
            i = R.id.bvp_room_act_banner;
            Banner bannerIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvp_room_act_banner, constraintLayoutInflate);
            if (bannerIcdkqoxt != null) {
                i = R.id.bvp_voice_room_game_list;
                Banner bannerIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bvp_voice_room_game_list, constraintLayoutInflate);
                if (bannerIcdkqoxt2 != null) {
                    i = R.id.cl_lucky_bag;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_lucky_bag, constraintLayoutInflate) != null) {
                        i = R.id.cl_out_side_games;
                        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_out_side_games, constraintLayoutInflate);
                        if (constraintLayoutIcdkqoxt != null) {
                            i = R.id.cl_room_act_banner;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_room_act_banner, constraintLayoutInflate) != null) {
                                i = R.id.indicator_room_act_banner;
                                if (((GameIndicatorView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.indicator_room_act_banner, constraintLayoutInflate)) != null) {
                                    i = R.id.iv_act_rocket;
                                    ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_act_rocket, constraintLayoutInflate);
                                    if (imageViewIcdkqoxt != null) {
                                        i = R.id.iv_game_list;
                                        ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_game_list, constraintLayoutInflate);
                                        if (imageViewIcdkqoxt2 != null) {
                                            i = R.id.iv_voice_room_game_list;
                                            GameIndicatorView gameIndicatorView = (GameIndicatorView) kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_voice_room_game_list, constraintLayoutInflate);
                                            if (gameIndicatorView != null) {
                                                i = R.id.ll_room_act_rocket;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_room_act_rocket, constraintLayoutInflate) != null) {
                                                    i = R.id.progress_bar_act_rocket;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.progress_bar_act_rocket, constraintLayoutInflate) != null) {
                                                        i = R.id.scrollview;
                                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.scrollview, constraintLayoutInflate) != null) {
                                                            i = R.id.svga_lucky_bag_float;
                                                            SVGAImageView2 sVGAImageView2Icdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.svga_lucky_bag_float, constraintLayoutInflate);
                                                            if (sVGAImageView2Icdkqoxt != null) {
                                                                i = R.id.tv_lucky_bag_count;
                                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_count, constraintLayoutInflate) != null) {
                                                                    i = R.id.tv_lucky_bag_time_out;
                                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_lucky_bag_time_out, constraintLayoutInflate) != null) {
                                                                        return new mdeqsofl(constraintLayoutInflate, roomPlayResourceViewIcdkqoxt, bannerIcdkqoxt, bannerIcdkqoxt2, constraintLayoutIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, gameIndicatorView, sVGAImageView2Icdkqoxt);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    @Override // com.showroom.mvvm.ShowRoomBaseFragment
    public final Class<SRFloatingButtonViewModel> irmysgfb() {
        return SRFloatingButtonViewModel.class;
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        ircdkpjt().adhwqgfj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void onDestroyView() {
        dyhsfjxt(((mdeqsofl) vrahqpbl()).rayksgxt);
        dyhsfjxt(((mdeqsofl) vrahqpbl()).ameqpsol);
        ((mdeqsofl) vrahqpbl()).rayksgxt.stop();
        ((mdeqsofl) vrahqpbl()).ameqpsol.stop();
        ((mdeqsofl) vrahqpbl()).rayksgxt.setOnBannerListener(null);
        ((mdeqsofl) vrahqpbl()).ameqpsol.setOnBannerListener(null);
        ((ivywesgo.vmkneqpo) this.vrmdykex.getValue()).setDatas(EmptyList.rayksgxt);
        ((mdeqsofl) vrahqpbl()).rayksgxt.destroy();
        ((mdeqsofl) vrahqpbl()).ameqpsol.destroy();
        ((mdeqsofl) vrahqpbl()).cmnpsoju.vmkneqpo();
        myweqsfj.cmnpsoju(((mdeqsofl) vrahqpbl()).adhwqgfj);
        ((mdeqsofl) vrahqpbl()).irdyhqob.irdyhqob(true);
        ((mdeqsofl) vrahqpbl()).irdyhqob.setImageDrawable((Drawable) null);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.showroom.mvvm.ShowRoomBaseFragment, com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(ircmdwst ircmdwstVar) {
        ((mdeqsofl) vrahqpbl()).rayksgxt.addBannerLifecycleObserver(ircmdwstVar);
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new vmkneqpo(new rmykpgbt<GameResponse, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRFloatingButtonFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(GameResponse gameResponse) {
                GameResponse gameResponse2 = gameResponse;
                if (gameResponse2 != null) {
                    Collection collectionVmkneqpo = gameResponse2.vmkneqpo();
                    SRFloatingButtonFragment sRFloatingButtonFragment = SRFloatingButtonFragment.this;
                    if (collectionVmkneqpo == null || !(!collectionVmkneqpo.isEmpty())) {
                        ((mdeqsofl) sRFloatingButtonFragment.vrahqpbl()).ikhwpfjl.setVisibility(8);
                    } else {
                        ((mdeqsofl) sRFloatingButtonFragment.vrahqpbl()).ikhwpfjl.setVisibility(0);
                    }
                    Collection collectionCmnpsoju = gameResponse2.cmnpsoju();
                    if (collectionCmnpsoju == null || !(!collectionCmnpsoju.isEmpty())) {
                        ConstraintLayout constraintLayout = ((mdeqsofl) sRFloatingButtonFragment.vrahqpbl()).ivramyku;
                        cdhnwfbx.ivramyku(constraintLayout, "mBinding.clOutSideGames");
                        hnqsgjbt.adhwqgfj(constraintLayout, false);
                    } else {
                        ConstraintLayout constraintLayout2 = ((mdeqsofl) sRFloatingButtonFragment.vrahqpbl()).ivramyku;
                        cdhnwfbx.ivramyku(constraintLayout2, "mBinding.clOutSideGames");
                        hnqsgjbt.adhwqgfj(constraintLayout2, true);
                        ((mdeqsofl) sRFloatingButtonFragment.vrahqpbl()).rayksgxt.setDatas(gameResponse2.cmnpsoju());
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((mdeqsofl) vrahqpbl()).ikhwpfjl, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.fragment.SRFloatingButtonFragment$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                cdhnwfbx.adhwqgfj(it, "it");
                SRFloatingButtonFragment sRFloatingButtonFragment = this.rayksgxt;
                FragmentManager childFragmentManager = sRFloatingButtonFragment.getChildFragmentManager();
                cdhnwfbx.ivramyku(childFragmentManager, "childFragmentManager");
                String str = sRFloatingButtonFragment.ircdkpjt().irdyhqob;
                Serializable serializable = (Serializable) sRFloatingButtonFragment.ircdkpjt().adhwqgfj.rayksgxt();
                imdkhjlx.vmkneqpo.cmnpsoju().getClass();
                Object objNavigation = imdkhjlx.vmkneqpo.vmkneqpo("/module_voiceroom/dialog/game_list").withString("roomId", str).withSerializable("gameResponse", serializable).navigation();
                cdhnwfbx.rayksgxt(objNavigation, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((DialogFragment) objNavigation).show(childFragmentManager, "/module_voiceroom/dialog/game_list");
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        mdeqsofl mdeqsoflVar = (mdeqsofl) vrahqpbl();
        mdeqsoflVar.rayksgxt.setOnBannerListener(new ikhwpfjl(this, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() throws NullPointerException {
        ((mdeqsofl) vrahqpbl()).rayksgxt.setAdapter((ivywesgo.vmkneqpo) this.vrmdykex.getValue());
        mdeqsofl mdeqsoflVar = (mdeqsofl) vrahqpbl();
        mdeqsoflVar.rayksgxt.setIndicator(((mdeqsofl) vrahqpbl()).vrmdykex, false);
    }
}