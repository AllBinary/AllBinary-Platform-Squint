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

(ns StoreThemeCategoriesView (:require-macros [JR]))

(JR/register 'StoreThemeCategoriesView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :categoryInterface nil)
  this)

    
(defn jinit_1 [this p_categoryInterface]
  (let [ l_categoryInterface (volatile! p_categoryInterface)]
    nil (jinitfields this)
        (JR/fset this :categoryInterface @l_categoryInterface))
  this)

(defn jnew_1 [p_categoryInterface ]
  (let [o (JR/alloc 'StoreThemeCategoriesView)] (jinit_1 o p_categoryInterface) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_childArray (volatile! nil) l_size (volatile! nil) l_childCategoryInterface (volatile! nil) l_childCategoryNode (volatile! nil) l_i (volatile! nil)]
        (vreset! l_node (JR/invoke (StoreThemeCategoryView/jnew_1 (JR/fget this :categoryInterface)) :jm_toXmlNode_1 @l_document))
        (vreset! l_childArray (JR/invoke (JR/invoke (JR/fget this :categoryInterface) :jm_getChildNodes_0) :jm_toArray_0))
        (vreset! l_size (JR/alen @l_childArray))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_childCategoryInterface (JR/aget* @l_childArray @l_i))
            (vreset! l_childCategoryNode (JR/invoke (StoreThemeCategoriesView/jnew_1 @l_childCategoryInterface) :jm_toXmlNode_1 @l_document))
            (JR/invoke @l_node :jm_appendChild_1 @l_childCategoryNode)))
        @l_node))
(JR/signature 'StoreThemeCategoriesView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



