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

(ns LapWidget (:require-macros [JR]))

(JR/register 'LapWidget 'BasicHud '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :LAP_STR nil)
  (JR/fdefault this :OF_STR nil)
  (JR/fdefault this :string nil)
    (JR/fset this :LAP_STR "Lap ")
    (JR/fset this :OF_STR " of ")
    (JR/fset this :string (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
  this)

    
(defn jinit_3 [this p_location p_direction p_basicColor]
  (let [ l_location (volatile! p_location) l_direction (volatile! p_direction) l_basicColor (volatile! p_basicColor)]
        (BasicHud/jinit_4 this @l_location @l_direction 2 @l_basicColor) (jinitfields this)
        (JR/fset this :updateMaxHeight 15)
        (JR/fset this :updateMaxWidth 40))
  this)

(defn jnew_3 [p_location p_direction p_basicColor ]
  (let [o (JR/alloc 'LapWidget)] (jinit_3 o p_location p_direction p_basicColor) o))

    
(defn jm_update_1 [this p_lapInfo]
  (let [ l_lapInfo (volatile! p_lapInfo) l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :LAP_STR))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_lapInfo :jm_getCurrentLap_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :OF_STR))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke @l_lapInfo :jm_getTotalLaps_0))
        (JR/fset this :string (JR/to-string-of @l_stringBuffer))))
(JR/signature 'LapWidget :jm_update_1 "Lorg/allbinary/game/layer/hud/LapInfo;" 'jm_update_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'BasicHud this :jm_paintString_2 @l_graphics (JR/fget this :string))))
(JR/signature 'LapWidget :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



