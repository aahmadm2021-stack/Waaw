package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvvm.BaseBindingActivity;
import com.example.module_net.response.UserBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.ui.adapter.BlackListAdapter;
import com.wanxing.module_main.ui.viewmodel.BlackListViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.dnwesjlx;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Moderator / Ban / Blacklist Control
 * Detected Roles: Room Moderator / Banned / Blacklisted
 * Domain Role Signals: voiceroom
 */

public final class BlackListActivity extends BaseBindingActivity<radynpso.adhwqgfj> {
    public static final /* synthetic */ int irdyhqob = 0;
    public final ViewModelLazy ikhwpfjl;
    public final BlackListAdapter vrmdykex = new BlackListAdapter();

    public static final class cmnpsoju implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public cmnpsoju(irckwqgf.rmykpgbt rmykpgbtVar) {
            this.vmkneqpo = (Lambda) rmykpgbtVar;
        }

        public final /* synthetic */ void cmnpsoju(Object obj) {
            this.vmkneqpo.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof androidx.lifecycle.neqsfblt) || !(obj instanceof kotlin.jvm.internal.ihpsofjb)) {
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

    public static final class vmkneqpo extends RecyclerView.ItemDecoration {
        public vmkneqpo() {
        }

        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            int iVmkneqpo;
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(outRect, "outRect");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(parent, "parent");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(state, "state");
            if (parent.getChildAdapterPosition(view) == 0) {
                com.example.common.utils.irdyhqob.vmkneqpo.getClass();
                iVmkneqpo = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(BlackListActivity.this, 8.0f);
            } else {
                iVmkneqpo = 0;
            }
            outRect.top = iVmkneqpo;
        }
    }

    public BlackListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.ikhwpfjl = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(BlackListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.BlackListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.BlackListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.BlackListActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final ivdyfjbu.vmkneqpo invoke() {
                ivdyfjbu.vmkneqpo vmkneqpoVar2;
                irckwqgf.vmkneqpo vmkneqpoVar3 = vmkneqpoVar;
                return (vmkneqpoVar3 == null || (vmkneqpoVar2 = (ivdyfjbu.vmkneqpo) vmkneqpoVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : vmkneqpoVar2;
            }
        });
    }

    public final BlackListViewModel iadhwegf() {
        return (BlackListViewModel) this.ikhwpfjl.getValue();
    }

    public final void iamhqsgx() {
        ((radynpso.adhwqgfj) adynwesg()).cmnpsoju.ikhwpfjl.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 11));
        ((radynpso.adhwqgfj) adynwesg()).rayksgxt.idwesgbx = new com.wanxing.module_main.ui.activity.cmnpsoju(this);
        radynpso.adhwqgfj adhwqgfjVar = (radynpso.adhwqgfj) adynwesg();
        adhwqgfjVar.rayksgxt.rmkwqpsb(new com.wanxing.module_main.ui.activity.cmnpsoju(this));
        ((com.chad.library.adapter.base.vmkneqpo) this.vrmdykex).rmdnweqx = new com.wanxing.module_main.ui.activity.cmnpsoju(this);
        BlackListViewModel blackListViewModelIadhwegf = iadhwegf();
        blackListViewModelIadhwegf.ivramyku.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<Boolean, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.BlackListActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(Boolean bool) {
                this.rayksgxt.rmykpgbt(bool.booleanValue());
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        iadhwegf().adhwqgfj.adhwqgfj(this, new cmnpsoju(new irckwqgf.rmykpgbt<dnwesjlx<UserBean>, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.BlackListActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(dnwesjlx<UserBean> dnwesjlxVar) {
                ArrayList arrayList;
                List list;
                dnwesjlx<UserBean> dnwesjlxVar2 = dnwesjlxVar;
                BlackListActivity blackListActivity = this.rayksgxt;
                ((radynpso.adhwqgfj) blackListActivity.adynwesg()).rayksgxt.ihpsofjb(true);
                ((radynpso.adhwqgfj) blackListActivity.adynwesg()).rayksgxt.irdyhqob();
                if (dnwesjlxVar2 == null || (arrayList = dnwesjlxVar2.vmkneqpo) == null) {
                    arrayList = EmptyList.rayksgxt;
                }
                BlackListAdapter blackListAdapter = blackListActivity.vrmdykex;
                if (dnwesjlxVar2 == null || !dnwesjlxVar2.ameqpsol) {
                    blackListAdapter.ameqpsol((dnwesjlxVar2 == null || (list = dnwesjlxVar2.cmnpsoju) == null) ? EmptyList.rayksgxt : (Collection) list);
                } else {
                    blackListAdapter.vmnepjlt(arrayList);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
    }

    public final void idywqpfx() {
        iadhwegf().rayksgxt(0);
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.module_mine_activity_black_list, (ViewGroup) null, false);
        int i = R.id.includedBlackListTitle;
        View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includedBlackListTitle, linearLayoutInflate);
        if (viewIcdkqoxt != null) {
            akeqsjxt.ivramyku ivramykuVarVmkneqpo = akeqsjxt.ivramyku.vmkneqpo(viewIcdkqoxt);
            int i2 = R.id.rvUserList;
            RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvUserList, linearLayoutInflate);
            if (recyclerViewIcdkqoxt != null) {
                i2 = R.id.srlUserList;
                SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srlUserList, linearLayoutInflate);
                if (smartRefreshLayoutIcdkqoxt != null) {
                    return new radynpso.adhwqgfj(linearLayoutInflate, ivramykuVarVmkneqpo, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void rkepsjbu() {
        vrahqpbl(true);
        akeqsjxt.ivramyku ivramykuVar = ((radynpso.adhwqgfj) adynwesg()).cmnpsoju;
        TextView textView = ivramykuVar.ivramyku;
        String string = getResources().getString(R.string.text_black_list);
        kotlin.jvm.internal.cdhnwfbx.ivramyku(string, "resources.getString(com.…R.string.text_black_list)");
        textView.setText(kotlin.text.rachnptu.cdhnwfbx(string, "\n", ""));
        textView.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        ivramykuVar.ameqpsol.setImageResource(R.mipmap.icon_back_black);
        ivramykuVar.adhwqgfj.setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_white, this));
        ivramykuVar.vrmdykex.setBackgroundColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_white, this));
        RecyclerView recyclerView = ((radynpso.adhwqgfj) adynwesg()).ameqpsol;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        BlackListAdapter blackListAdapter = this.vrmdykex;
        recyclerView.setAdapter(blackListAdapter);
        recyclerView.addItemDecoration(new vmkneqpo());
        blackListAdapter.rweobxtu(((radynpso.adhwqgfj) adynwesg()).ameqpsol, R.layout.view_empty);
    }
}