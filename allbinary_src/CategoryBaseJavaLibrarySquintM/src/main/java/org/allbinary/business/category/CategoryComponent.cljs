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
;; package org.allbinary.business.category

(ns CategoryComponent (:require-macros [JR]))

(JR/register 'CategoryComponent 'CategoryView '[TransformInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NO_TYPE 0)
    (JR/fset this :NO_TYPE 0)
  this)

    
(defn jinit_1 [this p_categoryInterface]
  (let [ l_categoryInterface (volatile! p_categoryInterface)]
        (CategoryView/jinit_1 this @l_categoryInterface) (jinitfields this))
  this)

(defn jnew_1 [p_categoryInterface ]
  (let [o (JR/alloc 'CategoryComponent)] (jinit_1 o p_categoryInterface) o))

    
(defn jm_getTypeId_0 [this]
  (let []
        (JR/fget this :NO_TYPE)))

    
(defn jm_getTransformDocumentInterface_0 [this]
  (let []
        nil))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        nil))

    
(defn jm_setTransformDocumentInterface_1 [this p_viewDocumentInterface]
  (let [ l_viewDocumentInterface (volatile! p_viewDocumentInterface)]
        nil))
(JR/signature 'CategoryComponent :jm_setTransformDocumentInterface_1 "Lorg/allbinary/logic/visual/transform/data/TransformDocumentInterface;" 'jm_setTransformDocumentInterface_1)

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_document (volatile! nil)]
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
        (JR/invoke @l_document :jm_appendChild_1 (JR/invoke (CategoryView/jnew_1 (JR/invoke this :jm_getCategoryInterface_0)) :jm_toXmlNode_1 @l_document))
        @l_document))

    
(defn jm_view_0 [this]
  (let []
        nil))



