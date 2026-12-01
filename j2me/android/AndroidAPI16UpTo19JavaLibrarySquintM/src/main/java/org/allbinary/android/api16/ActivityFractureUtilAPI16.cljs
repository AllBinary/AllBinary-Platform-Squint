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
;; package org.allbinary.android.api16

(ns ActivityFractureUtilAPI16 (:require-macros [JR]))

(JR/register 'ActivityFractureUtilAPI16 'ActivityFractureUtilAPI5 '[])

(def jsv_instance16 (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance16 [] (JR/ensure-init jclinit-state jclinit) @jsv_instance16)
(defn jstatic_set_instance16 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance16 v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance16 (ActivityFractureUtilAPI16/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (ActivityFractureUtilAPI5/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ActivityFractureUtilAPI16)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ActivityFractureUtilAPI16/jstatic_instance16)))

    
(defn jm_setFullScreen_1 [this p_activity]
  (let [ l_activity (volatile! p_activity) l_decorView (volatile! nil) l_visibility (volatile! nil)]
        (vreset! l_decorView (JR/invoke (JR/invoke @l_activity :jm_getWindow_0) :jm_getDecorView_0))
        (vreset! l_visibility (bit-or (JR/sget 'View "SYSTEM_UI_FLAG_HIDE_NAVIGATION") (JR/sget 'View "SYSTEM_UI_FLAG_FULLSCREEN")))
        (JR/invoke @l_decorView :jm_setSystemUiVisibility_1 @l_visibility)))
(JR/signature 'ActivityFractureUtilAPI16 :jm_setFullScreen_1 "Landroid/app/Activity;" 'jm_setFullScreen_1)



