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
;; package org.allbinary.android.input.motion.button

(ns TouchButtonAndroidResources (:require-macros [JR]))

(JR/register 'TouchButtonAndroidResources 'Init '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (Init/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TouchButtonAndroidResources)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let [ l_resourceUtil (volatile! nil) l_androidResources (volatile! nil) l_RESOURCE_STRING_ARRAY (volatile! nil) l_RESOURCE_ARRAY (volatile! nil) l_index (volatile! nil)]
        (vreset! l_resourceUtil (JR/scall 'ResourceUtil :jm_getInstance_0))
        (vreset! l_androidResources (JR/scall 'AndroidResources :jm_getInstance_0))
        (vreset! l_RESOURCE_STRING_ARRAY (JR/afrom "Object" 1 [(JR/scall 'TouchButtonBlankResource :jm_getInstance_0) (JR/scall 'TouchButtonGenericActionResource :jm_getInstance_0) (JR/scall 'TouchButtonStartResource :jm_getInstance_0) (JR/scall 'TouchButtonUpResource :jm_getInstance_0) (JR/scall 'TouchButtonDownResource :jm_getInstance_0) (JR/scall 'TouchButtonTurnLeftResource :jm_getInstance_0) (JR/scall 'TouchButtonTurnRightResource :jm_getInstance_0) (JR/scall 'TouchButtonStrafeLeftResource :jm_getInstance_0) (JR/scall 'TouchButtonStrafeRightResource :jm_getInstance_0)]))
        (vreset! l_RESOURCE_ARRAY (JR/anew "INT" 1 (JR/alen @l_RESOURCE_STRING_ARRAY)))
        (if (== (JR/fget (JR/scall 'CommonButtons :jm_getInstance_0) :STANDARD_BUTTON_SIZE) 128)
            (do
            (JR/aset* @l_RESOURCE_ARRAY 0 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 1 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_generic_action_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 2 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_start_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 3 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_up_arrow_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 4 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_down_arrow_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 5 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_turn_left_arrow_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 6 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_turn_right_arrow_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 7 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_strafe_left_arrow_128_by_128))
            (JR/aset* @l_RESOURCE_ARRAY 8 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_strafe_right_arrow_128_by_128))
            (if (JR/invoke (JR/invoke (JR/scall 'OperatingSystemFactory :jm_getInstance_0) :jm_getOperatingSystemInstance_0) :jm_isOverScan_0)
                (do
                (JR/invoke @l_resourceUtil :jm_addResource_2 (JR/fget (JR/aget* @l_RESOURCE_STRING_ARRAY 2) :HINT) (JR/s (JR/fget (JR/fget @l_androidResources :raw) :ouya_o))))))
            (do
            (JR/aset* @l_RESOURCE_ARRAY 0 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 1 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_generic_action_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 2 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_start_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 3 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_up_arrow_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 4 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_down_arrow_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 5 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_turn_left_arrow_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 6 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_turn_right_arrow_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 7 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_strafe_left_arrow_64_by_64))
            (JR/aset* @l_RESOURCE_ARRAY 8 (JR/fget (JR/fget @l_androidResources :raw) :touch_button_strafe_right_arrow_64_by_64))))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen @l_RESOURCE_ARRAY)) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_resourceUtil :jm_addResource_2 (JR/fget (JR/aget* @l_RESOURCE_STRING_ARRAY @l_index) :RESOURCE) (JR/s (JR/aget* @l_RESOURCE_ARRAY @l_index)))))))



