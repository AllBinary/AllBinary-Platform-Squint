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

(ns CategoryView (:require-macros [JR]))

(JR/register 'CategoryView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :categoryInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_categoryInterface]
  (let [ l_categoryInterface (volatile! p_categoryInterface)]
    nil (jinitfields this)
        (JR/fset this :categoryInterface @l_categoryInterface))
  this)

(defn jnew_1 [p_categoryInterface ]
  (let [o (JR/alloc 'CategoryView)] (jinit_1 o p_categoryInterface) o))

    
(defn jm_getCategoryInterface_0 [this]
  (let []
        (JR/fget this :categoryInterface)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_childCategoryVector (volatile! nil) l_size (volatile! nil) l_anyType (volatile! nil) l_categoryPropertiesInterface (volatile! nil) l_isImpl (volatile! nil) l_categoryInterface (volatile! nil) l_childCategoryNode (volatile! nil) l_i (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME)))
        (vreset! l_childCategoryVector (JR/invoke (JR/fget this :categoryInterface) :jm_getChildNodes_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Children: ") (JR/s (JR/invoke @l_childCategoryVector :jm_size_0))) this "toXmlNode")))
        (vreset! l_size (JR/invoke @l_childCategoryVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_anyType (JR/invoke @l_childCategoryVector :jm_get_1 @l_i))
            (vreset! l_categoryPropertiesInterface nil)
            (if (JR/scall 'InterfaceUtil :jm_isImplemented_2 "CategoryPropertiesInterface" @l_anyType)
                (do
                (vreset! l_categoryPropertiesInterface @l_anyType))
                (if (JR/scall 'InterfaceUtil :jm_isImplemented_2 "CategoryInterface" @l_anyType)
                (do
                (vreset! l_categoryInterface @l_anyType)
                (vreset! l_categoryPropertiesInterface (JR/invoke @l_categoryInterface :jm_getProperties_0)))
                (do
                (vreset! l_isImpl (JR/scall 'InterfaceUtil :jm_viewAll_2 (JR/class-name @l_anyType) (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE)))
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s (str (JR/s "CategoryView found unknown object.\n") (JR/s "Show Testing:"))) (JR/s @l_isImpl)))))))
            (vreset! l_childCategoryNode (JR/invoke (CategoryPropertiesView/jnew_1 @l_categoryPropertiesInterface) :jm_toXmlNode_1 @l_document))
            (JR/invoke @l_node :jm_appendChild_1 @l_childCategoryNode)))
        @l_node))
(JR/signature 'CategoryView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



