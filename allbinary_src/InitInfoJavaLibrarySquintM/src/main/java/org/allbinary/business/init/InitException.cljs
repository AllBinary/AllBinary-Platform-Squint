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
;; package org.allbinary.business.init

(ns InitException (:require-macros [JR]))

(JR/register 'InitException 'java.lang.Exception '[])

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
    (JR/jsuper-init this 'java.lang.Exception []) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InitException)] (jinit_0 o) o))

    
(defn jinit_1 [this p_msg]
  (let [ l_msg (volatile! p_msg)]
        (JR/jsuper-init this 'java.lang.Exception [@l_msg]) (jinitfields this))
  this)

(defn jnew_1 [p_msg ]
  (let [o (JR/alloc 'InitException)] (jinit_1 o p_msg) o))



