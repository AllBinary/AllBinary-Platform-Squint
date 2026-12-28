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

(ns PressStartMenuPaintable (:require-macros [JR]))

(JR/register 'PressStartMenuPaintable 'Paintable '[UpdateMyFontInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :displayInfo nil)
  (JR/fdefault this :PRESS_START nil)
  (JR/fdefault this :KEY_START nil)
  (JR/fdefault this :MENU_START nil)
  (JR/fdefault this :myFontProcessor nil)
  (JR/fdefault this :startString nil)
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :flash false)
  (JR/fdefault this :anchor 0)
  (JR/fdefault this :beginWidth 0)
  (JR/fdefault this :line 0)
    (JR/fset this :displayInfo (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
    (JR/fset this :PRESS_START "Press Screen To Start")
    (JR/fset this :KEY_START "Press or Click F2 To Begin")
    (JR/fset this :MENU_START "Press Start From The Menu To Begin")
    (JR/fset this :myFontProcessor (UpdateMyFontProcessor/jnew_1 this))
    (JR/fset this :startString (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 1100))
    (JR/fset this :anchor (JR/sget 'Anchor "TOP_LEFT"))
  this)

    
(defn jinit_0 [this]
  (let []
    (Paintable/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/scall 'TouchScreenFactory :jm_getInstance_0) :jm_isTouch_0)
            (do
            (JR/fset this :startString (JR/fget this :PRESS_START)))
            (if (JR/scall 'AppletUtil :jm_isAppletLoader_1 this)
            (do
            (JR/fset this :startString (JR/fget this :KEY_START)))
            (do
            (JR/fset this :startString (JR/fget this :MENU_START))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PressStartMenuPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics p_graphics l_font (volatile! nil)]
        (vreset! l_font (JR/invoke l_graphics :jm_getFont_0))
        (JR/fset this :beginWidth (JR/ishr (JR/invoke (JR/invoke l_graphics :jm_getFont_0) :jm_stringWidth_1 (JR/fget this :startString)) 1))
        (JR/fset this :line (int (JR/unchecked-add (JR/imul 4 (JR/scall 'MyFontProcessor :jm_defaultCharWidth_1 @l_font)) (JR/ishr (JR/invoke @l_font :jm_getHeight_0) 1))))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'PressStartMenuPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics p_graphics]
        (if (JR/invoke (JR/fget this :timeDelayHelper) :jm_isTimeTNT_0)
            (do
            (if (PressStartMenuPaintable/jm_isFlash_0 this)
                (do
                (PressStartMenuPaintable/jm_setFlash_1 this false))
                (do
                (PressStartMenuPaintable/jm_setFlash_1 this true)))))
        (if (PressStartMenuPaintable/jm_isFlash_0 this)
            (do
            (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 l_graphics)
            (JR/invoke l_graphics :jm_drawString_4 (JR/fget this :startString) (int (JR/unchecked-subtract (JR/invoke (JR/fget this :displayInfo) :jm_getLastHalfWidth_0) (JR/fget this :beginWidth))) (int (JR/unchecked-subtract (JR/invoke (JR/fget this :displayInfo) :jm_getLastHeight_0) (JR/fget this :line))) (JR/fget this :anchor))))))
(JR/signature 'PressStartMenuPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_setFlash_1 [this p_flash]
  (let [ l_flash p_flash]
        (JR/fset this :flash l_flash)))
(JR/signature 'PressStartMenuPaintable :jm_setFlash_1 "Z" 'jm_setFlash_1)

    
(defn jm_isFlash_0 [this]
  (let []
        (JR/fget this :flash)))



