;; Generated Code Do Not Modify
;; package org.allbinary.graphics.opengles

;; Sample only consecutive frames from the same driving scene. Times are monotonic milliseconds. 
(ns FrameQuality (:require-macros [JR]))

(JR/register 'FrameQuality nil '[])

(def jsv_LEGACY (atom 0))
(def jsv_LOW (atom 0))
(def jsv_MEDIUM (atom 0))
(def jsv_HIGH (atom 0))
(def jsv_ULTRA (atom 0))
(def jsv_NONE (atom 0))
(def jsv_DEMO (atom 0))
(def jsv_GAME_START (atom 0))
(def jsv_NAMES (atom nil))
(def jsv_WINDOW_MS (atom 0))
(def jsv_CLOCK_TOLERANCE_MS (atom 0))
(def jsv_LATE_LIMIT_PERCENT (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_LEGACY [] (JR/ensure-init jclinit-state jclinit) @jsv_LEGACY)
(defn jstatic_set_LEGACY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LEGACY v))
(defn jstatic_LOW [] (JR/ensure-init jclinit-state jclinit) @jsv_LOW)
(defn jstatic_set_LOW [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LOW v))
(defn jstatic_MEDIUM [] (JR/ensure-init jclinit-state jclinit) @jsv_MEDIUM)
(defn jstatic_set_MEDIUM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MEDIUM v))
(defn jstatic_HIGH [] (JR/ensure-init jclinit-state jclinit) @jsv_HIGH)
(defn jstatic_set_HIGH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_HIGH v))
(defn jstatic_ULTRA [] (JR/ensure-init jclinit-state jclinit) @jsv_ULTRA)
(defn jstatic_set_ULTRA [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ULTRA v))
(defn jstatic_NONE [] (JR/ensure-init jclinit-state jclinit) @jsv_NONE)
(defn jstatic_set_NONE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NONE v))
(defn jstatic_DEMO [] (JR/ensure-init jclinit-state jclinit) @jsv_DEMO)
(defn jstatic_set_DEMO [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEMO v))
(defn jstatic_GAME_START [] (JR/ensure-init jclinit-state jclinit) @jsv_GAME_START)
(defn jstatic_set_GAME_START [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GAME_START v))
(defn jstatic_NAMES [] (JR/ensure-init jclinit-state jclinit) @jsv_NAMES)
(defn jstatic_set_NAMES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAMES v))
(defn jstatic_WINDOW_MS [] (JR/ensure-init jclinit-state jclinit) @jsv_WINDOW_MS)
(defn jstatic_set_WINDOW_MS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_WINDOW_MS v))
(defn jstatic_CLOCK_TOLERANCE_MS [] (JR/ensure-init jclinit-state jclinit) @jsv_CLOCK_TOLERANCE_MS)
(defn jstatic_set_CLOCK_TOLERANCE_MS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLOCK_TOLERANCE_MS v))
(defn jstatic_LATE_LIMIT_PERCENT [] (JR/ensure-init jclinit-state jclinit) @jsv_LATE_LIMIT_PERCENT)
(defn jstatic_set_LATE_LIMIT_PERCENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LATE_LIMIT_PERCENT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_LEGACY 0)
    (reset! jsv_LOW 1)
    (reset! jsv_MEDIUM 2)
    (reset! jsv_HIGH 3)
    (reset! jsv_ULTRA 4)
    (reset! jsv_NONE 0)
    (reset! jsv_DEMO 1)
    (reset! jsv_GAME_START 2)
    (reset! jsv_NAMES (JR/afrom "String" 1 ["Legacy" "Low" "Medium" "High" "Ultra"]))
    (reset! jsv_WINDOW_MS 3000)
    (reset! jsv_CLOCK_TOLERANCE_MS 1)
    (reset! jsv_LATE_LIMIT_PERCENT 20)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :scene 0)
  (JR/fdefault this :previous 0)
  (JR/fdefault this :readyAt 0)
  (JR/fdefault this :elapsed 0)
  (JR/fdefault this :count 0)
  (JR/fdefault this :late 0)
  (JR/fdefault this :slowWindows 0)
  (JR/fdefault this :averageMs 0)
  (JR/fdefault this :latePercent 0)
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'FrameQuality)] (jinit_0 o) o))

    
(defn jm_averageMs_0 [this]
  (let []
        (JR/fget this :averageMs)))

    
