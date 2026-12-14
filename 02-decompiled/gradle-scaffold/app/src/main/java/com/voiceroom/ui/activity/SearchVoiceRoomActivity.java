package com.voiceroom.ui.activity;

import com.bufallobill.pikatburungributmerdu.R;

import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.cmhnepox;
import androidx.lifecycle.icmykgfx;
import com.example.common.providers.IModuleMainShowRoomSelectRoomProvider;
import com.showroom.ui.fragment.home.SRSelectLiveFragment;
import com.voiceroom.base.BaseActivity;
import com.voiceroom.ui.fragment.home.SearchVoiceRoomListFragment;
import com.voiceroom.ui.fragment.home.SearchVoiceUserFragment;
import com.voiceroom.ui.viewmodel.SearchVoiceRoomViewModel;
import rykwsojt.imynpbxt;
/*
 * === ROLES & VIEW PERSPECTIVES (Professor) ===
 * View Mode: Audio/Voice Room (Mic Seat System)
 * Detected Roles: Audio / Voice Room (Mic Seats)
 * Domain Role Signals: voiceroom
 */

public final class SearchVoiceRoomActivity extends BaseActivity<imynpbxt> {
    public static final /* synthetic */ int ircmdwst = 0;
    public Fragment cdhnwfbx;
    public SearchVoiceUserFragment rachnptu;
    public final ViewModelLazy rmdnweqx;
    public IModuleMainShowRoomSelectRoomProvider vrdkhpbx;
    public SearchVoiceRoomListFragment vryhnwqf;
    public final int vrmdykex = 1;
    public final int irdyhqob = 2;
    public final int cmdkheqj = 3;
    public int rmykpgbt = 1;
    public String ihpsofjb = "";

