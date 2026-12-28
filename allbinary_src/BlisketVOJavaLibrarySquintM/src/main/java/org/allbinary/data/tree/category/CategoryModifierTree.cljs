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

(ns CategoryModifierTree (:require-macros [JR]))

(JR/register 'CategoryModifierTree 'CategoryPrivateTree '[CategoryModifierTreeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :directory nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_categoryFactoryInterface]
  (let [ l_categoryFactoryInterface p_categoryFactoryInterface]
        (CategoryPrivateTree/jinit_1 this l_categoryFactoryInterface) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "CategoryModifierTree(CategoryFactoryInterface categoryFactoryInterface)"))))
  this)

(defn jnew_1 [p_categoryFactoryInterface ]
  (let [o (JR/alloc 'CategoryModifierTree)] (jinit_1 o p_categoryFactoryInterface) o))

    
(defn jm_insert_2 [this p_parentCategoryInterface p_newChildCategoryInterface]
  (let [ l_parentCategoryInterface p_parentCategoryInterface l_newChildCategoryInterface p_newChildCategoryInterface l_directoryToBeCreatedAbPath (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Inserting" this "insert()")))
                (if (JR/invoke (JR/invoke l_parentCategoryInterface :jm_isValid_0) :jm_booleanValue_0)
                    (do
                    (JR/invoke l_parentCategoryInterface :jm_addChild_1 l_newChildCategoryInterface)
                    (vreset! l_directoryToBeCreatedAbPath (AbPath/jnew_2 (str (JR/s (JR/to-string-of (JR/invoke l_newChildCategoryInterface :jm_getRootFilePath_0))) (JR/s (JR/to-string-of (JR/invoke l_newChildCategoryInterface :jm_getPath_0)))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
                    (JR/invoke (JR/fget this :directory) :jm_create_1 @l_directoryToBeCreatedAbPath)
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Saving" this "insert()")))
                    (JR/invoke this :jm_save_1 l_parentCategoryInterface)
                    (JR/invoke this :jm_save_1 l_newChildCategoryInterface))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Will Not Add Null Category")))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "insert" @l_e)))) :else (throw jt))))))))
(JR/signature 'CategoryModifierTree :jm_insert_2 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;" 'jm_insert_2)

    
(defn jm_delete_2 [this p_parentCategoryInterface p_existingChildCategoryInterface]
  (let [ l_parentCategoryInterface p_parentCategoryInterface l_existingChildCategoryInterface p_existingChildCategoryInterface l_directoryToBeDeletedAbPath (volatile! nil) l_e (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (if (JR/invoke (JR/invoke l_parentCategoryInterface :jm_isValid_0) :jm_booleanValue_0)
                    (do
                    (JR/invoke l_parentCategoryInterface :jm_addChild_1 l_existingChildCategoryInterface)
                    (vreset! l_directoryToBeDeletedAbPath (AbPath/jnew_2 (str (JR/s (JR/to-string-of (JR/invoke l_existingChildCategoryInterface :jm_getRootFilePath_0))) (JR/s (JR/to-string-of (JR/invoke l_existingChildCategoryInterface :jm_getPath_0)))) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
                    (JR/invoke this :jm_delete_1 l_existingChildCategoryInterface)
                    (JR/invoke l_parentCategoryInterface :jm_removeChild_1 l_existingChildCategoryInterface)
                    (JR/invoke this :jm_save_1 l_parentCategoryInterface)
                    (JR/invoke (JR/fget this :directory) :jm_remove_1 @l_directoryToBeDeletedAbPath))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Will Not Add Null Category")))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this (JR/fget (JR/fget this :commonStrings) :delete) @l_e)))) :else (throw jt))))))))
(JR/signature 'CategoryModifierTree :jm_delete_2 "Lorg/allbinary/business/category/CategoryInterface;Lorg/allbinary/business/category/CategoryInterface;" 'jm_delete_2)



