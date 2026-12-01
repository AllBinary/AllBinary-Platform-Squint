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

(ns CategoryAbstractFactory (:require-macros [JR]))

(JR/register 'CategoryAbstractFactory nil '[CategoryFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CategoryAbstractFactory)] (jinit_0 o) o))

    
(defn jm_getRootInstance_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getRootInstance_1 [this p_categoryAbPath]
  (let [ l_categoryAbPath (volatile! p_categoryAbPath)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'CategoryAbstractFactory :jm_getRootInstance_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_getRootInstance_1)

    
(defn jm_getRootInstanceFromNode_1 [this p_node]
  (let [ l_node (volatile! p_node)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'CategoryAbstractFactory :jm_getRootInstanceFromNode_1 "Lorg/w3c/dom/Node;" 'jm_getRootInstanceFromNode_1)

    
(defn jm_getInstance_1_oLjava_lang_String_ [this p_categoryName]
  (let [ l_categoryName (volatile! p_categoryName) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getInstance(String)")))
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_categoryName))
            (JR/jreturn (Category/jnew_1 @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(String, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'CategoryAbstractFactory :jm_getInstance_1 "Ljava/lang/String;" 'jm_getInstance_1_oLjava_lang_String_)

(declare jm_getInstance_1_oLjava_lang_String_ jm_getInstance_1_oLorg_w3c_dom_Node_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Ljava/lang/String;" jm_getInstance_1_oLjava_lang_String_]["Lorg/w3c/dom/Node;" jm_getInstance_1_oLorg_w3c_dom_Node_]] (rest jargs) jargs))

    
(defn jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_ [this p_rootCategoryInterface p_parentCategoryInterface p_categoryName]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_categoryName (volatile! p_categoryName) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getInstance(CategoryInterface, CategoryInterface, String)")))
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_categoryName))
            (JR/jreturn (Category/jnew_3 @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(CategoryInterface, CategoryInterface , String, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'CategoryAbstractFactory :jm_getInstance_3 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/lang/String;" 'jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_)

(declare jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_ jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_ jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_)
(defn jm_getInstance_3 [& jargs]
  (JR/overload "jm_getInstance_3" [["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/lang/String;" jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_lang_String_]["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Lorg/w3c/dom/Node;" jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_]["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/util/HashMap;" jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

    
(defn jm_getInstance_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getInstance(Node)")))
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_node))
            (JR/jreturn (Category/jnew_1 @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(Node, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'CategoryAbstractFactory :jm_getInstance_1 "Lorg/w3c/dom/Node;" 'jm_getInstance_1_oLorg_w3c_dom_Node_)

    
(defn jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_ [this p_rootCategoryInterface p_parentCategoryInterface p_node]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_node (volatile! p_node) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getInstance(CategoryInterface, CategoryInterface, Node)")))
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_node))
            (JR/jreturn (Category/jnew_3 @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(CategoryInterface, CategoryInterface, Node, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'CategoryAbstractFactory :jm_getInstance_3 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Lorg/w3c/dom/Node;" 'jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Lorg_w3c_dom_Node_)

    
(defn jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_ [this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getInstance(CategoryInterface, CategoryInterface, HashMap)")))
            (vreset! l_categoryPropertiesFactoryInterface (CategoryPropertiesFactory/jnew_1 @l_categoryPropertiesHashMap))
            (JR/jreturn (Category/jnew_3 @l_rootCategoryInterface @l_parentCategoryInterface @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(CategoryInterface, CategoryInterface, HashMap)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'CategoryAbstractFactory :jm_getInstance_3 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/util/HashMap;" 'jm_getInstance_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_)