    public SearchVoiceRoomActivity() {
        final irckwqgf.vmkneqpo vmkneqpoVar = null;
        this.rmdnweqx = new ViewModelLazy(kotlin.jvm.internal.ircmdwst.vmkneqpo(SearchVoiceRoomViewModel.class), new irckwqgf.vmkneqpo<cmhnepox>() { // from class: com.voiceroom.ui.activity.SearchVoiceRoomActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final cmhnepox invoke() {
                return this.getViewModelStore();
            }
        }, new irckwqgf.vmkneqpo<icmykgfx.cmnpsoju>() { // from class: com.voiceroom.ui.activity.SearchVoiceRoomActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // irckwqgf.vmkneqpo
            public final icmykgfx.cmnpsoju invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new irckwqgf.vmkneqpo<ivdyfjbu.vmkneqpo>() { // from class: com.voiceroom.ui.activity.SearchVoiceRoomActivity$special$$inlined$viewModels$default$3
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

    public final void dkqsgfxu(int i) {
        IModuleMainShowRoomSelectRoomProvider iModuleMainShowRoomSelectRoomProvider;
        this.rmykpgbt = i;
        if (i == this.vrmdykex) {
            adynwesg().ivramyku.setSelected(true);
            adynwesg().rayksgxt.setSelected(false);
            adynwesg().adhwqgfj.setSelected(false);
            Fragment fragment = this.cdhnwfbx;
            if (fragment != null && fragment.isAdded() && !fragment.isHidden()) {
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar = new androidx.fragment.app.vmkneqpo(supportFragmentManager);
                vmkneqpoVar.cdhnwfbx(fragment);
                vmkneqpoVar.rmykpgbt(true);
            }
            SearchVoiceUserFragment searchVoiceUserFragment = this.rachnptu;
            if (searchVoiceUserFragment != null && searchVoiceUserFragment.isAdded() && !searchVoiceUserFragment.isHidden()) {
                FragmentManager supportFragmentManager2 = getSupportFragmentManager();
                supportFragmentManager2.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar2 = new androidx.fragment.app.vmkneqpo(supportFragmentManager2);
                vmkneqpoVar2.cdhnwfbx(searchVoiceUserFragment);
                vmkneqpoVar2.rmykpgbt(true);
            }
            SearchVoiceRoomListFragment searchVoiceRoomListFragment = this.vryhnwqf;
            if (searchVoiceRoomListFragment == null) {
                SearchVoiceRoomListFragment searchVoiceRoomListFragment2 = new SearchVoiceRoomListFragment();
                this.vryhnwqf = searchVoiceRoomListFragment2;
                FragmentManager supportFragmentManager3 = getSupportFragmentManager();
                androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku = acdywgoj.rayksgxt.ivramyku(supportFragmentManager3, supportFragmentManager3);
                vmkneqpoVarIvramyku.adhwqgfj(R.id.fl_search_result, searchVoiceRoomListFragment2, "SearchVoiceRoomListFragment", 1);
                vmkneqpoVarIvramyku.rmykpgbt(true);
                return;
            }
            if (searchVoiceRoomListFragment.isAdded() && searchVoiceRoomListFragment.isHidden()) {
                FragmentManager supportFragmentManager4 = getSupportFragmentManager();
                supportFragmentManager4.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar3 = new androidx.fragment.app.vmkneqpo(supportFragmentManager4);
                vmkneqpoVar3.cmdkheqj(searchVoiceRoomListFragment);
                vmkneqpoVar3.rmykpgbt(true);
                return;
            }
            return;
        }
        if (i != this.irdyhqob) {
            adynwesg().ivramyku.setSelected(false);
            adynwesg().rayksgxt.setSelected(false);
            adynwesg().adhwqgfj.setSelected(true);
            SearchVoiceRoomListFragment searchVoiceRoomListFragment3 = this.vryhnwqf;
            if (searchVoiceRoomListFragment3 != null && searchVoiceRoomListFragment3.isAdded() && !searchVoiceRoomListFragment3.isHidden()) {
                FragmentManager supportFragmentManager5 = getSupportFragmentManager();
                supportFragmentManager5.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar4 = new androidx.fragment.app.vmkneqpo(supportFragmentManager5);
                vmkneqpoVar4.cdhnwfbx(searchVoiceRoomListFragment3);
                vmkneqpoVar4.rmykpgbt(true);
            }
            Fragment fragment2 = this.cdhnwfbx;
            if (fragment2 != null && fragment2.isAdded() && !fragment2.isHidden()) {
                FragmentManager supportFragmentManager6 = getSupportFragmentManager();
                supportFragmentManager6.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar5 = new androidx.fragment.app.vmkneqpo(supportFragmentManager6);
                vmkneqpoVar5.cdhnwfbx(fragment2);
                vmkneqpoVar5.rmykpgbt(true);
            }
            SearchVoiceUserFragment searchVoiceUserFragment2 = this.rachnptu;
            if (searchVoiceUserFragment2 == null) {
                SearchVoiceUserFragment searchVoiceUserFragment3 = new SearchVoiceUserFragment();
                this.rachnptu = searchVoiceUserFragment3;
                FragmentManager supportFragmentManager7 = getSupportFragmentManager();
                androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku2 = acdywgoj.rayksgxt.ivramyku(supportFragmentManager7, supportFragmentManager7);
                vmkneqpoVarIvramyku2.adhwqgfj(R.id.fl_search_result, searchVoiceUserFragment3, "SearchVoiceUserFragment", 1);
                vmkneqpoVarIvramyku2.rmykpgbt(true);
                return;
            }
            if (searchVoiceUserFragment2.isAdded() && searchVoiceUserFragment2.isHidden()) {
                FragmentManager supportFragmentManager8 = getSupportFragmentManager();
                supportFragmentManager8.getClass();
                androidx.fragment.app.vmkneqpo vmkneqpoVar6 = new androidx.fragment.app.vmkneqpo(supportFragmentManager8);
                vmkneqpoVar6.cmdkheqj(searchVoiceUserFragment2);
                vmkneqpoVar6.rmykpgbt(true);
                return;
            }
            return;
        }
        adynwesg().ivramyku.setSelected(false);
        adynwesg().rayksgxt.setSelected(true);
        adynwesg().adhwqgfj.setSelected(false);
        SearchVoiceRoomListFragment searchVoiceRoomListFragment4 = this.vryhnwqf;
        if (searchVoiceRoomListFragment4 != null && searchVoiceRoomListFragment4.isAdded() && !searchVoiceRoomListFragment4.isHidden()) {
            FragmentManager supportFragmentManager9 = getSupportFragmentManager();
            supportFragmentManager9.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar7 = new androidx.fragment.app.vmkneqpo(supportFragmentManager9);
            vmkneqpoVar7.cdhnwfbx(searchVoiceRoomListFragment4);
            vmkneqpoVar7.rmykpgbt(true);
        }
        SearchVoiceUserFragment searchVoiceUserFragment4 = this.rachnptu;
        if (searchVoiceUserFragment4 != null && searchVoiceUserFragment4.isAdded() && !searchVoiceUserFragment4.isHidden()) {
            FragmentManager supportFragmentManager10 = getSupportFragmentManager();
            supportFragmentManager10.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar8 = new androidx.fragment.app.vmkneqpo(supportFragmentManager10);
            vmkneqpoVar8.cdhnwfbx(searchVoiceUserFragment4);
            vmkneqpoVar8.rmykpgbt(true);
        }
        if (this.vrdkhpbx == null) {
            this.vrdkhpbx = (IModuleMainShowRoomSelectRoomProvider) com.voiceroom.ui.dialog.cmnpsoju.irdyhqob("/module_showroom/providers/select_room");
        }
        Fragment fragment3 = this.cdhnwfbx;
        if (fragment3 == null) {
            IModuleMainShowRoomSelectRoomProvider iModuleMainShowRoomSelectRoomProvider2 = this.vrdkhpbx;
            SRSelectLiveFragment sRSelectLiveFragmentVrmdykex = iModuleMainShowRoomSelectRoomProvider2 != null ? iModuleMainShowRoomSelectRoomProvider2.vrmdykex() : null;
            this.cdhnwfbx = sRSelectLiveFragmentVrmdykex;
            if (sRSelectLiveFragmentVrmdykex != null && !sRSelectLiveFragmentVrmdykex.isAdded()) {
                FragmentManager supportFragmentManager11 = getSupportFragmentManager();
                androidx.fragment.app.vmkneqpo vmkneqpoVarIvramyku3 = acdywgoj.rayksgxt.ivramyku(supportFragmentManager11, supportFragmentManager11);
                vmkneqpoVarIvramyku3.adhwqgfj(R.id.fl_search_result, sRSelectLiveFragmentVrmdykex, "/module_showroom/providers/select_room", 1);
                vmkneqpoVarIvramyku3.rmykpgbt(true);
            }
        } else if (fragment3.isAdded() && fragment3.isHidden()) {
            FragmentManager supportFragmentManager12 = getSupportFragmentManager();
            supportFragmentManager12.getClass();
            androidx.fragment.app.vmkneqpo vmkneqpoVar9 = new androidx.fragment.app.vmkneqpo(supportFragmentManager12);
            vmkneqpoVar9.cmdkheqj(fragment3);
            vmkneqpoVar9.rmykpgbt(true);
        }
        if (this.ihpsofjb.length() <= 0 || (iModuleMainShowRoomSelectRoomProvider = this.vrdkhpbx) == null) {
            return;
        }
        iModuleMainShowRoomSelectRoomProvider.cmnpsoju(this.ihpsofjb);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void idywqpfx() {
        dkqsgfxu(this.rmykpgbt);
    }

    @Override // com.voiceroom.base.BaseActivity
    public final icdyhqxu.vmkneqpo rcdeqgof(LayoutInflater layoutInflater) throws NullPointerException {
        ConstraintLayout constraintLayoutInflate = layoutInflater.inflate(R.layout.voiceroom_activity_search_room, (ViewGroup) null, false);
        int i = R.id.edt_search;
        EditText editTextIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.edt_search, constraintLayoutInflate);
        if (editTextIcdkqoxt != null) {
            i = R.id.fl_search_result;
            if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.fl_search_result, constraintLayoutInflate) != null) {
                i = R.id.iv_back;
                ImageView imageViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.iv_back, constraintLayoutInflate);
                if (imageViewIcdkqoxt != null) {
                    i = R.id.ll_tab;
                    if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.ll_tab, constraintLayoutInflate) != null) {
                        i = R.id.sbv_title_bar;
                        if (kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.sbv_title_bar, constraintLayoutInflate) != null) {
                            i = R.id.tv_filter_live;
                            TextView textViewIcdkqoxt = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_filter_live, constraintLayoutInflate);
                            if (textViewIcdkqoxt != null) {
                                i = R.id.tv_filter_room;
                                TextView textViewIcdkqoxt2 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_filter_room, constraintLayoutInflate);
                                if (textViewIcdkqoxt2 != null) {
                                    i = R.id.tv_filter_user;
                                    TextView textViewIcdkqoxt3 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_filter_user, constraintLayoutInflate);
                                    if (textViewIcdkqoxt3 != null) {
                                        i = R.id.tv_search;
                                        TextView textViewIcdkqoxt4 = kotlin.reflect.cdhnwfbx.icdkqoxt(R.id.tv_search, constraintLayoutInflate);
                                        if (textViewIcdkqoxt4 != null) {
                                            return new imynpbxt(constraintLayoutInflate, editTextIcdkqoxt, imageViewIcdkqoxt, textViewIcdkqoxt, textViewIcdkqoxt2, textViewIcdkqoxt3, textViewIcdkqoxt4);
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

    @Override // com.voiceroom.base.BaseActivity
    public final void rkepsjbu() {
        mdkepoxu(true);
        adynwesg().cmnpsoju.requestFocus();
    }

    @Override // com.voiceroom.base.BaseActivity
    public final void vrahqpbl() {
        imynpbxt imynpbxtVarAdynwesg = adynwesg();
        imynpbxtVarAdynwesg.ameqpsol.setOnClickListener(new ameqpsol(this, 2));
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ikhwpfjl, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.SearchVoiceRoomActivity$initListener$2
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SearchVoiceRoomActivity searchVoiceRoomActivity = this.rayksgxt;
                searchVoiceRoomActivity.ihpsofjb = searchVoiceRoomActivity.adynwesg().cmnpsoju.getText().toString();
                ViewModelLazy viewModelLazy = searchVoiceRoomActivity.rmdnweqx;
                ((SearchVoiceRoomViewModel) viewModelLazy.getValue()).ivramyku(searchVoiceRoomActivity.ihpsofjb);
                ((SearchVoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj(searchVoiceRoomActivity.ihpsofjb);
                IModuleMainShowRoomSelectRoomProvider iModuleMainShowRoomSelectRoomProvider = searchVoiceRoomActivity.vrdkhpbx;
                if (iModuleMainShowRoomSelectRoomProvider != null) {
                    iModuleMainShowRoomSelectRoomProvider.cmnpsoju(searchVoiceRoomActivity.ihpsofjb);
                }
                searchVoiceRoomActivity.dkqsgfxu(searchVoiceRoomActivity.rmykpgbt);
                com.voiceroom.utils.cmnpsoju.cmnpsoju(searchVoiceRoomActivity.adynwesg().cmnpsoju);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        imynpbxt imynpbxtVarAdynwesg2 = adynwesg();
        imynpbxtVarAdynwesg2.cmnpsoju.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.voiceroom.ui.activity.vryhnwqf
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                int i2 = SearchVoiceRoomActivity.ircmdwst;
                SearchVoiceRoomActivity this$0 = this.rayksgxt;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(this$0, "this$0");
                if (i != 3) {
                    return false;
                }
                this$0.ihpsofjb = this$0.adynwesg().cmnpsoju.getText().toString();
                ViewModelLazy viewModelLazy = this$0.rmdnweqx;
                ((SearchVoiceRoomViewModel) viewModelLazy.getValue()).ivramyku(this$0.ihpsofjb);
                ((SearchVoiceRoomViewModel) viewModelLazy.getValue()).adhwqgfj(this$0.ihpsofjb);
                IModuleMainShowRoomSelectRoomProvider iModuleMainShowRoomSelectRoomProvider = this$0.vrdkhpbx;
                if (iModuleMainShowRoomSelectRoomProvider != null) {
                    iModuleMainShowRoomSelectRoomProvider.cmnpsoju(this$0.ihpsofjb);
                }
                this$0.dkqsgfxu(this$0.rmykpgbt);
                return false;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().ivramyku, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.SearchVoiceRoomActivity$initListener$4
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SearchVoiceRoomActivity searchVoiceRoomActivity = this.rayksgxt;
                searchVoiceRoomActivity.dkqsgfxu(searchVoiceRoomActivity.vrmdykex);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().rayksgxt, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.SearchVoiceRoomActivity$initListener$5
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SearchVoiceRoomActivity searchVoiceRoomActivity = this.rayksgxt;
                searchVoiceRoomActivity.dkqsgfxu(searchVoiceRoomActivity.irdyhqob);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
        com.example.common.view.videoPhotoView.vmkneqpo.ameqpsol(adynwesg().adhwqgfj, 500L, new irckwqgf.rmykpgbt<View, kotlin.cdhnwfbx>() { // from class: com.voiceroom.ui.activity.SearchVoiceRoomActivity$initListener$6
            {
                super(1);
            }

            @Override // irckwqgf.rmykpgbt
            public final kotlin.cdhnwfbx invoke(View view) {
                View it = view;
                kotlin.jvm.internal.cdhnwfbx.adhwqgfj(it, "it");
                SearchVoiceRoomActivity searchVoiceRoomActivity = this.rayksgxt;
                searchVoiceRoomActivity.dkqsgfxu(searchVoiceRoomActivity.cmdkheqj);
                return kotlin.cdhnwfbx.vmkneqpo;
            }
        });
    }
}