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
;; package org.allbinary.business.category.hierarchy

(ns CategoryHierarchy (:require-macros [JR]))

(JR/register 'CategoryHierarchy nil '[CategoryHierarchyInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rootCategoryInterface nil)
  (JR/fdefault this :parentCategoryInterface nil)
  (JR/fdefault this :level 0)
  this)

    
(defn jinit_2 [this p_rootCategoryInterface p_parentCategoryInterface]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface)]
    nil (jinitfields this)
        (JR/fset this :level 0)
        (JR/invoke this :jm_setRoot_1 @l_rootCategoryInterface)
        (JR/invoke this :jm_setParent_1 @l_parentCategoryInterface))
  this)

(defn jnew_2 [p_rootCategoryInterface p_parentCategoryInterface ]
  (let [o (JR/alloc 'CategoryHierarchy)] (jinit_2 o p_rootCategoryInterface p_parentCategoryInterface) o))

    
(defn jinit_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_I [this p_rootCategoryInterface p_parentCategoryInterface p_level]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_level (volatile! p_level)]
    nil (jinitfields this)
        (JR/fset this :level @l_level)
        (JR/invoke this :jm_setRoot_1 @l_rootCategoryInterface)
        (JR/invoke this :jm_setParent_1 @l_parentCategoryInterface))
  this)

(declare jinit_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_I jinit_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_)
(defn jinit_3 [& jargs]
  (JR/overload "jinit_3" [["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;I" jinit_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_I]["Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;Ljava/util/HashMap;" jinit_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_3 [p_rootCategoryInterface p_parentCategoryInterface p_level ]
  (let [o (JR/alloc 'CategoryHierarchy)] (jinit_3 o p_rootCategoryInterface p_parentCategoryInterface p_level) o))

    
(defn jinit_3_oLorg_allbinary_business_category_CategoryInterface_Lorg_allbinary_business_category_CategoryInterface_Ljava_util_HashMap_ [this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesHashMap]
  (let [ l_rootCategoryInterface (volatile! p_rootCategoryInterface) l_parentCategoryInterface (volatile! p_parentCategoryInterface) l_categoryPropertiesHashMap (volatile! p_categoryPropertiesHashMap) l_levelString (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_levelString (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_getNonNull_1 (JR/invoke @l_categoryPropertiesHashMap :jm_get_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :LEVEL))))
        (JR/fset this :level (JR/invoke (JR/s @l_levelString) :jm_intValue_0))
        (JR/invoke this :jm_setRoot_1 @l_rootCategoryInterface)
        (JR/invoke this :jm_setParent_1 @l_parentCategoryInterface))
  this)

    
(defn jm_getLevel_0 [this]
  (let []
        (JR/fget this :level)))

    
(defn jm_getLevelString_0 [this]
  (let []
        (JR/s (JR/fget this :level))))

    
(defn jm_setLevel_1 [this p_level]
  (let [ l_level (volatile! p_level)]
        (JR/fset this :level @l_level)))
(JR/signature 'CategoryHierarchy :jm_setLevel_1 "I" 'jm_setLevel_1)

    
(defn jm_setParent_1 [this p_categoryInterface]
  (let [ l_categoryInterface (volatile! p_categoryInterface)]
        (JR/fset this :parentCategoryInterface @l_categoryInterface)))
(JR/signature 'CategoryHierarchy :jm_setParent_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_setParent_1)

    
(defn jm_setRoot_1 [this p_categoryInterface]
  (let [ l_categoryInterface (volatile! p_categoryInterface)]
        (JR/fset this :rootCategoryInterface @l_categoryInterface)))
(JR/signature 'CategoryHierarchy :jm_setRoot_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_setRoot_1)

    
(defn jm_getRoot_0 [this]
  (let []
        (JR/fget this :rootCategoryInterface)))

    
(defn jm_getParent_0 [this]
  (let []
        (JR/fget this :parentCategoryInterface)))



