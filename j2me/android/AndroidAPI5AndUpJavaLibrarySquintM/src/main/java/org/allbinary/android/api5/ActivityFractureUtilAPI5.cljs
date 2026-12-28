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
;; package org.allbinary.android.api5

(ns ActivityFractureUtilAPI5 (:require-macros [JR]))

(JR/register 'ActivityFractureUtilAPI5 'ActivityFractureUtilAPI1 '[])

(def jsv_instance5 (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance5 [] (JR/ensure-init jclinit-state jclinit) @jsv_instance5)
(defn jstatic_set_instance5 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance5 v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance5 (ActivityFractureUtilAPI5/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :FEATURE_TOUCHSCREEN_MULTITOUCH nil)
  (JR/fdefault this :FEATURE_TOUCHSCREEN nil)
  (JR/fdefault this :FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT nil)
    (JR/fset this :FEATURE_TOUCHSCREEN_MULTITOUCH "android.hardware.touchscreen.multitouch")
    (JR/fset this :FEATURE_TOUCHSCREEN "android.hardware.touchscreen")
    (JR/fset this :FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT "android.hardware.touchscreen.multitouch.distinct")
  this)

(defn jinit_0 [this]
  (ActivityFractureUtilAPI1/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ActivityFractureUtilAPI5)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ActivityFractureUtilAPI5/jstatic_instance5)))

    
(defn jm_process_1 [this p_activity]
  (let [ l_activity p_activity l_touchScreenFactory (volatile! nil) l_touchScreenTypeFactory (volatile! nil) l_commonStrings (volatile! nil)]
        (vreset! l_touchScreenFactory (JR/scall 'TouchScreenFactory :jm_getInstance_0))
        (vreset! l_touchScreenTypeFactory (JR/scall 'TouchScreenTypeFactory :jm_getInstance_0))
        (JR/invoke @l_touchScreenFactory :jm_setTouch_1 (ActivityFractureUtilAPI5/jm_isTouch_1 this l_activity))
        (JR/invoke @l_touchScreenFactory :jm_setMultiTouch_1 (ActivityFractureUtilAPI5/jm_isMultiTouch_1 this l_activity))
        (JR/invoke @l_touchScreenFactory :jm_setMultiTouchDistinct_1 (ActivityFractureUtilAPI5/jm_isMultiTouchDistinct_1 this l_activity))
        (JR/invoke @l_touchScreenTypeFactory :jm_update_1 l_activity)
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of @l_touchScreenFactory) this (JR/fget @l_commonStrings :PROCESS))))
(JR/signature 'ActivityFractureUtilAPI5 :jm_process_1 "Landroid/app/Activity;" 'jm_process_1)

    
(defn jm_isTouch_1 [this p_activity]
  (let [ l_activity p_activity]
        (ActivityFractureUtilAPI5/jm_isFeature_2 this l_activity (JR/fget this :FEATURE_TOUCHSCREEN))))
(JR/signature 'ActivityFractureUtilAPI5 :jm_isTouch_1 "Landroid/app/Activity;" 'jm_isTouch_1)

    
(defn jm_isMultiTouch_1 [this p_activity]
  (let [ l_activity p_activity]
        (ActivityFractureUtilAPI5/jm_isFeature_2 this l_activity (JR/fget this :FEATURE_TOUCHSCREEN_MULTITOUCH))))
(JR/signature 'ActivityFractureUtilAPI5 :jm_isMultiTouch_1 "Landroid/app/Activity;" 'jm_isMultiTouch_1)

    
(defn jm_isMultiTouchDistinct_1 [this p_activity]
  (let [ l_activity p_activity]
        (ActivityFractureUtilAPI5/jm_isFeature_2 this l_activity (JR/fget this :FEATURE_TOUCHSCREEN_MULTITOUCH_DISTINCT))))
(JR/signature 'ActivityFractureUtilAPI5 :jm_isMultiTouchDistinct_1 "Landroid/app/Activity;" 'jm_isMultiTouchDistinct_1)

    
(defn jm_isFeature_2 [this p_activity p_property]
  (let [ l_activity p_activity l_property p_property]
        (JR/invoke (JR/invoke l_activity :jm_getPackageManager_0) :jm_hasSystemFeature_1 l_property)))
(JR/signature 'ActivityFractureUtilAPI5 :jm_isFeature_2 "Landroid/app/Activity;Ljava/lang/String;" 'jm_isFeature_2)



