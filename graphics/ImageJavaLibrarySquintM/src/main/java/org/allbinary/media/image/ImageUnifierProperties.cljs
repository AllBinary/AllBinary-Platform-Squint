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
;; package org.allbinary.media.image

(ns ImageUnifierProperties (:require-macros [JR]))

(JR/register 'ImageUnifierProperties nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rows nil)
  (JR/fdefault this :columns nil)
  (JR/fdefault this :imageUnifierCell nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageUnifierProperties)] (jinit_0 o) o))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/imul (JR/invoke (JR/invoke this :jm_getColumns_0) :jm_intValue_0) (JR/invoke (JR/invoke (JR/invoke this :jm_getImageUnifierCell_0) :jm_getWidth_0) :jm_intValue_0))))

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/imul (JR/invoke (JR/invoke this :jm_getRows_0) :jm_intValue_0) (JR/invoke (JR/invoke (JR/invoke this :jm_getImageUnifierCell_0) :jm_getHeight_0) :jm_intValue_0))))

    
(defn jm_getRows_0 [this]
  (let []
        (JR/fget this :rows)))

    
(defn jm_setRows_1 [this p_rows]
  (let [ l_rows (volatile! p_rows)]
        (JR/fset this :rows @l_rows)))
(JR/signature 'ImageUnifierProperties :jm_setRows_1 "Ljava/lang/Integer;" 'jm_setRows_1)

    
(defn jm_getColumns_0 [this]
  (let []
        (JR/fget this :columns)))

    
(defn jm_setColumns_1 [this p_columns]
  (let [ l_columns (volatile! p_columns)]
        (JR/fset this :columns @l_columns)))
(JR/signature 'ImageUnifierProperties :jm_setColumns_1 "Ljava/lang/Integer;" 'jm_setColumns_1)

    
(defn jm_getImageUnifierCell_0 [this]
  (let []
        (JR/fget this :imageUnifierCell)))

    
(defn jm_setImageUnifierCell_1 [this p_imageUnifierCell]
  (let [ l_imageUnifierCell (volatile! p_imageUnifierCell)]
        (JR/fset this :imageUnifierCell @l_imageUnifierCell)))
(JR/signature 'ImageUnifierProperties :jm_setImageUnifierCell_1 "Lorg/allbinary/media/image/ImageUnifierCell;" 'jm_setImageUnifierCell_1)



