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
;; package org.allbinary.business.init.db

(ns UserDbInitInfo (:require-macros [JR]))

(JR/register 'UserDbInitInfo 'DbInitInfo '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        (DbInitInfo/jinit_2 this nil false) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserDbInitInfo)] (jinit_0 o) o))

    
(defn jinit_1 [this p_read]
  (let [ l_read (volatile! p_read)]
        (DbInitInfo/jinit_2 this nil false) (jinitfields this))
  this)

(defn jnew_1 [p_read ]
  (let [o (JR/alloc 'UserDbInitInfo)] (jinit_1 o p_read) o))



