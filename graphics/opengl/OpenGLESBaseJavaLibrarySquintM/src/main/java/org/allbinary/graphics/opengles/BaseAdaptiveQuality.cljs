;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

(ns BaseAdaptiveQuality (:require-macros [JR]))

(JR/register 'BaseAdaptiveQuality nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :QUALITY nil)
  (JR/fdefault this :CACHED nil)
  (JR/fdefault this :START_METHOD nil)
  (JR/fdefault this :MEASURED nil)
  (JR/fdefault this :SCENE nil)
  (JR/fdefault this :DEMO nil)
  (JR/fdefault this :AVERAGE_MS nil)
  (JR/fdefault this :TARGET_MS nil)
  (JR/fdefault this :LATE_PERCENT nil)
  (JR/fdefault this :STABLE nil)
  (JR/fdefault this :NEXT_LAUNCH nil)
  (JR/fdefault this :MEASURE_METHOD nil)
  (JR/fdefault this :sampler nil)
  (JR/fdefault this :source nil)
  (JR/fdefault this :tag nil)
  (JR/fdefault this :saved 0)
  (JR/fdefault this :qualityLevel 0)
  (JR/fdefault this :reportedStable false)
  (JR/fdefault this :lastScene 0)
  (JR/fdefault this :pendingLegacy false)
    (JR/fset this :QUALITY " quality=")
    (JR/fset this :CACHED " cached=")
    (JR/fset this :START_METHOD "start")
    (JR/fset this :MEASURED " measured=")
    (JR/fset this :SCENE " scene=")
    (JR/fset this :DEMO "demo")
    (JR/fset this :AVERAGE_MS " averageMs=")
    (JR/fset this :TARGET_MS " targetMs=")
    (JR/fset this :LATE_PERCENT " latePercent=")
    (JR/fset this :STABLE " stable=")
    (JR/fset this :NEXT_LAUNCH " nextLaunch=")
    (JR/fset this :MEASURE_METHOD "measure")
    (JR/fset this :sampler (FrameQuality/jnew_0))
  this)

    
(defn jinit_2 [this p_source p_tag]
  (let [ l_source p_source l_tag p_tag]
    nil (jinitfields this)
        (JR/fset this :source l_source)
        (JR/fset this :tag l_tag))
  this)

