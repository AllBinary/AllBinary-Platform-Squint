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

(ns PCGameInputMapping (:require-macros [JR]))

(JR/register 'PCGameInputMapping 'PersistentInputMapping '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
        (PersistentInputMapping/jinit_1 this (JR/fget (JR/scall 'GamePersistanceStrings :jm_getInstance_0) :SAVED_INPUT_CONFIGURATION_RECORD_ID)) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PCGameInputMapping)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :INIT))
        (JR/scall 'PCKeyFactory :jm_getInstance_0)
        (JR/scall 'TouchMotionGestureFactory :jm_getInstance_0)
        (JR/scall 'TrackballMotionGestureFactory :jm_getInstance_0)
        (JR/scall 'BasicTouchInputFactory :jm_getInstance_0)
        (JR/invoke-super 'PersistentInputMapping this :jm_init_1 @l_abeClientInformation)
        (if (or (== (JR/invoke this :jm_getTotalMapped_0) 0) (JR/invoke this :jm_isDefaultNew_0))
            (do
            (JR/invoke (JR/invoke this :jm_getInputMapping_0) :jm_addMapping_1 (JR/invoke this :jm_getDefault_0))
            (JR/invoke this :jm_save_1 @l_abeClientInformation)))))
(JR/signature 'PCGameInputMapping :jm_init_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_init_1)

    
(defn jm_isDelete_1 [this p_input]
  (let [ l_input (volatile! p_input)]
        (if (JR/eq @l_input (JR/fget (JR/scall 'PCKeyFactory :jm_getInstance_0) :DEL))
            (do
            true)
            (do
            false))))
(JR/signature 'PCGameInputMapping :jm_isDelete_1 "Lorg/allbinary/game/input/Input;" 'jm_isDelete_1)

    
(defn jm_isSystemInput_1 [this p_input]
  (let [ l_input (volatile! p_input)]
        false))
(JR/signature 'PCGameInputMapping :jm_isSystemInput_1 "Lorg/allbinary/game/input/Input;" 'jm_isSystemInput_1)



