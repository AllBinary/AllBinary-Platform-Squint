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
;; package org.allbinary.data.tree.category

(ns CategoryLoader (:require-macros [JR]))

(JR/register 'CategoryLoader 'CategoryModifierTree '[CategoryLoaderInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_categoryFactoryInterface]
  (let [ l_categoryFactoryInterface p_categoryFactoryInterface]
        (CategoryModifierTree/jinit_1 this l_categoryFactoryInterface) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "CategoryLoader(CategoryFactoryInterface categoryFactoryInterface)"))))
  this)

(defn jnew_1 [p_categoryFactoryInterface ]
  (let [o (JR/alloc 'CategoryLoader)] (jinit_1 o p_categoryFactoryInterface) o))

    
(defn jm_getDoc_1 [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_rootAbFile (volatile! nil) l_fileAbPath (volatile! nil) l_cryptFileReader (volatile! nil) l_document (volatile! nil) l_e2 (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (if (some? (JR/invoke (JR/invoke l_categoryInterface :jm_getProperties_0) :jm_getPath_1 (JR/invoke l_categoryInterface :jm_getHierarchy_0)))
                    (do
                    (if (== (JR/invoke (JR/invoke l_categoryInterface :jm_getHierarchy_0) :jm_getLevel_0) 1)
                        (do
                        (vreset! l_rootAbFile (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (JR/invoke l_categoryInterface :jm_getRootFilePath_0)))
                        (if (not (JR/invoke @l_rootAbFile :jm_isDirectory_0))
                            (do
                            (JR/invoke @l_rootAbFile :jm_mkdirs_0)
                            (if (not (JR/invoke @l_rootAbFile :jm_isDirectory_0))
                                (do
                                (JR/jthrow (JR/jvm-new java.lang.Exception "Could Not Create Directory"))))
                            (JR/invoke this :jm_save_1 l_categoryInterface)))))
                    (vreset! l_fileAbPath (JR/invoke l_categoryInterface :jm_getFilePath_0))
                    (vreset! l_cryptFileReader (CryptFileReader/jnew_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :ENCRYPTED_EXTENSION)))
                    (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_cryptFileReader :jm_get_1 @l_fileAbPath)))
                    (JR/jreturn @l_document))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Null Category")))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (try (do
                        (JR/invoke l_categoryInterface :jm_log_0))
                        (catch :default jt (let [je (JR/caught jt)] (cond
                            (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
                        (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Could Not Log Category" this "getDoc" @l_e)) :else (throw jt)))))
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "getDoc" @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'CategoryLoader :jm_getDoc_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_getDoc_1)

    
(defn jm_get_1_oLorg_allbinary_business_category_CategoryInterface_ [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_document (volatile! nil) l_categoryNode (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_document (JR/invoke this :jm_getDoc_1 l_categoryInterface))
                (vreset! l_categoryNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME) (JR/invoke @l_document :jm_getChildNodes_0)))
                (JR/jreturn (CategoryLoader/jm_addProperties_2 this l_categoryInterface (JR/invoke @l_categoryNode :jm_getChildNodes_0))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'CategoryLoader :jm_get_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_get_1_oLorg_allbinary_business_category_CategoryInterface_)

(declare jm_get_1_oLorg_allbinary_business_category_CategoryInterface_ jm_get_1_oLorg_w3c_dom_Document_)
(defn jm_get_1 [& jargs]
  (JR/overload "jm_get_1" [["Lorg/allbinary/business/category/CategoryInterface;" jm_get_1_oLorg_allbinary_business_category_CategoryInterface_]["Lorg/w3c/dom/Document;" jm_get_1_oLorg_w3c_dom_Document_]] (rest jargs) jargs))

    
(defn jm_get_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document p_document l_categoryNode (volatile! nil) l_loadedCategoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_categoryNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME) (JR/invoke l_document :jm_getChildNodes_0)))
                (vreset! l_loadedCategoryInterface (JR/invoke (JR/fget this :categoryFactoryInterface) :jm_getRootInstanceFromNode_1 @l_categoryNode))
                (JR/jreturn (CategoryLoader/jm_addProperties_2 this @l_loadedCategoryInterface (JR/invoke @l_categoryNode :jm_getChildNodes_0))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'CategoryLoader :jm_get_1 "Lorg/w3c/dom/Document;" 'jm_get_1_oLorg_w3c_dom_Document_)

    
(defn jm_getAll_1_oLorg_allbinary_business_category_CategoryInterface_ [this p_categoryInterface]
  (let [ l_categoryInterface p_categoryInterface l_document (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_document (JR/invoke this :jm_getDoc_1 l_categoryInterface))
                (JR/jreturn (CategoryLoader/jm_getAll_1 this @l_document)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'CategoryLoader :jm_getAll_1 "Lorg/allbinary/business/category/CategoryInterface;" 'jm_getAll_1_oLorg_allbinary_business_category_CategoryInterface_)

(declare jm_getAll_1_oLorg_allbinary_business_category_CategoryInterface_ jm_getAll_1_oLorg_w3c_dom_Document_)
(defn jm_getAll_1 [& jargs]
  (JR/overload "jm_getAll_1" [["Lorg/allbinary/business/category/CategoryInterface;" jm_getAll_1_oLorg_allbinary_business_category_CategoryInterface_]["Lorg/w3c/dom/Document;" jm_getAll_1_oLorg_w3c_dom_Document_]] (rest jargs) jargs))

    
(defn jm_getAll_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document p_document l_categoryNode (volatile! nil) l_loadedCategoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_categoryNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME) (JR/invoke l_document :jm_getChildNodes_0)))
                (vreset! l_loadedCategoryInterface (JR/invoke (JR/fget this :categoryFactoryInterface) :jm_getRootInstanceFromNode_1 @l_categoryNode))
                (JR/jreturn (CategoryLoader/jm_addProperties_2 this @l_loadedCategoryInterface (JR/invoke @l_categoryNode :jm_getChildNodes_0))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'CategoryLoader :jm_getAll_1 "Lorg/w3c/dom/Document;" 'jm_getAll_1_oLorg_w3c_dom_Document_)

    
(defn jm_getAll_2 [this p_parentCategoryInterface p_categoryNodeList]
  (let [ l_parentCategoryInterface p_parentCategoryInterface l_categoryNodeList p_categoryNodeList l_categoryNode (volatile! nil) l_categoryInterface (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (if (some? l_categoryNodeList)
                    (do
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (JR/invoke l_categoryNodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_categoryNode (JR/invoke l_categoryNodeList :jm_item_1 @l_index))
                        (if (and (some? @l_categoryNode) (== (JR/invoke (JR/invoke @l_categoryNode :jm_getNodeName_0) :jm_compareTo_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME)) 0))
                            (do
                            (vreset! l_categoryInterface (JR/invoke (JR/fget this :categoryFactoryInterface) :jm_getInstance_3 (JR/invoke (JR/invoke l_parentCategoryInterface :jm_getHierarchy_0) :jm_getRoot_0) l_parentCategoryInterface @l_categoryNode))
                            (JR/invoke l_parentCategoryInterface :jm_addChild_1 @l_categoryInterface)))))))
                (JR/jreturn l_parentCategoryInterface))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'CategoryLoader :jm_getAll_2 "Lorg/allbinary/business/category/CategoryInterface;Lorg/w3c/dom/NodeList;" 'jm_getAll_2)

    
(defn jm_addProperties_2 [this p_loadedCategoryInterface p_categoryNodeList]
  (let [ l_loadedCategoryInterface p_loadedCategoryInterface l_categoryNodeList p_categoryNodeList l_categoryNode (volatile! nil) l_categoryPropertiesInterface (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (if (some? l_categoryNodeList)
                    (do
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (JR/invoke l_categoryNodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_categoryNode (JR/invoke l_categoryNodeList :jm_item_1 @l_index))
                        (if (and (some? @l_categoryNode) (== (JR/invoke (JR/invoke @l_categoryNode :jm_getNodeName_0) :jm_compareTo_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME)) 0))
                            (do
                            (vreset! l_categoryPropertiesInterface (CategoryProperties/jnew_1 @l_categoryNode))
                            (JR/invoke l_loadedCategoryInterface :jm_addChildProperty_1 @l_categoryPropertiesInterface)))))))
                (JR/jreturn l_loadedCategoryInterface))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)))
                (JR/jreturn nil)) :else (throw jt)))))))))
(JR/signature 'CategoryLoader :jm_addProperties_2 "Lorg/allbinary/business/category/CategoryInterface;Lorg/w3c/dom/NodeList;" 'jm_addProperties_2)



