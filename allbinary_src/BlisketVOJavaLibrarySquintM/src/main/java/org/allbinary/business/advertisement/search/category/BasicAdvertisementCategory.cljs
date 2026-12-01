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
;; package org.allbinary.business.advertisement.search.category

(ns BasicAdvertisementCategory (:require-macros [JR]))

(JR/register 'BasicAdvertisementCategory nil '[AdvertisementCategoryInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :categoryId nil)
  this)

    
(defn jinit_1 [this p_categoryId]
  (let [ l_categoryId (volatile! p_categoryId)]
    nil (jinitfields this)
        (JR/fset this :categoryId @l_categoryId))
  this)

(defn jnew_1 [p_categoryId ]
  (let [o (JR/alloc 'BasicAdvertisementCategory)] (jinit_1 o p_categoryId) o))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :categoryId)))



