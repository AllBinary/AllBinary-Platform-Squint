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
;; package org.allbinary.business.category.properties.root.store

(ns RootStoreCategoryProperties (:require-macros [JR]))

(JR/register 'RootStoreCategoryProperties nil '[RootCategoryPropertiesInterface CategoryPropertiesInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :pathData nil)
  (JR/fdefault this :fileAbPath nil)
  (JR/fdefault this :abPath nil)
  (JR/fdefault this :category nil)
  (JR/fdefault this :isRealRoot false)
  (JR/fdefault this :webAppAbPath nil)
  (JR/fdefault this :transformInfoInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :pathData (JR/scall 'AbPathData :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :abPath (JR/scall 'AbPath :jm_createAbPath_0))
        (JR/fset this :category (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ROOTCATEGORY))
        (JR/fset this :isRealRoot true)
        (JR/invoke this :jm_initPath_0)
        (JR/invoke this :jm_log_0))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'RootStoreCategoryProperties)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ [this p_transformInfoInterface p_categoryAbPath]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_categoryAbPath (volatile! p_categoryAbPath)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :abPath @l_categoryAbPath)
        (JR/fset this :category (JR/invoke (JR/fget this :pathData) :jm_getNameFromPath_1 (JR/to-string-of @l_categoryAbPath)))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :category))
            (do
            (JR/fset this :isRealRoot true)
            (JR/fset this :category (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ROOTCATEGORY))))
        (JR/invoke this :jm_initPath_0)
        (JR/invoke this :jm_log_0))
  this)

(declare jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_ jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Node;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/util/HashMap;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_2 [p_transformInfoInterface p_categoryAbPath ]
  (let [o (JR/alloc 'RootStoreCategoryProperties)] (jinit_2 o p_transformInfoInterface p_categoryAbPath) o))

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_ [this p_transformInfoInterface p_node]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_node (volatile! p_node) l_categoryPath (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (vreset! l_categoryPath (JR/scall 'CategoryUtil :jm_getNameFromNode_1 @l_node))
        (JR/fset this :abPath (AbPath/jnew_2 @l_categoryPath (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/fset this :category (JR/invoke (JR/fget this :pathData) :jm_getNameFromPath_1 @l_categoryPath))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :category))
            (do
            (JR/fset this :isRealRoot true)
            (JR/fset this :category (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ROOTCATEGORY))))
        (JR/invoke this :jm_initPath_0)
        (JR/invoke this :jm_log_0))
  this)

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_ [this p_transformInfoInterface p_categoryPropertiesHashMap]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap) l_categoryPath (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (vreset! l_categoryPath (JR/new-string (JR/invoke @l_categoryPropertiesHashMap :jm_get_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME))))
        (JR/fset this :abPath (AbPath/jnew_2 @l_categoryPath (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/fset this :category (JR/invoke (JR/fget this :pathData) :jm_getNameFromPath_1 @l_categoryPath))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :category))
            (do
            (JR/fset this :isRealRoot true)
            (JR/fset this :category (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ROOTCATEGORY))))
        (JR/invoke this :jm_initPath_0)
        (JR/invoke this :jm_log_0))
  this)

    
(defn jm_initPath_0 [this]
  (let [ l_transformInfoHttpStoreInterface (volatile! nil) l_storeFrontInterface (volatile! nil) l_postPath (volatile! nil) l_httpServletRequest (volatile! nil)]
        (vreset! l_transformInfoHttpStoreInterface (JR/fget this :transformInfoInterface))
        (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke @l_transformInfoHttpStoreInterface :jm_getStoreName_0)))
        (vreset! l_postPath (str (JR/s (JR/invoke @l_storeFrontInterface :jm_getCurrentHostNamePath_0)) (JR/s (JR/invoke @l_storeFrontInterface :jm_getCategoryPath_0))))
        (vreset! l_httpServletRequest (JR/invoke (JR/invoke @l_transformInfoHttpStoreInterface :jm_getPageContext_0) :jm_getRequest_0))
        (JR/fset this :webAppAbPath (AbPath/jnew_2 (str (JR/s (JR/invoke @l_httpServletRequest :jm_getContextPath_0)) (JR/s @l_postPath)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke this :jm_setRootFilePath_1 (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s @l_postPath)) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))

    
(defn jm_isRealRoot_0 [this]
  (let []
        (JR/fget this :isRealRoot)))

    
(defn jm_isRoot_0 [this]
  (let []
        true))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke this :jm_getValue_0)))

    
(defn jm_setPath_1 [this p_path]
  (let [ l_path (volatile! p_path)]
        (JR/fset this :abPath @l_path)))
(JR/signature 'RootStoreCategoryProperties :jm_setPath_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_setPath_1)

    
(defn jm_setRootFilePath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :fileAbPath @l_value)))
(JR/signature 'RootStoreCategoryProperties :jm_setRootFilePath_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_setRootFilePath_1)

    
(defn jm_getRootFilePath_0 [this]
  (let []
        (JR/fget this :fileAbPath)))

    
(defn jm_getValue_0 [this]
  (let []
        (JR/fget this :category)))

    
(defn jm_getWebAppPath_0 [this]
  (let []
        (JR/fget this :webAppAbPath)))

    
(defn jm_getPath_1 [this p_categoryHierarchyInterface]
  (let [ l_categoryHierarchyInterface (volatile! p_categoryHierarchyInterface)]
        (JR/fget this :abPath)))
(JR/signature 'RootStoreCategoryProperties :jm_getPath_1 "Lorg/allbinary/business/category/hierarchy/CategoryHierarchyInterface;" 'jm_getPath_1)

    
(defn jm_getFileName_0 [this]
  (let []
        (str (JR/s (str (JR/s (JR/invoke this :jm_getValue_0)) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP)))) (JR/s (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :UNCRYPTED_EXTENSION)))))

    
(defn jm_setValue_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :category @l_value)))
(JR/signature 'RootStoreCategoryProperties :jm_setValue_1 "Ljava/lang/String;" 'jm_setValue_1)

    
(defn jm_isValid_0 [this]
  (let []
        true))

    
(defn jm_toHashMap_0 [this]
  (let [ l_categoryHashMap (volatile! nil)]
        (vreset! l_categoryHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_categoryHashMap :jm_put_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME) (JR/invoke this :jm_getValue_0))
        @l_categoryHashMap))

    
(defn jm_toVector_0 [this]
  (let [ l_categoryVector (volatile! nil)]
        (vreset! l_categoryVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_categoryVector :jm_add_1 (JR/invoke this :jm_getValue_0))
        @l_categoryVector))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'RootStoreCategoryProperties :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        nil))

    
(defn jm_log_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "filePath = ") :jm_append_1 (JR/to-string-of (JR/fget this :fileAbPath))) :jm_append_1 "\npath = ") :jm_append_1 (JR/to-string-of (JR/fget this :abPath))) :jm_append_1 "\ncategory = ") :jm_append_1 (JR/fget this :category))) this "log()")))))



