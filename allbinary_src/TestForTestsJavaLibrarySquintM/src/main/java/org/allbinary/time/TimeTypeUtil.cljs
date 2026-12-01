;; Generated Code Do Not Modify
;; package org.allbinary.time

(ns TimeTypeUtil (:require-macros [JR]))

(JR/register 'TimeTypeUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TimeTypeUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NIGHT nil)
  (JR/fdefault this :DAY nil)
    (JR/fset this :NIGHT "Night")
    (JR/fset this :DAY "Day")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TimeTypeUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TimeTypeUtil/jstatic_instance)))

    
(defn jm_isNight_0 [this]
  (let [ l_hoursOfDay (volatile! nil)]
        (vreset! l_hoursOfDay (JR/invoke this :jm_getHourOfDay_0))
        (or (< @l_hoursOfDay 6) (> @l_hoursOfDay 18))))

    
(defn jm_getHourOfDay_0 [this]
  (let [ l_calendar (volatile! nil)]
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/HOUR_OF_DAY)))

    
(defn jm_getNightOrDay_0 [this]
  (let []
        (if (JR/invoke this :jm_isNight_0) (JR/fget this :NIGHT) (JR/fget this :DAY))))

    
(defn jm_getHourOfDay_1 [this p_timeInMillis]
  (let [ l_timeInMillis (volatile! p_timeInMillis) l_calendar (volatile! nil)]
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (JR/invoke @l_calendar :jm_setTimeInMillis_1 @l_timeInMillis)
        (JR/invoke @l_calendar :jm_get_1 java.util.Calendar/HOUR_OF_DAY)))
(JR/signature 'TimeTypeUtil :jm_getHourOfDay_1 "J" 'jm_getHourOfDay_1)

    
(defn jm_isNight_1 [this p_timeInMillis]
  (let [ l_timeInMillis (volatile! p_timeInMillis) l_hoursOfDay (volatile! nil)]
        (vreset! l_hoursOfDay (JR/invoke this :jm_getHourOfDay_1 @l_timeInMillis))
        (or (< @l_hoursOfDay 6) (> @l_hoursOfDay 18))))
(JR/signature 'TimeTypeUtil :jm_isNight_1 "J" 'jm_isNight_1)

    
(defn jm_getNightOrDay_1 [this p_timeInMillis]
  (let [ l_timeInMillis (volatile! p_timeInMillis)]
        (if (JR/invoke this :jm_isNight_1 @l_timeInMillis) (JR/fget this :NIGHT) (JR/fget this :DAY))))
(JR/signature 'TimeTypeUtil :jm_getNightOrDay_1 "J" 'jm_getNightOrDay_1)



