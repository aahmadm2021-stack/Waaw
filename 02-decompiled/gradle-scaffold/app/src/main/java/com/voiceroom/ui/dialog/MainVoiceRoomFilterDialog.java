package com.voiceroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.lifecycle.rweobxtu;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.voiceroom.ui.adapter.RoomCountryAdapter;
import com.voiceroom.ui.adapter.RoomRegionAdapter;
import com.voiceroom.ui.viewmodel.MainVoiceRecommendViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.dsofjblt;
import rykwsojt.irdhweju;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class MainVoiceRoomFilterDialog extends BaseDialogFragment<irdhweju> {
    public final ViewModelLazy rayksgxt = cmykqsjt.vmkneqpo(this, kotlin.jvm.internal.ircmdwst.vmkneqpo(MainVoiceRecommendViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.dialog.MainVoiceRoomFilterDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.dialog.MainVoiceRoomFilterDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final RoomRegionAdapter ivramyku = new RoomRegionAdapter();
    public final RoomCountryAdapter adhwqgfj = new RoomCountryAdapter();
    public final int ikhwpfjl = 3;

    public static final class vmkneqpo implements neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public vmkneqpo(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
                return false;
            }
            return this.vmkneqpo.equals(((kotlin.jvm.internal.ihpsofjb) obj).vmkneqpo());
        }

        public final int hashCode() {
            return this.vmkneqpo.hashCode();
        }

        @Override // kotlin.jvm.internal.ihpsofjb
        public final kotlin.cmnpsoju<?> vmkneqpo() {
            return this.vmkneqpo;
        }
    }

    public final void bindData() {
        RecyclerView recyclerView = ((irdhweju) ((BaseDialogFragment) this).mBinding).cmnpsoju;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        RoomRegionAdapter roomRegionAdapter = this.ivramyku;
        recyclerView.setAdapter(roomRegionAdapter);
        RecyclerView recyclerView2 = ((irdhweju) ((BaseDialogFragment) this).mBinding).ameqpsol;
        Context context = recyclerView2.getContext();
        int i = this.ikhwpfjl;
        recyclerView2.setLayoutManager(new GridLayoutManager(context, i));
        RoomCountryAdapter roomCountryAdapter = this.adhwqgfj;
        recyclerView2.setAdapter(roomCountryAdapter);
        roomCountryAdapter.rweobxtu(((irdhweju) ((BaseDialogFragment) this).mBinding).ameqpsol, R.layout.voiceroom_base_empty_view);
        recyclerView2.addItemDecoration(new com.example.common.utils.ircmdwst(i, com.example.common.utils.ikhwpfjl.vmkneqpo(12.0f), false));
        roomRegionAdapter.iramdesf = new irckwqgf.rmykpgbt<dsofjblt, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.MainVoiceRoomFilterDialog.bindData.3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dsofjblt dsofjbltVar) {
                dsofjblt dsofjbltVar2 = dsofjbltVar;
                MainVoiceRecommendViewModel mainVoiceRecommendViewModel = (MainVoiceRecommendViewModel) MainVoiceRoomFilterDialog.this.rayksgxt.getValue();
                rweobxtu<List<dsofjblt>> rweobxtuVar = mainVoiceRecommendViewModel.vrdkhpbx;
                Collection collection = (List) rweobxtuVar.rayksgxt();
                ArrayList<dsofjblt> arrayListIvmyhnfx = collection != null ? kotlin.collections.neqsfblt.ivmyhnfx(collection) : null;
                Object objVmkneqpo = EmptyList.rayksgxt;
                if (arrayListIvmyhnfx != null) {
                    for (dsofjblt dsofjbltVar3 : arrayListIvmyhnfx) {
                        dsofjbltVar3.ivramyku(Boolean.valueOf(kotlin.jvm.internal.cdhnwfbx.vmkneqpo(dsofjbltVar2 != null ? dsofjbltVar2.cmnpsoju() : null, dsofjbltVar3.cmnpsoju())));
                        if (kotlin.jvm.internal.cdhnwfbx.vmkneqpo(dsofjbltVar3.rayksgxt(), Boolean.TRUE)) {
                            objVmkneqpo = dsofjbltVar3.vmkneqpo();
                        }
                    }
                }
                rweobxtuVar.ihpsofjb(arrayListIvmyhnfx);
                rweobxtu<List<dsofjblt.vmkneqpo>> rweobxtuVar2 = mainVoiceRecommendViewModel.vryhnwqf;
                if (objVmkneqpo == null) {
                    objVmkneqpo = EmptyList.rayksgxt;
                }
                rweobxtuVar2.ihpsofjb(objVmkneqpo);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        roomCountryAdapter.iramdesf = new irckwqgf.rmykpgbt<dsofjblt.vmkneqpo, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.MainVoiceRoomFilterDialog.bindData.4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dsofjblt.vmkneqpo vmkneqpoVar) {
                dsofjblt.vmkneqpo vmkneqpoVar2 = vmkneqpoVar;
                MainVoiceRoomFilterDialog mainVoiceRoomFilterDialog = MainVoiceRoomFilterDialog.this;
                MainVoiceRecommendViewModel mainVoiceRecommendViewModel = (MainVoiceRecommendViewModel) mainVoiceRoomFilterDialog.rayksgxt.getValue();
                String strVmkneqpo = vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo() : null;
                String strVmkneqpo2 = vmkneqpoVar2 != null ? vmkneqpoVar2.vmkneqpo() : null;
                Boolean bool = Boolean.TRUE;
                mainVoiceRecommendViewModel.vrdkhpbx(new com.voiceroom.bean.vrdkhpbx(strVmkneqpo, strVmkneqpo2, bool, bool, Boolean.FALSE));
                mainVoiceRoomFilterDialog.dismissAllowingStateLoss();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        };
        ViewModelLazy viewModelLazy = this.rayksgxt;
        ((MainVoiceRecommendViewModel) viewModelLazy.getValue()).vrdkhpbx.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends dsofjblt>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.MainVoiceRoomFilterDialog.bindData.5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends dsofjblt> list) {
                List<? extends dsofjblt> list2 = list;
                if (list2 != null) {
                    MainVoiceRoomFilterDialog.this.ivramyku.vmnepjlt(list2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        ((MainVoiceRecommendViewModel) viewModelLazy.getValue()).vryhnwqf.adhwqgfj(this, new vmkneqpo(new irckwqgf.rmykpgbt<List<? extends dsofjblt.vmkneqpo>, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.dialog.MainVoiceRoomFilterDialog.bindData.6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends dsofjblt.vmkneqpo> list) {
                List<? extends dsofjblt.vmkneqpo> list2 = list;
                if (list2 != null) {
                    MainVoiceRoomFilterDialog.this.adhwqgfj.vmnepjlt(list2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final float getDimAmount() {
        return 0.4f;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        kotlin.jvm.internal.cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_dialog_room_filter, viewGroup, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.rv_area;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_area, constraintLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i = R.id.rv_country;
                RecyclerView recyclerViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_country, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt2 != null) {
                    i = R.id.tv_title;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutInflate) != null) {
                        return new irdhweju(constraintLayoutInflate, recyclerViewIcdkqoxt, recyclerViewIcdkqoxt2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }
}