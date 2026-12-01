;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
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
;; package org.allbinary.game.layer

(ns RTSScrollSelectionFormFactory (:require-macros [JR]))

(JR/register 'RTSScrollSelectionFormFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RTSScrollSelectionFormFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [p_formLabel p_items]
  (let [this nil l_formLabel (volatile! p_formLabel) l_items (volatile! p_items) l_basicColorFactory (volatile! nil) l_touchButtonLocationHelper (volatile! nil) l_displayInfo (volatile! nil) l_menuX (volatile! nil) l_width (volatile! nil) l_menuRectangle (volatile! nil)]
        (vreset! l_basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
        (vreset! l_touchButtonLocationHelper (TouchButtonLocationHelper/jnew_0))
        (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (vreset! l_menuX (int (JR/unchecked-add (JR/fget (JR/scall 'CommonButtons :jm_getInstance_0) :STANDARD_BUTTON_SIZE) (JR/invoke @l_touchButtonLocationHelper :jm_getColumnsRemainderHalf_0))))
        (vreset! l_width (int (JR/unchecked-subtract (JR/invoke @l_displayInfo :jm_getLastWidth_0) (JR/imul @l_menuX 2))))
        (vreset! l_menuRectangle (Rectangle/jnew_3 (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 @l_menuX 16) @l_width (JR/fget (JR/scall 'CommonButtons :jm_getInstance_0) :STANDARD_BUTTON_SIZE)))
        (JR/scall 'MultipleScrollSelectionHorizontalForm :jm_createForm_7 @l_formLabel @l_items @l_menuRectangle (JR/fget (JR/scall 'FormTypeFactory :jm_getInstance_0) :HORIZONTAL_FORM) 0 (JR/fget @l_basicColorFactory :BLACK) (JR/fget @l_basicColorFactory :WHITE))))



