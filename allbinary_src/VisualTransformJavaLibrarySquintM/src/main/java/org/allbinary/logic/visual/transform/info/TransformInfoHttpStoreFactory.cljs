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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfoHttpStoreFactory (:require-macros [JR]))

(JR/register 'TransformInfoHttpStoreFactory nil '[TransformInfoFactoryInterface])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TransformInfoHttpStoreFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TransformInfoHttpStoreFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TransformInfoHttpStoreFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [this p_databaseHashMap p_propertiesHashMap p_pageContext]
  (let [ l_databaseHashMap (volatile! p_databaseHashMap) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (TransformInfoHttpStore/jnew_3 @l_databaseHashMap @l_propertiesHashMap @l_pageContext)))
(JR/signature 'TransformInfoHttpStoreFactory :jm_getInstance_3 "Ljava/util/HashMap;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" 'jm_getInstance_3)



