# شجرة الشاشات المرئية المدمجة (`Unified Visual Screen Trees`) — com.bufallobill.pikatburungributmerdu

> تم فك تداخل ملفات `<include>`، وربط قوائم `RecyclerView` بعناصرها (`item_*.xml`)، وترجمة مراجع `@color/*` و`@string/*` وخلفيات `shape` (`dp` + التدرجات) في شجرة واحدة لكل شاشة أساسية لتسريع بنائها في Jetpack Compose بنسبة تطابق 1:1.

- **عدد الشاشات المدمجة**: 1
- **قاموس الألوان المحلولة**: 966 | **الخلفيات/الأشكال المحلولة**: 35

---

### `activity_voice_room_set_background` (`res/layout/activity_voice_room_set_background.xml`)
```text
+- ConstraintLayout(id=main, MPxMP, bg=theme_bg_voiceroom)
  +- ImageView(id=iv_back, WCx@dimen/sw_44dp, src=icon_white_back, topToTop=parent, startToStart=parent)
  +- TextView(id=tv_title, WCxWC, txt="Customize background", topToTop=iv_back, botToBot=iv_back)
  +- ScrollView(MPx0dp, botToBot=parent)
    +- ConstraintLayout(MPxWC)
      +- FrameLayout(id=fl_image_container, @dimen/sw_303dpx@dimen/sw_365dp, bg=bg_agency_online_user, topToTop=parent, startToStart=parent)
        +- LinearLayout(id=ll_select_image_placeholder, MPxWC, vertical, bg=transparent)
          +- ImageView(id=iv_select_image_placeholder, @dimen/sw_40dpx@dimen/sw_40dp, src=icon_background_pictures)
          +- TextView(WCxWC, txt="Click To Select An Image")
        +- ImageView(id=iv_selected_image, @dimen/sw_303dpx@dimen/sw_365dp)
        +- View(id=on_click, MPxMP)
      +- TextView(id=tv_change_image, @dimen/sw_295dpx@dimen/sw_52dp, bg=bg_white_r14_a5, txt="Change image", startToStart=parent, endToEnd=parent)
      +- TextView(id=btn_upload, @dimen/sw_295dpx@dimen/sw_56dp, bg=theme_dark_select_button, txt="Upload", startToStart=parent, endToEnd=parent)
      +- TextView(id=tv_under_review, @dimen/sw_295dpx@dimen/sw_56dp, bg=theme_dark_select_button, txt="Under Review", startToStart=parent, endToEnd=parent)
      +- Barrier(id=barrier_upload_section, WCxWC)
      +- TextView(id=tv_customize_rules, WCxWC, txt="1000000 coins / 30 Days", startToStart=btn_upload, endToEnd=btn_upload)
      +- TextView(id=tv_how_to_customize_title, WCxWC, txt="· How to customize a backgro", startToStart=btn_upload, endToEnd=btn_upload)
      +- ConstraintLayout(id=cl_step_1, @dimen/sw_339dpx@dimen/sw_79dp, bg=bg_voice_background, startToStart=parent, endToEnd=parent)
        +- ImageView(id=iv_step_1_icon, @dimen/sw_46dpx@dimen/sw_46dp, src=bg_voice_background_selectimage, topToTop=parent, startToStart=parent)
        +- TextView(id=tv_step_1_title, WCx@dimen/sw_18dp, txt="Select image", topToTop=parent)
        +- TextView(id=tv_step_1_desc, @dimen/sw_260dpx@dimen/sw_28dp, txt="Please select the background", botToBot=parent, startToStart=tv_step_1_title)
      +- ConstraintLayout(id=cl_step_2, @dimen/sw_339dpx@dimen/sw_79dp, bg=bg_voice_background, startToStart=parent, endToEnd=parent)
        +- ImageView(id=iv_step_2_icon, @dimen/sw_46dpx@dimen/sw_46dp, src=bg_voice_backgord_upload, topToTop=parent, startToStart=parent)
        +- TextView(id=tv_step_2_title, WCx@dimen/sw_18dp, txt="Upload image", topToTop=iv_step_2_icon)
        +- TextView(id=tv_step_2_desc, @dimen/sw_260dpx@dimen/sw_28dp, txt="After selecting, you can upl", botToBot=parent, startToStart=tv_step_2_title)
      +- ConstraintLayout(id=cl_step_3, @dimen/sw_339dpx@dimen/sw_93dp, bg=bg_voice_background, startToStart=parent, endToEnd=parent)
        +- ImageView(id=iv_step_3_icon, @dimen/sw_46dpx@dimen/sw_46dp, src=bg_voice_background_moderated, topToTop=parent, startToStart=parent)
        +- TextView(id=tv_step_3_title, WCx@dimen/sw_18dp, txt="Moderated", topToTop=iv_step_3_icon)
        +- TextView(id=tv_step_3_desc, @dimen/sw_260dpx@dimen/sw_42dp, txt="After successfully uploading", botToBot=parent, startToStart=tv_step_3_title)
      +- ConstraintLayout(id=cl_step_4, @dimen/sw_339dpx@dimen/sw_93dp, bg=bg_voice_background, startToStart=parent, endToEnd=parent)
        +- ImageView(id=iv_step_4_icon, @dimen/sw_46dpx@dimen/sw_46dp, src=bg_voice_background_auditresults, topToTop=parent, startToStart=parent)
        +- TextView(id=tv_step_4_title, WCx@dimen/sw_18dp, txt="Audit results", topToTop=iv_step_4_icon)
        +- TextView(id=tv_step_4_desc, @dimen/sw_260dpx@dimen/sw_42dp, txt="Once approved, you can use y", botToBot=parent, startToStart=tv_step_4_title)
```
