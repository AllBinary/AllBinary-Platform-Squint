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

(ns StoreThemeCategory (:require-macros [JR]))

(JR/register 'StoreThemeCategory 'Category '[StoreThemeCategoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :transformInfoInterface nil)
  (JR/fdefault this :themeVector nil)
  this)

    
(defn jinit_3 [this p_transformInfoInterface p_categoryPropertiesFactoryInterface p_level]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_categoryPropertiesFactoryInterface (volatile! p_categoryPropertiesFactoryInterface) l_level (volatile! p_level)]
        (Category/jinit_2 this @l_categoryPropertiesFactoryInterface @l_level) (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :themeVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_3 [p_transformInfoInterface p_categoryPropertiesFactoryInterface p_level ]
  (let [o (JR/alloc 'StoreThemeCategory)] (jinit_3 o p_transformInfoInterface p_categoryPropertiesFactoryInterface p_level) o))

    
(defn jinit_4_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_properties_CategoryPropertiesFactoryInterface_ [this p_transformInfoInterface p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_categoryPropertiesFactoryInterface (volatile! p_categoryPropertiesFactoryInterface)]
        (Category/jinit_3 this @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface) (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :themeVector (BasicArrayListD/jnew_0)))
  this)

(declare jinit_4_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_properties_CategoryPropertiesFactoryInterface_ jinit_4_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_Lorg_allbinary_business_category_properties_CategoryPropertiesFactoryInterface_I)
(defn jinit_4 [& jargs]
  (JR/overload "jinit_4" [["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/properties/CategoryPropertiesFactoryInterface;" jinit_4_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_properties_CategoryPropertiesFactoryInterface_]["Lorg/allbinary/logic/visual/transform/info/TransformInfoInterface;Lorg/w3c/dom/Node;Lorg/allbinary/business/category/properties/CategoryPropertiesFactoryInterface;I" jinit_4_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_Lorg_allbinary_business_category_properties_CategoryPropertiesFactoryInterface_I]] (rest jargs) jargs))

(defn jnew_4 [p_transformInfoInterface p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface ]
  (let [o (JR/alloc 'StoreThemeCategory)] (jinit_4 o p_transformInfoInterface p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface) o))

    
(defn jinit_4_oLorg_allbinary_logic_visual_transform_info_TransformInfoInterface_Lorg_w3c_dom_Node_Lorg_allbinary_business_category_properties_CategoryPropertiesFactoryInterface_I [this p_transformInfoInterface p_node p_categoryPropertiesFactoryInterface p_level]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_node (volatile! p_node) l_categoryPropertiesFactoryInterface (volatile! p_categoryPropertiesFactoryInterface) l_level (volatile! p_level)]
        (Category/jinit_2 this @l_categoryPropertiesFactoryInterface @l_level) (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :themeVector (BasicArrayListD/jnew_0))
        (JR/invoke this :jm_addThemes_1 @l_node))
  this)

    
(defn jinit_5 [this p_transformInfoInterface p_node p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_node (volatile! p_node) l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_categoryPropertiesFactoryInterface (volatile! p_categoryPropertiesFactoryInterface)]
        (Category/jinit_3 this @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface) (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface)
        (JR/fset this :themeVector (BasicArrayListD/jnew_0))
        (JR/invoke this :jm_addThemes_1 @l_node))
  this)

(defn jnew_5 [p_transformInfoInterface p_node p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface ]
  (let [o (JR/alloc 'StoreThemeCategory)] (jinit_5 o p_transformInfoInterface p_node p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface) o))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/fget this :transformInfoInterface)))

    
(defn jm_addThemes_1 [this p_node]
  (let [ l_node (volatile! p_node) l_themesNode (volatile! nil) l_nodeList (volatile! nil) l_themeNode (volatile! nil) l_index (volatile! nil)]
        (vreset! l_themesNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'ThemesData :jm_getInstance_0) :NAME) (JR/invoke @l_node :jm_getChildNodes_0)))
        (vreset! l_nodeList (JR/invoke @l_themesNode :jm_getChildNodes_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_themeNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_themeNode :jm_getNodeName_0) :jm_compareTo_1 (JR/fget (JR/scall 'ThemeData :jm_getInstance_0) :NAME)) 0)
                (do
                (JR/invoke (JR/fget this :themeVector) :jm_add_1 (ThemeValidation/jnew_2 this @l_themeNode))))))))
(JR/signature 'StoreThemeCategory :jm_addThemes_1 "Lorg/w3c/dom/Node;" 'jm_addThemes_1)

    
(defn jm_addTheme_1 [this p_themeValidation]
  (let [ l_themeValidation (volatile! p_themeValidation)]
        (JR/invoke (JR/fget this :themeVector) :jm_add_1 @l_themeValidation)))
(JR/signature 'StoreThemeCategory :jm_addTheme_1 "Lorg/allbinary/logic/visual/theme/ThemeValidation;" 'jm_addTheme_1)

    
(defn jm_getThemes_0 [this]
  (let []
        (JR/fget this :themeVector)))

    
(defn jm_isValid_0 [this]
  (let [](JR/method
        (if (not (JR/invoke (JR/invoke-super 'Category this :jm_isValid_0) :jm_booleanValue_0))
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_categoryHashMap (volatile! nil)]
        (vreset! l_categoryHashMap (JR/invoke-super 'Category this :jm_toHashMap_0))
        (JR/invoke @l_categoryHashMap :jm_put_2 (JR/fget (JR/scall 'ThemesData :jm_getInstance_0) :NAME) (JR/fget this :themeVector))
        @l_categoryHashMap))

    
(defn jm_toVector_0 [this]
  (let [ l_categoryVector (volatile! nil)]
        (vreset! l_categoryVector (JR/invoke-super 'Category this :jm_toVector_0))
        @l_categoryVector))



