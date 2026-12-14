package com.wanxing.module_main.ui.dialog;

import com.bufallobill.pikatburungributmerdu.R;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.common.utils.iramdesf;
import com.wanxing.module_main.present.AccountSecurityPresent;
import com.wanxing.module_main.ui.activity.AccountSecurityActivity;
import com.wanxing.module_main.ui.adapter.CountryListAdapter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.cdhnwfbx;
import org.json.JSONException;
import radynpso.rcmdsgjl;

public final class EditPhoneDialog extends com.example.common.basemvp.dialog.ivramyku<rcmdsgjl> {
    public static final /* synthetic */ int cmdkheqj = 0;
    public final kotlin.rayksgxt ikhwpfjl;
    public boolean irdyhqob;
    public AccountSecurityActivity.vmkneqpo vrmdykex;

    public static final class vmkneqpo {
        public vmkneqpo() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPhoneDialog(Context context) {
        super(context);
        cdhnwfbx.adhwqgfj(context, "context");
        this.ikhwpfjl = kotlin.ivramyku.vmkneqpo(new irckwqgf.vmkneqpo<CountryListAdapter>() { // from class: com.wanxing.module_main.ui.dialog.EditPhoneDialog$countryListAdapter$2
            @Override // irckwqgf.vmkneqpo
            public final CountryListAdapter invoke() {
                return new CountryListAdapter();
            }
        });
    }

    public final void dismiss() {
        super.dismiss();
        rayksgxt(false);
    }

    public final void ivramyku(rmwflxtu.cmnpsoju cmnpsojuVar) {
        if (cmnpsojuVar != null) {
            rcmdsgjl rcmdsgjlVar = (rcmdsgjl) ((com.example.common.basemvp.dialog.ivramyku) this).adhwqgfj;
            rcmdsgjlVar.vrmdykex.setText("+" + cmnpsojuVar.cmnpsoju);
            com.example.common.utils.rcmdsgjl.ikhwpfjl(rcmdsgjlVar.rayksgxt, Integer.valueOf(cmnpsojuVar.adhwqgfj), iramdesf.vmkneqpo((float) 24), iramdesf.vmkneqpo((float) 18), (Integer) null, Integer.valueOf(iramdesf.vmkneqpo((float) 3)), false, 4048);
            rayksgxt(false);
        }
    }

