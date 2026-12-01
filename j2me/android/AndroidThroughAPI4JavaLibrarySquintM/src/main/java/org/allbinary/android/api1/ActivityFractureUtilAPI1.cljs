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
;; package org.allbinary.android.api1

(ns ActivityFractureUtilAPI1 (:require-macros [JR]))

(JR/register 'ActivityFractureUtilAPI1 'ActivityFractureUtil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ActivityFractureUtilAPI1/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (ActivityFractureUtil/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ActivityFractureUtilAPI1)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ActivityFractureUtilAPI1/jstatic_instance)))

    
(defn jm_process_1 [this p_activity]
  (let [ l_activity (volatile! p_activity)]
        nil))
(JR/signature 'ActivityFractureUtilAPI1 :jm_process_1 "Landroid/app/Activity;" 'jm_process_1)

    
(defn jm_setFullScreen_1 [this p_activity]
  (let [ l_activity (volatile! p_activity)]
        (JR/invoke (JR/invoke @l_activity :jm_getWindow_0) :jm_setFlags_2 (JR/fget (JR/sget 'WindowManager "LayoutParams") :FLAG_FULLSCREEN) (JR/fget (JR/sget 'WindowManager "LayoutParams") :FLAG_FULLSCREEN))))
(JR/signature 'ActivityFractureUtilAPI1 :jm_setFullScreen_1 "Landroid/app/Activity;" 'jm_setFullScreen_1)



