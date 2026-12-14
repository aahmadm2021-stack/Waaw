package com.voiceroom.ui.fragment.home;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.ivmyhnfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cmpsfbxt.vrmdykex;
import com.example.common.utils.EnterVoiceRoomUtils;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.voiceroom.base.BaseFragment;
import com.voiceroom.ui.adapter.MainVoiceFollowListAdapter;
import com.voiceroom.ui.viewmodel.MainVoiceFollowViewModel;
import irckwqgf.rmykpgbt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;
import mdhnqpfx.ikhwpfjl;
import rykwsojt.cmkhwflx;

public final class MainVoiceFollowListFragment extends BaseFragment<cmkhwflx> {
    public static final vmkneqpo rmykpgbt = new vmkneqpo(null);
    public int cmdkheqj;
    public final ViewModelLazy ikhwpfjl;
    public final MainVoiceFollowListAdapter irdyhqob;
    public Integer rmdnweqx;
    public ConstraintLayout vrmdykex;

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(rmykpgbt function) {
            cdhnwfbx.adhwqgfj(function, "function");
            this.vmkneqpo = (Lambda) function;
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }

        public static MainVoiceFollowListFragment vmkneqpo(int i) {
            MainVoiceFollowListFragment mainVoiceFollowListFragment = new MainVoiceFollowListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_type", i);
            mainVoiceFollowListFragment.setArguments(bundle);
            return mainVoiceFollowListFragment;
        }
    }

    public MainVoiceFollowListFragment() {
        final irckwqgf.vmkneqpo<Fragment> vmkneqpoVar = new irckwqgf.vmkneqpo<Fragment>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFollowListFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final Fragment invoke() {
                return this;
            }
        };
        this.ikhwpfjl = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(MainVoiceFollowViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFollowListFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                cmhnepox viewModelStore = ((ivmyhnfx) vmkneqpoVar.invoke()).getViewModelStore();
                cdhnwfbx.ivramyku(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, (irckwqgf.vmkneqpo) null);
        this.irdyhqob = new MainVoiceFollowListAdapter();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final icdyhqxu.vmkneqpo iadhwegf(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_fragment_main_voice_follow_list, (ViewGroup) null, false);
        int i = R.id.recyclerview;
        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.recyclerview, constraintLayoutInflate);
        if (recyclerViewIcdkqoxt != null) {
            i = R.id.srl_follow;
            SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srl_follow, constraintLayoutInflate);
            if (smartRefreshLayoutIcdkqoxt != null) {
                return new cmkhwflx(constraintLayoutInflate, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final MainVoiceFollowViewModel ircdkpjt() {
        return (MainVoiceFollowViewModel) this.ikhwpfjl.getValue();
    }

    public final void irmysgfb() {
        Integer num = this.rmdnweqx;
        if (num != null && num.intValue() == 1) {
            ircdkpjt().vrmdykex();
            return;
        }
        if (num != null && num.intValue() == 2) {
            ircdkpjt().ikhwpfjl(this.cmdkheqj);
        } else if (num != null && num.intValue() == 3) {
            ircdkpjt().adhwqgfj();
        }
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void mdkepoxu() {
        irmysgfb();
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void setLiveDataObserve(androidx.lifecycle.ircmdwst ircmdwstVar) {
        ircdkpjt().ivramyku.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<com.net.retrofit.bean.cmnpsoju, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFollowListFragment.setLiveDataObserve.1
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:81:0x013a  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(com.net.retrofit.bean.cmnpsoju cmnpsojuVar) throws NullPointerException {
                Collection collection;
                com.net.retrofit.bean.cmnpsoju cmnpsojuVar2 = cmnpsojuVar;
                final MainVoiceFollowListFragment mainVoiceFollowListFragment = MainVoiceFollowListFragment.this;
                mainVoiceFollowListFragment.vrahqpbl().ameqpsol.ihpsofjb(true);
                List listVmkneqpo = cmnpsojuVar2 != null ? cmnpsojuVar2.vmkneqpo() : null;
                int i = mainVoiceFollowListFragment.cmdkheqj;
                MainVoiceFollowListAdapter mainVoiceFollowListAdapter = mainVoiceFollowListFragment.irdyhqob;
                if (i == 0) {
                    mainVoiceFollowListAdapter.vmnepjlt(listVmkneqpo);
                } else {
                    Collection collection2 = (Collection) listVmkneqpo;
                    if (collection2 != null && !collection2.isEmpty()) {
                        mainVoiceFollowListAdapter.ameqpsol(collection2);
                    }
                }
                mainVoiceFollowListFragment.cmdkheqj = ((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).neqsfblt.size();
                Integer num = mainVoiceFollowListFragment.rmdnweqx;
                int i2 = 0;
                if (num != null && num.intValue() == 1) {
                    if (mainVoiceFollowListFragment.cmdkheqj == 0 && ((collection = (Collection) listVmkneqpo) == null || collection.isEmpty())) {
                        if (mainVoiceFollowListFragment.vrmdykex == null) {
                            ConstraintLayout constraintLayoutInflate = mainVoiceFollowListFragment.getLayoutInflater().inflate(R.layout.voiceroom_create_room_header, (ViewGroup) null, false);
                            int i3 = R.id.bg_create_room;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bg_create_room, constraintLayoutInflate) != null) {
                                i3 = R.id.iv_room_cover;
                                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_room_cover, constraintLayoutInflate);
                                if (imageViewIcdkqoxt != null) {
                                    i3 = R.id.tv_tips_name;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_tips_name, constraintLayoutInflate) != null) {
                                        ConstraintLayout constraintLayout = constraintLayoutInflate;
                                        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(imageViewIcdkqoxt, 500L, new rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFollowListFragment$createRoomHeaderView$1$1
                                            {
                                                super(1);
                                            }

                                            @Override // irckwqgf.rmykpgbt
                                            public final kotlin.cdhnwfbx invoke(View view) {
                                                View it = view;
                                                cdhnwfbx.adhwqgfj(it, "it");
                                                MainVoiceFollowListFragment.vmkneqpo vmkneqpoVar = MainVoiceFollowListFragment.rmykpgbt;
                                                mainVoiceFollowListFragment.ircdkpjt().ivramyku();
                                                return kotlin.cdhnwfbx.vmkneqpo;
                                            }
                                        });
                                        cdhnwfbx.ivramyku(constraintLayout, "inflate(layoutInflater)\n…      }\n            .root");
                                        mainVoiceFollowListFragment.vrmdykex = constraintLayout;
                                    }
                                }
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i3)));
                        }
                        mainVoiceFollowListAdapter.imynwpfb(mainVoiceFollowListFragment.vrmdykex);
                    } else {
                        ConstraintLayout constraintLayout2 = mainVoiceFollowListFragment.vrmdykex;
                        if (mainVoiceFollowListAdapter.ihpsofjb() != 0) {
                            ((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).rcmdsgjl.removeView(constraintLayout2);
                            if (((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).rcmdsgjl.getChildCount() == 0) {
                                if (mainVoiceFollowListAdapter.rmykpgbt() == 1 && !((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).rmkwqpsb) {
                                    i2 = -1;
                                }
                                if (i2 != -1) {
                                    mainVoiceFollowListAdapter.notifyItemRemoved(i2);
                                }
                            }
                        }
                    }
                    mainVoiceFollowListAdapter.rachnptu();
                } else if (num != null && num.intValue() == 3) {
                    if (((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).myweqsfj == null) {
                        mainVoiceFollowListAdapter.rweobxtu(mainVoiceFollowListFragment.vrahqpbl().cmnpsoju, R.layout.voiceroom_empty_no_list);
                    }
                } else if (num != null && num.intValue() == 2) {
                    if (((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).myweqsfj == null) {
                        mainVoiceFollowListAdapter.rweobxtu(mainVoiceFollowListFragment.vrahqpbl().cmnpsoju, R.layout.voiceroom_empty_no_list);
                    }
                    if (!(cmnpsojuVar2 != null ? cdhnwfbx.vmkneqpo(cmnpsojuVar2.cmnpsoju(), Boolean.FALSE) : false)) {
                        Collection collection3 = (Collection) (cmnpsojuVar2 != null ? cmnpsojuVar2.vmkneqpo() : null);
                        i2 = collection3 == null || collection3.isEmpty() ? 1 : 0;
                    }
                    if (i2 != 0) {
                        mainVoiceFollowListAdapter.ircmdwst(true);
                    } else {
                        mainVoiceFollowListAdapter.rachnptu();
                    }
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ircdkpjt().adhwqgfj.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<irahqgxt.adhwqgfj, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFollowListFragment.setLiveDataObserve.2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(irahqgxt.adhwqgfj adhwqgfjVar) {
                irahqgxt.adhwqgfj adhwqgfjVar2 = adhwqgfjVar;
                MainVoiceFollowListFragment mainVoiceFollowListFragment = MainVoiceFollowListFragment.this;
                List list = ((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListFragment.irdyhqob).neqsfblt;
                cdhnwfbx.ivramyku(list, "mAdapter.data");
                Iterator it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (cdhnwfbx.vmkneqpo(((com.net.retrofit.bean.cmnpsoju.vmkneqpo) it.next()).rayksgxt(), adhwqgfjVar2.vmkneqpo)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    MainVoiceFollowListAdapter mainVoiceFollowListAdapter = mainVoiceFollowListFragment.irdyhqob;
                    com.net.retrofit.bean.cmnpsoju.vmkneqpo vmkneqpoVar = (com.net.retrofit.bean.cmnpsoju.vmkneqpo) ((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).neqsfblt.get(i);
                    cdhnwfbx.vmkneqpo(adhwqgfjVar2.cmnpsoju, "FOLLOW");
                    vmkneqpoVar.getClass();
                    mainVoiceFollowListAdapter.notifyItemChanged(i);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MainVoiceFollowViewModel mainVoiceFollowViewModelIrcdkpjt = ircdkpjt();
        mainVoiceFollowViewModelIrcdkpjt.ikhwpfjl.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFollowListFragment.setLiveDataObserve.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                MainVoiceFollowListFragment.this.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        MainVoiceFollowViewModel mainVoiceFollowViewModelIrcdkpjt2 = ircdkpjt();
        mainVoiceFollowViewModelIrcdkpjt2.vrmdykex.adhwqgfj(ircmdwstVar, new cmnpsoju(new rmykpgbt<MainVoiceFollowViewModel.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.fragment.home.MainVoiceFollowListFragment.setLiveDataObserve.4
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(MainVoiceFollowViewModel.vmkneqpo vmkneqpoVar) {
                MainVoiceFollowViewModel.vmkneqpo it = vmkneqpoVar;
                cdhnwfbx.adhwqgfj(it, "it");
                if (it instanceof MainVoiceFollowViewModel.vmkneqpo.cmnpsoju) {
                    EnterVoiceRoomUtils.ivramyku(((MainVoiceFollowViewModel.vmkneqpo.cmnpsoju) it).vmkneqpo, (irckwqgf.vmkneqpo) null);
                } else if (it instanceof MainVoiceFollowViewModel.vmkneqpo.C٠٠٦٢vmkneqpo) {
                    vrmdykex.ihpsofjb("/module_voiceroom/activity/voiceroom_create");
                } else if (it instanceof MainVoiceFollowViewModel.vmkneqpo.ameqpsol) {
                    ikhwpfjl.cmnpsoju(((MainVoiceFollowViewModel.vmkneqpo.ameqpsol) it).vmkneqpo);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vcdkgjlt() {
        vrahqpbl().ameqpsol.idwesgbx = new com.voiceroom.ui.fragment.home.cmnpsoju(this);
        Integer num = this.rmdnweqx;
        MainVoiceFollowListAdapter mainVoiceFollowListAdapter = this.irdyhqob;
        if (num != null && num.intValue() == 2) {
            mainVoiceFollowListAdapter.iramdesf(new com.voiceroom.ui.fragment.home.cmnpsoju(this), vrahqpbl().cmnpsoju);
        }
        ((com.chad.library.adapter.base.vmkneqpo) mainVoiceFollowListAdapter).irdyhqob = new com.voiceroom.ui.fragment.home.cmnpsoju(this);
    }

    @Override // com.voiceroom.base.BaseFragment
    public final void vknwsglu() {
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("key_type")) : null;
        this.rmdnweqx = numValueOf;
        if (numValueOf == null) {
            return;
        }
        cmkhwflx cmkhwflxVarVrahqpbl = vrahqpbl();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2);
        RecyclerView recyclerView = cmkhwflxVarVrahqpbl.cmnpsoju;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(this.irdyhqob);
        recyclerView.addItemDecoration(new rdynqpgu.adhwqgfj());
    }
}