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
;; package org.allbinary.business.user.commerce.shipping

(ns ShippingMethods (:require-macros [JR]))

(JR/register 'ShippingMethods nil '[ShippingMethodsInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :shippingVector nil)
  (JR/fdefault this :defaultShippingMethodInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_abeClientInformation p_storeFrontInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_storeFrontInterface (volatile! p_storeFrontInterface)]
    nil (jinitfields this)
        (JR/fset this :defaultShippingMethodInterface (JR/invoke (ShippingMethodsFactory/jnew_2 @l_abeClientInformation @l_storeFrontInterface) :jm_getDefaultInstance_0))
        (JR/fset this :shippingVector (JR/invoke (ShippingMethodsFactory/jnew_2 @l_abeClientInformation @l_storeFrontInterface) :jm_getInstance_0)))
  this)

(defn jnew_2 [p_abeClientInformation p_storeFrontInterface ]
  (let [o (JR/alloc 'ShippingMethods)] (jinit_2 o p_abeClientInformation p_storeFrontInterface) o))

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :shippingVector)))

    
(defn jm_getShippingInterface_1 [this p_name]
  (let [ l_name (volatile! p_name) l_shipping (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_error (volatile! nil)](JR/method
        (vreset! l_shipping nil)
        (vreset! l_size (JR/invoke (JR/fget this :shippingVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_shipping (JR/invoke (JR/fget this :shippingVector) :jm_get_1 @l_index))
            (if (== (JR/invoke @l_name :jm_compareTo_1 (JR/invoke @l_shipping :jm_getName_0)) 0)
                (do
                (JR/jreturn @l_shipping)))))
        (vreset! l_error (str (JR/s "Error Finding Shipping: ") (JR/s @l_name)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SHIPPINGERROR))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getShippingInterface(String name)")))
        (JR/jthrow (JR/jvm-new java.lang.Exception @l_error)))))
(JR/signature 'ShippingMethods :jm_getShippingInterface_1 "Ljava/lang/String;" 'jm_getShippingInterface_1)

    
(defn jm_getDefault_0 [this]
  (let []
        (JR/fget this :defaultShippingMethodInterface)))



