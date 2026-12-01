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

(ns PreGameSelectorPaintable (:require-macros [JR]))

(JR/register 'PreGameSelectorPaintable 'InitUpdatePaintable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :title nil)
  (JR/fdefault this :canvasDrawLineString nil)
  (JR/fdefault this :preGameScrollSelectionForm nil)
  this)

    
(defn jinit_2 [this p_title p_preGameScrollSelectionForm]
  (let [ l_title (volatile! p_title) l_preGameScrollSelectionForm (volatile! p_preGameScrollSelectionForm) l_displayInfo (volatile! nil)]
    (InitUpdatePaintable/jinit_0 this) (jinitfields this)
        (JR/fset this :title @l_title)
        (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (JR/fset this :canvasDrawLineString (CanvasDrawLineString/jnew_2 (JR/invoke @l_displayInfo :jm_getLastHalfWidth_0) 0))
        (JR/fset this :preGameScrollSelectionForm @l_preGameScrollSelectionForm))
  this)

(defn jnew_2 [p_title p_preGameScrollSelectionForm ]
  (let [o (JR/alloc 'PreGameSelectorPaintable)] (jinit_2 o p_title p_preGameScrollSelectionForm) o))

    
(defn jm_update_0 [this]
  (let [ l_displayInfo (volatile! nil)]
        (vreset! l_displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (JR/fset this :canvasDrawLineString (CanvasDrawLineString/jnew_2 (JR/invoke @l_displayInfo :jm_getLastHalfWidth_0) 0))))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke @l_graphics :jm_setColor_1 (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :WHITE) :jm_intValue_0))
        (JR/invoke (JR/fget this :canvasDrawLineString) :jm_paint_3 @l_graphics (JR/fget this :title) 0)
        (JR/invoke (JR/invoke this :jm_getPreGameSelectionForm_0) :jm_paint_1 @l_graphics)))
(JR/signature 'PreGameSelectorPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_getPreGameSelectionForm_0 [this]
  (let []
        (JR/fget this :preGameScrollSelectionForm)))



