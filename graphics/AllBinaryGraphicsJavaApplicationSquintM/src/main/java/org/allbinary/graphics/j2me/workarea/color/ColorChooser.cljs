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
;; package org.allbinary.graphics.j2me.workarea.color

(ns ColorChooser (:require-macros [JR]))

(JR/register 'ColorChooser 'javax.swing.JPanel '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :jColorChooser1 nil)
  this)

    
(defn jinit_0 [this]
  (let []
    (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (ColorChooser/jm_initComponents_0 this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ColorChooser)] (jinit_0 o) o))

    
(defn jm_initComponents_0 [this]
  (let []
        (JR/fset this :jColorChooser1 (JR/jvm-new javax.swing.JColorChooser))
        (JR/invoke this :jm_setLayout_1 (JR/jvm-new java.awt.BorderLayout))
        (JR/invoke this :jm_add_2 (JR/fget this :jColorChooser1) java.awt.BorderLayout/CENTER)))



