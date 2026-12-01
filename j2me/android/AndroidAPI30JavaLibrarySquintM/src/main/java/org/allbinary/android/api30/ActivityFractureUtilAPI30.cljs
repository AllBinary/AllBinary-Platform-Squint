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
;; package org.allbinary.android.api30

(ns ActivityFractureUtilAPI30 (:require-macros [JR]))

(JR/register 'ActivityFractureUtilAPI30 'ActivityFractureUtilAPI5 '[])

(def jsv_instance30 (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance30 [] (JR/ensure-init jclinit-state jclinit) @jsv_instance30)
(defn jstatic_set_instance30 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance30 v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance30 (ActivityFractureUtilAPI30/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (ActivityFractureUtilAPI5/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ActivityFractureUtilAPI30)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ActivityFractureUtilAPI30/jstatic_instance30)))

    
(defn jm_setFullScreen_1 [this p_activity]
  (let [ l_activity (volatile! p_activity) l_window (volatile! nil) l_windowInsetsController (volatile! nil)]
        (vreset! l_window (JR/invoke @l_activity :jm_getWindow_0))
        (vreset! l_windowInsetsController (JR/scall 'WindowCompat :jm_getInsetsController_2 @l_window (JR/invoke @l_window :jm_getDecorView_0)))
        (JR/invoke @l_windowInsetsController :jm_hide_1 (JR/invoke (JR/sget 'WindowInsetsCompat "Type") :jm_systemBars_0))
        (JR/invoke @l_windowInsetsController :jm_setSystemBarsBehavior_1 (JR/sget 'WindowInsetsControllerCompat "BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE"))))
(JR/signature 'ActivityFractureUtilAPI30 :jm_setFullScreen_1 "Landroid/app/Activity;" 'jm_setFullScreen_1)



