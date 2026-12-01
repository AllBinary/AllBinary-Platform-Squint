;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.android.activity

(ns MidletActivityBase (:require-macros [JR]))

(JR/register 'MidletActivityBase 'Activity '[GameFeatureListenerInterface GameInitializedListenerInterface SimpleProgressActivityInterface KeyInputViewCompositeInterface GenericMotionEventVerifyInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (Activity/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'MidletActivityBase)] (jinit_0 o) o))

    
(defn jm_onGameFeatureChange_1 [this p_gameFeatureEvent]
  (let [ l_gameFeatureEvent (volatile! p_gameFeatureEvent)]
        nil))
(JR/signature 'MidletActivityBase :jm_onGameFeatureChange_1 "Lorg/allbinary/game/configuration/event/GameFeatureEvent;" 'jm_onGameFeatureChange_1)

    
(defn jm_onEvent_1 [this p_eventObject]
  (let [ l_eventObject (volatile! p_eventObject)]
        nil))
(JR/signature 'MidletActivityBase :jm_onEvent_1 "Lorg/allbinary/logic/util/event/AllBinaryEventObject;" 'jm_onEvent_1)

    
(defn jm_onGameInitialized_1 [this p_gameInitializedEvent]
  (let [ l_gameInitializedEvent (volatile! p_gameInitializedEvent)]
        nil))
(JR/signature 'MidletActivityBase :jm_onGameInitialized_1 "Lorg/allbinary/game/configuration/event/GameInitializedEvent;" 'jm_onGameInitialized_1)

    
(defn jm_onSetProgress_2 [this p_value p_text]
  (let [ l_value (volatile! p_value) l_text (volatile! p_text)]
        nil))
(JR/signature 'MidletActivityBase :jm_onSetProgress_2 "ILjava/lang/String;" 'jm_onSetProgress_2)

    
(defn jm_onDismissProgress_1 [this p_animationSequence]
  (let [ l_animationSequence (volatile! p_animationSequence)]
        nil))
(JR/signature 'MidletActivityBase :jm_onDismissProgress_1 "[I" 'jm_onDismissProgress_1)

    
(defn jm_onShowProgress_2 [this p_indeterminate p_animationSequence]
  (let [ l_indeterminate (volatile! p_indeterminate) l_animationSequence (volatile! p_animationSequence)]
        nil))
(JR/signature 'MidletActivityBase :jm_onShowProgress_2 "Z[I" 'jm_onShowProgress_2)

    
(defn jm_getRootView_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getView_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_setKeyInputView_1 [this p_keyInputView]
  (let [ l_keyInputView (volatile! p_keyInputView)]
        nil))
(JR/signature 'MidletActivityBase :jm_setKeyInputView_1 "Landroid/view/View;" 'jm_setKeyInputView_1)

    
(defn jm_onGenericMotionEvent_1 [this p_event]
  (let [ l_event (volatile! p_event)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'MidletActivityBase :jm_onGenericMotionEvent_1 "Landroid/view/MotionEvent;" 'jm_onGenericMotionEvent_1)



