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
  (JR/fdefault this :MESSAGE nil)
  (JR/fdefault this :isFirstException false)
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :stringBuffer nil)
    (JR/fset this :MESSAGE "message")
    (JR/fset this :isFirstException true)
    (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 200000))
    (JR/fset this :stringBuffer (StringMaker/jnew_0))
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
  (let [ l_log (volatile! p_log) l_specialMessage (volatile! nil) l_anyType (volatile! nil) l_functionName (volatile! nil) l_exception (volatile! nil)](JR/method
        (if (nil? @l_log)
            (do
            (JR/jreturn)))
        (vreset! l_specialMessage (JR/invoke @l_log :jm_getSpecialMessage_0))
        (vreset! l_anyType (JR/invoke @l_log :jm_getObject_0))
        (vreset! l_functionName (JR/invoke @l_log :jm_getFunctionName_0))
        (vreset! l_exception (JR/invoke @l_log :jm_getThrowable_0))
        (JR/invoke this :jm_put_4 @l_specialMessage @l_anyType @l_functionName @l_exception))))
(JR/signature 'LogUtil :jm_putL_1 "Lorg/allbinary/logic/communication/log/Log;" 'jm_putL_1)

    
(defn jm_putF_3 [this p_specialMessage p_anyType p_functionName]
  (let [ l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName)]
        nil))
(JR/signature 'LogUtil :jm_putF_3 "Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;" 'jm_putF_3)

    
(defn jm_putFS_3 [this p_specialMessage p_className p_functionName]
  (let [ l_specialMessage (volatile! p_specialMessage) l_className (volatile! p_className) l_functionName (volatile! p_functionName)]
        nil))
(JR/signature 'LogUtil :jm_putFS_3 "Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;" 'jm_putFS_3)

    
(defn jm_put_4 [this p_specialMessage p_anyType p_functionName p_exception]
  (let [ l_specialMessage (volatile! p_specialMessage) l_anyType (volatile! p_anyType) l_functionName (volatile! p_functionName) l_exception (volatile! p_exception) l_className (volatile! nil) l_message (volatile! nil) l_hashtable (volatile! nil) l_e (volatile! nil)](JR/method
        (if (some? @l_exception)
            (do
            (if (== (JR/invoke (JR/class-name @l_exception) :jm_compareTo_1 (JR/invoke (JR/class-literal 'XmlRpcException) :jm_getName_0)) 0)
                (do
                (JR/jreturn)))
            (if (== (JR/invoke (JR/class-name @l_exception) :jm_compareTo_1 (JR/invoke "IOException" :jm_getName_0)) 0)
                (do
                (JR/jreturn)))
            (if (or (JR/fget this :isFirstException) (JR/invoke (JR/fget this :timeDelayHelper) :jm_isTimeTNT_0))
                (do
                (vreset! l_className (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :EMPTY))
                (JR/fset this :isFirstException false)
                (if (and (some? @l_anyType) (some? (JR/class-name @l_anyType)))
                    (do
                    (vreset! l_className (JR/new-string (JR/class-name @l_anyType)))))
                (vreset! l_message (JR/invoke (JR/scall 'LogFormatUtil :jm_getInstance_0) :jm_get_4 @l_className @l_functionName @l_specialMessage @l_exception))
                (try (do
                    (JR/println* "Eeeek")
                    (if (nil? (JR/fget this :abeClientInformation))
                        (do
                        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
                    (vreset! l_hashtable (JR/invoke (JR/fget this :abeClientInformation) :jm_toHashtable_0))
                    (JR/invoke (JR/fget this :stringBuffer) :jm_delete_2 0 (JR/invoke (JR/fget this :stringBuffer) :jm_length_0))
                    (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 @l_message)
                    (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
                    (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke (JR/scall 'SpecialMessageUtil :jm_getInstance_0) :jm_get_0))
                    (JR/invoke @l_hashtable :jm_put_2 (JR/fget this :MESSAGE) (JR/to-string-of (JR/fget this :stringBuffer)))
                    (JR/invoke (XmlRpcRemoteLogClient/jnew_1 (JR/fget this :abeClientInformation)) :jm_get_1 @l_hashtable))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Throwable) (do (vreset! l_e je)
                    (JR/println* "Exception")
                    (JR/invoke @l_e :jm_printStackTrace_0)) :else (throw jt))))))))))))
(JR/signature 'LogUtil :jm_put_4 "Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;" 'jm_put_4)



