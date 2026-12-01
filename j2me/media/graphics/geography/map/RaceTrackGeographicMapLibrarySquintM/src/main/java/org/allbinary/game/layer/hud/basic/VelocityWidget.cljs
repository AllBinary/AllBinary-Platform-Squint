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
;; package org.allbinary.game.layer.hud.basic

(ns VelocityWidget (:require-macros [JR]))

(JR/register 'VelocityWidget 'BasicHud '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :KILOMETERS_PER_HOUR_STR nil)
  (JR/fdefault this :totalChars 0)
  (JR/fdefault this :velocity 0)
  (JR/fdefault this :maxVelocity 0)
  (JR/fdefault this :string nil)
  (JR/fdefault this :totalDigits 0)
  (JR/fdefault this :powerOfTenVelocity 0)
  (JR/fdefault this :primitiveLongUtil nil)
  (JR/fdefault this :offset 0)
  (JR/fdefault this :offset2 0)
    (JR/fset this :KILOMETERS_PER_HOUR_STR (JR/afrom "CHAR" 1 [\space \k \m \/ \h]))
    (JR/fset this :totalChars (JR/alen (JR/fget this :KILOMETERS_PER_HOUR_STR)))
    (JR/fset this :string (JR/fget (JR/scall 'PrimitiveLongSingleton :jm_getInstance_0) :ZERO))
    (JR/fset this :totalDigits 1)
    (JR/fset this :offset 0)
    (JR/fset this :offset2 0)
  this)

    
(defn jinit_4 [this p_powerOfTenVelocity p_location p_direction p_basicColor]
  (let [ l_powerOfTenVelocity (volatile! p_powerOfTenVelocity) l_location (volatile! p_location) l_direction (volatile! p_direction) l_basicColor (volatile! p_basicColor)]
        (BasicHud/jinit_4 this @l_location @l_direction 2 @l_basicColor) (jinitfields this)
        (JR/fset this :powerOfTenVelocity @l_powerOfTenVelocity)
        (JR/fset this :maxVelocity @l_powerOfTenVelocity)
        (JR/fset this :velocity 0)
        (JR/fset this :primitiveLongUtil (JR/scall 'PrimitiveLongUtil :jm_createPowerOfTen_1 @l_powerOfTenVelocity))
        (JR/fset this :updateMaxHeight 14))
  this)

(defn jnew_4 [p_powerOfTenVelocity p_location p_direction p_basicColor ]
  (let [o (JR/alloc 'VelocityWidget)] (jinit_4 o p_powerOfTenVelocity p_location p_direction p_basicColor) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (JR/fset this :updateMaxWidth (JR/imul (JR/invoke @l_font :jm_getSize_0) (int (JR/unchecked-add (int (JR/unchecked-add 5 (JR/invoke (JR/scall 'MathUtil :jm_getInstance_0) :jm_getTotalDigits_1 (JR/fget this :powerOfTenVelocity)))) 1))))
        (JR/invoke-super 'BasicHud this :jm_updateMeasurement_1 @l_graphics)
        (JR/fset this :offset (int (JR/unchecked-add (JR/scall 'MyFontProcessor :jm_defaultStringWidth_2 @l_font (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getMaxDigits_0)) (JR/scall 'MyFontProcessor :jm_defaultStringWidth_2 @l_font 2))))
        (JR/fset this :offset2 (int (JR/unchecked-subtract (int (JR/unchecked-subtract (JR/fget this :offset) (JR/scall 'MyFontProcessor :jm_defaultStringWidth_2 @l_font (JR/fget this :totalDigits)))) (JR/scall 'MyFontProcessor :jm_defaultStringWidth_2 @l_font 2))))))
(JR/signature 'VelocityWidget :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :velocity)))

    
(defn jm_add_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke this :jm_set_1 (int (JR/unchecked-add (JR/fget this :velocity) @l_value)))))
(JR/signature 'VelocityWidget :jm_add_1 "I" 'jm_add_1)

    
(defn jm_set_1 [this p_value]
  (let [ l_value (volatile! p_value) l_lastVelocity (volatile! nil)]
        (vreset! l_lastVelocity (JR/fget this :velocity))
        (JR/fset this :velocity @l_value)
        (if (> (JR/fget this :velocity) (JR/fget this :maxVelocity))
            (do
            (JR/fset this :velocity 0)))
        (if (not (== @l_lastVelocity (JR/fget this :velocity)))
            (do
            (JR/fset this :string (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getCharArray_1 (JR/imul (JR/fget this :velocity) 18)))
            (if (JR/invoke (JR/scall 'OpenGLFeatureUtil :jm_getInstance_0) :jm_isAnyThreed_0)
                (do
                (JR/fset this :totalDigits (int (JR/unchecked-add (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getCurrentTotalDigits_0) 1))))
                (do
                (JR/fset this :totalDigits (JR/invoke (JR/fget this :primitiveLongUtil) :jm_getCurrentTotalDigits_0))))
            (JR/fset this :myFontProcessor (JR/fget this :updateMyFontProcessor))))))
(JR/signature 'VelocityWidget :jm_set_1 "I" 'jm_set_1)

    
(defn jm_reduce_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke this :jm_set_1 (int (JR/unchecked-subtract (JR/fget this :velocity) @l_value)))))
(JR/signature 'VelocityWidget :jm_reduce_1 "I" 'jm_reduce_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'BasicHud this :jm_paintDXY_9 @l_graphics (JR/fget this :string) 0 (JR/fget this :totalDigits) (JR/fget this :KILOMETERS_PER_HOUR_STR) 0 (JR/fget this :totalChars) (JR/fget this :offset2) (JR/fget this :offset))))
(JR/signature 'VelocityWidget :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



