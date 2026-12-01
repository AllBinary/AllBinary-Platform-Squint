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

(ns StoreThemeCategoryView (:require-macros [JR]))

(JR/register 'StoreThemeCategoryView 'CategoryView '[DomNodeInterface])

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
        (CategoryView/jinit_1 this @l_categoryInterface) (jinitfields this))
  this)

(defn jnew_1 [p_categoryInterface ]
  (let [o (JR/alloc 'StoreThemeCategoryView)] (jinit_1 o p_categoryInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_storeThemeCategoryInterface (volatile! nil) l_themeValidationArray (volatile! nil) l_size (volatile! nil) l_themeValidation (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/invoke-super 'CategoryView this :jm_toXmlNode_1 @l_document))
        (vreset! l_storeThemeCategoryInterface (JR/invoke this :jm_getCategoryInterface_0))
        (vreset! l_themeValidationArray (JR/invoke (JR/invoke @l_storeThemeCategoryInterface :jm_getThemes_0) :jm_toArray_0))
        (java.util.Arrays/sort @l_themeValidationArray (ThemeComparator/jnew_0))
        (vreset! l_size (JR/alen @l_themeValidationArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_themeValidation (JR/aget* @l_themeValidationArray @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_themeValidation :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'StoreThemeCategoryView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



