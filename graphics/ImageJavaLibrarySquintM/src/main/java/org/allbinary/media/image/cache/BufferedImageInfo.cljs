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

(ns BufferedImageInfo (:require-macros [JR]))

(JR/register 'BufferedImageInfo nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :width 0)
  (JR/fdefault this :height 0)
  (JR/fdefault this :type 0)
  this)

    
(defn jinit_3 [this p_width p_height p_type]
  (let [ l_width (volatile! p_width) l_height (volatile! p_height) l_type (volatile! p_type)]
    nil (jinitfields this)
        (JR/fset this :width @l_width)
        (JR/fset this :height @l_height)
        (JR/fset this :type @l_type))
  this)

(defn jnew_3 [p_width p_height p_type ]
  (let [o (JR/alloc 'BufferedImageInfo)] (jinit_3 o p_width p_height p_type) o))

    
(defn jm_getWidth_0 [this]
  (let []
        (JR/fget this :width)))

    
(defn jm_setWidth_1 [this p_width]
  (let [ l_width (volatile! p_width)]
        (JR/fset this :width @l_width)))
(JR/signature 'BufferedImageInfo :jm_setWidth_1 "I" 'jm_setWidth_1)

    
(defn jm_getHeight_0 [this]
  (let []
        (JR/fget this :height)))

    
(defn jm_setHeight_1 [this p_height]
  (let [ l_height (volatile! p_height)]
        (JR/fset this :height @l_height)))
(JR/signature 'BufferedImageInfo :jm_setHeight_1 "I" 'jm_setHeight_1)

    
(defn jm_getType_0 [this]
  (let []
        (JR/fget this :type)))

    
(defn jm_setType_1 [this p_type]
  (let [ l_type (volatile! p_type)]
        (JR/fset this :type @l_type)))
(JR/signature 'BufferedImageInfo :jm_setType_1 "I" 'jm_setType_1)

    
(defn jm_toString_0 [this]
  (let [ l_commonLabels (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "BufferedImageInfo -")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonLabels :WIDTH_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getWidth_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonLabels :HEIGHT_LABEL))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getHeight_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Type: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getType_0))
        (JR/to-string-of @l_stringBuffer)))



