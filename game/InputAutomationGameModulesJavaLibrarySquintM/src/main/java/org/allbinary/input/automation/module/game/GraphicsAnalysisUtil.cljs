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
;; package org.allbinary.input.automation.module.game

(ns GraphicsAnalysisUtil (:require-macros [JR]))

(JR/register 'GraphicsAnalysisUtil nil '[])

(def jsv_MAX (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_MAX [] (JR/ensure-init jclinit-state jclinit) @jsv_MAX)
(defn jstatic_set_MAX [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAX v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_MAX 122)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'GraphicsAnalysisUtil)] (jinit_0 o) o))

    
(defn jm_getNominator_4 [p_bufferedImage p_min_x p_max_x p_y]
  (let [this nil l_bufferedImage (volatile! p_bufferedImage) l_min_x (volatile! p_min_x) l_max_x (volatile! p_max_x) l_y (volatile! p_y) l_colorInteger (volatile! nil) l_automaticCacheInterface (volatile! nil) l_colorCacheable (volatile! nil) l_color (volatile! nil) l_index (volatile! nil)](JR/method
        (do (vreset! l_index (JR/invoke @l_max_x :jm_intValue_0))
            (JR/jfor false false (> @l_index (JR/invoke @l_min_x :jm_intValue_0)) (do (vreset! l_index (int (JR/unchecked-subtract @l_index 1))))
            (vreset! l_colorInteger (JR/s (JR/invoke @l_bufferedImage :jm_getRGB_2 @l_index (JR/invoke @l_y :jm_intValue_0))))
            (vreset! l_automaticCacheInterface (JR/scall 'ColorCacheFactory :jm_getInstance_0))
            (vreset! l_colorCacheable (JR/invoke @l_automaticCacheInterface :jm_get_1 @l_colorInteger))
            (vreset! l_color (JR/invoke @l_colorCacheable :jm_getColor_0))
            (if (and (and (< (JR/invoke @l_color :jm_getRed_0) (GraphicsAnalysisUtil/jstatic_MAX)) (< (JR/invoke @l_color :jm_getGreen_0) (GraphicsAnalysisUtil/jstatic_MAX))) (< (JR/invoke @l_color :jm_getBlue_0) (GraphicsAnalysisUtil/jstatic_MAX)))
                (do
                nil)
                (do
                (JR/jreturn (double (JR/c2i (int (JR/unchecked-subtract @l_index (JR/invoke @l_min_x :jm_intValue_0))))))))))
        0.0)))



