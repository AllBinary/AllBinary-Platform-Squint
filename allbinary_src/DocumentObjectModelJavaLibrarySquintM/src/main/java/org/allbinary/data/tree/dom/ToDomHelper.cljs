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
;; package org.allbinary.data.tree.dom

(ns ToDomHelper (:require-macros [JR]))

(JR/register 'ToDomHelper nil '[])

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
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ToDomHelper)] (jinit_0 o) o))

    
(defn jm_convertNull_1 [p_value]
  (let [this nil l_value (volatile! p_value)]
        (if (nil? @l_value)
            (do
            (vreset! l_value (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))))
        @l_value))



