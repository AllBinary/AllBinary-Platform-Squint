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

(ns CategoryProperties (:require-macros [JR]))

(JR/register 'CategoryProperties nil '[CategoryPropertiesInterface])

(def jsv_MAXDEPTH (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAXDEPTH [] (JR/ensure-init jclinit-state jclinit) @jsv_MAXDEPTH)
(defn jstatic_set_MAXDEPTH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAXDEPTH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAXDEPTH 100)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :category nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/fset this :category @l_name))
  this)

(declare jinit_1_oLjava_lang_String_ jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'CategoryProperties)] (jinit_1 o p_name) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node)]
    nil (jinitfields this)
        (JR/fset this :category (JR/scall 'CategoryUtil :jm_getNameFromNode_1 @l_node)))
  this)

    
(defn jinit_1_oLjava_util_HashMap_ [this p_categoryPropertiesHashMap]
  (let [ l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap)]
    nil (jinitfields this)
        (JR/fset this :category (JR/new-string (JR/invoke @l_categoryPropertiesHashMap :jm_get_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME)))))
  this)

    
(defn jm_isRealRoot_0 [this]
  (let []
        false))

    
(defn jm_isRoot_0 [this]
  (let []
        false))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getValue_0)))

    
(defn jm_getValue_0 [this]
  (let []
        (JR/fget this :category)))

    
(defn jm_getPath_1 [this p_categoryHierarchyInterface]
  (let [ l_categoryHierarchyInterface (volatile! p_categoryHierarchyInterface) l_abPathData (volatile! nil) l_pathStringBuffer (volatile! nil) l_list (volatile! nil) l_nextParentCategoryInterface (volatile! nil) l_depthIndex (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_abPathData (JR/scall 'AbPathData :jm_getInstance_0))
        (vreset! l_pathStringBuffer (StringMaker/jnew_0))
        (vreset! l_list (BasicArrayListD/jnew_0))
        (vreset! l_nextParentCategoryInterface (JR/invoke @l_categoryHierarchyInterface :jm_getParent_0))
        (if (not (JR/eq this (JR/invoke @l_nextParentCategoryInterface :jm_getProperties_0)))
            (do
            (vreset! l_depthIndex 0)
            (JR/jwhile true false (some? @l_nextParentCategoryInterface)
                (if (JR/invoke (JR/invoke @l_nextParentCategoryInterface :jm_getProperties_0) :jm_isRealRoot_0)
                    (do
                    (JR/jbreak)))
                (if (JR/invoke (JR/invoke @l_nextParentCategoryInterface :jm_getProperties_0) :jm_isRoot_0)
                    (do
                    (JR/invoke @l_list :jm_addAt_2 0 (JR/to-string-of (JR/invoke @l_nextParentCategoryInterface :jm_getPath_0))))
                    (do
                    (JR/invoke @l_pathStringBuffer :jm_delete_2 0 (JR/invoke @l_pathStringBuffer :jm_length_0))
                    (JR/invoke @l_list :jm_addAt_2 0 (JR/to-string-of (JR/invoke (JR/invoke @l_pathStringBuffer :jm_append_1 (JR/fget @l_abPathData :SEPARATOR)) :jm_append_1 (JR/invoke (JR/invoke @l_nextParentCategoryInterface :jm_getProperties_0) :jm_getValue_0))))))
                (if (JR/eq @l_nextParentCategoryInterface (JR/invoke (JR/invoke @l_nextParentCategoryInterface :jm_getHierarchy_0) :jm_getParent_0))
                    (do
                    (JR/jbreak)))
                (vreset! l_nextParentCategoryInterface (JR/invoke (JR/invoke @l_nextParentCategoryInterface :jm_getHierarchy_0) :jm_getParent_0))
                (JR/vinc l_depthIndex 1 :int false)
                (if (> @l_depthIndex (CategoryProperties/jstatic_MAXDEPTH))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Probably Major Error")))))))
        (JR/invoke @l_pathStringBuffer :jm_delete_2 0 (JR/invoke @l_pathStringBuffer :jm_length_0))
        (JR/invoke (JR/invoke @l_pathStringBuffer :jm_append_1 (JR/fget @l_abPathData :SEPARATOR)) :jm_append_1 (JR/invoke this :jm_getValue_0))
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_pathStringBuffer :jm_append_1 (JR/invoke @l_list :jm_get_1 @l_index))))
        (JR/invoke @l_pathStringBuffer :jm_append_1 (JR/fget @l_abPathData :SEPARATOR))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "path = ") (JR/s (JR/to-string-of @l_pathStringBuffer))) this "getPath")))
        (AbPath/jnew_2 (JR/to-string-of @l_pathStringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
(JR/signature 'CategoryProperties :jm_getPath_1 "Lorg/allbinary/business/category/hierarchy/CategoryHierarchyInterface;" 'jm_getPath_1)

    
(defn jm_getFileName_0 [this]
  (let []
        (str (JR/s (str (JR/s (JR/invoke this :jm_getValue_0)) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)))) (JR/s (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :UNCRYPTED_EXTENSION)))))

    
(defn jm_getWebAppPath_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.Exception "Not Root"))))

    
(defn jm_setValue_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :category @l_value)))
(JR/signature 'CategoryProperties :jm_setValue_1 "Ljava/lang/String;" 'jm_setValue_1)

    
(defn jm_isValid_0 [this]
  (let [ l_returnBoolean (volatile! nil)]
        (vreset! l_returnBoolean false)
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 (JR/fget this :category) 1 (JR/sget 'AbSqlData "MAXSTRING"))
            (do
            (vreset! l_returnBoolean true)))
        @l_returnBoolean))

    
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
(JR/signature 'CategoryProperties :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        nil))



