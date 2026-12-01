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
;; package org.allbinary.business.user.commerce.money.payment.types

(ns PaymentTypeUtil (:require-macros [JR]))

(JR/register 'PaymentTypeUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PaymentTypeUtil/jnew_0))
    (let []
        nil)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :PAYMENTGATEWAYFILEPATHSTRING nil)
  (JR/fdefault this :SHIPPINGMETHODSFILENAME nil)
  (JR/fdefault this :defaultName nil)
  (JR/fdefault this :paymentTypeVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :SHIPPINGMETHODSFILENAME "paymentGatewayTypes.xml")
    (JR/fset this :defaultName nil)
    (JR/fset this :paymentTypeVector (BasicArrayListD/jnew_0))
  this)

    
    
(defn jm_getInstance_0 []
  (let [this nil]
        (PaymentTypeUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_sep (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_sep (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "generic")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "user")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "commerce")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "money")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "payment")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "gateway")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/fset this :PAYMENTGATEWAYFILEPATHSTRING (JR/to-string-of @l_stringBuffer)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentTypeUtil)] (jinit_0 o) o))

    
(defn jm_add_1 [this p_paymentType]
  (let [ l_paymentType (volatile! p_paymentType)]
        (JR/invoke (JR/fget this :paymentTypeVector) :jm_add_1 @l_paymentType)))
(JR/signature 'PaymentTypeUtil :jm_add_1 "Lorg/allbinary/business/user/commerce/money/payment/types/PaymentType;" 'jm_add_1)

    
(defn jm_get_1 [this p_paymentTypeString]
  (let [ l_paymentTypeString (volatile! p_paymentTypeString) l_size (volatile! nil) l_paymentType (volatile! nil) l_i (volatile! nil)](JR/method
        (vreset! l_size (JR/invoke (JR/fget this :paymentTypeVector) :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_paymentType (JR/invoke (JR/fget this :paymentTypeVector) :jm_get_1 @l_i))
            (if (== (JR/invoke (JR/invoke (JR/invoke @l_paymentType :jm_getBasicPaymentType_0) :jm_getName_0) :jm_compareTo_1 @l_paymentTypeString) 0)
                (do
                (JR/jreturn @l_paymentType)))))
        (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Unknown PaymentType: ") (JR/s @l_paymentTypeString)))))))
(JR/signature 'PaymentTypeUtil :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_initDefault_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName) l_stringBuffer (volatile! nil) l_abPath (volatile! nil) l_data (volatile! nil) l_document (volatile! nil) l_nodeList (volatile! nil) l_node (volatile! nil) l_defaultPaymentGatewayNode (volatile! nil) l_defaultPaymentGatewayNodeValue (volatile! nil) l_index (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENT))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "initDefault Payment: ") (JR/s (JR/fget this :defaultName))) this "initDefault")))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :defaultName))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_storeName)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :PAYMENTGATEWAYFILEPATHSTRING))
            (vreset! l_abPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget this :SHIPPINGMETHODSFILENAME)))
            (vreset! l_data (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 @l_abPath))
            (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_data))
            (vreset! l_nodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'PaymentGatewaysData "NAME")))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (vreset! l_defaultPaymentGatewayNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :DEFAULT) (JR/invoke @l_node :jm_getChildNodes_0)))
                (vreset! l_defaultPaymentGatewayNodeValue (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_defaultPaymentGatewayNode))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENT))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "DefaultPaymentGatewayNodeValue: ") (JR/s @l_defaultPaymentGatewayNodeValue)) this "initDefault")))
                (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_defaultPaymentGatewayNodeValue))
                    (do
                    (JR/fset this :defaultName @l_defaultPaymentGatewayNodeValue)))))))))
(JR/signature 'PaymentTypeUtil :jm_initDefault_1 "Ljava/lang/String;" 'jm_initDefault_1)

    
(defn jm_getDefault_1 [this p_storeName]
  (let [ l_storeName (volatile! p_storeName)](JR/method
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :PAYMENT))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getDefault")))
        (JR/invoke this :jm_initDefault_1 @l_storeName)
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :defaultName)))
            (do
            (JR/jreturn (JR/invoke this :jm_get_1 (JR/fget this :defaultName)))))
        (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Default: ") (JR/s (JR/fget this :defaultName))))))))
(JR/signature 'PaymentTypeUtil :jm_getDefault_1 "Ljava/lang/String;" 'jm_getDefault_1)

    
(defn jm_isContain_1 [this p_paymentType]
  (let [ l_paymentType (volatile! p_paymentType)]
        (JR/invoke (JR/fget this :paymentTypeVector) :jm_contains_1 @l_paymentType)))
(JR/signature 'PaymentTypeUtil :jm_isContain_1 "Lorg/allbinary/business/user/commerce/money/payment/types/PaymentType;" 'jm_isContain_1)

    
(defn jm_difference_1 [this p_a_PaymentTypeVector]
  (let [ l_a_PaymentTypeVector (volatile! p_a_PaymentTypeVector) l_diff (volatile! nil) l_size (volatile! nil) l_paymentType (volatile! nil) l_i (volatile! nil)]
        (vreset! l_diff (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke (JR/fget this :paymentTypeVector) :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_paymentType (JR/invoke (JR/fget this :paymentTypeVector) :jm_get_1 @l_i))
            (if (not (JR/invoke @l_a_PaymentTypeVector :jm_contains_1 @l_paymentType))
                (do
                (JR/invoke @l_diff :jm_add_1 @l_paymentType)))))
        @l_diff))
(JR/signature 'PaymentTypeUtil :jm_difference_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_difference_1)