    public final void onCreate(Bundle bundle) throws JSONException, IOException {
        super.onCreate(bundle);
        ameqpsol();
        rayksgxt(false);
        Context context = ((com.example.common.basemvp.dialog.ivramyku) this).rayksgxt;
        rmwflxtu.cmnpsoju.cmnpsoju(context);
        kotlin.rayksgxt rayksgxtVar = this.ikhwpfjl;
        ((CountryListAdapter) rayksgxtVar.getValue()).vmnepjlt(new ArrayList(rmwflxtu.cmnpsoju.ikhwpfjl));
        ivramyku((rmwflxtu.cmnpsoju) ((CountryListAdapter) rayksgxtVar.getValue()).getItem(0));
        rcmdsgjl rcmdsgjlVar = (rcmdsgjl) ((com.example.common.basemvp.dialog.ivramyku) this).adhwqgfj;
        rcmdsgjlVar.ivramyku.setLayoutManager(new LinearLayoutManager(context));
        rcmdsgjlVar.ivramyku.setAdapter((CountryListAdapter) rayksgxtVar.getValue());
        ((CountryListAdapter) rayksgxtVar.getValue()).iramdesf = new vmkneqpo();
        final int i = 0;
        rcmdsgjlVar.cmdkheqj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.rmdnweqx
            public final /* synthetic */ EditPhoneDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                EditPhoneDialog this$0 = this.ivramyku;
                switch (i) {
                    case 0:
                        int i2 = EditPhoneDialog.cmdkheqj;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.rayksgxt(!this$0.irdyhqob);
                        break;
                    case 1:
                        int i3 = EditPhoneDialog.cmdkheqj;
                        rcmdsgjl rcmdsgjlVar2 = (rcmdsgjl) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj;
                        if (!TextUtils.isEmpty(rcmdsgjlVar2.cmnpsoju.getText().toString())) {
                            AccountSecurityActivity.vmkneqpo vmkneqpoVar = this$0.vrmdykex;
                            if (vmkneqpoVar != null) {
                                String value = rcmdsgjlVar2.vrmdykex.getText() + " " + rcmdsgjlVar2.cmnpsoju.getText();
                                vmkneqpoVar.getClass();
                                cdhnwfbx.adhwqgfj(value, "value");
                                ((AccountSecurityPresent) AccountSecurityActivity.this.rcdeqgof()).ikhwpfjl(value, null);
                            }
                            this$0.dismiss();
                            break;
                        }
                        break;
                    default:
                        int i4 = EditPhoneDialog.cmdkheqj;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dismiss();
                        break;
                }
            }
        });
        final int i2 = 1;
        rcmdsgjlVar.ikhwpfjl.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.rmdnweqx
            public final /* synthetic */ EditPhoneDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                EditPhoneDialog this$0 = this.ivramyku;
                switch (i2) {
                    case 0:
                        int i3 = EditPhoneDialog.cmdkheqj;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.rayksgxt(!this$0.irdyhqob);
                        break;
                    case 1:
                        int i4 = EditPhoneDialog.cmdkheqj;
                        rcmdsgjl rcmdsgjlVar2 = (rcmdsgjl) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj;
                        if (!TextUtils.isEmpty(rcmdsgjlVar2.cmnpsoju.getText().toString())) {
                            AccountSecurityActivity.vmkneqpo vmkneqpoVar = this$0.vrmdykex;
                            if (vmkneqpoVar != null) {
                                String value = rcmdsgjlVar2.vrmdykex.getText() + " " + rcmdsgjlVar2.cmnpsoju.getText();
                                vmkneqpoVar.getClass();
                                cdhnwfbx.adhwqgfj(value, "value");
                                ((AccountSecurityPresent) AccountSecurityActivity.this.rcdeqgof()).ikhwpfjl(value, null);
                            }
                            this$0.dismiss();
                            break;
                        }
                        break;
                    default:
                        int i5 = EditPhoneDialog.cmdkheqj;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dismiss();
                        break;
                }
            }
        });
        final int i3 = 2;
        rcmdsgjlVar.adhwqgfj.setOnClickListener(new View.OnClickListener(this) { // from class: com.wanxing.module_main.ui.dialog.rmdnweqx
            public final /* synthetic */ EditPhoneDialog ivramyku;

            {
                this.ivramyku = this;
            }

            public final void onClick(View view) {
                EditPhoneDialog this$0 = this.ivramyku;
                switch (i3) {
                    case 0:
                        int i4 = EditPhoneDialog.cmdkheqj;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.rayksgxt(!this$0.irdyhqob);
                        break;
                    case 1:
                        int i5 = EditPhoneDialog.cmdkheqj;
                        rcmdsgjl rcmdsgjlVar2 = (rcmdsgjl) ((com.example.common.basemvp.dialog.ivramyku) this$0).adhwqgfj;
                        if (!TextUtils.isEmpty(rcmdsgjlVar2.cmnpsoju.getText().toString())) {
                            AccountSecurityActivity.vmkneqpo vmkneqpoVar = this$0.vrmdykex;
                            if (vmkneqpoVar != null) {
                                String value = rcmdsgjlVar2.vrmdykex.getText() + " " + rcmdsgjlVar2.cmnpsoju.getText();
                                vmkneqpoVar.getClass();
                                cdhnwfbx.adhwqgfj(value, "value");
                                ((AccountSecurityPresent) AccountSecurityActivity.this.rcdeqgof()).ikhwpfjl(value, null);
                            }
                            this$0.dismiss();
                            break;
                        }
                        break;
                    default:
                        int i6 = EditPhoneDialog.cmdkheqj;
                        cdhnwfbx.adhwqgfj(this$0, "this$0");
                        this$0.dismiss();
                        break;
                }
            }
        });
    }

    public final void rayksgxt(boolean z) {
        this.irdyhqob = z;
        icdyhqxu.vmkneqpo vmkneqpoVar = ((com.example.common.basemvp.dialog.ivramyku) this).adhwqgfj;
        if (z) {
            ((rcmdsgjl) vmkneqpoVar).irdyhqob.setVisibility(0);
            ((rcmdsgjl) vmkneqpoVar).ivramyku.setVisibility(0);
            ((rcmdsgjl) vmkneqpoVar).ameqpsol.setImageResource(R.mipmap.ic_ff_a50_arrow_up);
        } else {
            ((rcmdsgjl) vmkneqpoVar).irdyhqob.setVisibility(8);
            ((rcmdsgjl) vmkneqpoVar).ivramyku.setVisibility(8);
            ((rcmdsgjl) vmkneqpoVar).ameqpsol.setImageResource(R.mipmap.ic_ff_a50_arrow_down);
        }
    }

    public final icdyhqxu.vmkneqpo vmkneqpo(LayoutInflater layoutInflater) throws NullPointerException {
        cdhnwfbx.ameqpsol(layoutInflater);
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.module_mine_dialog_edit_phone, (ViewGroup) null, false);
        int i = R.id.cl_dict_code;
        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.cl_dict_code, constraintLayoutInflate) != null) {
            i = R.id.et_phone;
            EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.et_phone, constraintLayoutInflate);
            if (editTextIcdkqoxt != null) {
                i = R.id.iv_arrow;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_arrow, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.iv_select_flag;
                    ImageView imageViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_select_flag, constraintLayoutInflate);
                    if (imageViewIcdkqoxt2 != null) {
                        i = R.id.rv_country;
                        RecyclerView recyclerViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.rv_country, constraintLayoutInflate);
                        if (recyclerViewIcdkqoxt != null) {
                            i = R.id.tv_cancel;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_cancel, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_confirm;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_confirm, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_enter_phone_tips;
                                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_enter_phone_tips, constraintLayoutInflate) != null) {
                                        i = R.id.tv_phone_tip;
                                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_phone_tip, constraintLayoutInflate) != null) {
                                            i = R.id.tv_select_dict_code;
                                            TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_select_dict_code, constraintLayoutInflate);
                                            if (textViewIcdkqoxt3 != null) {
                                                i = R.id.v_divider;
                                                View viewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_divider, constraintLayoutInflate);
                                                if (viewIcdkqoxt != null) {
                                                    i = R.id.v_select_change_helper;
                                                    View viewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_select_change_helper, constraintLayoutInflate);
                                                    if (viewIcdkqoxt2 != null) {
                                                        i = R.id.v_space_min_height;
                                                        View viewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.v_space_min_height, constraintLayoutInflate);
                                                        if (viewIcdkqoxt3 != null) {
                                                            return new rcmdsgjl(constraintLayoutInflate, editTextIcdkqoxt, imageViewIcdkqoxt, imageViewIcdkqoxt2, recyclerViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, viewIcdkqoxt, viewIcdkqoxt2, viewIcdkqoxt3);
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