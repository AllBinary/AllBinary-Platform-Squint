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
;; package org.allbinary.logic.visual.dhtml.style.css.property.font

(ns FontFamilyView (:require-macros [JR]))

(JR/register 'FontFamilyView 'CssPropertyView '[])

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
        (CssPropertyView/jinit_1 this (CssProperty/jnew_1 (JR/fget (JR/scall 'FontFamilyData :jm_getInstance_0) :VALUE))) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FontFamilyView)] (jinit_0 o) o))

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node)]
        (CssPropertyView/jinit_1 this (CssProperty/jnew_1 @l_node)) (jinitfields this))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'FontFamilyView)] (jinit_1 o p_node) o))



