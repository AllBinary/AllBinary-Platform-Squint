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

(ns RootStoreThemeCategoryPropertiesFactory (:require-macros [JR]))

(JR/register 'RootStoreThemeCategoryPropertiesFactory nil '[CategoryPropertiesFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :categoryPropertiesInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
    nil (jinitfields this)
        (JR/fset this :categoryPropertiesInterface (RootStoreThemeCategoryProperties/jnew_1 @l_transformInfoInterface)))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'RootStoreThemeCategoryPropertiesFactory)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ [this p_transformInfoInterface p_abPath]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_abPath (volatile! p_abPath)]
    nil (jinitfields this)
        (JR/fset this :categoryPropertiesInterface (RootStoreThemeCategoryProperties/jnew_2 @l_transformInfoInterface @l_abPath)))
  this)

(declare jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_ jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_ jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/logic/io/path/AbPath;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_logic_io_path_AbPath_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Node;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Ljava/util/HashMap;" jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_2 [p_transformInfoInterface p_abPath ]
  (let [o (JR/alloc 'RootStoreThemeCategoryPropertiesFactory)] (jinit_2 o p_transformInfoInterface p_abPath) o))

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_ [this p_transformInfoInterface p_node]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_node (volatile! p_node)]
    nil (jinitfields this)
        (JR/fset this :categoryPropertiesInterface (RootStoreThemeCategoryProperties/jnew_2 @l_transformInfoInterface @l_node)))
  this)

    
(defn jinit_2_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Ljava_util_HashMap_ [this p_transformInfoInterface p_categoryPropertiesHashMap]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap)]
    nil (jinitfields this)
        (JR/fset this :categoryPropertiesInterface (RootStoreThemeCategoryProperties/jnew_2 @l_transformInfoInterface @l_categoryPropertiesHashMap)))
  this)

    
(defn jm_getInstance_0 [this]
  (let [ l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/fget this :categoryPropertiesInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))



