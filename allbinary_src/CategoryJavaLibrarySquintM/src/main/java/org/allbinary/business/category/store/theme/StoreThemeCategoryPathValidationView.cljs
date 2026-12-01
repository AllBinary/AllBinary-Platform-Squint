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
;; package org.allbinary.business.category.store.theme

(ns StoreThemeCategoryPathValidationView (:require-macros [JR]))

(JR/register 'StoreThemeCategoryPathValidationView 'StoreThemeCategoryPathView '[ValidationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_categoryInterface]
  (let [ l_categoryInterface (volatile! p_categoryInterface)]
        (StoreThemeCategoryPathView/jinit_1 this @l_categoryInterface) (jinitfields this))
  this)

(defn jnew_1 [p_categoryInterface ]
  (let [o (JR/alloc 'StoreThemeCategoryPathValidationView)] (jinit_1 o p_categoryInterface) o))

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'StoreThemeCategoryPathValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        "Error"))



