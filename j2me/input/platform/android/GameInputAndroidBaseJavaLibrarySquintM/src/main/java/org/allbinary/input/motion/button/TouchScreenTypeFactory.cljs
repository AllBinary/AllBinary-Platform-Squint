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
;; package org.allbinary.input.motion.button

(ns TouchScreenTypeFactory (:require-macros [JR]))

(JR/register 'TouchScreenTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TouchScreenTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TouchScreenTypeFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TouchScreenTypeFactory/jstatic_instance)))

    
(defn jm_update_1 [this p_activity]
  (let [ l_activity (volatile! p_activity) l_commonStrings (volatile! nil) l_touchScreenFactory (volatile! nil) l_touchScreenTypesFactory (volatile! nil) l_configuration (volatile! nil) l_touchScreen (volatile! nil)]
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_touchScreenFactory (JR/scall 'TouchScreenFactory :jm_getInstance_0))
        (vreset! l_touchScreenTypesFactory (JR/scall 'TouchScreenTypesFactory :jm_getInstance_0))
        (vreset! l_configuration (JR/invoke (JR/invoke @l_activity :jm_getResources_0) :jm_getConfiguration_0))
        (vreset! l_touchScreen (JR/fget @l_configuration :touchscreen))
        (if (JR/eq @l_touchScreen (JR/sget 'Configuration "TOUCHSCREEN_FINGER"))
            (do
            (JR/invoke @l_touchScreenFactory :jm_setTouchScreenType_1 (JR/fget @l_touchScreenTypesFactory :FINGER))
            (if (not (JR/invoke @l_touchScreenFactory :jm_isTouch_0))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 "Not Really Exception: This indicates that a touch screen does exist but is not API8 so we will try it" this (JR/fget @l_commonStrings :PROCESS))
                (JR/invoke @l_touchScreenFactory :jm_setTouch_1 true))))
            (if (JR/eq @l_touchScreen (JR/sget 'Configuration "TOUCHSCREEN_STYLUS"))
            (do
            (JR/invoke @l_touchScreenFactory :jm_setTouchScreenType_1 (JR/fget @l_touchScreenTypesFactory :STYLUS))
            (if (not (JR/invoke @l_touchScreenFactory :jm_isTouch_0))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 "Not Really Exception: This indicates that a touch screen does exist but is not API8 so we will try it" this (JR/fget @l_commonStrings :PROCESS))
                (JR/invoke @l_touchScreenFactory :jm_setTouch_1 true))))
            (if (JR/eq @l_touchScreen (JR/sget 'Configuration "TOUCHSCREEN_NOTOUCH"))
            (do
            (JR/invoke @l_touchScreenFactory :jm_setTouchScreenType_1 (JR/fget @l_touchScreenTypesFactory :NOTOUCH)))
            (if (JR/eq @l_touchScreen (JR/sget 'Configuration "TOUCHSCREEN_UNDEFINED"))
            (do
            (JR/invoke @l_touchScreenFactory :jm_setTouchScreenType_1 (JR/fget @l_touchScreenTypesFactory :UNDEFINED)))))))))
(JR/signature 'TouchScreenTypeFactory :jm_update_1 "Landroid/app/Activity;" 'jm_update_1)



