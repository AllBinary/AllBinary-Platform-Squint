;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.android.activity

(ns NullProgressActivity (:require-macros [JR]))

(JR/register 'NullProgressActivity nil '[ProgressActivityInterface])

(def jsv_NULL_PROGRESS_ACTIVITY (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_PROGRESS_ACTIVITY [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_PROGRESS_ACTIVITY)
(defn jstatic_set_NULL_PROGRESS_ACTIVITY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_PROGRESS_ACTIVITY v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_PROGRESS_ACTIVITY (NullProgressActivity/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullProgressActivity)] (jinit_0 o) o))

    
(defn jm_runOnUiThread_1 [this p_action]
  (let [ l_action (volatile! p_action)]
        nil))
(JR/signature 'NullProgressActivity :jm_runOnUiThread_1 "Ljava/lang/Runnable;" 'jm_runOnUiThread_1)

    
(defn jm_onDismissTitleProgressBar_0 [this]
  (let []
        nil))

    
(defn jm_onShowTitleProgressBar_2 [this p_value p_indeterminate]
  (let [ l_value (volatile! p_value) l_indeterminate (volatile! p_indeterminate)]
        nil))
(JR/signature 'NullProgressActivity :jm_onShowTitleProgressBar_2 "IZ" 'jm_onShowTitleProgressBar_2)

    
(defn jm_onTitleProgressBarSetProgress_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        nil))
(JR/signature 'NullProgressActivity :jm_onTitleProgressBarSetProgress_1 "I" 'jm_onTitleProgressBarSetProgress_1)



