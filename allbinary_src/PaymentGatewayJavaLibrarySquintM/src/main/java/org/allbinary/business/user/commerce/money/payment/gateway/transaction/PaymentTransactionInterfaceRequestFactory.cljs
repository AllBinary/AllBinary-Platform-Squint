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
;; package org.allbinary.business.user.commerce.money.payment.gateway.transaction

(ns PaymentTransactionInterfaceRequestFactory (:require-macros [JR]))

(JR/register 'PaymentTransactionInterfaceRequestFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PaymentTransactionInterfaceRequestFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PaymentTransactionInterfaceRequestFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentTransactionInterfaceRequestFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface p_transformInfoInterface l_httpTransformInfoInterface (volatile! nil) l_pageContext (volatile! nil) l_httpServletRequest (volatile! nil) l_command (volatile! nil) l_propertiesHashMap (volatile! nil) l_weblisketSession (volatile! nil) l_storeFrontInterface (volatile! nil) l_order (volatile! nil) l_orderId (volatile! nil) l_orderHistoryEntityInterface (volatile! nil) l_orderReview (volatile! nil) l_orderPaymentInfo (volatile! nil) l_paymentTransactionInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_httpTransformInfoInterface l_transformInfoInterface)
            (vreset! l_pageContext (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0))
            (vreset! l_httpServletRequest (JR/invoke @l_pageContext :jm_getRequest_0))
            (vreset! l_command (JR/invoke @l_httpServletRequest :jm_getParameter_1 (JR/sget 'GLOBALS2 "ADMINCOMMAND")))
            (if (and (some? @l_command) (== (JR/invoke @l_command :jm_compareTo_1 (JR/sget 'GLOBALS2 "AUTHORIZEFORMEVALBODYONERROR")) 0))
                (do
                (JR/jreturn (PaymentTransactionInterfaceRequestFactory/jm_generateFromTestData_1 this l_transformInfoInterface)))
                (do
                (vreset! l_propertiesHashMap (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0))
                (vreset! l_weblisketSession (WeblisketSession/jnew_2 @l_propertiesHashMap @l_pageContext))
                (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke @l_weblisketSession :jm_getStoreName_0)))
                (vreset! l_order (JR/invoke @l_weblisketSession :jm_getOrder_0))
                (vreset! l_orderId (JR/invoke @l_order :jm_getId_0))
                (vreset! l_orderHistoryEntityInterface (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0))
                (vreset! l_orderReview (JR/invoke @l_orderHistoryEntityInterface :jm_getOrder_1 @l_orderId))
                (vreset! l_orderPaymentInfo (JR/invoke @l_orderReview :jm_getPaymentInfo_0))
                (JR/invoke @l_orderPaymentInfo :jm_setTransactionType_1 (JR/to-string-of (JR/fget (JR/scall 'TransactionTypeFactory :jm_getInstance_0) :SALE)))
                (JR/invoke @l_orderPaymentInfo :jm_setTenderType_1 (JR/to-string-of (JR/fget (JR/scall 'TenderTypeFactory :jm_getInstance_0) :CREDITCARD)))
                (JR/invoke @l_orderReview :jm_setPaymentInfo_1 @l_orderPaymentInfo)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENT))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke @l_orderReview :jm_getId_0) this "getPaymentTransactionInterface()")))
                (vreset! l_paymentTransactionInterface (JR/invoke (JR/scall 'PaymentTransactionInterfaceFactory :jm_getInstance_0) :jm_getInstance_1 @l_orderReview))
                (JR/jreturn @l_paymentTransactionInterface))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENTERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getPaymentTransactionInterface()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'PaymentTransactionInterfaceRequestFactory :jm_getInstance_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_getInstance_1)

    
(defn jm_generateFromTestData_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface p_transformInfoInterface l_httpTransformInfoInterface (volatile! nil) l_propertiesHashMap (volatile! nil) l_pageContext (volatile! nil) l_weblisketSession (volatile! nil) l_storeFrontInterface (volatile! nil) l_httpServletRequest (volatile! nil) l_gatewayName (volatile! nil) l_transactionType (volatile! nil) l_tenderType (volatile! nil) l_payment (volatile! nil) l_orderReview (volatile! nil) l_orderId (volatile! nil) l_account (volatile! nil) l_expirationDate (volatile! nil) l_checkNumber (volatile! nil) l_driversLicense (volatile! nil) l_magneticInkCheckReader (volatile! nil) l_aba (volatile! nil) l_accountType (volatile! nil) l_name (volatile! nil) l_street (volatile! nil) l_city (volatile! nil) l_state (volatile! nil) l_zip (volatile! nil) l_streetAddress (volatile! nil) l_email (volatile! nil) l_amount (volatile! nil) l_paymentTransactionInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_httpTransformInfoInterface l_transformInfoInterface)
            (vreset! l_propertiesHashMap (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0))
            (vreset! l_pageContext (JR/invoke @l_httpTransformInfoInterface :jm_getPageContext_0))
            (vreset! l_weblisketSession (WeblisketSession/jnew_2 @l_propertiesHashMap @l_pageContext))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke @l_weblisketSession :jm_getStoreName_0)))
            (vreset! l_httpServletRequest (JR/invoke @l_pageContext :jm_getRequest_0))
            (vreset! l_gatewayName (JR/invoke @l_weblisketSession :jm_getPaymentMethod_0))
            (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_gatewayName)
                (do
                (vreset! l_gatewayName (JR/invoke @l_httpServletRequest :jm_getParameter_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME"))))))
            (vreset! l_transactionType (JR/invoke @l_httpServletRequest :jm_getParameter_1 (JR/sget 'PaymentData "TRANSACTIONTYPE")))
            (vreset! l_tenderType (JR/invoke @l_httpServletRequest :jm_getParameter_1 (JR/sget 'PaymentData "TENDERTYPE")))
            (vreset! l_payment (Payment/jnew_0))
            (JR/invoke @l_payment :jm_setTransactionType_1 @l_transactionType)
            (JR/invoke @l_payment :jm_setTenderType_1 @l_tenderType)
            (vreset! l_orderReview (OrderHistory/jnew_1 (Basket/jnew_0)))
            (JR/invoke @l_orderReview :jm_setStoreName_1 (JR/invoke @l_storeFrontInterface :jm_getName_0))
            (JR/invoke @l_orderReview :jm_setPaymentMethod_1 @l_gatewayName)
            (JR/invoke @l_orderReview :jm_setUserName_1 "testing")
            (vreset! l_orderId (JR/invoke @l_httpServletRequest :jm_getParameter_1 "orderNumber"))
            (if (or (nil? @l_orderId) (== (JR/invoke @l_orderId :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0))
                (do
                (vreset! l_orderId (JR/invoke (OrderIdGenerator/jnew_0) :jm_getNext_0))
                (JR/invoke @l_orderReview :jm_setId_1 @l_orderId)
                (vreset! l_account (JR/invoke @l_httpServletRequest :jm_getParameter_1 "account"))
                (vreset! l_expirationDate (JR/invoke @l_httpServletRequest :jm_getParameter_1 "expirationDate"))
                (vreset! l_checkNumber (JR/invoke @l_httpServletRequest :jm_getParameter_1 "checkNumber"))
                (vreset! l_driversLicense (JR/invoke @l_httpServletRequest :jm_getParameter_1 "driversLicense"))
                (vreset! l_magneticInkCheckReader (JR/invoke @l_httpServletRequest :jm_getParameter_1 "magneticInkCheckReader"))
                (vreset! l_aba (JR/invoke @l_httpServletRequest :jm_getParameter_1 "aba"))
                (vreset! l_accountType (JR/invoke @l_httpServletRequest :jm_getParameter_1 "accountType"))
                (vreset! l_name (JR/invoke @l_httpServletRequest :jm_getParameter_1 "name"))
                (JR/invoke @l_payment :jm_setName_1 @l_name)
                (JR/invoke @l_payment :jm_setNumber_1 @l_account)
                (JR/invoke @l_payment :jm_setExpiration_1 @l_expirationDate)
                (JR/invoke @l_payment :jm_setCheckNumber_1 @l_checkNumber)
                (JR/invoke @l_payment :jm_setDriversLicense_1 @l_driversLicense)
                (JR/invoke @l_payment :jm_setMagneticInkCheckReader_1 @l_magneticInkCheckReader)
                (JR/invoke @l_payment :jm_setAba_1 @l_aba)
                (JR/invoke @l_payment :jm_setAccountType_1 @l_accountType)
                (vreset! l_street (JR/invoke @l_httpServletRequest :jm_getParameter_1 "street"))
                (vreset! l_city (JR/invoke @l_httpServletRequest :jm_getParameter_1 "city"))
                (vreset! l_state (JR/invoke @l_httpServletRequest :jm_getParameter_1 "state"))
                (vreset! l_zip (JR/invoke @l_httpServletRequest :jm_getParameter_1 "zip"))
                (vreset! l_streetAddress (StreetAddress/jnew_0))
                (JR/invoke @l_streetAddress :jm_setName_1 @l_name)
                (JR/invoke @l_streetAddress :jm_setStreet_1 @l_street)
                (JR/invoke @l_streetAddress :jm_setCity_1 @l_city)
                (JR/invoke @l_streetAddress :jm_setState_1 @l_state)
                (JR/invoke @l_streetAddress :jm_setCode_1 @l_zip)
                (vreset! l_email (JR/invoke @l_httpServletRequest :jm_getParameter_1 "email"))
                (vreset! l_amount (JR/invoke @l_httpServletRequest :jm_getParameter_1 "amount"))
                (JR/invoke @l_orderReview :jm_setTotal_1 (Money/jnew_1 @l_amount))
                (JR/invoke @l_orderReview :jm_setBillingAddress_1 @l_streetAddress))
                (do
                (JR/invoke @l_orderReview :jm_setId_1 @l_orderId)))
            (JR/invoke @l_orderReview :jm_setPaymentInfo_1 @l_payment)
            (vreset! l_paymentTransactionInterface (JR/invoke (JR/scall 'PaymentTransactionInterfaceFactory :jm_getInstance_0) :jm_getInstance_1 @l_orderReview))
            (JR/jreturn @l_paymentTransactionInterface))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENTERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "generatePaymentTransactionInterfaceFromTestData()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'PaymentTransactionInterfaceRequestFactory :jm_generateFromTestData_1 "Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;" 'jm_generateFromTestData_1)



