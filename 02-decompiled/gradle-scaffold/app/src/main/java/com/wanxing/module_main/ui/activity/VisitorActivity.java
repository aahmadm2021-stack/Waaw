package com.wanxing.module_main.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.basemvp.activity.BaseUIActivity;
import com.example.module_net.response.CarInfoResponse;
import com.example.module_net.response.UserBean;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.wanxing.module_main.present.VisitorPresent;
import com.wanxing.module_main.ui.adapter.VisitorUserListAdapter;
import iamdkhob.mdeqsofl;
import java.util.Collection;
import java.util.List;

public final class VisitorActivity extends BaseUIActivity<VisitorPresent, radynpso.vryhnwqf> implements irmdqstu.rcmdsgjl {
    public static final /* synthetic */ int vryhnwqf = 0;
    public int ihpsofjb;
    public final VisitorUserListAdapter vrdkhpbx = new VisitorUserListAdapter();

    public final ivrchsgj.vmkneqpo adynwesg() {
        return new VisitorPresent(this);
    }

    @Override // irmdqstu.rcmdsgjl
    public final void cykqpgfx(CarInfoResponse carInfoResponse) {
        Integer numIhpsofjb;
        int iIntValue = (carInfoResponse == null || (numIhpsofjb = carInfoResponse.ihpsofjb()) == null) ? 0 : numIhpsofjb.intValue();
        VisitorUserListAdapter visitorUserListAdapter = this.vrdkhpbx;
        if (iIntValue > 0) {
            ((radynpso.vryhnwqf) mdkepoxu()).ameqpsol.setVisibility(8);
            visitorUserListAdapter.notifyDataSetChanged();
        } else {
            ((radynpso.vryhnwqf) mdkepoxu()).ameqpsol.setVisibility(0);
            visitorUserListAdapter.notifyDataSetChanged();
        }
    }

    @Override // irmdqstu.rcmdsgjl
    public final void ircmdwst(mdeqsofl mdeqsoflVar) {
        List listCmnpsoju = mdeqsoflVar != null ? mdeqsoflVar.cmnpsoju() : null;
        ((radynpso.vryhnwqf) mdkepoxu()).adhwqgfj.ihpsofjb(true);
        int i = this.ihpsofjb;
        VisitorUserListAdapter visitorUserListAdapter = this.vrdkhpbx;
        if (i == 0) {
            if (listCmnpsoju != null) {
                visitorUserListAdapter.vmnepjlt(listCmnpsoju);
            }
            if ((listCmnpsoju == null || !listCmnpsoju.isEmpty()) && listCmnpsoju != null) {
                ((radynpso.vryhnwqf) mdkepoxu()).ivramyku.setBackgroundResource(R.drawable.bg_white_r8);
            } else {
                ((radynpso.vryhnwqf) mdkepoxu()).ivramyku.setBackgroundColor(getResources().getColor(R.color.color_f2f2f2));
                visitorUserListAdapter.rweobxtu(((radynpso.vryhnwqf) mdkepoxu()).ivramyku, R.layout.view_empty);
            }
        } else if (listCmnpsoju != null) {
            visitorUserListAdapter.ameqpsol((Collection) listCmnpsoju);
        }
        if (mdeqsoflVar == null || !mdeqsoflVar.vmkneqpo()) {
            visitorUserListAdapter.ircmdwst(true);
        } else {
            visitorUserListAdapter.rachnptu();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onResume() {
        super/*com.trello.rxlifecycle3.components.support.RxAppCompatActivity*/.onResume();
        if (((radynpso.vryhnwqf) mdkepoxu()).ameqpsol.getVisibility() == 0) {
            ((VisitorPresent) rcdeqgof()).ameqpsol();
        }
    }

    public final void rkepsjbu() {
        Integer numIhpsofjb;
        vrahqpbl(true);
        ((radynpso.vryhnwqf) mdkepoxu()).ikhwpfjl.setText(getResources().getString(R.string.text_Visitor));
        ((radynpso.vryhnwqf) mdkepoxu()).rayksgxt.setOnClickListener(new com.voiceroom.ui.dialog.voiceroomPreview.cmnpsoju(this, 20));
        UserBean.rayksgxt.getClass();
        CarInfoResponse carInfoResponseCmnpsoju = UserBean.vmkneqpo.cmnpsoju();
        if (((carInfoResponseCmnpsoju == null || (numIhpsofjb = carInfoResponseCmnpsoju.ihpsofjb()) == null) ? 0 : numIhpsofjb.intValue()) > 0) {
            ((radynpso.vryhnwqf) mdkepoxu()).ameqpsol.setVisibility(8);
        } else {
            ((radynpso.vryhnwqf) mdkepoxu()).ameqpsol.setVisibility(0);
        }
        ((radynpso.vryhnwqf) mdkepoxu()).cmnpsoju.setOnClickListener(new com.showroom.ui.fragment.vmkneqpo(11));
        ((radynpso.vryhnwqf) mdkepoxu()).ivramyku.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = ((radynpso.vryhnwqf) mdkepoxu()).ivramyku;
        VisitorUserListAdapter visitorUserListAdapter = this.vrdkhpbx;
        recyclerView.setAdapter(visitorUserListAdapter);
        radynpso.vryhnwqf vryhnwqfVar = (radynpso.vryhnwqf) mdkepoxu();
        int color = Color.parseColor("#FFFFFF");
        com.example.common.utils.irdyhqob.vmkneqpo.getClass();
        vryhnwqfVar.ivramyku.addItemDecoration(new irayqsjb.vmkneqpo(color, com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 8.0f), com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 1.0f), Color.parseColor("#E5E5E5"), com.example.common.utils.irdyhqob.vmkneqpo.vmkneqpo(this, 12.0f), false, 32, (kotlin.jvm.internal.rmykpgbt) null));
        ((radynpso.vryhnwqf) mdkepoxu()).adhwqgfj.idwesgbx = new neqsfblt(this);
        visitorUserListAdapter.iramdesf(new neqsfblt(this), ((radynpso.vryhnwqf) mdkepoxu()).ivramyku);
        ((com.chad.library.adapter.base.vmkneqpo) visitorUserListAdapter).irdyhqob = new neqsfblt(this);
        ((VisitorPresent) rcdeqgof()).rayksgxt(this.ihpsofjb);
    }

