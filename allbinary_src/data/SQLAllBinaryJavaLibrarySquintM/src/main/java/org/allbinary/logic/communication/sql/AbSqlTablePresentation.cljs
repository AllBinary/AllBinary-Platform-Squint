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
;; package org.allbinary.logic.communication.sql

(ns AbSqlTablePresentation (:require-macros [JR]))

(JR/register 'AbSqlTablePresentation 'AbSqlBasic '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_databaseConnectionInfoInterface]
  (let [ l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface)]
        (AbSqlBasic/jinit_1 this @l_databaseConnectionInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_databaseConnectionInfoInterface ]
  (let [o (JR/alloc 'AbSqlTablePresentation)] (jinit_1 o p_databaseConnectionInfoInterface) o))



