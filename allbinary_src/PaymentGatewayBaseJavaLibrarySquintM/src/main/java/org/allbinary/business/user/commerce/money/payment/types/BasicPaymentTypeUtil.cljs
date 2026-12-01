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

(ns BasicPaymentTypeUtil (:require-macros [JR]))

(JR/register 'BasicPaymentTypeUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicPaymentTypeUtil/jnew_0))
    (let []
        nil)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :paymentTypeVector nil)
    (JR/fset this :paymentTypeVector (BasicArrayListD/jnew_0))
  this)

    
    
(defn jm_getInstance_0 []
  (let [this nil]
        (BasicPaymentTypeUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicPaymentTypeUtil)] (jinit_0 o) o))

    
(defn jm_add_1 [this p_paymentType]
  (let [ l_paymentType (volatile! p_paymentType)]
        (JR/invoke (JR/fget this :paymentTypeVector) :jm_add_1 @l_paymentType)))
(JR/signature 'BasicPaymentTypeUtil :jm_add_1 "Lorg/allbinary/business/user/commerce/money/payment/types/BasicPaymentType;" 'jm_add_1)

    
(defn jm_get_1 [this p_paymentTypeString]
  (let [ l_paymentTypeString (volatile! p_paymentTypeString) l_size (volatile! nil) l_paymentType (volatile! nil) l_i (volatile! nil)](JR/method
        (vreset! l_size (JR/invoke (JR/fget this :paymentTypeVector) :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_paymentType (JR/invoke (JR/fget this :paymentTypeVector) :jm_get_1 @l_i))
            (if (== (JR/invoke (JR/invoke @l_paymentType :jm_getName_0) :jm_compareTo_1 @l_paymentTypeString) 0)
                (do
                (JR/jreturn @l_paymentType)))))
        (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Unknown PaymentType: ") (JR/s @l_paymentTypeString)))))))
(JR/signature 'BasicPaymentTypeUtil :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_isContain_1 [this p_paymentType]
  (let [ l_paymentType (volatile! p_paymentType)]
        (JR/invoke (JR/fget this :paymentTypeVector) :jm_contains_1 @l_paymentType)))
(JR/signature 'BasicPaymentTypeUtil :jm_isContain_1 "Lorg/allbinary/business/user/commerce/money/payment/types/BasicPaymentType;" 'jm_isContain_1)

    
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
(JR/signature 'BasicPaymentTypeUtil :jm_difference_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_difference_1)



