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
;; package org.allbinary.business.user.commerce.money.payment.gateway

(ns PaymentGatewayView (:require-macros [JR]))

(JR/register 'PaymentGatewayView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :paymentGatewayInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_paymentGatewayInterface]
  (let [ l_paymentGatewayInterface (volatile! p_paymentGatewayInterface)]
    nil (jinitfields this)
        (JR/fset this :paymentGatewayInterface @l_paymentGatewayInterface))
  this)

(defn jnew_1 [p_paymentGatewayInterface ]
  (let [o (JR/alloc 'PaymentGatewayView)] (jinit_1 o p_paymentGatewayInterface) o))

    
(defn jm_getPaymentGatewayInterface_0 [this]
  (let []
        (JR/fget this :paymentGatewayInterface)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_paymentGatewayNode (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "toXmlNode")))
            (vreset! l_hashMap (JR/invoke (PaymentGatewayMapping/jnew_1 (JR/fget this :paymentGatewayInterface)) :jm_toHashMap_0))
            (JR/invoke @l_hashMap :jm_putAll_1 (JR/invoke this :jm_toHashMap_0))
            (vreset! l_paymentGatewayNode (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) @l_hashMap))
            (JR/jreturn @l_paymentGatewayNode))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "toXmlNode" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'PaymentGatewayView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



