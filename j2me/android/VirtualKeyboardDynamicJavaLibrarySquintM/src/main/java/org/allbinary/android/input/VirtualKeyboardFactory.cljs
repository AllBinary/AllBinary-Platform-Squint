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
;; package org.allbinary.android.input

(ns VirtualKeyboardFactory (:require-macros [JR]))

(JR/register 'VirtualKeyboardFactory nil '[])

(def jsv_virtualKeyboard (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_virtualKeyboard [] (JR/ensure-init jclinit-state jclinit) @jsv_virtualKeyboard)
(defn jstatic_set_virtualKeyboard [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_virtualKeyboard v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_virtualKeyboard (JR/sget 'VirtualKeyboard "NULL_VIRTUAL_KEYBOARD"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'VirtualKeyboardFactory)] (jinit_0 o) o))

    
(defn jm_init_1 [p_activity]
  (let [this nil l_activity (volatile! p_activity) l_SDK_VERSION (volatile! nil)]
        (vreset! l_SDK_VERSION (JR/invoke (JR/scall 'AndroidInfoFactory :jm_getInstance_0) :jm_getVersion_0))
        (if (<= @l_SDK_VERSION 2)
            (do
            (VirtualKeyboardFactory/jstatic_set_virtualKeyboard (VirtualKeyboardAPI1/jnew_1 @l_activity)))
            (do
            (VirtualKeyboardFactory/jstatic_set_virtualKeyboard (VirtualKeyboardAPI3/jnew_1 @l_activity))))))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (VirtualKeyboardFactory/jstatic_virtualKeyboard)))



