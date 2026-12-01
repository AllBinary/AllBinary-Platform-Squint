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
;; package org.allbinary.business.installer

;;Warning you must have sql root access
(ns DynamicInitDb (:require-macros [JR]))

(JR/register 'DynamicInitDb 'InitDb '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation)]
    (InitDb/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setHelper_1 (JR/scall 'InitDbHelperFactory :jm_getInstance_1 @l_abeClientInformation)))
  this)

(defn jnew_1 [p_abeClientInformation ]
  (let [o (JR/alloc 'DynamicInitDb)] (jinit_1 o p_abeClientInformation) o))

    
(defn jinit_2 [this p_abeClientInformation p_databaseConnectionInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
    (InitDb/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setHelper_1 (JR/scall 'InitDbHelperFactory :jm_getInstance_2 @l_abeClientInformation @l_databaseConnectionInfoInterface)))
  this)

(defn jnew_2 [p_abeClientInformation p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'DynamicInitDb)] (jinit_2 o p_abeClientInformation p_databaseConnectionInfoInterface) o))



