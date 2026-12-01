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

(ns ImageHealthGraphic (:require-macros [JR]))

(JR/register 'ImageHealthGraphic 'HealthGraphic '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :image nil)
  this)

    
(defn jinit_4 [this p_animationInterface p_healthInterface p_location p_direction]
  (let [ l_animationInterface (volatile! p_animationInterface) l_healthInterface (volatile! p_healthInterface) l_location (volatile! p_location) l_direction (volatile! p_direction) l_imageCacheFactory (volatile! nil) l_numOfHealth (volatile! nil) l_index (volatile! nil)]
        (HealthGraphic/jinit_4 this @l_animationInterface @l_healthInterface @l_location @l_direction) (jinitfields this)
        (JR/fset this :image (JR/anew "Object" 1 (JR/invoke (JR/fget this :healthInterface) :jm_getMaxHealth_0)))
        (vreset! l_imageCacheFactory (JR/scall 'ImageCacheFactory :jm_getInstance_0))
        (do (vreset! l_numOfHealth 0)
            (JR/jfor false false (<= @l_numOfHealth (JR/fget this :max)) (do (JR/vinc l_numOfHealth 1 :int false))
            (JR/aset* (JR/fget this :image) @l_numOfHealth (JR/invoke @l_imageCacheFactory :jm_get_3 this (int (JR/unchecked-add @l_numOfHealth (JR/imul 1 10))) 10))))
        (do (vreset! l_numOfHealth 0)
            (JR/jfor false false (<= @l_numOfHealth (JR/fget this :max)) (do (JR/vinc l_numOfHealth 1 :int false))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_numOfHealth) (do (JR/vinc l_index 1 :int false))
                (JR/invoke (JR/fget this :animationInterface) :jm_paint_3 (JR/invoke (JR/aget* (JR/fget this :image) @l_numOfHealth) :jm_getGraphics_0) (JR/imul @l_numOfHealth 10) 0))))))
  this)

(defn jnew_4 [p_animationInterface p_healthInterface p_location p_direction ]
  (let [o (JR/alloc 'ImageHealthGraphic)] (jinit_4 o p_animationInterface p_healthInterface p_location p_direction) o))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke @l_graphics :jm_drawImage_4 (JR/aget* (JR/fget this :image) (JR/fget this :max)) (JR/fget this :x) (JR/fget this :y) (JR/sget 'Anchor "TOP_LEFT"))))
(JR/signature 'ImageHealthGraphic :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



