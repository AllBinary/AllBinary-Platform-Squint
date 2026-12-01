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

(ns PixelDelta (:require-macros [JR]))

(JR/register 'PixelDelta nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :point nil)
  (JR/fdefault this :colorDelta nil)
  (JR/fdefault this :key nil)
  this)

    
(defn jinit_2 [this p_point p_colorDelta]
  (let [ l_point (volatile! p_point) l_colorDelta (volatile! p_colorDelta)]
    nil (jinitfields this)
        (JR/invoke this :jm_setPoint_1 @l_point)
        (JR/invoke this :jm_setColorDelta_1 @l_colorDelta)
        (JR/fset this :key (PixelDelta/jm_getKey_2 (JR/invoke this :jm_getPoint_0) (JR/invoke this :jm_getColorDelta_0))))
  this)

(defn jnew_2 [p_point p_colorDelta ]
  (let [o (JR/alloc 'PixelDelta)] (jinit_2 o p_point p_colorDelta) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :key)))

    
(defn jm_getKey_2 [p_point p_colorDelta]
  (let [this nil l_point (volatile! p_point) l_colorDelta (volatile! p_colorDelta)]
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_appendint_1 (JR/invoke (JR/scall 'TsUtil :jm_getInstance_0) :jm_hashCode_1 @l_point)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :UNDERSCORE)) :jm_append_1 (JR/to-string-of (JR/invoke @l_colorDelta :jm_getKey_0))))))

    
(defn jm_getPoint_0 [this]
  (let []
        (JR/fget this :point)))

    
(defn jm_setPoint_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/fset this :point @l_point)))
(JR/signature 'PixelDelta :jm_setPoint_1 "Lorg/allbinary/graphics/GPoint;" 'jm_setPoint_1)

    
(defn jm_getColorDelta_0 [this]
  (let []
        (JR/fget this :colorDelta)))

    
(defn jm_setColorDelta_1 [this p_colorDelta]
  (let [ l_colorDelta (volatile! p_colorDelta)]
        (JR/fset this :colorDelta @l_colorDelta)))
(JR/signature 'PixelDelta :jm_setColorDelta_1 "Lorg/allbinary/media/image/comparison/color/ColorDelta;" 'jm_setColorDelta_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "PixelDelta: Point: ") :jm_append_1 (JR/to-string-of (JR/fget this :point))) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/to-string-of (JR/fget this :colorDelta))))))



