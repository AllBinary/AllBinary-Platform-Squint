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

(ns ImageUnifierCell (:require-macros [JR]))

(JR/register 'ImageUnifierCell nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :width nil)
  (JR/fdefault this :height nil)
  this)

    
(defn jinit_2 [this p_width p_height]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height)]
    nil (jinitfields this)
        (JR/invoke this :jm_setWidth_1 @l_width)
        (JR/invoke this :jm_setHeight_1 @l_height))
  this)

(defn jnew_2 [p_width p_height ]
  (let [o (JR/alloc 'ImageUnifierCell)] (jinit_2 o p_width p_height) o))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/fget this :width)))

    
(defn jm_setWidth_1 [this p_width]
  (let [ l_width (volatile! p_width)]
        (JR/fset this :width @l_width)))
(JR/signature 'ImageUnifierCell :jm_setWidth_1 "Ljava/lang/Integer;" 'jm_setWidth_1)

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/fget this :height)))

    
(defn jm_setHeight_1 [this p_height]
  (let [ l_height (volatile! p_height)]
        (JR/fset this :height @l_height)))
(JR/signature 'ImageUnifierCell :jm_setHeight_1 "Ljava/lang/Integer;" 'jm_setHeight_1)



