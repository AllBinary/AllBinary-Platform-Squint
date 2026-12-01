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
(ns LogUtil (:require-macros [JR]))

(JR/register 'LogUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LogUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonSeps nil)
  (JR/fdefault this :logFormatUtil nil)
  (JR/fdefault this :LABEL nil)
    (JR/fset this :commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
    (JR/fset this :logFormatUtil (JR/scall 'LogFormatUtil :jm_getInstance_0))
    (JR/fset this :LABEL "org.allbinary")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LogUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LogUtil)] (jinit_0 o) o))

    
(defn jm_putL_1 [this p_log]
  (let [ l_log (volatile! p_log) l_specialMessage (volatile! nil) l_anyType (volatile! nil) l_functionName (volatile! nil) l_exception (volatile! nil)]
        (vreset! l_specialMessage (JR/invoke @l_log :jm_getSpecialMessage_0))
        (vreset! l_anyType (JR/invoke @l_log :jm_getObject_0))
        (vreset! l_functionName (JR/invoke @l_log :jm_getFunctionName_0))
        (vreset! l_exception (JR/invoke @l_log :jm_getThrowable_0))
        (JR/invoke this :jm_put_4 @l_specialMessage @l_anyType @l_functionName @l_exception)))
(JR/signature 'LogUtil :jm_putL_1 "Lorg/allbinary/logic/communication/log/Log;" 'jm_putL_1)

    
(defn jm_putF_3 [this p_specialMessage p_anyType p_functionName]
  (let [ l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName)]
        (JR/invoke this :jm_put_4 @l_specialMessage @l_anyType @l_functionName (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))
(JR/signature 'LogUtil :jm_putF_3 "Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;" 'jm_putF_3)

    
(defn jm_putFS_3 [this p_specialMessage p_string p_functionName]
  (let [ l_specialMessage (volatile! p_specialMessage) l_string (volatile! p_string) l_functionName (volatile! p_functionName)]
        (JR/invoke this :jm_putS_4 @l_specialMessage @l_string @l_functionName (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))))
(JR/signature 'LogUtil :jm_putFS_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_putFS_3)

    
(defn jm_put_4 [this p_specialMessage p_anyType p_functionName p_exception]
  (let [ l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName) l_exception (volatile! p_exception) l_className (volatile! nil) l_message (volatile! nil)]
        (vreset! l_className (JR/fget this :LABEL))
        (vreset! l_className (JR/new-string (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/class-name @l_anyType)) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON)) :jm_append_1 (java.lang.Integer/toHexString (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_hashCode_1 @l_anyType))))))
        (vreset! l_message (JR/invoke (JR/fget this :logFormatUtil) :jm_get_4 @l_className @l_functionName @l_specialMessage @l_exception))
        (JR/scall (JR/converted-symbol "android.util.Log") :jm_i_2 (JR/fget this :LABEL) @l_message)))
(JR/signature 'LogUtil :jm_put_4 "Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;" 'jm_put_4)

    
(defn jm_putS_4 [this p_specialMessage p_string p_functionName p_exception]
  (let [ l_specialMessage (volatile! p_specialMessage) l_string (volatile! p_string) l_functionName (volatile! p_functionName) l_exception (volatile! p_exception) l_className (volatile! nil) l_message (volatile! nil)]
        (vreset! l_className (JR/fget this :LABEL))
        (vreset! l_className (JR/new-string (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 @l_string) :jm_append_1 (JR/fget (JR/fget this :commonSeps) :COLON)) :jm_append_1 (java.lang.Integer/toHexString (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_hashCode_1 @l_string))))))
        (vreset! l_message (JR/invoke (JR/fget this :logFormatUtil) :jm_get_4 @l_className @l_functionName @l_specialMessage @l_exception))
        (JR/scall (JR/converted-symbol "android.util.Log") :jm_i_2 (JR/fget this :LABEL) @l_message)))
(JR/signature 'LogUtil :jm_putS_4 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;" 'jm_putS_4)



