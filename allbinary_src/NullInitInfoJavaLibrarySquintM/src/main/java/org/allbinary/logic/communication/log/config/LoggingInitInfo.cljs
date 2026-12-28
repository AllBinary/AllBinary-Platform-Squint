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
;; package org.allbinary.logic.communication.log.config

(ns LoggingInitInfo (:require-macros [JR]))

(JR/register 'LoggingInitInfo nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_logConfigInfoList (atom nil))
(def jsv_hasRead (atom false))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_logConfigInfoList [] (JR/ensure-init jclinit-state jclinit) @jsv_logConfigInfoList)
(defn jstatic_set_logConfigInfoList [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_logConfigInfoList v))
(defn jstatic_hasRead [] (JR/ensure-init jclinit-state jclinit) @jsv_hasRead)
(defn jstatic_set_hasRead [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hasRead v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (JR/jvm-new java.lang.Object))
    (reset! jsv_logConfigInfoList nil)
    (reset! jsv_hasRead false)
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
  (let [o (JR/alloc 'LoggingInitInfo)] (jinit_0 o) o))

    
(defn jm_write_0 []
  (let [this nil l_e (volatile! nil)]
        (JR/locking (LoggingInitInfo/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                (LoggingInitInfo/jstatic_set_hasRead false))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_read_0 []
  (let [this nil l_e (volatile! nil)]
        (JR/locking (LoggingInitInfo/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                nil)
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_setHasRead_1 [p_value]
  (let [this nil l_value p_value]
        (JR/locking (LoggingInitInfo/jstatic_CLASS_LOCK_OBJECT)
            (LoggingInitInfo/jstatic_set_hasRead l_value))))

    
(defn jm_updateIfNeeded_0 []
  (let [this nil]
        (JR/locking (LoggingInitInfo/jstatic_CLASS_LOCK_OBJECT)
            (if (not (LoggingInitInfo/jstatic_hasRead))
                (do
                (LoggingInitInfo/jm_read_0)
                (LoggingInitInfo/jstatic_set_hasRead true)
                (if (nil? (LoggingInitInfo/jstatic_logConfigInfoList))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Read Failed")))))))))

    
(defn jm_isValid_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_set_1 [p_logConfigInfoList]
  (let [this nil l_logConfigInfoList p_logConfigInfoList]
        (JR/locking (LoggingInitInfo/jstatic_CLASS_LOCK_OBJECT)
            (LoggingInitInfo/jstatic_set_logConfigInfoList l_logConfigInfoList))))

    
(defn jm_get_0 []
  (let [this nil]
        (LoggingInitInfo/jm_updateIfNeeded_0)
        (LoggingInitInfo/jstatic_logConfigInfoList)))

    
(defn jm_getTypeList_0 []
  (let [this nil l_allLogTypeVector (volatile! nil) l_size (volatile! nil) l_logConfigInfo (volatile! nil) l_logTypeVector (volatile! nil) l_index (volatile! nil)]
        (LoggingInitInfo/jm_updateIfNeeded_0)
        (vreset! l_allLogTypeVector (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke (LoggingInitInfo/jstatic_logConfigInfoList) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_logConfigInfo (JR/aget* (JR/fget (LoggingInitInfo/jstatic_logConfigInfoList) :objectArray) @l_index))
            (vreset! l_logTypeVector (JR/invoke @l_logConfigInfo :jm_getTypeVector_0))
            (if (JR/invoke @l_logConfigInfo :jm_isEnabled_0)
                (do
                (JR/invoke @l_allLogTypeVector :jm_addAllList_1 @l_logTypeVector)))))
        @l_allLogTypeVector))

    
(defn jm_getNumberOfLogConfigs_0 [this]
  (let []
        (JR/invoke (LoggingInitInfo/jstatic_logConfigInfoList) :jm_size_0)))

    
(defn jm_toString_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn nil))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn "Error")) :else (throw jt))))))))



