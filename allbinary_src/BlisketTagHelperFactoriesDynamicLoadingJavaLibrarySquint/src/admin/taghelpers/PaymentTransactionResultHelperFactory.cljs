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
;; package admin.taghelpers

(ns PaymentTransactionResultHelperFactory (:require-macros [JR]))

(JR/register 'PaymentTransactionResultHelperFactory nil '[TagHelperFactoryInterface])

(def jsv_CLASSNAME (atom nil))
(def jsv_FACTORYNAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASSNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASSNAME)
(defn jstatic_set_CLASSNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASSNAME v))
(defn jstatic_FACTORYNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FACTORYNAME)
(defn jstatic_set_FACTORYNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FACTORYNAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASSNAME "admin.taghelpers.PaymentTransactionResultHelper")
    (reset! jsv_FACTORYNAME "PaymentTransactionResultFactory")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentTransactionResultHelperFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
        (JR/scall 'HelperFactory :jm_getInstance_4 (PaymentTransactionResultHelperFactory/jstatic_FACTORYNAME) (PaymentTransactionResultHelperFactory/jstatic_CLASSNAME) @l_hashMap @l_pageContext)))
(JR/signature 'PaymentTransactionResultHelperFactory :jm_getInstance_2 "Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_2)



