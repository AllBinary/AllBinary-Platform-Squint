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
;; package org.allbinary.business.category.properties.root

(ns RootCategoryPropertiesAbstract (:require-macros [JR]))

(JR/register 'RootCategoryPropertiesAbstract nil '[RootCategoryPropertiesInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :category nil)
  (JR/fdefault this :fileName nil)
    (JR/fset this :category (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ROOTCATEGORY))
    (JR/fset this :fileName (str (JR/s (str (JR/s (JR/fget this :category)) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)))) (JR/s (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :UNCRYPTED_EXTENSION))))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'RootCategoryPropertiesAbstract)] (jinit_0 o) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getValue_0)))

    
(defn jm_getValue_0 [this]
  (let []
        (JR/fget this :category)))

    
(defn jm_setValue_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/jthrow (JR/jvm-new java.lang.Exception "No Value Allowed"))))
(JR/signature 'RootCategoryPropertiesAbstract :jm_setValue_1 "Ljava/lang/String;" 'jm_setValue_1)

    
(defn jm_setRootFilePath_1_oLorg_allbinary_logic_io_path_AbPath_ [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'RootCategoryPropertiesAbstract :jm_setRootFilePath_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_setRootFilePath_1_oLorg_allbinary_logic_io_path_AbPath_)

(declare jm_setRootFilePath_1_oLorg_allbinary_logic_io_path_AbPath_ jm_setRootFilePath_1_oLjava_lang_String_)
(defn jm_setRootFilePath_1 [& jargs]
  (JR/overload "jm_setRootFilePath_1" [["Lorg/allbinary/logic/io/path/AbPath;" jm_setRootFilePath_1_oLorg_allbinary_logic_io_path_AbPath_]["Ljava/lang/String;" jm_setRootFilePath_1_oLjava_lang_String_]] (rest jargs) jargs))

    
(defn jm_setRootFilePath_1_oLjava_lang_String_ [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/jthrow (JR/jvm-new java.lang.Exception "No Value Allowed"))))
(JR/signature 'RootCategoryPropertiesAbstract :jm_setRootFilePath_1 "Ljava/lang/String;" 'jm_setRootFilePath_1_oLjava_lang_String_)

    
(defn jm_getRootFilePath_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception "No Value Allowed"))))

    
(defn jm_isRealRoot_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception "No A Real Root"))))

    
(defn jm_isRoot_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception "Root but not implemented"))))

    
(defn jm_getWebAppPath_1 [this p_categoryHierarchyInterface]
  (let [ l_categoryHierarchyInterface (volatile! p_categoryHierarchyInterface)]
        (JR/jthrow (JR/jvm-new java.lang.Exception "Not Root"))))
(JR/signature 'RootCategoryPropertiesAbstract :jm_getWebAppPath_1 "Lorg/allbinary/business/category/hierarchy/CategoryHierarchyInterface;" 'jm_getWebAppPath_1)

    
(defn jm_getPath_1 [this p_categoryHierarchyInterface]
  (let [ l_categoryHierarchyInterface (volatile! p_categoryHierarchyInterface)]
        (JR/scall 'AbPath :jm_createAbPath_0)))
(JR/signature 'RootCategoryPropertiesAbstract :jm_getPath_1 "Lorg/allbinary/business/category/hierarchy/CategoryHierarchyInterface;" 'jm_getPath_1)

    
(defn jm_getFileName_0 [this]
  (let []
        (JR/fget this :fileName)))

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_toHashMap_0 [this]
  (let [ l_categoryHashMap (volatile! nil)]
        (vreset! l_categoryHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_categoryHashMap :jm_put_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME) (JR/fget this :category))
        @l_categoryHashMap))

    
(defn jm_toVector_0 [this]
  (let [ l_categoryVector (volatile! nil)]
        (vreset! l_categoryVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_categoryVector :jm_add_1 (JR/fget this :category))
        @l_categoryVector))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'RootCategoryPropertiesAbstract :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        nil))



