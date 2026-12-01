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
;; package org.allbinary.media.image

(ns ImageProcessorInput (:require-macros [JR]))

(JR/register 'ImageProcessorInput nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :bufferedImageArray nil)
  (JR/fdefault this :files nil)
  this)

    
(defn jinit_2 [this p_files p_bufferedImageArray]
  (let [ l_files (volatile! p_files) l_bufferedImageArray (volatile! p_bufferedImageArray)]
        nil (jinitfields this)
        (JR/fset this :bufferedImageArray @l_bufferedImageArray)
        (JR/fset this :files @l_files))
  this)

(defn jnew_2 [p_files p_bufferedImageArray ]
  (let [o (JR/alloc 'ImageProcessorInput)] (jinit_2 o p_files p_bufferedImageArray) o))

    
(defn jm_getBufferedImageArray_0 [this]
  (let []
        (JR/fget this :bufferedImageArray)))

    
(defn jm_getFiles_0 [this]
  (let []
        (JR/fget this :files)))



