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
;; package org.allbinary.business.category.store

(ns StoreCategoryFactory (:require-macros [JR]))

(JR/register 'StoreCategoryFactory 'CategoryAbstractFactory '[CategoryFactoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :transformInfoInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
    (CategoryAbstractFactory/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :CATEGORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "StoreCategoryFactory(TransformInfoInterface transformInfoInterface)")))
        (JR/fset this :transformInfoInterface @l_transformInfoInterface))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'StoreCategoryFactory)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getRootInstance_0 [this]
  (let [ l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (RootStoreCategoryPropertiesFactory/jnew_1 (JR/fget this :transformInfoInterface)))
            (JR/jreturn (Category/jnew_1 @l_categoryPropertiesFactoryInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(String, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_getRootInstance_1 [this p_categoryPath]
  (let [ l_categoryPath (volatile! p_categoryPath) l_level (volatile! nil) l_categoryPropertiesFactoryInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_level (JR/scall 'CategoryUtil :jm_getPathLevel_1 @l_categoryPath))
            (vreset! l_categoryPropertiesFactoryInterface (RootStoreCategoryPropertiesFactory/jnew_2 (JR/fget this :transformInfoInterface) @l_categoryPath))
            (JR/jreturn (Category/jnew_2 @l_categoryPropertiesFactoryInterface @l_level)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(String, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreCategoryFactory :jm_getRootInstance_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_getRootInstance_1)

    
(defn jm_getRootInstanceFromNode_1 [this p_node]
  (let [ l_node (volatile! p_node) l_categoryPropertiesFactoryInterface (volatile! nil) l_categoryPath (volatile! nil) l_level (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_categoryPropertiesFactoryInterface (RootStoreCategoryPropertiesFactory/jnew_2 (JR/fget this :transformInfoInterface) @l_node))
            (vreset! l_categoryPath (AbPath/jnew_2 (JR/scall 'CategoryUtil :jm_getNameFromNode_1 @l_node) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
            (vreset! l_level (JR/scall 'CategoryUtil :jm_getPathLevel_1 @l_categoryPath))
            (JR/jreturn (Category/jnew_2 @l_categoryPropertiesFactoryInterface @l_level)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :ENTITYFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getInstance(String, int)" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StoreCategoryFactory :jm_getRootInstanceFromNode_1 "Lorg/w3c/dom/Node;" 'jm_getRootInstanceFromNode_1)



