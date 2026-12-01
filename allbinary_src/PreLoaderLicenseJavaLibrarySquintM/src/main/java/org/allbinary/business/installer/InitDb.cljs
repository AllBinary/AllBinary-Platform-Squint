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
;; package org.allbinary.business.installer

;;Warning you must have sql root access
(ns InitDb (:require-macros [JR]))

(JR/register 'InitDb nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :anyType nil)
  (JR/fdefault this :METHOD_CALL_GET_HOST_NAME nil)
  (JR/fdefault this :METHOD_CALL_ADD_USERS nil)
  (JR/fdefault this :METHOD_CALL_ADD_DATABASES nil)
  (JR/fdefault this :METHOD_CALL_ADD_TABLES nil)
  (JR/fdefault this :METHOD_CALL_TEMP_MAIN_PATH nil)
  (JR/fdefault this :METHOD_CALL_MAIN_PATH nil)
    (JR/fset this :METHOD_CALL_GET_HOST_NAME "getHostName")
    (JR/fset this :METHOD_CALL_ADD_USERS "addUsers")
    (JR/fset this :METHOD_CALL_ADD_DATABASES "addDatabases")
    (JR/fset this :METHOD_CALL_ADD_TABLES "addTables")
    (JR/fset this :METHOD_CALL_TEMP_MAIN_PATH "useTemporaryMainPath")
    (JR/fset this :METHOD_CALL_MAIN_PATH "useNormalMainPath")
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InitDb)] (jinit_0 o) o))

    
(defn jinit_1 [this p_dbConnectionInfo]
  (let [ l_dbConnectionInfo (volatile! p_dbConnectionInfo)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_dbConnectionInfo ]
  (let [o (JR/alloc 'InitDb)] (jinit_1 o p_dbConnectionInfo) o))

    
(defn jm_setHelper_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/fset this :anyType @l_anyType)))
(JR/signature 'InitDb :jm_setHelper_1 "Ljava/lang/Object;" 'jm_setHelper_1)

    
(defn jm_getHelper_0 [this]
  (let []
        (JR/fget this :anyType)))

    
(defn jm_getHostName_0 [this]
  (let [ l_dynamicClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_dynamicClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_dynamicClass :jm_getMethod_2 (JR/fget this :METHOD_CALL_GET_HOST_NAME) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_addUsers_0 [this]
  (let [ l_dynamicClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_dynamicClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_dynamicClass :jm_getMethod_2 (JR/fget this :METHOD_CALL_ADD_USERS) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_addDatabases_0 [this]
  (let [ l_dynamicClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_dynamicClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_dynamicClass :jm_getMethod_2 (JR/fget this :METHOD_CALL_ADD_DATABASES) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_addTables_0 [this]
  (let [ l_dynamicClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_dynamicClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_dynamicClass :jm_getMethod_2 (JR/fget this :METHOD_CALL_ADD_TABLES) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_useTemporaryMainPath_0 [this]
  (let [ l_dynamicClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_dynamicClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_dynamicClass :jm_getMethod_2 (JR/fget this :METHOD_CALL_TEMP_MAIN_PATH) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_useNormalMainPath_0 [this]
  (let [ l_dynamicClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_dynamicClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_dynamicClass :jm_getMethod_2 (JR/fget this :METHOD_CALL_MAIN_PATH) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))



