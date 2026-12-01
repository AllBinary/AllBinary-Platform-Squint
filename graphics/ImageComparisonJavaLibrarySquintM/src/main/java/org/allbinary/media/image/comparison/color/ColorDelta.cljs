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
;; package org.allbinary.media.image.comparison.color

(ns ColorDelta (:require-macros [JR]))

(JR/register 'ColorDelta nil '[CacheableInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rgb1 0)
  (JR/fdefault this :rgb2 0)
  (JR/fdefault this :key nil)
  this)

    
(defn jinit_2 [this p_rgb1 p_rgb2]
  (let [ l_rgb1 (volatile! p_rgb1) l_rgb2 (volatile! p_rgb2)]
    nil (jinitfields this)
        (JR/invoke this :jm_setRgb1_1 @l_rgb1)
        (JR/invoke this :jm_setRgb2_1 @l_rgb2)
        (JR/fset this :key (ColorDelta/jm_getKey_2 @l_rgb1 @l_rgb2)))
  this)

(defn jnew_2 [p_rgb1 p_rgb2 ]
  (let [o (JR/alloc 'ColorDelta)] (jinit_2 o p_rgb1 p_rgb2) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/fget this :key)))

    
(defn jm_getKey_2 [p_rgb1 p_rgb2]
  (let [this nil l_rgb1 (volatile! p_rgb1) l_rgb2 (volatile! p_rgb2)]
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/s @l_rgb1)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :UNDERSCORE)) :jm_append_1 (JR/s @l_rgb2)))))

    
(defn jm_getRgb1_0 [this]
  (let []
        (JR/fget this :rgb1)))

    
(defn jm_setRgb1_1 [this p_rgb1]
  (let [ l_rgb1 (volatile! p_rgb1)]
        (JR/fset this :rgb1 @l_rgb1)))
(JR/signature 'ColorDelta :jm_setRgb1_1 "I" 'jm_setRgb1_1)

    
(defn jm_getRgb2_0 [this]
  (let []
        (JR/fget this :rgb2)))

    
(defn jm_setRgb2_1 [this p_rgb2]
  (let [ l_rgb2 (volatile! p_rgb2)]
        (JR/fset this :rgb2 @l_rgb2)))
(JR/signature 'ColorDelta :jm_setRgb2_1 "I" 'jm_setRgb2_1)

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "ColorDelta: ") :jm_append_1 (JR/invoke (JR/scall 'StringUtil :jm_getInstance_0) :jm_toString_1 (JR/invoke this :jm_getKey_0))) :jm_append_1 " RGB1: ") :jm_appendint_1 (JR/invoke this :jm_getRgb1_0)) :jm_append_1 " RGB2: ") :jm_appendint_1 (JR/invoke this :jm_getRgb2_0)))))



