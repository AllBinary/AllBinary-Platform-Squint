;; Generated Code Do Not Modify
;; package org.allbinary.time

(ns TimeTypeTest (:require-macros [JR]))

(JR/register 'TimeTypeTest nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'TimeTypeTest)] (jinit_0 o) o))

    
(defn jm_millisForHourLocal_1 [p_hour]
  (let [this nil l_hour (volatile! p_hour) l_cal (volatile! nil)]
        (vreset! l_cal (java.util.Calendar/getInstance))
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/HOUR_OF_DAY @l_hour)
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/MINUTE 0)
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/SECOND 0)
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/MILLISECOND 0)
        (JR/invoke @l_cal :jm_getTimeInMillis_0)))

    
(defn jm_isNight_returnsTrue_for_hours_less_than_6_0 [this]
  (let [ l_util (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        nil))

    
(defn jm_isNight_returnsTrue_for_hours_greater_than_18_0 [this]
  (let [ l_util (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        nil))

    
(defn jm_isNight_returnsFalse_for_boundary_hours_6_and_18_0 [this]
  (let [ l_util (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        nil))

    
(defn jm_getNightOrDay_returns_expected_label_0 [this]
  (let [ l_nightUtil (volatile! nil) l_dayUtil (volatile! nil)]
        (vreset! l_nightUtil (TimeTypeTest_TestableTimeTypeUtil/jnew_1 0))
        (JR/scall 'Assertions :jm_assertEquals_2 (JR/fget @l_nightUtil :NIGHT) (JR/invoke @l_nightUtil :jm_getNightOrDay_0))
        (vreset! l_dayUtil (TimeTypeTest_TestableTimeTypeUtil/jnew_1 12))
        (JR/scall 'Assertions :jm_assertEquals_2 (JR/fget @l_dayUtil :DAY) (JR/invoke @l_dayUtil :jm_getNightOrDay_0))))

    
(defn jm_getHourOfDay_long_converts_epoch_to_local_hour_0 [this]
  (let [ l_util (volatile! nil) l_millis (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        (vreset! l_util (TimeTypeUtil/jnew_0))
        nil))

    
(defn jm_isNight_long_expected_ranges_0 [this]
  (let [ l_util (volatile! nil) l_millis (volatile! nil) l_ (volatile! nil) l_h (volatile! nil) l_ (volatile! nil)]
        (vreset! l_util (TimeTypeUtil/jnew_0))
        nil
        nil))

    
(defn jm_getNightOrDay_long_consistency_0 [this]
  (let [ l_util (volatile! nil) l_nightMillis (volatile! nil) l_dayMillis (volatile! nil)]
        (vreset! l_util (TimeTypeUtil/jnew_0))
        (vreset! l_nightMillis (TimeTypeTest/jm_millisForHourLocal_1 0))
        (vreset! l_dayMillis (TimeTypeTest/jm_millisForHourLocal_1 12))
        (JR/scall 'Assertions :jm_assertEquals_2 (JR/fget @l_util :NIGHT) (JR/invoke @l_util :jm_getNightOrDay_1 @l_nightMillis))
        (JR/scall 'Assertions :jm_assertEquals_2 (JR/fget @l_util :DAY) (JR/invoke @l_util :jm_getNightOrDay_1 @l_dayMillis))))

    
(defn jm_boundaries_day_for_long_based_api_0 [this]
  (let [ l_util (volatile! nil) l_millis (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        (vreset! l_util (TimeTypeUtil/jnew_0))
        nil))

    
(defn jm_constants_accessible_and_stable_0 [this]
  (let [ l_util (volatile! nil)]
        (vreset! l_util (TimeTypeUtil/jnew_0))
        (JR/scall 'Assertions :jm_assertEquals_2 "Night" (JR/fget @l_util :NIGHT))
        (JR/scall 'Assertions :jm_assertEquals_2 "Day" (JR/fget @l_util :DAY))))

    
(defn jm_getInstance_returns_same_singleton_0 [this]
  (let [ l_a (volatile! nil) l_b (volatile! nil)]
        (vreset! l_a (JR/scall 'TimeTypeUtil :jm_getInstance_0))
        (vreset! l_b (JR/scall 'TimeTypeUtil :jm_getInstance_0))
        (JR/scall 'Assertions :jm_assertSame_2 @l_a @l_b)))


(ns TimeTypeTest_TestableTimeTypeUtil (:require-macros [JR]))

(JR/register 'TimeTypeTest_TestableTimeTypeUtil 'TimeTypeUtil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :hour 0)
  this)

        
(defn jinit_1 [this p_hour]
  (let [ l_hour (volatile! p_hour)]
    (TimeTypeUtil/jinit_0 this) (jinitfields this)
            (JR/fset this :hour @l_hour))
  this)

(defn jnew_1 [p_hour ]
  (let [o (JR/alloc 'TimeTypeTest_TestableTimeTypeUtil)] (jinit_1 o p_hour) o))

        
(defn jm_getHourOfDay_0 [this]
  (let []
            (JR/fget this :hour)))



