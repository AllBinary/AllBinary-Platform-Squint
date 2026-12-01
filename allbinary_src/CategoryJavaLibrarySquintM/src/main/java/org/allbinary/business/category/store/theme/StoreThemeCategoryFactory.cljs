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

(ns StoreThemeCategoryFactory (:require-macros [JR]))

(JR/register 'StoreThemeCategoryFactory nil '[CategoryFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :transformInfoInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "StoreCategoryFactory(TransformInfoInterface transformInfoInterface)")))
        (JR/fset this :transformInfoInterface @l_transformInfoInterface))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'StoreThemeCategoryFactory)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getRootInstance_0 [this]
  (let [ l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (RootStoreThemeCategoryPropertiesFactory/jnew_1 (JR/fget this :transformInfoInterface)))
            (JR/jreturn (StoreThemeCategory/jnew_3 (JR/fget this :transformInfoInterface) @l_categoryPropertiesFactoryInterface 0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getRootInstance()" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getRootInstance_1 [this p_categoryAbPath]
  (let [ l_categoryAbPath (volatile! p_categoryAbPath) l_level (volatile! nil) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_level (JR/scall 'CategoryUtil :jm_getPathLevel_1 @l_categoryAbPath))
            (vreset! l_categoryPropertiesFactoryInterface (RootStoreThemeCategoryPropertiesFactory/jnew_2 (JR/fget this :transformInfoInterface) @l_categoryAbPath))
            (JR/jreturn (StoreThemeCategory/jnew_3 (JR/fget this :transformInfoInterface) @l_categoryPropertiesFactoryInterface @l_level)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getRootInstance(String)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getRootInstance_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_getRootInstance_1)

    
(defn jm_getRootInstanceFromNode_1 [this p_node]
  (let [ l_node (volatile! p_node) l_categoryPropertiesFactoryInterface (volatile! nil) l_categoryPath (volatile! nil) l_level (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (RootStoreThemeCategoryPropertiesFactory/jnew_2 (JR/fget this :transformInfoInterface) @l_node))
            (vreset! l_categoryPath (AbPath/jnew_2 (JR/scall 'CategoryUtil :jm_getNameFromNode_1 @l_node) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (vreset! l_level (JR/scall 'CategoryUtil :jm_getPathLevel_1 @l_categoryPath))
            (JR/jreturn (StoreThemeCategory/jnew_4 (JR/fget this :transformInfoInterface) @l_node @l_categoryPropertiesFactoryInterface @l_level)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getRootInstance(node)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getRootInstanceFromNode_1 "Lorg/w3c/dom/Node;" 'jm_getRootInstanceFromNode_1)

    
(defn jm_getInstance_2_oLjava_lang_String_I [this p_categoryPath p_level]
  (let [ l_categoryPath (volatile! p_categoryPath) l_level (volatile! p_level) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_categoryPath))
            (JR/jreturn (StoreThemeCategory/jnew_3 (JR/fget this :transformInfoInterface) @l_categoryPropertiesFactoryInterface @l_level)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(String, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getInstance_2 "Ljava/lang/String;I" 'jm_getInstance_2_oLjava_lang_String_I)

(declare jm_getInstance_2_oLjava_lang_String_I jm_getInstance_2_oLorg_w3c_dom_Node_I jm_getInstance_2_oLjava_util_HashMap_I)
(defn jm_getInstance_2 [& jargs]
  (JR/overload "jm_getInstance_2" [["Ljava/lang/String;I" jm_getInstance_2_oLjava_lang_String_I]["Lorg/w3c/dom/Node;I" jm_getInstance_2_oLorg_w3c_dom_Node_I]["Ljava/util/HashMap;I" jm_getInstance_2_oLjava_util_HashMap_I]] (rest jargs) jargs))

    
(defn jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_ [this p_rootCategoryInterface p_parentCategoryInterface p_categoryPath]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_categoryPath (volatile! p_categoryPath) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_categoryPath))
            (JR/jreturn (StoreThemeCategory/jnew_4 (JR/fget this :transformInfoInterface) @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(CategoryInterface, CategoryInterface , String, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getInstance_3 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/lang/String;" 'jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_)

(declare jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_ jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_ jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_)
(defn jm_getInstance_3 [& jargs]
  (JR/overload "jm_getInstance_3" [["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/lang/String;" jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_]["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Lorg/w3c/dom/Node;" jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_]["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/util/HashMap;" jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

    
(defn jm_getInstance_2_oLorg_w3c_dom_Node_I [this p_node p_level]
  (let [ l_node (volatile! p_node) l_level (volatile! p_level) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_node))
            (JR/jreturn (StoreThemeCategory/jnew_3 (JR/fget this :transformInfoInterface) @l_categoryPropertiesFactoryInterface @l_level)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(Node, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getInstance_2 "Lorg/w3c/dom/Node;I" 'jm_getInstance_2_oLorg_w3c_dom_Node_I)

    
(defn jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_ [this p_rootCategoryInterface p_parentCategoryInterface p_node]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_node (volatile! p_node) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_node))
            (JR/jreturn (StoreThemeCategory/jnew_4 (JR/fget this :transformInfoInterface) @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(CategoryInterface, CategoryInterface, Node, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getInstance_3 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Lorg/w3c/dom/Node;" 'jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_)

    
(defn jm_getInstance_2_oLjava_util_HashMap_I [this p_categoryPropertiesHashMap p_level]
  (let [ l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap) l_level (volatile! p_level) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_categoryPropertiesHashMap))
            (JR/jreturn (StoreThemeCategory/jnew_3 (JR/fget this :transformInfoInterface) @l_categoryPropertiesFactoryInterface @l_level)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(HashMap)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getInstance_2 "Ljava/util/HashMap;I" 'jm_getInstance_2_oLjava_util_HashMap_I)

    
(defn jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_ [this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_categoryPropertiesHashMap))
            (JR/jreturn (StoreThemeCategory/jnew_4 (JR/fget this :transformInfoInterface) @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(CategoryInterface, CategoryInterface, HashMap)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreThemeCategoryFactory :jm_getInstance_3 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/util/HashMap;" 'jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_)



