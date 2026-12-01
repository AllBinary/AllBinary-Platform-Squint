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

(ns PaymentGatewayInterfaceFactory (:require-macros [JR]))

(JR/register 'PaymentGatewayInterfaceFactory nil '[PaymentGatewayInterfaceFactoryInterface])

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

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentGatewayInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1_oLjavax_servlet_http_HttpServletRequest_ [this p_httpServletRequest]
  (let [ l_httpServletRequest (volatile! p_httpServletRequest) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENT))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Getting" this (JR/fget @l_commonStrings :GET_INSTANCE))))
            (JR/jreturn (JR/invoke this :jm_getInstance_1 (JR/invoke (RequestParams/jnew_1 @l_httpServletRequest) :jm_toHashMap_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENTERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "getInstance(HttpServletRequest)" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'PaymentGatewayInterfaceFactory :jm_getInstance_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_getInstance_1_oLjavax_servlet_http_HttpServletRequest_)

(declare jm_getInstance_1_oLjavax_servlet_http_HttpServletRequest_ jm_getInstance_1_oLorg_allbinary_business_user_commerce_money_payment_types_BasicPaymentType_ jm_getInstance_1_oLjava_util_HashMap_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Ljavax/servlet/http/HttpServletRequest;" jm_getInstance_1_oLjavax_servlet_http_HttpServletRequest_]["Lorg/allbinary/business/user/commerce/money/payment/types/BasicPaymentType;" jm_getInstance_1_oLorg_allbinary_business_user_commerce_money_payment_types_BasicPaymentType_]["Ljava/util/HashMap;" jm_getInstance_1_oLjava_util_HashMap_]] (rest jargs) jargs))

    
(defn jm_getInstance_1_oLorg_allbinary_business_user_commerce_money_payment_types_BasicPaymentType_ [this p_paymentType]
  (let [ l_paymentType (volatile! p_paymentType) l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) (JR/invoke @l_paymentType :jm_getName_0))
        (JR/invoke this :jm_getInstance_1 @l_hashMap)))
(JR/signature 'PaymentGatewayInterfaceFactory :jm_getInstance_1 "Lorg/allbinary/business/user/commerce/money/payment/types/BasicPaymentType;" 'jm_getInstance_1_oLorg_allbinary_business_user_commerce_money_payment_types_BasicPaymentType_)

    
(defn jm_getInstance_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_commonStrings (volatile! nil) l_gatewayName (volatile! nil) l_paymentType (volatile! nil) l_paymentGatewayInterfaceFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (try (do
            (vreset! l_gatewayName (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME"))))
            (vreset! l_paymentType (JR/invoke (JR/scall 'BasicPaymentTypeUtil :jm_getInstance_0) :jm_get_1 @l_gatewayName))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENT))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Getting PaymentGatewayInterface for PaymentType: ") (JR/s (JR/invoke @l_paymentType :jm_getName_0)))) (JR/s " with: "))) (JR/s @l_hashMap)) this (JR/fget @l_commonStrings :GET_INSTANCE))))
            (vreset! l_paymentGatewayInterfaceFactoryInterface (JR/invoke @l_paymentType :jm_getPaymentGatewayInterfaceFactoryInterface_0))
            (JR/jreturn (JR/invoke @l_paymentGatewayInterfaceFactoryInterface :jm_getInstance_1 @l_hashMap)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENTERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'PaymentGatewayInterfaceFactory :jm_getInstance_1 "Ljava/util/HashMap;" 'jm_getInstance_1_oLjava_util_HashMap_)



