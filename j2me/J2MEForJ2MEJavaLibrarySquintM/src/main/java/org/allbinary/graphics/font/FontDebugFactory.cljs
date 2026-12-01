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
;; package org.allbinary.graphics.font

(ns FontDebugFactory (:require-macros [JR]))

(JR/register 'FontDebugFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FontDebugFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'FontDebugFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FontDebugFactory/jstatic_instance)))

    
(defn jm_setFont_2 [this p_font p_graphics]
  (let [ l_font (volatile! p_font) l_graphics (volatile! p_graphics)]
        (JR/invoke @l_graphics :jm_setFont_1 @l_font)))
(JR/signature 'FontDebugFactory :jm_setFont_2 "Ljavax/microedition/lcdui/Font;Ljavax/microedition/lcdui/Graphics;" 'jm_setFont_2)



