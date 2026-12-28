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

(ns Category (:require-macros [JR]))

(JR/register 'Category nil '[CategoryInterface])

(def jsv_NOT_ROOT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NOT_ROOT [] (JR/ensure-init jclinit-state jclinit) @jsv_NOT_ROOT)
(defn jstatic_set_NOT_ROOT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NOT_ROOT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NOT_ROOT "This is not the root so it has no file path.")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :categoryHierarchyInterface nil)
  (JR/fdefault this :categoryPropertiesInterface nil)
  (JR/fdefault this :childCategoryVector nil)
  (JR/fdefault this :typeVector nil)
  (JR/fdefault this :PROPERTIES nil)
  (JR/fdefault this :CATEGORY nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :childCategoryVector (BasicArrayListD/jnew_0))
    (JR/fset this :typeVector (BasicArrayListD/jnew_0))
    (JR/fset this :PROPERTIES (long 1))
    (JR/fset this :CATEGORY (long 0))
  this)

    
(defn jinit_1 [this p_categoryPropertiesFactoryInterface]
  (let [ l_categoryPropertiesFactoryInterface p_categoryPropertiesFactoryInterface]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) this "Category(CategoryPropertiesFactoryInterface)")))
        (JR/fset this :categoryPropertiesInterface (JR/invoke l_categoryPropertiesFactoryInterface :jm_getInstance_0))
        (JR/fset this :categoryHierarchyInterface (CategoryHierarchy/jnew_2 this this))
        (JR/invoke this :jm_log_0))
  this)

