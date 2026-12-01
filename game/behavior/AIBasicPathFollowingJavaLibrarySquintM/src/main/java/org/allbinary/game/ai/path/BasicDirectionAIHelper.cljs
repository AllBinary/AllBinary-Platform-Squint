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
;; package org.allbinary.game.ai.path

(ns BasicDirectionAIHelper (:require-macros [JR]))

(JR/register 'BasicDirectionAIHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :angleInfo nil)
  this)

    
(defn jinit_2 [this p_name p_angleInfo]
  (let [ l_name (volatile! p_name) l_angleInfo (volatile! p_angleInfo)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :angleInfo @l_angleInfo))
  this)

(defn jnew_2 [p_name p_angleInfo ]
  (let [o (JR/alloc 'BasicDirectionAIHelper)] (jinit_2 o p_name p_angleInfo) o))

    
(defn jm_turnAI_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_keyDirection (volatile! nil) l_directionAngle (volatile! nil) l_angle (volatile! nil) l_degrees (volatile! nil)]
        (vreset! l_keyDirection (int (JR/unchecked-negate (JR/c2i 1))))
        (vreset! l_directionAngle (JR/invoke (JR/invoke (JR/fget this :angleInfo) :jm_getAngleIncrementInfo_0) :jm_getFrameAngle_1 @l_frame))
        (vreset! l_angle (JR/invoke (JR/fget this :angleInfo) :jm_getAngle_0))
        (vreset! l_degrees (abs (int (JR/unchecked-subtract @l_directionAngle @l_angle))))
        (if (< @l_degrees 180)
            (do
            (if (> @l_angle @l_directionAngle)
                (do
                (vreset! l_keyDirection (JR/sget 'Canvas "LEFT")))
                (if (< @l_angle @l_directionAngle)
                (do
                (vreset! l_keyDirection (JR/sget 'Canvas "RIGHT"))))))
            (do
            (if (> @l_angle @l_directionAngle)
                (do
                (vreset! l_keyDirection (JR/sget 'Canvas "RIGHT")))
                (if (< @l_angle @l_directionAngle)
                (do
                (vreset! l_keyDirection (JR/sget 'Canvas "LEFT")))))))
        @l_keyDirection))
(JR/signature 'BasicDirectionAIHelper :jm_turnAI_1 "I" 'jm_turnAI_1)

    
(defn jm_getAIKeyPressed_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_angle (volatile! nil)]
        (vreset! l_angle (JR/i16 (JR/invoke (JR/invoke (JR/fget this :angleInfo) :jm_getAngleIncrementInfo_0) :jm_getFrameAngle_1 (JR/invoke @l_frame :jm_intValue_0))))
        (if (not (== (JR/invoke (JR/fget this :angleInfo) :jm_getAngle_0) @l_angle))
            (do
            (JR/invoke this :jm_turnAI_1 (JR/invoke @l_frame :jm_intValue_0)))
            (do
            (JR/sget 'Canvas "UP")))))
(JR/signature 'BasicDirectionAIHelper :jm_getAIKeyPressed_1 "Ljava/lang/Integer;" 'jm_getAIKeyPressed_1)

    
(defn jm_getAIKeyPressedFromDirection_1 [this p_geographicMapDirectionData]
  (let [ l_geographicMapDirectionData (volatile! p_geographicMapDirectionData) l_keyDirection (volatile! nil) l_angleIncrementInfo (volatile! nil) l_directionFactory (volatile! nil)]
        (vreset! l_keyDirection (int (JR/unchecked-negate (JR/c2i 1))))
        (vreset! l_angleIncrementInfo (JR/invoke (JR/fget this :angleInfo) :jm_getAngleIncrementInfo_0))
        (vreset! l_directionFactory (JR/scall 'DirectionFactory :jm_getInstance_0))
        (if (JR/eq @l_geographicMapDirectionData (JR/fget @l_directionFactory :DOWN))
            (do
            (vreset! l_keyDirection (JR/invoke this :jm_getAIKeyPressed_1 (JR/fget @l_angleIncrementInfo :DOWN_FRAME))))
            (if (JR/eq @l_geographicMapDirectionData (JR/fget @l_directionFactory :UP))
            (do
            (vreset! l_keyDirection (JR/invoke this :jm_getAIKeyPressed_1 (JR/fget @l_angleIncrementInfo :UP_FRAME))))
            (if (JR/eq @l_geographicMapDirectionData (JR/fget @l_directionFactory :LEFT))
            (do
            (vreset! l_keyDirection (JR/invoke this :jm_getAIKeyPressed_1 (JR/fget @l_angleIncrementInfo :LEFT_FRAME))))
            (if (JR/eq @l_geographicMapDirectionData (JR/fget @l_directionFactory :RIGHT))
            (do
            (vreset! l_keyDirection (JR/invoke this :jm_getAIKeyPressed_1 (JR/fget @l_angleIncrementInfo :RIGHT_FRAME))))))))
        @l_keyDirection))
(JR/signature 'BasicDirectionAIHelper :jm_getAIKeyPressedFromDirection_1 "Lorg/allbinary/direction/Direction;" 'jm_getAIKeyPressedFromDirection_1)

    
(defn jm_getAngleInfoP_0 [this]
  (let []
        (JR/fget this :angleInfo)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))



