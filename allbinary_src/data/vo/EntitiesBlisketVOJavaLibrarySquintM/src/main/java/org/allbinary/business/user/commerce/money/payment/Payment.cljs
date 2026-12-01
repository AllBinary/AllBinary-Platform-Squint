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

(ns Payment (:require-macros [JR]))

(JR/register 'Payment nil '[PaymentInterface DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :expiration nil)
  (JR/fdefault this :encryption nil)
  (JR/fdefault this :number nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :type nil)
  (JR/fdefault this :tenderType nil)
  (JR/fdefault this :transactionType nil)
  (JR/fdefault this :aba nil)
  (JR/fdefault this :account nil)
  (JR/fdefault this :accountType nil)
  (JR/fdefault this :authorizationCode nil)
  (JR/fdefault this :checkNumber nil)
  (JR/fdefault this :checkType nil)
  (JR/fdefault this :driversLicense nil)
  (JR/fdefault this :magneticInkCheckReader nil)
  (JR/fdefault this :isDefault false)
    (JR/fset this :isDefault false)
  this)

    
(defn jinit_1_oLjava_util_HashMap_ [this p_payment]
  (let [ l_payment (volatile! p_payment) l_def (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :name (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "NAME")))
        (JR/fset this :type (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "TYPE")))
        (JR/fset this :expiration (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "EXPIRATION")))
        (JR/fset this :encryption (JR/invoke @l_payment :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENCRYPTION)))
        (JR/fset this :number (JR/invoke (SuperCrypt/jnew_1 (JR/invoke (long (JR/fget this :encryption)) :jm_intValue_0)) :jm_decrypt_1 (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "NUMBER"))))
        (JR/fset this :id (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "ID")))
        (vreset! l_def (JR/invoke @l_payment :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT)))
        (if (and (some? @l_def) (== (JR/invoke @l_def :jm_compareTo_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT)) 0))
            (do
            (JR/fset this :isDefault true))
            (do
            (JR/fset this :isDefault false)))
        (JR/fset this :tenderType (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "TENDERTYPE")))
        (JR/fset this :transactionType (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "TRANSACTIONTYPE")))
        (JR/fset this :aba (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "ABA")))
        (JR/fset this :account (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "ACCOUNT")))
        (JR/fset this :accountType (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "ACCOUNTTYPE")))
        (JR/fset this :authorizationCode (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "AUTHORIZATIONCODE")))
        (JR/fset this :checkNumber (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "CHECKNUMBER")))
        (JR/fset this :checkType (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "CHECKTYPE")))
        (JR/fset this :driversLicense (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "DRIVERSLICENSE")))
        (JR/fset this :magneticInkCheckReader (JR/invoke @l_payment :jm_get_1 (JR/sget 'PaymentData "MAGNETICINKCHECKREADER"))))
  this)

(declare jinit_1_oLjava_util_HashMap_ jinit_1_oLjavax_servlet_ServletRequest_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]["Ljavax/servlet/ServletRequest;" jinit_1_oLjavax_servlet_ServletRequest_]] (rest jargs) jargs))