(defn jnew_1 [p_categoryPropertiesFactoryInterface ]
  (let [o (JR/alloc 'Category)] (jinit_1 o p_categoryPropertiesFactoryInterface) o))

    
(defn jinit_2 [this p_categoryPropertiesFactoryInterface p_level]
  (let [ l_categoryPropertiesFactoryInterface p_categoryPropertiesFactoryInterface l_level p_level]
    nil (jinitfields this)
        (JR/fset this :categoryPropertiesInterface (JR/invoke l_categoryPropertiesFactoryInterface :jm_getInstance_0))
        (JR/fset this :categoryHierarchyInterface (CategoryHierarchy/jnew_3 this this l_level))
        (JR/invoke this :jm_log_0))
  this)

(defn jnew_2 [p_categoryPropertiesFactoryInterface p_level ]
  (let [o (JR/alloc 'Category)] (jinit_2 o p_categoryPropertiesFactoryInterface p_level) o))

    
(defn jinit_3 [this p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface]
  (let [ l_rootCategoryInterface p_rootCategoryInterface l_parentCategoryInterface p_parentCategoryInterface l_categoryPropertiesFactoryInterface p_categoryPropertiesFactoryInterface]
    nil (jinitfields this)
        (JR/fset this :categoryPropertiesInterface (JR/invoke l_categoryPropertiesFactoryInterface :jm_getInstance_0))
        (JR/fset this :categoryHierarchyInterface (CategoryHierarchy/jnew_2 l_rootCategoryInterface l_parentCategoryInterface))
        (JR/invoke this :jm_log_0))
  this)

(defn jnew_3 [p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface ]
  (let [o (JR/alloc 'Category)] (jinit_3 o p_rootCategoryInterface p_parentCategoryInterface p_categoryPropertiesFactoryInterface) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke (JR/fget this :categoryPropertiesInterface) :jm_getKey_0)))

    
(defn jm_getRootFilePath_0 [this]
  (let [ l_rootAbPath (volatile! nil) l_categoryInterface (volatile! nil) l_rootCategoryPropertiesInterface (volatile! nil)]
        (vreset! l_rootAbPath (AbPath/jnew_2 (Category/jstatic_NOT_ROOT) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_categoryInterface (JR/invoke (JR/fget this :categoryHierarchyInterface) :jm_getRoot_0))
        (if (JR/invoke (JR/invoke @l_categoryInterface :jm_getProperties_0) :jm_isRoot_0)
            (do
            (vreset! l_rootCategoryPropertiesInterface (JR/invoke @l_categoryInterface :jm_getProperties_0))
            (vreset! l_rootAbPath (JR/invoke @l_rootCategoryPropertiesInterface :jm_getRootFilePath_0))))
        @l_rootAbPath))

    
(defn jm_getFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (str (JR/s (JR/to-string-of (JR/invoke this :jm_getRootFilePath_0))) (JR/s (JR/to-string-of (JR/invoke (JR/invoke this :jm_getProperties_0) :jm_getPath_1 (JR/invoke this :jm_getHierarchy_0))))) (JR/invoke (JR/invoke this :jm_getProperties_0) :jm_getFileName_0))))

    
(defn jm_getWebAppPath_0 [this]
  (let [ l_categoryInterface (volatile! nil)]
        (vreset! l_categoryInterface (JR/invoke (JR/fget this :categoryHierarchyInterface) :jm_getRoot_0))
        (JR/invoke (JR/invoke @l_categoryInterface :jm_getProperties_0) :jm_getWebAppPath_0)))

    
(defn jm_getPath_0 [this]
  (let []
        (JR/invoke (JR/fget this :categoryPropertiesInterface) :jm_getPath_1 (JR/fget this :categoryHierarchyInterface))))

    
(defn jm_addChildProperty_1 [this p_categoryPropertiesInterface]
  (let [ l_categoryPropertiesInterface p_categoryPropertiesInterface](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/invoke (JR/fget this :typeVector) :jm_add_1 (JR/fget this :PROPERTIES))
            (JR/jreturn (JR/invoke (JR/fget this :childCategoryVector) :jm_add_1 l_categoryPropertiesInterface))))))
(JR/signature 'Category :jm_addChildProperty_1 "Lorg/allbinary/business/category/properties/CategoryPropertiesInterface;" 'jm_addChildProperty_1)

    
(defn jm_addChild_1 [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_childCategoryHierarchyInterface (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (Category/jm_removeDuplicateChild_1 this l_categoryInterface)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "adding" this "addChild")))
            (vreset! l_childCategoryHierarchyInterface (JR/invoke l_categoryInterface :jm_getHierarchy_0))
            (JR/invoke @l_childCategoryHierarchyInterface :jm_setParent_1 this)
            (JR/invoke @l_childCategoryHierarchyInterface :jm_setRoot_1 (JR/invoke (JR/invoke this :jm_getHierarchy_0) :jm_getRoot_0))
            (JR/invoke l_categoryInterface :jm_setHierarchy_1 @l_childCategoryHierarchyInterface)
            (JR/invoke (JR/fget this :typeVector) :jm_add_1 (JR/fget this :CATEGORY))
            (JR/jreturn (JR/invoke (JR/fget this :childCategoryVector) :jm_add_1 l_categoryInterface))))))
(JR/signature 'Category :jm_addChild_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_addChild_1)

    
(defn jm_getChildNodes_0 [this]
  (let []
        (JR/fget this :childCategoryVector)))

    
(defn jm_removeChild_1 [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_removalVector (volatile! nil) l_bool_return (volatile! nil) l_size (volatile! nil) l_anyType (volatile! nil) l_currentCategoryInterface (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_removalVector (BasicArrayListD/jnew_0))
            (vreset! l_bool_return false)
            (vreset! l_size (JR/invoke (JR/fget this :childCategoryVector) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (if (JR/eq (JR/fget this :CATEGORY) (JR/invoke (JR/fget this :typeVector) :jm_get_1 @l_index))
                    (do
                    (vreset! l_anyType (JR/invoke (JR/fget this :childCategoryVector) :jm_get_1 @l_index))
                    (vreset! l_currentCategoryInterface @l_anyType)
                    (if (== (JR/invoke (JR/invoke (JR/invoke @l_currentCategoryInterface :jm_getProperties_0) :jm_getValue_0) :jm_compareTo_1 (JR/invoke (JR/invoke l_categoryInterface :jm_getProperties_0) :jm_getValue_0)) 0)
                        (do
                        (JR/invoke @l_removalVector :jm_add_1 @l_currentCategoryInterface)
                        (vreset! l_bool_return true)))))))
            (Category/jm_removal_1 this @l_removalVector)
            (JR/jreturn @l_bool_return)))))
(JR/signature 'Category :jm_removeChild_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_removeChild_1)

    
(defn jm_removal_1 [this p_removalVector]
  (let [ l_removalVector p_removalVector l_removalSize (volatile! nil) l_anyType (volatile! nil) l_objectIndex (volatile! nil) l_index (volatile! nil)]
        (vreset! l_removalSize (JR/invoke l_removalVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_removalSize) (do (JR/vinc l_index 1 :int false))
            (vreset! l_anyType (JR/invoke l_removalVector :jm_get_1 @l_index))
            (vreset! l_objectIndex (JR/invoke (JR/fget this :childCategoryVector) :jm_indexOf_1 @l_anyType))
            (JR/invoke (JR/fget this :typeVector) :jm_remove_1 @l_objectIndex)
            (JR/invoke (JR/fget this :childCategoryVector) :jm_remove_1 @l_objectIndex)))))
(JR/signature 'Category :jm_removal_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_removal_1)

    
(defn jm_removeDuplicateChild_1 [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_removalVector (volatile! nil) l_bool_return (volatile! nil) l_size (volatile! nil) l_anyType (volatile! nil) l_existingCategoryInterface (volatile! nil) l_categoryPropertiesInterface (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_removalVector (BasicArrayListD/jnew_0))
            (vreset! l_bool_return false)
            (vreset! l_size (JR/invoke (JR/fget this :childCategoryVector) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor true false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_anyType (JR/invoke (JR/fget this :childCategoryVector) :jm_get_1 @l_index))
                (if (JR/eq (JR/fget this :PROPERTIES) (JR/invoke (JR/fget this :typeVector) :jm_get_1 @l_index))
                    (do
                    (vreset! l_categoryPropertiesInterface @l_anyType)
                    (if (== (JR/invoke (JR/invoke (JR/invoke l_categoryInterface :jm_getProperties_0) :jm_getValue_0) :jm_compareTo_1 (JR/invoke @l_categoryPropertiesInterface :jm_getValue_0)) 0)
                        (do
                        (JR/invoke @l_removalVector :jm_add_1 @l_categoryPropertiesInterface)
                        (vreset! l_bool_return true)
                        (JR/jbreak))))
                    (if (JR/eq (JR/fget this :CATEGORY) (JR/invoke (JR/fget this :typeVector) :jm_get_1 @l_index))
                    (do
                    (vreset! l_existingCategoryInterface @l_anyType)
                    (vreset! l_categoryPropertiesInterface (JR/invoke @l_existingCategoryInterface :jm_getProperties_0))
                    (if (== (JR/invoke (JR/invoke (JR/invoke l_categoryInterface :jm_getProperties_0) :jm_getValue_0) :jm_compareTo_1 (JR/invoke @l_categoryPropertiesInterface :jm_getValue_0)) 0)
                        (do
                        (JR/invoke @l_removalVector :jm_add_1 @l_existingCategoryInterface)
                        (vreset! l_bool_return true)
                        (JR/jbreak))))))))
            (Category/jm_removal_1 this @l_removalVector)
            (JR/jreturn @l_bool_return)))))
(JR/signature 'Category :jm_removeDuplicateChild_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_removeDuplicateChild_1)

    
(defn jm_isLeaf_0 [this]
  (let []
        (if (nil? (JR/fget this :childCategoryVector))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Category Error"))))
        (if (== (JR/invoke (JR/fget this :childCategoryVector) :jm_size_0) 0)
            (do
            true)
            (do
            false))))

    
(defn jm_getProperties_0 [this]
  (let []
        (JR/fget this :categoryPropertiesInterface)))

    
(defn jm_setProperties_1 [this p_categoryPropertiesInterface]
  (let [ l_categoryPropertiesInterface p_categoryPropertiesInterface]
        (JR/fset this :categoryPropertiesInterface l_categoryPropertiesInterface)))
(JR/signature 'Category :jm_setProperties_1 "Lorg/allbinary/business/category/properties/CategoryPropertiesInterface;" 'jm_setProperties_1)

    
(defn jm_getHierarchy_0 [this]
  (let []
        (JR/fget this :categoryHierarchyInterface)))

    
(defn jm_setHierarchy_1 [this p_categoryHierarchyInterface]
  (let [ l_categoryHierarchyInterface p_categoryHierarchyInterface]
        (JR/fset this :categoryHierarchyInterface l_categoryHierarchyInterface)))
(JR/signature 'Category :jm_setHierarchy_1 "Lorg/allbinary/business/category/hierarchy/CategoryHierarchyInterface;" 'jm_setHierarchy_1)

    
(defn jm_isValid_0 [this]
  (let [ l_size (volatile! nil) l_anyType (volatile! nil) l_categoryInterface (volatile! nil) l_categoryPropertiesInterface (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (if (not (JR/invoke (JR/invoke (JR/fget this :categoryPropertiesInterface) :jm_isValid_0) :jm_booleanValue_0))
                (do
                (JR/jreturn false)))
            (vreset! l_size (JR/invoke (JR/fget this :childCategoryVector) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_anyType (JR/invoke (JR/fget this :childCategoryVector) :jm_get_1 @l_index))
                (if (JR/eq (JR/fget this :PROPERTIES) (JR/invoke (JR/fget this :typeVector) :jm_get_1 @l_index))
                    (do
                    (vreset! l_categoryPropertiesInterface @l_anyType)
                    (if (not (JR/invoke (JR/invoke @l_categoryPropertiesInterface :jm_isValid_0) :jm_booleanValue_0))
                        (do
                        (JR/jreturn false))))
                    (if (JR/eq (JR/fget this :CATEGORY) (JR/invoke (JR/fget this :typeVector) :jm_get_1 @l_index))
                    (do
                    (vreset! l_categoryInterface @l_anyType)
                    (if (not (JR/invoke (JR/invoke @l_categoryInterface :jm_isValid_0) :jm_booleanValue_0))
                        (do
                        (JR/jreturn false))))))))
            (JR/jreturn true)))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document p_document]
        nil))
(JR/signature 'Category :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let []
        nil))

    
(defn jm_toHashMap_0 [this]
  (let [ l_categoryHashMap (volatile! nil)]
        (vreset! l_categoryHashMap (JR/invoke (JR/fget this :categoryPropertiesInterface) :jm_toHashMap_0))
        @l_categoryHashMap))

    
(defn jm_toVector_0 [this]
  (let [ l_categoryVector (volatile! nil)]
        (vreset! l_categoryVector (JR/invoke (JR/fget this :categoryPropertiesInterface) :jm_toVector_0))
        (JR/invoke @l_categoryVector :jm_add_1 (JR/fget this :childCategoryVector))
        @l_categoryVector))

    
(defn jm_log_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Category Name: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :categoryPropertiesInterface) :jm_getValue_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nPath = ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getPath_0)))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nFile Path: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getFilePath_0)))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "log()")))))