(defn jnew_2 [p_source p_tag ]
  (let [o (JR/alloc 'BaseAdaptiveQuality)] (jinit_2 o p_source p_tag) o))

    
(defn jm_restore_1 [this p_saved]
  (let [ l_saved p_saved]
        (JR/fset this :saved l_saved)
        (JR/fset this :qualityLevel (if (and (>= l_saved (JR/sget 'FrameQuality "LEGACY")) (<= l_saved (JR/sget 'FrameQuality "ULTRA"))) l_saved (JR/sget 'FrameQuality "ULTRA")))))
(JR/signature 'BaseAdaptiveQuality :jm_restore_1 "I" 'jm_restore_1)

    
(defn jm_save_1 [this p_level]
  (let [ l_level p_level]
        nil))
(JR/signature 'BaseAdaptiveQuality :jm_save_1 "I" 'jm_save_1)

    
(defn jm_qualityLevel_0 [this]
  (let []
        (JR/fget this :qualityLevel)))

    
(defn jm_legacy_0 [this]
  (let []
        (== (JR/fget this :qualityLevel) (JR/sget 'FrameQuality "LEGACY"))))

    
(defn jm_start_1 [this p_maximum]
  (let [ l_maximum p_maximum]
        (JR/fset this :qualityLevel (min l_maximum (JR/fget this :qualityLevel)))
        (JR/invoke (JR/fget this :sampler) :jm_reset_0)
        (JR/fset this :lastScene (JR/sget 'FrameQuality "NONE"))
        (JR/fset this :reportedStable false)
        (JR/invoke (JR/scall 'LogUtil :jm_getInstance_0) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :tag)) :jm_append_1 (JR/fget this :QUALITY)) :jm_append_1 (JR/scall 'FrameQuality :jm_name_1 (JR/fget this :qualityLevel))) :jm_append_1 (JR/fget this :CACHED)) :jm_appendboolean_1 (== (JR/fget this :saved) (JR/fget this :qualityLevel)))) this (JR/fget this :START_METHOD))))
(JR/signature 'BaseAdaptiveQuality :jm_start_1 "I" 'jm_start_1)

    
(defn jm_samplingDemo_0 [this]
  (let [](JR/method
        (if (JR/eq (JR/invoke (JR/fget this :source) :jm_scene_0) (JR/sget 'FrameQuality "DEMO"))
            (do
            (JR/jreturn true)))
        (if (not (JR/eq (JR/fget this :lastScene) (JR/sget 'FrameQuality "NONE")))
            (do
            (JR/fset this :lastScene (JR/sget 'FrameQuality "NONE"))
            (JR/invoke (JR/fget this :sampler) :jm_reset_0)
            (JR/fset this :reportedStable false)))
        false)))

    
(defn jm_measure_3 [this p_now p_drewScene p_canRestartDemo]
  (let [ l_now p_now l_drewScene p_drewScene l_canRestartDemo p_canRestartDemo l_scene (volatile! nil) l_target (volatile! nil) l_result (volatile! nil) l_stable (volatile! nil)](JR/method
        (if (or (BaseAdaptiveQuality/jm_legacy_0 this) (JR/fget this :pendingLegacy))
            (do
            (JR/jreturn false)))
        (vreset! l_scene (if l_drewScene (JR/invoke (JR/fget this :source) :jm_scene_0) (JR/sget 'FrameQuality "NONE")))
        (if (not (== @l_scene (JR/fget this :lastScene)))
            (do
            (JR/fset this :lastScene @l_scene)
            (JR/fset this :reportedStable false)
            (JR/invoke (JR/fget this :sampler) :jm_reset_0)))
        (if (not (JR/eq @l_scene (JR/sget 'FrameQuality "DEMO")))
            (do
            (JR/jreturn false)))
        (vreset! l_target (JR/invoke (JR/fget this :source) :jm_targetMs_0))
        (vreset! l_result (JR/invoke (JR/fget this :sampler) :jm_sample_4 l_now @l_scene @l_target (JR/fget this :qualityLevel)))
        (if (< @l_result 0)
            (do
            (JR/jreturn false)))
        (vreset! l_stable (== @l_result (JR/fget this :qualityLevel)))
        (if (and @l_stable (JR/fget this :reportedStable))
            (do
            (JR/jreturn false)))
        (JR/fset this :reportedStable @l_stable)
        (JR/fset this :pendingLegacy (and (== @l_result (JR/sget 'FrameQuality "LEGACY")) (not l_canRestartDemo)))
        (JR/invoke (JR/scall 'LogUtil :jm_getInstance_0) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :tag)) :jm_append_1 (JR/fget this :MEASURED)) :jm_append_1 (JR/scall 'FrameQuality :jm_name_1 (JR/fget this :qualityLevel))) :jm_append_1 (JR/fget this :SCENE)) :jm_append_1 (JR/fget this :DEMO)) :jm_append_1 (JR/fget this :AVERAGE_MS)) :jm_appendint_1 (JR/invoke (JR/fget this :sampler) :jm_averageMs_0)) :jm_append_1 (JR/fget this :TARGET_MS)) :jm_appendint_1 @l_target) :jm_append_1 (JR/fget this :LATE_PERCENT)) :jm_appendint_1 (JR/invoke (JR/fget this :sampler) :jm_latePercent_0)) :jm_append_1 (JR/fget this :QUALITY)) :jm_append_1 (JR/scall 'FrameQuality :jm_name_1 @l_result)) :jm_append_1 (JR/fget this :STABLE)) :jm_appendboolean_1 @l_stable) :jm_append_1 (JR/fget this :NEXT_LAUNCH)) :jm_appendboolean_1 (JR/fget this :pendingLegacy))) this (JR/fget this :MEASURE_METHOD))
        (if (not (== @l_result (JR/fget this :saved)))
            (do
            (JR/invoke this :jm_save_1 @l_result)
            (JR/fset this :saved @l_result)))
        (if (or @l_stable (JR/fget this :pendingLegacy))
            (do
            (JR/jreturn false)))
        (JR/fset this :qualityLevel @l_result)
        true)))
(JR/signature 'BaseAdaptiveQuality :jm_measure_3 "JZZ" 'jm_measure_3)

    
(defn jm_scaledSize_2 [p_size p_level]
  (let [this nil l_size p_size l_level p_level](JR/method
        (if (or (== l_level (JR/sget 'FrameQuality "LOW")) (== l_level (JR/sget 'FrameQuality "MEDIUM")))
            (do
            (JR/jreturn (max 1 (JR/idiv (JR/imul l_size (if (== l_level (JR/sget 'FrameQuality "MEDIUM")) 3 2)) 4)))))
        l_size)))



