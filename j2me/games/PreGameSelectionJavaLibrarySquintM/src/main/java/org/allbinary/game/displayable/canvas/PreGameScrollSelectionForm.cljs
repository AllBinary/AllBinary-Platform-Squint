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
;; package org.allbinary.game.displayable.canvas

(ns PreGameScrollSelectionForm (:require-macros [JR]))

(JR/register 'PreGameScrollSelectionForm 'ScrollCurrentSelectionForm '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_5 [this p_title p_items p_formPaintableFactory p_backgroundBasicColor p_foregroundBasicColor]
  (let [ l_title (volatile! p_title) l_items (volatile! p_items) l_formPaintableFactory (volatile! p_formPaintableFactory) l_backgroundBasicColor (volatile! p_backgroundBasicColor) l_foregroundBasicColor (volatile! p_foregroundBasicColor)]
        (ScrollCurrentSelectionForm/jinit_8 this @l_title @l_items @l_formPaintableFactory 0 3 false @l_backgroundBasicColor @l_foregroundBasicColor) (jinitfields this))
  this)

(defn jnew_5 [p_title p_items p_formPaintableFactory p_backgroundBasicColor p_foregroundBasicColor ]
  (let [o (JR/alloc 'PreGameScrollSelectionForm)] (jinit_5 o p_title p_items p_formPaintableFactory p_backgroundBasicColor p_foregroundBasicColor) o))

    
(defn jm_init_1 [this p_rectangle]
  (let [ l_rectangle (volatile! p_rectangle)]
        (JR/invoke-super 'ScrollCurrentSelectionForm this :jm_init_2 @l_rectangle (JR/fget (JR/scall 'FormTypeFactory :jm_getInstance_0) :TEMP_HORIZONTAL_FORM))))
(JR/signature 'PreGameScrollSelectionForm :jm_init_1 "Lorg/allbinary/graphics/Rectangle;" 'jm_init_1)



