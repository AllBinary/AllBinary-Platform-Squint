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
;; package views.admin.payment.gateway

(ns PaymentGatewayViewAbstract (:require-macros [JR]))

(JR/register 'PaymentGatewayViewAbstract 'TransformInfoHttpComposite '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :paymentGatewayPrimaryKey nil)
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (TransformInfoHttpComposite/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/invoke this :jm_getFormData_1 (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0)))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'PaymentGatewayViewAbstract)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getFormData_1 [this p_request]
  (let [ l_request (volatile! p_request) l_storeName (volatile! nil) l_gatewayName (volatile! nil)]
        (vreset! l_storeName (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0))
        (vreset! l_gatewayName (JR/invoke @l_request :jm_getParameter_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME"))))
        (JR/invoke this :jm_setPaymentGatewayPrimaryKey_1 (PaymentGatewayPrimaryKey/jnew_2 @l_storeName @l_gatewayName))))
(JR/signature 'PaymentGatewayViewAbstract :jm_getFormData_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_getFormData_1)

    
(defn jm_getPaymentGatewayPrimaryKey_0 [this]
  (let []
        (JR/fget this :paymentGatewayPrimaryKey)))

    
(defn jm_setPaymentGatewayPrimaryKey_1 [this p_paymentGatewayPrimaryKey]
  (let [ l_paymentGatewayPrimaryKey (volatile! p_paymentGatewayPrimaryKey)]
        (JR/fset this :paymentGatewayPrimaryKey @l_paymentGatewayPrimaryKey)))
(JR/signature 'PaymentGatewayViewAbstract :jm_setPaymentGatewayPrimaryKey_1 "Lorg/allbinary/business/user/commerce/money/payment/gateway/PaymentGatewayPrimaryKey;" 'jm_setPaymentGatewayPrimaryKey_1)



