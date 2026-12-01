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

(ns NullKeyInputViewComposite (:require-macros [JR]))

(JR/register 'NullKeyInputViewComposite nil '[KeyInputViewCompositeInterface])

(def jsv_NULL_KEY_INPUT_VIEW_COMPOSITE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NULL_KEY_INPUT_VIEW_COMPOSITE [] (JR/ensure-init jclinit-state jclinit) @jsv_NULL_KEY_INPUT_VIEW_COMPOSITE)
(defn jstatic_set_NULL_KEY_INPUT_VIEW_COMPOSITE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NULL_KEY_INPUT_VIEW_COMPOSITE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NULL_KEY_INPUT_VIEW_COMPOSITE (NullKeyInputViewComposite/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'NullKeyInputViewComposite)] (jinit_0 o) o))

    
(defn jm_setKeyInputView_1 [this p_keyInputView]
  (let [ l_keyInputView (volatile! p_keyInputView)]
        nil))
(JR/signature 'NullKeyInputViewComposite :jm_setKeyInputView_1 "Landroid/view/View;" 'jm_setKeyInputView_1)

    
(defn jm_getRootView_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getView_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_runOnUiThread_1 [this p_action]
  (let [ l_action (volatile! p_action)]
        nil))
(JR/signature 'NullKeyInputViewComposite :jm_runOnUiThread_1 "Ljava/lang/Runnable;" 'jm_runOnUiThread_1)



