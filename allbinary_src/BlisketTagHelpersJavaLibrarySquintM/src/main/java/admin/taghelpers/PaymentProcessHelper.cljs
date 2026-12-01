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

(ns PaymentProcessHelper (:require-macros [JR]))

(JR/register 'PaymentProcessHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :paymentProcessorComponent nil)
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_transformInfoInterface (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (vreset! l_transformInfoInterface (JR/scall 'TransformInfoHttpFactory :jm_getInstance_2 @l_propertiesHashMap @l_pageContext))
        (JR/fset this :paymentProcessorComponent (PaymentProcessorComponent/jnew_1 @l_transformInfoInterface)))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'PaymentProcessHelper)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (JR/fget this :paymentProcessorComponent) :jm_view_0)))



