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
;; package org.allbinary.media.image.comparison.pixel

(ns PixelDeltaFactory (:require-macros [JR]))

(JR/register 'PixelDeltaFactory nil '[])

(def jsv_cacheInterface (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_cacheInterface [] (JR/ensure-init jclinit-state jclinit) @jsv_cacheInterface)
(defn jstatic_set_cacheInterface [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_cacheInterface v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_cacheInterface nil)
    (let [ l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_STATIC_BLOCK (volatile! nil) l_instance (volatile! nil) l_e (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_STATIC_BLOCK "Static Block")
        (vreset! l_instance "PixelDeltaFactory")
        (try (do
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :START) @l_instance @l_STATIC_BLOCK)
            (PixelDeltaFactory/jstatic_set_cacheInterface (JR/scall 'CacheInterfaceFactory :jm_getInstance_2 (JR/fget (JR/scall 'CacheTypeFactory :jm_getInstance_0) :CACHE) (JR/fget (JR/scall 'CachePolicyFactory :jm_getInstance_0) :THIRTY_MINUTES_TEN_THOUSAND_MAX)))
            (JR/invoke @l_logUtil :jm_putF_3 (JR/fget @l_commonStrings :END) @l_instance @l_STATIC_BLOCK))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke @l_logUtil :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) @l_instance @l_STATIC_BLOCK @l_e)) :else (throw jt))))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PixelDeltaFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_4 [p_x p_y p_rgb1 p_rgb2]
  (let [this nil l_x (volatile! p_x) l_y (volatile! p_y) l_rgb1 (volatile! p_rgb1) l_rgb2 (volatile! p_rgb2) l_point (volatile! nil) l_colorDelta (volatile! nil) l_pixelDelta (volatile! nil)]
        (vreset! l_point (JR/invoke (JR/scall 'PointFactory :jm_getInstance_0) :jm_createXY_2 @l_x @l_y))
        (vreset! l_colorDelta (JR/scall 'ColorDeltaFactory :jm_getInstance_2 @l_rgb1 @l_rgb2))
        (vreset! l_pixelDelta (JR/invoke (PixelDeltaFactory/jstatic_cacheInterface) :jm_get_1 (JR/scall 'PixelDelta :jm_getKey_2 @l_point @l_colorDelta)))
        (if (nil? @l_pixelDelta)
            (do
            (vreset! l_pixelDelta (PixelDelta/jnew_2 @l_point @l_colorDelta))))
        @l_pixelDelta))



