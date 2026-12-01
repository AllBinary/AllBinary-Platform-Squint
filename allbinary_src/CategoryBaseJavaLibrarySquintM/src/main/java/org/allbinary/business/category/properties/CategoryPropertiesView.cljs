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
;; package org.allbinary.business.category.properties

(ns CategoryPropertiesView (:require-macros [JR]))

(JR/register 'CategoryPropertiesView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :categoryPropertiesInterface nil)
  this)

    
(defn jinit_1 [this p_categoryPropertiesInterface]
  (let [ l_categoryPropertiesInterface (volatile! p_categoryPropertiesInterface)]
    nil (jinitfields this)
        (JR/fset this :categoryPropertiesInterface @l_categoryPropertiesInterface))
  this)

(defn jnew_1 [p_categoryPropertiesInterface ]
  (let [o (JR/alloc 'CategoryPropertiesView)] (jinit_1 o p_categoryPropertiesInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_categoryNode (volatile! nil) l_newCategoryNode (volatile! nil)]
        (vreset! l_categoryNode (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME)))
        (vreset! l_newCategoryNode @l_categoryNode)
        (JR/invoke @l_newCategoryNode :jm_setAttribute_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :LABEL) (JR/invoke (JR/fget this :categoryPropertiesInterface) :jm_getValue_0))
        @l_categoryNode))
(JR/signature 'CategoryPropertiesView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



