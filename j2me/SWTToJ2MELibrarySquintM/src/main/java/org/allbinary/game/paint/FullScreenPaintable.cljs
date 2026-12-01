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
;; package org.allbinary.game.paint

;;SwtToJ2ME
(ns FullScreenPaintable (:require-macros [JR]))

(JR/register 'FullScreenPaintable 'Paintable '[UpdateMyFontInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :displayInfo nil)
  (JR/fdefault this :myFontProcessor nil)
  (JR/fdefault this :FULLSCREEN_TEXT nil)
  (JR/fdefault this :anchor 0)
  (JR/fdefault this :Y 0)
  (JR/fdefault this :beginWidth 0)
    (JR/fset this :displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
    (JR/fset this :myFontProcessor (UpdateMyFontProcessor/jnew_1 this))
    (JR/fset this :FULLSCREEN_TEXT "F11 - Toggle Fullscreen")
    (JR/fset this :anchor (JR/sget 'Anchor "TOP_LEFT"))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FullScreenPaintable/jnew_0)))

    
(defn jinit_0 [this]
  (let []
    (Paintable/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FullScreenPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :Y (JR/imul 4 (JR/invoke @l_font :jm_getHeight_0)))
        (JR/fset this :beginWidth (JR/ishr (JR/invoke @l_font :jm_stringWidth_1 (JR/fget this :FULLSCREEN_TEXT)) 1))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'FullScreenPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_halfWidth (volatile! nil) l_height (volatile! nil)]
        (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 @l_graphics)
        (vreset! l_halfWidth (JR/invoke (JR/fget this :displayInfo) :jm_getLastHalfWidth_0))
        (vreset! l_height (JR/invoke (JR/fget this :displayInfo) :jm_getLastHeight_0))
        (JR/invoke @l_graphics :jm_drawString_4 (JR/fget this :FULLSCREEN_TEXT) (int (JR/unchecked-subtract @l_halfWidth (JR/fget this :beginWidth))) (int (JR/unchecked-subtract @l_height (JR/fget this :Y))) (JR/fget this :anchor))))
(JR/signature 'FullScreenPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



