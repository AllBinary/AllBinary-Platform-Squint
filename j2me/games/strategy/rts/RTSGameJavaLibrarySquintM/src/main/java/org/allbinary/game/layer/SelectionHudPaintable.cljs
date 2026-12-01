;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2003 AllBinary 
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

(ns SelectionHudPaintable (:require-macros [JR]))

(JR/register 'SelectionHudPaintable 'InitUpdatePaintable '[UpdateMyFontInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :y 0)
  (JR/fdefault this :primitiveLongUtil nil)
  (JR/fdefault this :updateMyFontProcessor nil)
  (JR/fdefault this :myFontProcessor nil)
  (JR/fdefault this :x 0)
  (JR/fdefault this :textX 0)
  (JR/fdefault this :imageX 0)
  (JR/fdefault this :basicColor nil)
  (JR/fdefault this :color 0)
  (JR/fdefault this :width 0)
  (JR/fdefault this :height 0)
  (JR/fdefault this :name nil)
  (JR/fdefault this :animationInterface nil)
  (JR/fdefault this :backgroundColor 0)
    (JR/fset this :y (int (JR/unchecked-add (JR/fget (JR/scall 'CommonButtons :jm_getInstance_0) :STANDARD_BUTTON_SIZE) 17)))
    (JR/fset this :updateMyFontProcessor (UpdateMyFontProcessor/jnew_1 this))
    (JR/fset this :myFontProcessor (JR/fget this :updateMyFontProcessor))
    (JR/fset this :basicColor (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :BLACK))
    (JR/fset this :name (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
    (JR/fset this :animationInterface (JR/invoke (JR/scall 'NullAnimationFactory :jm_getFactoryInstance_0) :jm_getInstance_1 0))
    (JR/fset this :backgroundColor (JR/invoke (JR/fget (JR/scall 'BasicColorFactory :jm_getInstance_0) :GREY) :jm_intValue_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (InitUpdatePaintable/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_update_0)
        (JR/fset this :primitiveLongUtil (JR/scall 'PrimitiveLongUtil :jm_createPowerOfTen_1 10000)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SelectionHudPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_commonButtons (volatile! nil) l_font (volatile! nil)]
        (vreset! l_commonButtons (JR/scall 'CommonButtons :jm_getInstance_0))
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/invoke this :jm_setHeight_1 (JR/add (JR/fget @l_commonButtons :STANDARD_BUTTON_SIZE) (JR/invoke @l_font :jm_getHeight_0)))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'SelectionHudPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_update_0 [this]
  (let [ l_commonButtons (volatile! nil) l_touchButtonLocationHelper (volatile! nil) l_displayInfoSingleton (volatile! nil)]
        (vreset! l_commonButtons (JR/scall 'CommonButtons :jm_getInstance_0))
        (vreset! l_touchButtonLocationHelper (TouchButtonLocationHelper/jnew_0))
        (vreset! l_displayInfoSingleton (JR/scall 'DisplayInfoSingleton :jm_getInstance_0))
        (JR/fset this :x (int (JR/unchecked-add (JR/fget @l_commonButtons :STANDARD_BUTTON_SIZE) (JR/invoke @l_touchButtonLocationHelper :jm_getColumnsRemainderHalf_0))))
        (JR/fset this :textX (int (JR/unchecked-add (JR/invoke this :jm_getX_0) 4)))
        (JR/fset this :width (int (JR/unchecked-subtract (JR/invoke @l_displayInfoSingleton :jm_getLastWidth_0) (JR/imul (JR/invoke this :jm_getX_0) 2))))
        (JR/fset this :imageX (int (JR/unchecked-subtract (int (JR/unchecked-add (JR/invoke this :jm_getWidth_0) (JR/invoke @l_touchButtonLocationHelper :jm_getColumnsRemainderHalf_0))) 10)))
        (JR/fset this :myFontProcessor (JR/fget this :updateMyFontProcessor))))

    
(defn jm_updateSelectionInfo_0 [this]
  (let []
        nil))

    
(defn jm_updateInfo_0 [this]
  (let []
        nil))

    
(defn jm_getPrimitiveLongUtil_0 [this]
  (let []
        (JR/fget this :primitiveLongUtil)))

    
(defn jm_setAnimationInterface_1 [this p_animationInterface]
  (let [ l_animationInterface (volatile! p_animationInterface)]
        (JR/fset this :animationInterface @l_animationInterface)))
(JR/signature 'SelectionHudPaintable :jm_setAnimationInterface_1 "Lorg/allbinary/animation/Animation;" 'jm_setAnimationInterface_1)

    
(defn jm_getAnimationInterface_0 [this]
  (let []
        (JR/fget this :animationInterface)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'SelectionHudPaintable :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setBasicColorP_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor)]
        (JR/fset this :basicColor @l_basicColor)
        (JR/invoke this :jm_setColor_1 (JR/invoke @l_basicColor :jm_intValue_0))))
(JR/signature 'SelectionHudPaintable :jm_setBasicColorP_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBasicColorP_1)

    
(defn jm_getBasicColorP_0 [this]
  (let []
        (JR/fget this :basicColor)))

    
(defn jm_setColor_1 [this p_color]
  (let [ l_color (volatile! p_color)]
        (JR/fset this :color @l_color)))
(JR/signature 'SelectionHudPaintable :jm_setColor_1 "I" 'jm_setColor_1)

    
(defn jm_getColor_0 [this]
  (let []
        (JR/fget this :color)))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/fget this :width)))

    
(defn jm_setHeight_1 [this p_height]
  (let [ l_height (volatile! p_height)]
        (JR/fset this :height @l_height)))
(JR/signature 'SelectionHudPaintable :jm_setHeight_1 "I" 'jm_setHeight_1)

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/fget this :height)))

    
(defn jm_getX_0 [this]
  (let []
        (JR/fget this :x)))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 @l_graphics)
        (JR/invoke @l_graphics :jm_setColor_1 (JR/fget this :backgroundColor))
        (JR/invoke @l_graphics :jm_drawRect_4 (JR/invoke this :jm_getX_0) (JR/fget this :y) (JR/invoke this :jm_getWidth_0) (JR/invoke this :jm_getHeight_0))
        (JR/invoke @l_graphics :jm_setColor_1 (JR/invoke this :jm_getColor_0))
        (JR/invoke @l_graphics :jm_drawString_4 (JR/invoke this :jm_getName_0) (JR/fget this :textX) (JR/fget this :y) 0)))
(JR/signature 'SelectionHudPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