    public final icdyhqxu.vmkneqpo vcdkgjlt() throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = getLayoutInflater().inflate(R.layout.module_mine_activity_visitor, (ViewGroup) null, false);
        int i = R.id.bottom_line;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.bottom_line, constraintLayoutInflate) != null) {
            i = R.id.btnConfirm;
            View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.btnConfirm, constraintLayoutInflate);
            if (viewIcdkqoxt != null) {
                i = R.id.clSbLookWorn;
                ConstraintLayout constraintLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clSbLookWorn, constraintLayoutInflate);
                if (constraintLayoutIcdkqoxt != null) {
                    i = R.id.clTitle;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.clTitle, constraintLayoutInflate) != null) {
                        i = R.id.flTitleBack;
                        FrameLayout frameLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.flTitleBack, constraintLayoutInflate);
                        if (frameLayoutIcdkqoxt != null) {
                            i = R.id.imgTitleBack;
                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.imgTitleBack, constraintLayoutInflate) != null) {
                                i = R.id.rvVisitorList;
                                RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rvVisitorList, constraintLayoutInflate);
                                if (recyclerViewIcdkqoxt != null) {
                                    i = R.id.sbv_title_bar;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate) != null) {
                                        i = R.id.srlVisitor;
                                        SmartRefreshLayout smartRefreshLayoutIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.srlVisitor, constraintLayoutInflate);
                                        if (smartRefreshLayoutIcdkqoxt != null) {
                                            i = R.id.tvBuyTip1;
                                            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBuyTip1, constraintLayoutInflate) != null) {
                                                i = R.id.tvBuyTip2;
                                                if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvBuyTip2, constraintLayoutInflate) != null) {
                                                    i = R.id.tvSave;
                                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvSave, constraintLayoutInflate) != null) {
                                                        i = R.id.tvTitle;
                                                        TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tvTitle, constraintLayoutInflate);
                                                        if (textViewIcdkqoxt != null) {
                                                            return new radynpso.vryhnwqf(constraintLayoutInflate, viewIcdkqoxt, constraintLayoutIcdkqoxt, frameLayoutIcdkqoxt, recyclerViewIcdkqoxt, smartRefreshLayoutIcdkqoxt, textViewIcdkqoxt);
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
}