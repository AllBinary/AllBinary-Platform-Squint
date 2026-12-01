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
;; package org.allbinary.input.media.image

(ns InputImageIOInterfaceFactory (:require-macros [JR]))

(JR/register 'InputImageIOInterfaceFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'InputImageIOInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_imageType]
  (let [this nil l_imageType (volatile! p_imageType)]
        (if (JR/eq @l_imageType (JR/sget 'InputImageType "CAPTURE"))
            (do
            (CapturedImageInputOutput/jnew_0))
            (if (JR/eq @l_imageType (JR/sget 'InputImageType "COMPARISON"))
            (do
            (ComparisonImageInputOutput/jnew_0))
            (if (JR/eq @l_imageType (JR/sget 'InputImageType "MOTION"))
            (do
            (MotionRectanglesImageInputOutput/jnew_0))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No ImageIOInterface for: ") (JR/s (JR/to-string-of @l_imageType)))))))))))



