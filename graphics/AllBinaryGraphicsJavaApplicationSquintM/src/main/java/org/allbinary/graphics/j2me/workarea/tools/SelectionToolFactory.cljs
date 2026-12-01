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
;; package org.allbinary.graphics.j2me.workarea.tools

(ns SelectionToolFactory (:require-macros [JR]))

(JR/register 'SelectionToolFactory nil '[GraphicsItemInterfaceFactoryInterface])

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
  (let [o (JR/alloc 'SelectionToolFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_canvasJPanel]
  (let [ l_canvasJPanel (volatile! p_canvasJPanel)]
        (SelectionTool/jnew_1 @l_canvasJPanel)))
(JR/signature 'SelectionToolFactory :jm_getInstance_1 "Lorg/allbinary/graphics/j2me/workarea/canvas/CanvasJPanel;" 'jm_getInstance_1)



