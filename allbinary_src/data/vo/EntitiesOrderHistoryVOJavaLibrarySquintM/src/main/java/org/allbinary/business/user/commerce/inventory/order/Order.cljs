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
;; package org.allbinary.business.user.commerce.inventory.order

(ns Order (:require-macros [JR]))

(JR/register 'Order nil '[OrderInterface java.io.Serializable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :basket nil)
  (JR/fdefault this :paymentMethod nil)
  (JR/fdefault this :shippingType nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :special nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :userComment nil)
  (JR/fdefault this :userCancelComment nil)
  (JR/fdefault this :storeComment nil)
  (JR/fdefault this :storeCancelComment nil)
  this)

    
(defn jinit_1 [this p_basket]
  (let [ l_basket (volatile! p_basket)]
    nil (jinitfields this)
        (JR/fset this :basket @l_basket)
        (JR/fset this :id nil)
        (JR/fset this :shippingType (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
  this)

(defn jnew_1 [p_basket ]
  (let [o (JR/alloc 'Order)] (jinit_1 o p_basket) o))

    
(defn jinit_6 [this p_storeName p_basket p_id p_shippingType p_special p_paymentMethod]
  (let [ l_storeName (volatile! p_storeName) l_basket (volatile! p_basket) l_id (volatile! p_id) l_shippingType (volatile! p_shippingType) l_special (volatile! p_special) l_paymentMethod (volatile! p_paymentMethod)]
    nil (jinitfields this)
        (JR/fset this :storeName @l_storeName)
        (JR/fset this :basket @l_basket)
        (JR/fset this :id @l_id)
        (JR/fset this :shippingType @l_shippingType)
        (JR/fset this :special @l_special)
        (JR/fset this :paymentMethod @l_paymentMethod))
  this)

(defn jnew_6 [p_storeName p_basket p_id p_shippingType p_special p_paymentMethod ]
  (let [o (JR/alloc 'Order)] (jinit_6 o p_storeName p_basket p_id p_shippingType p_special p_paymentMethod) o))

    
(defn jm_isIdValid_0 [this]
  (let [](JR/method
        (if (or (or (or (nil? (JR/invoke this :jm_getId_0)) (== (JR/invoke (JR/invoke this :jm_getId_0) :jm_compareTo_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) 0)) (> (JR/slength (JR/invoke this :jm_getId_0)) (JR/sget 'OrderHistoryData "MAXIDLEN"))) (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 (JR/invoke this :jm_getId_0))))
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_getIdValidationInfo_0 [this]
  (let [ l_EMPTY_STRING (volatile! nil)](JR/method
        (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (if (or (or (or (nil? (JR/invoke this :jm_getId_0)) (== (JR/invoke (JR/invoke this :jm_getId_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (> (JR/slength (JR/invoke this :jm_getId_0)) (JR/sget 'OrderHistoryData "MAXIDLEN"))) (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 (JR/invoke this :jm_getId_0))))
            (do
            (JR/jreturn (str (JR/s (str (JR/s "Please enter a valid order Id < ") (JR/s (JR/sget 'OrderHistoryData "MAXIDLEN")))) (JR/s " digits in length.<br>")))))
        @l_EMPTY_STRING)))

    
(defn jm_setShippingMethod_1 [this p_shippingType]
  (let [ l_shippingType (volatile! p_shippingType)]
        (JR/fset this :shippingType @l_shippingType)))
(JR/signature 'Order :jm_setShippingMethod_1 "Ljava/lang/String;" 'jm_setShippingMethod_1)

    
(defn jm_setPaymentMethod_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :paymentMethod @l_value)))
(JR/signature 'Order :jm_setPaymentMethod_1 "Ljava/lang/String;" 'jm_setPaymentMethod_1)

    
(defn jm_setSpecial_1 [this p_special]
  (let [ l_special (volatile! p_special)]
        (JR/fset this :special @l_special)))
(JR/signature 'Order :jm_setSpecial_1 "Ljava/lang/String;" 'jm_setSpecial_1)

    
(defn jm_setId_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :id @l_value)))
(JR/signature 'Order :jm_setId_1 "Ljava/lang/String;" 'jm_setId_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeName @l_value)))
(JR/signature 'Order :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_setUserComments_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userComment @l_value)))
(JR/signature 'Order :jm_setUserComments_1 "Ljava/lang/String;" 'jm_setUserComments_1)

    
(defn jm_setUserCancelComments_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userCancelComment @l_value)))
(JR/signature 'Order :jm_setUserCancelComments_1 "Ljava/lang/String;" 'jm_setUserCancelComments_1)

    
(defn jm_setStoreComments_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeComment @l_value)))
(JR/signature 'Order :jm_setStoreComments_1 "Ljava/lang/String;" 'jm_setStoreComments_1)

    
(defn jm_setStoreCancelComments_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeCancelComment @l_value)))
(JR/signature 'Order :jm_setStoreCancelComments_1 "Ljava/lang/String;" 'jm_setStoreCancelComments_1)

    
(defn jm_getBasket_0 [this]
  (let []
        (JR/fget this :basket)))

    
(defn jm_getShippingMethod_0 [this]
  (let []
        (JR/fget this :shippingType)))

    
(defn jm_getPaymentMethod_0 [this]
  (let []
        (JR/fget this :paymentMethod)))

    
(defn jm_getSpecial_0 [this]
  (let []
        (JR/fget this :special)))

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/fget this :storeName)))

    
(defn jm_getUserComments_0 [this]
  (let []
        (JR/fget this :userComment)))

    
(defn jm_getUserCancelComments_0 [this]
  (let []
        (JR/fget this :userCancelComment)))

    
(defn jm_getStoreComments_0 [this]
  (let []
        (JR/fget this :storeComment)))

    
(defn jm_getStoreCancelComments_0 [this]
  (let []
        (JR/fget this :storeCancelComment)))

    
(defn jm_reviewOrder_1 [this p_paymentMethod]
  (let [ l_paymentMethod (volatile! p_paymentMethod)]
        "Create your own Order.reviewOrder"))
(JR/signature 'Order :jm_reviewOrder_1 "Ljava/lang/String;" 'jm_reviewOrder_1)

    
(defn jm_viewOrder_1 [this p_paymentMethod]
  (let [ l_paymentMethod (volatile! p_paymentMethod)]
        "Create your own Order.viewOrder"))
(JR/signature 'Order :jm_viewOrder_1 "Ljava/lang/String;" 'jm_viewOrder_1)

    
(defn jm_emailOrder_3 [this p_userName p_paymentMethod p_storeFrontInterface]
  (let [ l_userName (volatile! p_userName) l_paymentMethod (volatile! p_paymentMethod) l_storeFrontInterface (volatile! p_storeFrontInterface)]
        "Create your own Order.emailOrder"))
(JR/signature 'Order :jm_emailOrder_3 "Ljava/lang/String;Ljava/lang/String;Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_emailOrder_3)

    
(defn jm_toHashMapOrder_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'PaymentData "METHOD") (JR/fget this :paymentMethod))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ShippingMethodData "NAME") (JR/fget this :shippingType))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/fget this :storeName))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :SPECIAL) (JR/fget this :special))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderData "ID") (JR/fget this :id))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderData "CUSTOMERCOMMENT") (JR/fget this :userComment))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderData "CUSTOMERCANCELCOMMENT") (JR/fget this :userCancelComment))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderData "STORECOMMENT") (JR/fget this :storeComment))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'OrderData "STORECANCELCOMMENT") (JR/fget this :storeCancelComment))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_keySet (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_node (volatile! nil) l_name (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMapOrder_0))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keyArray))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'OrderData "ORDER")))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_name (JR/aget* @l_keyArray @l_i))
            (vreset! l_value (JR/invoke @l_hashMap :jm_get_1 @l_name))
            (vreset! l_value (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 @l_value))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_name @l_value))))
        @l_node))
(JR/signature 'Order :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



