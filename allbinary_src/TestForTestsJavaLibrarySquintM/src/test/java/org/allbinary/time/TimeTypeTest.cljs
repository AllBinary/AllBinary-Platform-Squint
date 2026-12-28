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
  (let [this nil l_hour p_hour l_cal (volatile! nil)]
        (vreset! l_cal (java.util.Calendar/getInstance))
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/HOUR_OF_DAY l_hour)
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/MINUTE 0)
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/SECOND 0)
        (JR/invoke @l_cal :jm_set_2 java.util.Calendar/MILLISECOND 0)
        (JR/invoke @l_cal :jm_getTimeInMillis_0)))

    
(defn jm_isNight_returnsTrue_for_hours_less_than_6_0 [this]
  (let [ l_util (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        (let [jfe_N67056 (JR/afrom "INT" 1 [0 1 2 3 4 5]) jfi_N67056 (volatile! 0)]
            (JR/jfor false false (< @jfi_N67056 (JR/alen jfe_N67056)) (vswap! jfi_N67056 inc) (vreset! l_h (JR/aget* jfe_N67056 @jfi_N67056))
            (vreset! l_util (TimeTypeTest_TestableTimeTypeUtil/jnew_1 @l_h))
            (JR/scall 'Assertions :jm_assertTrue_2 (JR/invoke @l_util :jm_isNight_0) (str (JR/s "Expected night for hour=") (JR/s @l_h)))))))

    
(defn jm_isNight_returnsTrue_for_hours_greater_than_18_0 [this]
  (let [ l_util (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        (let [jfe_N67278 (JR/afrom "INT" 1 [19 20 21 22 23]) jfi_N67278 (volatile! 0)]
            (JR/jfor false false (< @jfi_N67278 (JR/alen jfe_N67278)) (vswap! jfi_N67278 inc) (vreset! l_h (JR/aget* jfe_N67278 @jfi_N67278))
            (vreset! l_util (TimeTypeTest_TestableTimeTypeUtil/jnew_1 @l_h))
            (JR/scall 'Assertions :jm_assertTrue_2 (JR/invoke @l_util :jm_isNight_0) (str (JR/s "Expected night for hour=") (JR/s @l_h)))))))

    
(defn jm_isNight_returnsFalse_for_boundary_hours_6_and_18_0 [this]
  (let [ l_util (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        (let [jfe_N67496 (JR/afrom "INT" 1 [6 18]) jfi_N67496 (volatile! 0)]
            (JR/jfor false false (< @jfi_N67496 (JR/alen jfe_N67496)) (vswap! jfi_N67496 inc) (vreset! l_h (JR/aget* jfe_N67496 @jfi_N67496))
            (vreset! l_util (TimeTypeTest_TestableTimeTypeUtil/jnew_1 @l_h))
            (JR/scall 'Assertions :jm_assertFalse_2 (JR/invoke @l_util :jm_isNight_0) (str (JR/s "Expected day for boundary hour=") (JR/s @l_h)))))))

    
(defn jm_getNightOrDay_returns_expected_label_0 [this]
  (let [ l_nightUtil (volatile! nil) l_dayUtil (volatile! nil)]
        (vreset! l_nightUtil (TimeTypeTest_TestableTimeTypeUtil/jnew_1 0))
        (JR/scall 'Assertions :jm_assertEquals_2 (JR/fget @l_nightUtil :NIGHT) (JR/invoke @l_nightUtil :jm_getNightOrDay_0))
        (vreset! l_dayUtil (TimeTypeTest_TestableTimeTypeUtil/jnew_1 12))
        (JR/scall 'Assertions :jm_assertEquals_2 (JR/fget @l_dayUtil :DAY) (JR/invoke @l_dayUtil :jm_getNightOrDay_0))))

    
(defn jm_getHourOfDay_long_converts_epoch_to_local_hour_0 [this]
  (let [ l_util (volatile! nil) l_millis (volatile! nil) l_ (volatile! nil) l_h (volatile! nil)]
        (vreset! l_util (TimeTypeUtil/jnew_0))
        (let [jfe_N67984 (JR/afrom "INT" 1 [0 6 12 18 23]) jfi_N67984 (volatile! 0)]
            (JR/jfor false false (< @jfi_N67984 (JR/alen jfe_N67984)) (vswap! jfi_N67984 inc) (vreset! l_h (JR/aget* jfe_N67984 @jfi_N67984))
            (vreset! l_millis (TimeTypeTest/jm_millisForHourLocal_1 @l_h))
            (JR/scall 'Assertions :jm_assertEquals_3 @l_h (JR/invoke @l_util :jm_getHourOfDay_1 @l_millis) (str (JR/s "Hour mismatch for h=") (JR/s @l_h)))))))

    
(defn jm_isNight_long_expected_ranges_0 [this]
  (let [ l_util (volatile! nil) l_millis (volatile! nil) l_ (volatile! nil) l_h (volatile! nil) l_ (volatile! nil)]
        (vreset! l_util (TimeTypeUtil/jnew_0))
        (let [jfe_N68260 (JR/afrom "INT" 1 [0 1 2 3 4 5 19 20 21 22 23]) jfi_N68260 (volatile! 0)]
            (JR/jfor false false (< @jfi_N68260 (JR/alen jfe_N68260)) (vswap! jfi_N68260 inc) (vreset! l_h (JR/aget* jfe_N68260 @jfi_N68260))
            (vreset! l_millis (TimeTypeTest/jm_millisForHourLocal_1 @l_h))
            (JR/scall 'Assertions :jm_assertTrue_2 (JR/invoke @l_util :jm_isNight_1 @l_millis) (str (JR/s "Expected night for hour=") (JR/s @l_h)))))
        (let [jfe_N68476 (JR/afrom "INT" 1 [6 7 12 18]) jfi_N68476 (volatile! 0)]
            (JR/jfor false false (< @jfi_N68476 (JR/alen jfe_N68476)) (vswap! jfi_N68476 inc) (vreset! l_h (JR/aget* jfe_N68476 @jfi_N68476))
            (vreset! l_millis (TimeTypeTest/jm_millisForHourLocal_1 @l_h))
            (JR/scall 'Assertions :jm_assertFalse_2 (JR/invoke @l_util :jm_isNight_1 @l_millis) (str (JR/s "Expected day for hour=") (JR/s @l_h)))))))

    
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
        (let [jfe_N69048 (JR/afrom "INT" 1 [6 18]) jfi_N69048 (volatile! 0)]
            (JR/jfor false false (< @jfi_N69048 (JR/alen jfe_N69048)) (vswap! jfi_N69048 inc) (vreset! l_h (JR/aget* jfe_N69048 @jfi_N69048))
            (vreset! l_millis (TimeTypeTest/jm_millisForHourLocal_1 @l_h))
            (JR/scall 'Assertions :jm_assertFalse_1 (JR/invoke @l_util :jm_isNight_1 @l_millis))
            (JR/scall 'Assertions :jm_assertEquals_2 (JR/fget @l_util :DAY) (JR/invoke @l_util :jm_getNightOrDay_1 @l_millis))))))

    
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
  (let [ l_hour p_hour]
    (TimeTypeUtil/jinit_0 this) (jinitfields this)
            (JR/fset this :hour l_hour))
  this)

(defn jnew_1 [p_hour ]
  (let [o (JR/alloc 'TimeTypeTest_TestableTimeTypeUtil)] (jinit_1 o p_hour) o))

        
(defn jm_getHourOfDay_0 [this]
  (let []
            (JR/fget this :hour)))



