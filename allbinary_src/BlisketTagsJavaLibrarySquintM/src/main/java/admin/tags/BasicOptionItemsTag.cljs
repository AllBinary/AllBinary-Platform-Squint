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
;; package admin.tags

(ns BasicOptionItemsTag (:require-macros [JR]))

(JR/register 'BasicOptionItemsTag 'TableTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :propertiesHashMap nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (BasicOptionItemsHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (BasicOptionItemsRequestHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicOptionItemsTag)] (jinit_0 o) o))



