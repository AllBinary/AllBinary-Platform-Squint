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
;; package org.allbinary.animation.caption

(ns CaptionIndexedAnimation (:require-macros [JR]))

(JR/register 'CaptionIndexedAnimation 'IndexedAnimation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :animationInterface nil)
  (JR/fdefault this :movieIndexedAnimationInterface nil)
  (JR/fdefault this :captionDx 0)
  (JR/fdefault this :captionDy 0)
  (JR/fdefault this :dx 0)
  (JR/fdefault this :dy 0)
  (JR/fdefault this :time 0)
  (JR/fdefault this :END_EVENT nil)
  (JR/fdefault this :timeDelayHelper nil)
  (JR/fdefault this :player nil)
  this)

    
(defn jinit_9 [this p_animationInterface p_movieIndexedAnimationInterface p_player p_captionDx p_captionDy p_dx p_dy p_time p_animationBehavior]
  (let [ l_animationInterface (volatile! p_animationInterface) l_movieIndexedAnimationInterface (volatile! p_movieIndexedAnimationInterface) l_player (volatile! p_player) l_captionDx (volatile! p_captionDx) l_captionDy (volatile! p_captionDy) l_dx (volatile! p_dx) l_dy (volatile! p_dy) l_time (volatile! p_time) l_animationBehavior (volatile! p_animationBehavior) l_timePerFrame (volatile! nil)]
        (IndexedAnimation/jinit_1 this @l_animationBehavior) (jinitfields this)
        (JR/fset this :animationInterface @l_animationInterface)
        (JR/fset this :movieIndexedAnimationInterface @l_movieIndexedAnimationInterface)
        (JR/fset this :captionDx @l_captionDx)
        (JR/fset this :captionDy @l_captionDy)
        (JR/fset this :dx @l_dx)
        (JR/fset this :dy @l_dy)
        (JR/fset this :time @l_time)
        (JR/fset this :END_EVENT (AllBinaryEventObject/jnew_1 this))
        (vreset! l_timePerFrame (JR/idiv (JR/fget this :time) (JR/invoke this :jm_getSize_0)))
        (JR/fset this :timeDelayHelper (TimeDelayHelper/jnew_1 @l_timePerFrame))
        (JR/fset this :player @l_player)
        (JR/invoke (JR/fget this :player) :jm_start_0))
  this)

(defn jnew_9 [p_animationInterface p_movieIndexedAnimationInterface p_player p_captionDx p_captionDy p_dx p_dy p_time p_animationBehavior ]
  (let [o (JR/alloc 'CaptionIndexedAnimation)] (jinit_9 o p_animationInterface p_movieIndexedAnimationInterface p_player p_captionDx p_captionDy p_dx p_dy p_time p_animationBehavior) o))

    
(defn jm_nextFrame_0 [this]
  (let []
        (if (JR/invoke (JR/fget this :timeDelayHelper) :jm_isTime_1 (JR/fget (JR/scall 'GameTickTimeDelayHelperFactory :jm_getInstance_0) :startTime))
            (do
            (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_nextFrame_0)))
        (if (JR/invoke this :jm_isLastFrame_0)
            (do
            (JR/invoke (JR/scall 'AnimationEventHandler :jm_getInstance_0) :jm_fireEvent_1 (JR/fget this :END_EVENT))))))

    
(defn jm_isLastFrame_0 [this]
  (let []
        (if (JR/eq (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_getFrame_0) (int (JR/unchecked-subtract (JR/invoke this :jm_getSize_0) 1)))
            (do
            true)
            (do
            false))))

    
(defn jm_previousFrame_0 [this]
  (let []
        (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_previousFrame_0)))

    
(defn jm_setFrame_1 [this p_index]
  (let [ l_index (volatile! p_index)]
        (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_setFrame_1 @l_index)))
(JR/signature 'CaptionIndexedAnimation :jm_setFrame_1 "I" 'jm_setFrame_1)

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_getFrame_0)))

    
(defn jm_getSize_0 [this]
  (let []
        (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_getSize_0)))

    
(defn jm_setSequence_1 [this p_sequence]
  (let [ l_sequence (volatile! p_sequence)]
        nil))
(JR/signature 'CaptionIndexedAnimation :jm_setSequence_1 "[I" 'jm_setSequence_1)

    
(defn jm_getSequence_0 [this]
  (let []
        (JR/scall 'PrimitiveIntUtil :jm_getArrayInstance_0)))

    
(defn jm_paintXY_3 [this p_graphics p_x p_y]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y)]
        (JR/invoke (JR/fget this :animationInterface) :jm_paintXY_3 @l_graphics (int (JR/unchecked-add @l_x (JR/fget this :captionDx))) (int (JR/unchecked-add @l_y (JR/fget this :captionDy))))
        (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_paintXY_3 @l_graphics (int (JR/unchecked-add (int (JR/unchecked-add @l_x (JR/fget this :captionDx))) (JR/fget this :dx))) (int (JR/unchecked-add (int (JR/unchecked-add @l_y (JR/fget this :captionDy))) (JR/fget this :dy))))))
(JR/signature 'CaptionIndexedAnimation :jm_paintXY_3 "Ljavax/microedition/lcdui/Graphics;II" 'jm_paintXY_3)

    
(defn jm_paintThreedXYZ_4 [this p_graphics p_x p_y p_z]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        (JR/invoke (JR/fget this :animationInterface) :jm_paintThreedXYZ_4 @l_graphics (int (JR/unchecked-add @l_x (JR/fget this :captionDx))) (int (JR/unchecked-add @l_y (JR/fget this :captionDy))) @l_z)
        (JR/invoke (JR/fget this :movieIndexedAnimationInterface) :jm_paintThreedXYZ_4 @l_graphics (int (JR/unchecked-add (int (JR/unchecked-add @l_x (JR/fget this :captionDx))) (JR/fget this :dx))) (int (JR/unchecked-add (int (JR/unchecked-add @l_y (JR/fget this :captionDy))) (JR/fget this :dy))) @l_z)))
(JR/signature 'CaptionIndexedAnimation :jm_paintThreedXYZ_4 "Ljavax/microedition/lcdui/Graphics;III" 'jm_paintThreedXYZ_4)



