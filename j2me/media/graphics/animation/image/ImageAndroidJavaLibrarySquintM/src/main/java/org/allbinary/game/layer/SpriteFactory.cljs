;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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

(ns SpriteFactory (:require-macros [JR]))

(JR/register 'SpriteFactory nil '[SpriteFactoryInterface])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SpriteFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'SpriteFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SpriteFactory/jstatic_instance)))

    
(defn jm_createSprite_3 [this p_image p_frameWidth p_frameHeight]
  (let [ l_image (volatile! p_image) l_frameWidth (volatile! p_frameWidth) l_frameHeight (volatile! p_frameHeight)]
        (Sprite/jnew_5 @l_image @l_frameWidth @l_frameHeight (JR/idiv (JR/invoke @l_image :jm_getWidth_0) @l_frameWidth) (JR/idiv (JR/invoke @l_image :jm_getHeight_0) @l_frameHeight))))
(JR/signature 'SpriteFactory :jm_createSprite_3 "Ljavax/microedition/lcdui/Image;II" 'jm_createSprite_3)



