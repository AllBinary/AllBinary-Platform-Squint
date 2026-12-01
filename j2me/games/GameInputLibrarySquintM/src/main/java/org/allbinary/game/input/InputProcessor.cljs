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
;; package org.allbinary.game.input

(ns InputProcessor (:require-macros [JR]))

(JR/register 'InputProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :gameInputStrings nil)
    (JR/fset this :gameInputStrings (JR/scall 'GameInputStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InputProcessor)] (jinit_0 o) o))

    
(defn jm_keyPressedByDevice_2 [this p_keyCode p_deviceId]
  (let [ l_keyCode (volatile! p_keyCode) l_deviceId (volatile! p_deviceId)]
        nil))
(JR/signature 'InputProcessor :jm_keyPressedByDevice_2 "II" 'jm_keyPressedByDevice_2)

    
(defn jm_keyReleasedByDevice_3 [this p_canvas p_keyCode p_deviceId]
  (let [ l_canvas (volatile! p_canvas) l_keyCode (volatile! p_keyCode) l_deviceId (volatile! p_deviceId)]
        nil))
(JR/signature 'InputProcessor :jm_keyReleasedByDevice_3 "Ljavax/microedition/lcdui/Canvas;II" 'jm_keyReleasedByDevice_3)



