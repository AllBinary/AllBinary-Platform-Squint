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

(ns PreGameLockablePaintable (:require-macros [JR]))

(JR/register 'PreGameLockablePaintable 'LockablePaintable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :halfWidth 0)
  (JR/fdefault this :paintableForm nil)
  this)

    
(defn jinit_2 [this p_paintableForm p_lockedIndex]
  (let [ l_paintableForm (volatile! p_paintableForm) l_lockedIndex (volatile! p_lockedIndex)]
        (LockablePaintable/jinit_1 this @l_lockedIndex) (jinitfields this)
        (JR/fset this :paintableForm @l_paintableForm)
        (JR/fset this :halfWidth (JR/idiv (JR/invoke (JR/invoke (JR/scall 'GameFeatureImageCacheFactory :jm_getInstance_0) :jm_getWithKey_1 (JR/fget (JR/scall 'LockedResources :jm_getInstance_0) :LOCKED_DEMO_GAME_FEATURE_RESOURCE)) :jm_getWidth_0) 2)))
  this)

(defn jnew_2 [p_paintableForm p_lockedIndex ]
  (let [o (JR/alloc 'PreGameLockablePaintable)] (jinit_2 o p_paintableForm p_lockedIndex) o))

    
(defn jm_paint_4 [this p_graphics p_currentIndex p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_currentIndex (volatile! p_currentIndex) l_x (volatile! p_x) l_y (volatile! p_y)]
        (if (and (JR/invoke (JR/scall 'LockedUtil :jm_getInstance_0) :jm_isLocked_0) (>= (JR/invoke (JR/invoke this :jm_getPaintableForm_0) :jm_getSelectedIndex_0) (JR/invoke this :jm_getLockedIndex_0)))
            (do
            (JR/invoke (JR/invoke this :jm_getAnimation_0) :jm_paintXY_3 @l_graphics (int (JR/unchecked-subtract (JR/invoke (JR/invoke this :jm_getPaintableForm_0) :jm_getDx_0) (JR/fget this :halfWidth))) (int (JR/unchecked-add (JR/invoke (JR/invoke this :jm_getPaintableForm_0) :jm_getDy_0) 34)))))))
(JR/signature 'PreGameLockablePaintable :jm_paint_4 "Ljavax/microedition/lcdui/Graphics;III" 'jm_paint_4)

    
(defn jm_getPaintableForm_0 [this]
  (let []
        (JR/fget this :paintableForm)))



