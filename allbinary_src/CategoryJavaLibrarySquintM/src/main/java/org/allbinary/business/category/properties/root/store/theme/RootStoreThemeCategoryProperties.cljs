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
;; package org.allbinary.business.category.properties.root.store.theme

(ns RootStoreThemeCategoryProperties (:require-macros [JR]))

(JR/register 'RootStoreThemeCategoryProperties 'RootStoreCategoryProperties '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (RootStoreCategoryProperties/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'RootStoreThemeCategoryProperties)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ [this p_transformInfoInterface p_abPath]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_abPath (volatile! p_abPath)]
        (RootStoreCategoryProperties/jinit_2 this @l_transformInfoInterface @l_abPath) (jinitfields this))
  this)

(declare jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_ jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Node;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/util/HashMap;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_2 [p_transformInfoInterface p_abPath ]
  (let [o (JR/alloc 'RootStoreThemeCategoryProperties)] (jinit_2 o p_transformInfoInterface p_abPath) o))

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_ [this p_transformInfoInterface p_node]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_node (volatile! p_node)]
        (RootStoreCategoryProperties/jinit_2 this @l_transformInfoInterface @l_node) (jinitfields this))
  this)

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_ [this p_transformInfoInterface p_categoryPropertiesHashMap]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap)]
        (RootStoreCategoryProperties/jinit_2 this @l_transformInfoInterface @l_categoryPropertiesHashMap) (jinitfields this))
  this)

    
(defn jm_initPath_0 [this]
  (let [ l_transformInfoHttpStoreInterface (volatile! nil) l_storeFrontInterface (volatile! nil) l_stringBuffer (volatile! nil) l_abPath (volatile! nil) l_httpServletRequest (volatile! nil)]
        (vreset! l_transformInfoHttpStoreInterface (JR/fget this :transformInfoInterface))
        (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke @l_transformInfoHttpStoreInterface :jm_getStoreName_0)))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :THEMEPATH))
        (vreset! l_abPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_httpServletRequest (JR/invoke (JR/invoke @l_transformInfoHttpStoreInterface :jm_getPageContext_0) :jm_getRequest_0))
        (JR/fset this :webAppAbPath (AbPath/jnew_2 (str (JR/s (JR/invoke @l_httpServletRequest :jm_getContextPath_0)) (JR/s (JR/to-string-of @l_abPath))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (JR/invoke this :jm_setRootFilePath_1 (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/to-string-of @l_abPath))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))))



