package com.showroom.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.cmykqsjt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.lifecycle.neqsfblt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.dialog.BaseDialogFragment;
import com.showroom.bean.FuncType;
import com.showroom.bean.FuncV2Section;
import com.showroom.ui.adapter.SRFuncVAdapter;
import com.showroom.ui.viewmodel.SRFuncDialogViewModel;
import com.showroom.ui.viewmodel.ranking.SRRoomRankingViewModel;
import dykhpgtu.rmykpgbt;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.cdhnwfbx;
import kotlin.jvm.internal.ihpsofjb;
import kotlin.jvm.internal.ircmdwst;

public final class SRFuncDialog extends BaseDialogFragment<rmykpgbt> {
    public SRFuncVAdapter rayksgxt;
    public final ViewModelLazy ivramyku = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRFuncDialogViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRFuncDialog$special$$inlined$activityViewModels$default$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRFuncDialog$special$$inlined$activityViewModels$default$2
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });
    public final ViewModelLazy adhwqgfj = cmykqsjt.vmkneqpo(this, ircmdwst.vmkneqpo(SRRoomRankingViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.showroom.ui.dialog.SRFuncDialog$special$$inlined$activityViewModels$default$3
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final cmhnepox invoke() {
            return acdywgoj.rayksgxt.ikhwpfjl(this, "requireActivity()", "requireActivity().viewModelStore");
        }
    }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.showroom.ui.dialog.SRFuncDialog$special$$inlined$activityViewModels$default$4
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final icmykgfx.cmnpsoju invoke() {
            return acdywgoj.rayksgxt.adhwqgfj("requireActivity()", this);
        }
    });

    public static final class cmnpsoju implements neqsfblt, ihpsofjb {
        public final /* synthetic */ irckwqgf.rmykpgbt vmkneqpo;

        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public /* synthetic */ class vmkneqpo {
        public static final /* synthetic */ int[] vmkneqpo;

        static {
            int[] iArr = new int[FuncType.values().length];
            try {
                iArr[FuncType.INTERACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FuncType.ROOM_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FuncType.ROOM_MUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FuncType.SWITCH_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FuncType.LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FuncType.UNLOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FuncType.SOUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FuncType.GIFT_EFFECTS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FuncType.CAR_EFFECTS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[FuncType.GIFT_SENDING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[FuncType.RANKING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[FuncType.SIMPLE_MADE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            vmkneqpo = iArr;
        }
    }

    public final void bindData() {
        this.rayksgxt = new SRFuncVAdapter(EmptyList.rayksgxt);
        RecyclerView recyclerView = ((rmykpgbt) ((BaseDialogFragment) this).mBinding).ameqpsol;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        SRFuncVAdapter sRFuncVAdapter = this.rayksgxt;
        if (sRFuncVAdapter == null) {
            cdhnwfbx.vrdkhpbx("mAdapter");
            throw null;
        }
        recyclerView.setAdapter(sRFuncVAdapter);
        SRFuncVAdapter sRFuncVAdapter2 = this.rayksgxt;
        if (sRFuncVAdapter2 == null) {
            cdhnwfbx.vrdkhpbx("mAdapter");
            throw null;
        }
        ((com.chad.library.adapter.base.vmkneqpo) sRFuncVAdapter2).irdyhqob = new com.beauty.dialog.vmkneqpo(this, 27);
        vrahqpbl().ivramyku();
    }

    public final int getDialogStyle() {
        return R.style.style_full_screen_dialog;
    }

    public final int getGravity() {
        return 80;
    }

    public final icdyhqxu.vmkneqpo getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) throws NullPointerException {
        cdhnwfbx.adhwqgfj(layoutInflater, "layoutInflater");
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.dialog_sr_func, viewGroup, false);
        int i = R.id.bottomLine;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottomLine, constraintLayoutInflate) != null) {
            i = R.id.bv_func_v2;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bv_func_v2, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.rvFunc;
                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvFunc, constraintLayoutInflate);
                if (recyclerViewIcdkqoxt != null) {
                    return new rmykpgbt(constraintLayoutInflate, viewIcdkqoxt, recyclerViewIcdkqoxt);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutInflate.getResources().getResourceName(i)));
    }

    public final int getWindowManagerFlags(int i) {
        return i | (-2147483136);
    }

    public final void iadhwegf(FragmentManager fragmentManager) {
        super.show(fragmentManager, "SRFuncDialog");
    }

    public final void onViewCreated(View view, Bundle bundle) {
        cdhnwfbx.adhwqgfj(view, "view");
        super.onViewCreated(view, bundle);
        vrahqpbl().ivramyku.adhwqgfj(getViewLifecycleOwner(), new cmnpsoju(new irckwqgf.rmykpgbt<List<? extends FuncV2Section>, kotlin.cdhnwfbx>() { // from class: com.showroom.ui.dialog.SRFuncDialog.onViewCreated.1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(List<? extends FuncV2Section> list) {
                List<? extends FuncV2Section> list2 = list;
                if (list2 != null) {
                    SRFuncVAdapter sRFuncVAdapter = SRFuncDialog.this.rayksgxt;
                    if (sRFuncVAdapter == null) {
                        cdhnwfbx.vrdkhpbx("mAdapter");
                        throw null;
                    }
                    sRFuncVAdapter.vmnepjlt(list2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final Boolean useBottom() {
        return Boolean.TRUE;
    }

    public final SRFuncDialogViewModel vrahqpbl() {
        return (SRFuncDialogViewModel) this.ivramyku.getValue();
    }
}