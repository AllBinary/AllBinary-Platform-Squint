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
;; package org.allbinary.media.image.cache

(ns BufferedImageInfoFactory (:require-macros [JR]))

(JR/register 'BufferedImageInfoFactory nil '[])

(def jsv_hashMap (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_hashMap [] (JR/ensure-init jclinit-state jclinit) @jsv_hashMap)
(defn jstatic_set_hashMap [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_hashMap v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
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
  (let [o (JR/alloc 'BufferedImageInfoFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_3 [p_width p_height p_type]
  (let [this nil l_width (volatile! p_width) l_height (volatile! p_height) l_type (volatile! p_type) l_stringbuffer (volatile! nil) l_key (volatile! nil) l_bufferedImageInfo (volatile! nil)]
        (vreset! l_stringbuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringbuffer :jm_appendint_1 @l_width)
        (JR/invoke @l_stringbuffer :jm_appendint_1 @l_height)
        (JR/invoke @l_stringbuffer :jm_appendint_1 @l_type)
        (vreset! l_key (JR/to-string-of @l_stringbuffer))
        (vreset! l_bufferedImageInfo (JR/invoke (BufferedImageInfoFactory/jstatic_hashMap) :jm_get_1 @l_key))
        (if (nil? @l_bufferedImageInfo)
            (do
            (vreset! l_bufferedImageInfo (BufferedImageInfo/jnew_3 @l_width @l_height @l_type))
            (JR/invoke (BufferedImageInfoFactory/jstatic_hashMap) :jm_put_2 @l_key @l_bufferedImageInfo)))
        @l_bufferedImageInfo))



