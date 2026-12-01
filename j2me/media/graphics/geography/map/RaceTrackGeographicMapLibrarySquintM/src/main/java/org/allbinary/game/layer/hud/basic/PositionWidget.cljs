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

;;super.paint(graphics, positionString, currentPostString, offset2, offset);
(ns PositionWidget (:require-macros [JR]))

(JR/register 'PositionWidget 'BasicHud '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :position 0)
  (JR/fdefault this :positionString nil)
    (JR/fset this :positionString (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
  this)

    
(defn jinit_4 [this p_position p_location p_direction p_basicColor]
  (let [ l_position (volatile! p_position) l_location (volatile! p_location) l_direction (volatile! p_direction) l_basicColor (volatile! p_basicColor)]
        (BasicHud/jinit_4 this @l_location @l_direction 2 @l_basicColor) (jinitfields this)
        (JR/fset this :updateMaxHeight 10)
        (JR/fset this :updateMaxWidth 40))
  this)

(defn jnew_4 [p_position p_location p_direction p_basicColor ]
  (let [o (JR/alloc 'PositionWidget)] (jinit_4 o p_position p_location p_direction p_basicColor) o))

    
(defn jm_get_0 [this]
  (let []
        (JR/fget this :position)))

    
(defn jm_set_1 [this p_position]
  (let [ l_position (volatile! p_position)]
        (JR/fset this :position @l_position)
        (JR/fset this :positionString (PositionWidget/jm_toString_1 (JR/invoke this :jm_get_0)))))
(JR/signature 'PositionWidget :jm_set_1 "I" 'jm_set_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'BasicHud this :jm_paintString_2 @l_graphics (JR/fget this :positionString))))
(JR/signature 'PositionWidget :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_toString_1 [p_position]
  (let [this nil l_position (volatile! p_position) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/s @l_position))
        (if (== @l_position 1)
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "st"))
            (if (== @l_position 2)
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "nd"))
            (if (== @l_position 3)
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "rd"))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "th")))))
        (JR/to-string-of @l_stringBuffer)))



