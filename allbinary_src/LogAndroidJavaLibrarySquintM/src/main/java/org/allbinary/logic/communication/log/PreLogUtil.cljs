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
;; package org.allbinary.logic.communication.log

;;ActualPlatform
(ns PreLogUtil (:require-macros [JR]))

(JR/register 'PreLogUtil nil '[])

(def jsv_LABEL (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_LABEL [] (JR/ensure-init jclinit-state jclinit) @jsv_LABEL)
(defn jstatic_set_LABEL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LABEL v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_LABEL "org.allbinary")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PreLogUtil)] (jinit_0 o) o))

    
(defn jm_put_3 [p_specialMessage p_anyType p_functionName]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName)]
        (PreLogUtil/jm_putOE_4 @l_specialMessage @l_anyType @l_functionName (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))

    
(defn jm_putOE_4 [p_specialMessage p_anyType p_functionName p_exception]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName) l_exception (volatile! p_exception) l_className (volatile! nil) l_actualClassName (volatile! nil) l_message (volatile! nil)]
        (vreset! l_className (PreLogUtil/jstatic_LABEL))
        (vreset! l_actualClassName (JR/class-name @l_anyType))
        (if (some? @l_actualClassName)
            (do
            (vreset! l_className @l_actualClassName)))
        (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_get_4 @l_className @l_functionName @l_specialMessage @l_exception))
        (JR/scall (JR/converted-symbol "android.util.Log") :jm_i_2 (PreLogUtil/jstatic_LABEL) @l_message)))

    
(defn jm_putS_3 [p_specialMessage p_className p_functionName]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_className (volatile! p_className) l_functionName (volatile! p_functionName)]
        (PreLogUtil/jm_putSE_4 @l_specialMessage @l_className @l_functionName (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))

    
(defn jm_putSE_4 [p_specialMessage p_className p_functionName p_exception]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_className (volatile! p_className) l_functionName (volatile! p_functionName) l_exception (volatile! p_exception) l_message (volatile! nil)]
        (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_get_4 @l_className @l_functionName @l_specialMessage @l_exception))
        (JR/scall (JR/converted-symbol "android.util.Log") :jm_i_2 @l_className @l_message)))



