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
;; package org.allbinary.media.image.comparison

(ns ImageComparisonResult (:require-macros [JR]))

(JR/register 'ImageComparisonResult nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :bufferedImages nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :isSameHeight false)
  (JR/fdefault this :isSameWidth false)
  (JR/fdefault this :imageHeight 0)
  (JR/fdefault this :imageWidth 0)
  (JR/fdefault this :nonMatchingPixelVector nil)
  (JR/fdefault this :frameOne nil)
  (JR/fdefault this :frameTwo nil)
  (JR/fdefault this :pixelsThatMatch 0)
  (JR/fdefault this :pixelsIgnored 0)
  (JR/fdefault this :tolerance 0)
  (JR/fdefault this :matchingPercent 0.0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :bufferedImages (JR/anew "Object" 1 2))
    (JR/fset this :matchingPercent (JR/f32 (int (JR/unchecked-negate (JR/c2i 1)))))
  this)

    
(defn jinit_6 [this p_name p_bufferedImage p_bufferedImage2 p_frameOne p_frameTwo p_tolerance]
  (let [ l_name (volatile! p_name) l_bufferedImage (volatile! p_bufferedImage) l_bufferedImage2 (volatile! p_bufferedImage2) l_frameOne (volatile! p_frameOne) l_frameTwo (volatile! p_frameTwo) l_tolerance (volatile! p_tolerance) l_imageHeight (volatile! nil) l_imageWidth (volatile! nil) l_imageUtil (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :nonMatchingPixelVector (BasicArrayListD/jnew_0))
        (JR/aset* (JR/fget this :bufferedImages) 0 @l_bufferedImage)
        (JR/aset* (JR/fget this :bufferedImages) 1 @l_bufferedImage2)
        (JR/fset this :frameOne @l_frameOne)
        (JR/fset this :frameTwo @l_frameTwo)
        (JR/invoke this :jm_setTolerance_1 0)
        (vreset! l_imageHeight (JR/invoke @l_bufferedImage :jm_getHeight_0))
        (vreset! l_imageWidth (JR/invoke @l_bufferedImage :jm_getWidth_0))
        (if (not (== (JR/invoke @l_bufferedImage :jm_getHeight_0) (JR/invoke @l_bufferedImage2 :jm_getHeight_0)))
            (do
            (JR/fset this :isSameHeight false)
            (if (> @l_imageHeight (JR/invoke @l_bufferedImage2 :jm_getHeight_0))
                (do
                (vreset! l_imageHeight (JR/invoke @l_bufferedImage2 :jm_getHeight_0)))))
            (do
            (JR/fset this :isSameHeight true)))
        (if (not (== (JR/invoke @l_bufferedImage :jm_getWidth_0) (JR/invoke @l_bufferedImage2 :jm_getWidth_0)))
            (do
            (JR/fset this :isSameWidth false)
            (if (> @l_imageWidth (JR/invoke @l_bufferedImage2 :jm_getWidth_0))
                (do
                (vreset! l_imageWidth (JR/invoke @l_bufferedImage2 :jm_getWidth_0)))))
            (do
            (JR/fset this :isSameWidth true)))
        (JR/fset this :imageWidth @l_imageWidth)
        (JR/fset this :imageHeight @l_imageHeight)
        (if (or (not (JR/fget this :isSameWidth)) (not (JR/fget this :isSameHeight)))
            (do
            (vreset! l_imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Images were not the same size? Most likely a resolution change." this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "1: ") (JR/s (JR/invoke @l_imageUtil :jm_toString_1 @l_bufferedImage))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "2: ") (JR/s (JR/invoke @l_imageUtil :jm_toString_1 @l_bufferedImage2))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_6 [p_name p_bufferedImage p_bufferedImage2 p_frameOne p_frameTwo p_tolerance ]
  (let [o (JR/alloc 'ImageComparisonResult)] (jinit_6 o p_name p_bufferedImage p_bufferedImage2 p_frameOne p_frameTwo p_tolerance) o))

    
(defn jm_getMatchingPercent_0 [this]
  (let []
        (if (== (JR/fget this :matchingPercent) (JR/f32 (int (JR/unchecked-negate (JR/c2i 1)))))
            (do
            (JR/fset this :matchingPercent (/ (double (JR/f32 (JR/fget this :pixelsThatMatch))) (JR/f32 (JR/imul (JR/fget this :imageWidth) (JR/fget this :imageHeight)))))))
        (JR/fget this :matchingPercent)))

    
(defn jm_add_1 [this p_pixel]
  (let [ l_pixel (volatile! p_pixel)]
        (JR/invoke (JR/fget this :nonMatchingPixelVector) :jm_add_1 @l_pixel)))
(JR/signature 'ImageComparisonResult :jm_add_1 "Lorg/allbinary/media/image/comparison/pixel/PixelDelta;" 'jm_add_1)

    
(defn jm_getNonMatchingPixelVector_0 [this]
  (let []
        (JR/fget this :nonMatchingPixelVector)))

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "ImageComparisonInfo: ") :jm_append_1 (JR/fget this :name)) :jm_append_1 " Number Of Matching Pixels: ") :jm_appendint_1 (JR/fget this :pixelsThatMatch)) :jm_append_1 "\nNumber Of Non-Matching Pixels: ") :jm_appendint_1 (JR/invoke (JR/invoke this :jm_getNonMatchingPixelVector_0) :jm_size_0)) :jm_append_1 "\nNumber Of Pixels Ignored: ") :jm_appendint_1 (JR/fget this :pixelsIgnored)) :jm_append_1 "\nMatching Percentage: ") :jm_appendfloat_1 (JR/invoke this :jm_getMatchingPercent_0)))))

    
(defn jm_getBufferedImages_0 [this]
  (let []
        (JR/fget this :bufferedImages)))

    
(defn jm_getTolerance_0 [this]
  (let []
        (JR/fget this :tolerance)))

    
(defn jm_setTolerance_1 [this p_tolerance]
  (let [ l_tolerance (volatile! p_tolerance)]
        (JR/fset this :tolerance @l_tolerance)))
(JR/signature 'ImageComparisonResult :jm_setTolerance_1 "I" 'jm_setTolerance_1)

    
(defn jm_getFrameOne_0 [this]
  (let []
        (JR/fget this :frameOne)))

    
(defn jm_getFrameTwo_0 [this]
  (let []
        (JR/fget this :frameTwo)))



