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
;; package org.allbinary.business.user.commerce.money.payment

(ns PaymentFactory (:require-macros [JR]))

(JR/register 'PaymentFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'PaymentFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_request]
  (let [this nil l_request (volatile! p_request) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (JR/jreturn (Payment/jnew_1 @l_request)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :FACTORYERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) "PaymentFactory" (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))



