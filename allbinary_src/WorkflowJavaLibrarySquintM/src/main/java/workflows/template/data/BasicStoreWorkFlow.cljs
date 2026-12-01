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
;; package workflows.template.data

(ns BasicStoreWorkFlow (:require-macros [JR]))

(JR/register 'BasicStoreWorkFlow 'BasicWorkFlow '[StoreWorkFlowInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (BasicWorkFlow/jinit_2 this @l_propertiesHashMap @l_pageContext) (jinitfields this))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'BasicStoreWorkFlow)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))))



