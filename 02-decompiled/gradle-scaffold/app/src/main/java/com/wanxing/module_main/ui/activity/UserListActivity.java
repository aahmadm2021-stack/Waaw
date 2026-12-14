package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvvm.BaseBindingActivity;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.ui.adapter.UserListAdapter;
import com.wanxing.module_main.ui.viewmodel.UserListViewModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rcmqpgjt.rhqgofbl;

public final class UserListActivity extends BaseBindingActivity<radynpso.vrdkhpbx> {
    public static final /* synthetic */ int rmdnweqx = 0;
    public int cmdkheqj;
    public final ViewModelLazy ikhwpfjl;
    public final kotlin.rayksgxt vrmdykex = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<UserListAdapter>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$mUserAdapter$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final UserListAdapter invoke() {
            int i = UserListActivity.rmdnweqx;
            return new UserListAdapter(((Number) this.rayksgxt.irdyhqob.getValue()).intValue());
        }
    });
    public final kotlin.rayksgxt irdyhqob = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<Integer>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$type$2
        {
            super(0);
        }

        @Override // irckwqgf.vmkneqpo
        public final Integer invoke() {
            return Integer.valueOf(this.rayksgxt.getIntent().getIntExtra("type", 0));
        }
    });

    public static final class ameqpsol extends RecyclerView.ItemDecoration {
        public ameqpsol() {
        }

        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(outRect, "outRect");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(view, "view");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(parent, "parent");
            kotlin.jvm.internal.cdhnwfbx.adhwqgfj(state, "state");
            if (parent.getChildAdapterPosition(view) != 0) {
                outRect.top = 0;
            } else {
                com.example.common.utils.irdyhqob.vmkneqpo.getClass();
                outRect.top = com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(UserListActivity.this, 8.0f);
            }
        }
    }

    public static final class cmnpsoju {
        public cmnpsoju() {
        }
    }

    public static final class rayksgxt implements androidx.lifecycle.neqsfblt, kotlin.jvm.internal.ihpsofjb {
        public final /* synthetic */ Lambda vmkneqpo;

        /* JADX WARN: Multi-variable type inference failed */
        public rayksgxt(irckwqgf.rmykpgbt rmykpgbtVar) {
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

    public static final class vmkneqpo {
        public vmkneqpo(kotlin.jvm.internal.rmykpgbt rmykpgbtVar) {
        }
    }

    static {
        new vmkneqpo(null);
    }

    public UserListActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.ikhwpfjl = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(UserListViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$special$$inlined$viewModels$default$3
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

    public final UserListAdapter iadhwegf() {
        return (UserListAdapter) this.vrmdykex.getValue();
    }

    public final void iamhqsgx() {
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(((radynpso.vrdkhpbx) adynwesg()).cmnpsoju.ameqpsol, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$initListener$1
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                this.rayksgxt.finish();
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        iadhwegf().idynwqps = new cmnpsoju();
        ((radynpso.vrdkhpbx) adynwesg()).rayksgxt.idwesgbx = new rweobxtu(this);
        iadhwegf().iramdesf(new rweobxtu(this), ((radynpso.vrdkhpbx) adynwesg()).ameqpsol);
        ((com.chad.library.adapter.base.vmkneqpo) iadhwegf()).irdyhqob = new rweobxtu(this);
    }

    public final void idywqpfx() {
        this.cmdkheqj = 0;
        mdkepoxu().rayksgxt(this.cmdkheqj, ((Number) this.irdyhqob.getValue()).intValue());
    }

    public final UserListViewModel mdkepoxu() {
        return (UserListViewModel) this.ikhwpfjl.getValue();
    }

    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        LinearLayout linearLayoutInflate = layoutInflater.inflate(R.layout.module_mine_activity_user_list, (ViewGroup) null, false);
        int i = R.id.includedUserListTitle;
        ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.includedUserListTitle, linearLayoutInflate);
        if (constraintLayoutIcdkqoxt != null) {
            ConstraintLayout constraintLayout = constraintLayoutIcdkqoxt;
            int i2 = R.id.iv_back;
            ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutIcdkqoxt);
            if (imageViewIcdkqoxt != null) {
                i2 = R.id.tv_title;
                TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_title, constraintLayoutIcdkqoxt);
                if (textViewIcdkqoxt != null) {
                    akeqsjxt.adhwqgfj adhwqgfjVar = new akeqsjxt.adhwqgfj(constraintLayout, imageViewIcdkqoxt, textViewIcdkqoxt, 0);
                    i = R.id.rvUserList;
                    RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvUserList, linearLayoutInflate);
                    if (recyclerViewIcdkqoxt != null) {
                        i = R.id.srlUserList;
                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srlUserList, linearLayoutInflate);
                        if (smartRefreshLayoutIcdkqoxt != null) {
                            return new radynpso.vrdkhpbx(linearLayoutInflate, adhwqgfjVar, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt);
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(constraintLayoutIcdkqoxt.getResources().getResourceName(i2)));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(linearLayoutInflate.getResources().getResourceName(i)));
    }

    public final void rkepsjbu() {
        vrahqpbl(true);
        ((radynpso.vrdkhpbx) adynwesg()).cmnpsoju.rayksgxt.setText(getIntent().getStringExtra("title"));
        ((radynpso.vrdkhpbx) adynwesg()).cmnpsoju.rayksgxt.setTextColor(com.example.common.utils.rayksgxt.vmkneqpo(R.color.color_333333, this));
        ((radynpso.vrdkhpbx) adynwesg()).cmnpsoju.ameqpsol.setImageResource(R.mipmap.icon_back_black);
        radynpso.vrdkhpbx vrdkhpbxVar = (radynpso.vrdkhpbx) adynwesg();
        vrdkhpbxVar.ameqpsol.setLayoutManager(new LinearLayoutManager(this));
        ((radynpso.vrdkhpbx) adynwesg()).ameqpsol.setAdapter(iadhwegf());
        radynpso.vrdkhpbx vrdkhpbxVar2 = (radynpso.vrdkhpbx) adynwesg();
        vrdkhpbxVar2.ameqpsol.addItemDecoration(new ameqpsol());
        mdkepoxu().adhwqgfj.adhwqgfj(this, new rayksgxt(new irckwqgf.rmykpgbt<rhqgofbl, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$initView$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x0058  */
            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(rhqgofbl rhqgofblVar) {
                boolean z;
                rhqgofbl rhqgofblVar2 = rhqgofblVar;
                List listCmnpsoju = rhqgofblVar2 != null ? rhqgofblVar2.cmnpsoju() : null;
                UserListActivity userListActivity = this.rayksgxt;
                if (userListActivity.cmdkheqj == 0) {
                    ((radynpso.vrdkhpbx) userListActivity.adynwesg()).rayksgxt.ihpsofjb(true);
                    userListActivity.iadhwegf().vmnepjlt(listCmnpsoju);
                } else {
                    Collection collection = (Collection) listCmnpsoju;
                    if (collection != null && !collection.isEmpty()) {
                        userListActivity.iadhwegf().ameqpsol(collection);
                    }
                }
                if (rhqgofblVar2 != null ? kotlin.jvm.internal.cdhnwfbx.vmkneqpo(rhqgofblVar2.vmkneqpo(), Boolean.TRUE) : false) {
                    Collection collection2 = (Collection) listCmnpsoju;
                    z = collection2 == null || collection2.isEmpty();
                }
                if (z) {
                    userListActivity.iadhwegf().ircmdwst(true);
                } else {
                    userListActivity.iadhwegf().rachnptu();
                }
                if (((com.chad.library.adapter.base.vmkneqpo) userListActivity.iadhwegf()).myweqsfj == null) {
                    userListActivity.iadhwegf().rweobxtu(((radynpso.vrdkhpbx) userListActivity.adynwesg()).ameqpsol, R.layout.view_empty);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        mdkepoxu().ivramyku.adhwqgfj(this, new rayksgxt(new irckwqgf.rmykpgbt<String, kotlin.cdhnwfbx>() { // from class: com.wanxing.module_main.ui.activity.UserListActivity$initView$3
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(String str) {
                String str2 = str;
                int i = UserListActivity.rmdnweqx;
                UserListActivity userListActivity = this.rayksgxt;
                List list = ((com.chad.library.adapter.base.vmkneqpo) userListActivity.iadhwegf()).neqsfblt;
                kotlin.jvm.internal.cdhnwfbx.ivramyku(list, "mUserAdapter.data");
                Iterator it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (((rhqgofbl.vmkneqpo) it.next()).rayksgxt() == str2) {
                        break;
                    }
                    i2++;
                }
                if (i2 >= 0) {
                    userListActivity.iadhwegf().notifyItemChanged(i2);
                }
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        }));
        androidx.lifecycle.irdyhqob.ameqpsol(this).rayksgxt(new UserListActivity$initView$4(this, null));
    }
}