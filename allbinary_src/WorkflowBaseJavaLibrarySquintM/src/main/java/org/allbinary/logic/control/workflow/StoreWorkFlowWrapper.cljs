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

(ns StoreWorkFlowWrapper (:require-macros [JR]))

(JR/register 'StoreWorkFlowWrapper 'WorkFlowWrapper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (WorkFlowWrapper/jinit_1 this @l_anyType) (jinitfields this))
  this)

(defn jnew_1 [p_anyType ]
  (let [o (JR/alloc 'StoreWorkFlowWrapper)] (jinit_1 o p_anyType) o))

    
(defn jm_getStoreName_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/invoke this :jm_getWorkFlowObject_0)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "getStoreName" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/invoke this :jm_getWorkFlowObject_0) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Reflection Exception")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "getStoreName()" @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception @l_error))) :else (throw jt))))))))



