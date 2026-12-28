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
;; package org.allbinary.logic.communication.log.config.type

(ns LogConfigTypes (:require-macros [JR]))

(JR/register 'LogConfigTypes nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_JSP_ERROR_NO_FUNCTION (atom nil))
(def jsv_LOGGING (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_JSP_ERROR_NO_FUNCTION [] (JR/ensure-init jclinit-state jclinit) @jsv_JSP_ERROR_NO_FUNCTION)
(defn jstatic_set_JSP_ERROR_NO_FUNCTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_JSP_ERROR_NO_FUNCTION v))
(defn jstatic_LOGGING [] (JR/ensure-init jclinit-state jclinit) @jsv_LOGGING)
(defn jstatic_set_LOGGING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOGGING v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (JR/jvm-new java.lang.Object))
    (reset! jsv_JSP_ERROR_NO_FUNCTION "in JSP Not In Function")
    (reset! jsv_LOGGING (BasicArrayListD/jnew_0))
    (let []
        (LogConfigTypes/jm_init_0))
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
  (let [o (JR/alloc 'LogConfigTypes)] (jinit_0 o) o))

    
(defn jm_init_0 []
  (let [this nil l_loggingInitInfo (volatile! nil) l_logConfigTypeVector (volatile! nil) l_e (volatile! nil)]
        (JR/locking (LogConfigTypes/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                (JR/scall 'PreLogUtil :jm_put_3 "Initialize LogconfigTypes" "LogConfigTypes" "init()")
                (JR/scall 'LogConfigTypeFactory :jm_getInstance_0)
                (vreset! l_loggingInitInfo (LoggingInitInfo/jnew_0))
                (vreset! l_logConfigTypeVector (JR/invoke @l_loggingInitInfo :jm_getTypeList_0))
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Number Of Log Configs: ") (JR/s (JR/invoke @l_loggingInitInfo :jm_getNumberOfLogConfigs_0))) "LogConfigTypes" "init()")
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Number Of Log Config Type Names: ") (JR/s (JR/invoke @l_logConfigTypeVector :jm_size_0))) "LogConfigTypes" "init()")
                (JR/invoke (LogConfigTypes/jstatic_LOGGING) :jm_addAllList_1 @l_logConfigTypeVector)
                (JR/invoke (LogConfigTypes/jstatic_LOGGING) :jm_add_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :NETBEANS_MODULE)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/scall 'PreLogUtil :jm_putSE_4 "Unable to initialize LogConfigTypes" "LogConfigTypes" "init()" @l_e)) :else (throw jt))))))))

    
(defn jm_getInstance_1 [p_node]
  (let [this nil l_node p_node l_nameValueNode (volatile! nil) l_name (volatile! nil) l_descriptionValueNode (volatile! nil) l_description (volatile! nil) l_availableLogConfigTypes (volatile! nil) l_size (volatile! nil) l_logConfigType (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_nameValueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'LogConfigTypeData :jm_getInstance_0) :NAME) (JR/invoke l_node :jm_getChildNodes_0)))
        (vreset! l_name (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_nameValueNode))
        (vreset! l_descriptionValueNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/fget (JR/scall 'LogConfigTypeData :jm_getInstance_0) :DESCRIPTION) (JR/invoke l_node :jm_getChildNodes_0)))
        (if (some? @l_descriptionValueNode)
            (do
            (vreset! l_description (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_descriptionValueNode))))
        (vreset! l_availableLogConfigTypes (JR/sget 'LogConfigType "availableLogConfigTypes"))
        (vreset! l_size (JR/invoke @l_availableLogConfigTypes :jm_size_0))
        (vreset! l_logConfigType nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_logConfigType (JR/invoke @l_availableLogConfigTypes :jm_get_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_logConfigType :jm_getName_0) :jm_compareTo_1 @l_name) 0)
                (do
                (JR/jreturn @l_logConfigType)))))
        (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Such LogConfigType: ") (JR/s @l_name)))))))



