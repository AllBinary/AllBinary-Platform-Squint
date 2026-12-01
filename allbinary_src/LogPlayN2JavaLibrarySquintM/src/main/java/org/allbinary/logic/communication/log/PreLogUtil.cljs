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

(JR/jni-natives "org/allbinary/logic/communication/log/PreLogUtil" [
  ["getClassName" "(Ljava/lang/Object;)Ljava/lang/String;" true]])

(def jsv_LOG_SUCCESS (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_LOG_SUCCESS [] (JR/ensure-init jclinit-state jclinit) @jsv_LOG_SUCCESS)
(defn jstatic_set_LOG_SUCCESS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOG_SUCCESS v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_LOG_SUCCESS "org.allbinary: ")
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
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName) l_className (volatile! nil) l_message (volatile! nil)]
        (vreset! l_className (PreLogUtil/jm_getClassName_1 @l_anyType))
        (if (nil? @l_className)
            (do
            (vreset! l_className (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :EMPTY))))
        (vreset! l_className (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 @l_className) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :FORWARD_SLASH)) :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_anyType))))
        (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_getS_3 @l_className @l_functionName @l_specialMessage))
        (JR/invoke (JR/invoke (JR/scall 'PlayN :jm_getInstance_0) :jm_log_0) :jm_debug_1 (str (JR/s (PreLogUtil/jstatic_LOG_SUCCESS)) (JR/s @l_message)))))

    
(defn jm_putOE_4 [p_specialMessage p_anyType p_functionName p_exception]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName) l_exception (volatile! p_exception) l_className (volatile! nil) l_message (volatile! nil)]
        (vreset! l_className (PreLogUtil/jm_getClassName_1 @l_anyType))
        (if (nil? @l_className)
            (do
            (vreset! l_className (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :EMPTY))))
        (vreset! l_className (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 @l_className) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :FORWARD_SLASH)) :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 @l_anyType))))
        (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_get_4 @l_className @l_functionName @l_specialMessage @l_exception))
        (JR/invoke (JR/invoke (JR/scall 'PlayN :jm_getInstance_0) :jm_log_0) :jm_error_2 (str (JR/s (PreLogUtil/jstatic_LOG_SUCCESS)) (JR/s @l_message)) @l_exception)))

    
(defn jm_putS_3 [p_specialMessage p_className p_functionName]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_className (volatile! p_className) l_functionName (volatile! p_functionName) l_message (volatile! nil)]
        (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_getS_3 @l_className @l_functionName @l_specialMessage))
        (JR/invoke (JR/invoke (JR/scall 'PlayN :jm_getInstance_0) :jm_log_0) :jm_debug_1 (str (JR/s (PreLogUtil/jstatic_LOG_SUCCESS)) (JR/s @l_message)))))

    
(defn jm_putSE_4 [p_specialMessage p_className p_functionName p_exception]
  (let [this nil l_specialMessage (volatile! p_specialMessage) l_className (volatile! p_className) l_functionName (volatile! p_functionName) l_exception (volatile! p_exception) l_message (volatile! nil)]
        (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_get_4 @l_className @l_functionName @l_specialMessage @l_exception))
        (JR/invoke (JR/invoke (JR/scall 'PlayN :jm_getInstance_0) :jm_log_0) :jm_error_2 (str (JR/s (PreLogUtil/jstatic_LOG_SUCCESS)) (JR/s @l_message)) @l_exception)))

    
(defn jm_getClassName_1 [& jargs]
  (JR/jni-call "org/allbinary/logic/communication/log/PreLogUtil" "getClassName" ["(Ljava/lang/Object;)Ljava/lang/String;"] jargs))



