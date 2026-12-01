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

(ns PaymentGatewayPrimaryKey (:require-macros [JR]))

(JR/register 'PaymentGatewayPrimaryKey nil '[java.io.Serializable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :name nil)
  this)

    
(defn jinit_2 [this p_storeName p_gatewayName]
  (let [ l_storeName (volatile! p_storeName) l_gatewayName (volatile! p_gatewayName)]
    nil (jinitfields this)
        (JR/invoke this :jm_setStoreName_1 @l_storeName)
        (JR/invoke this :jm_setName_1 @l_gatewayName))
  this)

(defn jnew_2 [p_storeName p_gatewayName ]
  (let [o (JR/alloc 'PaymentGatewayPrimaryKey)] (jinit_2 o p_storeName p_gatewayName) o))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/fget this :storeName)))

    
(defn jm_setStoreName_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName)]
        (JR/fset this :storeName @l_storeName)))
(JR/signature 'PaymentGatewayPrimaryKey :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'PaymentGatewayPrimaryKey :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/class-literal 'PaymentGatewayPrimaryKey) :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/class-literal 'StoreFront) :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " =")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getStoreName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/class-literal 'PaymentGateway) :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "=")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getName_0))
        (JR/to-string-of @l_stringBuffer)))



