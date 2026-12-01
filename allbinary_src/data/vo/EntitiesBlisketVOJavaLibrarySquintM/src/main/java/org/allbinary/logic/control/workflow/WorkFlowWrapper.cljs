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
;; package org.allbinary.logic.control.workflow

(ns WorkFlowWrapper (:require-macros [JR]))

(JR/register 'WorkFlowWrapper nil '[WorkFlowInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :anyType nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
    nil (jinitfields this)
        (JR/fset this :anyType @l_anyType))
  this)

(defn jnew_1 [p_anyType ]
  (let [o (JR/alloc 'WorkFlowWrapper)] (jinit_1 o p_anyType) o))

    
(defn jm_getWorkFlowObject_0 [this]
  (let []
        (JR/fget this :anyType)))

    
(defn jm_getName_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "getName" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Reflection Exception")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getName()" @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception @l_error))) :else (throw jt))))))))

    
(defn jm_getStoreName_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "getStoreName" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Reflection Exception")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getStoreName()" @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception @l_error))) :else (throw jt))))))))

    
(defn jm_process_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/fget this :anyType)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 (JR/fget (JR/fget this :commonStrings) :PROCESS) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Reflection Exception")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :PROCESS) @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception @l_error))) :else (throw jt))))))))



