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
;; package org.allbinary.graphics.form

(ns ScrollSelectionFormTempHorizontalDx (:require-macros [JR]))

(JR/register 'ScrollSelectionFormTempHorizontalDx 'ItemIndexDx '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :scrollSelectionForm nil)
  this)

    
(defn jinit_1 [this p_scrollSelectionForm]
  (let [ l_scrollSelectionForm (volatile! p_scrollSelectionForm)]
    (ItemIndexDx/jinit_0 this) (jinitfields this)
        (JR/fset this :scrollSelectionForm @l_scrollSelectionForm))
  this)

(defn jnew_1 [p_scrollSelectionForm ]
  (let [o (JR/alloc 'ScrollSelectionFormTempHorizontalDx)] (jinit_1 o p_scrollSelectionForm) o))

    
(defn jm_getDx_4 [this p_index p_item p_dx p_dy]
  (let [ l_index (volatile! p_index) l_item (volatile! p_item) l_dx (volatile! p_dx) l_dy (volatile! p_dy)]
        (JR/invoke (JR/fget this :scrollSelectionForm) :jm_getSelectedIndexForPointTempHorizontalDx_4 @l_index @l_item @l_dx @l_dy)))
(JR/signature 'ScrollSelectionFormTempHorizontalDx :jm_getDx_4 "ILorg/allbinary/graphics/form/item/ABCustomItem;II" 'jm_getDx_4)



