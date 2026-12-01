;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.graphics.canvas.transition.progress

(ns AndroidBasicTitleProgressBar (:require-macros [JR]))

(JR/register 'AndroidBasicTitleProgressBar 'ProgressCanvas '[DisplayChangeEventListener])

(def jsv_RESOURCE (atom nil))
(def jsv_background (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_RESOURCE [] (JR/ensure-init jclinit-state jclinit) @jsv_RESOURCE)
(defn jstatic_set_RESOURCE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_RESOURCE v))
(defn jstatic_background [] (JR/ensure-init jclinit-state jclinit) @jsv_background)
(defn jstatic_set_background [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_background v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_RESOURCE "ProgressImage")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :showTitleProgressBarRunnable nil)
  (JR/fdefault this :dismissTitleProgressBarRunnable nil)
  (JR/fdefault this :titleProgressDialogPortionSetProgressRunnable nil)
  (JR/fdefault this :titleProgressDialogSetProgressRunnable nil)
  (JR/fdefault this :midletActivity nil)
  (JR/fdefault this :portion 0)
  (JR/fdefault this :IMAGE nil)
  (JR/fdefault this :image nil)
  (JR/fdefault this :animation nil)
    (JR/fset this :showTitleProgressBarRunnable (JR/scall 'NullRunnable :jm_getInstance_0))
    (JR/fset this :dismissTitleProgressBarRunnable (JR/scall 'NullRunnable :jm_getInstance_0))
    (JR/fset this :titleProgressDialogPortionSetProgressRunnable (JR/scall 'NullRunnable :jm_getInstance_0))
    (JR/fset this :titleProgressDialogSetProgressRunnable (JR/scall 'NullRunnable :jm_getInstance_0))
    (JR/fset this :midletActivity (JR/sget 'AndroidUtil "NULL_ACTIVITY"))
    (JR/fset this :portion 0)
    (JR/fset this :IMAGE (JR/anew "Object" 1 4))
    (JR/fset this :image (JR/sget 'NullImage "NULL_IMAGE"))
    (JR/fset this :animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
  this)

    
(defn jinit_3 [this p_title p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_title (volatile! p_title) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_foregroundBasicColor (volatile! p_foregroundBasicColor) l_size (volatile! nil) l_index (volatile! nil)]
        (ProgressCanvas/jinit_3 this @l_title @l_backgroundBasicColor @l_foregroundBasicColor) (jinitfields this)
        (JR/invoke this :jm_init_0)
        (JR/invoke (JR/scall 'DisplayChangeEventHandler :jm_getInstance_0) :jm_addListenerInterface_1 this)
        (vreset! l_size (JR/alen (JR/fget this :IMAGE)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/aset* (JR/fget this :IMAGE) @l_index (JR/sget 'NullImage "NULL_IMAGE")))))
  this)

(defn jnew_3 [p_title p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'AndroidBasicTitleProgressBar)] (jinit_3 o p_title p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_init_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (if (not (== (AndroidBasicTitleProgressBar/jstatic_background) 0))
                (do
                (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_addResource_2 (AndroidBasicTitleProgressBar/jstatic_RESOURCE) (long (AndroidBasicTitleProgressBar/jstatic_background)))
                (JR/scall 'GameFeatureImageCacheFactory :jm_init_0)
                (JR/fset this :image (JR/invoke (JR/scall 'ImageCacheFactory :jm_getInstance_0) :jm_getWithKey_1 (AndroidBasicTitleProgressBar/jstatic_RESOURCE))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e)) :else (throw jt)))))))

    
(defn jm_initActivity_1 [this p_activity]
  (let [ l_activity (volatile! p_activity) l_e (volatile! nil)]
        (try (do
            (if (not (JR/eq (JR/fget this :midletActivity) @l_activity))
                (do
                (JR/fset this :midletActivity @l_activity)
                (JR/fset this :showTitleProgressBarRunnable (ShowTitleProgressBarRunnable/jnew_2 (JR/fget this :midletActivity) this))
                (JR/fset this :dismissTitleProgressBarRunnable (DismissTitleProgressBarRunnable/jnew_2 (JR/fget this :midletActivity) this))
                (JR/fset this :titleProgressDialogSetProgressRunnable (TitleProgressBarSetProgressRunnable/jnew_2 (JR/fget this :midletActivity) this))
                (JR/fset this :titleProgressDialogPortionSetProgressRunnable (TitleProgressBarPortionSetProgressRunnable/jnew_2 (JR/fget this :midletActivity) this))
                (JR/invoke this :jm_loadProgressImages_0)))
            (JR/invoke this :jm_updateCurrent_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_initActivity_1 "Landroid/app/Activity;" 'jm_initActivity_1)

    
(defn jm_updateCurrent_0 [this]
  (let [ l_displayInfo (volatile! nil) l_currentImage (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (not (JR/invoke this :jm_isBackground_0))
                (do
                (JR/fset this :animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0)))
                (if (not (== (AndroidBasicTitleProgressBar/jstatic_background) 0))
                (do
                (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
                (vreset! l_currentImage nil)
                (if (JR/invoke @l_displayInfo :jm_isPortrait_0)
                    (do
                    (vreset! l_currentImage (JR/invoke this :jm_getImage_1 0)))
                    (do
                    (vreset! l_currentImage (JR/invoke this :jm_getImage_1 2))))
                (if (nil? @l_currentImage)
                    (do
                    (JR/fset this :animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0)))
                    (do
                    (JR/fset this :animation (ImageAnimation/jnew_2 @l_currentImage (JR/scall 'AnimationBehavior :jm_getInstance_0)))))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :UPDATE) @l_e)) :else (throw jt)))))))

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/scall 'EventStrings :jm_getInstance_0) :PERFORMANCE_MESSAGE) this)))
(JR/signature 'AndroidBasicTitleProgressBar :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onDisplayChangeEvent_1 [this p_displayChangeEvent]
  (let [ l_displayChangeEvent (volatile! p_displayChangeEvent) l_e (volatile! nil)]
        (try (do
            (JR/invoke this :jm_loadProgressImages_0)
            (JR/invoke this :jm_updateCurrent_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :commonStrings) :EXCEPTION_LABEL)) (JR/s (JR/invoke (JR/scall 'ExceptionUtil :jm_getInstance_0) :jm_getStackTrace_1 @l_e))) this (JR/fget (JR/fget this :canvasStrings) :ON_DISPLAY_CHANGE_EVENT))
            (JR/fset this :animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))) :else (throw jt)))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_onDisplayChangeEvent_1 "Lorg/allbinary/graphics/displayable/event/DisplayChangeEvent;" 'jm_onDisplayChangeEvent_1)

    
(defn jm_loadProgressImages_0 [this]
  (let [ l_displayInfo (volatile! nil) l_lastWidth (volatile! nil) l_lastHeight (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
            (vreset! l_lastWidth (JR/invoke @l_displayInfo :jm_getLastWidth_0))
            (vreset! l_lastHeight (JR/invoke @l_displayInfo :jm_getLastHeight_0))
            (if (JR/invoke @l_displayInfo :jm_isPortraitWH_2 @l_lastWidth @l_lastHeight)
                (do
                (JR/invoke this :jm_setImages_3 0 @l_lastWidth @l_lastHeight))
                (do
                (JR/invoke this :jm_setImages_3 2 @l_lastWidth @l_lastHeight))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.IllegalArgumentException) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "IllegalArgumentException ") (JR/s (JR/invoke (JR/scall 'ExceptionUtil :jm_getInstance_0) :jm_getStackTrace_1 @l_e))) this "loadProgressImages")
            (JR/fset this :animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0)))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :commonStrings) :EXCEPTION_LABEL)) (JR/s (JR/invoke (JR/scall 'ExceptionUtil :jm_getInstance_0) :jm_getStackTrace_1 @l_e))) this "loadProgressImages")
            (JR/fset this :animation (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))) :else (throw jt)))))))

    
(defn jm_isInitialized_0 [this]
  (let []
        (if (not (JR/eq (JR/fget this :midletActivity) (JR/sget 'AndroidUtil "NULL_ACTIVITY")))
            (do
            true)
            (do
            false))))

    
(defn jm_start_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :START_METHOD_NAME))
            (JR/invoke-super 'ProgressCanvas this :jm_start_0)
            (JR/invoke (JR/fget this :midletActivity) :jm_runOnUiThread_1 (JR/fget this :showTitleProgressBarRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :START_METHOD_NAME) @l_e)) :else (throw jt)))))))

    
(defn jm_end_0 [this]
  (let [ l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :END_METHOD_NAME))
            (JR/invoke (JR/fget this :midletActivity) :jm_runOnUiThread_1 (JR/fget this :dismissTitleProgressBarRunnable))
            (JR/invoke-super 'ProgressCanvas this :jm_end_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :END_METHOD_NAME) @l_e)) :else (throw jt)))))))

    
(defn jm_addEarlyPortion_3 [this p_value p_text p_index]
  (let [ l_value (volatile! p_value) l_text (volatile! p_text) l_index (volatile! p_index) l_e (volatile! nil)]
        (try (do
            (JR/fset this :portion @l_value)
            (JR/invoke-super 'ProgressCanvas this :jm_addEarlyPortion_3 @l_value @l_text @l_index)
            (if (not (JR/eq (JR/fget this :midletActivity) (JR/sget 'AndroidUtil "NULL_ACTIVITY")))
                (do
                (JR/invoke (JR/fget this :midletActivity) :jm_runOnUiThread_1 (JR/fget this :titleProgressDialogPortionSetProgressRunnable)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :ADD_PORTION) @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_addEarlyPortion_3 "ILjava/lang/String;I" 'jm_addEarlyPortion_3)

    
(defn jm_addPortion_3 [this p_value p_text p_index]
  (let [ l_value (volatile! p_value) l_text (volatile! p_text) l_index (volatile! p_index) l_e (volatile! nil)]
        (try (do
            (JR/fset this :portion @l_value)
            (JR/invoke-super 'ProgressCanvas this :jm_addPortion_3 @l_value @l_text @l_index)
            (JR/invoke (JR/fget this :midletActivity) :jm_runOnUiThread_1 (JR/fget this :titleProgressDialogPortionSetProgressRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :ADD_PORTION) @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_addPortion_3 "ILjava/lang/String;I" 'jm_addPortion_3)

    
(defn jm_addNormalPortion_2 [this p_value p_text]
  (let [ l_value (volatile! p_value) l_text (volatile! p_text) l_e (volatile! nil)]
        (try (do
            (JR/fset this :portion @l_value)
            (JR/invoke-super 'ProgressCanvas this :jm_addNormalPortion_2 @l_value @l_text)
            (JR/invoke (JR/fget this :midletActivity) :jm_runOnUiThread_1 (JR/fget this :titleProgressDialogPortionSetProgressRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget this :ADD_PORTION) @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_addNormalPortion_2 "ILjava/lang/String;" 'jm_addNormalPortion_2)

    
(defn jm_setValue_1 [this p_value]
  (let [ l_value (volatile! p_value) l_e (volatile! nil)]
        (try (do
            (JR/invoke-super 'ProgressCanvas this :jm_setValue_1 @l_value)
            (JR/invoke (JR/fget this :midletActivity) :jm_runOnUiThread_1 (JR/fget this :titleProgressDialogSetProgressRunnable)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "setValue" @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_setValue_1 "I" 'jm_setValue_1)

    
(defn jm_waitUntilDisplayed_0 [this]
  (let []
        nil))

    
(defn jm_setImages_3 [this p_index p_lastWidth p_lastHeight]
  (let [ l_index (volatile! p_index) l_lastWidth (volatile! p_lastWidth) l_lastHeight (volatile! p_lastHeight) l_image (volatile! nil) l_nextIndex (volatile! nil)]
        (vreset! l_image (JR/fget this :image))
        (if (not (JR/eq @l_image (JR/sget 'NullImage "NULL_IMAGE")))
            (do
            (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'MainFeatureFactory :jm_getInstance_0) :FULL_SCREEN))
                (do
                (if (JR/eq (JR/aget* (JR/fget this :IMAGE) @l_index) (JR/sget 'NullImage "NULL_IMAGE"))
                    (do
                    (JR/aset* (JR/fget this :IMAGE) @l_index (JR/invoke (JR/scall 'ImageScaleUtil :jm_getInstance_0) :jm_createImage2_7 (JR/scall 'ImageCacheFactory :jm_getInstance_0) @l_image (JR/f32 @l_lastWidth) (JR/f32 (JR/invoke @l_image :jm_getWidth_0)) (- (JR/f32 @l_lastHeight) 20.0) (JR/f32 (JR/invoke @l_image :jm_getHeight_0)) false)))))
                (do
                (vreset! l_nextIndex (int (JR/unchecked-add @l_index 1)))
                (if (JR/eq (JR/aget* (JR/fget this :IMAGE) @l_nextIndex) (JR/sget 'NullImage "NULL_IMAGE"))
                    (do
                    (JR/aset* (JR/fget this :IMAGE) @l_nextIndex (JR/invoke (JR/scall 'ImageScaleUtil :jm_getInstance_0) :jm_createImage2_7 (JR/scall 'ImageCacheFactory :jm_getInstance_0) @l_image (JR/f32 @l_lastWidth) (JR/f32 (JR/invoke @l_image :jm_getWidth_0)) (- (JR/f32 @l_lastHeight) 28.0) (JR/f32 (JR/invoke @l_image :jm_getHeight_0)) false))))))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_setImages_3 "III" 'jm_setImages_3)

    
(defn jm_initOpenGL_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_preResourceImageUtil (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :INIT))
        (JR/fset this :image (JR/invoke (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0) :jm_getWithKey_1 (AndroidBasicTitleProgressBar/jstatic_RESOURCE)))
        (vreset! l_preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
        (vreset! l_size (JR/alen (JR/fget this :IMAGE)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (not (JR/eq (JR/aget* (JR/fget this :IMAGE) @l_index) (JR/sget 'NullImage "NULL_IMAGE")))
                (do
                (JR/aset* (JR/fget this :IMAGE) @l_index (JR/invoke @l_preResourceImageUtil :jm_encapsulate_1 (JR/aget* (JR/fget this :IMAGE) @l_index)))))))
        (JR/invoke this :jm_updateCurrent_0)))
(JR/signature 'AndroidBasicTitleProgressBar :jm_initOpenGL_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_initOpenGL_1)

    
(defn jm_update_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_preResourceImageUtil (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :UPDATE))
        (JR/invoke this :jm_initOpenGL_1 @l_graphics)
        (JR/fset this :image (JR/invoke (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0) :jm_getWithKey_1 (AndroidBasicTitleProgressBar/jstatic_RESOURCE)))
        (vreset! l_preResourceImageUtil (JR/scall 'PreResourceImageUtil :jm_getInstance_0))
        (vreset! l_size (JR/alen (JR/fget this :IMAGE)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (if (not (JR/eq (JR/aget* (JR/fget this :IMAGE) @l_index) (JR/sget 'NullImage "NULL_IMAGE")))
                (do
                (JR/invoke @l_preResourceImageUtil :jm_update_2 @l_graphics (JR/aget* (JR/fget this :IMAGE) @l_index))))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_update_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_update_1)

    
(defn jm_getImage_1 [this p_index]
  (let [ l_index (volatile! p_index) l_image (volatile! nil)]
        (vreset! l_image (JR/sget 'NullImage "NULL_IMAGE"))
        (if (JR/invoke (JR/scall 'Features :jm_getInstance_0) :jm_isFeature_1 (JR/fget (JR/scall 'MainFeatureFactory :jm_getInstance_0) :FULL_SCREEN))
            (do
            (vreset! l_image (JR/aget* (JR/fget this :IMAGE) @l_index)))
            (do
            (vreset! l_image (JR/aget* (JR/fget this :IMAGE) (int (JR/unchecked-add @l_index 1))))))
        @l_image))
(JR/signature 'AndroidBasicTitleProgressBar :jm_getImage_1 "I" 'jm_getImage_1)

    
(defn jm_paint2_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :animation) :jm_paintXY_3 @l_graphics 0 20)
            (JR/invoke-super 'ProgressCanvas this :jm_paint2_1 @l_graphics))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :canvasStrings) :PAINT) @l_e)) :else (throw jt)))))))
(JR/signature 'AndroidBasicTitleProgressBar :jm_paint2_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint2_1)

    
(defn jm_setBackgroundResource_1 [p_background]
  (let [this nil l_background (volatile! p_background)]
        (AndroidBasicTitleProgressBar/jstatic_set_background @l_background)))

    
(defn jm_setBackground_1 [this p_background]
  (let [ l_background (volatile! p_background)]
        (JR/invoke-super 'ProgressCanvas this :jm_setBackground_1 @l_background)
        (JR/invoke this :jm_updateCurrent_0)))
(JR/signature 'AndroidBasicTitleProgressBar :jm_setBackground_1 "Z" 'jm_setBackground_1)

    
(defn jm_setPortion_1 [this p_portion]
  (let [ l_portion (volatile! p_portion)]
        (JR/fset this :portion @l_portion)))
(JR/signature 'AndroidBasicTitleProgressBar :jm_setPortion_1 "I" 'jm_setPortion_1)

    
(defn jm_getPortion_0 [this]
  (let []
        (JR/fget this :portion)))