(defn jm_latePercent_0 [this]
  (let []
        (JR/fget this :latePercent)))

    
(defn jm_name_1 [p_level]
  (let [this nil l_level p_level]
        (JR/aget* (FrameQuality/jstatic_NAMES) l_level)))

    
(defn jm_reset_0 [this]
  (let []
        (JR/fset this :scene (FrameQuality/jstatic_NONE))
        (JR/fset this :slowWindows 0)))

    
(defn jm_sample_4 [this p_now p_currentScene p_targetMs p_level]
  (let [ l_now p_now l_currentScene p_currentScene l_targetMs p_targetMs l_level p_level l_delta (volatile! nil) l_slow (volatile! nil)](JR/method
        (vreset! l_delta (JR/unchecked-subtract l_now (JR/fget this :previous)))
        (JR/fset this :previous l_now)
        (if (or (or (or (not (== l_currentScene (FrameQuality/jstatic_DEMO))) (not (== l_currentScene (JR/fget this :scene)))) (<= @l_delta 0)) (> @l_delta 500))
            (do
            (JR/fset this :scene l_currentScene)
            (JR/fset this :readyAt (JR/unchecked-add l_now (FrameQuality/jstatic_WINDOW_MS)))
            (JR/fset this :elapsed 0)
            (JR/fset this :count 0)
            (JR/fset this :late 0)
            (JR/fset this :slowWindows 0)
            (JR/jreturn (int (JR/unchecked-negate (JR/c2i 1))))))
        (if (< l_now (JR/fget this :readyAt))
            (do
            (JR/jreturn (int (JR/unchecked-negate (JR/c2i 1))))))
        (JR/fset this :elapsed (JR/unchecked-add (JR/fget this :elapsed) @l_delta))
        (JR/finc this :count 1 :int false)
        (if (> @l_delta (int (JR/unchecked-add l_targetMs (FrameQuality/jstatic_CLOCK_TOLERANCE_MS))))
            (do
            (JR/finc this :late 1 :int false)))
        (if (< (JR/fget this :elapsed) (FrameQuality/jstatic_WINDOW_MS))
            (do
            (JR/jreturn (int (JR/unchecked-negate (JR/c2i 1))))))
        (JR/fset this :averageMs (JR/i32 (JR/ldiv (JR/unchecked-add (JR/fget this :elapsed) (JR/idiv (JR/fget this :count) 2)) (JR/fget this :count))))
        (JR/fset this :latePercent (JR/idiv (JR/imul (JR/fget this :late) 100) (JR/fget this :count)))
        (vreset! l_slow (or (>= (JR/fget this :latePercent) (FrameQuality/jstatic_LATE_LIMIT_PERCENT)) (and (>= (JR/fget this :latePercent) 10) (> (JR/fget this :averageMs) (int (JR/unchecked-add l_targetMs (FrameQuality/jstatic_CLOCK_TOLERANCE_MS)))))))
        (JR/fset this :elapsed 0)
        (JR/fset this :count 0)
        (JR/fset this :late 0)
        (if (not @l_slow)
            (do
            (JR/fset this :slowWindows 0)
            (JR/jreturn l_level)))
        (JR/finc this :slowWindows 1 :int false)
        (if (and (< (JR/fget this :slowWindows) 2) (< (JR/fget this :averageMs) (JR/idiv (JR/imul l_targetMs 3) 2)))
            (do
            (JR/jreturn (int (JR/unchecked-negate (JR/c2i 1))))))
        (JR/fset this :slowWindows 0)
        (JR/fset this :readyAt (JR/unchecked-add l_now 750))
        (max (FrameQuality/jstatic_LEGACY) (int (JR/unchecked-subtract l_level 1))))))
(JR/signature 'FrameQuality :jm_sample_4 "JIII" 'jm_sample_4)