(defn jnew_1 [p_payment ]
  (let [o (JR/alloc 'Payment)] (jinit_1 o p_payment) o))

    
(defn jinit_1_oLjavax_servlet_ServletRequest_ [this p_request]
  (let [ l_request (volatile! p_request)]
    nil (jinitfields this)
        (JR/fset this :name (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "NAME")))
        (JR/fset this :type (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "TYPE")))
        (JR/fset this :expiration (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "EXPIRATION")))
        (JR/fset this :number (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "NUMBER")))
        (JR/fset this :tenderType (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "TENDERTYPE")))
        (JR/fset this :transactionType (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "TRANSACTIONTYPE")))
        (JR/fset this :aba (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "ABA")))
        (JR/fset this :account (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "ACCOUNT")))
        (JR/fset this :accountType (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "ACCOUNTTYPE")))
        (JR/fset this :authorizationCode (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "AUTHORIZATIONCODE")))
        (JR/fset this :checkNumber (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "CHECKNUMBER")))
        (JR/fset this :checkType (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "CHECKTYPE")))
        (JR/fset this :driversLicense (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "DRIVERSLICENSE")))
        (JR/fset this :magneticInkCheckReader (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'PaymentData "MAGNETICINKCHECKREADER"))))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Payment)] (jinit_0 o) o))

    
(defn jm_isValid_0 [this]
  (let [ l_stringUtil (volatile! nil) l_aFalse (volatile! nil)](JR/method
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_aFalse false)
        (if (or (nil? (JR/fget this :name)) (== (JR/invoke (JR/fget this :name) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))
            (do
            (JR/jreturn @l_aFalse)))
        (if (or (nil? (JR/fget this :type)) (== (JR/invoke (JR/fget this :type) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))
            (do
            (JR/jreturn @l_aFalse)))
        (if (or (nil? (JR/fget this :expiration)) (== (JR/invoke (JR/fget this :expiration) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))
            (do
            (JR/jreturn @l_aFalse)))
        (if (or (nil? (JR/fget this :number)) (== (JR/invoke (JR/fget this :number) :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))
            (do
            (JR/jreturn @l_aFalse)))
        (if (> (JR/slength (JR/fget this :number)) (JR/sget 'CreditCardType "MAXLEN"))
            (do
            (JR/jreturn @l_aFalse)))
        true)))

    
(defn jm_setTenderType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :tenderType @l_value)))
(JR/signature 'Payment :jm_setTenderType_1 "Ljava/lang/String;" 'jm_setTenderType_1)

    
(defn jm_setTransactionType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :transactionType @l_value)))
(JR/signature 'Payment :jm_setTransactionType_1 "Ljava/lang/String;" 'jm_setTransactionType_1)

    
(defn jm_setAuthorizationCode_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :authorizationCode @l_value)))
(JR/signature 'Payment :jm_setAuthorizationCode_1 "Ljava/lang/String;" 'jm_setAuthorizationCode_1)

    
(defn jm_setCheckType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :checkType @l_value)))
(JR/signature 'Payment :jm_setCheckType_1 "Ljava/lang/String;" 'jm_setCheckType_1)

    
(defn jm_setCheckNumber_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :checkNumber @l_value)))
(JR/signature 'Payment :jm_setCheckNumber_1 "Ljava/lang/String;" 'jm_setCheckNumber_1)

    
(defn jm_setDriversLicense_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :driversLicense @l_value)))
(JR/signature 'Payment :jm_setDriversLicense_1 "Ljava/lang/String;" 'jm_setDriversLicense_1)

    
(defn jm_setMagneticInkCheckReader_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :magneticInkCheckReader @l_value)))
(JR/signature 'Payment :jm_setMagneticInkCheckReader_1 "Ljava/lang/String;" 'jm_setMagneticInkCheckReader_1)

    
(defn jm_setAba_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :aba @l_value)))
(JR/signature 'Payment :jm_setAba_1 "Ljava/lang/String;" 'jm_setAba_1)

    
(defn jm_setAccountType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :accountType @l_value)))
(JR/signature 'Payment :jm_setAccountType_1 "Ljava/lang/String;" 'jm_setAccountType_1)

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'Payment :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setType_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :type @l_value)))
(JR/signature 'Payment :jm_setType_1 "Ljava/lang/String;" 'jm_setType_1)

    
(defn jm_setExpiration_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :expiration @l_value)))
(JR/signature 'Payment :jm_setExpiration_1 "Ljava/lang/String;" 'jm_setExpiration_1)

    
(defn jm_setNumber_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :number @l_value)))
(JR/signature 'Payment :jm_setNumber_1 "Ljava/lang/String;" 'jm_setNumber_1)

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getType_0 [this]
  (let []
        (JR/fget this :type)))

    
(defn jm_getExpiration_0 [this]
  (let []
        (JR/fget this :expiration)))

    
(defn jm_getEncryption_0 [this]
  (let []
        (JR/fget this :encryption)))

    
(defn jm_getNumber_0 [this]
  (let []
        (JR/fget this :number)))

    
(defn jm_getTenderType_0 [this]
  (let []
        (JR/fget this :tenderType)))

    
(defn jm_getTransactionType_0 [this]
  (let []
        (JR/fget this :transactionType)))

    
(defn jm_getAba_0 [this]
  (let []
        (JR/fget this :aba)))

    
(defn jm_getAccount_0 [this]
  (let []
        (JR/fget this :account)))

    
(defn jm_getAccountType_0 [this]
  (let []
        (JR/fget this :accountType)))

    
(defn jm_getAuthorizationCode_0 [this]
  (let []
        (JR/fget this :authorizationCode)))

    
(defn jm_getCheckNumber_0 [this]
  (let []
        (JR/fget this :checkNumber)))

    
(defn jm_getCheckType_0 [this]
  (let []
        (JR/fget this :checkType)))

    
(defn jm_getDriversLicense_0 [this]
  (let []
        (JR/fget this :driversLicense)))

    
(defn jm_getMagneticInkCheckReader_0 [this]
  (let []
        (JR/fget this :magneticInkCheckReader)))

    
(defn jm_getLastFour_0 [this]
  (let []
        (if (and (> (JR/slength (JR/fget this :number)) (JR/sget 'PaymentData "MIN")) (<= (JR/slength (JR/fget this :number)) (JR/sget 'PaymentData "MAX")))
            (do
            (JR/invoke (JR/fget this :number) :jm_substring_1 (int (JR/unchecked-subtract (JR/slength (JR/fget this :number)) 4))))
            (do
            "Invalid #"))))

    
(defn jm_isDefault_0 [this]
  (let []
        (JR/fget this :isDefault)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "NAME") (JR/fget this :name))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "TYPE") (JR/fget this :type))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "EXPIRATION") (JR/fget this :expiration))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "NUMBER") (JR/invoke this :jm_getLastFour_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "TENDERTYPE") (JR/fget this :tenderType))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "TRANSACTIONTYPE") (JR/fget this :transactionType))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "ABA") (JR/fget this :aba))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "ACCOUNT") (JR/fget this :account))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "ACCOUNTTYPE") (JR/fget this :accountType))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "AUTHORIZATIONCODE") (JR/fget this :authorizationCode))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "CHECKNUMBER") (JR/fget this :checkNumber))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "DRIVERSLICENSE") (JR/fget this :driversLicense))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "MAGNETICINKCHECKREADER") (JR/fget this :magneticInkCheckReader))
        (if (JR/fget this :isDefault)
            (do
            (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT)))
            (do
            (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_node (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'PaymentData "PAYMENT") @l_hashMap))
        @l_node))
(JR/signature 'Payment :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let []
        nil))

    
(defn jm_view_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'Payment :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        nil))



